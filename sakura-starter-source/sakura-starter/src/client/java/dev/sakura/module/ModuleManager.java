package dev.sakura.module;
import dev.sakura.modules.*;
import java.util.*;
public final class ModuleManager {
  public static final List<Module> ALL = new ArrayList<>();
  public static void init(){
    ALL.addAll(List.of(new FpsModule(), new CpsModule(), new PingModule(), new SpeedModule(),
      new KeystrokesModule(), new ComboModule(), new ReachModule(), new ArmorModule(),
      new PotionModule(), new ToggleSprintModule(), new ZoomModule()));
    int y=6; for(Module m:ALL) if(m.isHud()){ m.y=y; y+=m.height()+4; }
  }
  @SuppressWarnings("unchecked") public static <T extends Module> T get(Class<T> c){
    for(Module m:ALL) if(c.isInstance(m)) return (T)m; return null; }
}
