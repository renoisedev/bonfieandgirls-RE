package ru.bonfiemod.obf;

public enum Ge {
   FEET("feet", 2),
   BACK_HUG("back_hug", 1),
   SIDE_KISS("side_kiss", 3);
   // $VF: synthetic field
   private static final Ge[] $VALUES = $values();
   public final String id;
   public final byte code;

   public static Ge byCode(int code) {
      for (Ge var4 : values()) {
         if (var4.code == codex) {
            return var4;
         }
      }

      return null;
   }

   private Ge(String var3, int var4) {
      this.id = var3;
      this.code = (byte)var4;
   }
}
