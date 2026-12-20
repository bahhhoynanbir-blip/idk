package com.denezo.client.mixin;

import com.denezo.client.Cfg;
import com.denezo.client.TitleMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** ESC menüsünün arka planı da Denezo resmi olur (hedef bulunamazsa sessizce atlanır). */
@Mixin(Screen.class)
public abstract class PauseBackgroundMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true, require = 0)
    private void denezo$wallpaper(GuiGraphics g, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (!Cfg.pauseWallpaper) return;
        Screen self = (Screen) (Object) this;
        if (!(self instanceof PauseScreen) || !TitleMenu.photoReady()) return;
        TitleMenu.drawPhoto(g, self.width, self.height, mouseX, mouseY, System.nanoTime() / 1e9);
        ci.cancel();
    }
}
