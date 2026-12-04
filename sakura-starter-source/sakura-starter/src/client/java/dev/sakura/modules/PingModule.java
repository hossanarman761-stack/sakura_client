package dev.sakura.modules;
public class PingModule extends TextModule { public PingModule(){super("Ping");}
  String text(){ var n=mc.getNetworkHandler(); var e=(n!=null&&mc.player!=null)?n.getPlayerListEntry(mc.player.getUuid()):null;
    return (e==null?0:e.getLatency())+" ms"; } }
