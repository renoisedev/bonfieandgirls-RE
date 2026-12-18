package ru.bonfiemod.entity;

public enum BonfieOutfit {
   DEFAULT((byte)0, null, "bonfie.outfit.1", "bonfie.outfit.2", 0.0F, 0.0F, 0.0F, 0.0F),
   GREEN((byte)1, "green", "bonfie.outfit.3", "bonfie.outfit.4", 120.0F, 0.7F, 0.3F, 0.46F),
   BLACK((byte)2, "black", "bonfie.outfit.5", "bonfie.outfit.6", 230.0F, 0.16F, 0.06F, 0.21F),
   BLUE((byte)3, "blue", "bonfie.outfit.7", "bonfie.outfit.8", 222.0F, 0.72F, 0.22F, 0.6F),
   YELLOW((byte)4, "yellow", "bonfie.outfit.9", "bonfie.outfit.10", 48.0F, 0.85F, 0.55F, 0.95F),
   PINK((byte)5, "pink", "bonfie.outfit.11", "bonfie.outfit.12", 338.0F, 0.42F, 0.62F, 0.95F),
   WHITE((byte)6, "white", "bonfie.outfit.13", "bonfie.outfit.14", 230.0F, 0.06F, 0.66F, 0.97F);

   private final byte id;
   private final String suffix;
   private final String nameBonfie;
   private final String nameFrenni;
   private final float hue;
   private final float sat;
   private final float lo;
   private final float hi;

   private BonfieOutfit(byte var3, String var4, String var5, String var6, float var7, float var8, float var9, float var10) {
      this.id = var3;
      this.suffix = var4;
      this.nameBonfie = var5;
      this.nameFrenni = var6;
      this.hue = var7;
      this.sat = var8;
      this.lo = var9;
      this.hi = var10;
   }

   public byte getId() {
      return this.id;
   }

   public String getSuffix() {
      return this.suffix;
   }

   public float getHue() {
      return this.hue;
   }

   public float getSaturation() {
      return this.sat;
   }

   public float getValueLo() {
      return this.lo;
   }

   public float getValueHi() {
      return this.hi;
   }

   public String getDisplayName(boolean frenni) {
      return frenni ? this.nameFrenni : this.nameBonfie;
   }

   public static BonfieOutfit byId(byte id) {
      for (BonfieOutfit var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return DEFAULT;
   }

   public BonfieOutfit next() {
      return values()[(this.ordinal() + 1) % values().length];
   }
}
