package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class eC {
   static Map<String, eA> loops;
   static final Map<GirlEntity, eB> SEEN = new WeakHashMap<>();
   static final float FADE_TICKS = 12.0F;

   static float smooth(float u) {
      u = Math.max(0.0F, Math.min(1.0F, u));
      return u * u * (3.0F - 2.0F * u);
   }

   eC() {
   }

   public static boolean active(GirlEntity girl) {
      if (girl.isDancing()) {
         return true;
      } else {
         eB var1 = SEEN.get(girl);
         return var1 != null && !Float.isNaN(var1.stoppedAt) && girl.field_6012 - var1.stoppedAt < 12.0F;
      }
   }

   static double beat(GirlEntity girl, eB s, float delta) {
      int var3 = s.number - 1;
      double var4 = (float)(girl.method_37908().method_8510() - s.start) + delta;
      return var4 / rX.BEAT_TICKS[var3];
   }

   public static en compute(GirlEntity girl, float delta) {
      eB var2 = SEEN.computeIfAbsent(girl, g -> new eB());
      float var3 = girl.field_6012 + delta;
      byte var4 = girl.getDancing();
      if (var4 > 0) {
         if (var2.number <= 0 || !Float.isNaN(var2.stoppedAt)) {
            var2.since = var3;
         }

         var2.number = var4;
         var2.start = girl.getDanceStart();
         var2.stoppedAt = Float.NaN;
      } else if (var2.number > 0 && Float.isNaN(var2.stoppedAt)) {
         var2.stoppedAt = var3;
      }

      if (var2.number > 0 && var2.number <= rX.count()) {
         float var5 = Float.isNaN(var2.stoppedAt) ? smooth((var3 - var2.since) / 12.0F) : 1.0F - smooth((var3 - var2.stoppedAt) / 12.0F);
         if (var5 <= 0.0F) {
            if (!Float.isNaN(var2.stoppedAt)) {
               var2.number = 0;
            }

            return null;
         } else {
            eA var6 = loops().get(rX.IDS[var2.number - 1]);
            if (var6 == null) {
               return null;
            } else {
               double var7 = beat(girl, var2, delta);
               float[] var9 = ep.lifted(x -> {
                  float[] var3x = var6.at(x);
                  ep.elbowGuard(var3x);
                  return var3x;
               }, var7);
               Map<java.lang.String, float[][]> var10 = ep.body(girl, var9);
               return var10 == null ? null : new en(var10, var5);
            }
         }
      } else {
         return null;
      }
   }

   static synchronized Map<String, eA> loops() {
      if (loops != null) {
         return loops;
      } else {
         HashMap<java.lang.String, eA> var0 = new HashMap();

         try (InputStreamReader var1 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "girl_dance.json")).orElseThrow()).method_14482(),
               StandardCharsets.UTF_8
            )) {
            JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject();

            for (Entry<java.lang.String, com.google.gson.JsonElement> var4 : var2.getAsJsonObject("dances").entrySet()) {
               JsonObject var5 = ((JsonElement)var4.getValue()).getAsJsonObject();
               JsonArray var6 = var5.getAsJsonArray("data");
               float[][] var7 = new float[var6.size()][];

               for (int var8 = 0; var8 < var7.length; var8++) {
                  JsonArray var9 = var6.get(var8).getAsJsonArray();
                  var7[var8] = new float[var9.size()];

                  for (int var10 = 0; var10 < var7[var8].length; var10++) {
                     var7[var8][var10] = var9.get(var10).getAsFloat();
                  }
               }

               double var14 = var5.get("du").getAsDouble();
               var0.put((String)var4.getKey(), new eA(var14, var7, var14 * var7.length));
            }
         } catch (Exception var13) {
            LoggerFactory.getLogger("bonfie").error("Танцы: не прочитан girl_dance.json", var13);
         }

         loops = var0;
         return var0;
      }
   }

   public static float hairDrive(GirlEntity girl, float delta) {
      eB var2 = SEEN.get(girl);
      if (var2 != null && var2.number > 0) {
         double var3 = beat(girl, var2, delta);
         return (float)Math.sin(Math.PI * var3);
      } else {
         return 0.0F;
      }
   }

   static double wrap(double d) {
      d = (d + 180.0) % 360.0;
      if (d < 0.0) {
         d += 360.0;
      }

      return d - 180.0;
   }

   public static float[] channels(String id, double beat) {
      eA var3 = loops().get(id);
      return var3 == null ? null : var3.at(beat);
   }
}
