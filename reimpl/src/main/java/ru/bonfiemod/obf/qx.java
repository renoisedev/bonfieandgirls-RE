package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.client.render.StaticPose;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.util.RenderUtils;

final class qx {
   long lastFrame;
   final Map<String, qw> responses = new HashMap<>();
   static final Map<BakedGeoModel, qu> BINDINGS = new WeakHashMap<>();

   static float[] bounds(GeoBone root) {
      float[] var1 = new float[]{
         Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY
      };
      Matrix4f var2 = qR.matrix(root).invert();
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var3 = new ArrayList();
      collect(root, var3);

      for (GeoBone var5 : var3) {
         for (GeoCube var7 : var5.getCubes()) {
            class_4587 var8 = new class_4587();
            var8.method_23760().method_23761().set(var2).mul(qR.matrix(var5));
            RenderUtils.translateToPivotPoint(var8, var7);
            RenderUtils.rotateMatrixAroundCube(var8, var7);
            RenderUtils.translateAwayFromPivotPoint(var8, var7);

            for (GeoQuad var12 : var7.quads()) {
               if (var12 != null) {
                  for (GeoVertex var16 : var12.vertices()) {
                     Vector3f var17 = var8.method_23760().method_23761().transformPosition(new Vector3f(var16.position()));

                     for (int var18 = 0; var18 < 3; var18++) {
                        var1[var18] = Math.min(var1[var18], var17.get(var18));
                        var1[var18 + 3] = Math.max(var1[var18 + 3], var17.get(var18));
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   static qu build(BakedGeoModel model, String id) {
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var2 = new ArrayList();
      model.topLevelBones().forEach(root -> collect(root, var2));
      IdentityHashMap var3 = new IdentityHashMap();
      IdentityHashMap var4 = new IdentityHashMap();
      float[] var5 = StaticPose.save(model);

      qu var21;
      try {
         StaticPose.toRest(model);

         for (GeoBone var7 : var2) {
            qD var8 = candidate(id, var7);
            if (var8 != qD.NONE) {
               float[] var9 = bounds(var7);
               if (Float.isFinite(var9[0])) {
                  float[] var10 = new float[]{var9[3] - var9[0], var9[4] - var9[1], var9[5] - var9[2]};
                  Arrays.sort(var10);
                  if (var8 != qD.HAIR || !(var10[2] < 0.21875F) && !(var10[1] < 0.05F)) {
                     Vector3f var11 = new Vector3f(var7.getPivotX(), var7.getPivotY(), var7.getPivotZ()).div(16.0F);
                     Vector3f var12 = new Vector3f(
                        class_3532.method_15363(var11.x, var9[0], var9[3]),
                        class_3532.method_15363(var11.y, var9[1], var9[4]),
                        class_3532.method_15363(var11.z, var9[2], var9[5])
                     );
                     Vector3f var13 = var11.distance(var12) < 0.15625F
                        ? var11
                        : new Vector3f((var9[0] + var9[3]) * 0.5F, var8 == qD.EAR ? var9[1] : var9[4], (var9[2] + var9[5]) * 0.5F);
                     var3.put(var7, new qv(var7, var8, var13));
                  }
               }
            }
         }

         for (GeoBone var19 : var2) {
            qv var22 = null;

            for (GeoBone var24 = var19; var24 != null; var24 = var24.getParent()) {
               qv var26 = (qv)var3.get(var24);
               if (var26 != null) {
                  var22 = var26;
               }
            }

            if (var22 != null) {
               var4.put(var19, var22);
            }
         }

         ArrayList var18 = new ArrayList();

         for (GeoBone var23 : var2) {
            qv var25 = (qv)var4.get(var23);
            if (var25 != null && var25.root() == var23) {
               var18.add(var25);
            }
         }

         var21 = new qu(var4, var18);
      } finally {
         StaticPose.restore(model, var5);
      }

      return var21;
   }

   static void collect(GeoBone bone, List<GeoBone> all) {
      all.add(bone);
      bone.getChildBones().forEach(child -> collect(child, all));
   }

   static void anchoredRoll(qv feature, float angle) {
      GeoBone var2 = feature.root();
      float var3 = var2.getPosX();
      float var4 = var2.getPosY();
      float var5 = var2.getPosZ();
      float var6 = var2.getRotZ();
      Vector3f var7 = qR.matrix(var2).transformPosition(new Vector3f(feature.anchor()));
      var2.setRotZ(var6 + angle);
      Vector3f var8 = var7.sub(qR.matrix(var2).transformPosition(new Vector3f(feature.anchor())));
      if (var2.getParent() != null) {
         qR.matrix(var2.getParent()).invert().transformDirection(var8);
      }

      var2.setPosX(var3 - var8.x * 16.0F);
      var2.setPosY(var4 + var8.y * 16.0F);
      var2.setPosZ(var5 + var8.z * 16.0F);
   }

   void apply(BakedGeoModel model, String id, long now) {
      if (!this.responses.isEmpty()) {
         float var5 = this.lastFrame == 0L ? 0.0F : class_3532.method_15363((float)(now - this.lastFrame) / 1000.0F, 0.0F, 0.1F);
         this.lastFrame = now;
         qm var6 = qn.temperOf(id);
         float var7 = 0.8F + var6.happy() * 0.35F;

         for (qv var9 : binding(model, id).features()) {
            qw var10 = this.responses.get(var9.root().getName());
            if (var10 != null) {
               float var11 = var9.anchor().x < 0.0F ? -1.0F : 1.0F;
               float var12 = var9.part() == qD.EAR ? 10.0F : 5.5F;
               var10.spring.step((float)Math.toRadians(var12 * var7 * var11) * var10.amount(now), var5, var9.part() == qD.EAR ? 17.0F : 12.0F);
               anchoredRoll(var9, var10.spring.value());
            }
         }
      }
   }

   static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   static qD candidate(String id, GeoBone bone) {
      String var2 = bone.getName();
      String var3 = var2.toLowerCase(Locale.ROOT);
      boolean var4 = false;

      for (GeoBone var5 = bone; var5 != null; var5 = var5.getParent()) {
         var4 |= var5.getName().equals("Head");
      }

      if (!var4) {
         return qD.NONE;
      } else {
         boolean var9 = switch (id) {
            case "bonfie" -> List.of("bone14", "bone17", "HD_Ear1", "HD_Ear2").contains(var2);
            case "frenni", "ffreddy" -> var2.equals("bone34") || var2.equals("bone35");
            case "fexa", "elora", "lucia", "malo", "roxy", "ffoxy", "lolbit", "ankha", "tangle" -> var2.equals("bone15") || var2.equals("bone16");
            case "rubie", "ari", "sammy", "poppi", "siera" -> var2.equals("bone14") || var2.equals("bone17");
            case "renamon" -> var2.equals("renamon_Head2") || var2.equals("renamon_Head3");
            default -> false;
         };
         var9 |= !bone.getCubes().isEmpty() && (var2.contains("Ear") || var3.startsWith("ear") || var3.contains("_ear") || var3.contains("bunnyear"));
         if (var9 && !var3.contains("tear") && !var3.contains("heart") && !var3.contains("pearl")) {
            return qD.EAR;
         } else if (id.equals("bonfie")) {
            return qD.NONE;
         } else {
            boolean var6 = switch (id) {
               case "frenni" -> List.of("bone14", "bone39", "bone40").contains(var2);
               case "chiku" -> var2.equals("bone14");
               case "fexa", "elora", "lucia", "malo", "roxy", "ffoxy", "lolbit", "ankha", "tangle" -> List.of("bone39", "bone49", "bone50").contains(var2);
               case "marie" -> List.of("leftside1", "rightside1", "leftback", "rightback").contains(var2);
               case "renamon" -> var2.equals("leftback") || var2.equals("rightback");
               case "rubie" -> List.of("hairmoveable3", "hairmoveable4", "hairmoveable5").contains(var2);
               case "sammy" -> var2.equals("sammy_bone50") || var2.equals("sammy_bone4");
               case "poppi" -> var2.equals("poppi_bone6");
               case "celestia" -> var2.equals("celestia_Hair_planes");
               case "ballora" -> var2.equals("ballora_hair2");
               case "eliza" -> var2.equals("eliza_hair2");
               case "enni" -> var2.equals("enni_hair2");
               case "fluttershy" -> var2.equals("fluttershy_hair3");
               case "rorre" -> var2.equals("rorre_Hair_Right") || var2.equals("rorre_Hair_Left");
               case "nyx" -> var3.matches("nyx_(left|right)haira[0-9]+");
               case "skelliga" -> var2.equals("skelliga_LongHair3") || var2.equals("skelliga_LongHair2");
               case "kaboom" -> var2.equals("kaboom_LongLeftHair") || var2.equals("kaboom_LongRightHair");
               default -> false;
            };
            var6 |= var3.contains("braid") || var3.contains("ponytail") || var3.contains("pigtail") || var3.contains("longhair") || var3.contains("long_hair");
            return var6 ? qD.HAIR : qD.NONE;
         }
      }
   }

   static qu binding(BakedGeoModel model, String id) {
      return BINDINGS.computeIfAbsent(model, ignored -> build(model, id));
   }

   void touch(BakedGeoModel model, String id, String name, long now) {
      if (name != null) {
         GeoBone var6 = (GeoBone)model.getBone(name).orElse(null);
         qv var7 = var6 == null ? null : feature(model, id, var6);
         if (var7 != null) {
            qw var8 = this.responses.computeIfAbsent(var7.root().getName(), ignored -> new qw());
            var8.restart = var8.amount(now);
            var8.touched = now;
         }
      }
   }

   static qv feature(BakedGeoModel model, String id, GeoBone bone) {
      return binding(model, id).bones().get(bone);
   }
}
