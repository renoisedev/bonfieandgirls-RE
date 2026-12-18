package ru.bonfiemod.obf;

public class az {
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
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof az)) return false; az o = (az) other; return java.util.Objects.equals(name, o.name) && age == o.age && java.util.Objects.equals(gender, o.gender) && java.util.Objects.equals(mode, o.mode) && dayOfMonth == o.dayOfMonth && realDay == o.realDay && realMonth == o.realMonth && java.util.Objects.equals(favoriteColor, o.favoriteColor) && java.util.Objects.equals(favoriteAnimal, o.favoriteAnimal) && java.util.Objects.equals(likesInGirl, o.likesInGirl) && java.util.Objects.equals(fear, o.fear) && java.util.Objects.equals(favoriteBiome, o.favoriteBiome) && java.util.Objects.equals(favoriteFood, o.favoriteFood); }
   @Override public int hashCode() { return java.util.Objects.hash(name, age, gender, mode, dayOfMonth, realDay, realMonth, favoriteColor, favoriteAnimal, likesInGirl, fear, favoriteBiome, favoriteFood); }
   @Override public String toString() { return "az[" + "name=" + name + ", " + "age=" + age + ", " + "gender=" + gender + ", " + "mode=" + mode + ", " + "dayOfMonth=" + dayOfMonth + ", " + "realDay=" + realDay + ", " + "realMonth=" + realMonth + ", " + "favoriteColor=" + favoriteColor + ", " + "favoriteAnimal=" + favoriteAnimal + ", " + "likesInGirl=" + likesInGirl + ", " + "fear=" + fear + ", " + "favoriteBiome=" + favoriteBiome + ", " + "favoriteFood=" + favoriteFood + "]"; }

   public az(
      String name,
      int age,
      ay gender,
      aB mode,
      int dayOfMonth,
      int realDay,
      int realMonth,
      av favoriteColor,
      at favoriteAnimal,
      aA likesInGirl,
      ax fear,
      au favoriteBiome,
      aw favoriteFood
   ) {
      gender = gender == null ? ay.MALE : gender;
      mode = mode == null ? aB.MONTHLY : mode;
      favoriteColor = favoriteColor == null ? av.RED : favoriteColor;
      favoriteAnimal = favoriteAnimal == null ? at.WOLF : favoriteAnimal;
      likesInGirl = likesInGirl == null ? aA.EYES : likesInGirl;
      fear = fear == null ? ax.CREEPER : fear;
      favoriteBiome = favoriteBiome == null ? au.FOREST : favoriteBiome;
      favoriteFood = favoriteFood == null ? aw.STEAK : favoriteFood;
      this.name = name;
      this.age = age;
      this.gender = gender;
      this.mode = mode;
      this.dayOfMonth = dayOfMonth;
      this.realDay = realDay;
      this.realMonth = realMonth;
      this.favoriteColor = favoriteColor;
      this.favoriteAnimal = favoriteAnimal;
      this.likesInGirl = likesInGirl;
      this.fear = fear;
      this.favoriteBiome = favoriteBiome;
      this.favoriteFood = favoriteFood;
   }
}
