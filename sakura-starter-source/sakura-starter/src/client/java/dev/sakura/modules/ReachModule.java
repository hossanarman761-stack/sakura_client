package dev.sakura.modules;
import dev.sakura.module.ModuleManager;
public class ReachModule extends TextModule { public ReachModule(){super("Reach");}
  String text(){ var c=ModuleManager.get(ComboModule.class); return String.format("%.2f blocks", c==null?0:c.reach()); } }
