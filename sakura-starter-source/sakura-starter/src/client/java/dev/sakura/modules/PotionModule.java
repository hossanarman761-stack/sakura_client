package dev.sakura.modules;
import dev.sakura.module.*; import net.minecraft.client.gui.DrawContext;
public class PotionModule extends Module { public PotionModule(){super("Potions",Category.HUD,true);}
  @Override public void renderHud(DrawContext c){ if(mc.player==null)return; int i=0;
    for(var e:mc.player.getStatusEffects()){ int s=e.getDuration()/20;
      c.drawText(mc.textRenderer,e.getEffectType().value().getName().getString()+" "+(e.getAmplifier()+1)+" "+s/60+":"+String.format("%02d",s%60),x,y+i*10,0xFFFF8FB8,true); i++; } }
}
