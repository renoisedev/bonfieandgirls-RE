package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.class_11;
import net.minecraft.class_1313;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2244;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_2344;
import net.minecraft.class_2350;
import net.minecraft.class_2354;
import net.minecraft.class_2356;
import net.minecraft.class_2362;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2473;
import net.minecraft.class_2482;
import net.minecraft.class_2510;
import net.minecraft.class_2513;
import net.minecraft.class_2521;
import net.minecraft.class_2544;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2756;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3830;
import net.minecraft.class_4262;
import net.minecraft.class_5800;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;
import ru.bonfiemod.entity.BonfieMode;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1922;
import net.minecraft.class_2374;
import net.minecraft.class_2394;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.BI;
import ru.bonfiemod.obf.BL;
import ru.bonfiemod.obf.BM;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.b;
import ru.bonfiemod.obf.tV;
import ru.bonfiemod.obf.tX;
import ru.bonfiemod.obf.tp;
import ru.bonfiemod.obf.tx;
import ru.bonfiemod.obf.vR;
import ru.bonfiemod.obf.vT;
import ru.bonfiemod.obf.vU;
import ru.bonfiemod.obf.wE;
import ru.bonfiemod.obf.wV;
import ru.bonfiemod.obf.xq;

public class vV extends class_1352 {
   int cooldown;
   boolean asked;
   static final double SPEED_SWEEP = 0.33;
   static final int MOP_UP_TICKS = 49;
   int fxLastSound;
   int fxStart;
   static final double STUCK_PROGRESS = 0.6;
   static final int MOP_HARD_ONE_IN = 4;
   static final double SPOUT_UP = 1.47;
   static final int OWN_GAP_EXTRA = 7200;
   int unreachable;
   static final float KNEEL_TURN_STEP = 4.0F;
   static final double SPEED_KNEEL = 0.3;
   static final double KNEEL_MEASURED = 0.49;
   static final int MOP_KNEEL = 2;
   boolean sneezed;
   static final double LOW_TOP_MIN = 0.85;
   static final int STAGE_EXTRA = 1600;
   static final int CLIP_BLEND = GirlEntity.movementBlendTicks(false);
   static final int RESUME_WINDOW = 800;
   static final double SPOUT_FORWARD = 1.34;
   static final int OWN_GAP = 6000;
   static final int MOP_MIN_KNEEL = 222;
   final boolean forRequests;
   static final float KNEEL_TURN_FROM = 35.0F;
   float kneelYaw;
   long ownNext;
   static final int[] DUST_PER_KIND = new int[]{5, 4, 4};
   int alignTicks;
   long pausedAt;
   static final int SWEEP_TURN_TICKS = 30;
   int index;
   static final float KNEEL_STEER_STEP = 2.5F;
   static final int MAX_SURFACES = 24;
   static final int STUCK_TICKS = 40;
   byte chore;
   int kneelWork;
   static final int MOP_SCRUB_TICKS = CLIP_BLEND + 76;
   int tightUntil;
   boolean fxWasMoving;
   boolean finishing;
   static final int MAX_PLANTS = 32;
   long deadline;
   int kneelTicks;
   int settleTicks;
   static final double BOX_TOP_MAX = 0.95;
   static final double[] KNEEL_BODY_F = new double[]{0.4, 0.9, 1.4, 1.92};
   final ArrayDeque<Byte> stages = new ArrayDeque<>();
   static final boolean DEBUG = Boolean.getBoolean("bonfie.choreDebug");
   static final int STAGE_MIN = 800;
   final List<vU> plan;
   int failsInRow;
   double windowDist;
   int kneelTurnDir;
   static final double[][] KNEEL_FEET = new double[][]{{-0.68, -0.25}, {-0.68, 0.25}};
   static final double[][] KNEEL_CLOTH = new double[][]{{0.7, -0.78}, {0.7, 0.78}, {1.45, -0.6}, {1.45, 0.6}};
   static final double SPOUT_RIGHT = 0.12;
   static final int STRIDE = 2;
   static final int MOP_RISING = 3;
   static final double[] KNEEL_BODY_H = new double[]{0.4, 1.0, 1.58};
   static final int MOP_STAND = 0;
   static final int MAX_CELLS = 1400;
   int mopPhase;
   int workTicks;
   static final int MOP_DOWN = 1;
   static final int HOUSE_RADIUS = 20;
   static final int ROW_FAILS = 3;
   static final int POUR_FROM = 14;
   static final double SPEED_WALK = 0.5;
   static final int MOP_DOWN_TICKS = 155;
   static final double LAYOUT_REACH = 48.0;
   static final double KNEEL_REACH = 3.2;
   static final int OWN_FIRST = 1800;
   boolean hardScrub;
   static final int WIPE_TICKS = 120;
   int approach;
   static final int OWN_HOME_REACH = 32;
   static final int WATER_TICKS = 55;
   static final int APPROACH_TIMEOUT = 200;
   int repath;
   byte fxWork;
   static final int EMPTY_COOLDOWN = 1200;
   final GirlEntity girl;
   int riseUntil;
   static final int MAX_WALLS = 5;
   static final int POUR_TO = 42;
   static final double[] KNEEL_BODY_S = new double[]{-0.38, 0.38};
   static final int REPATH = 10;

   void tickKneel(vU step) {
      this.kneelWork++;
      class_1937 var2 = this.girl.method_37908();
      class_243 var3 = step.stand();
      double var4 = var3.field_1352 - this.girl.method_23317();
      double var6 = var3.field_1350 - this.girl.method_23321();
      double var8 = Math.hypot(var4, var6);
      float var10 = var8 > 0.001 ? yawTo(var4, var6) : this.kneelYaw;
      float var11 = class_3532.method_15393(var10 - this.kneelYaw);
      if (var8 < 0.4 || var8 < 0.9 && Math.abs(var11) > 70.0F) {
         this.tickKneelHold();
         if (!step.rowEnd()) {
            this.next(false);
         } else {
            if (this.workTicks == 0) {
               this.hardScrub = this.girl.method_6051().method_43048(4) == 0;
            }

            this.girl.setWorkAnim((byte)(this.hardScrub ? 22 : 17));
            if (++this.workTicks >= (this.hardScrub ? 167 + CLIP_BLEND : MOP_SCRUB_TICKS)) {
               this.next(false);
            }
         }
      } else if (!(Math.abs(var3.field_1351 - this.girl.method_23318()) > 0.5) && !(var8 > 3.2)) {
         if (var8 > 0.9 && Math.abs(var11) > 35.0F) {
            if (this.kneelTurnDir == 0) {
               this.kneelTurnDir = kneelTurn(var2, this.girl.method_19538(), this.kneelYaw, var10);
               if (this.kneelTurnDir == 0) {
                  if (this.kneelOwed()) {
                     this.scrubInPlace();
                  } else {
                     this.rise();
                  }

                  return;
               }
            }

            float var21 = this.kneelTurnDir > 0 ? (var11 >= 0.0F ? var11 : var11 + 360.0F) : (var11 <= 0.0F ? -var11 : 360.0F - var11);
            this.kneelYaw = class_3532.method_15393(this.kneelYaw + this.kneelTurnDir * Math.min(4.0F, var21));
            this.tickKneelHold();
            this.girl.setWorkAnim((byte)18);
            this.windowDist = -1.0;
         } else {
            this.kneelTurnDir = 0;
            float var12 = wV.approachCourse(this.kneelYaw, var10, 2.5F);
            double var13 = var12 * (float) (Math.PI / 180.0);
            double var15 = -Math.sin(var13);
            double var17 = Math.cos(var13);
            if (!kneelClear(var2, this.girl.method_19538().method_1031(var15 * 0.3, 0.0, var17 * 0.3), var12)) {
               if (this.kneelOwed()) {
                  this.scrubInPlace();
               } else {
                  this.rise();
               }
            } else {
               this.kneelYaw = var12;
               this.holdKneelYaw();
               double var19 = Math.max(0.8, var8);
               this.girl.method_5942().method_6340();
               this.girl
                  .method_5962()
                  .method_6239(this.girl.method_23317() + var15 * var19, this.girl.method_23318(), this.girl.method_23321() + var17 * var19, this.kneelSpeed());
               this.girl.setWorkAnim((byte)18);
               this.mopEffects();
               if (this.windowDist < 0.0) {
                  this.windowDist = var8;
                  this.approach = 0;
               }

               if (++this.approach % 40 == 0) {
                  if (this.windowDist - var8 < Math.min(0.36, this.windowDist * 0.5)) {
                     if (this.kneelOwed()) {
                        this.windowDist = -1.0;
                        this.scrubInPlace();
                        return;
                     }

                     this.rise();
                     this.skip("stuck-knees");
                     return;
                  }

                  this.windowDist = var8;
               }
            }
         }
      } else {
         if (this.kneelOwed()) {
            this.scrubInPlace();
         } else {
            this.rise();
         }
      }
   }

   class_243 dustStand(vR s) {
      int var2 = dustKind(s.work());
      String var3 = this.girl.rigId();
      class_243 var4 = new class_243(s.dir().method_10148(), 0.0, s.dir().method_10165());
      class_243 var5 = new class_243(var4.field_1350, 0.0, -var4.field_1352);
      class_243 var6 = class_243.method_24955(s.cell()).method_1019(var4.method_1021(0.5));
      float var7 = tx.face(var3, var2);
      float var8 = tx.left(var3, var2);

      for (double var12 : new double[]{0.0, 0.08, 0.16, 0.24}) {
         for (double var17 : new double[]{1.0, 0.6, 0.3, 0.0}) {
            class_243 var19 = var6.method_1020(var4.method_1021(var7 + var12)).method_1019(var5.method_1021(var8 * var17));
            if (this.canDustFrom(var19)) {
               return var19;
            }
         }
      }

      return class_243.method_24955(s.cell());
   }

   static boolean isPlant(class_2680 s) {
      class_2248 var1 = s.method_26204();
      if (var1 instanceof class_2362 var2) {
         return var2.method_16231() != class_2246.field_10124;
      } else {
         return var1 instanceof class_2521
            ? s.method_11654(class_2521.field_10929) == class_2756.field_12607
            : var1 instanceof class_2356
               || var1 instanceof class_2473
               || var1 instanceof class_2302
               || var1 instanceof class_2513
               || var1 instanceof class_3830
               || var1 instanceof class_5800;
      }
   }

   static boolean clearCached(class_1937 world, class_2338 cell, float heading, Map<Long, Boolean> cache) {
      long var4 = cell.method_10063() * 31L + Math.round(class_3532.method_15393(heading) / 90.0F);
      return cache.computeIfAbsent(var4, k -> kneelClear(world, class_243.method_24955(cell), heading));
   }

   public boolean method_6264() {
      if (this.riseUntil > 0 && this.girl.field_6012 >= this.riseUntil) {
         this.riseUntil = 0;
         if (this.girl.getChore() == 4 && !this.girl.isRisingFromKnees()) {
            this.girl.setChore((byte)0);
            this.girl.setWorkAnim((byte)0);
         }
      }

      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (this.girl.getMode() != BonfieMode.REST) {
         if (this.chore != 0 || this.girl.getRequestedChore() != 0) {
            this.reset();
         }

         return false;
      } else if (!this.active()) {
         return false;
      } else {
         long var1 = this.girl.method_37908().method_8510();
         byte var3 = this.girl.getRequestedChore();
         boolean var4 = var3 != 0 && (!this.asked || this.chore != var3);
         if (!this.girl.isRisingFromKnees() || !var4 && this.riseUntil > this.girl.field_6012 && this.chore == 4) {
            if (var4 || this.chore == 0 || this.index >= this.plan.size() || this.pausedAt < 0L || !this.asked && var1 - this.pausedAt >= 800L) {
               if (!this.forRequests) {
                  if (var3 != 0) {
                     return false;
                  }
               } else if (var3 == 0) {
                  return false;
               }

               if (var3 != 0) {
                  if (!this.plan(var3, true)) {
                     this.girl.setRequestedChore((byte)0);
                     this.cooldown = 1200;
                     return false;
                  } else {
                     return true;
                  }
               } else if (!this.girl.choresOnOwn()) {
                  return false;
               } else {
                  class_2338 var5 = this.girl.getHomePos().orElse(null);
                  if (var5 != null && var5.method_19771(this.girl.method_24515(), 32.0)) {
                     if (this.ownNext < 0L) {
                        this.ownNext = var1 + (DEBUG ? 100 : 1800);
                        return false;
                     } else if (var1 < this.ownNext) {
                        return false;
                     } else {
                        this.stages.clear();
                        this.stages.addAll(List.of((byte)5, (byte)1, (byte)2, (byte)3, (byte)4));

                        while (!this.stages.isEmpty()) {
                           if (this.plan(this.stages.poll(), false)) {
                              return true;
                           }
                        }

                        this.ownNext = var1 + 3000L;
                        this.cooldown = 1200;
                        return false;
                     }
                  } else {
                     return false;
                  }
               }
            } else {
               this.deadline = this.deadline + (var1 - this.pausedAt);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   List<vU> dustRoute(Set<class_2338> floor) {
      ArrayList<vU> var2 = new ArrayList();

      for (vR var4 : dustSpots(this.girl, floor)) {
         int var5 = CLIP_BLEND + 48 * (2 + this.girl.method_6051().method_43048(2));
         var2.add(new vU(this.dustStand(var4), var4.target(), var5, true, 0, false, var4.work(), dustHeading(var4.dir())));
      }

      ArrayList var13 = new ArrayList();
      class_243 var14 = this.girl.method_19538();
      int var15 = 0;

      while (!var2.isEmpty()) {
         vU var6 = null;
         double var7 = Double.MAX_VALUE;

         for (vU var10 : var2) {
            double var11 = var10.stand().method_1025(var14);
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }

         var2.remove(var6);
         var13.add(new vU(var6.stand(), var6.target(), var6.cycles(), true, var15++, false, var6.work(), var6.heading()));
         var14 = var6.stand();
      }

      return var13;
   }

   public static List<class_2338> surfaces(GirlEntity girl, Set<class_2338> floor) {
      return scanAround(girl, floor, vV::isSurface, 24);
   }

   static int kneelTurn(class_1937 world, class_243 at, float from, float to) {
      float var4 = class_3532.method_15393(to - from);
      int var5 = var4 >= 0.0F ? 1 : -1;

      for (int var9 : new int[]{var5, -var5}) {
         float var10 = var9 == var5 ? Math.abs(var4) : 360.0F - Math.abs(var4);
         boolean var11 = true;

         for (float var12 = 10.0F; var12 < var10 + 10.0F && var11; var12 += 10.0F) {
            var11 = kneelClear(world, at, from + var9 * Math.min(var12, var10));
         }

         if (var11) {
            return var9;
         }
      }

      return 0;
   }

   static int clearCount(class_1937 world, List<class_2338> run, boolean reverse, Map<Long, Boolean> cache) {
      if (run.size() < 2) {
         return 0;
      } else {
         float var4 = runHeading(run, reverse);
         int var5 = 0;

         for (class_2338 var7 : run) {
            if (clearCached(world, var7, var4, cache)) {
               var5++;
            }
         }

         return var5;
      }
   }

   static List<class_2338> scanAround(GirlEntity girl, Set<class_2338> floor, vT test, int limit) {
      class_1937 var4 = girl.method_37908();
      HashSet<net.minecraft.class_2338> var5 = new HashSet();
      ArrayList<net.minecraft.class_2338> var6 = new ArrayList();

      for (class_2338 var8 : floor) {
         for (class_2350 var10 : class_2353.field_11062) {
            for (int var11 = 0; var11 <= 1; var11++) {
               class_2338 var12 = var8.method_10093(var10).method_10086(var11);
               if (var5.add(var12) && test.test(var4.method_8320(var12))) {
                  var6.add(var12.method_10062());
                  if (var6.size() >= limit) {
                     return var6;
                  }
               }
            }
         }
      }

      return var6;
   }

   static boolean isFloor(class_2680 s) {
      return !isSurface(s)
         && !isPlant(s)
         && !(s.method_26204() instanceof class_2244)
         && !(s.method_26204() instanceof class_2354)
         && !(s.method_26204() instanceof class_2544);
   }

   void beginStep() {
      this.approach = 0;
      this.unreachable = 0;
      this.repath = 0;
      this.workTicks = 0;
      this.settleTicks = 0;
      this.windowDist = -1.0;
   }

   byte sweepWork() {
      if (this.cramped()) {
         this.tightUntil = this.girl.field_6012 + 20;
      }

      return (byte)(this.girl.field_6012 < this.tightUntil ? 15 : 10);
   }

   public static String refusal(GirlEntity girl, byte chore) {
      if (girl.isHomeInThisWorld() && (!girl.getHomePos().isEmpty() || BL.forOwner(girl) != null)) {
         Set<net.minecraft.class_2338> var2 = houseFloor(girl);
         if (var2.isEmpty()) {
            return "bonfie.chore.no_house";
         } else if (chore == 3 && plants(girl, var2).isEmpty()) {
            return "bonfie.chore.no_plants";
         } else if (chore == 2 && surfaces(girl, var2).isEmpty()) {
            return "bonfie.chore.no_surfaces";
         } else {
            return chore == 5 && dustSpots(girl, var2).isEmpty() ? "bonfie.chore.no_dust" : null;
         }
      } else {
         return "bonfie.chore.no_home";
      }
   }

   static List<class_2338> clearSegment(class_1937 world, List<class_2338> run, boolean reverse, Map<Long, Boolean> cache, List<List<class_2338>> rest) {
      ArrayList<net.minecraft.class_2338> var5 = new ArrayList(run);
      if (reverse) {
         Collections.reverse(var5);
      }

      if (var5.size() < 2) {
         return new ArrayList<>();
      } else {
         float var6 = runHeading(run, reverse);
         int var7 = 0;

         while (var7 < var5.size() && !clearCached(world, (class_2338)var5.get(var7), var6, cache)) {
            var7++;
         }

         int var8 = var7;

         while (var8 < var5.size() && clearCached(world, (class_2338)var5.get(var8), var6, cache)) {
            var8++;
         }

         ArrayList<net.minecraft.class_2338> var9 = new ArrayList(var5.subList(var7, var8));
         if (var9.size() >= 2 && var8 < var5.size() - 1) {
            ArrayList<net.minecraft.class_2338> var10 = new ArrayList(var5.subList(var8 + 1, var5.size()));
            if (reverse) {
               Collections.reverse(var10);
            }

            if (var10.size() >= 2) {
               rest.add(var10);
            }
         }

         return var9;
      }
   }

   List<vU> wipeRoute(Set<class_2338> floor) {
      ArrayList<vU> var2 = new ArrayList<>(this.spotRoute(surfaces(this.girl, floor), (byte)2));

      for (class_2338[] var4 : walls(this.girl, floor)) {
         int var5 = 20 * (5 + this.girl.method_6051().method_43048(11));
         var2.add(new vU(class_243.method_24955(var4[0]), var4[1], var5, true, 0, true));
      }

      ArrayList var13 = new ArrayList();
      class_243 var14 = this.girl.method_19538();
      int var15 = 0;

      while (!var2.isEmpty()) {
         vU var6 = null;
         double var7 = Double.MAX_VALUE;

         for (vU var10 : var2) {
            double var11 = var10.stand().method_1025(var14);
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }

         var2.remove(var6);
         var13.add(new vU(var6.stand(), var6.target(), var6.cycles(), true, var15++, var6.wall()));
         var14 = var6.stand();
      }

      return var13;
   }

   double plantTop(class_2338 pos) {
      class_2680 var2 = this.girl.method_37908().method_8320(pos);
      if (var2.method_26204() instanceof class_2362) {
         return 0.5;
      } else {
         return var2.method_26204() instanceof class_2521 ? 1.2 : 0.6;
      }
   }

   boolean plan(byte which, boolean byRequest) {
      Set<net.minecraft.class_2338> var3 = houseFloor(this.girl);
      if (var3.isEmpty()) {
         return false;
      } else {
         List<vU> var4 = switch (which) {
            case 1 -> this.floorRoute(var3, which);
            case 2 -> this.wipeRoute(var3);
            case 3 -> this.spotRoute(plants(this.girl, var3), which);
            case 4 -> this.mopRoute(var3);
            case 5 -> this.dustRoute(var3);
            default -> List.of();
         };
         if (var4.isEmpty()) {
            return false;
         } else {
            this.plan.clear();
            this.plan.addAll(var4);
            this.chore = which;
            this.asked = byRequest;
            this.sneezed = false;
            this.index = 0;
            this.failsInRow = 0;
            this.pausedAt = -1L;
            this.deadline = this.girl.method_37908().method_8510() + 800L + this.girl.method_6051().method_43048(1600);
            return true;
         }
      }
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      long var1 = this.girl.method_37908().method_8510();
      boolean var3 = this.index >= this.plan.size() || var1 >= this.deadline || this.finishing;
      boolean var4 = this.chore == 4 && this.mopPhase != 0 && this.girl.method_5805();
      if (var4 && this.mopPhase != 3) {
         this.girl.setWorkAnim((byte)14);
         this.riseUntil = this.girl.field_6012 + 49 + CLIP_BLEND;
         this.girl.releaseChoreAfterRise(this.riseUntil);
      } else if (var4) {
         this.riseUntil = this.girl.field_6012 + Math.max(1, this.kneelTicks);
         this.girl.releaseChoreAfterRise(this.riseUntil);
      } else {
         this.girl.setChore((byte)0);
         this.girl.setWorkAnim((byte)0);
      }

      this.mopPhase = 0;
      this.kneelTicks = 0;
      if (var3) {
         if (this.chore != 0 && this.girl.method_35057() instanceof class_3222 var5) {
            b.homeChore(var5, this.chore);
         }

         if (this.asked) {
            this.girl.setRequestedChore((byte)0);
            class_1657 var8 = this.girl.method_35057() instanceof class_1657 var9 ? var9 : null;
            if (var8 != null && var8.method_5858(this.girl) < 1024.0) {
               this.girl.sayTo(var8, class_2561.method_43469("bonfie.chore.done", new Object[]{class_2561.method_43471(choreKey(this.chore))}));
            }
         }

         this.chore = 0;
         this.plan.clear();
         this.asked = false;
         this.pausedAt = -1L;
         this.ownNext = var1 + 6000L + this.girl.method_6051().method_43048(7200);
         this.girl.markChoreBusy(0L);
      } else {
         this.pausedAt = var1;
         this.girl.markChoreBusy(var1 + 800L);
      }

      this.finishing = false;
   }

   static boolean crawlFits(class_1937 world, class_243 from, float fromHeading, class_243 to, float toHeading) {
      double var5 = to.field_1352 - from.field_1352;
      double var7 = to.field_1350 - from.field_1350;
      double var9 = Math.hypot(var5, var7);
      if (!(var9 > 3.2) && !(Math.abs(to.field_1351 - from.field_1351) > 0.4)) {
         float var11 = yawTo(var5, var7);
         if (kneelTurn(world, from, fromHeading, var11) == 0) {
            return false;
         } else {
            for (double var12 = 0.35; var12 < 1.0; var12 += 0.35) {
               if (!kneelClear(world, from.method_35590(to, var12), var11)) {
                  return false;
               }
            }

            return kneelClear(world, to, var11) && kneelTurn(world, to, var11, toHeading) != 0;
         }
      } else {
         return false;
      }
   }

   static boolean isBox(class_2680 s) {
      class_2248 var1 = s.method_26204();
      return var1 == class_2246.field_10034 || var1 == class_2246.field_10380 || var1 == class_2246.field_16328 || var1 == class_2246.field_10443;
   }

   public void method_6268() {
      this.girl.markChoreBusy(this.girl.method_37908().method_8510() + 40L);
      this.girl.noteChoreGoalTick();
      if (this.finishing) {
         this.tickFinish();
      } else if (this.index < this.plan.size() && this.girl.method_37908().method_8510() < this.deadline) {
         tX.tick(this.girl, "clean", 900, 900);
         vU var1 = this.plan.get(this.index);
         if (this.girl.getChore() != this.chore) {
            this.girl.setChore(this.chore);
         }

         if (this.chore == 4 && this.mopPhase != 0) {
            this.tickMop(var1);
         } else {
            double var2 = Math.hypot(var1.stand().field_1352 - this.girl.method_23317(), var1.stand().field_1350 - this.girl.method_23321());
            boolean var4 = this.chore == 1 || this.chore == 4;
            boolean var5 = Math.abs(var1.stand().field_1351 - this.girl.method_23318()) < 1.1;
            boolean var6 = var5 && var2 < (this.chore == 4 ? 0.3 : (var4 ? 0.5 : 0.25));
            if (var6 || !var5 || !(var2 < 1.6) || !this.girl.method_5942().method_6357() && !(var2 < 0.9)) {
               if (!var6) {
                  this.tickApproach(var1, var2);
               } else {
                  switch (this.chore) {
                     case 1:
                        this.tickSweepAt(var1);
                        break;
                     case 2:
                        this.tickWipeAt(var1);
                        break;
                     case 3:
                        this.tickWaterAt(var1);
                        break;
                     case 4:
                        this.tickMopKneelDown(var1);
                        break;
                     case 5:
                        this.tickDustAt(var1);
                        break;
                     default:
                        this.next(false);
                  }
               }
            } else {
               this.girl.method_5942().method_6340();
               double var7 = this.chore == 1 ? 0.33 : 0.5;
               this.girl.method_5962().method_6239(var1.stand().field_1352, var1.stand().field_1351, var1.stand().field_1350, var7);
               if (this.chore == 1) {
                  this.girl.setWorkAnim(this.sweepWork());
                  this.sweepEffects();
               } else {
                  this.girl.setWorkAnim((byte)0);
               }

               this.girl
                  .method_5988()
                  .method_6230(
                     class_243.method_24953(var1.target()).field_1352,
                     var1.target().method_10264() + 0.6,
                     class_243.method_24953(var1.target()).field_1350,
                     20.0F,
                     40.0F
                  );
               if (++this.approach > 200) {
                  this.skip("timeout");
               }
            }
         }
      } else {
         this.finish();
      }
   }

   void endStage() {
      while (!this.asked && !this.stages.isEmpty()) {
         if (this.plan(this.stages.poll(), false)) {
            this.girl.setChore(this.chore);
            this.girl.setWorkAnim((byte)0);
            this.beginStep();
            return;
         }
      }

      this.index = this.plan.size();
   }

   public boolean method_6266() {
      if (!this.active() || this.chore == 0) {
         return false;
      } else if (this.finishing) {
         return true;
      } else if (this.chore != 4 || this.mopPhase == 0 || this.index < this.plan.size() && this.girl.method_37908().method_8510() < this.deadline) {
         byte var1 = this.girl.getRequestedChore();
         return var1 == 0 || this.asked && this.chore == var1 ? this.index < this.plan.size() && this.girl.method_37908().method_8510() < this.deadline : false;
      } else {
         return true;
      }
   }

   void tickWaterAt(vU step) {
      this.girl.method_5942().method_6340();
      this.face(step.target());
      this.girl.setWorkAnim((byte)12);
      class_243 var2 = class_243.method_24955(step.target()).method_1031(0.0, this.plantTop(step.target()), 0.0);
      this.girl.method_5988().method_6230(var2.field_1352, var2.field_1351, var2.field_1350, 20.0F, 40.0F);
      if (this.workTicks >= 14 && this.workTicks <= 42 && this.girl.method_37908() instanceof class_3218 var3) {
         class_243 var9 = this.spout();

         for (int var5 = 0; var5 < 3; var5++) {
            double var6 = this.girl.method_6051().method_43058();
            class_243 var8 = var9.method_35590(var2.method_1031(0.0, 0.25, 0.0), var6 * 0.6);
            var3.method_14199(class_2398.field_18306, var8.field_1352, var8.field_1351, var8.field_1350, 1, 0.02, 0.0, 0.02, 0.0);
         }

         if (this.workTicks % 4 == 0) {
            var3.method_14199(class_2398.field_11202, var2.field_1352, var2.field_1351 + 0.1, var2.field_1350, 3, 0.15, 0.02, 0.15, 0.0);
         }

         if (this.workTicks == 14) {
            var3.method_8396(null, step.target(), class_3417.field_14826, class_3419.field_15254, 0.5F, 1.2F);
         }
      }

      if (this.workTicks == 42) {
         this.water(step.target());
      }

      if (++this.workTicks >= 55 * step.cycles()) {
         this.next(false);
      }
   }

   public static List<vR> dustSpots(GirlEntity girl, Set<class_2338> floor) {
      class_1937 var2 = girl.method_37908();
      ArrayList<vR> var3 = new ArrayList();

      for (class_2338 var5 : floor) {
         for (class_2350 var7 : class_2353.field_11062) {
            class_2338 var8 = var5.method_10093(var7);
            class_2338 var9 = var8.method_10084();
            class_2338 var10 = var9.method_10084();
            class_2680 var11 = var2.method_8320(var8);
            class_2680 var12 = var2.method_8320(var9);
            class_2680 var13 = var2.method_8320(var10);
            boolean var14 = var12.method_26220(var2, var9).method_1110();
            double var15 = isSurface(var11) ? var11.method_26218(var2, var8).method_1105(class_2351.field_11052) : 0.0;
            if (isSurface(var11) && var14 && var15 >= 0.85) {
               var3.add(new vR(var5.method_10062(), var7, var8.method_10062(), (byte)(var15 < 0.95 ? 23 : 19)));
            }

            if (isSurface(var12) || var12.method_26234(var2, var9)) {
               var3.add(new vR(var5.method_10062(), var7, var9.method_10062(), (byte)20));
            }

            if (isSurface(var13) || var13.method_26234(var2, var10)) {
               var3.add(new vR(var5.method_10062(), var7, var10.method_10062(), (byte)21));
            }
         }
      }

      Collections.shuffle(var3, new Random(girl.method_6051().method_43055()));
      ArrayList var17 = new ArrayList();
      int[] var18 = new int[3];

      for (vR var20 : var3) {
         int var21 = dustLevel(var20.work());
         if (var18[var21] < DUST_PER_KIND[var21]) {
            boolean var22 = true;

            for (vR var24 : (Iterable<vR>)(var17)) {
               var22 &= var24.work() != var20.work() || var24.target().method_10262(var20.target()) >= 9.0;
            }

            if (var22) {
               var17.add(var20);
               var18[var21]++;
            }
         }
      }

      return var17;
   }

   boolean active() {
      if (this.girl.getMode() != BonfieMode.REST) {
         return false;
      } else if (this.girl.method_24345()
         || this.girl.isLyingInBed()
         || this.girl.isDancing()
         || this.girl.hasRider()
         || this.girl.isHeldStill()
         || this.girl.method_5968() != null
         || this.girl.isBellyLying()
         || this.girl.isComplexAnimationPlaying()
         || this.girl.isInPairScene()) {
         return false;
      } else if (this.girl.method_6113() || this.girl.getNightSleep().isBusy()) {
         return false;
      } else if (this.girl.getFreeWill().isWalkingHome()) {
         return false;
      } else {
         return !this.girl.inContactSequence() && !this.girl.isActionPlaying() ? this.girl.isHomeInThisWorld() : false;
      }
   }

   void skip(String string) {
        if (DEBUG && this.index < this.plan.size()) {
            System.out.println((String)((Object)("CHORE_SKIP " + ((String)string) + " step=" + ((int)this.index) + "/" + (this.plan.size()) + " at=" + (this.plan.get(this.index).stand()) + " girl=" + (this.girl.method_19538()) + " row=" + (this.plan.get(this.index).row()))));
        }
        this.next(true);
    }

   boolean canDustFrom(class_243 at) {
      class_1937 var2 = this.girl.method_37908();
      class_2338 var3 = class_2338.method_49637(at.field_1352, at.field_1351 - 0.5, at.field_1350);
      return var2.method_8587(this.girl, this.girl.method_18377(this.girl.method_18376()).method_30757(at).method_1011(0.02))
         && !var2.method_8320(var3).method_26220(var2, var3).method_1110();
   }

   class_243 wipeSpot(class_2338 target) {
      class_2338 var2 = xq.standingSpotNear(this.girl, target);
      return var2 == null ? null : class_243.method_24955(var2);
   }

   void tickMop(vU step) {
      switch (this.mopPhase) {
         case 1:
            this.girl.method_5942().method_6340();
            this.girl.setWorkAnim((byte)13);
            this.holdKneelYaw();
            this.mopEffects();
            if (--this.kneelTicks <= 0) {
               this.mopPhase = 2;
               this.kneelTurnDir = 0;
               this.windowDist = -1.0;
            }
            break;
         case 3:
            this.girl.method_5942().method_6340();
            this.girl.setWorkAnim((byte)14);
            this.mopEffects();
            this.holdKneelYaw();
            if (--this.kneelTicks <= 0) {
               this.mopPhase = 0;
               this.kneelTicks = 0;
               this.girl.setWorkAnim((byte)0);
               this.approach = 0;
            }
            break;
         default:
            this.tickKneel(step);
      }
   }

   double topOf(class_2338 pos) {
      class_265 var2 = this.girl.method_37908().method_8320(pos).method_26218(this.girl.method_37908(), pos);
      return var2.method_1110() ? 1.0 : var2.method_1105(class_2351.field_11052);
   }

   void tickKneelHold() {
      this.girl.method_5942().method_6340();
      this.holdKneelYaw();
      this.mopEffects();
   }

   static boolean isSurface(class_2680 s) {
      class_2248 var1 = s.method_26204();
      return isBox(s)
         || var1 == class_2246.field_9980
         || var1 == class_2246.field_16336
         || var1 == class_2246.field_16331
         || var1 == class_2246.field_16329
         || var1 == class_2246.field_10181
         || var1 == class_2246.field_16334
         || var1 == class_2246.field_16333
         || var1 == class_2246.field_10504
         || var1 == class_2246.field_40276
         || var1 == class_2246.field_16330
         || var1 == class_2246.field_10485
         || var1 == class_2246.field_10083
         || var1 == class_2246.field_10223
         || var1 == class_2246.field_10179
         || s.method_26164(class_3481.field_15486);
   }

   static List<List<class_2338>> mopRuns(List<class_2338> cells, int axis, int parity) {
      HashMap<java.lang.Integer, java.util.List<net.minecraft.class_2338>> var3 = new HashMap();

      for (class_2338 var5 : cells) {
         int var6 = axis == 0 ? var5.method_10260() : var5.method_10263();
         if (Math.floorMod(var6, 2) == parity) {
            var3.computeIfAbsent(var6, k -> new ArrayList<>()).add(var5);
         }
      }

      ArrayList var11 = new ArrayList();

      for (List var13 : var3.values()) {
         var13.sort(Comparator.comparingInt(p -> axis == 0 ? ((class_2338)p).method_10263() : ((class_2338)p).method_10260()));
         ArrayList<net.minecraft.class_2338> var7 = new ArrayList();

         for (class_2338 var9 : (Iterable<class_2338>)(var13)) {
            if (!var7.isEmpty()) {
               class_2338 var10 = (class_2338)var7.get(var7.size() - 1);
               if ((axis == 0 ? var9.method_10263() - var10.method_10263() : var9.method_10260() - var10.method_10260()) > 1) {
                  var11.add(var7);
                  var7 = new ArrayList();
               }
            }

            var7.add(var9);
         }

         if (!var7.isEmpty()) {
            var11.add(var7);
         }
      }

      return var11;
   }

   double kneelSpeed() {
      return 0.3 * tp.crawlBlocksPerSecond(this.girl.rigId()) / 0.49;
   }

   class_243 waterSpot(class_2338 plant, class_243 from) {
      class_243 var3 = class_243.method_24955(plant);
      class_243 var4 = null;
      double var5 = Double.MAX_VALUE;

      for (int var7 = -2; var7 <= 2; var7++) {
         for (int var8 = -2; var8 <= 2; var8++) {
            if (var7 != 0 || var8 != 0) {
               for (int var9 = -1; var9 <= 1; var9++) {
                  class_2338 var10 = plant.method_10069(var7, var9, var8);
                  if (xq.canStandAt(this.girl, var10)) {
                     class_243 var11 = class_243.method_24955(var10);
                     double var12 = Math.hypot(var11.field_1352 - var3.field_1352, var11.field_1350 - var3.field_1350);
                     double var14 = Math.abs(var12 - 1.34) * 4.0 + var11.method_1022(from) * 0.05 + Math.abs(var9) * 0.5;
                     if (var14 < var5) {
                        var5 = var14;
                        var4 = var11;
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   void holdKneelYaw() {
      this.girl.method_36456(this.kneelYaw);
      this.girl.method_5636(this.kneelYaw);
      this.girl.method_5847(this.kneelYaw);
      double var1 = this.kneelYaw * (float) (Math.PI / 180.0);
      this.girl
         .method_5988()
         .method_6230(
            this.girl.method_23317() - Math.sin(var1) * 1.2, this.girl.method_23318() + 0.1, this.girl.method_23321() + Math.cos(var1) * 1.2, 20.0F, 40.0F
         );
   }

   public static String choreKey(byte chore) {
      return switch (chore) {
         case 1 -> "bonfie.chore.sweep";
         case 2 -> "bonfie.chore.wipe";
         case 3 -> "bonfie.chore.water";
         case 4 -> "bonfie.chore.mop";
         case 5 -> "bonfie.chore.dust";
         default -> "bonfie.chore.own";
      };
   }

   public vV(GirlEntity girl, boolean forRequests) {
      this.ownNext = -1L;
      this.chore = 0;
      this.plan = new ArrayList<>();
      this.pausedAt = -1L;
      this.mopPhase = 0;
      this.fxWork = 0;
      this.fxLastSound = -100;
      this.girl = girl;
      this.forRequests = forRequests;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   void rise() {
      this.girl.method_5942().method_6340();
      this.mopPhase = 3;
      this.kneelTicks = 49 + CLIP_BLEND;
      this.kneelTurnDir = 0;
      this.girl.setWorkAnim((byte)14);
   }

   static float dustHeading(class_2350 dir) {
      return (float)(class_3532.method_15349(dir.method_10165(), dir.method_10148()) * 180.0F / (float)Math.PI) - 90.0F;
   }

   static float runHeading(List<class_2338> run, boolean reverse) {
      class_2338 var2 = (class_2338)run.get(0);
      class_2338 var3 = (class_2338)run.get(run.size() - 1);
      if (var2.equals(var3)) {
         return 0.0F;
      } else {
         int var4 = Integer.signum(var3.method_10263() - var2.method_10263());
         int var5 = Integer.signum(var3.method_10260() - var2.method_10260());
         return reverse ? yawTo(-var4, -var5) : yawTo(var4, var5);
      }
   }

   public static List<class_2338[]> walls(GirlEntity girl, Set<class_2338> floor) {
      class_1937 var2 = girl.method_37908();
      ArrayList<net.minecraft.class_2338[]> var3 = new ArrayList();

      for (class_2338 var5 : floor) {
         for (class_2350 var7 : class_2353.field_11062) {
            class_2338 var8 = var5.method_10093(var7);
            class_2338 var9 = var8.method_10084();
            class_2680 var10 = var2.method_8320(var8);
            class_2680 var11 = var2.method_8320(var9);
            if (var10.method_26234(var2, var8)
               && var11.method_26234(var2, var9)
               && !isSurface(var10)
               && !isSurface(var11)
               && !(var11.method_26204() instanceof class_4262)) {
               var3.add(new class_2338[]{var5.method_10062(), var9.method_10062()});
            }
         }
      }

      Collections.shuffle(var3, new Random(girl.method_6051().method_43055()));
      ArrayList var12 = new ArrayList();

      for (class_2338[] var14 : var3) {
         boolean var15 = true;

         for (class_2338[] var17 : (Iterable<class_2338[]>)(var12)) {
            var15 &= var17[0].method_10262(var14[0]) >= 9.0;
         }

         if (var15) {
            var12.add(var14);
         }

         if (var12.size() >= 5) {
            break;
         }
      }

      return var12;
   }

   void tickApproach(vU step, double flat) {
      this.approach++;
      double var4 = this.girl.method_19538().method_1022(step.stand());
      if (this.approach == 1) {
         this.windowDist = var4;
      }

      if (this.approach % 40 == 0) {
         if (this.windowDist - var4 < Math.min(0.6, this.windowDist * 0.5)) {
            this.skip("stuck");
            return;
         }

         this.windowDist = var4;
      }

      if (this.approach > 200) {
         this.skip("timeout");
      } else {
         this.girl.setWorkAnim(this.chore == 1 ? this.sweepWork() : 0);
         double var6 = this.chore == 1 ? 0.33 : 0.5;
         if (this.girl.isDucking()) {
            var6 = Math.max(var6, 0.9);
         }

         if (--this.repath <= 0) {
            this.repath = 10;
            class_11 var8 = this.girl.method_5942().method_6348(class_2338.method_49638(step.stand()), 0);
            boolean var9 = var8 != null && this.girl.method_5942().method_6334(var8, var6);
            class_11 var10 = this.girl.method_5942().method_6345();
            boolean var11 = var9 && var10 != null
               ? !var10.method_21655()
                  && var10.method_45() != null
                  && var10.method_45().method_22879().method_10262(class_2338.method_49638(step.stand())) > 2.25
               : var4 > 2.0;
            if (var11) {
               if (++this.unreachable >= 2) {
                  this.unreachable = 0;
                  this.skip("no-path");
                  return;
               }
            } else {
               this.unreachable = 0;
            }
         }

         class_243 var12 = this.chore != 1 && this.chore != 4 ? class_243.method_24953(step.target()) : step.stand();
         this.girl.method_5988().method_6230(var12.field_1352, var12.field_1351 + 0.2, var12.field_1350, 20.0F, 40.0F);
         if (this.chore == 1) {
            this.sweepEffects();
         }
      }
   }

   void reset() {
      this.girl.setRequestedChore((byte)0);
      this.chore = 0;
      this.plan.clear();
      this.asked = false;
      this.pausedAt = -1L;
   }

   void tickFinish() {
      if (this.mopPhase == 1) {
         this.tickMop(null);
      } else if (this.kneelOwed()) {
         this.scrubInPlace();
      } else {
         if (this.mopPhase == 1 || this.mopPhase == 2) {
            this.rise();
         }

         if (this.mopPhase == 3) {
            this.girl.method_5942().method_6340();
            this.girl.setWorkAnim((byte)14);
            this.holdKneelYaw();
            if (--this.kneelTicks <= 0) {
               this.mopPhase = 0;
               this.kneelTicks = 0;
               this.girl.setWorkAnim((byte)0);
            }
         }

         if (this.mopPhase == 0) {
            this.finishing = false;
            this.endStage();
         }
      }
   }

   List<vU> mopRoute(Set<class_2338> floor) {
      class_1937 var2 = this.girl.method_37908();
      HashMap<java.lang.Long, java.lang.Boolean> var3 = new HashMap();
      HashMap<java.lang.Integer, java.util.List<net.minecraft.class_2338>> var4 = new HashMap();

      for (class_2338 var6 : floor) {
         var4.computeIfAbsent(var6.method_10264(), k -> new ArrayList<>()).add(var6);
      }

      ArrayList var22 = new ArrayList();

      for (List var7 : var4.values()) {
         List var8 = null;
         int var9 = -1;

         for (int var10 = 0; var10 < 2; var10++) {
            for (int var11 = 0; var11 < 2; var11++) {
               List var12 = mopRuns(var7, var10, var11);
               int var13 = 0;

               for (List var15 : (Iterable<List>)(var12)) {
                  var13 += Math.max(clearCount(var2, var15, true, var3), clearCount(var2, var15, false, var3));
               }

               if (var13 > var9) {
                  var9 = var13;
                  var8 = var12;
               }
            }
         }

         if (var8 != null) {
            var22.addAll(var8);
         }
      }

      ArrayList var24 = new ArrayList();
      class_243 var25 = this.girl.method_19538();
      class_243 var26 = null;
      float var27 = Float.NaN;
      int var28 = 0;

      while (true) {
         ArrayList var33;
         List var34;
         do {
            if (var22.isEmpty()) {
               return var24;
            }

            List var29 = null;
            boolean var30 = false;
            double var31 = Double.MAX_VALUE;

            for (List<net.minecraft.class_2338> var16 : (Iterable<List<net.minecraft.class_2338>>)(var22)) {
               double var17 = class_243.method_24955((class_2382)var16.get(0)).method_1025(var25);
               double var19 = class_243.method_24955((class_2382)var16.get(var16.size() - 1)).method_1025(var25);
               if (Math.min(var17, var19) < var31) {
                  var31 = Math.min(var17, var19);
                  var29 = var16;
                  var30 = var19 < var17;
               }
            }

            var22.remove(var29);
            var33 = new ArrayList();
            var34 = clearSegment(var2, var29, var30, var3, var33);
            if (var34.size() >= 2) {
               break;
            }

            var33.clear();
            var34 = clearSegment(var2, var29, !var30, var3, var33);
         } while (var34.size() < 2);

         var22.addAll(var33);
         class_2338 var35 = (class_2338)var34.get(0);
         class_2338 var18 = (class_2338)var34.get(1);
         float var36 = yawTo(var18.method_10263() - var35.method_10263(), var18.method_10260() - var35.method_10260());
         if (var26 != null) {
            for (int var20 = 0;
               var20 < Math.min(3, var34.size() - 2) && !crawlFits(var2, var26, var27, class_243.method_24955((class_2382)var34.get(0)), var36);
               var20++
            ) {
               var34.remove(0);
            }
         }

         for (int var37 = 0; var37 < var34.size(); var37++) {
            boolean var21 = var37 == var34.size() - 1;
            if (var37 % 2 == 0 || var21) {
               var24.add(new vU(class_243.method_24955((class_2382)var34.get(var37)), (class_2338)var34.get(var37), 1, var21, var28, false, (byte)0, var36));
            }
         }

         var26 = class_243.method_24955((class_2382)var34.get(var34.size() - 1));
         var27 = var36;
         var25 = var26;
         var28++;
      }
   }

   class_243 spout() {
      float var1 = this.girl.method_43078() * (float) (Math.PI / 180.0);
      double var2 = -class_3532.method_15374(var1);
      double var4 = class_3532.method_15362(var1);
      double var6 = -class_3532.method_15362(var1);
      double var8 = -class_3532.method_15374(var1);
      return this.girl.method_19538().method_1031(var2 * 1.34 + var6 * 0.12, 1.47, var4 * 1.34 + var8 * 0.12);
   }

   public void method_6269() {
      this.pausedAt = -1L;
      this.finishing = false;
      this.kneelTurnDir = 0;
      this.alignTicks = 0;
      this.girl.noteChoreGoalTick();
      this.girl.releaseChoreAfterRise(0);
      if (this.riseUntil > this.girl.field_6012 && this.chore == 4) {
         this.mopPhase = 3;
         this.kneelTicks = this.riseUntil - this.girl.field_6012;
         this.riseUntil = 0;
         this.girl.setChore(this.chore);
         tX.schedule(this.girl, 400, 600);
         this.beginStep();
      } else {
         this.riseUntil = 0;
         this.mopPhase = 0;
         this.kneelTicks = 0;
         this.girl.setChore(this.chore);
         this.girl.setWorkAnim((byte)0);
         tX.schedule(this.girl, 400, 600);
         this.beginStep();
      }
   }

   void face(class_2338 target) {
      class_243 var2 = class_243.method_24953(target);
      float var3 = (float)(
            class_3532.method_15349(var2.field_1350 - this.girl.method_23321(), var2.field_1352 - this.girl.method_23317()) * 180.0F / (float)Math.PI
         )
         - 90.0F;
      float var4 = class_3532.method_15388(this.girl.method_43078(), var3, 12.0F);
      this.girl.method_36456(var4);
      this.girl.method_5636(var4);
      this.girl.method_5847(var4);
   }

   public static int dustLevel(byte work) {
      return work == 20 ? 1 : (work == 21 ? 2 : 0);
   }

   void tickMopKneelDown(vU step) {
      this.girl.method_5942().method_6340();
      float var2 = Float.isNaN(step.heading()) ? this.girl.method_43078() : step.heading();
      this.girl.setWorkAnim((byte)0);
      if (!this.girl.isSmoothTurnAligned(var2, 6.0F) && ++this.alignTicks < 60) {
         this.girl.requestSmoothTurnYaw(var2, 8.0F, 3);
         double var3 = var2 * (float) (Math.PI / 180.0);
         this.girl
            .method_5988()
            .method_6230(
               this.girl.method_23317() - Math.sin(var3) * 1.5, this.girl.method_23318() + 0.3, this.girl.method_23321() + Math.cos(var3) * 1.5, 20.0F, 40.0F
            );
      } else {
         this.alignTicks = 0;
         if (!kneelClear(this.girl.method_37908(), this.girl.method_19538(), var2)) {
            this.skip("no-room");
         } else {
            this.kneelYaw = var2;
            this.holdKneelYaw();
            this.mopPhase = 1;
            this.kneelTicks = 155 + CLIP_BLEND;
            this.workTicks = 0;
            this.kneelWork = 0;
            this.girl.setWorkAnim((byte)13);
         }
      }
   }

   void sweepEffects() {
      if (this.girl.field_6012 % 20 == 0 && this.girl.method_37908() instanceof class_3218 var1) {
         var1.method_8396(null, this.girl.method_24515(), Hn.CHORE_SWEEP, class_3419.field_15254, 0.42F, 0.96F + this.girl.method_6051().method_43057() * 0.08F);
      }
   }

   boolean kneelOwed() {
      return this.mopPhase == 2 && this.kneelWork < 222;
   }

   void scrubInPlace() {
      this.kneelWork++;
      this.tickKneelHold();
      this.girl.setWorkAnim((byte)17);
   }

   void water(class_2338 pos) {
      class_1937 var2 = this.girl.method_37908();
      class_2338 var3 = pos.method_10074();
      class_2680 var4 = var2.method_8320(var3);
      if (var4.method_26204() instanceof class_2344 && (Integer)var4.method_11654(class_2344.field_11009) < 7) {
         var2.method_8652(var3, (class_2680)var4.method_11657(class_2344.field_11009, 7), 2);
      }

      class_2680 var5 = var2.method_8320(pos);
      if ((var5.method_26204() instanceof class_2302 || var5.method_26204() instanceof class_2513 || var5.method_26204() instanceof class_3830)
         && this.girl.method_6051().method_43048(3) == 0
         && var2 instanceof class_3218 var6) {
         var5.method_26199(var6, pos, var6.method_8409());
      }
   }

   List<vU> floorRoute(Set<class_2338> floor, byte which) {
      HashMap<java.lang.Long, java.util.List<net.minecraft.class_2338>> var3 = new HashMap();

      for (class_2338 var5 : floor) {
         if (Math.floorMod(var5.method_10260(), 2) == 0) {
            var3.computeIfAbsent((long)var5.method_10264() << 32 ^ var5.method_10260() & 4294967295L, k -> new ArrayList<>()).add(var5);
         }
      }

      ArrayList var18 = new ArrayList();

      for (List var6 : var3.values()) {
         var6.sort(Comparator.comparingInt(class_2382::method_10263));
         ArrayList var7 = new ArrayList();

         for (class_2338 var9 : (Iterable<class_2338>)(var6)) {
            if (!var7.isEmpty() && var9.method_10263() - ((class_2338)var7.get(var7.size() - 1)).method_10263() > 1) {
               var18.add(var7);
               var7 = new ArrayList();
            }

            var7.add(var9);
         }

         if (!var7.isEmpty()) {
            var18.add(var7);
         }
      }

      ArrayList var20 = new ArrayList();
      class_243 var21 = this.girl.method_19538();

      for (int var22 = 0; !var18.isEmpty(); var22++) {
         List var23 = null;
         boolean var24 = false;
         double var10 = Double.MAX_VALUE;

         for (List var13 : (Iterable<List>)(var18)) {
            double var14 = class_243.method_24955((class_2382)var13.get(0)).method_1025(var21);
            double var16 = class_243.method_24955((class_2382)var13.get(var13.size() - 1)).method_1025(var21);
            if (Math.min(var14, var16) < var10) {
               var10 = Math.min(var14, var16);
               var23 = var13;
               var24 = var16 < var14;
            }
         }

         var18.remove(var23);
         ArrayList var25 = new ArrayList(var23);
         if (var24) {
            Collections.reverse(var25);
         }

         for (int var26 = 0; var26 < var25.size(); var26++) {
            boolean var27 = var26 == var25.size() - 1;
            if (var26 % 2 == 0 || var27) {
               var20.add(new vU(class_243.method_24955((class_2382)var25.get(var26)), (class_2338)var25.get(var26), 0, var27, var22));
            }
         }

         var21 = class_243.method_24955((class_2382)var25.get(var25.size() - 1));
      }

      return var20;
   }

   public static int dustKind(byte work) {
      return switch (work) {
         case 20 -> 1;
         case 21 -> 2;
         default -> 0;
         case 23 -> 3;
      };
   }

   void next(boolean failed) {
      this.failsInRow = failed ? this.failsInRow + 1 : 0;
      int var2 = this.index < this.plan.size() ? this.plan.get(this.index).row() : -1;
      this.index++;
      if (failed && this.failsInRow >= 3) {
         while (this.index < this.plan.size() && this.plan.get(this.index).row() == var2) {
            this.index++;
         }

         this.failsInRow = 0;
      }

      this.beginStep();
   }

   void tickDustAt(vU step) {
      this.girl.method_5942().method_6340();
      class_243 var2 = class_243.method_24953(step.target());
      float var3 = step.heading() * (float) (Math.PI / 180.0);
      class_243 var4 = new class_243(class_3532.method_15374(var3), 0.0, -class_3532.method_15362(var3));
      class_243 var5 = dustLevel(step.work()) == 0
         ? new class_243(var2.field_1352, step.target().method_10264() + this.topOf(step.target()), var2.field_1350)
         : var2.method_1019(var4.method_1021(0.5)).method_1031(0.0, step.work() == 21 ? -0.05 : 0.25, 0.0);
      this.girl
         .method_5988()
         .method_6230(
            this.girl.method_23317() - var4.field_1352 * 3.0, this.girl.method_23320(), this.girl.method_23321() - var4.field_1350 * 3.0, 20.0F, 40.0F
         );
      this.girl.requestSmoothTurnYaw(step.heading(), 8.0F, 3);
      class_243 var6 = step.stand();
      double var7 = var6.field_1352 - this.girl.method_23317();
      double var9 = var6.field_1350 - this.girl.method_23321();
      double var11 = Math.hypot(var7, var9);
      boolean var13 = this.girl.isSmoothTurnAligned(step.heading(), 5.0F);
      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      if (this.workTicks == 0 && (var11 > 0.03 || !var13) && ++this.settleTicks < 40) {
         if (var11 > 0.03) {
            double var16 = Math.min(0.05, var11);
            this.girl.method_5784(class_1313.field_6308, new class_243(var7 / var11 * var16, 0.0, var9 / var11 * var16));
         }

         this.girl.setWorkAnim((byte)0);
      } else {
         this.girl.setWorkAnim(step.work());
         if (this.girl.method_37908() instanceof class_3218 var14) {
            if (this.workTicks > 6 && this.workTicks % 5 == 0) {
               var14.method_14199(
                  class_2398.field_23956,
                  var5.field_1352 + this.jitter(0.3),
                  var5.field_1351 + this.jitter(0.15),
                  var5.field_1350 + this.jitter(0.3),
                  3,
                  0.12,
                  0.08,
                  0.12,
                  0.01
               );
            }

            if (this.workTicks % 16 == 0) {
               var14.method_8396(
                  null, step.target(), class_3417.field_43155, class_3419.field_15254, 0.28F, 1.25F + this.girl.method_6051().method_43057() * 0.15F
               );
            }

            if (this.workTicks == 30 && this.girl.method_6051().method_43048(3) == 0) {
               var14.method_14199(
                  class_2398.field_11224,
                  this.girl.method_23317(),
                  this.girl.method_23320() + 0.7,
                  this.girl.method_23321(),
                  0,
                  this.girl.method_6051().method_43058(),
                  0.0,
                  0.0,
                  1.0
               );
            }

            if (!this.sneezed && this.workTicks == 40 && this.girl.method_6051().method_43048(5) == 0) {
               this.sneezed = true;
               class_243 var17 = this.girl.method_33571().method_1019(this.girl.method_5828(1.0F).method_1021(0.35));
               var14.method_14199(class_2398.field_11204, var17.field_1352, var17.field_1351 - 0.1, var17.field_1350, 4, 0.08, 0.04, 0.08, 0.02);
               var14.method_8396(null, this.girl.method_24515(), class_3417.field_15076, class_3419.field_15254, 0.5F, 1.7F);
               this.girl.triggerSurpriseFace(14);
            }
         }

         if (this.workTicks == step.cycles() - 12) {
            this.girl.triggerDynamicSmile();
         }

         if (++this.workTicks >= step.cycles()) {
            this.next(false);
         }
      }
   }

   void tickWallAt(vU step) {
      this.girl.setWorkAnim((byte)16);
      class_243 var2 = class_243.method_24953(step.target());
      class_243 var3 = new class_243(this.girl.method_23317() - var2.field_1352, 0.0, this.girl.method_23321() - var2.field_1350)
         .method_1029()
         .method_1021(0.52);
      class_243 var4 = var2.method_1019(var3).method_1031(0.0, -0.1, 0.0);
      this.girl.method_5988().method_6230(var4.field_1352, var4.field_1351, var4.field_1350, 20.0F, 40.0F);
      if (this.workTicks > 10 && this.workTicks % 14 == 0 && this.girl.method_37908() instanceof class_3218 var5) {
         var5.method_14199(
            class_2398.field_29643,
            var4.field_1352 + this.jitter(0.2),
            var4.field_1351 + this.jitter(0.2),
            var4.field_1350 + this.jitter(0.2),
            1,
            0.02,
            0.02,
            0.02,
            0.0
         );
         if (this.workTicks % 42 == 0) {
            var5.method_8396(null, step.target(), Hn.CHORE_WIPE, class_3419.field_15254, 0.32F, 0.96F + this.girl.method_6051().method_43057() * 0.08F);
         }
      }

      if (++this.workTicks >= step.cycles()) {
         this.next(false);
      }
   }

   List<vU> spotRoute(List<class_2338> targets, byte which) {
      ArrayList<net.minecraft.class_2338> var3 = new ArrayList(targets);
      ArrayList<vU> var4 = new ArrayList();
      class_243 var5 = this.girl.method_19538();
      int var6 = 0;

      while (!var3.isEmpty()) {
         class_2338 var7 = null;
         double var8 = Double.MAX_VALUE;

         for (class_2338 var11 : var3) {
            double var12 = class_243.method_24953(var11).method_1025(var5);
            if (var12 < var8) {
               var8 = var12;
               var7 = var11;
            }
         }

         var3.remove(var7);
         class_243 var14 = which == 3 ? this.waterSpot(var7, var5) : this.wipeSpot(var7);
         if (var14 != null) {
            int var15 = 1;
            if (which == 2) {
               class_2680 var16 = this.girl.method_37908().method_8320(var7);
               boolean var13 = isBox(var16);
               var15 = var13 ? 2 + this.girl.method_6051().method_43048(2) : 1 + this.girl.method_6051().method_43048(2);
            }

            var4.add(new vU(var14, var7, var15, true, var6++));
            var5 = var14;
         }
      }

      return var4;
   }

   static boolean isStep(class_2680 s) {
      return s.method_26204() instanceof class_2510 || s.method_26204() instanceof class_2482;
   }

   void finish() {
      if (this.chore == 4 && this.mopPhase != 0) {
         this.finishing = true;
         this.tickFinish();
      } else {
         this.endStage();
      }
   }

   void tickSweepAt(vU step) {
      this.girl.setWorkAnim(this.sweepWork());
      this.sweepEffects();
      if (!step.rowEnd()) {
         this.next(false);
      } else {
         this.girl.method_5942().method_6340();
         if (++this.workTicks >= 30) {
            this.next(false);
         }
      }
   }

   double jitter(double r) {
      return (this.girl.method_6051().method_43058() * 2.0 - 1.0) * r;
   }

   public static Set<class_2338> houseFloor(GirlEntity girl) {
      class_1937 var1 = girl.method_37908();
      LinkedHashSet<net.minecraft.class_2338> var2 = new LinkedHashSet();
      BI var3 = BL.forOwner(girl);
      if (var3 != null && !var3.rooms().isEmpty()) {
         for (BM var5 : var3.rooms()) {
            if (!(class_243.method_24953(var5.center()).method_1022(girl.method_19538()) > 48.0)) {
               class_2338 var6 = var5.min();
               class_2338 var7 = var5.max();

               for (int var8 = var6.method_10263(); var8 <= var7.method_10263(); var8++) {
                  for (int var9 = var6.method_10260(); var9 <= var7.method_10260(); var9++) {
                     if (var5.covers(var8, var9)) {
                        for (int var10 = var6.method_10264() - 1; var10 <= Math.min(var7.method_10264(), var6.method_10264() + 2); var10++) {
                           class_2338 var11 = new class_2338(var8, var10, var9);
                           if (xq.canStandAt(girl, var11)) {
                              if (isFloor(var1.method_8320(var11.method_10074()))) {
                                 var2.add(var11);
                              }
                              break;
                           }
                        }

                        if (var2.size() >= 1400) {
                           return var2;
                        }
                     }
                  }
               }
            }
         }

         if (!var2.isEmpty()) {
            return var2;
         }
      }

      class_2338 var12 = girl.getHomePos().orElse(null);
      class_2338 var13 = null;

      for (class_2338 var20 : new class_2338[]{var12, girl.method_24515()}) {
         if (var20 != null) {
            class_2338 var22 = xq.canStandAt(girl, var20) ? var20 : xq.landingSpotNear(girl, var20, 2);
            if (var22 != null && wE.underRoof(var1, var22)) {
               var13 = var22;
               break;
            }
         }
      }

      if (var13 == null) {
         return var2;
      } else {
         ArrayDeque var15 = new ArrayDeque();
         var15.add(var13.method_10062());
         var2.add(var13.method_10062());

         while (!var15.isEmpty() && var2.size() < 1400) {
            class_2338 var17 = (class_2338)var15.poll();

            for (class_2350 var21 : class_2353.field_11062) {
               for (int var23 = -1; var23 <= 1; var23++) {
                  class_2338 var24 = var17.method_10093(var21).method_10086(var23);
                  if (!var2.contains(var24)
                     && Math.abs(var24.method_10263() - var13.method_10263()) <= 20
                     && Math.abs(var24.method_10260() - var13.method_10260()) <= 20
                     && xq.canStandAt(girl, var24)
                     && wE.underRoof(var1, var24)
                     && (var23 <= 0 || isStep(var1.method_8320(var24.method_10074())))
                     && (var23 >= 0 || isStep(var1.method_8320(var17.method_10074())))
                     && isFloor(var1.method_8320(var24.method_10074()))) {
                     var2.add(var24.method_10062());
                     var15.add(var24.method_10062());
                     break;
                  }
               }
            }
         }

         return var2;
      }
   }

   static float yawTo(double dx, double dz) {
      return (float)(class_3532.method_15349(dz, dx) * 180.0F / (float)Math.PI) - 90.0F;
   }

   void tickWipeAt(vU step) {
      this.girl.method_5942().method_6340();
      this.face(step.target());
      if (step.wall()) {
         this.tickWallAt(step);
      } else {
         this.girl.setWorkAnim((byte)11);
         class_243 var2 = class_243.method_24953(step.target()).method_1031(0.0, 0.5, 0.0);
         this.girl.method_5988().method_6230(var2.field_1352, var2.field_1351, var2.field_1350, 20.0F, 40.0F);
         int var3 = this.workTicks % 120;
         if (var3 > 20 && var3 < 100 && var3 % 12 == 0 && this.girl.method_37908() instanceof class_3218 var4) {
            var4.method_14199(
               class_2398.field_29643,
               var2.field_1352 + this.jitter(0.35),
               var2.field_1351 + 0.05,
               var2.field_1350 + this.jitter(0.35),
               1,
               0.05,
               0.02,
               0.05,
               0.0
            );
            if (var3 % 36 == 0) {
               var4.method_8396(null, step.target(), Hn.CHORE_WIPE, class_3419.field_15254, 0.36F, 0.96F + this.girl.method_6051().method_43057() * 0.08F);
            }
         }

         if (++this.workTicks >= 120 * step.cycles()) {
            this.next(false);
         }
      }
   }

   public static List<class_2338> plants(GirlEntity girl, Set<class_2338> floor) {
      return scanAround(girl, floor, vV::isPlant, 32);
   }

   void mopEffects() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         byte var22 = this.girl.getWorkAnim();
         if (var22 != this.fxWork) {
            this.fxWork = var22;
            this.fxStart = this.girl.field_6012;
            this.fxWasMoving = false;
         }
         float[][] var3 = switch (var22) {
            case 13 -> new float[][]{tV.DOWN_FWD, tV.DOWN_RIGHT, tV.DOWN_Y, tV.DOWN_SPEED};
            default -> null;
            case 17 -> new float[][]{tV.SCRUB_FWD, tV.SCRUB_RIGHT, tV.SCRUB_Y, tV.SCRUB_SPEED};
            case 18 -> new float[][]{tV.CRAWL_FWD, tV.CRAWL_RIGHT, tV.CRAWL_Y, tV.CRAWL_SPEED};
            case 22 -> new float[][]{tV.HARD_FWD, tV.HARD_RIGHT, tV.HARD_Y, tV.HARD_SPEED};
         };
         if (var3 != null) {
            int var4 = this.girl.field_6012 - this.fxStart - CLIP_BLEND;
            if (var4 >= 0) {
               int var5 = var3[0].length;
               boolean var6 = var22 == 17 || var22 == 18;
               if (var6) {
                  var4 %= var5 - 1;
               } else if (var4 >= var5) {
                  return;
               }

               boolean var7 = var3[2][var4] < 0.22F;
               boolean var8 = var7 && var3[3][var4] >= 0.022F;
               float var9 = this.girl.method_43078() * (float) (Math.PI / 180.0);
               double var10 = -class_3532.method_15374(var9);
               double var12 = class_3532.method_15362(var9);
               double var14 = -class_3532.method_15362(var9);
               double var16 = -class_3532.method_15374(var9);
               double var18 = this.girl.method_23317() + var10 * var3[0][var4] + var14 * var3[1][var4];
               double var20 = this.girl.method_23321() + var12 * var3[0][var4] + var16 * var3[1][var4];
               if (var8 && !this.fxWasMoving && this.girl.field_6012 - this.fxLastSound >= 10) {
                  this.fxLastSound = this.girl.field_6012;
                  var1.method_43128(
                     null,
                     var18,
                     this.girl.method_23318(),
                     var20,
                     Hn.CHORE_MOP,
                     class_3419.field_15254,
                     0.36F,
                     0.94F + this.girl.method_6051().method_43057() * 0.12F
                  );
               }

               this.fxWasMoving = var8;
               if (var8 && this.girl.field_6012 % 2 == 0) {
                  var1.method_14199(class_2398.field_11202, var18, this.girl.method_23318() + 0.06, var20, 2, 0.12, 0.0, 0.12, 0.0);
               } else if (var7 && this.girl.field_6012 % 16 == 0) {
                  var1.method_14199(class_2398.field_11202, var18, this.girl.method_23318() + 0.06, var20, 1, 0.08, 0.0, 0.08, 0.0);
               }
            }
         }
      }
   }

   static boolean solidAt(class_1937 world, double x, double y, double z) {
      class_2338 var7 = class_2338.method_49637(x, y, z);
      class_265 var8 = world.method_8320(var7).method_26220(world, var7);
      if (var8.method_1110()) {
         return false;
      } else {
         double var9 = x - var7.method_10263();
         double var11 = y - var7.method_10264();
         double var13 = z - var7.method_10260();

         for (class_238 var16 : var8.method_1090()) {
            if (var9 >= var16.field_1323
               && var9 <= var16.field_1320
               && var11 >= var16.field_1322
               && var11 <= var16.field_1325
               && var13 >= var16.field_1321
               && var13 <= var16.field_1324) {
               return true;
            }
         }

         return false;
      }
   }

   boolean cramped() {
      class_1937 var1 = this.girl.method_37908();
      float var2 = this.girl.method_43078() * (float) (Math.PI / 180.0);
      double var3 = -class_3532.method_15374(var2);
      double var5 = class_3532.method_15362(var2);
      double var7 = -class_3532.method_15362(var2);
      double var9 = -class_3532.method_15374(var2);
      double[][] var11 = new double[][]{{0.4, 0.85}, {0.4, -0.85}, {0.95, 0.0}, {0.9, 0.5}, {0.9, -0.5}};

      for (double[] var15 : var11) {
         double var16 = this.girl.method_23317() + var3 * var15[0] + var7 * var15[1];
         double var18 = this.girl.method_23321() + var5 * var15[0] + var9 * var15[1];
         class_2338 var20 = class_2338.method_49637(var16, this.girl.method_23318() + 0.2, var18);
         if (!var1.method_8320(var20).method_26220(var1, var20).method_1110()) {
            return true;
         }
      }

      return false;
   }

   public static boolean kneelClear(class_1937 world, class_243 at, float yaw) {
      double var3 = yaw * (float) (Math.PI / 180.0);
      double var5 = -Math.sin(var3);
      double var7 = Math.cos(var3);
      double var9 = -Math.cos(var3);
      double var11 = -Math.sin(var3);

      for (double var16 : KNEEL_BODY_F) {
         for (double var21 : KNEEL_BODY_S) {
            for (double var26 : KNEEL_BODY_H) {
               if (solidAt(world, at.field_1352 + var5 * var16 + var9 * var21, at.field_1351 + var26, at.field_1350 + var7 * var16 + var11 * var21)) {
                  return false;
               }
            }
         }
      }

      for (double[] var34 : KNEEL_CLOTH) {
         if (solidAt(world, at.field_1352 + var5 * var34[0] + var9 * var34[1], at.field_1351 + 0.1, at.field_1350 + var7 * var34[0] + var11 * var34[1])) {
            return false;
         }
      }

      for (double[] var35 : KNEEL_FEET) {
         if (solidAt(world, at.field_1352 + var5 * var35[0] + var9 * var35[1], at.field_1351 + 0.15, at.field_1350 + var7 * var35[0] + var11 * var35[1])) {
            return false;
         }
      }

      return true;
   }
}
