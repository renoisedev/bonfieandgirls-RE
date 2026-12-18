package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public record fn(String tipKey, String bodyKey, fo topic) {
   public class_2561 body() {
      return class_2561.method_43471(this.bodyKey);
   }

   public class_2561 tip() {
      return class_2561.method_43471(this.tipKey);
   }
}
