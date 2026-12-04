package dev.sakura.modules;
public class FpsModule extends TextModule { public FpsModule(){super("FPS");}
  String text(){return mc.getCurrentFps()+" FPS";} }
