package ru.bonfiemod.obf;

public enum aw {
   CAKE("cake"),
   STEAK("steak"),
   BREAD("bread"),
   GOLDEN_CARROT("golden_carrot"),
   COOKED_SALMON("cooked_salmon");
   // $VF: synthetic field
   private static final aw[] $VALUES = $values();
   private final String id;

   private aw(String var3) {
      this.id = var3;
   }

   public static aw byId(String id) {
      return aD.byId(values(), idx, STEAK);
   }

   public String getId() {
      return this.id;
   }
}
