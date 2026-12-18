package ru.bonfiemod.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_1041;
import net.minecraft.class_1109;
import net.minecraft.class_156;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_7833;
import net.minecraft.class_4597.class_4598;
import org.joml.Vector3f;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.zW;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

public final class BonfieHeadIcon {
   static final class_2960 GEOMETRY = new class_2960("bonfie", "geo/bonfie_creative_head.geo.json");
   static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/bonfie.png");
   static final class_2960 FACE_TEXTURE = new class_2960("bonfie", "textures/entity/bonfie_face.png");
   static final class_2960 ICONS = new class_2960("minecraft", "textures/gui/icons.png");
   static final GeoModel<GeoAnimatable> MODEL = new GeoModel<GeoAnimatable>() {
      public class_2960 getModelResource(GeoAnimatable object) {
         return BonfieHeadIcon.GEOMETRY;
      }

      public class_2960 getTextureResource(GeoAnimatable object) {
         return BonfieHeadIcon.TEXTURE;
      }

      public class_2960 getAnimationResource(GeoAnimatable object) {
         return new class_2960("bonfie", "animations/bonfie.animation.json");
      }
   };
   static final GeoObjectRenderer<GeoAnimatable> RENDERER = new GeoObjectRenderer(MODEL);
   static final float LID = 0.5F;
   static final float LID_OPEN = 0.08F;
   static final float LID_SMILE = 0.3F;
   static final float CLOSE_Y = 1.4F;
   static final float CLOSE_SCALE = 2.3F;
   static final float LOWER_CLOSE_Y = -1.2F;
   static final String CLOSED_MOUTH = "bone37";
   static final String SMILE = "mouth_emo_smile";
   static final String GRIN = "mouth_emo_grin";
   static final String[][] CHEEK_LEVELS = GirlFaceOverlayLayer.CHEEK_LEVELS;
   static final String[] OVERLAYS = new String[]{
      "mouth_emo_smile", "mouth_emo_grin", "cheek1", "cheek2", "cheek_warm1", "cheek_warm2", "cheek_bright1", "cheek_bright2"
   };
   static final float YAW_MAX = 25.0F;
   static final float PITCH_MAX = 15.0F;
   static final zW REACH = zW.DEFAULT;
   static final float PUPIL_SHARE = 0.82F;
   static final long BLINK_MS = 170L;
   static final long WINK_MS = 460L;
   static final long POKE_EYES_MS = 650L;
   static final long HEART_MS = 1300L;
   static final float HOLD_S = 0.35F;
   static final float FADE_S = 1.8F;
   static final int POKES_FOR_SURPRISE = 5;
   static final Random RANDOM = new Random();
   static long lastFrame;
   static float yaw;
   static float pitch;
   static float pupilX;
   static float pupilY;
   static float smile;
   static float blush;
   static float holdLeft;
   static boolean grin;
   static long nextBlinkAt;
   static long blinkStart = -1L;
   static long winkStart = -1L;
   static long pokeStart = -1L;
   static long heartStart = -1L;
   static int winkEye;
   static int pokes;
   static long lastPoke;
   static long nextIdleSmileAt;
   static long nextSquintAt;
   static long squintUntil;
   static float lidRest = 0.08F;
   static Object lastHovered;
   static long lastScroll;

   BonfieHeadIcon() {
   }

   public static void onHover(Object slot) {
      if (slot != lastHovered) {
         lastHovered = slot;
         if (slot != null) {
            react(0.6F, 0.3F, false);
         }
      }
   }

   public static void onPick() {
      react(1.0F, 0.55F, false);
   }

   public static void onScroll() {
      long var0 = class_156.method_658();
      if (var0 - lastScroll >= 250L) {
         lastScroll = var0;
         react(0.75F, 0.45F, false);
      }
   }

   public static void onGreet() {
      react(0.8F, 0.25F, false);
   }

   public static void onPoke() {
      if (animated()) {
         long var0 = class_156.method_658();
         pokes = var0 - lastPoke > 3000L ? 1 : pokes + 1;
         lastPoke = var0;
         pokeStart = var0;
         boolean var2 = pokes >= 5;
         react(1.0F, 1.0F, true);
         class_310 var3 = class_310.method_1551();
         if (var2) {
            pokes = 0;
            heartStart = var0;
            winkStart = var0;
            winkEye = RANDOM.nextInt(2);
            blinkStart = -1L;
            var3.method_1483().method_4873(class_1109.method_4757(Hn.GIGGLE, 1.25F, 0.6F));
         } else {
            var3.method_1483().method_4873(class_1109.method_4757(Hn.GIGGLE, 0.95F + RANDOM.nextFloat() * 0.2F, 0.5F));
         }
      }
   }

   static void react(float smileTo, float blushTo, boolean wide) {
      if (animated()) {
         smile = Math.max(smile, smileTo);
         blush = Math.max(blush, blushTo);
         grin = wide || grin && smile > 0.75F;
         holdLeft = Math.max(holdLeft, wide ? 0.7F : 0.35F);
      }
   }

   static boolean animated() {
      return dl.enabled(dk.UI_ANIMATIONS);
   }

   static BonfieHeadIcon.Pose update(float centreX, float centreY) {
      long var2 = class_156.method_658();
      float var4 = lastFrame == 0L ? 0.0F : class_3532.method_15363((float)(var2 - lastFrame) / 1000.0F, 0.0F, 0.1F);
      lastFrame = var2;
      class_310 var5 = class_310.method_1551();
      class_1041 var6 = var5.method_22683();
      float var7 = (float)(var5.field_1729.method_1603() * var6.method_4486() / Math.max(1, var6.method_4480()));
      float var8 = (float)(var5.field_1729.method_1604() * var6.method_4502() / Math.max(1, var6.method_4507()));
      float var9 = class_3532.method_15363((var7 - centreX) / 90.0F, -1.0F, 1.0F);
      float var10 = class_3532.method_15363((var8 - centreY) / 70.0F, -1.0F, 1.0F);
      yaw = approach(yaw, var9 * 25.0F, var4, 0.18F);
      pitch = approach(pitch, -var10 * 15.0F, var4, 0.18F);
      pupilX = approach(pupilX, -var9 * REACH.x() * 0.82F, var4, 0.1F);
      pupilY = approach(pupilY, -var10 * (var10 < 0.0F ? REACH.up() : REACH.down()) * 0.82F, var4, 0.1F);
      if (holdLeft > 0.0F) {
         holdLeft -= var4;
      } else {
         smile = Math.max(0.0F, smile - var4 / 1.8F);
         blush = Math.max(0.0F, blush - var4 / 1.8F);
         if (smile < 0.75F) {
            grin = false;
         }
      }

      if (nextBlinkAt == 0L) {
         nextBlinkAt = var2 + 1500L + RANDOM.nextInt(2000);
      }

      if (var2 >= nextBlinkAt && winkStart < 0L && pokeStart < 0L) {
         if (RANDOM.nextFloat() < 0.15F) {
            winkStart = var2;
            winkEye = RANDOM.nextInt(2);
            react(0.6F, 0.15F, false);
         } else {
            blinkStart = var2;
         }

         nextBlinkAt = var2 + 2500L + RANDOM.nextInt(3500);
      }

      if (nextIdleSmileAt == 0L) {
         nextIdleSmileAt = var2 + 7000L + RANDOM.nextInt(7000);
      }

      if (var2 >= nextIdleSmileAt) {
         react(0.5F, 0.0F, false);
         nextIdleSmileAt = var2 + 7000L + RANDOM.nextInt(7000);
      }

      float var11 = 0.0F;
      if (blinkStart >= 0L) {
         float var12 = (float)(var2 - blinkStart) / 170.0F;
         if (var12 >= 1.0F) {
            blinkStart = -1L;
         } else {
            var11 = class_3532.method_15374(var12 * (float) Math.PI);
         }
      }

      float var23 = 0.0F;
      if (winkStart >= 0L) {
         float var13 = (float)(var2 - winkStart) / 460.0F;
         if (var13 >= 1.0F) {
            winkStart = -1L;
         } else {
            var23 = class_3532.method_15363(class_3532.method_15374(var13 * (float) Math.PI) * 1.6F, 0.0F, 1.0F);
         }
      }

      float var24 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      if (pokeStart >= 0L) {
         float var16 = (float)(var2 - pokeStart) / 1000.0F;
         if (var16 * 1000.0F >= 1300.0F) {
            pokeStart = -1L;
         } else {
            float var17 = (float)Math.exp(-var16 * 5.0F);
            var24 = 11.0F * var17 * class_3532.method_15374(var16 * 15.0F);
            var14 = 1.3F * (float)Math.exp(-var16 * 8.0F) * Math.abs(class_3532.method_15374(var16 * 13.0F));
            var15 = var16 * 1000.0F < 650.0F ? 1.0F : 1.0F - (var16 * 1000.0F - 650.0F) / 650.0F;
         }
      }

      if (nextSquintAt == 0L) {
         nextSquintAt = var2 + 9000L + RANDOM.nextInt(9000);
      }

      if (var2 >= nextSquintAt) {
         squintUntil = var2 + 3000L + RANDOM.nextInt(3000);
         nextSquintAt = squintUntil + 9000L + RANDOM.nextInt(9000);
      }

      float var25 = var2 < squintUntil ? 0.5F : 0.08F + 0.22000001F * class_3532.method_15363(smile, 0.0F, 1.0F);
      lidRest = approach(lidRest, var25, var4, 0.35F);
      float var26 = lidRest;
      float var18 = Math.max(var26 + (1.0F - var26) * var11, var26 + (1.0F - var26) * var15);
      float var19 = Math.max(var18, winkEye == 0 ? var26 + (1.0F - var26) * var23 : 0.0F);
      float var20 = Math.max(var18, winkEye == 1 ? var26 + (1.0F - var26) * var23 : 0.0F);
      String var21 = smile > 0.7F && grin ? "mouth_emo_grin" : (smile > 0.25F ? "mouth_emo_smile" : null);
      float var22 = heartStart >= 0L ? (float)(var2 - heartStart) / 1300.0F : -1.0F;
      if (var22 >= 1.0F) {
         heartStart = -1L;
         var22 = -1.0F;
      }

      return new BonfieHeadIcon.Pose(yaw, pitch, var24, var14, pupilX, pupilY, var19, var20, var21, blush, var22);
   }

   static float approach(float from, float to, float dt, float tau) {
      return from + (to - from) * (1.0F - (float)Math.exp(-dt / tau));
   }

   public static void draw(class_332 context, int x, int y, int size) {
      BakedGeoModel var4 = MODEL.getBakedModel(GEOMETRY);
      BonfieHeadIcon.Pose var5 = animated() ? update(x + size / 2.0F, y + size / 2.0F) : BonfieHeadIcon.Pose.STILL;
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var6 = new ArrayList();

      for (GeoBone var8 : var4.topLevelBones()) {
         GirlFaceOverlayLayer.collect(var8, var6);
      }

      for (GeoBone var22 : var6) {
         var22.setHidden(false);
         var22.setChildrenHidden(false);
      }

      for (String var10 : OVERLAYS) {
         var4.getBone(var10).ifPresent(b -> b.setHidden(true));
      }

      var4.getBone("bone37").ifPresent(b -> b.setHidden(var5.mouth() != null));
      eye(var4, "bone31", "bone32", var5.lidRight());
      eye(var4, "bone30", "bone33", var5.lidLeft());

      for (String var29 : new String[]{"pupil1", "pupil2"}) {
         var4.getBone(var29).ifPresent(b -> {
            b.setPosX(var5.pupilX());
            b.setPosY(var5.pupilY());
         });
      }

      class_4587 var21 = context.method_51448();
      context.method_51452();
      var21.method_22903();

      try {
         var21.method_46416(x + size / 2.0F, y + size / 2.0F - var5.hop(), 150.0F);
         float var25 = size * 16.0F / 23.0F;
         var21.method_22905(var25, -var25, -var25);
         var21.method_22907(class_7833.field_40714.rotationDegrees(7.0F));
         var21.method_22907(class_7833.field_40716.rotationDegrees(-19.0F));
         var21.method_22907(class_7833.field_40716.rotationDegrees(-var5.yaw()));
         var21.method_22907(class_7833.field_40714.rotationDegrees(var5.pitch()));
         var21.method_22907(class_7833.field_40718.rotationDegrees(var5.roll()));
         var21.method_46416(0.0F, -2.46875F, 0.0F);
         RenderSystem.enableDepthTest();
         RenderSystem.setShaderLights(new Vector3f(-0.35F, 0.8F, 1.0F).normalize(), new Vector3f(0.6F, -0.2F, 0.7F).normalize());
         class_4598 var28 = context.method_51450();
         pass(var4, var21, var28, class_1921.method_23578(TEXTURE), 1.0F);
         if (var5.mouth() != null) {
            masked(var4, var6, var21, var28, class_1921.method_23576(FACE_TEXTURE), 1.0F, var5.mouth());
         }

         if (var5.blush() > 0.02F) {
            float var30 = var5.blush() * (CHEEK_LEVELS.length - 1);
            int var11 = Math.min(CHEEK_LEVELS.length - 1, (int)var30);
            int var12 = Math.min(CHEEK_LEVELS.length - 1, var11 + 1);
            float var13 = var30 - var11;
            class_1921 var14 = class_1921.method_23689(FACE_TEXTURE);
            masked(var4, var6, var21, var28, var14, var5.blush() * (1.0F - var13) * 0.82F, CHEEK_LEVELS[var11]);
            if (var12 != var11 && var13 > 0.02F) {
               masked(var4, var6, var21, var28, var14, var5.blush() * var13 * 0.82F, CHEEK_LEVELS[var12]);
            }
         }

         var28.method_22993();
      } finally {
         var21.method_22909();
         class_308.method_24211();
      }

      if (var5.heart() >= 0.0F) {
         float var26 = var5.heart();
         var21.method_22903();
         var21.method_46416(0.0F, 0.0F, 300.0F);
         RenderSystem.enableBlend();
         context.method_51422(1.0F, 1.0F, 1.0F, 1.0F - var26 * var26);
         context.method_25302(ICONS, x + size - 8, Math.round(y + 2 - var26 * 10.0F), 52, 0, 9, 9);
         context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
         RenderSystem.disableBlend();
         var21.method_22909();
      }
   }

   static void eye(BakedGeoModel model, String upper, String lower, float amount) {
      model.getBone(upper).ifPresent(b -> {
         b.setPosY(1.4F * amount);
         b.setScaleY(1.0F + 1.3F * amount);
      });
      model.getBone(lower).ifPresent(b -> b.setPosY(-1.2F * amount));
   }

   static void pass(BakedGeoModel model, class_4587 matrices, class_4597 consumers, class_1921 layer, float alpha) {
      class_4588 var5 = consumers.getBuffer(layer);

      for (GeoBone var7 : model.topLevelBones()) {
         RENDERER.renderRecursively(matrices, null, var7, layer, consumers, var5, true, 0.0F, 15728880, class_4608.field_21444, 1.0F, 1.0F, 1.0F, alpha);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void masked(
      BakedGeoModel model, List<GeoBone> bones, class_4587 matrices, class_4597 consumers, class_1921 layer, float alpha, String... visible
   ) {
      boolean[] var7 = new boolean[bones.size()];
      boolean[] var8 = new boolean[bones.size()];

      for (int var9 = 0; var9 < bones.size(); var9++) {
         var7[var9] = ((GeoBone)bones.get(var9)).isHidden();
         var8[var9] = ((GeoBone)bones.get(var9)).isHidingChildren();
      }

      for (GeoBone var10 : model.topLevelBones()) {
         GirlFaceOverlayLayer.mask(var10, visible);
      }

      boolean var14 = false /* VF: Semaphore variable */;

      try {
         var14 = true;
         pass(model, matrices, consumers, layer, alpha);
         var14 = false;
      } finally {
         if (var14) {
            for (int var12 = 0; var12 < bones.size(); var12++) {
               ((GeoBone)bones.get(var12)).setHidden(var7[var12]);
               ((GeoBone)bones.get(var12)).setChildrenHidden(var8[var12]);
            }
         }
      }

      for (int var17 = 0; var17 < bones.size(); var17++) {
         ((GeoBone)bones.get(var17)).setHidden(var7[var17]);
         ((GeoBone)bones.get(var17)).setChildrenHidden(var8[var17]);
      }
   }

   static class Pose {
      public final float yaw;
      public final float pitch;
      public final float roll;
      public final float hop;
      public final float pupilX;
      public final float pupilY;
      public final float lidRight;
      public final float lidLeft;
      public final String mouth;
      public final float blush;
      public final float heart;
      public Pose(float yaw, float pitch, float roll, float hop, float pupilX, float pupilY, float lidRight, float lidLeft, String mouth, float blush, float heart) { this.yaw = yaw; this.pitch = pitch; this.roll = roll; this.hop = hop; this.pupilX = pupilX; this.pupilY = pupilY; this.lidRight = lidRight; this.lidLeft = lidLeft; this.mouth = mouth; this.blush = blush; this.heart = heart; }
      public float yaw() { return this.yaw; }
      public float pitch() { return this.pitch; }
      public float roll() { return this.roll; }
      public float hop() { return this.hop; }
      public float pupilX() { return this.pupilX; }
      public float pupilY() { return this.pupilY; }
      public float lidRight() { return this.lidRight; }
      public float lidLeft() { return this.lidLeft; }
      public String mouth() { return this.mouth; }
      public float blush() { return this.blush; }
      public float heart() { return this.heart; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Pose)) return false; Pose o = (Pose) other; return yaw == o.yaw && pitch == o.pitch && roll == o.roll && hop == o.hop && pupilX == o.pupilX && pupilY == o.pupilY && lidRight == o.lidRight && lidLeft == o.lidLeft && java.util.Objects.equals(mouth, o.mouth) && blush == o.blush && heart == o.heart; }
      @Override public int hashCode() { return java.util.Objects.hash(yaw, pitch, roll, hop, pupilX, pupilY, lidRight, lidLeft, mouth, blush, heart); }
      @Override public String toString() { return "Pose[" + "yaw=" + yaw + ", " + "pitch=" + pitch + ", " + "roll=" + roll + ", " + "hop=" + hop + ", " + "pupilX=" + pupilX + ", " + "pupilY=" + pupilY + ", " + "lidRight=" + lidRight + ", " + "lidLeft=" + lidLeft + ", " + "mouth=" + mouth + ", " + "blush=" + blush + ", " + "heart=" + heart + "]"; }

      static final BonfieHeadIcon.Pose STILL = new BonfieHeadIcon.Pose(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.08F, 0.08F, null, 0.0F, -1.0F);
   }
}
