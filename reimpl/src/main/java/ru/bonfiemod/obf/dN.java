package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_3532;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

public final class dN {
   static final float SPRING = 42.0F;
   static final Map<GirlEntity, dL> POSES = new WeakHashMap<>();
   static final float SETTLED = 0.002F;
   static final String[][] TOE_BONES = new String[][]{{"finger5", "finger6", "finger7", "finger8"}, {"finger1", "finger2", "finger3", "finger4"}};
   static final float DAMPING = 13.0F;
   static final float LIMB_SPRING = 20.0F;
   static final Set<String> TILTED_BUTTOCKS = Set.of("rubie");
   static final float LIMB_DAMPING = 9.0F;
   static final float TOE_CURL = 20.0F;
   static final float TOE_STEP = 0.2143F;
   static final float TOE_WAVE = 1.2858F;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static float responseGain(DirectTouchPart part) {
      return switch (dI.$SwitchMap$ru$bonfiemod$entity$interaction$DirectTouchPart[part.ordinal()]) {
         case 1, 2, 18, 19, 20, 21, 22, 23, 34, 35 -> 0.022F;
         case 3, 4, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33 -> 0.026F;
         case 5, 6, 7, 8, 9, 10, 11, 12, 13 -> 0.03F;
         case 14, 15, 16, 17 -> 0.033F;
         case 36, 37, 38, 39 -> 0.033F;
         case 40 -> 0.03F;
         case 41, 42 -> 0.036F;
         case 43 -> 0.022F;
         case 44, 45 -> 0.034F;
         case 46, 47, 48, 49 -> 0.032F;
         case 50, 51, 52, 53, 54, 55, 56, 57 -> 0.026F;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   static List<GeoBone> allOrFallback(BakedGeoModel model, String[] names, String... fallback) {
      List<software.bernie.geckolib.cache.object.GeoBone> var3 = allExisting(model, names);
      return var3.isEmpty() ? firstExisting(model, fallback) : var3;
   }

   static List<GeoBone> allExisting(BakedGeoModel model, String... names) {
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var2 = new ArrayList();

      for (String var6 : names) {
         model.getBone(var6).ifPresent(var2::add);
      }

      return var2;
   }

   static List<GeoBone> firstExisting(BakedGeoModel model, String... names) {
      for (String var5 : names) {
         GeoBone var6 = (GeoBone)model.getBone(var5).orElse(null);
         if (var6 != null) {
            return List.of(var6);
         }
      }

      return List.of();
   }

   public static void grab(GirlEntity girl, DirectTouchPart part) {
      begin(girl);
      dL var2 = POSES.get(girl);
      dK var3 = var2.joints.get(part);
      var3.held = true;
      if (part == DirectTouchPart.CHEST) {
         var3.targetY = Math.min(var3.targetY, -0.45F);
      }

      if (part == DirectTouchPart.LEFT_CHEEK || part == DirectTouchPart.RIGHT_CHEEK) {
         var3.targetY = Math.min(var3.targetY, -0.3F);
      }

      if (touchesHead(part)) {
         float var4 = (girl.field_6012 + girl.method_5628() & 1) == 0 ? 1.0F : -1.0F;
         var2.joints.get(DirectTouchPart.HAIR).impulse(var4 * 1.6F, -0.7F);
      }
   }

   public static String[] rightEarBones(String girlId) {
      return switch (girlId) {
         case "fexa", "elora", "lucia", "malo", "roxy", "ankha" -> new String[]{"bone15"};
         case "renamon" -> new String[]{"renamon_Head2", "renamon_Head4"};
         case "frenni" -> new String[]{"bone34"};
         case "chiku" -> new String[]{"bone16"};
         case "marie" -> new String[]{"rightside1"};
         case "rubie" -> new String[]{"rightbunnyear", "bone17"};
         case "goldie" -> new String[]{"LEft_Ear"};
         case "fluttershy" -> new String[]{"fluttershy_Right_ear"};
         case "ari", "siera" -> new String[]{"bone17"};
         default -> new String[]{"bone17"};
      };
   }

   public static void squeeze(GirlEntity girl, DirectTouchPart part, boolean on) {
      begin(girl);
      dL var3 = POSES.get(girl);
      if (var3 != null) {
         var3.joints.get(part).squeezeTarget = on ? 1.0F : 0.0F;
      }
   }

   public static void finish(GirlEntity girl) {
      dL var1 = POSES.get(girl);
      if (var1 != null) {
         for (dK var3 : var1.joints.values()) {
            var3.held = false;
            var3.pinned = false;
            var3.targetX = var3.targetY = 0.0F;
            var3.squeezeTarget = 0.0F;
         }
      }
   }

   public static String[] hairBones(String girlId) {
      return switch (girlId) {
         case "fexa", "elora", "lucia", "malo", "roxy", "ankha" -> new String[]{"bone35", "bone49", "bone50"};
         case "renamon" -> new String[0];
         case "frenni", "chiku" -> new String[]{"bone38", "bone39", "bone40"};
         case "marie", "rubie" -> new String[]{"hair"};
         case "nile" -> new String[]{"nile_Hair"};
         case "miko" -> new String[]{"miko_All_Hair"};
         case "sammy" -> new String[]{"sammy_Bang"};
         case "poppi" -> new String[]{"poppi_Bangs"};
         case "celestia" -> new String[]{"celestia_Hair"};
         case "ballora" -> new String[]{"ballora_Ebalo_1", "ballora_Ebalo_2"};
         case "ffreddy" -> new String[]{"ffreddy_Ebalo"};
         case "ffoxy" -> new String[]{"ffoxy_ebalo"};
         case "lolbit" -> new String[]{"lolbit_ebalo"};
         case "vilma", "tsira" -> new String[0];
         case "eliza" -> new String[]{"eliza_bone28", "eliza_bone"};
         case "enni" -> new String[]{"hair"};
         case "fluttershy" -> new String[]{"fluttershy_hair3", "fluttershy_hair4"};
         case "rorre" -> new String[]{"rorre_Bang", "rorre_Hair_Left", "rorre_Hair_Right", "rorre_HairBack"};
         case "ari" -> new String[]{"ari_Hair_front", "ari_bone20", "ari_bone18", "ari_bone17", "ari_bone6", "ari_bone4", "ari_bone19", "ari_bone5"};
         case "siera" -> new String[0];
         case "tangle" -> new String[]{"tangle_BangMain"};
         case "goldie" -> new String[]{"Bang", "Right_Bang", "Left_Bang", "Right_Support_Bang", "Left_Support_Bang"};
         default -> new String[]{"bone35", "bone38", "bone39"};
      };
   }

   public static void restore(GirlEntity girl) {
      dL var1 = POSES.get(girl);
      if (var1 != null && !var1.cleanTransforms.isEmpty()) {
         for (Entry<software.bernie.geckolib.cache.object.GeoBone, dM> var3 : var1.cleanTransforms.entrySet()) {
            GeoBone var4 = (GeoBone)var3.getKey();
            dM var5 = (dM)var3.getValue();
            var4.setRotX(var5.rotX());
            var4.setRotY(var5.rotY());
            var4.setRotZ(var5.rotZ());
            var4.setScaleX(var5.scaleX());
            var4.setScaleY(var5.scaleY());
            var4.setScaleZ(var5.scaleZ());
         }

         var1.cleanTransforms.clear();
      }
   }

   public static boolean isPinned(GirlEntity girl, DirectTouchPart part) {
      dL var2 = POSES.get(girl);
      return var2 != null && part != null && var2.joints.get(part).pinned;
   }

   public static String[] leftEarBones(String girlId) {
      return switch (girlId) {
         case "fexa", "elora", "lucia", "malo", "roxy", "ankha" -> new String[]{"bone16"};
         case "renamon" -> new String[]{"renamon_Head3", "renamon_Head5"};
         case "frenni" -> new String[]{"bone35"};
         case "chiku" -> new String[]{"bone17"};
         case "marie" -> new String[]{"leftside1"};
         case "rubie" -> new String[]{"leftbunnyear", "bone14"};
         case "goldie" -> new String[]{"Righ_Ear"};
         case "fluttershy" -> new String[]{"fluttershy_Left_ear"};
         case "ari", "siera" -> new String[]{"bone14"};
         default -> new String[]{"bone14"};
      };
   }

   public static void begin(GirlEntity girl) {
      POSES.computeIfAbsent(girl, ignored -> new dL()).lastNanos = System.nanoTime();
   }

   public static Boolean togglePin(GirlEntity girl, DirectTouchPart part, boolean holding) {
      if (part == null) {
         return null;
      } else {
         begin(girl);
         dK var3 = POSES.get(girl).joints.get(part);
         if (var3.pinned) {
            var3.pinned = false;
            if (!var3.held) {
               var3.targetX = var3.targetY = 0.0F;
            }

            return false;
         } else if (!holding) {
            return null;
         } else {
            var3.pinned = true;
            return true;
         }
      }
   }

   static DirectTouchPart squeezeChild(DirectTouchPart part) {
      return switch (part) {
         case LEFT_THIGH -> DirectTouchPart.LEFT_SHIN;
         case RIGHT_THIGH -> DirectTouchPart.RIGHT_SHIN;
         default -> null;
      };
   }

   static List<GeoBone> targetBones(BakedGeoModel model, GirlEntity girl, DirectTouchPart part) {
      String var3 = girl.girlAssetId();
      if (part == DirectTouchPart.HAIR) {
         return allExisting(model, hairBones(var3));
      } else if (part == DirectTouchPart.LEFT_EAR) {
         return firstExisting(model, leftEarBones(var3));
      } else if (part == DirectTouchPart.RIGHT_EAR) {
         return firstExisting(model, rightEarBones(var3));
      } else {
         if ("siera".equals(var3)) {
            List<software.bernie.geckolib.cache.object.GeoBone> var4 = switch (part) {
               case NECK -> firstExisting(model, "siera_neck_full");
               case TORSO -> firstExisting(model, "siera_Body3", "siera_Body2");
               case WAIST -> firstExisting(model, "siera_Body2");
               case UPPER_BACK, BACK -> allExisting(model, "siera_Back", "siera_Back2");
               case LEFT_SHOULDER_BLADE -> firstExisting(model, "siera_Back2");
               case RIGHT_SHOULDER_BLADE -> firstExisting(model, "siera_Back");
               default -> List.of();
            };
            if (!var4.isEmpty()) {
               return var4;
            }
         }

         if (part == DirectTouchPart.LEFT_FINGERS) {
            List var7 = allExisting(model, "bone22", "bone24", "bone20", "bone26");
            return var7.isEmpty() ? firstExisting(model, "bone19", "bone18", "LeftArm") : var7;
         } else if (part == DirectTouchPart.RIGHT_FINGERS) {
            List var6 = allExisting(model, "bone12", "bone10", "bone6", "bone8");
            return var6.isEmpty() ? firstExisting(model, "bone5", "bone4", "RightArm") : var6;
         } else {
            return switch (part) {
               case LEFT_THIGH -> firstExisting(model, "LeftLeg");
               case RIGHT_THIGH -> firstExisting(model, "RightLeg");
               case LEFT_CHEEK -> allOrFallback(model, new String[]{"cheek1", "cheek_warm1", "cheek_bright1"}, "Blush_standart", "face", "bone37");
               case RIGHT_CHEEK -> allOrFallback(model, new String[]{"cheek2", "cheek_warm2", "cheek_bright2"}, "Blush_standart", "face", "bone37");
               case CHEST -> firstExisting(model, "booba", "Up_torso", "bodyupper", "Body");
               case HAIR, LEFT_EAR, RIGHT_EAR, LEFT_FINGERS, RIGHT_FINGERS -> List.of();
               case FACE, LEFT_EYE, RIGHT_EYE, HEAD -> firstExisting(model, "Head");
               case NECK -> firstExisting(model, "Up_torso", "Up_torso2", "bodyupper", "Body");
               case TORSO -> firstExisting(model, "Up_torso", "bodyupper", "Body");
               case WAIST -> firstExisting(model, "bodylower", "Body");
               case LEFT_SHOULDER, LEFT_UPPER_ARM -> firstExisting(model, "LeftArm");
               case RIGHT_SHOULDER, RIGHT_UPPER_ARM -> firstExisting(model, "RightArm");
               case LEFT_FOREARM -> firstExisting(model, "bone18", "LeftArm");
               case RIGHT_FOREARM -> firstExisting(model, "bone4", "RightArm");
               case LEFT_HAND -> firstExisting(model, "bone19", "bone18", "LeftArm");
               case RIGHT_HAND -> firstExisting(model, "bone5", "bone4", "RightArm");
               case LEFT_THUMB -> firstExisting(model, "bone22", "bone23", "bone19", "LeftArm");
               case LEFT_INDEX_FINGER -> firstExisting(model, "bone24", "bone25", "bone19", "LeftArm");
               case LEFT_MIDDLE_FINGER -> firstExisting(model, "bone20", "bone21", "bone19", "LeftArm");
               case LEFT_LITTLE_FINGER -> firstExisting(model, "bone26", "bone27", "bone19", "LeftArm");
               case RIGHT_THUMB -> firstExisting(model, "bone12", "bone13", "bone5", "RightArm");
               case RIGHT_INDEX_FINGER -> firstExisting(model, "bone10", "bone11", "bone5", "RightArm");
               case RIGHT_MIDDLE_FINGER -> firstExisting(model, "bone6", "bone7", "bone5", "RightArm");
               case RIGHT_LITTLE_FINGER -> firstExisting(model, "bone8", "bone9", "bone5", "RightArm");
               case LEFT_SHIN -> firstExisting(model, "r_lowerleg2", "LeftLeg");
               case RIGHT_SHIN -> firstExisting(model, "r_lowerleg3", "RightLeg");
               case UPPER_BACK, LEFT_SHOULDER_BLADE, RIGHT_SHOULDER_BLADE -> firstExisting(model, "Up_torso", "Up_torso2", "bodyupper", "Body");
               case BACK -> firstExisting(model, "Up_torso", "bodyupper", "Body");
               case NAPE -> firstExisting(model, "Head");
               case LEFT_BUTTOCK -> firstExisting(model, "Body_popa_r", "Butt_right");
               case RIGHT_BUTTOCK -> firstExisting(model, "Body_popa_l", "Butt_left");
               case TAIL -> {
                  List var5 = allExisting(
                     model,
                     "Body_tail",
                     "bone43",
                     "bone44",
                     "bone45",
                     "bone46",
                     "bone47",
                     "bone48",
                     "renamon_Hvost",
                     "renamon_Body3",
                     "renamon_Body4",
                     "renamon_Body5",
                     "renamon_Body6",
                     "renamon_Body7",
                     "tsira_tail_1",
                     "tsira_tail_2",
                     "tsira_tail_3",
                     "tsira_tail_4",
                     "tsira_tail_5",
                     "tsira_tail_6",
                     "tsira_tail_7",
                     "fluttershy_Tail",
                     "fluttershy_Tail2",
                     "fluttershy_Tail3",
                     "fluttershy_Tail4",
                     "fluttershy_Tail5",
                     "fluttershy_Tail6",
                     "fluttershy_Tail7",
                     "fluttershy_Tail9",
                     "fluttershy_Tail10",
                     "fluttershy_Tail11",
                     "fluttershy_Tail12",
                     "fluttershy_Tail13",
                     "fluttershy_Tail14",
                     "ari_Tail",
                     "ari_bone",
                     "ari_bone21",
                     "ari_bone22",
                     "ari_bone23",
                     "ari_bone24",
                     "ari_bone25",
                     "ari_bone26",
                     "ari_bone27",
                     "siera_Tail",
                     "siera_Tail2",
                     "siera_Tail3",
                     "siera_Tail4",
                     "siera_Tail5",
                     "siera_Tail6",
                     "siera_Tail7",
                     "siera_Tail11",
                     "siera_Tail12",
                     "siera_tail8",
                     "siera_tail9",
                     "siera_tail10",
                     "siera_tail13"
                  );
                  yield var5.isEmpty() ? firstExisting(model, "bodylower", "Body") : var5;
               }
               case BRAID -> "poppi".equals(girl.girlAssetId())
                  ? allExisting(model, "poppi_bone6", "poppi_bone")
                  : allExisting(model, "bone14", "bone15", "bone16", "bone17");
               case PONYTAIL -> firstExisting(model, "Ponytail");
               case LEFT_HEEL -> firstExisting(model, "r_lowerleg2");
               case RIGHT_HEEL -> firstExisting(model, "r_lowerleg3");
               case LEFT_SOLE -> firstExisting(model, "bone2");
               case RIGHT_SOLE -> firstExisting(model, "bone3");
               case LEFT_BIG_TOE -> firstExisting(model, "finger5");
               case LEFT_SECOND_TOE -> firstExisting(model, "finger6");
               case LEFT_THIRD_TOE -> firstExisting(model, "finger7");
               case LEFT_LITTLE_TOE -> firstExisting(model, "finger8");
               case RIGHT_BIG_TOE -> firstExisting(model, "finger1");
               case RIGHT_SECOND_TOE -> firstExisting(model, "finger2");
               case RIGHT_THIRD_TOE -> firstExisting(model, "finger3");
               case RIGHT_LITTLE_TOE -> firstExisting(model, "finger4");
            };
         }
      }
   }

   static boolean applyToeWiggle(BakedGeoModel model, dL pose, Map<GeoBone, dJ> adjustments) {
      if (pose.wiggleWaves <= 0) {
         return false;
      } else {
         float var3 = (float)(System.nanoTime() - pose.wiggleStart) / 1.0E9F;
         if (var3 >= 1.2858F * pose.wiggleWaves) {
            pose.wiggleWaves = 0;
            return false;
         } else {
            float var4 = var3 % 1.2858F;

            for (String[] var8 : TOE_BONES) {
               for (int var9 = 0; var9 < var8.length; var9++) {
                  GeoBone var10 = (GeoBone)model.getBone(var8[var9]).orElse(null);
                  if (var10 != null) {
                     dJ var10000 = adjustments.computeIfAbsent(var10, ignored -> new dJ());
                     var10000.rotX = var10000.rotX + radians(toeCurl(var4, var9));
                  }
               }
            }

            return true;
         }
      }
   }

   public static List<GeoBone> partBones(BakedGeoModel model, GirlEntity girl, DirectTouchPart part) {
      return targetBones(model, girl, part);
   }

   static int side(DirectTouchPart part) {
      return part.name().startsWith("LEFT_") ? -1 : (part.name().startsWith("RIGHT_") ? 1 : 0);
   }

   static float radians(float degrees) {
      return (float)Math.toRadians(degrees);
   }

   public static void wiggleToes(GirlEntity girl, int waves) {
      begin(girl);
      dL var2 = POSES.get(girl);
      var2.wiggleStart = System.nanoTime();
      var2.wiggleWaves = Math.max(1, waves);
   }

   public static void release(GirlEntity girl, DirectTouchPart part) {
      dL var2 = POSES.get(girl);
      if (var2 != null) {
         dK var3 = var2.joints.get(part);
         var3.held = false;
         if (!var3.pinned) {
            var3.targetX = var3.targetY = 0.0F;
         }

         var3.squeezeTarget = 0.0F;
      }
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      restore(girl);
      dL var2 = POSES.get(girl);
      if (var2 != null) {
         long var3 = System.nanoTime();
         float var5 = class_3532.method_15363((float)(var3 - var2.lastNanos) / 1.0E9F, 0.0F, 0.04F);
         var2.lastNanos = var3;
         boolean var6 = girl.isTouchLying();
         if (var2.wasLying && !var6) {
            for (dK var8 : var2.joints.values()) {
               var8.pinned = false;
               if (!var8.held) {
                  var8.targetX = var8.targetY = 0.0F;
               }
            }
         }

         var2.wasLying = var6;
         boolean var19 = true;
         boolean var20 = TILTED_BUTTOCKS.contains(girl.girlAssetId());
         IdentityHashMap<GeoBone, dJ> var9 = new IdentityHashMap<>();

         for (DirectTouchPart var13 : DirectTouchPart.values()) {
            dK var14 = var2.joints.get(var13);
            var14.step(var5);
            boolean var15 = var14.settled();
            var19 &= var15;
            if (!var15) {
               for (GeoBone var17 : targetBones(model, girl, var13)) {
                  dJ var18 = var9.computeIfAbsent(var17, ignored -> new dJ());
                  if (!var20 || var13 != DirectTouchPart.LEFT_BUTTOCK && var13 != DirectTouchPart.RIGHT_BUTTOCK) {
                     addAdjustment(var18, var13, var14);
                  } else {
                     addTiltedButtock(var18, var13, var14);
                  }
               }

               if (var14.squeeze > 0.0F) {
                  DirectTouchPart var26 = squeezeChild(var13);
                  if (var26 != null) {
                     for (GeoBone var28 : targetBones(model, girl, var26)) {
                        addSqueezeRelief(var9.computeIfAbsent(var28, ignored -> new dJ()), var13, var14);
                     }
                  }
               }
            }
         }

         if (applyToeWiggle(model, var2, var9)) {
            var19 = false;
         }

         for (Entry<GeoBone, dJ> var22 : var9.entrySet()) {
            GeoBone var23 = (GeoBone)var22.getKey();
            dJ var24 = (dJ)var22.getValue();
            dM var25 = new dM(var23.getRotX(), var23.getRotY(), var23.getRotZ(), var23.getScaleX(), var23.getScaleY(), var23.getScaleZ());
            var2.cleanTransforms.put(var23, var25);
            var23.setRotX(var25.rotX() + var24.rotX);
            var23.setRotY(var25.rotY() + var24.rotY);
            var23.setRotZ(var25.rotZ() + var24.rotZ);
            var23.setScaleX(var25.scaleX() * (1.0F + var24.scaleX));
            var23.setScaleY(var25.scaleY() * (1.0F + var24.scaleY));
            var23.setScaleZ(var25.scaleZ() * (1.0F + var24.scaleZ));
         }

         if (var19) {
            restore(girl);
            POSES.remove(girl);
         }
      }
   }

   static void addSqueezeRelief(dJ out, DirectTouchPart part, dK joint) {
      float var3 = (part == DirectTouchPart.CHEST ? cI.getTouchChestCompression() : cI.getTouchRange()) / 100.0F;
      float var4 = joint.squeeze * var3;
      out.scaleX = out.scaleX + (1.0F / Math.max(0.2F, 1.0F - var4 * 0.17F) - 1.0F);
      out.scaleZ = out.scaleZ + (1.0F / Math.max(0.2F, 1.0F - var4 * 0.17F) - 1.0F);
      out.scaleY = out.scaleY + (1.0F / Math.max(0.2F, 1.0F + var4 * 0.07F) - 1.0F);
   }

   static float toeCurl(float t, int index) {
      float var2 = t - index * 0.2143F;
      if (var2 <= 0.0F || var2 >= 0.6429F) {
         return 0.0F;
      } else if (var2 < 0.2143F) {
         return 20.0F * (var2 / 0.2143F);
      } else {
         return var2 < 0.4286F ? 20.0F - 10.0F * ((var2 - 0.2143F) / 0.2143F) : 10.0F * (1.0F - (var2 - 0.4286F) / 0.2143F);
      }
   }

   static boolean touchesHead(DirectTouchPart part) {
      return part == DirectTouchPart.HEAD || part == DirectTouchPart.FACE || part == DirectTouchPart.LEFT_CHEEK || part == DirectTouchPart.RIGHT_CHEEK;
   }

   static void addTiltedButtock(dJ out, DirectTouchPart part, dK joint) {
      float var3 = cI.getTouchRange() / 100.0F * cI.touchPartFactor(part.name());
      if (joint.squeeze > 0.0F) {
         float var4 = joint.squeeze * var3 * 0.12F;
         out.scaleX -= var4;
         out.scaleY -= var4;
         out.scaleZ -= var4;
      }

      out.rotX = out.rotX + radians(joint.y * var3 * 6.0F);
      out.rotZ = out.rotZ + radians(joint.x * var3 * 5.0F);
   }

   dN() {
   }

   static void addAdjustment(dJ out, DirectTouchPart part, dK joint) {
      float var3 = (part == DirectTouchPart.CHEST ? cI.getTouchChestCompression() : cI.getTouchRange()) / 100.0F * cI.touchPartFactor(part.name());
      float var4 = joint.x * var3;
      float var5 = joint.y * var3;
      if (joint.squeeze > 0.0F) {
         float var6 = joint.squeeze * var3;
         out.scaleX -= var6 * 0.17F;
         out.scaleZ -= var6 * 0.17F;
         out.scaleY += var6 * 0.07F;
      }

      switch (part) {
         case LEFT_THIGH:
         case RIGHT_THIGH:
            out.rotX = out.rotX + radians(var5 * 60.0F);
            out.rotZ = out.rotZ + radians(var4 * 20.0F);
            break;
         case LEFT_CHEEK:
         case RIGHT_CHEEK:
            out.scaleX += var4 * 0.032F;
            out.scaleY += var5 * 0.038F;
            out.scaleZ -= (var4 + var5) * 0.016F;
            break;
         case CHEST:
            out.scaleX += var4 * 0.05F;
            out.scaleY += var5 * 0.058F;
            out.scaleZ -= (var4 + var5) * 0.025F;
            break;
         case HAIR:
            out.rotX = out.rotX + radians(var5 * 4.8F);
            out.rotZ = out.rotZ + radians(var4 * 6.5F);
            break;
         case LEFT_EAR:
         case RIGHT_EAR:
            out.rotX = out.rotX + radians(var5 * 5.5F);
            out.rotZ = out.rotZ + radians(var4 * 10.0F);
            break;
         case FACE:
         case LEFT_EYE:
         case RIGHT_EYE:
            out.rotX = out.rotX + radians(var5 * 3.0F);
            out.rotY = out.rotY + radians(var4 * 4.0F);
            break;
         case HEAD:
            out.rotX = out.rotX + radians(var5 * 4.1F);
            out.rotY = out.rotY + radians(var4 * 5.2F);
            break;
         case NECK:
            out.rotX = out.rotX + radians(var5 * 2.5F);
            out.rotY = out.rotY + radians(var4 * 3.2F);
            break;
         case TORSO:
         case WAIST:
            out.rotX = out.rotX + radians(var5 * 2.9F);
            out.rotY = out.rotY + radians(var4 * 3.4F);
            break;
         case LEFT_SHOULDER:
         case RIGHT_SHOULDER:
         case LEFT_UPPER_ARM:
         case RIGHT_UPPER_ARM:
            out.rotX = out.rotX + radians(var4 * 25.0F);
            out.rotZ = out.rotZ - radians(side(part) * var5 * 60.0F);
            break;
         case LEFT_FOREARM:
         case RIGHT_FOREARM:
            out.rotX = out.rotX + radians(var4 * 20.0F);
            out.rotZ = out.rotZ - radians(side(part) * var5 * 45.0F);
            break;
         case LEFT_HAND:
         case RIGHT_HAND:
            out.rotX = out.rotX + radians(var5 * 25.0F);
            out.rotY = out.rotY + radians(var4 * 15.0F);
            break;
         case LEFT_FINGERS:
         case RIGHT_FINGERS:
            out.rotX = out.rotX + radians(var5 * 8.6F);
            out.rotY = out.rotY + radians(var4 * 6.5F);
            break;
         case LEFT_THUMB:
         case LEFT_INDEX_FINGER:
         case LEFT_MIDDLE_FINGER:
         case LEFT_LITTLE_FINGER:
         case RIGHT_THUMB:
         case RIGHT_INDEX_FINGER:
         case RIGHT_MIDDLE_FINGER:
         case RIGHT_LITTLE_FINGER:
            out.rotX = out.rotX + radians(var5 * 9.0F);
            out.rotY = out.rotY + radians(var4 * 19.0F);
            break;
         case LEFT_SHIN:
         case RIGHT_SHIN:
            out.rotX = out.rotX + radians(var5 * 50.0F);
            out.rotZ = out.rotZ + radians(var4 * 12.0F);
            break;
         case UPPER_BACK:
         case BACK:
            out.rotX = out.rotX + radians(var5 * 1.8F);
            out.rotY = out.rotY + radians(var4 * 1.5F);
            break;
         case LEFT_SHOULDER_BLADE:
         case RIGHT_SHOULDER_BLADE:
            out.rotX = out.rotX + radians(var5 * 2.2F);
            out.rotZ = out.rotZ + radians(var4 * 1.6F);
            break;
         case NAPE:
            out.rotX = out.rotX + radians(var5 * 3.4F);
            out.rotY = out.rotY + radians(var4 * 3.0F);
            break;
         case LEFT_BUTTOCK:
         case RIGHT_BUTTOCK:
            out.scaleX += var4 * 0.03F;
            out.scaleY += var5 * 0.034F;
            out.scaleZ -= (var4 + var5) * 0.016F;
            break;
         case TAIL:
            out.rotX = out.rotX + radians(var5 * 9.0F);
            out.rotY = out.rotY + radians(var4 * 11.0F);
            break;
         case BRAID:
         case PONYTAIL:
            out.rotX = out.rotX + radians(var5 * 5.0F);
            out.rotY = out.rotY + radians(var4 * 6.0F);
            break;
         case LEFT_HEEL:
         case RIGHT_HEEL:
            out.rotX = out.rotX + radians(var5 * 3.0F);
            out.rotZ = out.rotZ + radians(var4 * 2.0F);
            break;
         case LEFT_SOLE:
         case RIGHT_SOLE:
            out.rotX = out.rotX + radians(var5 * 14.0F);
            out.rotY = out.rotY + radians(var4 * 6.0F);
            break;
         case LEFT_BIG_TOE:
         case LEFT_SECOND_TOE:
         case LEFT_THIRD_TOE:
         case LEFT_LITTLE_TOE:
         case RIGHT_BIG_TOE:
         case RIGHT_SECOND_TOE:
         case RIGHT_THIRD_TOE:
         case RIGHT_LITTLE_TOE:
            out.rotX = out.rotX + radians(var5 * 22.0F);
            out.rotY = out.rotY + radians(var4 * 10.0F);
      }
   }

   static boolean isLimb(DirectTouchPart part) {
      return switch (part) {
         case LEFT_THIGH, RIGHT_THIGH, LEFT_UPPER_ARM, RIGHT_UPPER_ARM, LEFT_FOREARM, RIGHT_FOREARM, LEFT_HAND, RIGHT_HAND, LEFT_SHIN, RIGHT_SHIN, TAIL, LEFT_HEEL, RIGHT_HEEL, LEFT_SOLE, RIGHT_SOLE -> true;
         default -> false;
      };
   }

   public static void drag(GirlEntity girl, DirectTouchPart part, double dx, double dy) {
      dL var6 = POSES.get(girl);
      if (var6 != null) {
         dK var7 = var6.joints.get(part);
         float var8 = (part == DirectTouchPart.CHEST ? cI.getTouchChestSensitivity() : cI.getTouchSensitivity()) / 100.0F;
         float var9 = responseGain(part) * var8 * cI.touchPartFactor(part.name());
         var7.targetX = class_3532.method_15363(var7.targetX - (float)dx * var9, -1.0F, 1.0F);
         var7.targetY = class_3532.method_15363(var7.targetY - (float)dy * var9, -1.0F, 1.0F);
         if (touchesHead(part)) {
            var6.joints
               .get(DirectTouchPart.HAIR)
               .impulse(class_3532.method_15363(-((float)dx) * 0.14F, -1.0F, 1.0F), class_3532.method_15363(-((float)dy) * 0.1F, -0.8F, 0.8F));
         }
      }
   }
}
