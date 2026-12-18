package ru.bonfiemod.client.render;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1664;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_742;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_8251;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import ru.bonfiemod.client.mixin.RenderSystemLightsAccessor;
import ru.bonfiemod.client.model.BonfieModel;
import ru.bonfiemod.client.model.CompanionGirlModel;
import ru.bonfiemod.obf.GQ;
import ru.bonfiemod.obf.GR;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.Gf;
import ru.bonfiemod.obf.Gg;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tO;
import ru.bonfiemod.obf.uc;
import ru.bonfiemod.obf.ug;
import ru.bonfiemod.obf.xY;

public final class RomanticPreviews {
   static final Map<String, class_6367> CACHE = new LinkedHashMap<>(16, 0.75F, true);
   static final BonfieModel BONFIE_MODEL = new BonfieModel();
   static final CompanionGirlModel COMPANION_MODEL = new CompanionGirlModel();
   static boolean builtThisFrame;
   static long renders;
   static RomanticPreviews.Metadata last;

   RomanticPreviews() {
   }

   public static RomanticPreviews.Metadata metadata() {
      return last;
   }

   public static long renderCount() {
      return renders;
   }

   public static int cacheSize() {
      return CACHE.size();
   }

   public static void beginFrame() {
      builtThisFrame = false;
   }

   public static void clear() {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall(RomanticPreviews::clear);
      } else {
         CACHE.values().forEach(RomanticPreviews::delete);
         CACHE.clear();
         RomanticPoseRenderer.clear();
         last = null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void delete(class_6367 buffer) {
      RenderSystem.assertOnRenderThread();
      int var1 = GL11.glGetInteger(36006);
      int var2 = GL11.glGetInteger(36010);
      int var3 = buffer.field_1476;
      int var4 = buffer.method_30277();
      int var5 = buffer.method_30278();
      RomanticPreviews.BoundTextures var6 = RomanticPreviews.BoundTextures.capture(12);
      boolean var13 = false /* VF: Semaphore variable */;

      try {
         var13 = true;
         buffer.method_1238();
         var13 = false;
      } finally {
         if (var13) {
            GL30.glBindFramebuffer(36009, var1 == var3 ? 0 : var1);
            GL30.glBindFramebuffer(36008, var2 == var3 ? 0 : var2);
            int var10 = 0;

            while (true) {
               if (var10 >= 12) {
                  var6.restore(var4, var5);
               } else {
                  int var11 = RenderSystem.getShaderTexture(var10);
                  if (var11 == var4 || var11 == var5) {
                     RenderSystem.setShaderTexture(var10, 0);
                  }

                  var10++;
               }
            }
         }
      }

      GL30.glBindFramebuffer(36009, var1 == var3 ? 0 : var1);
      GL30.glBindFramebuffer(36008, var2 == var3 ? 0 : var2);

      for (int var7 = 0; var7 < 12; var7++) {
         int var8 = RenderSystem.getShaderTexture(var7);
         if (var8 == var4 || var8 == var5) {
            RenderSystem.setShaderTexture(var7, 0);
         }
      }

      var6.restore(var4, var5);
   }

   public static String cacheKey(GQ activity, GirlEntity girl, class_742 player, int width, int height) {
      return activity.id
         + "|"
         + girl.girlAssetId()
         + "|"
         + girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant())
         + "|"
         + girl.getStyle().textureName(girl.girlAssetId(), girl.getStyleVariant())
         + "|"
         + girl.getOutfitColor()
         + "|"
         + girl.getMakeupColor()
         + "|"
         + girl.getHairColor()
         + "|"
         + player.method_3117()
         + "|"
         + player.method_3121()
         + "|"
         + skinParts(player)
         + "|"
         + width
         + "x"
         + height;
   }

   static int skinParts(class_742 player) {
      int var1 = 0;

      for (class_1664 var5 : class_1664.values()) {
         if (player.method_7348(var5)) {
            var1 |= 1 << var5.ordinal();
         }
      }

      return var1;
   }

   public static boolean draw(class_332 context, GQ activity, GirlEntity girl, class_742 player, int x, int y, int width, int height) {
      if (activity != null && activity.available(girl)) {
         String var8 = cacheKey(activity, girl, player, width, height);
         class_6367 var9 = CACHE.get(var8);
         if (var9 == null && !builtThisFrame) {
            builtThisFrame = true;
            var9 = bake(context, actors(activity, girl, player), width * 2, height * 2);
            CACHE.put(var8, var9);
            renders++;

            while (CACHE.size() > 18) {
               String var10 = CACHE.keySet().iterator().next();
               delete(CACHE.remove(var10));
            }
         }

         last = new RomanticPreviews.Metadata(var8, player.method_3117().toString(), player.method_3121(), skinParts(player), renders, CACHE.size());
         if (var9 == null) {
            return false;
         } else {
            context.method_51452();
            class_5944 var25 = RenderSystem.getShader();
            int var11 = RenderSystem.getShaderTexture(0);
            RomanticPreviews.BoundTextures var12 = RomanticPreviews.BoundTextures.capture(1);
            boolean var13 = GL11.glIsEnabled(2929);
            boolean var14 = GL11.glIsEnabled(3042);
            int var15 = GL11.glGetInteger(32969);
            int var16 = GL11.glGetInteger(32968);
            int var17 = GL11.glGetInteger(32971);
            int var18 = GL11.glGetInteger(32970);
            float[] var19 = (float[])RenderSystem.getShaderColor().clone();

            try {
               RenderSystem.disableDepthTest();
               RenderSystem.enableBlend();
               RenderSystem.defaultBlendFunc();
               RenderSystem.setShader(class_757::method_34542);
               RenderSystem.setShaderTexture(0, var9.method_30277());
               RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
               Matrix4f var20 = context.method_51448().method_23760().method_23761();
               class_287 var21 = class_289.method_1348().method_1349();
               var21.method_1328(class_5596.field_27382, class_290.field_1585);
               var21.method_22918(var20, x, y + height, 0.0F).method_22913(0.0F, 0.0F).method_1344();
               var21.method_22918(var20, x + width, y + height, 0.0F).method_22913(1.0F, 0.0F).method_1344();
               var21.method_22918(var20, x + width, y, 0.0F).method_22913(1.0F, 1.0F).method_1344();
               var21.method_22918(var20, x, y, 0.0F).method_22913(0.0F, 1.0F).method_1344();
               class_286.method_43433(var21.method_1326());
            } finally {
               RenderSystem.setShader(() -> var25);
               RenderSystem.setShaderTexture(0, var11);
               var12.restore();
               RenderSystem.setShaderColor(var19[0], var19[1], var19[2], var19[3]);
               RenderSystem.blendFuncSeparate(var15, var16, var17, var18);
               if (var13) {
                  RenderSystem.enableDepthTest();
               } else {
                  RenderSystem.disableDepthTest();
               }

               if (var14) {
                  RenderSystem.enableBlend();
               } else {
                  RenderSystem.disableBlend();
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static class_6367 bake(class_332 context, List<RomanticPoseRenderer.Actor> actors, int width, int height) {
      context.method_51452();
      Matrix4f var4 = new Matrix4f(RenderSystem.getProjectionMatrix());
      class_8251 var5 = RenderSystem.getVertexSorting();
      IntBuffer var6 = BufferUtils.createIntBuffer(4);
      GL11.glGetIntegerv(2978, var6);
      int var7 = GL11.glGetInteger(36006);
      boolean var8 = GL11.glIsEnabled(3089);
      boolean var9 = GL11.glIsEnabled(2929);
      boolean var10 = GL11.glIsEnabled(2884);
      boolean var11 = GL11.glIsEnabled(3042);
      boolean var12 = GL11.glGetBoolean(2930);
      int var13 = GL11.glGetInteger(2932);
      int var14 = GL11.glGetInteger(32969);
      int var15 = GL11.glGetInteger(32968);
      int var16 = GL11.glGetInteger(32971);
      int var17 = GL11.glGetInteger(32970);
      int var18 = GL11.glGetInteger(32777);
      int var19 = GL11.glGetInteger(34877);
      FloatBuffer var20 = BufferUtils.createFloatBuffer(4);
      GL11.glGetFloatv(3106, var20);
      double var21 = GL11.glGetDouble(2931);
      int var23 = GL11.glGetInteger(36010);
      int[] var24 = new int[12];
      RomanticPreviews.BoundTextures var25 = RomanticPreviews.BoundTextures.capture(12);

      for (int var26 = 0; var26 < var24.length; var26++) {
         var24[var26] = RenderSystem.getShaderTexture(var26);
      }

      int var50 = RenderSystem.getShaderTexture(0);
      class_5944 var27 = RenderSystem.getShader();
      float[] var28 = (float[])RenderSystem.getShaderColor().clone();
      Vector3f[] var29 = RenderSystemLightsAccessor.bonfie$shaderLightDirections();
      Vector3f var30 = new Vector3f(var29[0]);
      Vector3f var31 = new Vector3f(var29[1]);
      class_4587 var32 = RenderSystem.getModelViewStack();
      var32.method_22903();
      class_6367 var33 = new class_6367(width, height, true, class_310.field_1703);
      boolean var34 = false;
      boolean var48 = false /* VF: Semaphore variable */;

      class_6367 var43;
      try {
         var48 = true;
         class_308.method_24211();
         GL11.glDisable(3089);
         var33.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
         var33.method_1230(class_310.field_1703);
         var33.method_1235(true);
         RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, width, height, 0.0F, -1000.0F, 1000.0F), class_8251.field_43361);
         var32.method_34426();
         RenderSystem.applyModelViewMatrix();
         RenderSystem.enableDepthTest();
         RenderSystem.depthMask(true);
         RenderSystem.disableCull();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         float var35 = previewYaw(actors);
         class_4587 var36 = new class_4587();
         var36.method_22907(class_7833.field_40714.rotationDegrees(18.0F));
         var36.method_22907(class_7833.field_40716.rotationDegrees(var35));
         float[] var37 = RomanticPoseRenderer.bounds(actors, var36);
         float var38 = Math.max(0.1F, var37[2] - var37[0]);
         float var39 = Math.max(0.1F, var37[3] - var37[1]);
         float var40 = Math.min(width * 0.91F / var38, height * 0.91F / var39);
         class_4587 var41 = new class_4587();
         var41.method_46416(width / 2.0F - (var37[0] + var37[2]) / 2.0F * var40, height / 2.0F + (var37[1] + var37[3]) / 2.0F * var40, 0.0F);
         var41.method_22905(var40, -var40, var40);
         var41.method_22907(class_7833.field_40714.rotationDegrees(18.0F));
         var41.method_22907(class_7833.field_40716.rotationDegrees(var35));
         class_4598 var42 = class_310.method_1551().method_22940().method_23000();
         RomanticPoseRenderer.draw(actors, var41, var42, 15728880);
         var42.method_22993();
         var34 = true;
         var43 = var33;
         var48 = false;
      } finally {
         if (var48) {
            var32.method_22909();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(var4, var5);
            GL30.glBindFramebuffer(36009, var7);
            GL30.glBindFramebuffer(36008, var23);
            RenderSystem.viewport(var6.get(0), var6.get(1), var6.get(2), var6.get(3));
            if (var8) {
               GL11.glEnable(3089);
            } else {
               GL11.glDisable(3089);
            }

            if (var9) {
               RenderSystem.enableDepthTest();
            } else {
               RenderSystem.disableDepthTest();
            }

            if (var10) {
               RenderSystem.enableCull();
            } else {
               RenderSystem.disableCull();
            }

            if (var11) {
               RenderSystem.enableBlend();
            } else {
               RenderSystem.disableBlend();
            }

            RenderSystem.blendFuncSeparate(var14, var15, var16, var17);
            GL20.glBlendEquationSeparate(var18, var19);
            RenderSystem.depthMask(var12);
            RenderSystem.depthFunc(var13);
            RenderSystem.clearColor(var20.get(0), var20.get(1), var20.get(2), var20.get(3));
            RenderSystem.clearDepth(var21);
            RenderSystem.setShaderLights(var30, var31);

            for (int var46 = 0; var46 < var24.length; var46++) {
               RenderSystem.setShaderTexture(var46, var24[var46]);
            }

            RenderSystem.setShaderTexture(0, var50);
            RenderSystem.setShader(() -> var27);
            var25.restore();
            RenderSystem.setShaderColor(var28[0], var28[1], var28[2], var28[3]);
            if (!var34) {
               delete(var33);
            }
         }
      }

      var32.method_22909();
      RenderSystem.applyModelViewMatrix();
      RenderSystem.setProjectionMatrix(var4, var5);
      GL30.glBindFramebuffer(36009, var7);
      GL30.glBindFramebuffer(36008, var23);
      RenderSystem.viewport(var6.get(0), var6.get(1), var6.get(2), var6.get(3));
      if (var8) {
         GL11.glEnable(3089);
      } else {
         GL11.glDisable(3089);
      }

      if (var9) {
         RenderSystem.enableDepthTest();
      } else {
         RenderSystem.disableDepthTest();
      }

      if (var10) {
         RenderSystem.enableCull();
      } else {
         RenderSystem.disableCull();
      }

      if (var11) {
         RenderSystem.enableBlend();
      } else {
         RenderSystem.disableBlend();
      }

      RenderSystem.blendFuncSeparate(var14, var15, var16, var17);
      GL20.glBlendEquationSeparate(var18, var19);
      RenderSystem.depthMask(var12);
      RenderSystem.depthFunc(var13);
      RenderSystem.clearColor(var20.get(0), var20.get(1), var20.get(2), var20.get(3));
      RenderSystem.clearDepth(var21);
      RenderSystem.setShaderLights(var30, var31);

      for (int var44 = 0; var44 < var24.length; var44++) {
         RenderSystem.setShaderTexture(var44, var24[var44]);
      }

      RenderSystem.setShaderTexture(0, var50);
      RenderSystem.setShader(() -> var27);
      var25.restore();
      RenderSystem.setShaderColor(var28[0], var28[1], var28[2], var28[3]);
      if (!var34) {
         delete(var33);
      }

      return var43;
   }

   static float previewYaw(List<RomanticPoseRenderer.Actor> actors) {
      String var1 = ((RomanticPoseRenderer.Actor)actors.get(0)).clip;
      if (var1.contains(".authored_rest.back_hug.")) {
         return 45.0F;
      } else if (var1.contains(".authored_rest.feet.")) {
         return 225.0F;
      } else if (var1.contains(".authored_rest.side_kiss.")) {
         return 145.0F;
      } else if (var1.contains(".squish_loop_")) {
         return 75.0F;
      } else {
         return var1.contains(".carry_hold") ? 225.0F : 145.0F;
      }
   }

   public static List<RomanticPoseRenderer.Actor> actors(GQ activity, GirlEntity girl, class_742 player) {
      class_2960 var3 = RomanticPoseRenderer.id("geo/" + girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant()) + ".geo.json");
      class_2960 var4 = girl instanceof xY var5 ? COMPANION_MODEL.getTextureResource(var5) : BONFIE_MODEL.getTextureResource(girl);
      class_2960 var27 = RomanticPoseRenderer.id("animations/bonfie.animation.json");
      class_2960 var6 = RomanticPoseRenderer.id("geo/lap_player" + ("slim".equals(player.method_3121()) ? "_slim" : "") + ".geo.json");
      class_2960 var7 = RomanticPoseRenderer.id("animations/lap_player.animation.json");
      String var8 = "animation.bonfie.lap_hold";
      String var9 = "animation.lap_player.rest_" + girl.rigId();
      float var10 = 0.9375F;
      float var11 = girl.modelScale();
      double var12 = tO.of(girl.rigId()).holdLift() / 16.0F;
      double var14 = 0.0;
      double var16 = 0.0;
      double var18 = 0.0;
      double var20 = 0.0;
      JsonObject var22 = null;
      JsonObject var23 = null;
      if (activity != GQ.FEET && activity != GQ.SIDE_KISS && activity != GQ.BACK_HUG) {
         if (activity == GQ.SIT) {
            boolean var28 = "celestia".equals(girl.girlAssetId());
            String var32 = var28 ? "celestia" : girl.rigId();
            var8 = "animation.bonfie.sit_shoulder_loop_" + var32;
            var9 = "animation.sit_player.shoulder_rest_" + var32;
            var7 = RomanticPoseRenderer.id("animations/sit_player.animation.json");
         } else if (activity == GQ.THIGHS) {
            var8 = "animation.bonfie.thighs_loop_" + girl.rigId();
            var9 = "animation.thigh_player.loop_" + girl.rigId();
            var7 = RomanticPoseRenderer.id("animations/thigh_player.animation.json");
            var12 = ug.of(girl.rigId()).lift() / 16.0F;
            var10 = 1.0F;
         } else if (activity == GQ.SQUISH) {
            var8 = "animation.bonfie.squish_loop_" + girl.rigId();
            var9 = "animation.squish_player.loop_" + girl.rigId();
            var7 = RomanticPoseRenderer.id("animations/squish_player.animation.json");
            var12 = uc.of(girl.rigId()).lift() / 16.0F;
         } else if (activity == GQ.CARRY) {
            String var37;
            if ("bonfie_overhaul".equals(girl.rigId())) {
               var37 = "_bonfie_overhaul";
            } else {
               String var33 = girl.girlAssetId();
               switch (var33) {
                  case "nile":
                  case "sammy":
                  case "poppi":
                  case "ari":
                  case "siera":
                     var37 = "_" + girl.girlAssetId();
                     break;
                  case "celestia":
                     var37 = "_sammy";
                     break;
                  default:
                     var37 = "";
               }
            }

            String var29 = var37;
            var8 = "animation.bonfie.carry_hold" + var29;
            var9 = "animation.rider.carry_hold";
            var6 = RomanticPoseRenderer.id("geo/rider_carry" + ("slim".equals(player.method_3121()) ? "_slim" : "") + ".geo.json");
            var7 = RomanticPoseRenderer.id("animations/rider.animation.json");
            var10 = 1.0F;
            var12 = 0.0;
         } else if (activity == GQ.HOT) {
            var7 = RomanticPoseRenderer.id("animations/romantic_player.animation.json");
            var9 = "animation.romantic_player.loop";
            var18 = -GR.distance(girl);
            var12 = GR.lift(girl, (byte)2, 0.0);
         } else if (activity == GQ.HAND) {
            var8 = "animation.bonfie.idle";
            var9 = "";
            var12 = 0.0;
            var6 = RomanticPoseRenderer.id("geo/romantic_hand_player" + ("slim".equals(player.method_3121()) ? "_slim" : "") + ".geo.json");
            JsonObject var30 = RomanticPoseRenderer.file(RomanticPoseRenderer.id("romantic_hand_previews.json"));
            String var34 = girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
            JsonObject var36 = var30.has(var34)
               ? var30.getAsJsonObject(var34)
               : (var30.has(girl.rigId()) ? var30.getAsJsonObject(girl.rigId()) : var30.getAsJsonObject("bonfie"));
            var22 = var36.getAsJsonObject("girl");
            var14 = -1.3;
            var23 = var36.getAsJsonObject("player").getAsJsonObject("slim".equals(player.method_3121()) ? "slim" : "default");
         }
      } else {
         Ge var24 = activity == GQ.FEET ? Ge.FEET : (activity == GQ.SIDE_KISS ? Ge.SIDE_KISS : Ge.BACK_HUG);
         Gf var25 = Gg.rig(var24, girl);
         String var26 = var24 == Ge.BACK_HUG ? "hug" : (var24 == Ge.SIDE_KISS ? "kiss" : "idle");
         var20 = var24 == Ge.BACK_HUG ? 1.8 : (var24 == Ge.SIDE_KISS ? 2.5 : 0.0);
         var8 = var25.girlClips().get(var26);
         var9 = var25.playerClips().get(var26);
         var6 = RomanticPoseRenderer.id("geo/" + ("slim".equals(player.method_3121()) ? var25.playerGeoSlim() : var25.playerGeo()) + ".geo.json");
         var7 = RomanticPoseRenderer.id("animations/" + var25.playerAnimation() + ".animation.json");
         var10 = 1.0F;
         var12 = 0.0;
      }

      if (activity == GQ.LAP && ("ari".equals(girl.girlAssetId()) || "siera".equals(girl.girlAssetId()))) {
         var8 = "animation." + girl.girlAssetId() + ".fit_loop_lap_hold";
      }

      ArrayList var31 = new ArrayList();
      var31.add(new RomanticPoseRenderer.Actor(var3, var4, var27, var8, var20, true, null, var22, var11, 0.0, var12, 0.0));
      var31.add(new RomanticPoseRenderer.Actor(var6, player.method_3117(), var7, var9, var20, false, player, var23, var10, var14, var16, var18));
      return List.copyOf(var31);
   }

   static class BoundTextures {
      public final int active;
      public final int[] bindings;
      public BoundTextures(int active, int[] bindings) { this.active = active; this.bindings = bindings; }
      public int active() { return this.active; }
      public int[] bindings() { return this.bindings; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof BoundTextures)) return false; BoundTextures o = (BoundTextures) other; return active == o.active && java.util.Arrays.equals(bindings, o.bindings); }
      @Override public int hashCode() { return java.util.Objects.hash(active, java.util.Arrays.hashCode(bindings)); }
      @Override public String toString() { return "BoundTextures[" + "active=" + active + ", " + "bindings=" + java.util.Arrays.toString(bindings) + "]"; }

      static RomanticPreviews.BoundTextures capture(int count) {
         int var1 = GL11.glGetInteger(34016);
         int[] var2 = new int[count];

         for (int var3 = 0; var3 < count; var3++) {
            RenderSystem.activeTexture(33984 + var3);
            var2[var3] = GL11.glGetInteger(32873);
         }

         RenderSystem.activeTexture(var1);
         return new RomanticPreviews.BoundTextures(var1, var2);
      }

      void restore() {
         this.restore(-1, -1);
      }

      void restore(int deletedColor, int deletedDepth) {
         for (int var3 = 0; var3 < this.bindings.length; var3++) {
            int var4 = this.bindings[var3];
            if (var4 == deletedColor || var4 == deletedDepth) {
               var4 = 0;
            }

            RenderSystem.activeTexture(33984 + var3);
            RenderSystem.bindTexture(var4);
         }

         RenderSystem.activeTexture(this.active);
      }
   }

   public static class Metadata {
      public final String cacheKey;
      public final String playerSkinTexture;
      public final String playerModel;
      public final int visibleSkinParts;
      public final long renderCount;
      public final int cacheSize;
      public Metadata(String cacheKey, String playerSkinTexture, String playerModel, int visibleSkinParts, long renderCount, int cacheSize) { this.cacheKey = cacheKey; this.playerSkinTexture = playerSkinTexture; this.playerModel = playerModel; this.visibleSkinParts = visibleSkinParts; this.renderCount = renderCount; this.cacheSize = cacheSize; }
      public String cacheKey() { return this.cacheKey; }
      public String playerSkinTexture() { return this.playerSkinTexture; }
      public String playerModel() { return this.playerModel; }
      public int visibleSkinParts() { return this.visibleSkinParts; }
      public long renderCount() { return this.renderCount; }
      public int cacheSize() { return this.cacheSize; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Metadata)) return false; Metadata o = (Metadata) other; return java.util.Objects.equals(cacheKey, o.cacheKey) && java.util.Objects.equals(playerSkinTexture, o.playerSkinTexture) && java.util.Objects.equals(playerModel, o.playerModel) && visibleSkinParts == o.visibleSkinParts && renderCount == o.renderCount && cacheSize == o.cacheSize; }
      @Override public int hashCode() { return java.util.Objects.hash(cacheKey, playerSkinTexture, playerModel, visibleSkinParts, renderCount, cacheSize); }
      @Override public String toString() { return "Metadata[" + "cacheKey=" + cacheKey + ", " + "playerSkinTexture=" + playerSkinTexture + ", " + "playerModel=" + playerModel + ", " + "visibleSkinParts=" + visibleSkinParts + ", " + "renderCount=" + renderCount + ", " + "cacheSize=" + cacheSize + "]"; }

   }
}
