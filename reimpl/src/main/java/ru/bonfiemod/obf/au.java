package ru.bonfiemod.obf;

public enum au {
   JUNGLE("jungle"),
   FOREST("forest"),
   BEACH("beach"),
   TAIGA("taiga"),
   PLAINS("plains");
   final String id;

   public String getId() {
      return this.id;
   }

   public static au byId(String id) {
      return aD.byId(values(), id, FOREST);
   }

   au(String var3) {
      this.id = var3;
   }
}
