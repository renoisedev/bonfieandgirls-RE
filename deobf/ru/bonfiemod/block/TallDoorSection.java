package ru.bonfiemod.block;

import net.minecraft.class_3542;

public enum TallDoorSection implements class_3542 {
   LOWER("lower"),
   MIDDLE("middle"),
   UPPER("upper");

   private final String name;

   private TallDoorSection(String var3) {
      this.name = var3;
   }

   public String method_15434() {
      return this.name;
   }

   public TallDoorSection above() {
      return this == UPPER ? null : values()[this.ordinal() + 1];
   }

   public TallDoorSection below() {
      return this == LOWER ? null : values()[this.ordinal() - 1];
   }
}
