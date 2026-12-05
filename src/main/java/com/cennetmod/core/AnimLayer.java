package com.cennetmod.core;
/** Oncelik: attack > roll > locomotion > idle. Intro hepsinin ustunde, ayri ve kilitli. */
public enum AnimLayer {
  IDLE(0,5), LOCOMOTION(1,3), ROLL(2,2), ATTACK(3,2); // priority, fadeTicks
  public final int priority, fadeTicks;
  AnimLayer(int p,int f){priority=p;fadeTicks=f;}
  public boolean canOverride(AnimLayer o){ return priority>o.priority; }
  /** Stun: ATTACK ve ROLL iptal; locomotion/idle devam. */
  public boolean cancelledByStun(){ return this==ATTACK||this==ROLL; }
}
