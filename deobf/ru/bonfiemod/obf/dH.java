package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_239.class_240;
import org.joml.Vector3d;
import org.joml.Vector3f;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;
import ru.bonfiemod.client.render.GeckoBoneMatrices;
import ru.bonfiemod.client.render.PlayerContactAnimation;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.util.RenderUtils;

public final class dH {
   private static class_243 hairAnchor;
   private static final List<dG> HITBOXES = List.of(
      hit(DirectTouchPart.LEFT_EYE, -0.115, 2.29, -0.02, 0.08, 0.07, 0.24),
      hit(DirectTouchPart.RIGHT_EYE, 0.115, 2.29, -0.02, 0.08, 0.07, 0.24),
      hit(DirectTouchPart.LEFT_EAR, -0.29, 2.56, 0.0, 0.12, 0.19, 0.21),
      hit(DirectTouchPart.RIGHT_EAR, 0.29, 2.56, 0.0, 0.12, 0.19, 0.21),
      hit(DirectTouchPart.HAIR, 0.0, 2.8, -0.02, 0.34, 0.16, 0.3),
      hit(DirectTouchPart.FACE, 0.0, 2.51, 0.0, 0.27, 0.27, 0.27),
      hit(DirectTouchPart.HEAD, 0.0, 2.58, 0.0, 0.28, 0.25, 0.27),
      hit(DirectTouchPart.NECK, 0.0, 2.17, 0.015, 0.135, 0.075, 0.16),
      hit(DirectTouchPart.LEFT_SHOULDER, -0.34, 1.9, 0.0, 0.19, 0.16, 0.22),
      hit(DirectTouchPart.RIGHT_SHOULDER, 0.34, 1.9, 0.0, 0.19, 0.16, 0.22),
      hit(DirectTouchPart.CHEST, 0.0, 1.81, 0.0, 0.31, 0.21, 0.27),
      hit(DirectTouchPart.LEFT_UPPER_ARM, -0.41, 1.79, 0.0, 0.16, 0.29, 0.2),
      hit(DirectTouchPart.RIGHT_UPPER_ARM, 0.41, 1.79, 0.0, 0.16, 0.29, 0.2),
      hit(DirectTouchPart.TORSO, 0.0, 1.55, 0.0, 0.27, 0.27, 0.24),
      hit(DirectTouchPart.LEFT_FOREARM, -0.43, 1.4, 0.0, 0.15, 0.26, 0.19),
      hit(DirectTouchPart.RIGHT_FOREARM, 0.43, 1.4, 0.0, 0.15, 0.26, 0.19),
      hit(DirectTouchPart.WAIST, 0.0, 1.22, 0.0, 0.28, 0.2, 0.23),
      hit(DirectTouchPart.LEFT_HAND, -0.43, 1.12, 0.0, 0.15, 0.17, 0.2),
      hit(DirectTouchPart.RIGHT_HAND, 0.43, 1.12, 0.0, 0.15, 0.17, 0.2),
      hit(DirectTouchPart.LEFT_THUMB, -0.35, 0.96, -0.081, 0.085, 0.1, 0.04),
      hit(DirectTouchPart.LEFT_INDEX_FINGER, -0.43, 0.96, -0.063, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.LEFT_MIDDLE_FINGER, -0.43, 0.96, 0.0, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.LEFT_LITTLE_FINGER, -0.43, 0.96, 0.063, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.RIGHT_THUMB, 0.35, 0.96, -0.081, 0.085, 0.1, 0.04),
      hit(DirectTouchPart.RIGHT_INDEX_FINGER, 0.43, 0.96, -0.063, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.RIGHT_MIDDLE_FINGER, 0.43, 0.96, 0.0, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.RIGHT_LITTLE_FINGER, 0.43, 0.96, 0.063, 0.12, 0.1, 0.04),
      hit(DirectTouchPart.LEFT_FINGERS, -0.43, 0.96, 0.0, 0.14, 0.13, 0.2),
      hit(DirectTouchPart.RIGHT_FINGERS, 0.43, 0.96, 0.0, 0.14, 0.13, 0.2),
      hit(DirectTouchPart.LEFT_THIGH, -0.15, 0.88, 0.0, 0.17, 0.32, 0.21),
      hit(DirectTouchPart.RIGHT_THIGH, 0.15, 0.88, 0.0, 0.17, 0.32, 0.21),
      hit(DirectTouchPart.LEFT_SHIN, -0.15, 0.36, 0.0, 0.16, 0.3, 0.19),
      hit(DirectTouchPart.RIGHT_SHIN, 0.15, 0.36, 0.0, 0.16, 0.3, 0.19),
      hit(DirectTouchPart.LEFT_SOLE, -0.15, 0.1, 0.03, 0.12, 0.11, 0.19),
      hit(DirectTouchPart.RIGHT_SOLE, 0.15, 0.1, 0.03, 0.12, 0.11, 0.19),
      hit(DirectTouchPart.NAPE, 0.0, 2.57, -0.19, 0.21, 0.17, 0.13),
      hit(DirectTouchPart.LEFT_SHOULDER_BLADE, -0.17, 1.81, -0.16, 0.15, 0.16, 0.12),
      hit(DirectTouchPart.RIGHT_SHOULDER_BLADE, 0.17, 1.81, -0.16, 0.15, 0.16, 0.12),
      hit(DirectTouchPart.UPPER_BACK, 0.0, 1.84, -0.17, 0.26, 0.22, 0.12),
      hit(DirectTouchPart.BACK, 0.0, 1.55, -0.17, 0.25, 0.26, 0.12),
      hit(DirectTouchPart.LEFT_BUTTOCK, -0.14, 1.13, -0.17, 0.15, 0.16, 0.13),
      hit(DirectTouchPart.RIGHT_BUTTOCK, 0.14, 1.13, -0.17, 0.15, 0.16, 0.13)
   );
   private static final double REACH = 5.0;
   private static boolean pinKeyDown;
   private static final Map<String, double[]> BODY_ANCHORS = Map.ofEntries(
      Map.entry("bonfie", new double[]{0.392, 0.65, 1.244, 1.761, 1.811, 2.297}),
      Map.entry("chiku", new double[]{0.392, 0.67, 1.206, 1.669, 1.759, 2.25}),
      Map.entry("fexa", new double[]{0.392, 0.65, 1.213, 1.703, 1.79, 2.309}),
      Map.entry("frenni", new double[]{0.392, 0.67, 1.242, 1.622, 1.686, 2.25}),
      Map.entry("marie", new double[]{0.368, 0.677, 1.27, 1.746, 1.848, 2.391}),
      Map.entry("elora", new double[]{0.392, 0.651, 1.213, 1.644, 1.852, 2.309}),
      Map.entry("lucia", new double[]{0.392, 0.65, 1.213, 1.703, 1.799, 2.309}),
      Map.entry("rubie", new double[]{0.44, 0.56, 1.186, 1.41, 1.552, 1.956}),
      Map.entry("goldie", new double[]{0.392, 0.748, 1.242, 1.623, 1.765, 2.25}),
      Map.entry("malo", new double[]{0.392, 0.65, 1.213, 1.698, 1.702, 2.313}),
      Map.entry("renamon", new double[]{0.367, 0.676, 1.232, 1.746, 1.84, 2.381}),
      Map.entry("roxy", new double[]{0.392, 0.65, 1.213, 1.703, 1.79, 2.309}),
      Map.entry("miko", new double[]{0.392, 0.773, 1.219, 1.704, 1.84, 2.309}),
      Map.entry("nile", new double[]{0.346, 0.689, 1.212, 1.803, 1.861, 2.422}),
      Map.entry("sammy", new double[]{0.477, 0.743, 1.388, 1.838, 1.937, 2.446}),
      Map.entry("poppi", new double[]{0.477, 0.739, 1.343, 1.904, 1.96, 2.521}),
      Map.entry("celestia", new double[]{0.393, 0.741, 1.385, 1.789, 1.963, 2.425}),
      Map.entry("ballora", new double[]{0.367, 0.676, 1.263, 1.746, 1.843, 2.445}),
      Map.entry("ffreddy", new double[]{0.392, 0.67, 1.242, 1.729, 1.736, 2.25}),
      Map.entry("ffoxy", new double[]{0.392, 0.65, 1.213, 1.703, 1.79, 2.309}),
      Map.entry("lolbit", new double[]{0.392, 0.65, 1.213, 1.703, 1.79, 2.309}),
      Map.entry("ankha", new double[]{0.392, 0.65, 1.213, 1.706, 1.79, 2.309}),
      Map.entry("vilma", new double[]{0.392, 0.65, 1.278, 1.701, 1.783, 2.297}),
      Map.entry("eliza", new double[]{0.437, 0.674, 1.26, 1.739, 1.862, 2.445}),
      Map.entry("enni", new double[]{0.453, 0.668, 1.284, 1.755, 1.876, 2.46}),
      Map.entry("fluttershy", new double[]{0.465, 0.735, 1.373, 1.783, 1.956, 2.435}),
      Map.entry("rorre", new double[]{0.465, 0.735, 1.342, 1.78, 1.938, 2.435}),
      Map.entry("tsira", new double[]{0.405, 0.648, 1.276, 1.83, 1.845, 2.329}),
      Map.entry("ari", new double[]{0.43, 0.726, 1.269, 1.829, 1.886, 2.447}),
      Map.entry("siera", new double[]{0.537, 0.775, 1.428, 1.845, 2.02, 2.488}),
      Map.entry("tangle", new double[]{0.392, 0.65, 1.215, 1.709, 1.816, 2.334})
   );
   private static final double[] REFERENCE_ANCHORS = BODY_ANCHORS.get("bonfie");
   private static DirectTouchPart hovered;
   private static int liveEntity;
   private static long liveAt;
   private static final long HAIR_LIVE_MS = 250L;
   private static final double MAX_DISTANCE_SQ = 25.0;
   private static boolean poseKeyDown;
   private static long hairAnchorAt;
   private static boolean kissKeyDown;
   private static String liveGirl;
   private static final double HAIR_LIVE_LIMIT = 1.0;
   private static int entityId;
   private static double hoveredDistance;
   private static int hairAnchorEntity = -1;
   private static final double KISS_REACH = 1.6;
   private static final class_2960 TOUCH_FONT = new class_2960("bonfie", "touch");
   private static int lastDragFoleyTick;
   private static int heartbeat;
   private static final Map<String, class_243> LIVE;
   private static final Set<String> LYING_BONES = new HashSet<>(
      List.of(
         "pupil_dilation_0_1",
         "pupil_dilation_0_2",
         "r_lowerleg2",
         "r_lowerleg3",
         "bone2",
         "bone3",
         "finger1",
         "finger2",
         "finger3",
         "finger4",
         "finger5",
         "finger6",
         "finger7",
         "finger8"
      )
   );
   private static boolean squeezing;
   private static DirectTouchPart held;
   private static final List<dF> LYING_ZONES = List.of(
      lz(DirectTouchPart.LEFT_EYE, "pupil_dilation_0_1", null, 0.0, 0.07),
      lz(DirectTouchPart.RIGHT_EYE, "pupil_dilation_0_2", null, 0.0, 0.07),
      lz(DirectTouchPart.FACE, "*face", null, 0.0, 0.17),
      lz(DirectTouchPart.LEFT_EAR, "*ear_l", null, 0.0, 0.1),
      lz(DirectTouchPart.RIGHT_EAR, "*ear_r", null, 0.0, 0.1),
      lz(DirectTouchPart.HAIR, "*hair", null, 0.0, 0.15),
      lz(DirectTouchPart.HEAD, "Head", "*hair", 0.5, 0.22),
      lz(DirectTouchPart.NECK, "Head", null, 0.0, 0.09),
      lz(DirectTouchPart.CHEST, "booba", null, 0.0, 0.19),
      lz(DirectTouchPart.TORSO, "Body", "Head", 0.5, 0.18),
      lz(DirectTouchPart.WAIST, "Body", "Head", 0.15, 0.17),
      lz(DirectTouchPart.LEFT_SHOULDER, "LeftArm", null, 0.0, 0.1),
      lz(DirectTouchPart.RIGHT_SHOULDER, "RightArm", null, 0.0, 0.1),
      lz(DirectTouchPart.LEFT_UPPER_ARM, "LeftArm", "bone18", 0.55, 0.09),
      lz(DirectTouchPart.RIGHT_UPPER_ARM, "RightArm", "bone4", 0.55, 0.09),
      lz(DirectTouchPart.LEFT_FOREARM, "bone18", "bone19", 0.5, 0.085),
      lz(DirectTouchPart.RIGHT_FOREARM, "bone4", "bone5", 0.5, 0.085),
      lz(DirectTouchPart.LEFT_HAND, "bone18", "bone19", 1.12, 0.08),
      lz(DirectTouchPart.RIGHT_HAND, "bone4", "bone5", 1.12, 0.08),
      lz(DirectTouchPart.LEFT_THUMB, "bone19", "bone22", 1.6, 0.04),
      lz(DirectTouchPart.LEFT_INDEX_FINGER, "bone19", "bone24", 1.6, 0.04),
      lz(DirectTouchPart.LEFT_MIDDLE_FINGER, "bone19", "bone20", 1.6, 0.04),
      lz(DirectTouchPart.LEFT_LITTLE_FINGER, "bone19", "bone26", 1.6, 0.04),
      lz(DirectTouchPart.RIGHT_THUMB, "bone5", "bone12", 1.6, 0.04),
      lz(DirectTouchPart.RIGHT_INDEX_FINGER, "bone5", "bone10", 1.6, 0.04),
      lz(DirectTouchPart.RIGHT_MIDDLE_FINGER, "bone5", "bone6", 1.6, 0.04),
      lz(DirectTouchPart.RIGHT_LITTLE_FINGER, "bone5", "bone8", 1.6, 0.04),
      lz(DirectTouchPart.LEFT_THIGH, "LeftLeg", "r_lowerleg2", 0.5, 0.12),
      lz(DirectTouchPart.RIGHT_THIGH, "RightLeg", "r_lowerleg3", 0.5, 0.12),
      lz(DirectTouchPart.LEFT_SHIN, "r_lowerleg2", "bone2", 0.45, 0.1),
      lz(DirectTouchPart.RIGHT_SHIN, "r_lowerleg3", "bone3", 0.45, 0.1),
      lz(DirectTouchPart.LEFT_BUTTOCK, "Body_popa_r", null, 0.0, 0.12),
      lz(DirectTouchPart.RIGHT_BUTTOCK, "Body_popa_l", null, 0.0, 0.12),
      lz(DirectTouchPart.TAIL, "Body_tail", null, 0.0, 0.07),
      lz(DirectTouchPart.LEFT_HEEL, "*heel_l", null, 0.0, 0.07),
      lz(DirectTouchPart.RIGHT_HEEL, "*heel_r", null, 0.0, 0.07),
      lz(DirectTouchPart.LEFT_SOLE, "*heel_l", "*toes_l", 0.5, 0.09),
      lz(DirectTouchPart.RIGHT_SOLE, "*heel_r", "*toes_r", 0.5, 0.09),
      lz(DirectTouchPart.LEFT_BIG_TOE, "*finger5", null, 0.0, 0.025),
      lz(DirectTouchPart.LEFT_SECOND_TOE, "*finger6", null, 0.0, 0.025),
      lz(DirectTouchPart.LEFT_THIRD_TOE, "*finger7", null, 0.0, 0.025),
      lz(DirectTouchPart.LEFT_LITTLE_TOE, "*finger8", null, 0.0, 0.025),
      lz(DirectTouchPart.RIGHT_BIG_TOE, "*finger1", null, 0.0, 0.025),
      lz(DirectTouchPart.RIGHT_SECOND_TOE, "*finger2", null, 0.0, 0.025),
      lz(DirectTouchPart.RIGHT_THIRD_TOE, "*finger3", null, 0.0, 0.025),
      lz(DirectTouchPart.RIGHT_LITTLE_TOE, "*finger4", null, 0.0, 0.025)
   );
   private static double dragFoleyDistance;

   private static void drawTouchPulse(class_332 context, int cx, int cy, int color) {
      double var4 = (Math.sin(System.nanoTime() / 2.1E8) + 1.0) * 0.5;
      int var6 = 8 + (int)Math.round(var4 * 4.0);
      int var7 = 28 + (int)Math.round(var4 * 24.0) << 24 | color & 16777215;
      int var8 = 1040187392 | color & 16777215;
      outline(context, cx - var6, cy - var6, cx + var6, cy + var6, var7);
      outline(context, cx - 4, cy - 4, cx + 4, cy + 4, var8);
   }

   public static boolean onAttack(class_310 client) {
      if (entityId >= 0 && client.field_1724 != null && client.field_1687 != null) {
         GirlEntity var1 = girl(client);
         if (var1 == null) {
            return true;
         } else {
            DirectTouchPart var2 = findHit(client, var1);
            if (var2 != null && held == null) {
               held = var2;
               lastDragFoleyTick = var1.field_6012 - 8;
               dragFoleyDistance = 0.0;
               hovered = var2;
               dN.grab(var1, var2);
               if (var2 != DirectTouchPart.LEFT_EYE && var2 != DirectTouchPart.RIGHT_EYE) {
                  FaceAnimator.maybeTriggerTouchSquint(var1);
               } else {
                  FaceAnimator.triggerFlirtyBlink(var1);
               }

               sendGesture(var1, null);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static void sendContact(GirlEntity girl, DirectTouchPart part, boolean squeezed) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.writeByte(part.ordinal());
      var3.writeBoolean(squeezed);
      ClientPlayNetworking.send(Ev.DIRECT_TOUCH_CONTACT, var3);
   }

   public static void init() {
      ClientTickEvents.START_CLIENT_TICK.register(dH::startTick);
      ClientTickEvents.END_CLIENT_TICK.register(dH::tick);
      HudRenderCallback.EVENT.register(dH::render);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> forget(client));
   }

   private static dG hairBox(GirlEntity girl) {
      String var1 = girl.girlAssetId();

      return switch (var1) {
         case "frenni" -> hit(DirectTouchPart.BRAID, 0.05, 2.25, -0.65, 0.17, 0.52, 0.34);
         case "goldie" -> hit(DirectTouchPart.PONYTAIL, 0.02, 2.33, -0.36, 0.35, 0.52, 0.33);
         default -> null;
      };
   }

   private static DirectTouchPart findLyingHit(class_243 origin, class_243 direction, double reach, GirlEntity girl) {
      if (liveEntity == girl.method_5628() && System.currentTimeMillis() - liveAt <= 500L) {
         class_243 var5 = new class_243(1.0, 0.0, 0.0);
         class_243 var6 = new class_243(0.0, 0.0, 1.0);
         DirectTouchPart var7 = null;
         double var8 = Double.MAX_VALUE;
         int var10 = Integer.MAX_VALUE;

         for (dF var12 : LYING_ZONES) {
            class_243 var13 = livePoint(var12.from);
            if (var13 != null) {
               class_243 var14 = var12.to == null ? var13 : mid(var13, livePoint(var12.to), var12.t);
               if (var14 != null) {
                  dG var15 = hit(var12.part, 0.0, 0.0, 0.0, var12.radius, var12.radius, var12.radius);
                  double var16 = intersectionDistance(origin, direction, var14, var5, var6, var15);
                  if (!(var16 < 0.0) && !(var16 > reach)) {
                     int var18 = hitPriority(var12.part);
                     if (var18 < var10 || var18 == var10 && var16 < var8) {
                        var10 = var18;
                        var8 = var16;
                        var7 = var12.part;
                     }
                  }
               }
            }
         }

         hoveredDistance = var7 == null ? Double.MAX_VALUE : var8;
         return var7;
      } else {
         return null;
      }
   }

   private static class_243 mid(class_243 a, class_243 b, double t) {
      return a != null && b != null ? a.method_1019(b.method_1020(a).method_1021(t)) : null;
   }

   private static void togglePin(class_310 client, GirlEntity girl) {
      DirectTouchPart var2 = held != null ? held : hovered;
      Boolean var3 = dN.togglePin(girl, var2, held != null);
      if (var3 != null && client.field_1724 != null) {
         client.field_1724
            .method_7353(
               class_2561.method_43469(var3 ? "bonfie.touch.pinned" : "bonfie.touch.unpinned", new Object[]{class_2561.method_43471(var2.translationKey())}),
               true
            );
      }
   }

   private dH() {
   }

   private static void togglePose(class_310 client, GirlEntity girl) {
      if (held == null) {
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(girl.method_5628());
         var2.writeBoolean(!girl.isTouchLying());
         ClientPlayNetworking.send(Ev.DIRECT_TOUCH_POSE, var2);
      }
   }

   public static boolean isActive() {
      return entityId >= 0;
   }

   private static class_243 hairCentre(GirlEntity girl, dG box, class_243 right, class_243 forward) {
      class_243 var4 = girl.method_19538().method_1019(right.method_1021(box.x)).method_1031(0.0, box.y, 0.0).method_1019(forward.method_1021(box.z));
      double[] var5 = hairAnchorOffset(girl.girlAssetId());
      if (var5 != null && hairAnchor != null && hairAnchorEntity == girl.method_5628() && System.currentTimeMillis() - hairAnchorAt <= 250L) {
         class_243 var6 = hairAnchor.method_1019(right.method_1021(var5[0])).method_1031(0.0, var5[1], 0.0).method_1019(forward.method_1021(var5[2]));
         return var6.method_1022(var4) <= 1.0 ? var6 : var4;
      } else {
         return var4;
      }
   }

   private static void forget(class_310 client) {
      GirlEntity var1 = girl(client);
      if (var1 != null) {
         if (held != null && client.method_1562() != null) {
            sendGesture(var1, null);
         }

         dN.finish(var1);
      }

      if (held != null && client.field_1724 != null) {
         PlayerContactAnimation.play(client, client.field_1724.method_5628(), entityId, "");
      }

      entityId = -1;
      pv.stop(client);
      hovered = null;
      held = null;
      heartbeat = 0;
   }

   private static void spawnBackgroundHearts(class_310 client) {
      class_4184 var1 = client.field_1773.method_19418();
      class_243 var2 = class_243.method_1030(0.0F, var1.method_19330()).method_1029();
      class_243 var3 = new class_243(-var2.field_1350, 0.0, var2.field_1352);
      double var4 = cI.getTouchHeartDistanceTenths() / 10.0;

      for (int var6 = 0; var6 < 2; var6++) {
         double var7 = Math.max(0.8, var4 - 0.5) + client.field_1687.field_9229.method_43058();
         double var9 = (client.field_1687.field_9229.method_43058() - 0.5) * var4;
         class_243 var11 = client.field_1724.method_19538().method_1019(var2.method_1021(var7)).method_1019(var3.method_1021(var9));
         client.field_1687
            .method_8406(
               EW.CONTACT_HEART,
               var11.field_1352,
               client.field_1724.method_23318() + 0.45 + client.field_1687.field_9229.method_43058() * 3.2,
               var11.field_1350,
               0.0,
               0.004,
               0.0
            );
      }
   }

   public static boolean isActiveFor(int id) {
      return entityId == id;
   }

   private static double intersectionDistance(class_243 origin, class_243 direction, class_243 center, class_243 right, class_243 forward, dG box) {
      class_243 var6 = origin.method_1020(center);
      double var7 = var6.method_1026(right) / box.radiusX;
      double var9 = var6.field_1351 / box.radiusY;
      double var11 = var6.method_1026(forward) / box.radiusZ;
      double var13 = direction.method_1026(right) / box.radiusX;
      double var15 = direction.field_1351 / box.radiusY;
      double var17 = direction.method_1026(forward) / box.radiusZ;
      double var19 = var13 * var13 + var15 * var15 + var17 * var17;
      double var21 = 2.0 * (var7 * var13 + var9 * var15 + var11 * var17);
      double var23 = var7 * var7 + var9 * var9 + var11 * var11 - 1.0;
      double var25 = var21 * var21 - 4.0 * var19 * var23;
      if (!(var25 < 0.0) && !(var19 < 1.0E-9)) {
         double var27 = Math.sqrt(var25);
         double var29 = (-var21 - var27) / (2.0 * var19);
         if (var29 >= 0.0) {
            return var29;
         } else {
            double var31 = (-var21 + var27) / (2.0 * var19);
            return var31 >= 0.0 ? var31 : -1.0;
         }
      } else {
         return -1.0;
      }
   }

   public static boolean mouseDelta(double dx, double dy) {
      if (held != null && (dx != 0.0 || dy != 0.0)) {
         class_310 var4 = class_310.method_1551();
         GirlEntity var5 = girl(var4);
         if (var5 != null && var4.field_1755 == null && var4.field_1690.field_1886.method_1434()) {
            double var6 = (Double)var4.field_1690.method_42495().method_41753() * 0.6 + 0.2;
            double var8 = var6 * var6 * var6 * 8.0 * 1.55;
            dN.drag(var5, held, dx * var8, dy * var8);
            dragFoleyDistance = Math.min(64.0, dragFoleyDistance + Math.hypot(dx, dy));
            if (!squeezing && dragFoleyDistance >= 4.0 && var5.field_6012 - lastDragFoleyTick >= 8 && var4.method_1562() != null) {
               class_2540 var10 = PacketByteBufs.create();
               var10.writeInt(var5.method_5628());
               var10.writeByte(held.ordinal());
               ClientPlayNetworking.send(Ht.DRAG_FOLEY, var10);
               lastDragFoleyTick = var5.field_6012;
               dragFoleyDistance = 0.0;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static GirlEntity girl(class_310 client) {
      return client.field_1687 != null && client.field_1687.method_8469(entityId) instanceof GirlEntity var1 ? var1 : null;
   }

   private static void sendMode(GirlEntity girl, boolean enabled) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(girl.method_5628());
      var2.writeBoolean(enabled);
      ClientPlayNetworking.send(Ev.DIRECT_TOUCH_MODE, var2);
   }

   private static void render(class_332 context, float tickDelta) {
      if (entityId >= 0) {
         class_310 var2 = class_310.method_1551();
         GirlEntity var3 = girl(var2);
         if (var3 != null && var2.field_1755 == null) {
            int var4 = context.method_51421() / 2;
            int var5 = context.method_51443() / 2;
            iV var6 = iX.paletteForGirl(var3);
            int var7 = var6.accent();
            int var8 = context.method_51421();
            int var9 = context.method_51443();
            if (cI.isTouchVignette()) {
               context.method_25294(0, 0, var8, 5, alpha(var6.accentDim(), 36));
               context.method_25294(0, var9 - 5, var8, var9, alpha(var6.accentDim(), 36));
               context.method_25294(0, 5, 5, var9 - 5, alpha(var6.accentDim(), 24));
               context.method_25294(var8 - 5, 5, var8, var9 - 5, alpha(var6.accentDim(), 24));
            }

            if (held != null && cI.isTouchPulse()) {
               drawTouchPulse(context, var4, var5, var7);
            }

            if (hovered != null && cI.isTouchLabels()) {
               class_5250 var10 = class_2561.method_43471(hovered.translationKey())
                  .method_27694(style -> style.method_27704(TOUCH_FONT).method_36139(var6.title() & 16777215).method_10982(true));
               class_5250 var11 = class_2561.method_43469(held == null ? "bonfie.touch.hover" : "bonfie.touch.dragging", new Object[]{var10})
                  .method_27694(style -> style.method_27704(TOUCH_FONT));
               int var12 = var2.field_1772.method_27525(var11) + 12;
               context.method_25294(var4 - var12 / 2, var5 + 11, var4 + var12 / 2, var5 + 27, -1307964912);
               context.method_25294(var4 - var12 / 2, var5 + 11, var4 - var12 / 2 + 2, var5 + 27, var7);
               context.method_27534(var2.field_1772, var11, var4, var5 + 15, var6.label());
            }

            if (cI.isTouchLabels()) {
               class_5250 var19 = class_2561.method_43471("bonfie.touch.world_hint").method_27694(style -> style.method_27704(TOUCH_FONT));
               int var21 = var2.field_1772.method_27525(var19) + 14;
               byte var23 = 9;
               byte var13 = 9;
               context.method_25294(var23, var13, var23 + var21, var13 + 17, -1945696499);
               context.method_25294(var23, var13 + 15, var23 + var21, var13 + 17, var7);
               context.method_27535(var2.field_1772, var19, var23 + 7, var13 + 4, var6.subtitle());
            }

            if (var3.canTouchLie()) {
               String[] var20 = new String[]{
                  var3.isTouchLying() ? "bonfie.touch.key_rise" : "bonfie.touch.key_lie", "bonfie.touch.key_pin", "bonfie.touch.key_kiss"
               };
               int var22 = var9 / 2 - 30;

               for (String var15 : var20) {
                  class_5250 var16 = class_2561.method_43471(var15).method_27694(style -> style.method_27704(TOUCH_FONT));
                  int var17 = var2.field_1772.method_27525(var16) + 14;
                  int var18 = var8 - 9 - var17;
                  context.method_25294(var18, var22, var18 + var17, var22 + 17, -1945696499);
                  context.method_25294(var18 + var17 - 2, var22, var18 + var17, var22 + 17, var7);
                  context.method_27535(var2.field_1772, var16, var18 + 7, var22 + 4, var6.subtitle());
                  var22 += 20;
               }
            }
         }
      }
   }

   private static dG hit(DirectTouchPart part, double x, double y, double z, double radiusX, double radiusY, double radiusZ) {
      return new dG(part, x, y, z, radiusX, radiusY, radiusZ);
   }

   private static void outline(class_332 context, int left, int top, int right, int bottom, int color) {
      context.method_25294(left, top, right, top + 1, color);
      context.method_25294(left, bottom - 1, right, bottom, color);
      context.method_25294(left, top + 1, left + 1, bottom - 1, color);
      context.method_25294(right - 1, top + 1, right, bottom - 1, color);
   }

   private static class_243 livePoint(String key) {
      return switch (key) {
         case "*face" -> {
            class_243 var3 = mid(LIVE.get("pupil_dilation_0_1"), LIVE.get("pupil_dilation_0_2"), 0.5);
            yield var3 != null ? var3 : mid(LIVE.get("Head"), livePoint("*hair"), 0.35);
         }
         case "*ear_l" -> first(dN.leftEarBones(liveGirl));
         case "*ear_r" -> first(dN.rightEarBones(liveGirl));
         case "*hair" -> first(dN.hairBones(liveGirl));
         case "*heel_l" -> mid(LIVE.get("r_lowerleg2"), LIVE.get("bone2"), 1.15);
         case "*heel_r" -> mid(LIVE.get("r_lowerleg3"), LIVE.get("bone3"), 1.15);
         case "*toes_l" -> average("finger5", "finger6", "finger7", "finger8");
         case "*toes_r" -> average("finger1", "finger2", "finger3", "finger4");
         default -> (class_243)LIVE.get(key);
      };
   }

   private static void sendGesture(GirlEntity girl, DirectTouchPart part) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(girl.method_5628());
      var2.writeByte(part == null ? 0 : part.ordinal() + 1);
      ClientPlayNetworking.send(Ev.DIRECT_TOUCH_GESTURE, var2);
   }

   public static void trackHair(BakedGeoModel model, GirlEntity girl) {
      dG var2 = hairBox(girl);
      if (var2 != null) {
         List var3 = dN.partBones(model, girl, var2.part);
         if (!var3.isEmpty()) {
            double var4 = 0.0;
            double var6 = 0.0;
            double var8 = 0.0;

            for (GeoBone var11 : var3) {
               if (!var11.isTrackingMatrices()) {
                  var11.setTrackingMatrices(true);
                  return;
               }

               Vector3d var12 = var11.getWorldPosition();
               var4 += var12.x;
               var6 += var12.y;
               var8 += var12.z;
            }

            hairAnchorEntity = girl.method_5628();
            hairAnchor = new class_243(var4 / var3.size(), var6 / var3.size(), var8 / var3.size());
            hairAnchorAt = System.currentTimeMillis();
         }
      }
   }

   private static dG tailBox(GirlEntity girl) {
      String var1 = girl.girlAssetId();

      return switch (var1) {
         case "bonfie" -> hit(DirectTouchPart.TAIL, 0.0, 1.44, -0.27, 0.1, 0.12, 0.12);
         case "frenni" -> hit(DirectTouchPart.TAIL, 0.0, 1.4, -0.27, 0.1, 0.12, 0.12);
         case "goldie" -> hit(DirectTouchPart.TAIL, 0.0, 1.4, -0.27, 0.1, 0.12, 0.12);
         case "fexa" -> hit(DirectTouchPart.TAIL, 0.0, 1.53, -0.79, 0.16, 0.31, 0.58);
         case "elora" -> hit(DirectTouchPart.TAIL, 0.0, 0.76, -0.54, 0.21, 0.78, 0.45);
         case "lucia" -> hit(DirectTouchPart.TAIL, 0.0, 0.91, -0.61, 0.19, 0.65, 0.53);
         case "malo" -> hit(DirectTouchPart.TAIL, 0.0, 0.77, -0.63, 0.25, 0.77, 0.45);
         case "renamon" -> hit(DirectTouchPart.TAIL, 0.0, 0.77, -0.67, 0.24, 0.78, 0.51);
         case "roxy" -> hit(DirectTouchPart.TAIL, 0.0, 0.97, -0.61, 0.19, 0.59, 0.48);
         case "nile" -> hit(DirectTouchPart.TAIL, 0.0, 1.41, -0.57, 0.1, 0.12, 0.39);
         case "ffoxy", "lolbit" -> hit(DirectTouchPart.TAIL, 0.0, 1.755, -0.66, 0.14, 0.55, 0.42);
         case "tangle" -> hit(DirectTouchPart.TAIL, 0.0, 1.36, -0.785, 0.14, 0.22, 0.555);
         case "ankha" -> hit(DirectTouchPart.TAIL, 0.0, 0.994, -0.522, 0.08, 0.56, 0.39);
         case "tsira" -> hit(DirectTouchPart.TAIL, 0.0, 1.51, -0.875, 0.13, 0.36, 0.78);
         case "fluttershy" -> hit(DirectTouchPart.TAIL, 0.0, 1.078, -0.623, 0.21, 0.57, 0.42);
         case "vilma" -> hit(DirectTouchPart.TAIL, 0.0, 1.442, -0.273, 0.08, 0.11, 0.11);
         case "ari" -> hit(DirectTouchPart.TAIL, 0.0, 0.901, -0.387, 0.189, 0.7, 0.292);
         case "siera" -> hit(DirectTouchPart.TAIL, 0.0, 1.136, -0.624, 0.255, 0.568, 0.412);
         default -> null;
      };
   }

   private static double mapHeight(GirlEntity girl, double y) {
      double[] var3 = BODY_ANCHORS.get(girl.girlAssetId());
      if (var3 == null) {
         return y;
      } else {
         int var4 = REFERENCE_ANCHORS.length - 1;
         if (y <= REFERENCE_ANCHORS[0]) {
            return y + var3[0] - REFERENCE_ANCHORS[0];
         } else if (y >= REFERENCE_ANCHORS[var4]) {
            return y + var3[var4] - REFERENCE_ANCHORS[var4];
         } else {
            for (int var5 = 1; var5 <= var4; var5++) {
               if (y <= REFERENCE_ANCHORS[var5]) {
                  double var6 = REFERENCE_ANCHORS[var5] - REFERENCE_ANCHORS[var5 - 1];
                  double var8 = var6 <= 1.0E-6 ? 0.0 : (y - REFERENCE_ANCHORS[var5 - 1]) / var6;
                  return var3[var5 - 1] + (var3[var5] - var3[var5 - 1]) * var8;
               }
            }

            return y;
         }
      }
   }

   public static void toggle(GirlEntity girl) {
      class_310 var1 = class_310.method_1551();
      if (entityId == girl.method_5628()) {
         disable(var1, true, false);
      } else {
         if (entityId >= 0) {
            disable(var1, true, false);
         }

         entityId = girl.method_5628();
         hovered = null;
         held = null;
         heartbeat = 0;
         dN.begin(girl);
         pv.start(var1);
         sendMode(girl, true);
         if (var1.field_1724 != null) {
            var1.field_1724.method_7353(class_2561.method_43469("bonfie.touch.enabled", new Object[]{girl.girlDisplayName()}), true);
         }

         Tutorials.offerLater(Tutorial.TOUCH, null, girl.method_5628());
      }
   }

   private static class_243 toeCentre(GeoBone bone) {
      class_4587 var1 = new class_4587();
      var1.method_23760().method_23761().set(GeckoBoneMatrices.world(bone));
      RenderUtils.translateAwayFromPivotPoint(var1, bone);
      Vector3f var2 = new Vector3f(Float.POSITIVE_INFINITY);
      Vector3f var3 = new Vector3f(Float.NEGATIVE_INFINITY);
      boolean var4 = false;

      for (GeoCube var6 : bone.getCubes()) {
         var1.method_22903();
         RenderUtils.translateToPivotPoint(var1, var6);
         RenderUtils.rotateMatrixAroundCube(var1, var6);
         RenderUtils.translateAwayFromPivotPoint(var1, var6);

         for (GeoQuad var10 : var6.quads()) {
            if (var10 != null) {
               for (GeoVertex var14 : var10.vertices()) {
                  Vector3f var15 = var1.method_23760().method_23761().transformPosition(new Vector3f(var14.position()));
                  var2.min(var15);
                  var3.max(var15);
                  var4 = true;
               }
            }
         }

         var1.method_22909();
      }

      return var4 ? new class_243((var2.x + var3.x) * 0.5, (var2.y + var3.y) * 0.5, (var2.z + var3.z) * 0.5) : null;
   }

   private static void drainBindings(class_310 client, int... keys) {
      for (class_304 var5 : client.field_1690.field_1839) {
         for (int var9 : keys) {
            if (var5.method_1417(var9, 0)) {
               while (var5.method_1436()) {
               }
            }
         }
      }
   }

   private static boolean isEar(DirectTouchPart part) {
      return part == DirectTouchPart.LEFT_EAR || part == DirectTouchPart.RIGHT_EAR;
   }

   public static void trackBones(BakedGeoModel model, GirlEntity girl) {
      if (girl.method_5628() == entityId) {
         if (cG.accepts(girl)) {
            cG.track(model, girl);
         } else if (girl.isTouchPoseActive()) {
            if (liveEntity != girl.method_5628()) {
               LIVE.clear();
               liveEntity = girl.method_5628();
               liveGirl = girl.girlAssetId();
            }

            HashSet var2 = new HashSet<>(LYING_BONES);
            var2.addAll(List.of(dN.hairBones(liveGirl)));
            var2.addAll(List.of(dN.leftEarBones(liveGirl)));
            var2.addAll(List.of(dN.rightEarBones(liveGirl)));

            for (String var4 : var2) {
               GeoBone var5 = (GeoBone)model.getBone(var4).orElse(null);
               if (var5 != null) {
                  if (!var5.isTrackingMatrices()) {
                     var5.setTrackingMatrices(true);
                  } else {
                     Vector3d var6 = var5.getWorldPosition();
                     LIVE.put(var4, new class_243(var6.x, var6.y, var6.z));
                     if (var4.startsWith("finger")) {
                        class_243 var7 = toeCentre(var5);
                        if (var7 != null) {
                           LIVE.put(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","*">(var4), var7);
                        } else {
                           LIVE.remove(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","*">(var4));
                        }
                     }
                  }
               }
            }

            liveAt = System.currentTimeMillis();
         }
      }
   }

   static int hitPriority(DirectTouchPart part) {
      return switch (part) {
         case LEFT_EYE, RIGHT_EYE, LEFT_EAR, RIGHT_EAR, LEFT_THUMB, LEFT_INDEX_FINGER, LEFT_MIDDLE_FINGER, LEFT_LITTLE_FINGER, RIGHT_THUMB, RIGHT_INDEX_FINGER, RIGHT_MIDDLE_FINGER, RIGHT_LITTLE_FINGER -> 0;
         case HAIR -> 0;
         case BRAID, PONYTAIL -> 0;
         case LEFT_BIG_TOE, LEFT_SECOND_TOE, LEFT_THIRD_TOE, LEFT_LITTLE_TOE, RIGHT_BIG_TOE, RIGHT_SECOND_TOE, RIGHT_THIRD_TOE, RIGHT_LITTLE_TOE -> 0;
         case LEFT_HEEL, RIGHT_HEEL, LEFT_SOLE, RIGHT_SOLE -> 1;
         case LEFT_CHEEK, RIGHT_CHEEK, FACE -> 1;
         case HEAD -> 3;
         default -> 2;
      };
   }

   private static DirectTouchPart findHit(class_310 client, GirlEntity girl) {
      class_4184 var2 = client.field_1773.method_19418();
      class_243 var3 = var2.method_19326();
      class_243 var4 = class_243.method_1030(var2.method_19329(), var2.method_19330()).method_1029();
      double var5 = 5.0;
      if (client.field_1765 != null && client.field_1765.method_17783() == class_240.field_1332) {
         var5 = Math.min(var5, var3.method_1022(client.field_1765.method_17784()) + 0.04);
      }

      if (cG.accepts(girl)) {
         cD var23 = cG.pick(girl, var3, var4, var5);
         hoveredDistance = var23 == null ? Double.MAX_VALUE : var23.distance();
         return var23 == null ? null : var23.part();
      } else if (girl.isTouchPoseActive()) {
         return findLyingHit(var3, var4, var5, girl);
      } else {
         float var7 = (float)Math.toRadians(girl.field_6283);
         class_243 var8 = new class_243(-Math.sin(var7), 0.0, Math.cos(var7));
         class_243 var9 = new class_243(-var8.field_1350, 0.0, var8.field_1352);
         boolean var10 = var3.method_1020(girl.method_19538()).method_1026(var8) < 0.0;
         DirectTouchPart var11 = null;
         double var12 = Double.MAX_VALUE;
         int var14 = Integer.MAX_VALUE;

         for (dG var16 : HITBOXES) {
            if ((!var16.part.behind() || var10) && (!var16.part.frontOnly() || !var10)) {
               double var17 = mapHeight(girl, var16.y) + ("bonfie".equals(girl.girlAssetId()) && isEar(var16.part) ? 0.2 : 0.0);
               class_243 var19 = girl.method_19538().method_1019(var9.method_1021(var16.x)).method_1031(0.0, var17, 0.0).method_1019(var8.method_1021(var16.z));
               double var20 = intersectionDistance(var3, var4, var19, var9, var8, var16);
               if (!(var20 < 0.0) && !(var20 > var5)) {
                  int var22 = hitPriority(var16.part);
                  if (var22 < var14 || var22 == var14 && var20 < var12) {
                     var14 = var22;
                     var12 = var20;
                     var11 = var16.part;
                  }
               }
            }
         }

         for (dG var18 : new dG[]{tailBox(girl), hairBox(girl)}) {
            if (var18 != null && var10) {
               class_243 var27 = var18.part == DirectTouchPart.TAIL
                  ? girl.method_19538().method_1019(var9.method_1021(var18.x)).method_1031(0.0, var18.y, 0.0).method_1019(var8.method_1021(var18.z))
                  : hairCentre(girl, var18, var9, var8);
               double var28 = intersectionDistance(var3, var4, var27, var9, var8, var18);
               if (!(var28 < 0.0) && !(var28 > var5)) {
                  int var29 = hitPriority(var18.part);
                  if (var29 < var14 || var29 == var14 && var28 < var12) {
                     var14 = var29;
                     var12 = var28;
                     var11 = var18.part;
                  }
               }
            }
         }

         hoveredDistance = var11 == null ? Double.MAX_VALUE : var12;
         return var11;
      }
   }

   private static class_243 average(String... names) {
      class_243 var1 = class_243.field_1353;

      for (String var5 : names) {
         class_243 var6 = LIVE.get(var5);
         if (var6 == null) {
            return null;
         }

         var1 = var1.method_1019(var6);
      }

      return var1.method_1021(1.0 / names.length);
   }

   private static double[] hairAnchorOffset(String girlId) {
      return switch (girlId) {
         case "frenni" -> new double[]{-0.033, 0.049, -0.163};
         case "goldie" -> new double[]{0.054, -0.542, -0.081};
         default -> null;
      };
   }

   private static void tick(class_310 client) {
      if (entityId >= 0) {
         GirlEntity var1 = girl(client);
         if (client.field_1724 != null && client.field_1687 != null && var1 != null && var1.method_5805()) {
            if (var1.method_5858(client.field_1724) > 25.0) {
               disable(client, true, true);
            } else {
               pv.keepPlaying(client);
               if (++heartbeat >= 20) {
                  heartbeat = 0;
                  sendMode(var1, true);
               }

               if (cI.isTouchHearts() && var1.field_6012 % cI.getTouchHeartIntervalTicks() == 0) {
                  spawnBackgroundHearts(client);
               }

               if (held == null) {
                  hovered = findHit(client, var1);
               } else {
                  boolean var2 = held.squeezable() && client.field_1690.field_1904.method_1434() && client.field_1690.field_1886.method_1434();
                  if (var2 != squeezing) {
                     squeezing = var2;
                     dN.squeeze(var1, held, var2);
                     if (var2) {
                        FaceAnimator.maybeTriggerTouchSquint(var1);
                        sendContact(var1, held, true);
                     }
                  }

                  if (!client.field_1690.field_1886.method_1434()) {
                     DirectTouchPart var3 = held;
                     held = null;
                     squeezing = false;
                     dN.release(var1, var3);
                     PlayerContactAnimation.play(client, client.field_1724.method_5628(), var1.method_5628(), "");
                     sendGesture(var1, null);
                     sendContact(var1, var3, false);
                     hovered = findHit(client, var1);
                  }
               }
            }
         } else {
            forget(client);
         }
      }
   }

   static {
      for (dF var1 : LYING_ZONES) {
         if (!var1.from.startsWith("*")) {
            LYING_BONES.add(var1.from);
         }

         if (var1.to != null && !var1.to.startsWith("*")) {
            LYING_BONES.add(var1.to);
         }
      }

      LIVE = new HashMap<>();
      liveEntity = -1;
      liveGirl = "bonfie";
      hoveredDistance = Double.MAX_VALUE;
      entityId = -1;
   }

   private static void startTick(class_310 client) {
      if (entityId >= 0 && client.field_1724 != null && client.field_1755 == null) {
         GirlEntity var1 = girl(client);
         if (var1 != null && var1.canTouchLie()) {
            long var2 = client.method_22683().method_4490();
            boolean var4 = class_3675.method_15987(var2, 86);
            boolean var5 = class_3675.method_15987(var2, 67);
            boolean var6 = class_3675.method_15987(var2, 69);
            drainBindings(client, 86, 67, 69);
            if (var4 && !poseKeyDown) {
               togglePose(client, var1);
            }

            if (var5 && !pinKeyDown) {
               togglePin(client, var1);
            }

            if (var6 && !kissKeyDown) {
               kiss(client, var1);
            }

            poseKeyDown = var4;
            pinKeyDown = var5;
            kissKeyDown = var6;
         }
      } else {
         kissKeyDown = false;
         pinKeyDown = false;
         poseKeyDown = false;
      }
   }

   private static void kiss(class_310 client, GirlEntity girl) {
      if (hovered != null && !(hoveredDistance > 1.6) && client.field_1724 != null) {
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(girl.method_5628());
         var2.writeByte(hovered.ordinal());
         ClientPlayNetworking.send(Ev.DIRECT_TOUCH_KISS, var2);
         if (client.field_1687.field_9229.method_43057() < 0.45F) {
            dN.wiggleToes(girl, client.field_1687.field_9229.method_43057() < 0.3F ? 2 : 1);
         }

         class_4184 var3 = client.field_1773.method_19418();
         class_243 var4 = var3.method_19326()
            .method_1019(class_243.method_1030(var3.method_19329(), var3.method_19330()).method_1021(Math.max(0.2, hoveredDistance - 0.05)));

         for (int var5 = 0; var5 < 3; var5++) {
            client.field_1687
               .method_8406(
                  EW.CONTACT_HEART,
                  var4.field_1352 + (client.field_1687.field_9229.method_43058() - 0.5) * 0.12,
                  var4.field_1351 + client.field_1687.field_9229.method_43058() * 0.1,
                  var4.field_1350 + (client.field_1687.field_9229.method_43058() - 0.5) * 0.12,
                  0.0,
                  0.02,
                  0.0
               );
         }
      } else {
         if (client.field_1724 != null) {
            client.field_1724.method_7353(class_2561.method_43471("bonfie.touch.kiss_closer"), true);
         }
      }
   }

   private static void disable(class_310 client, boolean notifyServer, boolean distance) {
      GirlEntity var3 = girl(client);
      if (var3 != null) {
         if (held != null) {
            if (client.field_1724 != null) {
               PlayerContactAnimation.play(client, client.field_1724.method_5628(), var3.method_5628(), "");
            }

            sendGesture(var3, null);
         }

         dN.finish(var3);
         if (notifyServer) {
            sendMode(var3, false);
         }
      }

      entityId = -1;
      pv.stop(client);
      hovered = null;
      held = null;
      heartbeat = 0;
      dragFoleyDistance = 0.0;
      if (distance && client.field_1724 != null) {
         client.field_1724.method_7353(class_2561.method_43471("bonfie.touch.disabled_distance"), true);
      }
   }

   private static int alpha(int color, int alpha) {
      return alpha << 24 | color & 16777215;
   }

   private static dF lz(DirectTouchPart part, String from, String to, double t, double radius) {
      return new dF(part, from, to, t, radius);
   }

   private static class_243 first(String[] names) {
      for (String var4 : names) {
         class_243 var5 = LIVE.get(var4);
         if (var5 != null) {
            return var5;
         }
      }

      return null;
   }
}
