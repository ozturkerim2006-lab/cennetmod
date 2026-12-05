package com.cennetmod.core;
import java.util.*;
public record WeaponDef(String id,double range,double angleDeg,int upswing,int active,int recovery,
    double damageMul,double knockback,int stamina,int maxCandidates,int comboWindow,int rollCancelFrom,int comboLen){
  public static WeaponDef parse(String json){
    Map<String,String> m=MiniJson.flat(json);
    int combo=m.get("combo_attacks").split(",").length;
    return new WeaponDef(m.get("weapon_id"),Double.parseDouble(m.get("attack_range")),Double.parseDouble(m.get("angle_degrees")),
      Integer.parseInt(m.get("upswing_ticks")),Integer.parseInt(m.get("active_hit_ticks")),Integer.parseInt(m.get("recovery_ticks")),
      Double.parseDouble(m.get("damage_multiplier")),Double.parseDouble(m.get("knockback")),Integer.parseInt(m.get("stamina_cost")),
      Integer.parseInt(m.get("max_candidates")),Integer.parseInt(m.get("combo_window_ticks")),Integer.parseInt(m.get("roll_cancel_from_recovery_tick")),combo);
  }
}
