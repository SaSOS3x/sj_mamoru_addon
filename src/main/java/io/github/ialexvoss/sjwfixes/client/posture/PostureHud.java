package io.github.ialexvoss.sjwfixes.client.posture;

import com.mojang.blaze3d.systems.RenderSystem;
import io.github.ialexvoss.sjwfixes.client.SjwClientConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

public final class PostureHud {
   private static final ResourceLocation LAYER_ID = ResourceLocation.fromNamespaceAndPath("sjw_fixes", "posture_bar");

   private PostureHud() {
   }

   public static void onRegisterLayers(RegisterGuiLayersEvent event) {
      event.registerAbove(VanillaGuiLayers.AIR_LEVEL, LAYER_ID, PostureHud::render);
   }

   private static void render(GuiGraphics g, DeltaTracker dt) {
      Minecraft mc = Minecraft.getInstance();
      LocalPlayer player = mc.player;
      if ((Boolean)SjwClientConfig.POSTURE_BARS.get() && PostureClientState.fed() && player != null && !mc.options.hideGui && !player.isSpectator()) {
         PostureClientState.Entry entry = PostureClientState.get(player.getId());
         if (entry != null) {
            long now = PostureClientState.now();
            float pt = dt.getGameTimeDeltaPartialTick(false);
            float vis = entry.visibility(now, pt);
            if (!(vis <= 0.0F)) {
               Gui gui = mc.gui;
               int x0 = g.guiWidth() / 2 - 107;
               int y0 = g.guiHeight() - Math.max(gui.leftHeight, gui.rightHeight) + 9 - 21;
               RenderSystem.enableBlend();
               RenderSystem.defaultBlendFunc();
               g.setColor(1.0F, 1.0F, 1.0F, vis);
               g.blit(PostureStyle.ATLAS, x0, y0, 0.0F, 0.0F, 214, 17, 256, 64);
               g.setColor(1.0F, 1.0F, 1.0F, 1.0F);
               float damage = entry.damage(pt);
               int rgb = PostureStyle.mix(PostureStyle.fillRgb(damage), 16773330, entry.flash(now, pt));
               int half = Math.round(damage * 176.0F / 2.0F);
               int cx = x0 + 19 + 88;
               float left = entry.brokenLeft(now, pt);
               if (half > 0) {
                  for (int r = 0; r < PostureStyle.CHANNEL_SHADE.length; r++) {
                     int y = y0 + 6 + r;
                     g.fill(cx - half, y, cx + half, y + 1, PostureStyle.argb(PostureStyle.shade(rgb, PostureStyle.CHANNEL_SHADE[r]), vis));
                  }
               }

               if (left > 0.0F) {
                  drawTimer(g, x0 + 107, y0 + 16, left, vis);
               }

               int top = Math.max(gui.leftHeight, gui.rightHeight) + 21 + 1;
               gui.leftHeight = top;
               gui.rightHeight = top;
               RenderSystem.disableBlend();
            }
         }
      }
   }

   private static void drawTimer(GuiGraphics g, int cx, int y, float left, float vis) {
      int w = 4 + 2 * Math.round(left * 76.0F / 2.0F);
      int x1 = cx - w / 2;
      int x2 = cx + w / 2;
      int outline = PostureStyle.argb(1577482, vis);
      g.fill(x1, y, x2, y + 1, outline);
      g.fill(x1, y + 4, x2, y + 5, outline);
      g.fill(x1, y + 1, x1 + 1, y + 4, outline);
      g.fill(x2 - 1, y + 1, x2, y + 4, outline);
      g.fill(x1 + 1, y + 1, x2 - 1, y + 2, PostureStyle.argb(14729336, vis));
      g.fill(x1 + 1, y + 2, x2 - 1, y + 3, PostureStyle.argb(11569216, vis));
      g.fill(x1 + 1, y + 3, x2 - 1, y + 4, PostureStyle.argb(7886884, vis));
   }
}
