package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class fn {
   public final String tipKey;
   public final String bodyKey;
   public final fo topic;
   public fn(String tipKey, String bodyKey, fo topic) { this.tipKey = tipKey; this.bodyKey = bodyKey; this.topic = topic; }
   public String tipKey() { return this.tipKey; }
   public String bodyKey() { return this.bodyKey; }
   public fo topic() { return this.topic; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fn)) return false; fn o = (fn) other; return java.util.Objects.equals(tipKey, o.tipKey) && java.util.Objects.equals(bodyKey, o.bodyKey) && java.util.Objects.equals(topic, o.topic); }
   @Override public int hashCode() { return java.util.Objects.hash(tipKey, bodyKey, topic); }
   @Override public String toString() { return "fn[" + "tipKey=" + tipKey + ", " + "bodyKey=" + bodyKey + ", " + "topic=" + topic + "]"; }

   public class_2561 body() {
      return class_2561.method_43471(this.bodyKey);
   }

   public class_2561 tip() {
      return class_2561.method_43471(this.tipKey);
   }
}
