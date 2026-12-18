package ru.bonfiemod.obf;

import net.minecraft.class_3542;

public enum aY implements class_3542 {
   HEAD("head"),
   FOOT("foot");
   final String name;

   aY(String var3) {
      this.name = var3;
   }

   public String method_15434() {
      return this.name;
   }
}
