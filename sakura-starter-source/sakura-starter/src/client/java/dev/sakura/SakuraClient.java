package dev.sakura;
import dev.sakura.gui.ClickGui; import dev.sakura.module.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.option.KeyBinding; import net.minecraft.client.util.InputUtil; import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
public class SakuraClient implements ClientModInitializer {
  public static KeyBinding openGui;
  @Override public void onInitializeClient(){
    ModuleManager.init();
    openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.sakura.gui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,KeyBinding.Category.MISC));
    ClientTickEvents.END_CLIENT_TICK.register(mc->{
      while(openGui.wasPressed()) mc.setScreen(new ClickGui());
      for(Module m:ModuleManager.ALL) if(m.enabled) m.tick(); });
    HudElementRegistry.attachElementAfter(VanillaHudElements.MISC_OVERLAYS, Identifier.of("sakura","hud"), (ctx,tc)->{
      if(net.minecraft.client.MinecraftClient.getInstance().currentScreen instanceof ClickGui) return;
      for(Module m:ModuleManager.ALL) if(m.enabled&&m.isHud()) m.renderHud(ctx); });
  }
}
