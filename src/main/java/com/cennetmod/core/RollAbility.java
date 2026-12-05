package com.cennetmod.core;
public final class RollAbility {
  public static final double DISTANCE=3.0; public static final int COOLDOWN_TICKS=80, CHARGES=1;
  public static final boolean IFRAME_DEFAULT=false; public static final double IFRAME_MAX_TEST_SECONDS=0.15;
  private int cooldownLeft=0, charges=CHARGES; private boolean rolling=false;
  public boolean canRoll(int stamina,int cost,boolean collisionClear,boolean dirValid,boolean stunned){
    return charges>0 && stamina>=cost && collisionClear && dirValid && !stunned && !rolling; }
  public void start(){ charges--; cooldownLeft=COOLDOWN_TICKS; rolling=true; }
  public void end(){ rolling=false; }
  public void tick(){ if(cooldownLeft>0 && --cooldownLeft==0) charges=CHARGES; }
  public boolean blocksUseItem(){return rolling;} public boolean blocksJump(){return rolling;} public boolean blocksSwim(){return rolling;}
  public static double clampIframe(double req,boolean testProfile){ return testProfile?Math.min(req,IFRAME_MAX_TEST_SECONDS):0.0; }
}
