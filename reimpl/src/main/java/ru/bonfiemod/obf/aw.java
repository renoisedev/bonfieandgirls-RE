package ru.bonfiemod.obf;

public enum aw {
   CAKE("cake"),
   STEAK("steak"),
   BREAD("bread"),
   GOLDEN_CARROT("golden_carrot"),
   COOKED_SALMON("cooked_salmon");
   final String id;

   aw(String var3) {
      this.id = var3;
   }

   public static aw byId(String id) {
      return aD.byId(values(), id, STEAK);
   }

   public String getId() {
      return this.id;
   }
}
