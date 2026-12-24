package com.mamoru.sjmamoru.mixin;

import com.mamoru.sjmamoru.SjwFixes;
import com.mamoru.sjmamoru.client.SjwClientConfig;
import com.mamoru.sjmamoru.client.posture.PostureClientState;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.shioh.sengoku.sengokuClient", remap = false)
public abstract class SengokuPoiseMeterMixin {
   @Unique
   private static boolean sjw$announced;

   @Inject(method = "renderPoiseMeter(Lnet/minecraft/client/gui/GuiGraphics;)V", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
   private static void sjw$hidePoiseMeter(GuiGraphics graphics, CallbackInfo ci) {
      if ((Boolean)SjwClientConfig.POSTURE_BARS.get() && PostureClientState.fed()) {
         if (!sjw$announced) {
            sjw$announced = true;
            SjwFixes.LOG.info("[sj_mamoru_addon] Sengoku Jidai's own poise meter hidden, the posture bar draws instead");
         }

         ci.cancel();
      }
   }
}
