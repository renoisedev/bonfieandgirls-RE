package ru.bonfiemod.obf;

public enum BZ {
   CHOCOLATE("chocolate", 10),
   POPPER("popper", 15),
   TEA("tea", 20),
   WHISTLE("whistle", 10),
   CANDY("candy", 5);

   final int festivity;
   final String id;

   BZ(String var3, int var4) {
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
