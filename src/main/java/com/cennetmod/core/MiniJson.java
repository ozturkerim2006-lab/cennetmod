package com.cennetmod.core;
import java.util.*; import java.util.regex.*;
/** Bagimliliksiz minimal duz-JSON okuyucu. */
public final class MiniJson {
  public static Map<String,String> flat(String json){
    Map<String,String> m=new HashMap<>();
    Matcher x=Pattern.compile("\"(\\w+)\"\\s*:\\s*(\"[^\"]*\"|\\[[^\\]]*\\]|[-\\w.]+)").matcher(json);
    while(x.find()) m.put(x.group(1), x.group(2).replace("\"","")); return m; }
}
