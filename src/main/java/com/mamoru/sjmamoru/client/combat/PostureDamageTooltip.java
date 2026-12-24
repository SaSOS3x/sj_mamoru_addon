package com.mamoru.sjmamoru.client.combat;

import com.mamoru.sjmamoru.SjwFixes;
import com.mamoru.sjmamoru.client.posture.PostureClientState;
import com.mamoru.sjmamoru.combat.WeaponPosture;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class PostureDamageTooltip {
   private static boolean announced;

   private PostureDamageTooltip() {
   }

   public static int perHit(ItemStack stack, int sengoku) {
      Minecraft mc = Minecraft.getInstance();
      Level level = mc.level;
      if (level != null && stack != null && !stack.isEmpty() && mc.isSameThread() && PostureClientState.fed()) {
         int real = WeaponPosture.perHit(stack, level);
         if (!announced) {
            announced = true;
            SjwFixes.LOG
               .info(
                  "[sj_mamoru_addon] Sengoku's Posture Damage tooltip shows the real posture damage of one hit ({}: {} instead of {})",
                  new Object[]{stack.getItem(), real, sengoku}
               );
         }

         return real;
      } else {
         return sengoku;
      }
   }
}
