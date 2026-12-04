package dev.sakura.modules;
import dev.sakura.module.*; import net.minecraft.client.gui.DrawContext; import net.minecraft.item.ItemStack; import net.minecraft.entity.EquipmentSlot;
public class ArmorModule extends Module { public ArmorModule(){super("Armor",Category.HUD,true);}
  @Override public int width(){return 60;} @Override public int height(){return 72;}
  @Override public void renderHud(DrawContext c){ if(mc.player==null)return; int i=0;
    for(EquipmentSlot s:new EquipmentSlot[]{EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET}){
      ItemStack st=mc.player.getEquippedStack(s); int yy=y+i*18; i++; if(st.isEmpty()) continue;
      c.drawItem(st,x,yy); if(st.isDamageable()) c.drawText(mc.textRenderer,String.valueOf(st.getMaxDamage()-st.getDamage()),x+20,yy+4,0xFFFFFFFF,true); } }
}
