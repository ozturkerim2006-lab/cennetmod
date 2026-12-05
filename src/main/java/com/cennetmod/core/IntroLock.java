package com.cennetmod.core;
/** Ilk gelis animasyonu kilidi: controller'lar intro bitmeden etkinlesmez; intro kesilemez/override edilemez. */
public final class IntroLock {
  private boolean introDone=false;
  public void markIntroComplete(){ introDone=true; }
  public boolean controllersEnabled(){ return introDone; }
  public boolean canInterruptIntro(){ return false; }
}
