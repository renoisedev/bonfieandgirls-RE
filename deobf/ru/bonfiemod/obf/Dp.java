package ru.bonfiemod.obf;

public enum Dp {
   DANGER("danger"),
   HOME("home"),
   WHY("why"),
   EVENING("evening"),
   ABOUT_ME("about_me"),
   DREAM("dream"),
   FEAR("fear"),
   FOOD("food"),
   LONELY("lonely"),
   PLACE("place");

   // $VF: synthetic field
   private static final Dp[] $VALUES = $values();
   private final String id;
   public static final int ANSWERS = 3;

   public String recallKey(int index, String girl) {
      return this.id + (index + 1) + girl;
   }

   public String answerKey(int index) {
      return this.id + (index + 1);
   }

   private Dp(String var3) {
      this.id = var3;
   }

   public static Dp byId(String id) {
      for (Dp var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }

   public String questionKey(String girl) {
      return this.id + girl;
   }

   public String getId() {
      return this.id;
   }
}
