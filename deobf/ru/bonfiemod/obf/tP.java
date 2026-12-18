package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_5819;
import ru.bonfiemod.entity.BonfieMode;

public final class tP {
   public static final String[][] ACT_NAMES = new String[][]{new String[0], {"nuzzle", "pat"}, {"squeeze", "rock"}, {"look", "reach"}, {"light", "strong"}};
   public static final byte CHOICE_ANY = 0;
   public static final byte SQUISH_FACE = 0;
   public static final int THIGH_END_BLACK_TICKS = 10;
   public static final byte THIGH_STRONG = 2;
   public static final int MOMENT_HUG_TICKS = 160;
   public static final int MOMENT_NUZZLE_TICKS = 110;
   private static final float[] FACE_TRIES = new float[]{0.0F, 45.0F, -45.0F, 90.0F, -90.0F, 135.0F, -135.0F, 180.0F};
   public static final int THIGH_REVEAL_TICKS = 30;
   public static final byte REST = 4;
   public static final int THIGH_FADE_TICKS = 20;
   private static final int MOMENT_MIN = 500;
   private static final int STROKE_SPREAD = 200;
   public static final byte THIGH_MIXED = 1;
   private static final int GLANCE_SPREAD = 140;
   private static final int MOMENT_SPREAD = 400;
   private static final double THIGH_SPOT_Z = -20.0;
   public static final byte WALK = 2;
   public static final byte KIND_SQUISH = 5;
   public static final byte LIE = 3;
   private static final int STROKE_MIN = 200;
   public static final byte KIND_SHOULDER = 1;
   public static final byte KIND_LAP = 0;
   public static final int THIGH_RISE_TICKS = 30;
   public static final byte NONE = 0;
   public static final byte KIND_HUG = 2;
   public static final byte RISE = 5;
   private static final int WALK_TICKS = 160;
   private static final int GLANCE_TICKS = 70;
   private static final int HIS_STROKE_MIN = 60;
   private static final int STROKE_TICKS = 140;
   public static final int SQUISH_HOLD_TIMEOUT = 30;
   public static final int THIGH_SIT_TICKS = 20;
   private static final int[] THIGH_PAUSE_SPREAD = new int[]{300, 180, 80};
   private static final int HIS_STROKE_SPREAD = 61;
   private static final int STRONG_FACE_TICKS = 122;
   public static final byte KIND_PILLOW = 3;
   public static final byte MOMENT_NUZZLE = 2;
   public static final byte MOMENT_NONE = 0;
   public static final byte MOMENT_LIGHT = 1;
   private static final int GLANCE_MIN = 90;
   public static final int THIGH_BLACK_TICKS = 20;
   public static final int ACT_TICKS = 160;
   private static final double ARRIVED = 0.07;
   private static final int[] THIGH_PAUSE = new int[]{360, 200, 100};
   public static final byte KIND_THIGHS = 4;
   public static final int THIGH_LIE_TICKS = 50;
   private static final byte[] SIT_KINDS = new byte[]{1, 2, 3};
   public static final byte SQUISH_EAR = 1;
   public static final byte STAND = 6;
   public static final byte MOMENT_STRONG = 2;
   public static final String[][] SPOT_NAMES = new String[][]{
      new String[0], {"thigh", "chest"}, new String[0], {"hair", "cheek", "ear"}, {"thigh"}, {"face", "ear"}
   };
   public static final byte MOMENT_HUG = 1;
   public static final byte SIT = 1;
   public static final byte THIGH_LIGHT = 0;
   public static final int THIGH_STAND_TICKS = 40;

   private static void squished(GirlEntity girl, byte spot) {
      boolean var2 = spot == 1;
      int var3 = var2 ? 104 : 64;
      girl.triggerPetFace(var3 + 10);
      if (var2) {
         girl.triggerWarmBlushFace(var3 + 40);
      } else {
         girl.triggerBlushFace(var3 + 20);
      }

      if (girl.method_6051().method_43057() < 0.55F) {
         tX.squish(girl, var2 ? "ear" : "face");
      }

      girl.markInteraction();
   }

   public static boolean requestStroke(class_1657 player, byte spot) {
      GirlEntity var2 = partner(player);
      if (var2 != null && var2.getLapPhase() == 4 && playerStrokes(var2.getLapKind())) {
         if (hisStroke(var2, 0.0F)) {
            return false;
         } else if (thighs(var2) && moment(var2, 0.0F) != 0) {
            return false;
         } else {
            boolean var3 = false;

            for (byte var7 : spots(var2)) {
               var3 |= var7 == spot;
            }

            if (!var3) {
               return false;
            } else {
               var2.setLapStrokeSpot(spot);
               var2.setLapStroke((int)var2.method_37908().method_8510());
               var2.setLapMoment((byte)0, -1);
               if (squish(var2)) {
                  squished(var2, spot);
                  return true;
               } else {
                  if (var2.method_6051().method_43057() < 0.6F) {
                     tX.pet(var2, spotName(var2.getLapKind(), spot));
                  }

                  if (thighs(var2)) {
                     var2.triggerPetFace(70);
                     var2.triggerShyBlush();
                     var2.setNextLapMoment(Math.max(var2.nextLapMoment(), (int)var2.method_37908().method_8510() + 84 + 40));
                  } else if (var2.method_6051().method_43056()) {
                     var2.triggerDynamicSmile();
                  } else {
                     var2.triggerShyBlush();
                  }

                  var2.markInteraction();
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   public static String strokeSpotName(GirlEntity girl) {
      return spotName(girl.getLapKind(), girl.getLapStrokeSpot());
   }

   private static void restStarted(GirlEntity girl) {
      girl.scheduleLapMoments(45, 200);
      if (thighs(girl)) {
         girl.setNextLapMoment((int)girl.method_37908().method_8510() + 60 + girl.method_6051().method_43048(60));
      }

      tX.schedule(girl, 200, 200);
      if (squish(girl)) {
         tX.squish(girl, "start");
      }
   }

   public static boolean blackout(GirlEntity girl) {
      return thighs(girl) || squish(girl);
   }

   public static int sitTicks(GirlEntity girl) {
      return blackout(girl) ? 20 : 120;
   }

   public static boolean squish(GirlEntity girl) {
      return girl.getLapKind() == 5;
   }

   public static boolean startThighsRomantic(GirlEntity girl, class_1657 player, int packed, long nonce) {
      if (validThighSettings(packed) && startRomantic(girl, player, (byte)4, nonce)) {
         girl.setThighSettings((byte)(packed >> 2), (byte)(packed & 3));
         return true;
      } else {
         return false;
      }
   }

   private static void hold(class_1657 player, GirlEntity girl) {
      class_243 var2 = spot(girl);
      if (player.method_5707(var2) > 0.25 && player instanceof class_3222 var3) {
         var3.field_13987.method_14363(var2.field_1352, var2.field_1351, var2.field_1350, player.method_36454(), player.method_36455());
      }

      player.method_18799(class_243.field_1353);
   }

   public static boolean rigShown(GirlEntity girl) {
      byte var1 = girl.getLapPhase();
      return var1 == 3 || var1 == 4 || var1 == 5;
   }

   public static int hisStrokeTicks(int start) {
      return 60 + Math.floorMod(start * 7919, 61);
   }

   public static float liftBlocks(GirlEntity girl, float delta) {
      byte var2 = girl.getLapPhase();
      if (var2 == 0) {
         return 0.0F;
      } else if (thighs(girl)) {
         return var2 != 1 && var2 != 6 ? ug.of(girl.rigId()).lift() / 16.0F : 0.0F;
      } else if (!squish(girl)) {
         float var3 = elapsed(girl, delta) / 20.0F;
         if (ownSit(girl)) {
            return switch (var2) {
               case 1 -> tO.lift(to.SIT_LIFT, var3);
               case 6 -> tO.lift(to.STAND_LIFT, var3);
               default -> -0.1026875F;
            };
         } else {
            tN var4 = tO.of(girl.rigId());

            return switch (var2) {
               case 1 -> tO.lift(var4.sitLift(), var3);
               case 6 -> tO.lift(var4.standLift(), var3);
               default -> var4.holdLift() / 16.0F;
            };
         }
      } else {
         return var2 != 1 && var2 != 6 ? uc.of(girl.rigId()).lift() / 16.0F : 0.0F;
      }
   }

   public static boolean validThighSettings(int packed) {
      return packed >= 0 && packed >> 2 <= 2 && (packed & 3) <= 2;
   }

   private static void next(GirlEntity girl, byte phase) {
      if (phase == 5 && squish(girl) && girl.getLapPhase() != 5) {
         tX.squish(girl, "end");
      }

      girl.setLap(phase == 0 ? -1 : girl.getLapPlayerId(), phase);
   }

   public static byte[] spots(GirlEntity girl) {
      if (thighs(girl)) {
         return new byte[]{0};
      } else if (squish(girl)) {
         return new byte[]{0, 1};
      } else {
         return ownSit(girl) ? new byte[0] : tZ.spots(girl.getLapKind(), girl.rigId());
      }
   }

   private static void lookAt(GirlEntity girl, class_243 at) {
      girl.method_5988().method_6230(at.field_1352, at.field_1351, at.field_1350, 20.0F, 40.0F);
   }

   private static void restSquish(GirlEntity girl) {
      int var1 = (int)girl.method_37908().method_8510();
      class_5819 var2 = girl.method_6051();
      if (girl.squishHeldUntil() > 0) {
         if (var1 >= girl.squishHeldUntil()) {
            girl.setSquishHeldUntil(0);
            girl.setLapStroke(-1);
         } else if (!hisStroke(girl, 0.0F)) {
            girl.setLapStroke(var1);
            squished(girl, girl.getLapStrokeSpot());
         }
      }

      boolean var3 = hisStroke(girl, 0.0F);
      if (!var3 && girl.getLapStroke() >= 0) {
         girl.setLapStroke(-1);
      }

      boolean var4 = var1 < girl.lapGlanceUntil();
      if (!var4 && !var3 && var1 >= girl.nextLapGlance()) {
         girl.setLapGlanceUntil(var1 + 35 + var2.method_43048(70));
         girl.scheduleLapMoments(90 + var2.method_43048(140), 0);
         float var5 = var2.method_43057();
         if (var5 < 0.2F) {
            girl.triggerWinkFace(24);
         } else if (var5 < 0.6F) {
            girl.triggerDynamicSmile();
         } else {
            girl.triggerShyBlush();
         }
      }

      if (!var3) {
         tX.squishTick(girl, 500, 500);
      }
   }

   public static void tick(GirlEntity girl) {
      byte var1 = girl.getLapPhase();
      if (var1 != 0) {
         class_1657 var3 = girl.method_37908().method_8469(girl.getLapPlayerId()) instanceof class_1657 var4 ? var4 : null;
         if (var3 != null
            && var3.method_5805()
            && !var3.method_31481()
            && var3.method_37908() == girl.method_37908()
            && girl.method_5805()
            && !girl.isPoweredOff()
            && !girl.isDlcDormant()) {
            girl.method_5942().method_6340();
            girl.method_18800(0.0, girl.method_18798().field_1351, 0.0);
            girl.method_36456(girl.getLapYaw());
            girl.method_5636(girl.getLapYaw());
            boolean var9 = girl.method_5968() != null || girl.field_6235 > 0 || var3.field_6235 > 0 || var3.method_5765() || girl.method_5858(var3) > 100.0;
            int var5 = (int)elapsed(girl, 0.0F);
            switch (var1) {
               case 1:
                  lookAt(girl, var3.method_33571());
                  if (var9) {
                     next(girl, (byte)(blackout(girl) ? 0 : 6));
                  } else if (var5 >= sitTicks(girl)) {
                     if (blackout(girl)) {
                        begin(girl, var3);
                     } else {
                        next(girl, (byte)2);
                     }
                  }
                  break;
               case 2:
                  lookAt(girl, var3.method_33571());
                  class_243 var6 = spot(girl);
                  double var7 = Math.hypot(var3.method_23317() - var6.field_1352, var3.method_23321() - var6.field_1350);
                  if (var9) {
                     next(girl, (byte)6);
                  } else if (var7 < 0.07 && Math.abs(var3.method_23318() - var6.field_1351) < 0.6) {
                     begin(girl, var3);
                  } else if (var5 >= 160) {
                     if (var7 < 2.5 && Math.abs(var3.method_23318() - var6.field_1351) < 1.2) {
                        begin(girl, var3);
                     } else {
                        next(girl, (byte)6);
                     }
                  }
                  break;
               case 3:
               case 4:
                  hold(var3, girl);
                  if (var9) {
                     next(girl, (byte)5);
                     return;
                  }

                  if (var1 == 3) {
                     lookAt(girl, head(girl));
                     if (var5 >= downTicks(girl)) {
                        next(girl, (byte)4);
                        restStarted(girl);
                     }
                  } else {
                     if (var3.method_5715()) {
                        next(girl, (byte)5);
                        return;
                     }

                     rest(girl);
                     Ht.tickLap(girl);
                  }
                  break;
               case 5:
                  hold(var3, girl);
                  if (var5 >= upTicks(girl)) {
                     next(girl, (byte)6);
                  }
                  break;
               case 6:
                  if (var5 >= standTicks(girl)) {
                     stop(girl);
                  }
                  break;
               default:
                  stop(girl);
            }
         } else {
            stop(girl);
         }
      }
   }

   public static float elapsed(GirlEntity girl, float delta) {
      return Math.max(0.0F, (int)girl.method_37908().method_8510() - girl.getLapStart() + delta);
   }

   private tP() {
   }

   public static String kindName(byte kind) {
      return switch (kind) {
         case 1 -> "shoulder";
         case 2 -> "hug";
         case 3 -> "pillow";
         case 4 -> "thighs";
         case 5 -> "squish";
         default -> null;
      };
   }

   public static boolean clipOwnsHead(GirlEntity girl) {
      byte var1 = girl.getLapKind();
      if (var1 == 4) {
         return rigShown(girl);
      } else if (var1 == 5) {
         return rigShown(girl);
      } else {
         return ownSit(girl) ? var1 != 0 && rigShown(girl) : (var1 == 2 || var1 == 3) && rigShown(girl);
      }
   }

   public static GirlEntity partner(class_1657 player) {
      for (class_1297 var2 : player.method_37908()
         .method_8333(player, player.method_5829().method_1014(8.0), e -> e instanceof GirlEntity var2x && var2x.getLapPlayerId() == player.method_5628())) {
         if (var2 instanceof GirlEntity var3 && var3.method_5805()) {
            return var3;
         }
      }

      return null;
   }

   public static boolean validSitChoice(int choice) {
      if (choice == 0) {
         return true;
      } else {
         for (byte var4 : SIT_KINDS) {
            if (choice == var4) {
               return true;
            }
         }

         return false;
      }
   }

   public static byte pickSitKind(GirlEntity girl) {
      if (SIT_KINDS.length == 1) {
         return SIT_KINDS[0];
      } else {
         byte var1;
         do {
            var1 = SIT_KINDS[girl.method_6051().method_43048(SIT_KINDS.length)];
         } while (var1 == girl.lastSitKind());

         return var1;
      }
   }

   public static class_243 spot(GirlEntity girl) {
      if (thighs(girl)) {
         return toWorld(girl, 0.0, 0.0, -20.0);
      } else if (squish(girl)) {
         return toWorld(girl, 0.0, 0.0, uc.of(girl.rigId()).spotZ());
      } else {
         float[] var1 = sit(girl) ? sitData(girl).spot() : tO.of(girl.rigId()).spot();
         return toWorld(girl, var1[0], 0.0, var1[1]);
      }
   }

   public static int hisStrokeTicks(GirlEntity girl, int start) {
      if (thighs(girl)) {
         return 84;
      } else if (squish(girl)) {
         return girl.getLapStrokeSpot() == 1 ? 104 : 64;
      } else {
         return hisStrokeTicks(start);
      }
   }

   private static void begin(GirlEntity girl, class_1657 player) {
      class_243 var2 = spot(girl);
      if (player instanceof class_3222 var3) {
         var3.field_13987.method_14363(var2.field_1352, var2.field_1351, var2.field_1350, player.method_36454(), player.method_36455());
      }

      player.method_5636(playerYaw(girl));
      next(girl, (byte)3);
   }

   public static boolean ownSit(GirlEntity girl) {
      return "celestia".equals(girl.girlAssetId());
   }

   private static boolean sit(GirlEntity girl) {
      return girl.getLapKind() != 0 && !blackout(girl);
   }

   public static int momentTicks(byte moment) {
      return moment == 1 ? 160 : (moment == 2 ? 110 : 0);
   }

   public static String refusal(GirlEntity girl, class_1657 player, byte kind) {
      if (girl.method_6181() && girl.method_6171(player)) {
         if (kind != 5 || girl.isBaseBonfie() && GirlEntity.isBonfieRig(girl.rigId())) {
            if (girl.method_37908() != player.method_37908() || girl.method_5858(player) > 64.0) {
               return "bonfie.lap_rest.far";
            } else {
               return partner(player) != null ? "bonfie.lap_rest.busy" : tM.reason(girl, player, "bonfie.lap_rest.busy", true);
            }
         } else {
            return "bonfie.squish.only_bonfie";
         }
      } else {
         return kind == 0 ? "bonfie.lap_rest.owner" : (kind == 4 ? "bonfie.thighs.owner" : (kind == 5 ? "bonfie.squish.owner" : "bonfie.sit_together.owner"));
      }
   }

   public static boolean requestSquish(class_1657 player, byte spot, boolean held) {
      GirlEntity var3 = partner(player);
      if (var3 == null || !squish(var3) || var3.getLapPhase() != 4) {
         return false;
      } else if (!held) {
         var3.setSquishHeldUntil(0);
         var3.setLapStroke(-1);
         return true;
      } else if (spot != 0 && spot != 1) {
         return false;
      } else {
         var3.setSquishHeldUntil((int)var3.method_37908().method_8510() + 30);
         if (var3.getLapStrokeSpot() != spot) {
            var3.setLapStroke(-1);
         }

         return !hisStroke(var3, 0.0F) ? requestStroke(player, spot) : true;
      }
   }

   public static boolean hasActs(GirlEntity girl) {
      return !squish(girl) && (!ownSit(girl) || !sit(girl));
   }

   public static String refusal(GirlEntity girl, class_1657 player) {
      return refusal(girl, player, (byte)0);
   }

   public static class_243 toWorld(GirlEntity girl, double x, double y, double z) {
      double var7 = Math.toRadians(girl.getLapYaw());
      double var9 = x / 16.0;
      double var11 = y / 16.0;
      double var13 = z / 16.0;
      return girl.method_19538().method_1031(var9 * Math.cos(var7) - -var13 * Math.sin(var7), var11, var9 * Math.sin(var7) + -var13 * Math.cos(var7));
   }

   public static float[] headLocal(GirlEntity girl) {
      if (thighs(girl)) {
         return ug.of(girl.rigId()).head();
      } else if (squish(girl)) {
         return uc.of(girl.rigId()).head();
      } else {
         return sit(girl) ? sitData(girl).head() : tO.of(girl.rigId()).head();
      }
   }

   private static boolean startRomantic(GirlEntity girl, class_1657 player, byte kind, long nonce, boolean reportSpace) {
      GQ var6 = kind == 0 ? GQ.LAP : (kind == 5 ? GQ.SQUISH : (kind == 4 ? GQ.THIGHS : (kind != 0 && validSitChoice(kind) ? GQ.SIT : null)));
      if (var6 != null && GW.handoffMatches(girl, player, nonce, var6)) {
         String var7 = refusal(girl, player, kind);
         if (var7 != null) {
            girl.refuseWithMessage("".equals(var7) ? "bonfie.lap_rest.busy" : var7);
            return false;
         } else {
            class_243 var8 = player.method_19538();
            class_243 var9 = girl.method_19538();
            class_243 var10 = null;
            float var11 = girl.getLapYaw();
            float var12 = var11;
            byte var13 = girl.getLapKind();
            float var14 = (float)Math.toDegrees(Math.atan2(-(var8.field_1352 - var9.field_1352), var8.field_1350 - var9.field_1350));

            try {
               girl.setLapKind(kind);

               for (float var18 : FACE_TRIES) {
                  girl.setLapYaw(class_3532.method_15393(var14 + var18 + (kind == 3 && !ownSit(girl) ? 180.0F : 0.0F)));
                  class_243 var19 = spot(girl).method_1020(girl.method_19538());
                  class_243 var20 = var8.method_1020(var19);
                  girl.method_33574(var20);
                  if (roomFor(girl) && GW.placementSpace(girl, player, var20)) {
                     var10 = var20;
                     var12 = girl.getLapYaw();
                     break;
                  }

                  girl.method_33574(var9);
               }
            } finally {
               girl.method_33574(var9);
               girl.setLapYaw(var11);
               girl.setLapKind(var13);
            }

            if (var10 == null) {
               if (reportSpace) {
                  girl.refuseWithMessage(
                     kind == 0
                        ? "bonfie.lap_rest.space"
                        : (kind == 4 ? "bonfie.thighs.space" : (kind == 5 ? "bonfie.squish.space" : "bonfie.sit_together.space"))
                  );
               }

               return false;
            } else {
               BonfieMode var24 = girl.getMode();
               girl.cancelAllTasks(false);
               if (var24 != BonfieMode.RIDE && girl.getMode() != var24) {
                  girl.setModeSilent(var24);
               }

               girl.method_5942().method_6340();
               girl.method_5962().method_6239(var10.field_1352, var10.field_1351, var10.field_1350, 0.0);
               girl.method_18799(class_243.field_1353);
               girl.method_5808(var10.field_1352, var10.field_1351, var10.field_1350, var12, 0.0F);
               girl.method_5636(var12);
               girl.method_5847(var12);
               girl.method_24830(true);
               girl.setLapKind(kind);
               girl.setLapYaw(var12);
               girl.setLap(player.method_5628(), (byte)4);
               if (var6 == GQ.SIT) {
                  girl.setLastSitKind(kind);
               }

               player.method_5636(playerYaw(girl));
               player.method_18799(class_243.field_1353);
               restStarted(girl);
               girl.triggerDynamicSmile();
               girl.markInteraction();
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public static boolean startSit(GirlEntity girl, class_1657 player, byte choice) {
      for (byte var6 : SIT_KINDS) {
         if (var6 == choice) {
            return start(girl, player, var6);
         }
      }

      byte var15 = pickSitKind(girl);
      if (girl.method_37908().field_9236) {
         return false;
      } else {
         ArrayList var16 = new ArrayList();
         var16.add(var15);

         for (byte var8 : SIT_KINDS) {
            if (var8 != var15) {
               var16.add(var8);
            }
         }

         float var18 = girl.getLapYaw();
         byte var20 = girl.getLapKind();

         for (byte var22 : var16) {
            girl.setLapKind(var22);
            boolean var9 = false;
            float var10 = (float)Math.toDegrees(Math.atan2(-(player.method_23317() - girl.method_23317()), player.method_23321() - girl.method_23321()));

            for (float var14 : FACE_TRIES) {
               girl.setLapYaw(class_3532.method_15393(var10 + var14 + (var22 == 3 && !ownSit(girl) ? 180.0F : 0.0F)));
               if (roomFor(girl)) {
                  var9 = true;
                  break;
               }
            }

            girl.setLapYaw(var18);
            girl.setLapKind(var20);
            if (var9) {
               return start(girl, player, var22);
            }
         }

         return start(girl, player, var15);
      }
   }

   public static boolean start(GirlEntity girl, class_1657 player) {
      return start(girl, player, (byte)0);
   }

   public static String spotName(byte kind, byte spot) {
      String[] var2 = kind >= 0 && kind < SPOT_NAMES.length ? SPOT_NAMES[kind] : new String[0];
      return spot >= 0 && spot < var2.length ? var2[spot] : (var2.length > 0 ? var2[0] : "");
   }

   public static int downTicks(GirlEntity girl) {
      if (blackout(girl)) {
         return 50;
      } else if (!sit(girl)) {
         return 92;
      } else {
         return ownSit(girl) ? to.DOWN_TICKS[girl.getLapKind()] : tZ.DOWN_TICKS[girl.getLapKind()];
      }
   }

   public static void stop(GirlEntity girl) {
      if (!girl.method_37908().field_9236 && active(girl)) {
         girl.setLap(-1, (byte)0);
      }
   }

   public static int momentTicks(byte kind, byte moment) {
      if (kind == 0) {
         return momentTicks(moment);
      } else if (kind == 5) {
         return 0;
      } else if (kind == 4) {
         return moment == 1 ? 112 : (moment == 2 ? 92 : 0);
      } else {
         return moment == 0 ? 0 : 160;
      }
   }

   public static boolean active(GirlEntity girl) {
      return girl.getLapPhase() != 0;
   }

   public static String actName(byte kind, byte moment) {
      return kind > 0 && kind < ACT_NAMES.length && moment >= 1 && moment <= ACT_NAMES[kind].length ? ACT_NAMES[kind][moment - 1] : null;
   }

   private static boolean roomFor(GirlEntity girl) {
      class_1937 var1 = girl.method_37908();
      double[][] var10000;
      if (ownSit(girl) && girl.getLapKind() == 2) {
         var10000 = new double[][]{{0.0, -10.0}, {0.0, 10.0}, {0.0, 20.0}, {11.0, -8.0}, {11.0, 4.0}, {11.0, 16.0}};
      } else if (ownSit(girl) && girl.getLapKind() == 3) {
         var10000 = new double[][]{{0.0, -10.0}, {0.0, -20.0}, {10.0, -4.0}, {18.0, -4.0}, {26.0, -4.0}};
      } else {
         switch (girl.getLapKind()) {
            case 1:
               var10000 = new double[][]{{0.0, -10.0}, {0.0, -20.0}, {14.0, 2.0}, {14.0, -10.0}, {14.0, -18.0}};
               break;
            case 2:
               var10000 = new double[][]{{0.0, -10.0}, {0.0, -20.0}, {0.0, -30.0}, {10.0, -14.0}, {-10.0, -14.0}};
               break;
            case 3:
               var10000 = new double[][]{{0.0, -10.0}, {0.0, -20.0}, {0.0, 10.0}, {0.0, 22.0}, {0.0, 32.0}};
               break;
            case 4:
               var10000 = new double[][]{{0.0, 6.0}, {0.0, -10.0}, {0.0, -20.0}, {0.0, -30.0}, {0.0, -40.0}};
               break;
            case 5:
               var10000 = new double[][]{{0.0, 4.0}, {0.0, -6.0}, {0.0, -14.0}, {0.0, -20.0}};
               break;
            default:
               var10000 = new double[][]{{0.0, -10.0}, {0.0, -20.0}, {8.0, -6.0}, {16.0, -6.0}, {28.0, -6.0}, {40.0, -6.0}};
         }
      }

      double[][] var2 = var10000;

      for (double[] var6 : var2) {
         class_2338 var7 = class_2338.method_49638(toWorld(girl, var6[0], 1.0, var6[1]));
         if (!var1.method_8320(var7).method_26220(var1, var7).method_1110()) {
            return false;
         }

         if (!var1.method_8320(var7.method_10084()).method_26220(var1, var7.method_10084()).method_1110()) {
            return false;
         }

         if (var1.method_8320(var7.method_10074()).method_26220(var1, var7.method_10074()).method_1110()) {
            return false;
         }
      }

      return true;
   }

   public static boolean thighs(GirlEntity girl) {
      return girl.getLapKind() == 4;
   }

   private static void rest(GirlEntity girl) {
      if (thighs(girl)) {
         restThighs(girl);
      } else if (squish(girl)) {
         restSquish(girl);
      } else {
         int var1 = (int)girl.method_37908().method_8510();
         class_5819 var2 = girl.method_6051();
         boolean var3 = playerStrokes(girl.getLapKind());
         int var4 = var3 && girl.getLapStroke() >= 0 ? hisStrokeTicks(girl.getLapStroke()) : 140;
         boolean var5 = girl.getLapStroke() >= 0 && var1 - girl.getLapStroke() < var4;
         if (!var5 && girl.getLapStroke() >= 0) {
            girl.setLapStroke(-1);
         }

         boolean var6 = moment(girl, 0.0F) != 0;
         if (!var6 && girl.getLapMoment() != 0) {
            girl.setLapMoment((byte)0, -1);
         }

         if (!var6 && !var5 && hasActs(girl)) {
            if (girl.nextLapMoment() == 0) {
               girl.setNextLapMoment(var1 + 250 + var2.method_43048(400));
            } else if (var1 >= girl.nextLapMoment()) {
               int var7 = var2.method_43056() ? 1 : 2;
               girl.setLapMoment((byte)var7, var1);
               girl.setNextLapMoment(var1 + momentTicks(girl.getLapKind(), (byte)var7) + 500 + var2.method_43048(400));
               var6 = true;
               girl.triggerDynamicSmile();
               if (var7 == 2 || var2.method_43056()) {
                  girl.triggerShyBlush();
               }
            }
         }

         if (!var3 && !var5 && !var6 && var1 >= girl.nextLapStroke()) {
            girl.setLapStroke(var1);
            girl.scheduleLapMoments(0, 200 + var2.method_43048(200));
            var5 = true;
            if (var2.method_43056()) {
               girl.triggerDynamicSmile();
            }
         }

         boolean var8 = var1 < girl.lapGlanceUntil();
         if (!var8 && !var5 && var1 >= girl.nextLapGlance()) {
            girl.setLapGlanceUntil(var1 + 35 + var2.method_43048(70));
            girl.scheduleLapMoments(90 + var2.method_43048(140), 0);
            var8 = true;
            if (var2.method_43056()) {
               girl.triggerDynamicSmile();
            } else {
               girl.triggerShyBlush();
            }
         }

         if (var5 || var8) {
            lookAt(girl, head(girl));
         }

         tX.tick(girl, tX.familyOf(girl), 500, 500);
      }
   }

   public static boolean start(GirlEntity girl, class_1657 player, byte kind) {
      if (girl.method_37908().field_9236) {
         return false;
      } else {
         String var3 = refusal(girl, player, kind);
         if ("".equals(var3)) {
            tM.defer(girl, player, (byte)1, kind);
            return true;
         } else if (var3 != null) {
            girl.refuseWithMessage(var3);
            return false;
         } else {
            if (girl.getHandHolderId() >= 0) {
               tL.stop(girl);
            }

            BonfieMode var4 = girl.getMode();
            girl.cancelAllTasks(false);
            if (var4 != BonfieMode.RIDE && girl.getMode() != var4) {
               girl.setModeSilent(var4);
            }

            girl.method_5942().method_6340();
            float var5 = (float)Math.toDegrees(Math.atan2(-(player.method_23317() - girl.method_23317()), player.method_23321() - girl.method_23321()));
            boolean var6 = false;

            for (float var10 : FACE_TRIES) {
               float var11 = class_3532.method_15393(var5 + var10 + (kind == 3 && !ownSit(girl) ? 180.0F : 0.0F));
               girl.setLapYaw(var11);
               girl.setLapKind(kind);
               if (roomFor(girl)) {
                  var6 = true;
                  break;
               }
            }

            if (!var6) {
               girl.refuseWithMessage(
                  kind == 0 ? "bonfie.lap_rest.space" : (kind == 4 ? "bonfie.thighs.space" : (kind == 5 ? "bonfie.squish.space" : "bonfie.sit_together.space"))
               );
               return false;
            } else {
               if (kind != 0 && kind != 4 && kind != 5) {
                  girl.setLastSitKind(kind);
               }

               girl.setLap(player.method_5628(), (byte)1);
               girl.triggerDynamicSmile();
               girl.markInteraction();
               return true;
            }
         }
      }
   }

   public static int standTicks(GirlEntity girl) {
      return blackout(girl) ? 40 : 88;
   }

   public static boolean hisStroke(GirlEntity girl, float delta) {
      if (playerStrokes(girl.getLapKind()) && girl.getLapPhase() == 4 && girl.getLapStroke() >= 0) {
         float var2 = (int)girl.method_37908().method_8510() - girl.getLapStroke() + delta;
         return var2 >= 0.0F && var2 < hisStrokeTicks(girl, girl.getLapStroke());
      } else {
         return false;
      }
   }

   public static float playerYaw(GirlEntity girl) {
      if (squish(girl)) {
         return class_3532.method_15393(girl.getLapYaw() + 180.0F);
      } else {
         return !sit(girl) && !thighs(girl) ? girl.getLapYaw() - 90.0F : girl.getLapYaw();
      }
   }

   private static void restThighs(GirlEntity girl) {
      int var1 = (int)girl.method_37908().method_8510();
      class_5819 var2 = girl.method_6051();
      boolean var3 = hisStroke(girl, 0.0F);
      if (!var3 && girl.getLapStroke() >= 0) {
         girl.setLapStroke(-1);
      }

      boolean var4 = moment(girl, 0.0F) != 0;
      if (!var4 && girl.getLapMoment() != 0) {
         girl.setLapMoment((byte)0, -1);
      }

      int var5 = Math.max(0, Math.min(THIGH_PAUSE.length - 1, girl.thighPace()));
      if (!var4 && !var3) {
         if (girl.nextLapMoment() == 0) {
            girl.setNextLapMoment(var1 + THIGH_PAUSE[var5] / 2 + var2.method_43048(THIGH_PAUSE_SPREAD[var5]));
         } else if (var1 >= girl.nextLapMoment()) {
            int var6 = switch (girl.thighStrength()) {
               case 0 -> 1;
               case 2 -> 2;
               default -> var2.method_43057() < 0.35F ? 2 : 1;
            };
            girl.setLapMoment((byte)var6, var1);
            girl.setNextLapMoment(var1 + momentTicks((byte)4, (byte)var6) + THIGH_PAUSE[var5] + var2.method_43048(THIGH_PAUSE_SPREAD[var5]));
            if (var6 == 2) {
               girl.triggerFlirtFace(122);
               girl.triggerWarmBlushFace(122);
            } else if (var2.method_43056()) {
               girl.triggerDynamicSmile();
            } else {
               girl.triggerFlirtFace(50);
            }

            if (var2.method_43057() < (var6 == 2 ? 0.7F : 0.35F)) {
               tX.squeeze(girl);
            }

            girl.markInteraction();
         }
      }

      boolean var7 = var1 < girl.lapGlanceUntil();
      if (!var7 && !var4 && !var3 && var1 >= girl.nextLapGlance()) {
         girl.setLapGlanceUntil(var1 + 35 + var2.method_43048(70));
         girl.scheduleLapMoments(90 + var2.method_43048(140), 0);
         if (var2.method_43057() < 0.3F) {
            girl.triggerWinkFace(24);
         } else if (var2.method_43056()) {
            girl.triggerDynamicSmile();
         } else {
            girl.triggerShyBlush();
         }
      }

      tX.tick(girl, tX.familyOf(girl), 500, 500);
   }

   public static int upTicks(GirlEntity girl) {
      if (blackout(girl)) {
         return 30;
      } else if (!sit(girl)) {
         return 76;
      } else {
         return ownSit(girl) ? to.UP_TICKS[girl.getLapKind()] : tZ.UP_TICKS[girl.getLapKind()];
      }
   }

   public static boolean startSitRomantic(GirlEntity girl, class_1657 player, int choice, long nonce) {
      if (validSitChoice(choice) && GW.handoffMatches(girl, player, nonce, GQ.SIT)) {
         if (choice != 0) {
            return startRomantic(girl, player, (byte)choice, nonce);
         } else {
            String var5 = refusal(girl, player, (byte)1);
            if (var5 != null) {
               girl.refuseWithMessage("".equals(var5) ? "bonfie.lap_rest.busy" : var5);
               return false;
            } else {
               byte var6 = pickSitKind(girl);
               if (startRomantic(girl, player, var6, nonce, false)) {
                  return true;
               } else {
                  for (byte var10 : SIT_KINDS) {
                     if (var10 != var6 && startRomantic(girl, player, var10, nonce, false)) {
                        return true;
                     }
                  }

                  girl.refuseWithMessage("bonfie.sit_together.space");
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   public static boolean startRomantic(GirlEntity girl, class_1657 player, byte kind, long nonce) {
      return startRomantic(girl, player, kind, nonce, true);
   }

   public static byte moment(GirlEntity girl, float delta) {
      byte var2 = girl.getLapMoment();
      if (var2 != 0 && girl.getLapPhase() == 4 && girl.getLapMomentStart() >= 0) {
         float var3 = (int)girl.method_37908().method_8510() - girl.getLapMomentStart() + delta;
         return var3 >= 0.0F && var3 < momentTicks(girl.getLapKind(), var2) ? var2 : 0;
      } else {
         return 0;
      }
   }

   static float yawTo(GirlEntity girl, class_243 at) {
      return (float)class_3532.method_15338(Math.toDegrees(Math.atan2(-(at.field_1352 - girl.method_23317()), at.field_1350 - girl.method_23321())));
   }

   private static tY sitData(GirlEntity girl) {
      return ownSit(girl) ? to.of(girl.getLapKind()) : tZ.of(girl.getLapKind(), girl.rigId());
   }

   public static String sceneId(GirlEntity girl) {
      return sit(girl) && ownSit(girl) ? "celestia" : girl.rigId();
   }

   public static boolean playerStrokes(byte kind) {
      return kind == 1 || kind == 3 || kind == 4 || kind == 5;
   }

   public static void requestExit(class_1657 player) {
      GirlEntity var1 = partner(player);
      if (var1 != null) {
         byte var2 = var1.getLapPhase();
         if (var2 == 4 || var2 == 3) {
            next(var1, (byte)5);
         } else if (var2 == 1 || var2 == 2) {
            next(var1, (byte)(blackout(var1) ? 0 : 6));
         }
      }
   }

   public static class_243 head(GirlEntity girl) {
      float[] var1 = headLocal(girl);
      return toWorld(girl, var1[0], var1[1], var1[2]);
   }

   public static float[] faceLocal(GirlEntity girl) {
      if (thighs(girl)) {
         return ug.of(girl.rigId()).face();
      } else if (squish(girl)) {
         return uc.of(girl.rigId()).face();
      } else {
         return sit(girl) ? sitData(girl).face() : tO.of(girl.rigId()).face();
      }
   }
}
