package dev.sakura.gui;
import dev.sakura.Theme; import dev.sakura.module.*;
import net.minecraft.client.gui.DrawContext; import net.minecraft.client.gui.screen.Screen; import net.minecraft.client.gui.widget.TextFieldWidget; import net.minecraft.client.gui.Click; import net.minecraft.text.Text;
public class ClickGui extends Screen { private TextFieldWidget search; private Module drag; private int dx,dy;
  public ClickGui(){super(Text.literal("SAKURA"));}
  @Override protected void init(){ search=new TextFieldWidget(textRenderer,width/2-80,14,160,16,Text.literal("Search")); search.setPlaceholder(Text.literal("Search modules...")); addDrawableChild(search); }
  private int px(Category c){ return 20+c.ordinal()*130; }
  @Override public void render(DrawContext c,int mx,int my,float d){
    c.fill(0,0,width,height,0x99000000);
    // HUD preview so modules can be dragged
    for(Module m:ModuleManager.ALL) if(m.isHud()&&m.enabled) m.renderHud(c);
    super.render(c,mx,my,d);
    c.drawText(textRenderer,"SAKURA \u2740",8,height-14,Theme.pulse(Theme.PINK,Theme.PURPLE,System.currentTimeMillis()/500.0),true);
    String q=search.getText().toLowerCase();
    for(Category cat:Category.values()){ int x=px(cat)+60,y=44;
      c.fill(x,y,x+120,y+18,Theme.DEEP_PINK); c.drawText(textRenderer,cat.name(),x+6,y+5,Theme.WHITE,true); y+=18;
      for(Module m:ModuleManager.ALL){ if(m.category!=cat||!m.name.toLowerCase().contains(q)) continue;
        c.fill(x,y,x+120,y+16,Theme.PANEL); c.fill(x,y,x+2,y+16,m.enabled?Theme.PINK:Theme.MUTED);
        c.drawText(textRenderer,m.name,x+8,y+4,m.enabled?Theme.PINK:Theme.WHITE,false); y+=16; } }
    c.drawText(textRenderer,"Left-click: toggle | Right-drag a HUD element: move it",width/2-130,height-14,Theme.MUTED,false); }
  @Override public boolean mouseClicked(Click click,boolean dbl){
    if(super.mouseClicked(click,dbl)) return true; double mx=click.x(),my=click.y(); String q=search.getText().toLowerCase();
    for(Category cat:Category.values()){ int x=px(cat)+60,y=62;
      for(Module m:ModuleManager.ALL){ if(m.category!=cat||!m.name.toLowerCase().contains(q)) continue;
        if(mx>=x&&mx<x+120&&my>=y&&my<y+16){ if(click.button()==0) m.toggle(); return true; } y+=16; } }
    if(click.button()==1) for(Module m:ModuleManager.ALL) if(m.isHud()&&m.enabled&&mx>=m.x&&mx<m.x+m.width()&&my>=m.y&&my<m.y+m.height()){ drag=m; dx=(int)mx-m.x; dy=(int)my-m.y; return true; }
    return false; }
  @Override public boolean mouseDragged(Click click,double ox,double oy){ if(drag!=null){ drag.x=(int)click.x()-dx; drag.y=(int)click.y()-dy; return true;} return super.mouseDragged(click,ox,oy); }
  @Override public boolean mouseReleased(Click click){ drag=null; return super.mouseReleased(click); }
}
