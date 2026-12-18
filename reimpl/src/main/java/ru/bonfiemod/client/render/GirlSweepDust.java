package ru.bonfiemod.client.render;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3f;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.util.RenderUtils;

public final class GirlSweepDust {
   static final Map<GirlEntity, GirlSweepDust.Sample> SAMPLES = new WeakHashMap<>();

   GirlSweepDust() {
   }

   public static void capture(GirlEntity girl, GeoBone broom) {
      if (dl.enabled(dk.SPECIAL_PARTICLES) && !broom.getCubes().isEmpty()) {
         GeoCube var2 = (GeoCube)broom.getCubes().get(0);
         class_4587 var3 = new class_4587();
         var3.method_23760().method_23761().set(GeckoBoneMatrices.world(broom, girl));
         RenderUtils.translateAwayFromPivotPoint(var3, broom);
         RenderUtils.translateToPivotPoint(var3, var2);
         RenderUtils.rotateMatrixAroundCube(var3, var2);
         RenderUtils.translateAwayFromPivotPoint(var3, var2);
         Vector3f var4 = new Vector3f(Float.POSITIVE_INFINITY);
         Vector3f var5 = new Vector3f(Float.NEGATIVE_INFINITY);

         for (GeoQuad var9 : var2.quads()) {
            if (var9 != null) {
               for (GeoVertex var13 : var9.vertices()) {
                  Vector3f var14 = var3.method_23760().method_23761().transformPosition(new Vector3f(var13.position()));
                  var4.min(var14);
                  var5.max(var14);
               }
            }
         }

         if (Float.isFinite(var4.y)) {
            GirlSweepDust.Sample var15 = SAMPLES.computeIfAbsent(girl, ignored -> new GirlSweepDust.Sample());
            var15.brush = new class_243((var4.x + var5.x) * 0.5, var4.y, (var4.z + var5.z) * 0.5);
            var15.brushTop = var5.y;
            var15.renderedAt = girl.field_6012;
         }
      }
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(GirlSweepDust::tick);
   }

   static void tick(class_310 client) {
      if (!client.method_1493()) {
         if (client.field_1687 != null && dl.enabled(dk.SPECIAL_PARTICLES)) {
            Iterator<java.util.Map.Entry<GirlEntity, GirlSweepDust.Sample>> var1 = SAMPLES.entrySet().iterator();

            while (var1.hasNext()) {
               Entry<GirlEntity, GirlSweepDust.Sample> var2 = (Entry)var1.next();
               GirlEntity var3 = (GirlEntity)var2.getKey();
               GirlSweepDust.Sample var4 = (GirlSweepDust.Sample)var2.getValue();
               byte var5 = var3.getWorkAnim();
               if (!var3.method_31481()
                  && var3.method_37908() == client.field_1687
                  && var3.field_6012 - var4.renderedAt <= 2
                  && var3.getChore() == 1
                  && (var5 == 10 || var5 == 15)) {
                  if (var4.consumedAt != var4.renderedAt) {
                     class_243 var6 = var4.previous;
                     int var7 = var4.renderedAt - var4.consumedAt;
                     var4.previous = var4.brush;
                     var4.consumedAt = var4.renderedAt;
                     if (var6 != null && var7 >= 1 && var7 <= 2) {
                        class_243 var8 = var4.brush.method_1020(var6).method_1021(1.0 / var7);
                        double var9 = var8.method_37267();
                        if (!(var9 < 0.012) && !(var9 > 0.45) && !(Math.abs(var8.field_1351) > 0.3) && var3.field_6012 % 2 == 0) {
                           emit(client.field_1687, var3, var4.brush, var4.brushTop, var8, var9);
                        }
                     }
                  }
               } else {
                  var1.remove();
               }
            }
         } else {
            SAMPLES.clear();
         }
      }
   }

   static void emit(class_638 world, GirlEntity girl, class_243 brush, double brushTop, class_243 motion, double speed) {
      class_243 var8 = new class_243(brush.field_1352, girl.method_23318() + 0.4, brush.field_1350);
      class_243 var9 = new class_243(brush.field_1352, girl.method_23318() - 0.5, brush.field_1350);
      class_3965 var10 = world.method_17742(new class_3959(var8, var9, class_3960.field_17558, class_242.field_1348, girl));
      if (var10.method_17783() == class_240.field_1332
         && var10.method_17780() == class_2350.field_11036
         && !(brush.field_1351 > var10.method_17784().field_1351 + 0.24)
         && !(brushTop < var10.method_17784().field_1351 - 0.05)
         && !(var10.method_17784().field_1351 > girl.method_23318() + 0.3)) {
         class_243 var11 = new class_243(motion.field_1352, 0.0, motion.field_1350).method_1029();
         class_243 var12 = new class_243(-var11.field_1350, 0.0, var11.field_1352);
         class_5819 var13 = world.field_9229;

         for (int var14 = 0; var14 < 2; var14++) {
            class_243 var15 = var10.method_17784()
               .method_1019(var12.method_1021((var13.method_43058() - 0.5) * 0.12))
               .method_1031(0.0, 0.035 + var13.method_43058() * 0.025, 0.0);
            if (world.method_8587(
               girl,
               new class_238(
                  var15.field_1352 - 0.03, var15.field_1351, var15.field_1350 - 0.03, var15.field_1352 + 0.03, var15.field_1351 + 0.06, var15.field_1350 + 0.03
               )
            )) {
               double var16 = Math.min(0.11, speed * 0.65) * (0.7 + var13.method_43058() * 0.6);
               class_243 var18 = var11.method_1021(var16).method_1019(var12.method_1021((var13.method_43058() - 0.5) * var16 * 0.5));
               world.method_8406(
                  EW.SWEEP_DUST,
                  var15.field_1352,
                  var15.field_1351,
                  var15.field_1350,
                  var18.field_1352,
                  0.012 + var16 * 0.16 + var13.method_43058() * 0.008,
                  var18.field_1350
               );
            }
         }
      }
   }

   static final class Sample {
      class_243 brush;
      class_243 previous;
      double brushTop;
      int renderedAt;
      int consumedAt = -1;
   }
}
