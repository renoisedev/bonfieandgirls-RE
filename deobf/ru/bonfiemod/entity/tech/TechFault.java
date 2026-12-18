package ru.bonfiemod.entity.tech;

public enum TechFault {
   MEMORY("memory"),
   SPEECH("speech"),
   VISION("vision"),
   REACTOR("reactor"),
   HEART("heart"),
   COOLING("cooling"),
   PRESSURE("pressure"),
   BALANCE("balance"),
   JOINT("joint"),
   GEARS("gears"),
   SERVO("servo"),
   WIRING("wiring");

   private final String id;
   public static final int COUNT = 12;

   private TechFault(String var3) {
      this.id = var3;
   }

   public String id() {
      return this.id;
   }

   public int bit() {
      return 1 << this.ordinal();
   }

   public TechZone zone() {
      return TechZone.values()[this.ordinal() / 3];
   }

   public String nameKey() {
      return "bonfie.tech_ui.fault." + this.id;
   }

   public String brokenKey() {
      return "bonfie.tech_ui.fault." + this.id + ".broken";
   }

   public String hintKey() {
      return "bonfie.tech_ui.fault." + this.id + ".hint";
   }

   public String doneKey() {
      return "bonfie.tech.fault." + this.id + ".done";
   }

   public static TechFault byId(int ordinal) {
      TechFault[] var1 = values();
      return ordinal >= 0 && ordinal < var1.length ? var1[ordinal] : null;
   }
}
