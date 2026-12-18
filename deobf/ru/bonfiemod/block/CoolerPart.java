package ru.bonfiemod.block;

import net.minecraft.class_3542;

public enum CoolerPart implements class_3542 {
   SINGLE("single"),
   L0("l0"),
   L1("l1"),
   L2("l2"),
   L3("l3"),
   H0("h0"),
   H1("h1"),
   H2("h2"),
   H3("h3"),
   H4("h4"),
   H5("h5"),
   H6("h6"),
   H7("h7"),
   H8("h8");

   private final String name;

   private CoolerPart(String var3) {
      this.name = var3;
   }

   public static CoolerPart large(int slot) {
      return switch (slot) {
         case 1 -> L1;
         case 2 -> L2;
         case 3 -> L3;
         default -> L0;
      };
   }

   public static CoolerPart huge(int slot) {
      return switch (slot) {
         case 1 -> H1;
         case 2 -> H2;
         case 3 -> H3;
         case 4 -> H4;
         case 5 -> H5;
         case 6 -> H6;
         case 7 -> H7;
         case 8 -> H8;
         default -> H0;
      };
   }

   public String method_15434() {
      return this.name;
   }
}
