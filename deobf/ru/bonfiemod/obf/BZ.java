package ru.bonfiemod.obf;

public enum BZ {
   CHOCOLATE("chocolate", 10),
   POPPER("popper", 15),
   TEA("tea", 20),
   WHISTLE("whistle", 10),
   CANDY("candy", 5);

   private final int festivity;
   // $VF: synthetic field
   private static final BZ[] $VALUES = $values();
   private final String id;

   private BZ(String var3, int var4) {
      this.id = var3;
      this.festivity = var4;
   }

   public int getFestivity() {
      return this.festivity;
   }

   public String getId() {
      return this.id;
   }
}
