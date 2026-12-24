package com.mamoru.sjmamoru.client;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;

/** Client settings moved from sjw_client: posture bars (player and mobs). */
public final class SjwClientConfig {
   public static final ModConfigSpec SPEC;
   public static final BooleanValue POSTURE_BARS;
   public static final BooleanValue MOB_POSTURE_BARS;

   private SjwClientConfig() {
   }

   static {
      Builder b = new Builder();
      POSTURE_BARS = b.comment(
            new String[]{
               "Sekiro-style posture bar of the player above the hotbar, in place of Sengoku Jidai's own meter.",
               "Needs sj_mamoru_addon (this addon) on the server too; off shows Sengoku's meter again."
            }
         )
         .define("postureBars", true);
      MOB_POSTURE_BARS = b.comment(
            new String[]{
               "Posture bars above mobs that block with weapons, and the 破 mark when their guard is broken.", "Needs sj_mamoru_addon (this addon) on the server too."
            }
         )
         .define("mobPostureBars", true);
      SPEC = b.build();
   }
}
