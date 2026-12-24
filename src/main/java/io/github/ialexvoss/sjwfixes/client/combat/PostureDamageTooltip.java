package io.github.ialexvoss.sjwfixes.client.combat;

import io.github.ialexvoss.sjwfixes.SjwFixes;
import io.github.ialexvoss.sjwfixes.client.posture.PostureClientState;
import io.github.ialexvoss.sjwfixes.combat.WeaponPosture;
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
                  "[sjw_fixes] Sengoku's Posture Damage tooltip shows the real posture damage of one hit ({}: {} instead of {})",
                  new Object[]{stack.getItem(), real, sengoku}
               );
         }

         return real;
      } else {
         return sengoku;
      }
   }
}
