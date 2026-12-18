package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;
import net.minecraft.class_2520;
import ru.bonfiemod.obf.Ed;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class Dg {
   final GirlEntity girl;
   static final int GROWTH = 3;
   static final int TALKS_FIRST = 30;
   int aboutHerNext;
   static final int RIDE_MUSIC_FIRST = 9600;
   int talksNext = 30;
   static final int CURIOUS_FIRST = 12;
   int talks;
   int rideMusicNext;
   int aboutHer;
   int rideMusicTicks;

   public Dg(GirlEntity girl) {
      this.aboutHerNext = 12;
      this.rideMusicNext = 9600;
      this.girl = girl;
   }

   public void onTalk(class_1657 player, boolean aboutHer) {
      this.talks++;
      if (aboutHer) {
         this.aboutHer++;
      }

      if (this.aboutHer >= this.aboutHerNext) {
         this.aboutHerNext *= 3;
         this.note(player, MemoryKind.CURIOUS, "curious", 6.0F);
      } else {
         if (this.talks >= this.talksNext) {
            this.talksNext *= 3;
            this.note(player, MemoryKind.TALKS, "talks", 4.0F);
         }
      }
   }

   public int getRideMusicTicks() {
      return this.rideMusicTicks;
   }

   public int getAboutHer() {
      return this.aboutHer;
   }

   public int getTalks() {
      return this.talks;
   }

   public static boolean isAboutHer(String category) {
      if (category == null) {
         return false;
      } else {
         String var1 = category;
         int var2 = category.indexOf(95);
         if (var2 >= 0) {
            var1 = category.substring(var2 + 1);
         }
         return switch (var1) {
            case "status", "life", "features", "dreams" -> true;
            case "recipes", "bakery", "fails", "sea", "treasure", "code", "cozy", "wisdom", "music" -> true;
            default -> false;
         };
      }
   }

   public void onRideMusicTick(class_1657 player) {
      this.rideMusicTicks++;
      if (this.rideMusicTicks >= this.rideMusicNext) {
         this.rideMusicNext *= 3;
         this.note(player, MemoryKind.RIDE_MUSIC, "ride_music", 5.0F);
      }
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      var2.method_10569("Talks", this.talks);
      var2.method_10569("AboutHer", this.aboutHer);
      var2.method_10569("RideMusic", this.rideMusicTicks);
      var2.method_10569("TalksNext", this.talksNext);
      var2.method_10569("AboutHerNext", this.aboutHerNext);
      var2.method_10569("RideMusicNext", this.rideMusicNext);
      nbt.method_10566("BonfieAttention", var2);
   }

   void note(class_1657 class_16572, MemoryKind memoryKind, String string, float f) {
        this.girl.remember(memoryKind);
        String callSite = ("bonfie.notice." + ((String)string) + "." + (ci.girlId(this.girl)) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2")};
        String callSite2 = ("notice/" + ((String)string));
        this.girl.sayTo(class_16572, co.pick(this.girl, (String)((Object)callSite2), stringArray), SpeechPriority.REACTION, (String)((Object)callSite2));
        Ed.onPositiveInteraction(this.girl, f);
        this.girl.setMoodReason(MoodReason.TOGETHER);
    }

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("BonfieAttention")) {
         class_2487 var2 = nbt.method_10562("BonfieAttention");
         this.talks = var2.method_10550("Talks");
         this.aboutHer = var2.method_10550("AboutHer");
         this.rideMusicTicks = var2.method_10550("RideMusic");
         this.talksNext = Math.max(30, var2.method_10550("TalksNext"));
         this.aboutHerNext = Math.max(12, var2.method_10550("AboutHerNext"));
         this.rideMusicNext = Math.max(9600, var2.method_10550("RideMusicNext"));
      }
   }
}
