package dinnerboneoff.mixin;

import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.text.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * applyRotation reads the entity's name through Formatting.strip and flips the model when it is
 * "Dinnerbone" or "Grumm". A null name is skipped by the game, so nothing gets flipped.
 */
@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
    @Redirect(method = "applyRotation",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/text/Formatting;strip(Ljava/lang/String;)Ljava/lang/String;"))
    private String dinnerboneoff$noName(String name) {
        return null;
    }
}
