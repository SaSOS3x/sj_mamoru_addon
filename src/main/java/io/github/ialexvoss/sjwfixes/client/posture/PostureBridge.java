package io.github.ialexvoss.sjwfixes.client.posture;

import io.github.ialexvoss.sjwfixes.combat.TantoFinisher;
import io.github.ialexvoss.sjwfixes.combat.TargetRank;
import io.github.ialexvoss.sjwfixes.posture.PostureNet;
import io.github.ialexvoss.sjwfixes.posture.PosturePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.LoggingIn;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.neoforged.neoforge.common.NeoForge;

public final class PostureBridge {
   private PostureBridge() {
   }

   public static void install() {
      PostureNet.clientSink = PostureBridge::accept;
      PostureClientState.start();
      NeoForge.EVENT_BUS.addListener(LoggingIn.class, e -> PostureClientState.serverFeeds(e.getPlayer().connection.hasChannel(PosturePayload.TYPE)));
      NeoForge.EVENT_BUS.addListener(LoggingOut.class, e -> PostureClientState.serverFeeds(false));
   }

   private static void accept(PosturePayload p) {
      PostureClientState.update(p.entityId(), p.damage(), p.brokenTicks(), p.rank());
   }

   public static boolean finishable(LivingEntity mob) {
      Player player = Minecraft.getInstance().player;
      if (player == null) {
         return false;
      }

      TargetRank rank = rank(mob);
      return rank != TargetRank.ORDINARY && TantoFinisher.canFinish(rank, player.getMainHandItem(), mob.getHealth(), mob.getMaxHealth());
   }

   private static TargetRank rank(LivingEntity mob) {
      int sent = PostureClientState.rank(mob.getId());
      if (sent >= 0) {
         return TargetRank.byOrdinal(sent);
      } else {
         return mob.getType().is(TargetRank.BOSSES) ? TargetRank.BOSS : (mob.getType().is(TargetRank.ELITES) ? TargetRank.ELITE : TargetRank.ORDINARY);
      }
   }
}
