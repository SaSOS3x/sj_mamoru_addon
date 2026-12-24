package io.github.ialexvoss.sjwfixes.client.posture;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.Clone;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.neoforged.neoforge.client.event.ClientTickEvent.Post;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.Nullable;

public final class PostureClientState {
   private static final int FADE_TICKS = 20;
   private static final int FLASH_TICKS = 8;
   private static final float SMOOTHING = 0.35F;
   private static final int FORGET_TICKS = 600;
   private static final Int2ObjectOpenHashMap<PostureClientState.Entry> ENTRIES = new Int2ObjectOpenHashMap();
   private static final Int2IntOpenHashMap RANKS = new Int2IntOpenHashMap();
   private static boolean installed;
   private static boolean serverFeeds;

   private PostureClientState() {
   }

   public static boolean fed() {
      return installed && serverFeeds;
   }

   static void serverFeeds(boolean feeds) {
      serverFeeds = feeds;
   }

   public static void markGuard(int entityId) {
      ((PostureClientState.Entry)ENTRIES.computeIfAbsent(entityId, id -> new PostureClientState.Entry())).lastActive = now();
   }

   @Nullable
   public static PostureClientState.Entry get(int entityId) {
      return (PostureClientState.Entry)ENTRIES.get(entityId);
   }

   public static int rank(int entityId) {
      return RANKS.get(entityId);
   }

   public static long now() {
      Minecraft mc = Minecraft.getInstance();
      return mc.level != null ? mc.level.getGameTime() : 0L;
   }

   static void start() {
      installed = true;
      NeoForge.EVENT_BUS.addListener(Post.class, e -> tick());
      NeoForge.EVENT_BUS.addListener(LoggingOut.class, e -> {
         ENTRIES.clear();
         RANKS.clear();
      });
      NeoForge.EVENT_BUS.addListener(Clone.class, e -> ENTRIES.remove(e.getNewPlayer().getId()));
   }

   static void update(int entityId, float damage, int brokenTicks, int rank) {
      long now = now();
      PostureClientState.Entry e = (PostureClientState.Entry)ENTRIES.computeIfAbsent(entityId, id -> new PostureClientState.Entry());
      e.target = Mth.clamp(damage, 0.0F, 1.0F);
      RANKS.put(entityId, rank);
      if (brokenTicks > 0) {
         if (!e.broken(now) || brokenTicks > e.brokenEnd - now + 1L) {
            e.brokenStart = now;
            e.brokenTotal = brokenTicks;
            e.markPending = true;
         }

         e.brokenEnd = now + brokenTicks;
      } else {
         e.brokenEnd = -1L;
      }

      if (e.active(now)) {
         e.lastActive = now;
      }
   }

   private static void tick() {
      Minecraft mc = Minecraft.getInstance();
      if (mc.level == null) {
         ENTRIES.clear();
         RANKS.clear();
      } else {
         IntIterator ranks = RANKS.keySet().iterator();

         while (ranks.hasNext()) {
            if (mc.level.getEntity(ranks.nextInt()) == null) {
               ranks.remove();
            }
         }

         long now = mc.level.getGameTime();
         int self = mc.player != null ? mc.player.getId() : Integer.MIN_VALUE;
         Iterator<it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry<PostureClientState.Entry>> it = ENTRIES.int2ObjectEntrySet().fastIterator();

         while (it.hasNext()) {
            it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry<PostureClientState.Entry> me = it.next();
            PostureClientState.Entry e = (PostureClientState.Entry)me.getValue();
            e.shownO = e.shown;
            float gap = e.target - e.shown;
            e.shown = Math.abs(gap) < 0.002F ? e.target : e.shown + gap * 0.35F;
            int id = me.getIntKey();
            if (id != self && mc.level.getEntity(id) == null) {
               it.remove();
            } else if (e.active(now)) {
               e.lastActive = now;
            } else if (id != self && now - e.lastActive > 600L) {
               it.remove();
            }
         }
      }
   }

   static {
      RANKS.defaultReturnValue(-1);
   }

   public static final class Entry {
      private float target;
      private float shown;
      private float shownO;
      private long brokenStart = -1L;
      private long brokenEnd = -1L;
      private int brokenTotal;
      private long lastActive;
      private float markStart;
      private boolean markPending;

      public float damage(float partialTick) {
         return Mth.lerp(partialTick, this.shownO, this.shown);
      }

      public boolean broken(long now) {
         return this.brokenEnd > now;
      }

      public float brokenLeft(long now, float partialTick) {
         return this.broken(now) && this.brokenTotal > 0 ? Mth.clamp(((float)(this.brokenEnd - now) - partialTick) / this.brokenTotal, 0.0F, 1.0F) : 0.0F;
      }

      public float brokenAge(long now, float partialTick) {
         if (!this.broken(now)) {
            return 0.0F;
         }

         float sinceBreak = (float)(now - this.brokenStart) + partialTick;
         if (this.markPending) {
            this.markPending = false;
            this.markStart = sinceBreak;
         }

         return Math.max(0.0F, sinceBreak - this.markStart);
      }

      public float flash(long now, float partialTick) {
         return this.brokenStart < 0L ? 0.0F : Mth.clamp(1.0F - ((float)(now - this.brokenStart) + partialTick) / 8.0F, 0.0F, 1.0F);
      }

      public float visibility(long now, float partialTick) {
         return this.active(now) ? 1.0F : Mth.clamp(1.0F - ((float)(now - this.lastActive - 1L) + partialTick) / 20.0F, 0.0F, 1.0F);
      }

      private boolean active(long now) {
         return this.target > 0.004F || this.shown > 0.004F || this.broken(now);
      }
   }
}
