package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@Environment(EnvType.CLIENT)
public final class eG {
   static final Map<String, eF> KNOWN = new LinkedHashMap<>();
   public static final List<String> PLAYER_BONES = List.of(
      "body", "torso", "torso_bend", "head", "rightArm", "rightArm_bend", "leftArm", "leftArm_bend", "rightLeg", "rightLeg_bend", "leftLeg", "leftLeg_bend"
   );
   public static final List<String> IK_ENDS = List.of("bone5", "bone19", "bone3", "bone2");
   static final Map<String, String> MIRROR = new HashMap<>();
   static final Pattern FACE_MECHANICS = Pattern.compile(
      "(?i)(.*pupil.*|heart\\d*|star\\d*|eye_dark\\d*|.*mouth_.*|.*_talk.*|tongue.*|cheek.*|tear\\d*|sweat\\d*|anger\\d*|shade\\d*|flash)"
   );

   static void collect(GeoBone b, List<String> out) {
      out.add(b.getName());

      for (GeoBone var3 : b.getChildBones()) {
         collect(var3, out);
      }
   }

   public static BakedGeoModel bakedModel(GirlEntity girl) {
      if (class_310.method_1551().method_1561().method_3953(girl) instanceof GeoEntityRenderer var2) {
         try {
            return var2.getGeoModel().getBakedModel(var2.getGeoModel().getModelResource(girl));
         } catch (RuntimeException var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean isRight(String bone) {
      eF var1 = KNOWN.get(bone);
      if (var1 == null) {
         return switch (bone) {
            case "bone7", "bone9", "bone11", "bone13" -> true;
            default -> false;
         };
      } else {
         return var1.group == eE.RIGHT_ARM || var1.group == eE.RIGHT_LEG || bone.equals("Body_popa_r");
      }
   }

   static {
      known(eE.BODY, "ALL", "bonfie.director.bone.all");
      known(eE.BODY, "Body", "bonfie.director.bone.body");
      known(eE.BODY, "booba", "bonfie.director.bone.chest");
      known(eE.BODY, "Body_tail", "bonfie.director.bone.tail");
      known(eE.BODY, "Body_popa_l", "bonfie.director.bone.hip_l");
      known(eE.BODY, "Body_popa_r", "bonfie.director.bone.hip_r");
      known(eE.HEAD, "Head", "bonfie.director.bone.head");
      known(eE.RIGHT_ARM, "RightArm", "bonfie.director.bone.r_shoulder");
      known(eE.RIGHT_ARM, "bone4", "bonfie.director.bone.r_elbow");
      known(eE.RIGHT_ARM, "bone5", "bonfie.director.bone.r_wrist");
      known(eE.RIGHT_ARM, "bone12", "bonfie.director.bone.r_thumb");
      known(eE.RIGHT_ARM, "bone6", "bonfie.director.bone.r_finger1");
      known(eE.RIGHT_ARM, "bone10", "bonfie.director.bone.r_finger2");
      known(eE.RIGHT_ARM, "bone8", "bonfie.director.bone.r_finger3");
      known(eE.LEFT_ARM, "LeftArm", "bonfie.director.bone.l_shoulder");
      known(eE.LEFT_ARM, "bone18", "bonfie.director.bone.l_elbow");
      known(eE.LEFT_ARM, "bone19", "bonfie.director.bone.l_wrist");
      known(eE.LEFT_ARM, "bone22", "bonfie.director.bone.l_thumb");
      known(eE.LEFT_ARM, "bone20", "bonfie.director.bone.l_finger1");
      known(eE.LEFT_ARM, "bone24", "bonfie.director.bone.l_finger2");
      known(eE.LEFT_ARM, "bone26", "bonfie.director.bone.l_finger3");
      known(eE.RIGHT_LEG, "RightLeg", "bonfie.director.bone.r_hip");
      known(eE.RIGHT_LEG, "r_lowerleg3", "bonfie.director.bone.r_knee");
      known(eE.RIGHT_LEG, "bone3", "bonfie.director.bone.r_foot");
      known(eE.LEFT_LEG, "LeftLeg", "bonfie.director.bone.l_hip");
      known(eE.LEFT_LEG, "r_lowerleg2", "bonfie.director.bone.l_knee");
      known(eE.LEFT_LEG, "bone2", "bonfie.director.bone.l_foot");
      known(eE.BODY, "body", "bonfie.director.pbone.body");
      known(eE.BODY, "torso", "bonfie.director.pbone.torso");
      known(eE.BODY, "torso_bend", "bonfie.director.pbone.torso_bend");
      known(eE.HEAD, "head", "bonfie.director.pbone.head");
      known(eE.RIGHT_ARM, "rightArm", "bonfie.director.pbone.right_arm");
      known(eE.RIGHT_ARM, "rightArm_bend", "bonfie.director.pbone.right_arm_bend");
      known(eE.LEFT_ARM, "leftArm", "bonfie.director.pbone.left_arm");
      known(eE.LEFT_ARM, "leftArm_bend", "bonfie.director.pbone.left_arm_bend");
      known(eE.RIGHT_LEG, "rightLeg", "bonfie.director.pbone.right_leg");
      known(eE.RIGHT_LEG, "rightLeg_bend", "bonfie.director.pbone.right_leg_bend");
      known(eE.LEFT_LEG, "leftLeg", "bonfie.director.pbone.left_leg");
      known(eE.LEFT_LEG, "leftLeg_bend", "bonfie.director.pbone.left_leg_bend");
      pair("RightArm", "LeftArm");
      pair("bone4", "bone18");
      pair("bone5", "bone19");
      pair("bone6", "bone20");
      pair("bone7", "bone21");
      pair("bone8", "bone26");
      pair("bone9", "bone27");
      pair("bone10", "bone24");
      pair("bone11", "bone25");
      pair("bone12", "bone22");
      pair("bone13", "bone23");
      pair("RightLeg", "LeftLeg");
      pair("r_lowerleg3", "r_lowerleg2");
      pair("bone3", "bone2");
      pair("rightArm", "leftArm");
      pair("rightArm_bend", "leftArm_bend");
      pair("rightLeg", "leftLeg");
      pair("rightLeg_bend", "leftLeg_bend");
      pair("Body_popa_l", "Body_popa_r");
   }

   static void known(eE g, String bone, String key) {
      KNOWN.put(bone, new eF(g, key));
   }

   eG() {
   }

   public static class_2561 label(String bone) {
      eF var1 = KNOWN.get(bone);
      return var1 == null ? class_2561.method_43470(bone) : class_2561.method_43471(var1.key);
   }

   public static float[] mirrorValue(sh c, float[] v) {
      return switch (c) {
         case ROTATION -> new float[]{v[0], -v[1], -v[2]};
         case POSITION -> new float[]{-v[0], v[1], v[2]};
         case SCALE -> new float[]{v[0], v[1], v[2]};
      };
   }

   public static Map<eE, List<String>> bonesOf(GirlEntity girl) {
      LinkedHashMap<eE, java.util.List<java.lang.String>> var1 = new LinkedHashMap();

      for (eE var5 : eE.values()) {
         var1.put(var5, new ArrayList());
      }

      BakedGeoModel var7 = bakedModel(girl);
      if (var7 == null) {
         for (Entry var12 : KNOWN.entrySet()) {
            if (!isPlayerBone((String)var12.getKey())) {
               ((List)var1.get(((eF)var12.getValue()).group)).add((String)var12.getKey());
            }
         }

         return var1;
      } else {
         ArrayList var8 = new ArrayList();

         for (GeoBone var13 : var7.topLevelBones()) {
            collect(var13, var8);
         }

         Set var11 = headDetails(var7);

         for (String var6 : KNOWN.keySet()) {
            if (var8.contains(var6)) {
               ((List)var1.get(KNOWN.get(var6).group)).add(var6);
            }
         }

         for (String var16 : (Iterable<String>)(var8)) {
            if (!KNOWN.containsKey(var16)) {
               ((List)var1.get(var11.contains(var16) ? eE.HAIR : eE.OTHER)).add(var16);
            }
         }

         return var1;
      }
   }

   public static boolean isKnown(String bone) {
      return KNOWN.containsKey(bone);
   }

   public static boolean isPlayerBone(String bone) {
      return PLAYER_BONES.contains(bone);
   }

   public static Map<eE, List<String>> playerBones() {
      LinkedHashMap<eE, java.util.List<java.lang.String>> var0 = new LinkedHashMap();

      for (eE var4 : eE.values()) {
         var0.put(var4, new ArrayList());
      }

      for (String var6 : PLAYER_BONES) {
         ((List)var0.get(groupOf(var6))).add(var6);
      }

      return var0;
   }

   public static GeoBone bone(GirlEntity girl, String name) {
      BakedGeoModel var2 = bakedModel(girl);
      return var2 == null ? null : (GeoBone)var2.getBone(name).orElse(null);
   }

   static void details(GeoBone b, Set<String> out) {
      if (!FACE_MECHANICS.matcher(b.getName()).matches()) {
         boolean var2 = b.getCubes().isEmpty() && b.getChildBones().isEmpty();
         if (!var2 && !KNOWN.containsKey(b.getName())) {
            out.add(b.getName());
         }

         for (GeoBone var4 : b.getChildBones()) {
            details(var4, out);
         }
      }
   }

   public static boolean isIkChain(fN c) {
      String var1 = c.end();

      return switch (var1) {
         case "bone5" -> c.mid().equals("bone4") && c.root().equals("RightArm");
         case "bone19" -> c.mid().equals("bone18") && c.root().equals("LeftArm");
         case "bone3" -> c.mid().equals("r_lowerleg3") && c.root().equals("RightLeg");
         case "bone2" -> c.mid().equals("r_lowerleg2") && c.root().equals("LeftLeg");
         default -> false;
      };
   }

   public static String mirrorOf(String bone) {
      return MIRROR.get(bone);
   }

   public static eE groupOf(String bone) {
      eF var1 = KNOWN.get(bone);
      return var1 == null ? eE.OTHER : var1.group;
   }

   static void pair(String a, String b) {
      MIRROR.put(a, b);
      MIRROR.put(b, a);
   }

   public static Set<String> headDetails(BakedGeoModel model) {
      LinkedHashSet<java.lang.String> var1 = new LinkedHashSet();
      GeoBone var2 = model == null ? null : (GeoBone)model.getBone("Head").orElse(null);
      if (var2 != null) {
         for (GeoBone var4 : var2.getChildBones()) {
            details(var4, var1);
         }
      }

      return var1;
   }

   public static boolean isBend(String bone) {
      return bone.endsWith("_bend");
   }
}
