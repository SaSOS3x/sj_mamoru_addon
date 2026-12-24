package io.github.ialexvoss.sjwfixes.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.ialexvoss.sjwfixes.client.combat.PostureDamageTooltip;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Pseudo
@Mixin(targets = "com.shioh.sengoku.sengokuClient", remap = false)
public abstract class SengokuPostureTooltipMixin {
   @ModifyArg(
      method = "lambda$registerWeaponPostureTooltips$0(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/TooltipFlag;Ljava/util/List;)V",
      at = @At(value = "INVOKE", target = "Ljava/lang/Integer;valueOf(I)Ljava/lang/Integer;"),
      require = 0,
      remap = false
   )
   private static int sjw$realPostureDamage(int sengoku, @Local(argsOnly = true) ItemStack stack) {
      return PostureDamageTooltip.perHit(stack, sengoku);
   }
}
