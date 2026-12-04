package dev.sakura.modules;
import dev.sakura.module.*;
public class ToggleSprintModule extends Module { public ToggleSprintModule(){super("Toggle Sprint",Category.MOVEMENT,true);}
  @Override public void tick(){ if(mc.player!=null && mc.options.forwardKey.isPressed() && !mc.player.isSneaking()
      && !mc.player.horizontalCollision && mc.player.getHungerManager().getFoodLevel()>6) mc.player.setSprinting(true); } }
