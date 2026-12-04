package dev.sakura.modules;
public class SpeedModule extends TextModule { private double px,pz,spd;
  public SpeedModule(){super("Speed");}
  @Override public void tick(){ if(mc.player==null)return; double dx=mc.player.getX()-px,dz=mc.player.getZ()-pz;
    spd=Math.sqrt(dx*dx+dz*dz)*20; px=mc.player.getX(); pz=mc.player.getZ(); }
  String text(){return String.format("%.2f b/s",spd);} }
