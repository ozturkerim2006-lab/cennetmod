package com.cennetmod.core;
/** Sunucu otoriteli: IDLE -> UPSWING -> ACTIVE_HIT -> RECOVERY (tick bazli). */
public final class CombatStateMachine {
  public enum State { IDLE, UPSWING, ACTIVE_HIT, RECOVERY }
  private final WeaponDef w; private State state=State.IDLE; private int t=0, combo=0, sinceEnd=Integer.MAX_VALUE;
  public CombatStateMachine(WeaponDef w){this.w=w;}
  public State state(){return state;} public int comboIndex(){return combo;}
  public boolean tryStart(int stamina){
    if(stamina<w.stamina()) return false;
    if(state==State.IDLE){ combo = sinceEnd<=w.comboWindow() ? (combo+1)%w.comboLen() : 0; }
    else if(state==State.RECOVERY && t>=w.recovery()-w.comboWindow()){ combo=(combo+1)%w.comboLen(); }
    else return false;
    state=State.UPSWING; t=0; return true; }
  public void tick(){
    if(state==State.IDLE){ if(sinceEnd<Integer.MAX_VALUE) sinceEnd++; return; }
    t++;
    switch(state){
      case UPSWING -> { if(t>=w.upswing()){state=State.ACTIVE_HIT;t=0;} }
      case ACTIVE_HIT -> { if(t>=w.active()){state=State.RECOVERY;t=0;} }
      case RECOVERY -> { if(t>=w.recovery()){state=State.IDLE;t=0;sinceEnd=0;} }
      default -> {}
    } }
  public boolean hitWindowOpen(){ return state==State.ACTIVE_HIT; }
  public boolean rollMayCancel(){ return state==State.RECOVERY && t>=w.rollCancelFrom(); }
  public void forceCancel(){ state=State.IDLE; t=0; sinceEnd=Integer.MAX_VALUE; }
}
