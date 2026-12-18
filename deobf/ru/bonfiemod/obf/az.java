package ru.bonfiemod.obf;

public record az(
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
