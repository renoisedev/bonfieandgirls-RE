package ru.bonfiemod.obf;

import com.eliotlash.mclib.math.Constant;
import com.eliotlash.mclib.math.IValue;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_342;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.EasingType;
import software.bernie.geckolib.core.keyframe.BoneAnimation;
import software.bernie.geckolib.core.keyframe.Keyframe;
import software.bernie.geckolib.core.keyframe.KeyframeStack;
import software.bernie.geckolib.loading.object.BakedAnimations;

@Environment(EnvType.CLIENT)
public final class fK extends fC<fJ> implements fL {
   List<fJ> all;
   static final float TOL_ROT = 0.25F;
   String query = "";
   final eY ed;
   static final float TOL_SCALE = 0.002F;
   class_342 search;
   static final float TOL_POS = 0.02F;

   static List<sj> keys(KeyframeStack<Keyframe<IValue>> stack, boolean rotation, float tol, float maxLen) {
      List<software.bernie.geckolib.core.keyframe.Keyframe<com.eliotlash.mclib.math.IValue>> var4 = stack.xKeyframes();
      List<software.bernie.geckolib.core.keyframe.Keyframe<com.eliotlash.mclib.math.IValue>> var5 = stack.yKeyframes();
      List<software.bernie.geckolib.core.keyframe.Keyframe<com.eliotlash.mclib.math.IValue>> var6 = stack.zKeyframes();
      int var7 = Math.min(var4.size(), Math.min(var5.size(), var6.size()));
      ArrayList<sj> var8 = new ArrayList();
      double var9 = 0.0;

      for (int var11 = 0; var11 < var7; var11++) {
         var9 += ((Keyframe)var4.get(var11)).length();
         float var12 = (float)(var9 / 20.0);
         if (var12 > maxLen + 1.0E-4F) {
            break;
         }

         float[] var13 = new float[]{
            value(((Keyframe)var4.get(var11)).endValue(), rotation, -1),
            value(((Keyframe)var5.get(var11)).endValue(), rotation, -1),
            value(((Keyframe)var6.get(var11)).endValue(), rotation, 1)
         };
         sj var14 = new sj(var12, var13[0], var13[1], var13[2], easeName(((Keyframe)var4.get(var11)).easingType()));
         if (!var8.isEmpty() && var12 - ((sj)var8.get(var8.size() - 1)).t < 0.001F) {
            var8.set(var8.size() - 1, var14);
         } else {
            var8.add(var14);
         }
      }

      List var15 = thin(var8, tol);

      while (var15.size() > 2000) {
         var15.remove(var15.size() - 1);
      }

      return var15;
   }

   static Map<String, sf> convert(Animation a, Set<String> bones, float maxLen) {
      LinkedHashMap<java.lang.String, sf> var3 = new LinkedHashMap();

      for (BoneAnimation var7 : a.boneAnimations()) {
         if (bones.contains(var7.boneName()) && !var3.containsKey(var7.boneName())) {
            if (var3.size() >= 160) {
               break;
            }

            sf var8 = new sf();
            var8.rotation = keys(var7.rotationKeyFrames(), true, 0.25F, maxLen);
            var8.position = keys(var7.positionKeyFrames(), false, 0.02F, maxLen);
            var8.scale = keys(var7.scaleKeyFrames(), false, 0.002F, maxLen);
            if (!var8.isEmpty()) {
               var3.put(var7.boneName(), var8);
            }
         }
      }

      return var3;
   }

   @Override
   public void method_25419() {
      this.field_22787.method_1507(new fh(this.ed));
   }

   @Override
   protected List<fJ> load() {
      if (this.all == null) {
         this.all = collect(this.ed.girl(this.ed.actor));
      }

      String var1 = this.query.trim().toLowerCase(Locale.ROOT);
      if (var1.isEmpty()) {
         return this.all;
      } else {
         ArrayList<fJ> var2 = new ArrayList();

         for (fJ var4 : this.all) {
            if (var4.name().toLowerCase(Locale.ROOT).contains(var1) || var4.shortFile().toLowerCase(Locale.ROOT).contains(var1)) {
               var2.add(var4);
            }
         }

         return var2;
      }
   }

   @Override
   protected int footer() {
      return 46;
   }

   public fK(fh parent, eY ed) {
      super(class_2561.method_43471("bonfie.director.preset_title"), parent);
      this.ed = ed;
   }

   static String easeName(EasingType type) {
      String var1 = null;

      for (Entry<java.lang.String, software.bernie.geckolib.core.animation.EasingType> var3 : EasingType.EASING_TYPES.entrySet()) {
         if (var3.getValue() == type) {
            if (sl.EASINGS.contains(var3.getKey())) {
               return (String)var3.getKey();
            }

            var1 = (String)var3.getKey();
         }
      }

      if (var1 == null || type == EasingType.LINEAR) {
         return "linear";
      } else if (var1.startsWith("easeinout")) {
         return "easeinoutsine";
      } else if (var1.startsWith("easein")) {
         return "easeinsine";
      } else {
         return var1.startsWith("easeout") ? "easeoutsine" : "linear";
      }
   }

   static List<fJ> collect(GirlEntity girl) {
      if (girl == null) {
         return List.of();
      } else {
         HashSet<java.lang.String> var1 = new HashSet();
         eG.bonesOf(girl).values().forEach(var1::addAll);
         ArrayList<fJ> var2 = new ArrayList();

         Map<net.minecraft.class_2960, software.bernie.geckolib.loading.object.BakedAnimations> var3;
         try {
            var3 = GeckoLibCache.getBakedAnimations();
         } catch (RuntimeException var15) {
            return List.of();
         }

         for (Entry<net.minecraft.class_2960, software.bernie.geckolib.loading.object.BakedAnimations> var5 : var3.entrySet()) {
            if ("bonfie".equals(((class_2960)var5.getKey()).method_12836())) {
               for (Animation var7 : ((BakedAnimations)var5.getValue()).animations().values()) {
                  int var8 = 0;
                  double var9 = 0.0;

                  for (BoneAnimation var14 : var7.boneAnimations()) {
                     if (var1.contains(var14.boneName())) {
                        var8++;
                        var9 = Math.max(var9, var14.rotationKeyFrames().getLastKeyframeTime());
                        var9 = Math.max(var9, var14.positionKeyFrames().getLastKeyframeTime());
                        var9 = Math.max(var9, var14.scaleKeyFrames().getLastKeyframeTime());
                     }
                  }

                  if (var8 != 0) {
                     double var18 = var7.length() > 0.0 && var7.length() < 1000000.0 ? Math.max(var7.length(), var9) : var9;
                     var2.add(new fJ((class_2960)var5.getKey(), var7.name(), var7, var8, (float)(var18 / 20.0)));
                  }
               }
            }
         }

         var2.sort(Comparator.comparing(fJ::shortName).thenComparing(p -> p.file().toString()));
         return var2;
      }
   }

   protected void renderRow(class_332 ctx, fJ p, int x, int y, int w, boolean hover) {
      ctx.method_51433(this.field_22793, this.field_22793.method_27523(p.shortName(), w), x, y + 2, -1186834, false);
      ctx.method_51439(
         this.field_22793,
         class_2561.method_43469("bonfie.director.preset_row", new Object[]{p.shortFile(), fh.fmt(p.seconds()), p.bones()}),
         x,
         y + 12,
         -6516829,
         false
      );
   }

   static List<sj> thin(List<sj> raw, float tol) {
      if (raw.size() <= 2) {
         return raw;
      } else {
         ArrayList<sj> var2 = new ArrayList();
         var2.add((sj)raw.get(0));
         int var3 = 0;

         for (int var4 = 1; var4 < raw.size() - 1; var4++) {
            sj var5 = (sj)raw.get(var4 + 1);
            boolean var6 = "linear".equals(((sj)raw.get(var4)).ease) && "linear".equals(var5.ease);
            if (!var6 || !onLine(raw, var3, var4 + 1, tol)) {
               var2.add((sj)raw.get(var4));
               var3 = var4;
            }
         }

         var2.add((sj)raw.get(raw.size() - 1));
         return var2;
      }
   }

   @Override
   protected class_2561 subtitle() {
      GirlEntity var1 = this.ed.girl(this.ed.actor);
      return class_2561.method_43469(
         "bonfie.director.preset_sub", new Object[]{var1 == null ? class_2561.method_43470("?") : var1.method_5476(), this.all == null ? 0 : this.all.size()}
      );
   }

   protected void clicked(fJ p, int button, double mx, int rowX, int rowW) {
      GirlEntity var7 = this.ed.girl(this.ed.actor);
      if (var7 != null) {
         HashSet<java.lang.String> var8 = new HashSet();
         eG.bonesOf(var7).values().forEach(var8::addAll);
         float var9 = Math.min(p.seconds(), 600.0F);
         this.ed.applyPreset(convert(p.anim(), var8, var9), var9);
         this.field_22787.method_1507(new fh(this.ed));
      }
   }

   @Override
   protected class_2561 emptyText() {
      return class_2561.method_43471(this.query.isBlank() ? "bonfie.director.preset_empty" : "bonfie.director.preset_empty_search");
   }

   @Override
   protected void initButtons() {
      this.search = new class_342(this.field_22793, this.listX, this.field_22790 - 42, this.listW, 16, class_2561.method_43471("bonfie.director.preset_search"));
      this.search.method_1880(48);
      this.search.method_1852(this.query);
      this.search.method_47404(class_2561.method_43471("bonfie.director.preset_search").method_27692(class_124.field_1063));
      this.search.method_1863(s -> {
         this.query = s;
         this.scroll = 0;
         this.rows = this.load();
      });
      this.method_37063(this.search);
      this.method_48265(this.search);
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.back"), b -> this.method_25419())
            .dimensions(this.field_22789 / 2 - 50, this.field_22790 - 22, 100, 18)
            .build()
      );
   }

   static boolean onLine(List<sj> raw, int from, int to, float tol) {
      sj var4 = (sj)raw.get(from);
      sj var5 = (sj)raw.get(to);
      float var6 = var5.t - var4.t;
      if (var6 <= 0.0F) {
         return false;
      } else {
         for (int var7 = from + 1; var7 < to; var7++) {
            sj var8 = (sj)raw.get(var7);
            float var9 = (var8.t - var4.t) / var6;

            for (int var10 = 0; var10 < 3; var10++) {
               if (Math.abs(var4.v[var10] + (var5.v[var10] - var4.v[var10]) * var9 - var8.v[var10]) > tol) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   static float value(IValue v, boolean rotation, int sign) {
      double var3;
      try {
         var3 = v.get();
      } catch (RuntimeException var6) {
         var3 = 0.0;
      }

      if (rotation && v instanceof Constant) {
         var3 = sign * Math.toDegrees(var3);
      }

      return Double.isFinite(var3) ? (float)var3 : 0.0F;
   }
}
