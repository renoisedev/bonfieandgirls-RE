package ru.bonfiemod.obf;

import net.minecraft.class_2487;

public final class aJ {
   private long lastFireworkTick;
   private long lastFestivityHour;
   private aK phase;
   private int autoHat;
   private int fireworkShows;
   private int sweetsGiven;
   private final long creationDay;
   private int giftsGiven;
   private long activeDay = Long.MIN_VALUE;
   private long lastCelebratedMonth;
   private boolean hatBonusGiven;
   private int whistleUses;
   private int celebrations;
   private final int birthdayDay;
   private int decorations;
   private int festivity;
   private boolean cakePlaced;
   private boolean receivedGift;

   public long getActiveDay() {
      return this.activeDay;
   }

   private boolean needsStart(long month) {
      return this.lastCelebratedMonth != month;
   }

   public void noteSweet() {
      this.sweetsGiven++;
   }

   private void start(long day, long month) {
      this.lastCelebratedMonth = month;
      this.activeDay = day;
      this.festivity = 30;
      this.phase = aK.MORNING_PENDING;
      this.lastFestivityHour = Long.MIN_VALUE;
      this.receivedGift = false;
      this.autoHat = 0;
      this.hatBonusGiven = false;
      this.lastFireworkTick = Long.MIN_VALUE;
      this.whistleUses = 0;
      this.decorations = 0;
      this.cakePlaced = false;
      this.sweetsGiven = 0;
      this.giftsGiven = 0;
      this.fireworkShows = 0;
   }

   public int getFireworkShows() {
      return this.fireworkShows;
   }

   public void noteGift() {
      this.giftsGiven++;
   }

   private void endExpired() {
      this.activeDay = Long.MIN_VALUE;
      this.festivity = 0;
      this.phase = aK.NONE;
      this.lastFestivityHour = Long.MIN_VALUE;
   }

   public int getGiftsGiven() {
      return this.giftsGiven;
   }

   public void noteFireworks() {
      this.fireworkShows++;
   }

   private aJ(long creationDay, int birthdayDay, long lastCelebratedMonth) {
      this.phase = aK.NONE;
      this.lastFestivityHour = Long.MIN_VALUE;
      this.lastFireworkTick = Long.MIN_VALUE;
      this.creationDay = creationDayx;
      this.birthdayDay = birthdayDayx;
      this.lastCelebratedMonth = lastCelebratedMonthx;
   }

   public int getFestivity() {
      return this.festivity;
   }

   private boolean shouldDecayAt(long hour) {
      if (this.phase == aK.DAY && this.lastFestivityHour != hour) {
         this.lastFestivityHour = hour;
         return true;
      } else {
         return false;
      }
   }

   private void writeNbt(class_2487 out) {
      out.method_10544("CreationDay", this.creationDay);
      out.method_10569("BirthdayDay", this.birthdayDay);
      out.method_10544("LastCelebratedMonth", this.lastCelebratedMonth);
      out.method_10544("ActiveDay", this.activeDay);
      out.method_10569("Festivity", this.festivity);
      out.method_10582("Phase", this.phase.name());
      out.method_10569("Celebrations", this.celebrations);
      out.method_10544("LastFestivityHour", this.lastFestivityHour);
      out.method_10556("ReceivedGift", this.receivedGift);
      out.method_10569("AutoHat", this.autoHat);
      out.method_10556("HatBonus", this.hatBonusGiven);
      out.method_10569("WhistleUses", this.whistleUses);
      out.method_10569("Decorations", this.decorations);
      out.method_10556("CakePlaced", this.cakePlaced);
      out.method_10569("SweetsGiven", this.sweetsGiven);
      out.method_10569("GiftsGiven", this.giftsGiven);
      out.method_10569("FireworkShows", this.fireworkShows);
   }

   public int getSweetsGiven() {
      return this.sweetsGiven;
   }

   public void finishEvening() {
      if (this.phase == aK.EVENING_SCENE) {
         this.phase = aK.FINISHED;
         this.celebrations++;
      }
   }

   public boolean isHatBonusGiven() {
      return this.hatBonusGiven;
   }

   private void beginMorning() {
      this.phase = aK.MORNING_SCENE;
   }

   public int getDecorations() {
      return this.decorations;
   }

   public int getBirthdayDay() {
      return this.birthdayDay;
   }

   public int getWhistleUses() {
      return this.whistleUses;
   }

   private void finishMorning(long hour) {
      if (this.phase == aK.MORNING_SCENE || this.phase == aK.MORNING_PENDING) {
         this.phase = aK.DAY;
         this.lastFestivityHour = hour;
      }
   }

   public void addFestivity(int amount) {
      this.festivity = Math.max(0, Math.min(100, this.festivity + amount));
      if (amount > 0) {
         this.receivedGift = true;
      }
   }

   public boolean isCakePlaced() {
      return this.cakePlaced;
   }

   private static aJ fromNbt(class_2487 in) {
      aJ var1 = new aJ(in.method_10537("CreationDay"), aM.clampDay(in.method_10550("BirthdayDay")), in.method_10537("LastCelebratedMonth"));
      var1.activeDay = in.method_10545("ActiveDay") ? in.method_10537("ActiveDay") : Long.MIN_VALUE;
      var1.festivity = Math.max(0, Math.min(100, in.method_10550("Festivity")));
      var1.phase = aK.byId(in.method_10558("Phase"));
      var1.celebrations = Math.max(0, in.method_10550("Celebrations"));
      var1.lastFestivityHour = in.method_10545("LastFestivityHour") ? in.method_10537("LastFestivityHour") : Long.MIN_VALUE;
      var1.receivedGift = in.method_10577("ReceivedGift");
      var1.autoHat = Math.max(0, Math.min(5, in.method_10550("AutoHat")));
      var1.hatBonusGiven = in.method_10577("HatBonus");
      var1.whistleUses = Math.max(0, in.method_10550("WhistleUses"));
      var1.decorations = Math.max(0, in.method_10550("Decorations"));
      var1.cakePlaced = in.method_10577("CakePlaced");
      var1.sweetsGiven = Math.max(0, in.method_10550("SweetsGiven"));
      var1.giftsGiven = Math.max(0, in.method_10550("GiftsGiven"));
      var1.fireworkShows = Math.max(0, in.method_10550("FireworkShows"));
      return var1;
   }

   public int getAutoHat() {
      return this.autoHat;
   }

   public long getCreationDay() {
      return this.creationDay;
   }

   public void beginEvening() {
      if (this.phase == aK.DAY || this.phase == aK.MORNING_PENDING) {
         this.phase = aK.EVENING_SCENE;
      }
   }

   public int getCelebrations() {
      return this.celebrations;
   }

   public int ageInMonths(long worldDay) {
      return Math.max(1, (int)(aM.monthOf(worldDay) - aM.monthOf(this.creationDay)));
   }

   private boolean applyIdlePenalty() {
      if (this.receivedGift) {
         return false;
      } else {
         this.addFestivity(-15);
         return true;
      }
   }

   public aK getPhase() {
      return this.phase;
   }
}
