package com.kryzondlc.render;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import org.lwjgl.opengl.GL11;
import com.mojang.blaze3d.systems.RenderSystem;

public class KryzonRenderer {
    
    public static void render2D(DrawContext context, RenderTickCounter tickCounter) {
        // Вся кастомная 2D отрисовка (HUD, меню) будет здесь
        // Используем прямые вызовы RenderSystem, Tesselator или GL11
        // Майкрафтовские шрифты и графику не применяем
    }

    public static void render3D() {
        // Здесь будет кастомный 3D рендер (ESP, трассеры и т.д.)
    }
}
