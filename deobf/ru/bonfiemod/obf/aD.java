package ru.bonfiemod.obf;

import java.time.DateTimeException;
import java.time.YearMonth;
import java.util.Locale;
import net.minecraft.class_2487;

public final class aD {
   public static final int MIN_AGE = 1;
   private int editAttempts;
   private int realMonth;
   private av favoriteColor;
   private ax fear;
   public static final int MIN_MONTH_DAY = 1;
   public static final int MAX_AGE = 130;
   private ay gender;
   public static final int MAX_MONTH_DAY = 30;
   private au favoriteBiome;
   private int realDay;
   private int celebratedYear;
   private boolean configured;
   public static final int MAX_NAME_LENGTH = 48;
   private long giftedWorldDay;
   private aA likesInGirl;
   private int age;
   private aB mode;
   private long pendingWorldBirthday;
   private aw favoriteFood;
   private int dayOfMonth;
   private static final String TAG = "Player";
   private long celebratedMonth;
   private String name = "";
   private at favoriteAnimal;
   private long lastCelebrated;

   public ax getFear() {
      return this.fear;
   }

   public boolean claimBirthdayScene(long worldDay) {
      if (this.pendingWorldBirthday != worldDay) {
         return false;
      } else {
         this.pendingWorldBirthday = Long.MIN_VALUE;
         return true;
      }
   }

   public void markYearlyCelebrated(int year, long epochDay) {
      this.celebratedYear = year;
      this.lastCelebrated = epochDay;
   }

   public String getName() {
      return this.name;
   }

   private boolean sameAs(az input, String normalizedName) {
      return this.name.equals(normalizedName)
         && this.age == input.age()
         && this.gender == input.gender()
         && this.mode == input.mode()
         && this.dayOfMonth == input.dayOfMonth()
         && this.realDay == input.realDay()
         && this.realMonth == input.realMonth()
         && this.favoriteColor == input.favoriteColor()
         && this.favoriteAnimal == input.favoriteAnimal()
         && this.likesInGirl == input.likesInGirl()
         && this.fear == input.fear()
         && this.favoriteBiome == input.favoriteBiome()
         && this.favoriteFood == input.favoriteFood();
   }

   public aA getLikesInGirl() {
      return this.likesInGirl;
   }

   public aw getFavoriteFood() {
      return this.favoriteFood;
   }

   public au getFavoriteBiome() {
      return this.favoriteBiome;
   }

   public boolean claimBirthdayGifts(long worldDay) {
      if (this.giftedWorldDay == worldDay) {
         return false;
      } else {
         this.giftedWorldDay = worldDay;
         return true;
      }
   }

   public int getEditAttempts() {
      return this.editAttempts;
   }

   public void unlockEdits() {
      this.editAttempts = 0;
   }

   public aC apply(az input) {
      aC var2 = this.validate(input);
      if (var2 != aC.SAVED) {
         return var2;
      } else {
         String var3 = input.name().trim();
         boolean var4 = this.configured && !this.sameAs(input, var3);
         if (var4) {
            this.editAttempts++;
         }

         this.configured = true;
         this.name = var3;
         this.age = input.age();
         this.gender = input.gender();
         this.mode = input.mode();
         this.dayOfMonth = input.dayOfMonth();
         this.realDay = input.realDay();
         this.realMonth = input.realMonth();
         this.favoriteColor = input.favoriteColor();
         this.favoriteAnimal = input.favoriteAnimal();
         this.likesInGirl = input.likesInGirl();
         this.fear = input.fear();
         this.favoriteBiome = input.favoriteBiome();
         this.favoriteFood = input.favoriteFood();
         return aC.SAVED;
      }
   }

   public at getFavoriteAnimal() {
      return this.favoriteAnimal;
   }

   public void scheduleBirthdayScene(long worldDay) {
      this.pendingWorldBirthday = worldDay;
   }

   public int getChangesLeft() {
      return Math.max(0, 2 - this.editAttempts);
   }

   private static boolean isValidName(String value) {
      return value != null && !value.trim().isEmpty() && isSafeName(value.trim());
   }

   public void writeNbt(class_2487 owner) {
      class_2487 var2 = new class_2487();
      var2.method_10556("Configured", this.configured);
      var2.method_10582("Name", this.name);
      var2.method_10569("Age", this.age);
      var2.method_10582("Gender", this.gender.getId());
      var2.method_10582("BirthdayMode", this.mode.getId());
      var2.method_10569("BirthdayDayOfMonth", this.dayOfMonth);
      var2.method_10569("BirthdayRealDay", this.realDay);
      var2.method_10569("BirthdayRealMonth", this.realMonth);
      var2.method_10582("FavoriteColor", this.favoriteColor.getId());
      var2.method_10582("FavoriteAnimal", this.favoriteAnimal.getId());
      var2.method_10582("LikesInGirl", this.likesInGirl.getId());
      var2.method_10582("Fear", this.fear.getId());
      var2.method_10582("FavoriteBiome", this.favoriteBiome.getId());
      var2.method_10582("FavoriteFood", this.favoriteFood.getId());
      var2.method_10569("DataEditAttempts", this.editAttempts);
      var2.method_10544("CelebratedMonth", this.celebratedMonth);
      var2.method_10569("CelebratedYear", this.celebratedYear);
      var2.method_10544("LastBirthdayCelebrated", this.lastCelebrated);
      var2.method_10544("PendingWorldBirthday", this.pendingWorldBirthday);
      var2.method_10544("GiftedWorldDay", this.giftedWorldDay);
      owner.method_10566("Player", var2);
   }

   public boolean isBirthdayMonth(long month) {
      return this.configured && this.mode == aB.MONTHLY && this.celebratedMonth != month;
   }

   public boolean isBirthdayYear(int year) {
      return this.configured && this.mode == aB.YEARLY && this.celebratedYear != year;
   }

   private static int clamp(int value, int min, int max, int fallback) {
      return value >= min && value <= max ? value : fallback;
   }

   public int getRealDay() {
      return this.realDay;
   }

   public long getLastCelebrated() {
      return this.lastCelebrated;
   }

   public aD() {
      this.age = 18;
      this.gender = ay.MALE;
      this.mode = aB.MONTHLY;
      this.dayOfMonth = 1;
      this.realDay = 1;
      this.realMonth = 1;
      this.favoriteColor = av.RED;
      this.favoriteAnimal = at.WOLF;
      this.likesInGirl = aA.EYES;
      this.fear = ax.CREEPER;
      this.favoriteBiome = au.FOREST;
      this.favoriteFood = aw.STEAK;
      this.celebratedMonth = Long.MIN_VALUE;
      this.celebratedYear = Integer.MIN_VALUE;
      this.pendingWorldBirthday = Long.MIN_VALUE;
      this.giftedWorldDay = Long.MIN_VALUE;
   }

   private static boolean isSafeName(String value) {
      return value.codePointCount(0, value.length()) > 48 ? false : value.codePoints().noneMatch(Character::isISOControl);
   }

   private static String sanitizeName(String value) {
      if (value == null) {
         return "";
      } else {
         String var1 = value.trim();
         if (!isSafeName(var1)) {
            var1 = var1.codePoints().anyMatch(Character::isISOControl) ? "" : var1;
            int var2 = var1.codePointCount(0, var1.length());
            if (var2 > 48) {
               var1 = var1.substring(0, var1.offsetByCodePoints(0, 48));
            }
         }

         return var1;
      }
   }

   public aB getMode() {
      return this.mode;
   }

   public boolean isConfigured() {
      return this.configured;
   }

   public boolean canEdit() {
      return !this.configured || this.editAttempts < 2;
   }

   public av getFavoriteColor() {
      return this.favoriteColor;
   }

   private static <T extends Enum<T>> T byId(T[] values, String id, T fallback) {
      if (id == null) {
         return (T)fallback;
      } else {
         String var3 = id.toLowerCase(Locale.ROOT);

         for (Enum var7 : values) {
            if (var7.name().toLowerCase(Locale.ROOT).equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof av var8 && var8.id.equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof at var9 && var9.id.equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof aA var10 && var10.id.equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof ax var11 && var11.id.equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof au var12 && var12.id.equals(var3)) {
               return (T)var7;
            }

            if (var7 instanceof aw var13 && var13.id.equals(var3)) {
               return (T)var7;
            }
         }

         return (T)fallback;
      }
   }

   public ay getGender() {
      return this.gender;
   }

   public int getRealMonth() {
      return this.realMonth;
   }

   public int getDayOfMonth() {
      return this.dayOfMonth;
   }

   public void markMonthlyCelebrated(long month, long worldDay) {
      this.celebratedMonth = month;
      this.lastCelebrated = worldDay;
   }

   private aC validate(az input) {
      if (input != null && isValidName(input.name())) {
         if (input.age() < 1 || input.age() > 130) {
            return aC.AGE;
         } else if (input.dayOfMonth() >= 1 && input.dayOfMonth() <= 30) {
            try {
               YearMonth.of(2000, input.realMonth()).atDay(input.realDay());
            } catch (DateTimeException var3) {
               return aC.REAL_DATE;
            }

            return aC.SAVED;
         } else {
            return aC.MONTH_DAY;
         }
      } else {
         return aC.NAME;
      }
   }

   public int getAge() {
      return this.age;
   }

   public boolean wouldChange(az input) {
      return input != null && (!this.configured || !this.sameAs(input, input.name() == null ? "" : input.name().trim()));
   }

   public static aD fromNbt(class_2487 owner) {
      aD var1 = new aD();
      if (!owner.method_10545("Player")) {
         return var1;
      } else {
         class_2487 var2 = owner.method_10562("Player");
         var1.configured = var2.method_10577("Configured");
         var1.name = sanitizeName(var2.method_10558("Name"));
         var1.age = clamp(var2.method_10550("Age"), 1, 130, 18);
         var1.gender = ay.byId(var2.method_10558("Gender"));
         var1.mode = aB.byId(var2.method_10558("BirthdayMode"));
         var1.dayOfMonth = clamp(var2.method_10550("BirthdayDayOfMonth"), 1, 30, 1);
         var1.realDay = clamp(var2.method_10550("BirthdayRealDay"), 1, 31, 1);
         var1.realMonth = clamp(var2.method_10550("BirthdayRealMonth"), 1, 12, 1);
         var1.favoriteColor = av.byId(var2.method_10558("FavoriteColor"));
         var1.favoriteAnimal = at.byId(var2.method_10558("FavoriteAnimal"));
         var1.likesInGirl = aA.byId(var2.method_10558("LikesInGirl"));
         var1.fear = ax.byId(var2.method_10558("Fear"));
         var1.favoriteBiome = au.byId(var2.method_10558("FavoriteBiome"));
         var1.favoriteFood = aw.byId(var2.method_10558("FavoriteFood"));
         var1.editAttempts = Math.max(0, var2.method_10550("DataEditAttempts"));
         var1.celebratedMonth = var2.method_10545("CelebratedMonth") ? var2.method_10537("CelebratedMonth") : Long.MIN_VALUE;
         var1.celebratedYear = var2.method_10545("CelebratedYear") ? var2.method_10550("CelebratedYear") : Integer.MIN_VALUE;
         var1.lastCelebrated = var2.method_10537("LastBirthdayCelebrated");
         var1.pendingWorldBirthday = var2.method_10545("PendingWorldBirthday") ? var2.method_10537("PendingWorldBirthday") : Long.MIN_VALUE;
         var1.giftedWorldDay = var2.method_10545("GiftedWorldDay") ? var2.method_10537("GiftedWorldDay") : Long.MIN_VALUE;
         return var1;
      }
   }

   public az toInput() {
      return new az(
         this.name,
         this.age,
         this.gender,
         this.mode,
         this.dayOfMonth,
         this.realDay,
         this.realMonth,
         this.favoriteColor,
         this.favoriteAnimal,
         this.likesInGirl,
         this.fear,
         this.favoriteBiome,
         this.favoriteFood
      );
   }
}
