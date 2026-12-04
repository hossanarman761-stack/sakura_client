package dev.sakura.modules;
import org.lwjgl.glfw.GLFW; import java.util.ArrayDeque;
public class CpsModule extends TextModule {
  private final ArrayDeque<Long> l=new ArrayDeque<>(), r=new ArrayDeque<>(); private boolean pl,pr;
  public CpsModule(){super("CPS");}
  String text(){ poll(); return l.size()+" | "+r.size()+" CPS"; }
  private void poll(){ long w=mc.getWindow().getHandle(), n=System.currentTimeMillis();
    boolean a=GLFW.glfwGetMouseButton(w,0)==1, b=GLFW.glfwGetMouseButton(w,1)==1;
    if(a&&!pl) l.add(n); if(b&&!pr) r.add(n); pl=a; pr=b;
    while(!l.isEmpty()&&n-l.peek()>1000) l.poll(); while(!r.isEmpty()&&n-r.peek()>1000) r.poll(); }
}
