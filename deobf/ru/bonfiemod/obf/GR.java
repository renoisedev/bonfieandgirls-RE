package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import net.minecraft.class_243;
import ru.bonfiemod.BonfieMod;

public final class GR {
   private static final JsonObject DATA = load("romantic_data.json");
   private static final JsonObject LOOK = load("romantic_look.json");

   public static JsonObject of(GirlEntity girl) {
      String var1 = girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
      return DATA.has(var1) ? DATA.getAsJsonObject(var1) : DATA.getAsJsonObject("bonfie");
   }

   private GR() {
   }

   private static float[] sample(JsonArray curve, double seconds) {
      double var3 = (curve.size() - 1) * LOOK.get("step").getAsDouble();
      double var5 = Math.max(0.0, seconds) % var3 / LOOK.get("step").getAsDouble();
      int var7 = (int)var5;
      int var8 = Math.min(curve.size() - 1, var7 + 1);
      JsonArray var9 = curve.get(var7).getAsJsonArray();
      JsonArray var10 = curve.get(var8).getAsJsonArray();
      float[] var11 = new float[var9.size()];

      for (int var12 = 0; var12 < var11.length; var12++) {
         var11[var12] = (float)(var9.get(var12).getAsDouble() + (var10.get(var12).getAsDouble() - var9.get(var12).getAsDouble()) * (var5 - var7));
      }

      return var11;
   }

   public static class_243 playerEyes(double seconds) {
      float[] var2 = sample(LOOK.getAsJsonArray("player_eyes"), seconds);
      return new class_243(var2[0], var2[1], var2[2]);
   }

   public static double faceHeight(GirlEntity girl) {
      return of(girl).get("face_y").getAsDouble();
   }

   public static double distance(GirlEntity girl) {
      return of(girl).get("distance").getAsDouble();
   }

   private static JsonObject load(String name) {
      InputStream var1 = BonfieMod.class
         .getResourceAsStream(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","/assets/bonfie/">(name));
      if (var1 == null) {
         throw new IllegalStateException("Нет рассчитанной постановки романтического режима");
      } else {
         try {
            JsonObject var3;
            try (InputStreamReader var2 = new InputStreamReader(var1, StandardCharsets.UTF_8)) {
               var3 = JsonParser.parseReader(var2).getAsJsonObject();
            }

            return var3;
         } catch (Exception var7) {
            throw new IllegalStateException("Не удалось прочитать постановку свидания", var7);
         }
      }
   }

   public static float[] headAim(GirlEntity girl, double seconds) {
      String var3 = girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
      JsonObject var4 = LOOK.getAsJsonObject("models");
      JsonObject var5 = var4.has(var3) ? var4.getAsJsonObject(var3) : var4.getAsJsonObject("bonfie");
      return sample(var5.getAsJsonArray("angles"), seconds);
   }

   public static float lift(GirlEntity girl, byte phase, double seconds) {
      JsonObject var4 = of(girl);
      if (phase == 2) {
         return var4.get("hold_lift").getAsFloat() / 16.0F;
      } else {
         JsonArray var5 = var4.getAsJsonArray(phase == 3 ? "stand_lift" : "sit_lift");
         double var6 = var4.has("step") ? var4.get("step").getAsDouble() : 0.1;
         double var8 = Math.max(0.0, Math.min((double)(var5.size() - 1), seconds / var6));
         int var10 = (int)var8;
         int var11 = Math.min(var5.size() - 1, var10 + 1);
         return (float)(var5.get(var10).getAsDouble() + (var5.get(var11).getAsDouble() - var5.get(var10).getAsDouble()) * (var8 - var10)) / 16.0F;
      }
   }
}
