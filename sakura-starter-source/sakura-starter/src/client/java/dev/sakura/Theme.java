package dev.sakura;
public final class Theme {
  public static final int PINK=0xFFFF8FB8, DEEP_PINK=0xFFE0457B, PURPLE=0xFF9D6BFF,
    BLACK=0xCC0B0710, PANEL=0xE6140C1C, WHITE=0xFFFFFFFF, MUTED=0xFFB8A6C4;
  public static int pulse(int a,int b,double t){ t=(Math.sin(t)+1)/2; int r=0;
    for(int s=16;s>=0;s-=8){int x=(a>>s)&255,y=(b>>s)&255; r|=(int)(x+(y-x)*t)<<s;} return 0xFF000000|r; }
}
