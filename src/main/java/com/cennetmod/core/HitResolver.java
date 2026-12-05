package com.cennetmod.core;
import java.util.*; import java.util.function.*;
/** Sunucu hit dogrulamasi: yalniz ACTIVE_HIT, max 30 aday, mesafe+aci+gorus+tur. (Prototip: yatay koni; OBB/SAT adapter'da.) */
public final class HitResolver {
  public record Target(int id,double x,double y,double z,boolean validType){}
  public static List<Integer> resolve(CombatStateMachine sm,WeaponDef w,double ax,double ay,double az,double yawDeg,
      List<Target> aabbCandidates, BiPredicate<Target,double[]> lineOfSight, Set<Integer> alreadyHit){
    if(!sm.hitWindowOpen()) return List.of();
    List<Target> c=new ArrayList<>(aabbCandidates);
    c.sort(Comparator.comparingDouble(t->d2(t,ax,ay,az)));
    if(c.size()>w.maxCandidates()) c=c.subList(0,w.maxCandidates());
    double yaw=Math.toRadians(yawDeg), fx=-Math.sin(yaw), fz=Math.cos(yaw), half=Math.toRadians(w.angleDeg()/2);
    List<Integer> hits=new ArrayList<>();
    for(Target t:c){
      if(!t.validType()||alreadyHit.contains(t.id())) continue;
      double dx=t.x()-ax,dz=t.z()-az,d=Math.hypot(dx,dz);
      if(d>w.range()) continue;
      if(d>1e-6 && Math.acos(Math.max(-1,Math.min(1,(dx*fx+dz*fz)/d)))>half) continue;
      if(!lineOfSight.test(t,new double[]{ax,ay,az})) continue;
      hits.add(t.id()); }
    return hits; }
  private static double d2(Target t,double x,double y,double z){double a=t.x()-x,b=t.y()-y,c=t.z()-z;return a*a+b*b+c*c;}
}
