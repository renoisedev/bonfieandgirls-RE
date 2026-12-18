package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.scene.ContactGesture;

public final class Ht {
   private static final Map<GirlEntity, Hs> REQUESTS = new WeakHashMap<>();
   private static final Map<GirlEntity, Hq> LAST_TOUCH = new WeakHashMap<>();
   public static final class_2960 DRAG_FOLEY = new class_2960("bonfie", "drag_foley");
   private static final Map<GirlEntity, Integer> NEXT_DRAG = new WeakHashMap<>();

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(
         DRAG_FOLEY,
         (server, player, handler, buf, sender) -> {
            if (buf.readableBytes() == 5) {
               int var5 = buf.readInt();
               DirectTouchPart var6 = DirectTouchPart.byId(buf.readUnsignedByte());
               if (var6 != null) {
                  server.execute(
                     () -> {
                        if (player.method_37908().method_8469(var5) instanceof GirlEntity var3
                           && mayDrag(player, var3)
                           && var3.field_6012 >= NEXT_DRAG.getOrDefault(var3, 0)) {
                           NEXT_DRAG.put(var3, var3.field_6012 + 6);
                           touch(var3, var6, false);
                        }
                     }
                  );
               }
            }
         }
      );
   }

   private static int[] series(int first, int end, int step) {
      int[] var3 = new int[(end - first - 1) / step + 1];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = first + var4 * step;
      }

      return var3;
   }

   public static void scheduleGesture(GirlEntity girl, ContactGesture gesture) {
      if (gesture != ContactGesture.SPANK || gesture.celestiaClip(girl) == null) {
         Hr var2 = gestureCue(gesture);
         if (var2 != null) {
            girl.scheduleContactSounds(var2.cue.sound, var2.cue.volume, 1.0F, var2.ticks);
         }
      }
   }

   public static void play(GirlEntity girl, Hp cue, float gain) {
      if (cue != null && girl.method_5805() && girl.method_37908() instanceof class_3218 var3) {
         var3.method_43128(
            null,
            girl.method_23317(),
            girl.method_23323(0.55),
            girl.method_23321(),
            cue.sound,
            class_3419.field_15254,
            cue.volume * Math.max(0.0F, Math.min(1.0F, gain)),
            1.0F
         );
      }
   }

   public static void tickLap(GirlEntity girl) {
      if (girl.getLapPhase() == 4 && !girl.method_37908().field_9236) {
         int var1 = (int)girl.method_37908().method_8510();
         byte var2 = girl.getLapKind();
         if (tP.ownSit(girl) && var2 >= 1 && var2 <= 3) {
            atTick(girl, Hp.HAIR_STROKE, Math.floorMod((int)tP.elapsed(girl, 0.0F), 120), 0, 20, 40, 60);
         } else {
            int var3 = girl.getLapStroke();
            if (var3 >= 0) {
               int var4 = var1 - var3;
               if (var2 == 0) {
                  atTick(girl, Hp.HAIR_STROKE, var4, 26, 48, 70, 92);
               } else if (var2 == 5) {
                  if (girl.getLapStrokeSpot() == 1) {
                     atTick(girl, Hp.FUR_RUB, var4, 18, 31, 44, 57, 70, 83);
                  } else {
                     atTick(girl, Hp.SQUEEZE, var4, 15, 41);
                  }
               } else if (tP.hisStroke(girl, 0.0F)) {
                  String var6 = tP.strokeSpotName(girl);

                  Hp var5 = switch (var6) {
                     case "hair" -> Hp.HAIR_STROKE;
                     case "ear" -> Hp.FUR_RUB;
                     case "cheek" -> Hp.SKIN_STROKE;
                     default -> Hp.CLOTH_STROKE;
                  };
                  int var10 = var2 == 4 ? 21 : 20;
                  if (var4 >= 0 && var4 % var10 == 0) {
                     play(girl, var5);
                  }
               }
            }

            byte var8 = tP.moment(girl, 0.0F);
            if (var8 != 0) {
               int var9 = var1 - girl.getLapMomentStart();
               switch (var2) {
                  case 0:
                     if (var8 == 1) {
                        atTick(girl, Hp.HUG, var9, 28, 132);
                     } else {
                        atTick(girl, Hp.HAIR_STROKE, var9, 26, 60);
                     }
                     break;
                  case 1:
                     if (var8 == 1) {
                        atTick(girl, Hp.HAIR_STROKE, var9, 32, 66, 100, 134);
                     } else {
                        atTick(girl, Hp.SOFT_PAT, var9, 34, 52, 70, 88, 106, 124);
                     }
                     break;
                  case 2:
                     if (var8 == 1) {
                        atTick(girl, Hp.HUG, var9, 28, 132);
                     } else {
                        atTick(girl, Hp.CLOTH_STROKE, var9, 26, 78, 130);
                     }
                  case 3:
                  default:
                     break;
                  case 4:
                     if (var8 == 2) {
                        atTick(girl, Hp.SQUEEZE, var9, 34);
                        atTick(girl, Hp.CLOTH_STROKE, var9, 68);
                     } else {
                        atTick(girl, Hp.SQUEEZE, var9, 15, 45, 75);
                     }
               }
            }
         }
      }
   }

   public static void onAction(GirlEntity girl, String action) {
      if (!girl.method_37908().field_9236) {
         REQUESTS.remove(girl);
         if (!girl.isInPairScene() && !girl.isInNovelScene()) {
            Hs var2 = switch (action) {
               case "pose" -> new Hs(girl.field_6012, Hp.CLOTH_STROKE.sound, 0.28F, 8, 44, 83, 103);
               case "show_tongue" -> new Hs(girl.field_6012, Hn.REST_KISS, 0.28F, 25, 99);
               default -> null;
            };
            if (var2 != null) {
               REQUESTS.put(girl, var2);
            }
         }
      }
   }

   public static Hp touchCue(DirectTouchPart part, boolean squeezed) {
      if (part == null) {
         return null;
      } else if (!squeezed) {
         return switch (part) {
            case HAIR, HEAD, NAPE, BRAID, PONYTAIL -> Hp.HAIR_STROKE;
            case LEFT_EAR, RIGHT_EAR, TAIL -> Hp.FUR_RUB;
            default -> {
               switch (part.zone()) {
                  case FACE:
                  case HAND:
                     yield Hp.SKIN_STROKE;
                     break;
                  case FOOT:
                     yield Hp.FOOT_TOUCH;
                     break;
                  default:
                     yield Hp.CLOTH_STROKE;
               }
            }
         };
      } else {
         return part != DirectTouchPart.LEFT_EAR && part != DirectTouchPart.RIGHT_EAR && part != DirectTouchPart.TAIL ? Hp.SQUEEZE : Hp.FUR_RUB;
      }
   }

   public static boolean mayDrag(class_3222 player, GirlEntity girl) {
      return girl.method_5805()
         && girl.method_6181()
         && girl.method_6171(player)
         && girl.method_37908() == player.method_37908()
         && girl.isMenuFocused()
         && girl.isDirectTouched()
         && girl.getMenuFocusPlayer() == player
         && !girl.isPoweredOff()
         && !girl.isDlcDormant()
         && girl.method_5858(player) <= 25.0;
   }

   public static Hr gestureCue(ContactGesture gesture) {
      if (gesture == null) {
         return null;
      } else {
         return switch (gesture) {
            case PET -> new Hr(Hp.HAIR_STROKE, series(24, 130, 16));
            case PAT_ME -> new Hr(Hp.HAIR_STROKE, series(22, 132, 16));
            case HUG -> new Hr(Hp.HUG, new int[]{20, 60, 100});
            case HANDSHAKE -> new Hr(Hp.HAND_GRASP, new int[]{26, 70, 112});
            case SCRATCH_EAR -> new Hr(Hp.FUR_RUB, series(15, 144, 13));
            case SCRATCH_TAIL -> new Hr(Hp.FUR_RUB, series(32, 128, 16));
            case TOUCH_CHEST -> new Hr(Hp.SQUEEZE, series(14, 144, 20));
            case RUB_BELLY -> new Hr(Hp.CLOTH_STROKE, series(20, 130, 16));
            case SPANK -> new Hr(Hp.SLAP, new int[]{56, 100});
            case HER_HUG -> new Hr(Hp.HUG, new int[]{40, 122});
            case BIRTHDAY_HUG -> new Hr(Hp.HUG, new int[]{40, 282});
            case KISS -> null;
         };
      }
   }

   public static void play(GirlEntity girl, Hp cue) {
      play(girl, cue, 1.0F);
   }

   public static boolean occurs(int elapsed, int... contacts) {
      for (int var5 : contacts) {
         if (elapsed == var5) {
            return true;
         }
      }

      return false;
   }

   public static void touch(GirlEntity girl, DirectTouchPart part, boolean squeezed) {
      Hp var3 = touchCue(part, squeezed);
      if (var3 != null && !girl.method_37908().field_9236) {
         Hq var4 = LAST_TOUCH.get(girl);
         if (var4 == null || var4.cue != var3 || girl.field_6012 - var4.tick >= 8) {
            LAST_TOUCH.put(girl, new Hq(girl.field_6012, var3));
            play(girl, var3);
         }
      }
   }

   public static void atTick(GirlEntity girl, Hp cue, int elapsed, int... contacts) {
      if (occurs(elapsed, contacts)) {
         play(girl, cue);
      }
   }

   private Ht() {
   }

   public static void tickRequest(GirlEntity girl) {
      Hs var1 = REQUESTS.get(girl);
      if (var1 != null) {
         if (girl.method_5805() && girl.isActionPlaying() && !girl.isInPairScene() && !girl.isInNovelScene() && girl.method_37908() instanceof class_3218 var2) {
            for (int var4 = girl.field_6012 - var1.start; var1.next < var1.ticks.length && var4 >= var1.ticks[var1.next]; var1.next++) {
               var2.method_43128(null, girl.method_23317(), girl.method_23323(0.7), girl.method_23321(), var1.sound, class_3419.field_15254, var1.volume, 1.0F);
            }

            if (var1.next == var1.ticks.length) {
               REQUESTS.remove(girl);
            }
         } else {
            REQUESTS.remove(girl);
         }
      }
   }
}
