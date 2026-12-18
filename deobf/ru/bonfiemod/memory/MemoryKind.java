package ru.bonfiemod.memory;

public enum MemoryKind {
   FIRST_MEETING("first_meeting", 10),
   CAVE("cave", 4),
   RAID("raid", 7),
   NETHER("nether", 6),
   END("end", 8),
   RESCUE("rescue", 8),
   GIFT("gift", 3),
   ACHIEVEMENT("achievement", 3),
   ABANDONED("abandoned", 5),
   BOSS("boss", 9),
   DRAGON("dragon", 10),
   RIDE("ride", 4),
   SLEEP("sleep", 5),
   CLOSE_CALL("close_call", 6),
   FIRST_DIAMOND("first_diamond", 8),
   PLAYER_DEATH("player_death", 7),
   NO_DEATHS("no_deaths", 4),
   WISH("wish", 8),
   TOGETHER_WEEK("together_week", 5),
   TOGETHER_FORTNIGHT("together_fortnight", 6),
   TOGETHER_MONTH("together_month", 8),
   TOGETHER_HUNDRED("together_hundred", 10),
   NIGHT_HORDE("night_horde", 7),
   DEEP_MINING("deep_mining", 5),
   STORM("storm", 4),
   NETHERITE("netherite", 8),
   ELYTRA("elytra", 8),
   TOTEM("totem", 6),
   TALKS("talks", 6),
   CURIOUS("curious", 7),
   RIDE_MUSIC("ride_music", 5),
   BIRTHDAY("birthday", 9),
   SURVIVAL("survival", 9),
   JUBILEE("jubilee", 10);

   private final String id;
   private final int weight;

   private MemoryKind(String var3, int var4) {
      this.id = var3;
      this.weight = var4;
   }

   public String getId() {
      return this.id;
   }

   public int getWeight() {
      return this.weight;
   }

   public String lineKey(String girl, int index) {
      return "bonfie.memory." + this.id + "." + girl + "." + index;
   }

   public static int lineVariants(String girlId) {
      return switch (girlId) {
         case "nyx", "skelliga", "kaboom" -> 1;
         default -> 2;
      };
   }

   public static MemoryKind byId(String id) {
      for (MemoryKind var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }
}
