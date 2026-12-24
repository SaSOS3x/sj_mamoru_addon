package io.github.ialexvoss.sjwfixes.client.combat;

import com.shioh.sengoku.item.TantoItem;
import io.github.ialexvoss.sjwfixes.client.posture.PostureClientState;
import io.github.ialexvoss.sjwfixes.combat.StealthMultipliers;
import io.github.ialexvoss.sjwfixes.combat.TantoFinisher;
import io.github.ialexvoss.sjwfixes.combat.TargetRank;
import java.math.BigDecimal;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class TantoTooltip {
   private TantoTooltip() {
   }

   public static void install() {
      NeoForge.EVENT_BUS.addListener(TantoTooltip::onTooltip);
   }

   private static void onTooltip(ItemTooltipEvent event) {
      ItemStack stack = event.getItemStack();
      if (stack.getItem() instanceof TantoItem) {
         List<Component> tooltip = event.getToolTip();
         int at = tooltip.isEmpty() ? 0 : 1;
         tooltip.add(at, Component.translatable("sjw_fixes.tooltip.tanto.weakened").withStyle(ChatFormatting.GRAY));
         if (PostureClientState.fed()) {
            float multiplier = StealthMultipliers.of(stack);
            float elite = 1.0F + (multiplier - 1.0F) * TargetRank.ELITE.bonusScale;
            float boss = 1.0F + (multiplier - 1.0F) * TargetRank.BOSS.bonusScale;
            tooltip.add(
               at + 1,
               Component.translatable("sjw_fixes.tooltip.tanto.stealth", new Object[]{format(multiplier), format(elite), format(boss)})
                  .withStyle(ChatFormatting.GOLD)
            );
            tooltip.add(
               at + 2,
               Component.translatable("sjw_fixes.tooltip.tanto.boss_crit", new Object[]{Math.round(TantoFinisher.bossCritBreakChance(stack) * 100.0F)})
                  .withStyle(ChatFormatting.GRAY)
            );
            float fullBreak = TantoFinisher.bossBreakChance(stack);
            Component finish = fullBreak < 0.0F
               ? Component.translatable("sjw_fixes.tooltip.tanto.finish_elite")
               : Component.translatable("sjw_fixes.tooltip.tanto.finish_boss", new Object[]{format(multiplier), Math.round(fullBreak * 100.0F)});
            tooltip.add(at + 3, finish.copy().withStyle(ChatFormatting.RED));
         }
      }
   }

   static String format(float value) {
      return new BigDecimal(Float.toString(value)).stripTrailingZeros().toPlainString();
   }
}
