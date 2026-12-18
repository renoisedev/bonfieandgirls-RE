package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.class_1921;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_757;
import net.minecraft.class_8251;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.loading.json.raw.Model;
import software.bernie.geckolib.loading.object.BakedModelFactory;
import software.bernie.geckolib.loading.object.GeometryTree;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.JsonUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class pR implements AutoCloseable {
   private boolean warned;
   private static class_5944 surfaceShader;
   private pH fit;
   private pO mascot;
   private float[] skin;
   private float[] lash;
   private GeoObjectRenderer<pO> renderer;
   private static final float FOV = (float)Math.toRadians(30.0);
   private static boolean shadersRegistered;
   private static class_5944 compositeShader;
   private BakedGeoModel publicModel;
   private pI cues = pI.DEFAULT;
   private BakedGeoModel fittedModel;
   public static final class_2960 TEXTURE = new class_2960("bonfie", "startup/brand_head.png");
   private pP mouthSnapshot = new pP(false, 0.0F, 0.0F, 0);
   public static final class_2960 MODEL = new class_2960("bonfie", "startup/brand_head.mesh.json");
   static final float BUFFER_SCALE = 1.15F;
   private class_6367 buffer;

   static Matrix4f projection() {
      return new Matrix4f().perspective(FOV, 1.0F, 0.05F, 100.0F);
   }

   static Matrix4f camera(pH fit) {
      Vector3f var1 = fitx.center();
      float var2 = fitx.span() * 0.5F;
      float var3 = var2 / ((float)Math.tan(FOV * 0.5F) * 0.9F) + (fitx.maxZ() - fitx.minZ()) * 0.2F;
      return new Matrix4f().lookAt(var1.x, var1.y, var1.z - var3, var1.x, var1.y, var1.z, 0.0F, 1.0F, 0.0F);
   }

   public void render(class_332 context, int width, int height, float elapsedSeconds, float alpha) {
      this.render(context, width, height, elapsedSeconds, alpha, 0.0F);
   }

   public static void registerShaders() {
      if (!shadersRegistered) {
         shadersRegistered = true;
         CoreShaderRegistrationCallback.EVENT.register((CoreShaderRegistrationCallback)context -> {
            compositeShader = null;
            surfaceShader = null;

            try {
               context.register(new class_2960("bonfie", "startup_surface"), class_290.field_1580, shader -> surfaceShader = shader);
            } catch (IOException var3) {
               LoggerFactory.getLogger("bonfie").warn("Материал головы заставки недоступен; остаётся загрузочный фон", var3);
            }

            try {
               context.register(new class_2960("bonfie", "startup_head"), class_290.field_1585, shader -> compositeShader = shader);
            } catch (IOException var2) {
               LoggerFactory.getLogger("bonfie").warn("Неоновый шейдер заставки недоступен; остаётся обычная 3D-голова", var2);
            }
         });
      }
   }

   private void composite(class_332 context, float x, float y, float size, float alpha, float time) {
      float[] var7 = (float[])RenderSystem.getShaderColor().clone();
      class_5944 var8 = RenderSystem.getShader();
      int var9 = RenderSystem.getShaderTexture(0);
      RenderSystem.disableDepthTest();
      RenderSystem.enableBlend();

      try {
         RenderSystem.setShaderTexture(0, this.buffer.method_30277());
         if (compositeShader != null) {
            RenderSystem.blendFunc(class_4535.ONE, class_4534.ONE_MINUS_SRC_ALPHA);
            compositeShader.method_35785("TexelSize").method_1255(1.0F / this.buffer.field_1482, 1.0F / this.buffer.field_1481);
            compositeShader.method_35785("IntroTime").method_1251(time);
            compositeShader.method_35785("Visibility").method_1251(alpha);
            RenderSystem.setShader(() -> compositeShader);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         } else {
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_757::method_34542);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
         }

         Matrix4f var10 = context.method_51448().method_23760().method_23761();
         class_287 var11 = class_289.method_1348().method_1349();
         var11.method_1328(class_5596.field_27382, class_290.field_1585);
         var11.method_22918(var10, x, y + size, 0.0F).method_22913(0.0F, 0.0F).method_1344();
         var11.method_22918(var10, x + size, y + size, 0.0F).method_22913(1.0F, 0.0F).method_1344();
         var11.method_22918(var10, x + size, y, 0.0F).method_22913(1.0F, 1.0F).method_1344();
         var11.method_22918(var10, x, y, 0.0F).method_22913(0.0F, 1.0F).method_1344();
         class_286.method_43433(var11.method_1326());
      } finally {
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableBlend();
         RenderSystem.enableDepthTest();
         RenderSystem.setShaderColor(var7[0], var7[1], var7[2], var7[3]);
         RenderSystem.setShaderTexture(0, var9);
         if (var8 != null) {
            RenderSystem.setShader(() -> var8);
         }
      }
   }

   public pP mouthSnapshot() {
      return this.mouthSnapshot;
   }

   public pR() {
      this.skin = new float[]{0.3215686F, 0.2431373F, 0.4784314F, 1.0F};
      this.lash = new float[]{0.1019608F, 0.0588235F, 0.1529412F, 1.0F};
   }

   public void setCues(float laughStart, float laughEnd, float winkAt) {
      if (Float.isFinite(laughStart) && Float.isFinite(laughEnd) && Float.isFinite(winkAt) && laughEnd > Math.max(0.0F, laughStart)) {
         this.cues = new pI(Math.max(0.0F, laughStart), laughEnd, Math.max(0.0F, winkAt));
      }
   }

   public boolean isReady() {
      try {
         return RenderSystem.isOnRenderThreadOrInit()
            && class_310.method_1551() != null
            && surfaceShader != null
            && class_310.method_1551().method_22940() != null
            && class_310.method_1551().method_1522() != null
            && class_310.method_1551().field_1773 != null
            && class_757.method_34504() != null
            && class_757.method_34542() != null
            && class_310.method_1551().method_1478().method_14486(MODEL).isPresent()
            && class_310.method_1551().method_1478().method_14486(TEXTURE).isPresent();
      } catch (LinkageError | RuntimeException var2) {
         return false;
      }
   }

   private void renderHead(class_310 client, BakedGeoModel model, float elapsed, float mouthAmount) {
      Matrix4f var5 = new Matrix4f(RenderSystem.getProjectionMatrix());
      class_8251 var6 = RenderSystem.getVertexSorting();
      class_4587 var7 = RenderSystem.getModelViewStack();
      float[] var8 = (float[])RenderSystem.getShaderColor().clone();
      class_5944 var9 = RenderSystem.getShader();
      int var10 = RenderSystem.getShaderTexture(0);
      float var11 = RenderSystem.getShaderFogStart();
      float var12 = RenderSystem.getShaderFogEnd();
      var7.method_22903();

      try (pK var13 = new pK(model, elapsed, this.cues, mouthAmount)) {
         this.buffer.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
         this.buffer.method_1230(class_310.field_1703);
         this.buffer.method_1235(true);
         var7.method_34426();
         RenderSystem.applyModelViewMatrix();
         RenderSystem.setProjectionMatrix(projection(), class_8251.field_43360);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         RenderSystem.setShaderFogStart(1000.0F);
         RenderSystem.setShaderFogEnd(1001.0F);
         RenderSystem.enableDepthTest();
         RenderSystem.depthMask(true);
         RenderSystem.setShaderLights(new Vector3f(0.25F, 0.6F, 1.0F).normalize(), new Vector3f(-0.6F, 0.15F, 0.85F).normalize());
         class_4587 var14 = new class_4587();
         Matrix4f var15 = camera(this.fit);
         var14.method_23760().method_23761().set(var15);
         var14.method_23760().method_23762().set(new Matrix3f(var15));
         GeoBone var16 = (GeoBone)model.getBone("Head").orElseThrow();
         pK.ancestors(var16).forEach(bone -> RenderUtils.prepMatrixForBone(var14, bone));
         class_4598 var17 = client.method_22940().method_23000();
         surfaceShader.method_35785("SkinColor").method_35657(this.skin[0], this.skin[1], this.skin[2], this.skin[3]);
         surfaceShader.method_35785("LashColor").method_35657(this.lash[0], this.lash[1], this.lash[2], this.lash[3]);
         class_1921 var18 = pQ.LAYER;
         this.renderer
            .renderRecursively(
               var14, this.mascot, var16, var18, var17, var17.getBuffer(var18), true, 0.0F, 15728880, class_4608.field_21444, 1.0F, 1.0F, 1.0F, 1.0F
            );
         var17.method_22993();
         int var19 = -1;

         for (int var20 = 0; var20 <= 3; var20++) {
            Optional var21 = model.getBone(var20 == 0 ? "bone37" : var20 + "");
            if (var21.isPresent() && !((GeoBone)var21.get()).isHidden()) {
               var19 = var20;
               break;
            }
         }

         this.mouthSnapshot = new pP(true, elapsed, Float.isFinite(mouthAmount) ? Math.max(0.0F, Math.min(1.0F, mouthAmount)) : 0.0F, var19);
      } finally {
         var7.method_22909();
         RenderSystem.applyModelViewMatrix();
         RenderSystem.setProjectionMatrix(var5, var6);
         client.method_1522().method_1235(true);
         class_308.method_24211();
         RenderSystem.setShaderColor(var8[0], var8[1], var8[2], var8[3]);
         RenderSystem.setShaderTexture(0, var10);
         RenderSystem.setShaderFogStart(var11);
         RenderSystem.setShaderFogEnd(var12);
         if (var9 != null) {
            RenderSystem.setShader(() -> var9);
         }
      }
   }

   private static float[] color(JsonArray values) {
      float[] var1 = new float[4];

      for (int var2 = 0; var2 < 4; var2++) {
         float var3 = values.get(var2).getAsFloat();
         if (!Float.isFinite(var3)) {
            throw new IllegalArgumentException("Нечисловой цвет материала головы");
         }

         var1[var2] = Math.max(0.0F, Math.min(1.0F, var3));
      }

      return var1;
   }

   public void render(class_332 context, int width, int height, float elapsedSeconds, float alpha, float mouthAmount) {
      if (width > 0 && height > 0 && Float.isFinite(elapsedSeconds) && Float.isFinite(alpha) && !(alpha <= 0.0F) && this.isReady()) {
         float var7 = Math.min(1.0F, alpha) * pK.smooth(elapsedSeconds / 0.35F);
         if (!(var7 <= 0.001F)) {
            class_310 var8 = class_310.method_1551();
            BakedGeoModel var9 = this.publicModel(var8);
            if (var9 != null && !var9.getBone("Head").isEmpty()) {
               if (this.renderer == null) {
                  this.mascot = new pO();
                  this.renderer = new pL(this, this.mascot.model);
               }

               context.method_51452();
               if (this.fittedModel != var9) {
                  try (pK var10 = new pK(var9, 0.0F, this.cues)) {
                     this.fit = pK.bounds(var9);
                  }

                  this.fittedModel = var9;
               }

               float var19 = Math.min(width, height) * 0.6F;
               int var11 = Math.max(256, Math.min(1024, (int)Math.ceil(var19 * var8.method_22683().method_4495() * 1.15F)));

               try (pM var12 = new pM()) {
                  if (this.buffer == null) {
                     this.buffer = new class_6367(var11, var11, true, class_310.field_1703);
                     this.buffer.method_1232(9729);
                  } else if (this.buffer.field_1482 != var11) {
                     this.buffer.method_1234(var11, var11, class_310.field_1703);
                     this.buffer.method_1232(9729);
                  }

                  this.renderHead(var8, var9, elapsedSeconds, mouthAmount);
                  var12.restoreTarget();
                  this.composite(context, width * 0.5F - var19 * 0.5F, height * 0.43F - var19 * 0.5F, var19, var7, elapsedSeconds);
               }
            }
         }
      }
   }

   @Override
   public void close() {
      if (!RenderSystem.isOnRenderThreadOrInit()) {
         RenderSystem.recordRenderCall(this::close);
      } else {
         if (this.buffer != null) {
            this.buffer.method_1238();
            this.buffer = null;
         }

         this.fittedModel = null;
         this.fit = null;
         this.publicModel = null;
      }
   }

   private static void saveInitial(GeoBone bone) {
      bone.saveInitialSnapshot();
      bone.getChildBones().forEach(pR::saveInitial);
   }

   private BakedGeoModel publicModel(class_310 client) {
      if (this.publicModel != null) {
         return this.publicModel;
      } else {
         try {
            BakedGeoModel var20;
            try (
               InputStream var2 = client.method_1478().getResourceOrThrow(MODEL).method_14482();
               InputStreamReader var3 = new InputStreamReader(var2, StandardCharsets.UTF_8);
            ) {
               Model var4 = (Model)JsonUtil.GEO_GSON.fromJson(var3, Model.class);
               BakedGeoModel var5 = BakedModelFactory.DEFAULT_FACTORY.constructGeoModel(GeometryTree.fromModel(var4));

               for (GeoBone var7 : var5.topLevelBones()) {
                  saveInitial(var7);
               }

               try (
                  InputStream var19 = client.method_1478().getResourceOrThrow(new class_2960("bonfie", "startup/brand_head.material.json")).method_14482();
                  InputStreamReader var21 = new InputStreamReader(var19, StandardCharsets.UTF_8);
               ) {
                  JsonObject var8 = JsonParser.parseReader(var21).getAsJsonObject();
                  this.skin = color(var8.getAsJsonArray("skin"));
                  this.lash = color(var8.getAsJsonArray("lash"));
               }

               this.publicModel = var5;
               var20 = var5;
            }

            return var20;
         } catch (RuntimeException | IOException var18) {
            if (!this.warned) {
               this.warned = true;
               LoggerFactory.getLogger("bonfie").warn("Голова заставки ещё недоступна; загрузочный фон остаётся видимым", var18);
            }

            return null;
         }
      }
   }
}
