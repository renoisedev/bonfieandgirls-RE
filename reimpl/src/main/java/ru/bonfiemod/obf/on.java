package ru.bonfiemod.obf;

import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_3532;
import ru.bonfiemod.minigame.GameDifficulty;

public final class on {
   static final float BLEND_MS = 350.0F;
   static final float END_FADE_MS = 900.0F;
   static final Map<GirlEntity, ol> CACHE = new WeakHashMap<>();

   on() {
   }

   static Map<String, float[]> handRps(GirlEntity girl, float t, boolean end) {
      GameDifficulty var3 = Fb.level(girl);
      nx var4 = ny.phase(var3, t);
      byte[] var5 = Bz.girlSigns(girl.getPattySeed());
      String var6 = zn.minigame(girl.girlAssetId(), girl.rigId());
      Map<java.lang.String, float[]> var7 = ny.girl(var6, var3, t, var5[var4.round()], end);
      if (!end && t >= 1000.0F) {
         float[] var8 = ny.herBody(var6);
         float var9 = (1.0F - var4.shake()) * (var4.thrown() > 0.0F ? 0.0F : 1.0F) * 1.2F + var4.thrown() * 3.0F;
         var7.put("Body", new float[]{var8[0] + var9, var8[1], var8[2]});
      }

      return var7;
   }

   static List<Fg> beats(GirlEntity girl) {
      if (ok.isMine(girl)) {
         return ok.beats();
      } else {
         ol var1 = CACHE.get(girl);
         if (var1 == null || var1.seed != girl.getPattySeed() || var1.level != Fb.level(girl)) {
            var1 = new ol(girl.getPattySeed(), Fb.level(girl), Fi.build(girl.getPattySeed(), Fb.level(girl)));
            CACHE.put(girl, var1);
         }

         return var1.beats;
      }
   }

   public static om compute(GirlEntity girl, float delta) {
      if (!Fb.playing(girl)) {
         return null;
      } else {
         String var2 = zn.minigame(girl.girlAssetId(), girl.rigId());
         JsonObject var3 = op.of(var2);
         float var4 = Fb.elapsedMs(girl, delta);
         boolean var5 = Fb.phase(girl) == 3;
         float var6 = var5 ? class_3532.method_15363(1.0F - (var4 - 2600.0F) / 900.0F, 0.0F, 1.0F) : class_3532.method_15363(var4 / 350.0F, 0.0F, 1.0F);
         var6 = var6 * var6 * (3.0F - 2.0F * var6);
         if (var6 <= 0.0F) {
            return null;
         } else if (Fb.game(girl) == 1) {
            return new om(handRps(girl, var4, var5), var6);
         } else {
            LinkedHashMap<java.lang.String, float[]> var7 = new LinkedHashMap();
            Fh var8 = Fi.level(Fb.level(girl));
            float[] var9;
            float[] var10;
            if (var5) {
               var9 = op.vec(var3, "girl", "ready_right");
               var10 = op.vec(var3, "girl", "ready_left");
            } else {
               List var11 = beats(girl);
               boolean var12 = ok.isMine(girl);
               var9 = op.girlArm(var3, "right", var11, var12 ? ok.arrivals(true) : null, var8.countMs(), var8.goodMs(), var4);
               var10 = op.girlArm(var3, "left", var11, var12 ? ok.arrivals(false) : null, var8.countMs(), var8.goodMs(), var4);
            }

            String[][] var18 = new String[][]{{"RightArm", "bone4", "bone5"}, {"LeftArm", "bone18", "bone19"}};
            float[][] var19 = new float[][]{var9, var10};

            for (int var13 = 0; var13 < 2; var13++) {
               for (int var14 = 0; var14 < 3; var14++) {
                  var7.put(var18[var13][var14], new float[]{var19[var13][var14 * 3], var19[var13][var14 * 3 + 1], var19[var13][var14 * 3 + 2]});
               }
            }

            float var20 = 0.0F;
            if (!var5) {
               for (Fg var15 : beats(girl)) {
                  float var16 = (var4 - var15.ms() - 140.0F) / 80.0F;
                  if (var16 > -3.0F && var16 < 3.0F) {
                     var20 = Math.max(var20, (float)Math.exp(-var16 * var16));
                  }
               }
            }

            if (!var5 && var4 >= 1000.0F) {
               float[] var22 = op.plain(var3, "her_body");
               var7.put("Body", new float[]{var22[0] + var20 * 2.5F, var22[1], var22[2]});
            }

            return new om(var7, var6);
         }
      }
   }
}
