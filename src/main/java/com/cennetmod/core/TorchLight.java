package com.cennetmod.core;
/** Duz koridorda Manhattan mesafesi: d=0..3 -> 14,13,12,11; d>=4 -> 0. */
public final class TorchLight { public static int contribution(int d){ return d>=0&&d<=3 ? 14-d : 0; } }
