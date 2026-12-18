package ru.bonfiemod.obf;

import net.minecraft.class_2540;

public class gg {
   public final int entityId;
   public final boolean configured;
   public final String name;
   public final int age;
   public final ay gender;
   public final aB mode;
   public final int dayOfMonth;
   public final int realDay;
   public final int realMonth;
   public final av favoriteColor;
   public final at favoriteAnimal;
   public final aA likesInGirl;
   public final ax fear;
   public final au favoriteBiome;
   public final aw favoriteFood;
   public final int changesLeft;
   public final boolean canEdit;
   public gg(int entityId, boolean configured, String name, int age, ay gender, aB mode, int dayOfMonth, int realDay, int realMonth, av favoriteColor, at favoriteAnimal, aA likesInGirl, ax fear, au favoriteBiome, aw favoriteFood, int changesLeft, boolean canEdit) { this.entityId = entityId; this.configured = configured; this.name = name; this.age = age; this.gender = gender; this.mode = mode; this.dayOfMonth = dayOfMonth; this.realDay = realDay; this.realMonth = realMonth; this.favoriteColor = favoriteColor; this.favoriteAnimal = favoriteAnimal; this.likesInGirl = likesInGirl; this.fear = fear; this.favoriteBiome = favoriteBiome; this.favoriteFood = favoriteFood; this.changesLeft = changesLeft; this.canEdit = canEdit; }
   public int entityId() { return this.entityId; }
   public boolean configured() { return this.configured; }
   public String name() { return this.name; }
   public int age() { return this.age; }
   public ay gender() { return this.gender; }
   public aB mode() { return this.mode; }
   public int dayOfMonth() { return this.dayOfMonth; }
   public int realDay() { return this.realDay; }
   public int realMonth() { return this.realMonth; }
   public av favoriteColor() { return this.favoriteColor; }
   public at favoriteAnimal() { return this.favoriteAnimal; }
   public aA likesInGirl() { return this.likesInGirl; }
   public ax fear() { return this.fear; }
   public au favoriteBiome() { return this.favoriteBiome; }
   public aw favoriteFood() { return this.favoriteFood; }
   public int changesLeft() { return this.changesLeft; }
   public boolean canEdit() { return this.canEdit; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gg)) return false; gg o = (gg) other; return entityId == o.entityId && configured == o.configured && java.util.Objects.equals(name, o.name) && age == o.age && java.util.Objects.equals(gender, o.gender) && java.util.Objects.equals(mode, o.mode) && dayOfMonth == o.dayOfMonth && realDay == o.realDay && realMonth == o.realMonth && java.util.Objects.equals(favoriteColor, o.favoriteColor) && java.util.Objects.equals(favoriteAnimal, o.favoriteAnimal) && java.util.Objects.equals(likesInGirl, o.likesInGirl) && java.util.Objects.equals(fear, o.fear) && java.util.Objects.equals(favoriteBiome, o.favoriteBiome) && java.util.Objects.equals(favoriteFood, o.favoriteFood) && changesLeft == o.changesLeft && canEdit == o.canEdit; }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, configured, name, age, gender, mode, dayOfMonth, realDay, realMonth, favoriteColor, favoriteAnimal, likesInGirl, fear, favoriteBiome, favoriteFood, changesLeft, canEdit); }
   @Override public String toString() { return "gg[" + "entityId=" + entityId + ", " + "configured=" + configured + ", " + "name=" + name + ", " + "age=" + age + ", " + "gender=" + gender + ", " + "mode=" + mode + ", " + "dayOfMonth=" + dayOfMonth + ", " + "realDay=" + realDay + ", " + "realMonth=" + realMonth + ", " + "favoriteColor=" + favoriteColor + ", " + "favoriteAnimal=" + favoriteAnimal + ", " + "likesInGirl=" + likesInGirl + ", " + "fear=" + fear + ", " + "favoriteBiome=" + favoriteBiome + ", " + "favoriteFood=" + favoriteFood + ", " + "changesLeft=" + changesLeft + ", " + "canEdit=" + canEdit + "]"; }

   public static gg read(class_2540 buf) {
      return new gg(
         buf.readInt(),
         buf.readBoolean(),
         buf.method_10800(48),
         buf.method_10816(),
         ay.byId(buf.method_10800(16)),
         aB.byId(buf.method_10800(16)),
         buf.method_10816(),
         buf.method_10816(),
         buf.method_10816(),
         av.byId(buf.method_10800(20)),
         at.byId(buf.method_10800(20)),
         aA.byId(buf.method_10800(20)),
         ax.byId(buf.method_10800(20)),
         au.byId(buf.method_10800(20)),
         aw.byId(buf.method_10800(20)),
         buf.method_10816(),
         buf.readBoolean()
      );
   }
}
