package dev.sakura.modules;
import dev.sakura.module.*; import org.lwjgl.glfw.GLFW;
public class ZoomModule extends Module { public static boolean active; // hold C
  public ZoomModule(){super("Zoom",Category.VISUAL,true);}
  @Override public void tick(){ active = enabled && mc.currentScreen==null && GLFW.glfwGetKey(mc.getWindow().getHandle(),GLFW.GLFW_KEY_C)==1; } }
