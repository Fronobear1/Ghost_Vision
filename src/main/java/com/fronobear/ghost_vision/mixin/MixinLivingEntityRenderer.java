package com.fronobear.ghost_vision.mixin;

import com.fronobear.ghost_vision.config.GhostVisionConfig;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class MixinLivingEntityRenderer {

    @Inject(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V", at = @At("TAIL"))
    private void onUpdateRenderState(LivingEntity entity, LivingEntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (GhostVisionConfig.INSTANCE.enabled && entity instanceof PlayerEntity && entity.isInvisible()) {
            // Force the renderer to believe the player can see the entity,
            // but keep the entity marked as invisible so it renders translucent.
            state.invisibleToPlayer = false;
            state.invisible = true;
        }
    }
}
