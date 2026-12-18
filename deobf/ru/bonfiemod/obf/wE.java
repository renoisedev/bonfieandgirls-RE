package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumSet;
import net.minecraft.class_1263;
import net.minecraft.class_1352;
import net.minecraft.class_1533;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2387;
import net.minecraft.class_2389;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2624;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3749;
import net.minecraft.class_4262;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class wE extends class_1352 {
   private static final int ROOF_SCAN = 6;
   private static final int MIN_SCORE = 3;
   private int cooldown;
   private static final double REACH_SQ = 10.240000000000002;
   private static final int DONE_COOLDOWN = 3600;
   private static final int APPROACH_TIMEOUT = 240;
   private int approachTicks;
   private class_2338 source;
   private boolean planting;
   private static final int MOVE_R = 3;
   private static final int EMPTY_COOLDOWN = 600;
   private static final int HANDLE_TICKS = 26;
   private final GirlEntity girl;
   private static final int SEARCH_R = 7;
   private static final int MEMORY = 8;
   private static final class_2248[] POTTED = new class_2248[]{
      class_2246.field_10151,
      class_2246.field_10354,
      class_2246.field_9981,
      class_2246.field_10162,
      class_2246.field_10365,
      class_2246.field_10598,
      class_2246.field_10249,
      class_2246.field_10400,
      class_2246.field_10061,
      class_2246.field_10074,
      class_2246.field_10358,
      class_2246.field_10273,
      class_2246.field_10128,
      class_2246.field_33918
   };
   private static final int SEARCH_UP = 3;
   private int handleTicks;
   private static final int POT_CHANCE = 2;
   private static final int REPATH_INTERVAL = 10;
   private static final int ENCHANT_GUARD_R = 3;
   private int repathTimer;
   private static final int CHANCE = 4;
   private final Deque<Long> recent = new ArrayDeque<>();
   private class_2338 target;
   private static final int CANDIDATES = 14;

   private static class_2561 customName(class_1937 world, class_2338 pos) {
      return world.method_8321(pos) instanceof class_2624 var3 && var3.method_16914() ? var3.method_5797() : null;
   }

   public boolean method_6266() {
      return this.isActive()
         && this.source != null
         && (this.planting || this.target != null)
         && this.approachTicks < 240
         && isDecor(this.girl.method_37908().method_8320(this.source));
   }

   private class_2338 findSpot(class_2338 from, class_2338 home) {
      class_1937 var3 = this.girl.method_37908();
      class_2680 var4 = var3.method_8320(from);
      class_2338 var5 = null;
      int var6 = 2;

      for (int var7 = 0; var7 < 14; var7++) {
         int var8 = this.girl.method_6051().method_43048(7) - 3;
         int var9 = this.girl.method_6051().method_43048(7) - 3;
         if (var8 != 0 || var9 != 0) {
            class_2338 var10 = from.method_10069(var8, 0, var9);
            if (home.method_19771(var10, this.girl.getHomeRadius())
               && !this.recent.contains(var10.method_10063())
               && var3.method_8320(var10).method_26215()
               && var4.method_26184(var3, var10)) {
               int var11 = scoreSpot(var3, var10);
               if (var11 > var6) {
                  var6 = var11;
                  var5 = var10.method_10062();
               }
            }
         }
      }

      return var5;
   }

   public wE(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private static boolean isWindow(class_2680 state) {
      return state.method_26204() instanceof class_4262 || state.method_26204() instanceof class_2389;
   }

   private boolean isActive() {
      if (!this.girl.getFreeWill().isEnabled()) {
         return false;
      } else if (this.girl.method_24345()
         || this.girl.isLyingInBed()
         || this.girl.isDancing()
         || this.girl.hasRider()
         || this.girl.isHeldStill()
         || this.girl.method_5968() != null) {
         return false;
      } else if (this.girl.method_6113() || this.girl.getNightSleep().isBusy()) {
         return false;
      } else if (this.girl.getFreeWill().isWalkingHome()) {
         return false;
      } else {
         BonfieMode var1 = this.girl.getMode();
         if (var1 != BonfieMode.REST && var1 != BonfieMode.WANDER) {
            return false;
         } else if (!this.girl.isHomeInThisWorld()) {
            return false;
         } else {
            class_2338 var2 = this.girl.getHomePos().orElse(null);
            return var2 != null && var2.method_19771(this.girl.method_24515(), this.girl.getHomeRadius());
         }
      }
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else if (this.girl.method_6051().method_43048(4) != 0) {
         this.cooldown = 600;
         return false;
      } else {
         class_2338 var1 = this.girl.getHomePos().orElse(null);
         if (var1 == null) {
            this.cooldown = 600;
            return false;
         } else {
            var1 = xq.searchCentre(this.girl, RoomStatus.LIVING, var1);
            this.source = this.findMovable(var1);
            if (this.source == null) {
               this.cooldown = 600;
               return false;
            } else {
               this.planting = this.girl.method_37908().method_8320(this.source).method_27852(class_2246.field_10495)
                  && this.girl.method_6051().method_43048(2) == 0;
               if (this.planting) {
                  return true;
               } else {
                  this.target = this.findSpot(this.source, var1);
                  if (this.target == null) {
                     this.source = null;
                     this.cooldown = 600;
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }
      }
   }

   private static class_1799[] takeContents(class_1937 world, class_2338 pos) {
      if (!(world.method_8321(pos) instanceof class_1263 var2)) {
         return null;
      } else {
         class_1799[] var5 = new class_1799[var2.method_5439()];

         for (int var4 = 0; var4 < var2.method_5439(); var4++) {
            var5[var4] = var2.method_5438(var4);
         }

         var2.method_5448();
         return var5;
      }
   }

   public static int scoreSpot(class_1937 world, class_2338 spot) {
      if (!underRoof(world, spot)) {
         return -1;
      } else {
         class_2338 var2 = spot.method_10074();
         if (!world.method_8320(var2).method_26206(world, var2, class_2350.field_11036)) {
            return -1;
         } else {
            boolean var3 = solid(world, spot.method_10095());
            boolean var4 = solid(world, spot.method_10072());
            boolean var5 = solid(world, spot.method_10078());
            boolean var6 = solid(world, spot.method_10067());
            if (var3 && var4 && !var5 && !var6) {
               return -1;
            } else if (var5 && var6 && !var3 && !var4) {
               return -1;
            } else {
               int var7 = (var3 ? 1 : 0) + (var4 ? 1 : 0) + (var5 ? 1 : 0) + (var6 ? 1 : 0);
               if (var7 == 0) {
                  return -1;
               } else if (var7 == 4) {
                  return -1;
               } else {
                  int var8 = var7 * 3;

                  for (class_2338 var10 : class_2338.method_10097(spot.method_10069(-1, 0, -1), spot.method_10069(1, 1, 1))) {
                     class_2680 var11 = world.method_8320(var10);
                     if (var11.method_26164(class_3481.field_15495) || var11.method_26164(class_3481.field_25147)) {
                        return -1;
                     }
                  }

                  for (class_2338 var14 : class_2338.method_10097(spot.method_10069(-2, -1, -2), spot.method_10069(2, 1, 2))) {
                     if (!var14.equals(spot) && isDecor(world.method_8320(var14))) {
                        var8 += 2;
                        break;
                     }
                  }

                  for (class_2338 var15 : class_2338.method_10097(spot.method_10069(-2, 0, -2), spot.method_10069(2, 2, 2))) {
                     if (isWindow(world.method_8320(var15))) {
                        var8 += 5;
                        break;
                     }
                  }

                  return var8;
               }
            }
         }
      }
   }

   private static boolean solid(class_1937 world, class_2338 pos) {
      return world.method_8320(pos).method_26212(world, pos);
   }

   private void remember(class_2338 pos) {
      this.recent.addLast(pos.method_10063());

      while (this.recent.size() > 8) {
         this.recent.removeFirst();
      }
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.source = null;
      this.target = null;
      this.planting = false;
      this.cooldown = 3600;
   }

   private static void putContents(class_1937 world, class_2338 pos, class_1799[] items, class_2561 name) {
      class_2586 var4 = world.method_8321(pos);
      if (var4 instanceof class_1263 var5 && items != null) {
         for (int var6 = 0; var6 < Math.min(items.length, var5.method_5439()); var6++) {
            var5.method_5447(var6, items[var6]);
         }
      }

      if (var4 instanceof class_2624 var7 && name != null) {
         var7.method_17488(name);
      }

      if (var4 != null) {
         var4.method_5431();
      }
   }

   public static boolean underRoof(class_1937 world, class_2338 pos) {
      for (int var2 = 1; var2 <= 6; var2++) {
         class_2338 var3 = pos.method_10086(var2);
         if (solid(world, var3)) {
            return true;
         }
      }

      return false;
   }

   private void plantPot() {
      class_1937 var1 = this.girl.method_37908();
      if (var1.method_8320(this.source).method_27852(class_2246.field_10495)) {
         class_2248 var2 = POTTED[this.girl.method_6051().method_43048(POTTED.length)];
         var1.method_8652(this.source, var2.method_9564(), 3);
         var1.method_8396(null, this.source, class_3417.field_14846, class_3419.field_15245, 0.6F, 1.2F);
         this.remember(this.source);
         this.girl.requestAction("smell_flower");
         this.girl.getFreeWill().say("potted", SpeechPriority.AMBIENT);
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
      this.handleTicks = 0;
   }

   private static boolean hasItemFrame(class_1937 world, class_2338 pos) {
      class_238 var2 = new class_238(pos).method_1014(1.5);

      for (class_1533 var4 : world.method_8390(class_1533.class, var2, f -> true)) {
         class_2338 var5 = var4.method_6896();
         if (var5.equals(pos)) {
            return true;
         }

         for (class_2350 var9 : class_2350.values()) {
            if (var5.method_10093(var9).equals(pos)) {
               return true;
            }
         }
      }

      return false;
   }

   public void method_6268() {
      if (this.source != null && (this.planting || this.target != null)) {
         this.approachTicks++;
         class_243 var1 = class_243.method_24953(this.source);
         this.girl.method_5988().method_20248(var1.field_1352, var1.field_1351, var1.field_1350);
         if (this.girl.method_5707(var1) > 10.240000000000002) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               class_2338 var2 = xq.standingSpotNear(this.girl, this.source);
               class_243 var3 = var2 != null ? class_243.method_24953(var2) : var1;
               this.girl.method_5942().method_6337(var3.field_1352, var3.field_1351, var3.field_1350, 0.8);
            }
         } else {
            this.girl.method_5942().method_6340();
            if (this.handleTicks == 0) {
               this.girl.requestAction("pickup_item");
            }

            if (++this.handleTicks >= 26) {
               if (this.planting) {
                  this.plantPot();
               } else {
                  this.move();
               }

               this.source = null;
               this.target = null;
               this.planting = false;
            }
         }
      }
   }

   public static boolean isDecor(class_2680 state) {
      if (state.method_26164(class_3481.field_15479)) {
         return true;
      } else if (state.method_26164(class_3481.field_15470)) {
         return true;
      } else if (state.method_26164(class_3481.field_26983)) {
         return true;
      } else {
         class_2248 var1 = state.method_26204();
         return var1 != class_2246.field_16541 && var1 != class_2246.field_22110
            ? var1 == class_2246.field_10504
               || var1 == class_2246.field_10034
               || var1 == class_2246.field_16328
               || var1 == class_2246.field_10223
               || var1 == class_2246.field_42752
            : !(Boolean)state.method_11654(class_3749.field_16545);
      }
   }

   private static boolean nearEnchantingTable(class_1937 world, class_2338 pos) {
      for (class_2338 var3 : class_2338.method_10097(pos.method_10069(-3, -2, -3), pos.method_10069(3, 2, 3))) {
         if (world.method_8320(var3).method_27852(class_2246.field_10485)) {
            return true;
         }
      }

      return false;
   }

   private class_2338 findMovable(class_2338 home) {
      class_2338 var2 = this.girl.method_24515();
      class_1937 var3 = this.girl.method_37908();
      ArrayList var4 = new ArrayList();

      for (class_2338 var6 : class_2338.method_10097(var2.method_10069(-7, -3, -7), var2.method_10069(7, 3, 7))) {
         if (home.method_19771(var6, this.girl.getHomeRadius()) && !this.recent.contains(var6.method_10063())) {
            class_2680 var7 = var3.method_8320(var6);
            if (isDecor(var7) && underRoof(var3, var6) && canTake(var3, var6, var7)) {
               var4.add(var6.method_10062());
               if (var4.size() >= 16) {
                  break;
               }
            }
         }
      }

      return var4.isEmpty() ? null : (class_2338)var4.get(this.girl.method_6051().method_43048(var4.size()));
   }

   public static boolean canTake(class_1937 world, class_2338 pos, class_2680 state) {
      if (!isDecor(state)) {
         return false;
      } else {
         class_2248 var3 = state.method_26204();
         if (var3 == class_2246.field_10034 && state.method_11654(class_2281.field_10770) != class_2745.field_12569) {
            return false;
         } else {
            if (var3 == class_2246.field_10034 || var3 == class_2246.field_16328) {
               if (hasItemFrame(world, pos)) {
                  return false;
               }

               BE var4 = BE.of(world);
               if (var4 != null && !var4.ruleAt(world.method_27983(), pos).isEmpty()) {
                  return false;
               }
            }

            return var3 == class_2246.field_10223 && state.method_11654(class_2387.field_11180)
               ? false
               : var3 != class_2246.field_10504 || !nearEnchantingTable(world, pos);
         }
      }
   }

   private void move() {
      class_1937 var1 = this.girl.method_37908();
      class_2680 var2 = var1.method_8320(this.source);
      if (canTake(var1, this.source, var2) && var2.method_26184(var1, this.target)) {
         class_1799[] var3 = takeContents(var1, this.source);
         class_2561 var4 = customName(var1, this.source);
         var1.method_8650(this.source, false);
         var1.method_8652(this.target, var2, 3);
         putContents(var1, this.target, var3, var4);
         var1.method_8396(null, this.target, var2.method_26231().method_10598(), class_3419.field_15245, 0.8F, 1.0F);
         this.remember(this.source);
         this.remember(this.target);
         this.girl.requestAction("nod_smile");
         this.girl.getFreeWill().say("furniture", SpeechPriority.AMBIENT);
      }
   }
}
