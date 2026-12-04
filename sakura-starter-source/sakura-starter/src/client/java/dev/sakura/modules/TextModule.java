package dev.sakura.modules;
import dev.sakura.Theme; import dev.sakura.module.*;
import net.minecraft.client.gui.DrawContext;
abstract class TextModule extends Module {
  TextModule(String n){super(n,Category.HUD,true);}
  abstract String text();
  @Override public int height(){return 14;}
  @Override public void renderHud(DrawContext c){
    String t=text(); int w=mc.textRenderer.getWidth(t)+10;
    c.fill(x,y,x+w,y+14,Theme.BLACK); c.fill(x,y,x+2,y+14,Theme.PINK);
    c.drawText(mc.textRenderer,t,x+6,y+3,Theme.WHITE,false);
  }
}
