package ru.bonfiemod.mood;

public enum MoodReason {
   NONE("none", false),
   GIFT("gift", true),
   PETTED("petted", true),
   TOGETHER("together", true),
   HURT("hurt", false),
   LONELY("lonely", false),
   RAIN("rain", false),
   STORM("storm", false),
   REFUSED("refused", false),
   SCARED("scared", false);

   final String id;
   final boolean good;

   MoodReason(String var3, boolean var4) {
      this.id = var3;
      this.good = var4;
   }

   public String getId() {
      return this.id;
   }

   public boolean isGood() {
      return this.good;
   }

   public String lineKey(String girl) {
      return "bonfie.mood_reason." + this.id + "." + girl;
   }

   public static MoodReason byId(String id) {
      for (MoodReason var4 : values()) {
         if (var4.id.equals(id)) {
            return var4;
         }
      }

      return NONE;
   }
}
