package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3922;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.uv;

public class uZ extends class_1352 {
   static final int WATCH_TICKS = 80;
   static final int CHANCE = 5;
   class_1297 animal;
   static final int APPROACH_TIMEOUT = 200;
   class_2338 campfire;
   int cooldown;
   static final int LINE_CHANCE = 3;
   static final double FOLLOW_LEASH_SQ = 196.0;
   int repathTimer;
   final GirlEntity bonfie;
   static final int DONE_COOLDOWN = 2400;
   static final int EMPTY_COOLDOWN = 300;
   int watchTicks;
   static final double REACH_SQ = 3.5;
   static final Set<class_1299<?>> CURIOUS_ANIMALS = Set.of(
      class_1299.field_17943,
      class_1299.field_6146,
      class_1299.field_28315,
      class_1299.field_6113,
      class_1299.field_6104,
      class_1299.field_20346,
      class_1299.field_6087,
      class_1299.field_16281,
      class_1299.field_6081,
      class_1299.field_6055,
      class_1299.field_37419,
      class_1299.field_38384,
      class_1299.field_30052,
      class_1299.field_6143,
      class_1299.field_6047,
      class_1299.field_23214,
      class_1299.field_28402
   );
   static final int SEARCH_R = 10;
   int approachTicks;
   static final int REPATH_INTERVAL = 10;
   static final double LOSE_SQ = 400.0;

   class_1297 findAnimal() {
      List<net.minecraft.class_1297> var1 = this.bonfie
         .method_37908()
         .method_8333(
            this.bonfie,
            this.bonfie.method_5829().method_1014(10.0),
            e -> e.method_5805() && CURIOUS_ANIMALS.contains(e.method_5864()) && this.bonfie.getAttentionMemory().isFresh(uv.token("animal", e))
         );
      return var1.isEmpty() ? null : (class_1297)var1.get(this.bonfie.method_6051().method_43048(var1.size()));
   }

   class_2338 findCampfire() {
      class_2338 var1 = this.bonfie.method_24515();

      for (class_2338 var3 : class_2338.method_10097(var1.method_10069(-10, -3, -10), var1.method_10069(10, 3, 10))) {
         class_2680 var4 = this.bonfie.method_37908().method_8320(var3);
         if (var4.method_26204() instanceof class_3922 && (Boolean)var4.method_11654(class_3922.field_17352)) {
            class_2338 var5 = var3.method_10062();
            if (this.bonfie.getAttentionMemory().isFresh(uv.token("campfire", var5))) {
               return var5;
            }
         }
      }

      return null;
   }

   static class_243 center(class_2338 pos) {
      return new class_243(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
   }

   public void method_6268() {
      class_243 var1 = this.animal != null ? this.animal.method_19538() : (this.campfire != null ? center(this.campfire) : null);
      if (var1 != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_20248(var1.field_1352, var1.field_1351 + 0.5, var1.field_1350);
         if (this.bonfie.method_5707(var1) > 3.5) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6337(var1.field_1352, var1.field_1351, var1.field_1350, 0.75);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            if (this.watchTicks == 0) {
               this.arrive();
            }

            if (++this.watchTicks >= 80) {
               this.animal = null;
               this.campfire = null;
            }
         }
      }
   }

   boolean isActive() {
      if (this.bonfie.isLyingInBed()
         || this.bonfie.method_24345()
         || this.bonfie.isDancing()
         || this.bonfie.hasRider()
         || this.bonfie.isHeldStill()
         || this.bonfie.method_5968() != null) {
         return false;
      } else if (this.bonfie.isWanderLife()) {
         return true;
      } else {
         BonfieMode var1 = this.bonfie.getMode();
         if (var1 != BonfieMode.FOLLOW) {
            return false;
         } else {
            class_1309 var2 = this.bonfie.method_35057();
            return var2 != null && this.bonfie.method_5858(var2) < 196.0;
         }
      }
   }

   String pickAnimalGesture() {
      return switch (this.bonfie.method_6051().method_43048(3)) {
         case 0 -> "wave";
         case 1 -> "look_around";
         default -> "nod_smile";
      };
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else if (this.bonfie.method_6051().method_43048(5) != 0) {
         this.cooldown = 300;
         return false;
      } else {
         this.animal = this.findAnimal();
         if (this.animal == null) {
            this.campfire = this.findCampfire();
         }

         if (this.animal == null && this.campfire == null) {
            this.cooldown = 300;
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
      this.watchTicks = 0;
   }

   public boolean method_6266() {
      if (!this.isActive() || this.approachTicks >= 200) {
         return false;
      } else {
         return this.animal != null
            ? this.animal.method_5805() && this.bonfie.method_5858(this.animal) < 400.0
            : this.campfire != null && this.bonfie.method_5707(center(this.campfire)) < 400.0;
      }
   }

   public uZ(GirlEntity bonfie) {
      this.bonfie = bonfie;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   void arrive() {
        boolean bl = this.animal == null;
        this.bonfie.getAttentionMemory().note(bl ? uv.token("campfire", this.campfire) : uv.token("animal", this.animal));
        this.bonfie.requestAction(bl ? "warm_hands" : this.pickAnimalGesture());
        if (bl) {
            this.bonfie.triggerWarmBlushFace(60);
        }
        if (this.bonfie.method_6051().method_43048(3) != 0) {
            return;
        }
        Object object = this.bonfie.method_35057();
        if (!(object instanceof class_1657)) {
            return;
        }
        class_1657 class_16572 = (class_1657)object;
        object = bl ? "campfire" : "animal";
        String string = ci.girlId(this.bonfie);
        String callSite = ("bonfie.curiosity." + ((String)object) + "." + (string) + ".");
        String[] stringArray = new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2"), (((String)((Object)callSite)) + "3")};
        String callSite2 = ("curiosity/" + ((String)object));
        String string2 = co.pick(this.bonfie, (String)((Object)callSite2), stringArray);
        this.bonfie.sayTo(class_16572, string2, SpeechPriority.AMBIENT, (String)((Object)callSite2));
    }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.animal = null;
      this.campfire = null;
      this.cooldown = 2400;
   }
}
