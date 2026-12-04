package dev.sakura.module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
public abstract class Module {
  protected static final MinecraftClient mc = MinecraftClient.getInstance();
  public final String name; public final Category category; public boolean enabled;
  public int x=6, y=6;
  public Module(String n, Category c, boolean on){name=n;category=c;enabled=on;}
  public void toggle(){enabled=!enabled;}
  public void tick(){}
  public void renderHud(DrawContext ctx){}
  public int width(){return 70;} public int height(){return 12;}
  public boolean isHud(){return category==Category.HUD;}
}
