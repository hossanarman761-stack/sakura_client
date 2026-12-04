package dev.sakura.modules;
import dev.sakura.Theme; import dev.sakura.module.*; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.option.KeyBinding;
public class KeystrokesModule extends Module { public KeystrokesModule(){super("Keystrokes",Category.HUD,true);}
  @Override public int width(){return 62;} @Override public int height(){return 62;}
  @Override public void renderHud(DrawContext c){ var o=mc.options;
    key(c,o.forwardKey,"W",x+21,y,20); key(c,o.leftKey,"A",x,y+21,20); key(c,o.backKey,"S",x+21,y+21,20); key(c,o.rightKey,"D",x+42,y+21,20);
    key(c,o.attackKey,"LMB",x,y+42,30); key(c,o.useKey,"RMB",x+32,y+42,30); }
  private void key(DrawContext c,KeyBinding k,String s,int kx,int ky,int w){
    c.fill(kx,ky,kx+w,ky+19,k.isPressed()?Theme.DEEP_PINK:Theme.BLACK);
    c.drawCenteredTextWithShadow(mc.textRenderer,s,kx+w/2,ky+6,Theme.WHITE); }
}
