package io.github.ialexvoss.sjwfixes;

import com.mojang.logging.LogUtils;
import io.github.ialexvoss.sjwfixes.client.ClientSetup;
import io.github.ialexvoss.sjwfixes.combat.DifficultyScaling;
import io.github.ialexvoss.sjwfixes.combat.GuardBreakCrit;
import io.github.ialexvoss.sjwfixes.combat.VisualArmor;
import io.github.ialexvoss.sjwfixes.mixin.PostureHandlerAccessor;
import io.github.ialexvoss.sjwfixes.mixin.WeaponBlockGoalAccessor;
import io.github.ialexvoss.sjwfixes.posture.PlayerPostureWatch;
import io.github.ialexvoss.sjwfixes.posture.PostureNet;
import io.github.ialexvoss.sjwfixes.posture.PostureSyncable;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.StartTracking;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent.Post;
import org.slf4j.Logger;

@Mod("sjw_fixes")
public final class SjwFixes {
   public static final String MOD_ID = "sjw_fixes";
   public static final Logger LOG = LogUtils.getLogger();

   public SjwFixes(IEventBus modBus, ModContainer container) {
      // Round 12: the client posture logic moved here from sjw_client (client distribution only).
      if (FMLEnvironment.dist.isClient()) {
         ClientSetup.register(container);
      }
      modBus.addListener(PostureNet::register);
      NeoForge.EVENT_BUS.addListener(Post.class, PlayerPostureWatch::onServerTick);
      NeoForge.EVENT_BUS.addListener(PlayerLoggedOutEvent.class, e -> PlayerPostureWatch.forget(e.getEntity().getUUID()));
      NeoForge.EVENT_BUS.addListener(PlayerRespawnEvent.class, e -> PlayerPostureWatch.forget(e.getEntity().getUUID()));
      NeoForge.EVENT_BUS.addListener(PlayerChangedDimensionEvent.class, e -> PlayerPostureWatch.forget(e.getEntity().getUUID()));
      NeoForge.EVENT_BUS.addListener(StartTracking.class, SjwFixes::sendMobPosture);
      NeoForge.EVENT_BUS.addListener(EntityLeaveLevelEvent.class, e -> {
         if (!e.getLevel().isClientSide() && e.getEntity() instanceof Mob mob) {
            WeaponBlockGoalAccessor.sjw$mobPosture().remove(mob);
         }
      });
      NeoForge.EVENT_BUS.addListener(ServerStoppedEvent.class, e -> {
         PlayerPostureWatch.clear();
         PostureHandlerAccessor.sjw$guardBrokenPlayers().clear();
         PostureHandlerAccessor.sjw$guardBrokenSlowPlayers().clear();
         WeaponBlockGoalAccessor.sjw$mobPosture().clear();
         NoiseBiomeCache.clear();
         BeardColumnCache.clear();
         BeardifierCells.report();
         DhThinWood.report();
      });
      NeoForge.EVENT_BUS.addListener(EntityJoinLevelEvent.class, DifficultyScaling::onJoin);
      NeoForge.EVENT_BUS.addListener(EntityJoinLevelEvent.class, VisualArmor::onJoin);
      NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, Pre.class, GuardBreakCrit::onDamagePre);
      NeoForge.EVENT_BUS.addListener(ServerAboutToStartEvent.class, e -> VillagerTypePrefill.run(e.getServer()));
   }

   private static void sendMobPosture(StartTracking event) {
      if (event.getEntity() instanceof ServerPlayer player
         && event.getTarget() instanceof Mob mob
         && WeaponBlockGoalAccessor.sjw$mobPosture().get(mob) instanceof PostureSyncable syncable) {
         syncable.sjw$sendTo(player);
      }
   }
}
