package ru.bonfiemod.obf;

public enum th {
   EMERALD("gift_soft", 10.0F),
   DIAMOND("gift_wow", 15.0F),
   FLOWER("gift_soft", 5.0F),
   NETHERITE("gift_love", 25.0F);
   public final String anim;
   public final float mood;
   // $VF: synthetic field
   private static final th[] $VALUES = $values();

   private th(String var3, float var4) {
      this.anim = var3;
      this.mood = var4;
   }
}
