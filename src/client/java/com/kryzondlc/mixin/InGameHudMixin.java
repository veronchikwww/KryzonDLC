package com.kryzondlc.mixin;

import com.kryzondlc.render.KryzonRenderer;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    
    // Перехватываем метод render в самом начале (HEAD)
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void onRender(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        // Полностью отменяем отрисовку ванильного интерфейса (хотбар, здоровье, прицел)
        ci.cancel();
        
        // Передаем управление нашему движку
        KryzonRenderer.render2D(context, tickCounter);
    }
}
