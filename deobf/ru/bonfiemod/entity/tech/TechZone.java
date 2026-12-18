package ru.bonfiemod.entity.tech;

public enum TechZone {
   HEAD("head"),
   BODY("body"),
   LEGS("legs"),
   ARMS("arms");

   private final String id;

   private TechZone(String var3) {
      this.id = var3;
   }

   public String id() {
      return this.id;
   }

   public String nameKey() {
      return "bonfie.tech_ui.zone." + this.id;
   }

   public String descriptionKey() {
      return "bonfie.tech_ui.zone." + this.id + ".desc";
   }

   public TechFault[] faults() {
      TechFault[] var1 = TechFault.values();
      TechFault[] var2 = new TechFault[3];
      int var3 = 0;

      for (TechFault var7 : var1) {
         if (var7.zone() == this) {
            var2[var3++] = var7;
         }
      }

      return var2;
   }
}
