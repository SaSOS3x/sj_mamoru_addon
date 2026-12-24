package io.github.ialexvoss.sjwfixes.client.posture;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ialexvoss.sjwfixes.SjwFixes;
import io.github.ialexvoss.sjwfixes.client.SjwClientConfig;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLivingEvent.Post;
import org.joml.Matrix4f;

public final class MobPostureRenderer {
   private static final int MAX_BARS = 8;
   private static final double RANGE = 16.0;
   private static final float LAYER_Z = 0.06F;
   private static final double BAR_LIFT = 0.5;
   private static final double NAMED_LIFT = 0.3;
   private static final float TRACK_ALPHA = 0.85F;
   private static final float BORDER_ALPHA = 0.8F;
   private static final float MARK_TOP = -23.0F;
   private static final float MARK_RISE_PX = 3.0F;
   private static final float MARK_RISE_TICKS = 5.0F;
   private static final float MARK_POP_FROM = 1.15F;
   private static final float MARK_PULSE_MIN = 0.55F;
   private static final float MARK_PULSE_PERIOD = 16.0F;
   private static final float MARK_FADE_SHARE = 0.1F;
   private static final float MARK_Z = 0.17999999F;
   private static final float MARK_U0 = 0.875F;
   private static final float MARK_V0 = 0.125F;
   private static final float MARK_U1 = 0.9453125F;
   private static final float MARK_V1 = 0.40625F;
   private static final float TODOME_V0 = 0.5F;
   private static final float TODOME_V1 = 0.78125F;
   private static final float WHITE_U = 0.984375F;
   private static final float WHITE_V = 0.0625F;
   private static final IntOpenHashSet SHOWN = new IntOpenHashSet(16);
   private static final double[] NEAR_DIST = new double[8];
   private static final int[] NEAR_ID = new int[8];
   private static boolean logged;

   private MobPostureRenderer() {
   }

   public static void onClientTick(net.neoforged.neoforge.client.event.ClientTickEvent.Post event) {
      SHOWN.clear();
      Minecraft mc = Minecraft.getInstance();
      ClientLevel level = mc.level;
      if (level != null && mc.player != null && (Boolean)SjwClientConfig.MOB_POSTURE_BARS.get() && PostureClientState.fed()) {
         Vec3 cam = mc.gameRenderer.getMainCamera().getPosition();
         long now = level.getGameTime();
         AABB box = new AABB(cam.x - 16.0, cam.y - 16.0, cam.z - 16.0, cam.x + 16.0, cam.y + 16.0, cam.z + 16.0);
         int n = 0;

         for (Mob mob : level.getEntitiesOfClass(Mob.class, box)) {
            if (mob.isAlive() && !mob.isInvisible()) {
               double d = mob.distanceToSqr(cam);
               if (!(d > 256.0) && (n != 8 || !(d >= NEAR_DIST[n - 1]))) {
                  if (SengokuPose.blocking(mob) || PostureBridge.finishable(mob)) {
                     PostureClientState.markGuard(mob.getId());
                  }

                  PostureClientState.Entry entry = PostureClientState.get(mob.getId());
                  if (entry != null && !(entry.visibility(now, 0.0F) <= 0.0F)) {
                     int i;
                     for (i = n < 8 ? n++ : n - 1; i > 0 && NEAR_DIST[i - 1] > d; i--) {
                        NEAR_DIST[i] = NEAR_DIST[i - 1];
                        NEAR_ID[i] = NEAR_ID[i - 1];
                     }

                     NEAR_DIST[i] = d;
                     NEAR_ID[i] = mob.getId();
                  }
               }
            }
         }

         for (int i = 0; i < n; i++) {
            SHOWN.add(NEAR_ID[i]);
         }
      }
   }

   public static void onRenderLiving(Post<?, ?> event) {
      if (!SHOWN.isEmpty() && event.getEntity() instanceof Mob mob && SHOWN.contains(mob.getId())) {
         Minecraft mc = Minecraft.getInstance();
         if (!mc.options.hideGui) {
            long now = PostureClientState.now();
            float pt = event.getPartialTick();
            PostureClientState.Entry entry = PostureClientState.get(mob.getId());
            float vis = entry != null ? entry.visibility(now, pt) : 0.0F;
            if (!(vis <= 0.0F)) {
               if (!logged) {
                  logged = true;
                  SjwFixes.LOG.info("[sjw_fixes] mob posture bars: first bar above {} (range {} blocks, up to {} mobs)", new Object[]{mob.getType(), 16, 8});
               }

               PoseStack pose = event.getPoseStack();
               Vec3 att = mob.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, mob.getViewYRot(pt));
               double ax = att != null ? att.x : 0.0;
               double ay = att != null ? att.y : mob.getBbHeight();
               double az = att != null ? att.z : 0.0;
               boolean named = mob.hasCustomName() && (mob.isCustomNameVisible() || mc.getEntityRenderDispatcher().crosshairPickEntity == mob);
               pose.pushPose();
               pose.translate((float)ax, (float)(ay + 0.5 + (named ? 0.3 : 0.0)), (float)az);
               pose.mulPose(mc.getEntityRenderDispatcher().cameraOrientation());
               pose.scale(0.025F, -0.025F, 0.025F);
               MultiBufferSource buffers = event.getMultiBufferSource();
               VertexConsumer vc = buffers.getBuffer(RenderType.text(PostureStyle.ATLAS));
               Matrix4f m = pose.last().pose();
               boolean finish = PostureBridge.finishable(mob);
               quad(vc, m, -21.0F, 0.0F, 21.0F, 5.0F, 0.0F, finish ? 13114910 : 1577482, 0.8F * vis);
               quad(vc, m, -20.0F, 1.0F, 20.0F, 4.0F, 0.06F, 2234900, 0.85F * vis);
               float damage = entry != null ? Mth.clamp(entry.damage(pt), 0.0F, 1.0F) : 0.0F;
               int half = Math.round(damage * 40.0F / 2.0F);
               if (half > 0) {
                  float flash = entry != null ? entry.flash(now, pt) : 0.0F;
                  int base = PostureStyle.mix(PostureStyle.fillRgb(damage), 16773330, flash);

                  for (int row = 0; row < PostureStyle.MOB_SHADE.length; row++) {
                     quad(vc, m, -half, 1 + row, half, 2 + row, 0.12F, PostureStyle.shade(base, PostureStyle.MOB_SHADE[row]), vis);
                  }
               }

               float left = entry != null ? entry.brokenLeft(now, pt) : 0.0F;
               if (left > 0.0F) {
                  float age = entry.brokenAge(now, pt);
                  float rise = Mth.clamp(age / 5.0F, 0.0F, 1.0F);
                  float ease = 1.0F - (1.0F - rise) * (1.0F - rise) * (1.0F - rise);
                  float phase = (float) (Math.PI * 2) * Math.max(0.0F, age - 5.0F) / 16.0F;
                  float pulse = 0.55F + 0.45F * (0.5F + 0.5F * Mth.cos(phase));
                  float fade = Mth.clamp(left / 0.1F, 0.0F, 1.0F);
                  float markHalf = 9.0F * Mth.lerp(ease, 1.15F, 1.0F);
                  float cy = -14.0F + (1.0F - ease) * 3.0F;
                  texturedQuad(
                     vc,
                     m,
                     -markHalf,
                     cy - markHalf,
                     markHalf,
                     cy + markHalf,
                     0.17999999F,
                     finish ? 0.5F : 0.125F,
                     finish ? 0.78125F : 0.40625F,
                     ease * pulse * fade * vis
                  );
               }

               pose.popPose();
            }
         }
      }
   }

   private static void texturedQuad(VertexConsumer vc, Matrix4f m, float x0, float y0, float x1, float y1, float z, float v0, float v1, float alpha) {
      int a = Mth.clamp(Math.round(alpha * 255.0F), 0, 255);
      int light = 15728880;
      vc.addVertex(m, x0, y0, z).setColor(255, 255, 255, a).setUv(0.875F, v0).setLight(light);
      vc.addVertex(m, x0, y1, z).setColor(255, 255, 255, a).setUv(0.875F, v1).setLight(light);
      vc.addVertex(m, x1, y1, z).setColor(255, 255, 255, a).setUv(0.9453125F, v1).setLight(light);
      vc.addVertex(m, x1, y0, z).setColor(255, 255, 255, a).setUv(0.9453125F, v0).setLight(light);
   }

   private static void quad(VertexConsumer vc, Matrix4f m, float x0, float y0, float x1, float y1, float z, int rgb, float alpha) {
      int r = rgb >> 16 & 0xFF;
      int g = rgb >> 8 & 0xFF;
      int b = rgb & 0xFF;
      int a = Mth.clamp(Math.round(alpha * 255.0F), 0, 255);
      int light = 15728880;
      vc.addVertex(m, x0, y0, z).setColor(r, g, b, a).setUv(0.984375F, 0.0625F).setLight(light);
      vc.addVertex(m, x0, y1, z).setColor(r, g, b, a).setUv(0.984375F, 0.0625F).setLight(light);
      vc.addVertex(m, x1, y1, z).setColor(r, g, b, a).setUv(0.984375F, 0.0625F).setLight(light);
      vc.addVertex(m, x1, y0, z).setColor(r, g, b, a).setUv(0.984375F, 0.0625F).setLight(light);
   }
}
