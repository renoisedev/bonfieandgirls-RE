package ru.bonfiemod.obf;

import net.minecraft.class_2540;

public class gj {
   public final int entityId;
   public final byte stage;
   public final String ownerName;
   public final int age;
   public final int girlAgeMonths;
   public final av favoriteColor;
   public final at favoriteAnimal;
   public final boolean hasMemory;
   public final byte choice;
   public final boolean playerBirthday;
   public final int facts;
   public gj(int entityId, byte stage, String ownerName, int age, int girlAgeMonths, av favoriteColor, at favoriteAnimal, boolean hasMemory, byte choice, boolean playerBirthday, int facts) { this.entityId = entityId; this.stage = stage; this.ownerName = ownerName; this.age = age; this.girlAgeMonths = girlAgeMonths; this.favoriteColor = favoriteColor; this.favoriteAnimal = favoriteAnimal; this.hasMemory = hasMemory; this.choice = choice; this.playerBirthday = playerBirthday; this.facts = facts; }
   public int entityId() { return this.entityId; }
   public byte stage() { return this.stage; }
   public String ownerName() { return this.ownerName; }
   public int age() { return this.age; }
   public int girlAgeMonths() { return this.girlAgeMonths; }
   public av favoriteColor() { return this.favoriteColor; }
   public at favoriteAnimal() { return this.favoriteAnimal; }
   public boolean hasMemory() { return this.hasMemory; }
   public byte choice() { return this.choice; }
   public boolean playerBirthday() { return this.playerBirthday; }
   public int facts() { return this.facts; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gj)) return false; gj o = (gj) other; return entityId == o.entityId && stage == o.stage && java.util.Objects.equals(ownerName, o.ownerName) && age == o.age && girlAgeMonths == o.girlAgeMonths && java.util.Objects.equals(favoriteColor, o.favoriteColor) && java.util.Objects.equals(favoriteAnimal, o.favoriteAnimal) && hasMemory == o.hasMemory && choice == o.choice && playerBirthday == o.playerBirthday && facts == o.facts; }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, stage, ownerName, age, girlAgeMonths, favoriteColor, favoriteAnimal, hasMemory, choice, playerBirthday, facts); }
   @Override public String toString() { return "gj[" + "entityId=" + entityId + ", " + "stage=" + stage + ", " + "ownerName=" + ownerName + ", " + "age=" + age + ", " + "girlAgeMonths=" + girlAgeMonths + ", " + "favoriteColor=" + favoriteColor + ", " + "favoriteAnimal=" + favoriteAnimal + ", " + "hasMemory=" + hasMemory + ", " + "choice=" + choice + ", " + "playerBirthday=" + playerBirthday + ", " + "facts=" + facts + "]"; }

   public static gj read(class_2540 buf) {
      return new gj(
         buf.readInt(),
         buf.readByte(),
         buf.method_10800(48),
         buf.method_10816(),
         buf.method_10816(),
         av.byId(buf.method_10800(20)),
         at.byId(buf.method_10800(20)),
         buf.readBoolean(),
         buf.readByte(),
         buf.readBoolean(),
         buf.method_10816()
      );
   }
}
