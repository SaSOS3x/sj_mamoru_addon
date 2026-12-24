package io.github.ialexvoss.sjwfixes.client.posture;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public final class PostureStyle {
   public static final ResourceLocation ATLAS = ResourceLocation.fromNamespaceAndPath("sjw_fixes", "textures/gui/posture_bar.png");
   public static final int ATLAS_W = 256;
   public static final int ATLAS_H = 64;
   public static final int FRAME_W = 214;
   public static final int FRAME_H = 17;
   public static final int CHANNEL_X = 19;
   public static final int CHANNEL_Y = 6;
   public static final int CHANNEL_LEN = 176;
   public static final float[] CHANNEL_SHADE = new float[]{1.25F, 1.0F, 0.85F, 0.7F};
   public static final int TIMER_Y = 16;
   public static final int TIMER_MIN_W = 4;
   public static final int TIMER_SPAN = 76;
   public static final int HUD_H = 21;
   public static final int WHITE_U = 248;
   public static final int WHITE_V = 0;
   public static final int WHITE_SIZE = 8;
   public static final int MARK_U = 224;
   public static final int MARK_V = 8;
   public static final int MARK_SIZE = 18;
   public static final int TODOME_U = 224;
   public static final int TODOME_V = 32;
   public static final int MOB_BAR_LEN = 40;
   public static final float[] MOB_SHADE = new float[]{1.2F, 1.0F, 0.75F};
   public static final int OUTLINE = 1577482;
   public static final int GOLD_D = 7886884;
   public static final int GOLD = 11569216;
   public static final int GOLD_L = 14729336;
   public static final int TRACK = 2234900;
   public static final int FLASH = 16773330;
   public static final int HA_RED = 13114910;
   private static final float[] STOP_AT = new float[]{0.0F, 0.45F, 0.75F, 1.0F};
   private static final int[] STOP_RGB = new int[]{15916664, 16103996, 15761960, 15429150};

   private PostureStyle() {
   }

   public static int fillRgb(float damage) {
      float d = Mth.clamp(damage, 0.0F, 1.0F);

      for (int i = 1; i < STOP_AT.length; i++) {
         if (d <= STOP_AT[i]) {
            return mix(STOP_RGB[i - 1], STOP_RGB[i], (d - STOP_AT[i - 1]) / (STOP_AT[i] - STOP_AT[i - 1]));
         }
      }

      return STOP_RGB[STOP_RGB.length - 1];
   }

   public static int shade(int rgb, float k) {
      int r = rgb >> 16 & 0xFF;
      int g = rgb >> 8 & 0xFF;
      int b = rgb & 0xFF;
      if (k >= 1.0F) {
         float t = k - 1.0F;
         return rgb(r + (255 - r) * t, g + (255 - g) * t, b + (255 - b) * t);
      } else {
         return rgb(r * k, g * k, b * k);
      }
   }

   public static int mix(int from, int to, float t) {
      float u = Mth.clamp(t, 0.0F, 1.0F);
      return rgb(Mth.lerp(u, from >> 16 & 0xFF, to >> 16 & 0xFF), Mth.lerp(u, from >> 8 & 0xFF, to >> 8 & 0xFF), Mth.lerp(u, from & 0xFF, to & 0xFF));
   }

   private static int rgb(float r, float g, float b) {
      return Mth.clamp(Math.round(r), 0, 255) << 16 | Mth.clamp(Math.round(g), 0, 255) << 8 | Mth.clamp(Math.round(b), 0, 255);
   }

   public static int argb(int rgb, float alpha) {
      return Mth.clamp(Math.round(alpha * 255.0F), 0, 255) << 24 | rgb & 16777215;
   }
}
