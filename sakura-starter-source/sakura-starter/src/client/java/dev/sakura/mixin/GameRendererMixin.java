package dev.sakura.mixin;
import dev.sakura.modules.ZoomModule; import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.*; import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(GameRenderer.class) public class GameRendererMixin {
  @Inject(method="getFov", at=@At("RETURN"), cancellable=true)
  private void sakura$zoom(net.minecraft.client.render.Camera c,float t,boolean b,CallbackInfoReturnable<Float> cir){
    if(ZoomModule.active) cir.setReturnValue(cir.getReturnValue()/4f); } }
