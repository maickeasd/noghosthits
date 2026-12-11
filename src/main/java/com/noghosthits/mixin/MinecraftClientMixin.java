package com.noghosthits.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Shadow @Final public GameRenderer gameRenderer;
    @Shadow public HitResult crosshairTarget;
    @Shadow private int attackCooldown;

    /**
     * Arreglo 1: objetivo desactualizado.
     * El crosshairTarget se calcula en el render (ultimo frame), pero el clic se procesa
     * en el tick. Aqui se recalcula con la rotacion y posiciones actuales justo antes de atacar.
     * No cambia el alcance: solo evita golpear "donde estabas apuntando hace un frame".
     */
    @Inject(method = "doAttack", at = @At("HEAD"))
    private void noghosthits$refreshTarget(CallbackInfoReturnable<Boolean> cir) {
        this.gameRenderer.updateCrosshairTarget(1.0F);
    }

    /**
     * Arreglo 2: cooldown tras fallar.
     * Vanilla bloquea los clics durante 10 ticks despues de golpear al aire, asi que un
     * clic un poco antes de que el enemigo entre en rango te "come" el siguiente golpe.
     * Aqui se elimina ese bloqueo del cliente (el cooldown de dano del servidor sigue igual).
     */
    @Inject(method = "doAttack", at = @At("RETURN"))
    private void noghosthits$clearMissCooldown(CallbackInfoReturnable<Boolean> cir) {
        if (this.crosshairTarget != null && this.crosshairTarget.getType() == HitResult.Type.MISS) {
            this.attackCooldown = 0;
        }
    }
}
