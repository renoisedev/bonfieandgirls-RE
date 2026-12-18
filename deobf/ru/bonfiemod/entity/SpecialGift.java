package ru.bonfiemod.entity;

public enum SpecialGift {
   TRINKET(0.5F),
   USEFUL(2.0F),
   PRECIOUS(5.0F),
   LEGENDARY(9.0F),
   RELIC(15.0F);

   public final float affection;

   private SpecialGift(float var3) {
      this.affection = var3;
   }
}
