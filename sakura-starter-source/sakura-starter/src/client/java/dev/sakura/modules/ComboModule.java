package dev.sakura.modules;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.LivingEntity; import net.minecraft.util.ActionResult;
public class ComboModule extends TextModule { private int combo; private int lastHurt; private double lastReach;
  public ComboModule(){ super("Combo");
    AttackEntityCallback.EVENT.register((p,w,h,e,hit)->{ if(w.isClient()&&e instanceof LivingEntity){
      combo++; lastReach=p.getEyePos().distanceTo(e.getBoundingBox().raycast(p.getEyePos(),p.getEyePos().add(p.getRotationVec(1).multiply(6))).orElse(e.getPos())); }
      return ActionResult.PASS; }); }
  @Override public void tick(){ if(mc.player==null)return; int h=mc.player.hurtTime; if(h>lastHurt) combo=0; lastHurt=h; }
  String text(){return combo+" Combo";} public double reach(){return lastReach;} }
