package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;

public final class Dg {
   private final GirlEntity girl;
   private static final int GROWTH = 3;
   private static final int TALKS_FIRST = 30;
   private int aboutHerNext;
   private static final int RIDE_MUSIC_FIRST = 9600;
   private int talksNext = 30;
   private static final int CURIOUS_FIRST = 12;
   private int talks;
   private int rideMusicNext;
   private int aboutHer;
   private int rideMusicTicks;

   public Dg(GirlEntity girl) {
      this.aboutHerNext = 12;
      this.rideMusicNext = 9600;
      this.girl = girlx;
   }

   public void onTalk(class_1657 player, boolean aboutHer) {
      this.talks++;
      if (aboutHerx) {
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

   private void note(class_1657 player, MemoryKind kind, String id, float mood) {
      this.girl.remember(kind);
      String var5 = id + ci.girlId(this.girl);
      String[] var6 = new String[]{
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var5),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var5)
      };
      String var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","notice/">(id);
      this.girl.sayTo(player, co.pick(this.girl, var7, var6), SpeechPriority.REACTION, var7);
      Ed.onPositiveInteraction(this.girl, mood);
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
