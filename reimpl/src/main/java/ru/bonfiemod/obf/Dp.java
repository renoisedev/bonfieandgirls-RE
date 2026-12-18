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

   final String id;
   public static final int ANSWERS = 3;

   public String recallKey(int n, String string) {
        return ("bonfie.recall." + ((String)this.id) + "." + ((int)(n + 1)) + "." + (string));
    }

   public String answerKey(int n) {
        return ("bonfie.answer." + ((String)this.id) + "." + ((int)(n + 1)));
    }

   Dp(String var3) {
      this.id = var3;
   }

   public static Dp byId(String id) {
      for (Dp var4 : values()) {
         if (var4.id.equals(id)) {
            return var4;
         }
      }

      return null;
   }

   public String questionKey(String string) {
        return ("bonfie.question." + ((String)this.id) + "." + (string));
    }

   public String getId() {
      return this.id;
   }
}
