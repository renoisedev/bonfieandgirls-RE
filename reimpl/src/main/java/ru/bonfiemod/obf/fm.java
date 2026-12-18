package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.bonfiemod.client.render.PartialTick;
import software.bernie.geckolib.cache.object.GeoBone;
import java.util.Iterator;
import net.minecraft.class_293;
import org.joml.Matrix3fc;
import org.joml.Quaternionfc;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.eG;
import ru.bonfiemod.obf.eW;
import ru.bonfiemod.obf.eX;
import ru.bonfiemod.obf.eY;
import ru.bonfiemod.obf.fN;
import ru.bonfiemod.obf.fP;
import ru.bonfiemod.obf.fR;
import ru.bonfiemod.obf.fX;
import ru.bonfiemod.obf.fh;
import ru.bonfiemod.obf.fk;
import ru.bonfiemod.obf.fl;
import ru.bonfiemod.obf.sh;

@Environment(EnvType.CLIENT)
public final class fm {
   static final int ONION_PREV = -1862297028;
   float dragBase;
   String hoverBone;
   class_243 dragDir;
   fN dragChain;
   final eY ed;
   final Map<String, float[]> ikHandles;
   static final int AXIS_Y = -10821526;
   class_243 ikNormal;
   class_243 dragHit0;
   fl dragKind;
   final Map<String, float[]> dots;
   float[] dragPrevInternal;
   static final int IK_HANDLE = -24512;
   int hoverAxis;
   static final int VIEW = 3;
   double dragStartX;
   static final int ONION_NEXT = -1873749761;
   class_2561 dragLabel;
   static final int AXIS_X = -42406;
   double dragAccum;
   float[] ikValues;
   static final int AXIS_Z = -10838785;
   float[] dragScreenDir;
   static final int AXIS_VIEW = -2565920;
   static final int BONE_SEL = -45173;
   fk frame;
   fk dragFrame;
   double dragPrevAngle;
   final List<float[][]> rings;
   double dragStartY;
   static final int BONE_LINE = -1595022354;
   fl hoverKind = fl.NONE;
   static final int SEGMENTS = 56;
   final float[][][] arrows;
   int dragAxis;
   float dragSign;
   static final int HOT = -8090;
   class_243 ikPoint;
   static final int BONE_DOT = -1186834;

   static float[] nearestEuler(Matrix3f r, float[] prev) {
      double var2 = Math.asin(class_3532.method_15363(-r.m02, -1.0F, 1.0F));
      double var4 = Math.atan2(r.m12, r.m22);
      double var6 = Math.atan2(r.m01, r.m00);
      double[] var8 = new double[]{near(var4, prev[0]), near(var2, prev[1]), near(var6, prev[2])};
      double[] var9 = new double[]{near(var4 + Math.PI, prev[0]), near(Math.PI - var2, prev[1]), near(var6 + Math.PI, prev[2])};
      double var10 = 0.0;
      double var12 = 0.0;

      for (int var14 = 0; var14 < 3; var14++) {
         var10 += Math.abs(var8[var14] - prev[var14]);
         var12 += Math.abs(var9[var14] - prev[var14]);
      }

      double[] var15 = var10 <= var12 ? var8 : var9;
      return new float[]{(float)var15[0], (float)var15[1], (float)var15[2]};
   }

   boolean startIk() {
      GirlEntity var1 = this.ed.girl(this.ed.actor);
      fP var2 = fR.of(var1);
      if (var2 != null && var2.fkTrusted()) {
         fN var3 = fR.chainEndingAt(var2, this.hoverBone);
         Vector3f var4 = var2.pivot(this.hoverBone);
         if (var3 != null && var4 != null) {
            float[] var5 = fR.fileRotation(var2, var3.root());
            float[] var6 = fR.fileRotation(var2, var3.mid());
            this.ikValues = new float[]{var5[0], var5[1], var5[2], var6[0], var6[1], var6[2]};
            this.ikPoint = var1.method_30950(PartialTick.now()).method_1031(var4.x, var4.y, var4.z);
            this.ikNormal = fX.cameraPos().method_1020(this.ikPoint).method_1029();
            this.ed.pushUndo();
            this.dragKind = fl.IK;
            this.dragChain = var3;
            this.dragLabel = class_2561.method_43469("bonfie.director.ik_handle", new Object[]{eG.label(this.hoverBone)});
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   void move(double mx, double my) {
      fk var5 = this.dragFrame;
      class_243 var6;
      if (this.dragKind == fl.FREE) {
         class_243 var7 = fX.onPlane(mx, my, var5.center, this.dragDir);
         if (var7 == null) {
            return;
         }

         var6 = var7.method_1020(this.dragHit0);
      } else {
         float var12 = this.dragScreenDir[0];
         float var8 = this.dragScreenDir[1];
         double var9 = ((mx - this.dragStartX) * var12 + (my - this.dragStartY) * var8) / (var12 * var12 + var8 * var8) * this.dragScreenDir[2];
         var6 = this.dragDir.method_1021(var9);
      }

      Vector3f var13 = var5.worldToPos.transform(new Vector3f((float)var6.field_1352, (float)var6.field_1351, (float)var6.field_1350));
      float var14 = class_437.method_25442() ? 1.0F : 0.1F;
      float[] var15 = new float[3];

      for (int var10 = 0; var10 < 3; var10++) {
         float var11 = var5.values[3 + var10] + var13.get(var10);
         var15[var10] = class_3532.method_15363(Math.round(var11 / var14) * var14, -640.0F, 640.0F);
      }

      if (this.dragKind == fl.ARROW && !this.ed.worldSpace) {
         for (int var16 = 0; var16 < 3; var16++) {
            if (var16 != this.dragAxis) {
               var15[var16] = var5.values[3 + var16];
            }
         }
      }

      eY.setKey(this.ed.actor(), this.ed.bone, sh.POSITION, this.ed.time, var15, this.ed.ease);
      this.ed.dirty = true;
      this.dragLabel = class_2561.method_43470(String.format(Locale.ROOT, "X %s  Y %s  Z %s px", fh.fmt(var15[0]), fh.fmt(var15[1]), fh.fmt(var15[2])));
   }

   public class_2561 statusHint() {
      GirlEntity var1 = this.ed.girl(this.ed.actor);
      fP var2 = fR.of(var1);
      return var2 != null && (this.ed.showIk || this.ed.showOnion) && !var2.fkTrusted() && var2.base != null
         ? class_2561.method_43471("bonfie.director.fk_untrusted")
         : null;
   }

   void onion(fP s, class_243 origin, Set<String> shown, List<float[]> segs) {
      float var5 = -1.0F;
      float var6 = -1.0F;

      for (float var8 : this.ed.poseKeyTimes()) {
         if (var8 < this.ed.time - 0.026F && var8 > var5) {
            var5 = var8;
         }

         if (var8 > this.ed.time + 0.026F && (var6 < 0.0F || var8 < var6)) {
            var6 = var8;
         }
      }

      if (var5 >= 0.0F) {
         this.ghost(s, origin, shown, var5, -1862297028, segs);
      }

      if (var6 >= 0.0F) {
         this.ghost(s, origin, shown, var6, -1873749761, segs);
      }
   }

   public fm(eY ed) {
      this.hoverAxis = -1;
      this.dragKind = fl.NONE;
      this.dots = new HashMap<>();
      this.rings = new ArrayList<>(4);
      this.ikHandles = new HashMap<>();
      this.arrows = new float[3][][];
      this.ed = ed;
   }

   Vector3f ringAxis(fP s, fk f, int axis) {
      if (axis == 3) {
         class_243 var4 = fX.cameraPos().method_1020(f.center).method_1029();
         return new Vector3f((float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350);
      } else {
         return this.ed.worldSpace ? unit(axis) : fR.axis(s, this.ed.bone, axis);
      }
   }

   public boolean press(double mx, double my) {
      this.hover(mx, my);
      switch (this.hoverKind) {
         case BONE:
            this.ed.bone = this.hoverBone;
            this.ed.tab = eW.BONE;
            return true;
         case IK:
            return this.startIk();
         case RING:
            return this.startRing(mx, my);
         case ARROW:
         case FREE:
         case SCALE_AXIS:
         case SCALE_ALL:
            return this.startHandle(mx, my);
         default:
            return false;
      }
   }

   boolean centerHandleShown() {
      return this.ed.showRings && this.frame != null && this.frame.screen != null && this.ed.tool != eX.ROTATE;
   }

   static int axisColor(int axis) {
      return axis == 0 ? -42406 : (axis == 1 ? -10821526 : (axis == 2 ? -10838785 : -2565920));
   }

   class_2561 hoverText() {
      class_2561 var1 = eG.label(this.ed.bone);

      return (class_2561)(switch (this.hoverKind) {
         case BONE -> eG.label(this.hoverBone);
         case IK -> class_2561.method_43469("bonfie.director.ik_handle", new Object[]{eG.label(this.hoverBone)});
         case RING -> this.hoverAxis == 3
            ? class_2561.method_43469("bonfie.director.ring_view", new Object[]{var1})
            : class_2561.method_43469("bonfie.director.ring_axis", new Object[]{axisName(this.hoverAxis), var1});
         case ARROW -> class_2561.method_43469("bonfie.director.handle.move_axis", new Object[]{axisName(this.hoverAxis), var1});
         case FREE -> class_2561.method_43469("bonfie.director.handle.move_free", new Object[]{var1});
         case SCALE_AXIS -> class_2561.method_43469("bonfie.director.handle.scale_axis", new Object[]{axisName(this.hoverAxis), var1});
         case SCALE_ALL -> class_2561.method_43469("bonfie.director.handle.scale_all", new Object[]{var1});
         case NONE -> null;
      });
   }

   static Vector3f unit(int axis) {
      return new Vector3f(axis == 0 ? 1.0F : 0.0F, axis == 1 ? 1.0F : 0.0F, axis == 2 ? 1.0F : 0.0F);
   }

   public void render(class_332 ctx, class_327 tr, int mx, int my, int x0, int y0, int x1, int y1) {
      this.dots.clear();
      this.rings.clear();
      this.ikHandles.clear();
      this.arrows[0] = this.arrows[1] = this.arrows[2] = null;
      this.frame = null;
      GirlEntity var9 = this.ed.girl(this.ed.actor);
      fP var10 = fR.of(var9);
      if (var9 != null && var10 != null && fX.valid()) {
         class_243 var11 = var9.method_30950(PartialTick.now());
         ctx.method_51452();
         ctx.method_44379(x0, y0, x1, y1);
         ArrayList<float[]> var12 = new ArrayList();
         ArrayList<float[]> var13 = new ArrayList();
         Set<java.lang.String> var14 = this.shownBones(var9, var10);
         if (this.ed.showOnion && var10.fkTrusted()) {
            this.onion(var10, var11, var14, var12);
         }

         if (this.ed.showSkeleton) {
            for (String var16 : var14) {
               Vector3f var17 = var10.pivot(var16);
               if (var17 != null) {
                  float[] var18 = fX.project(var11.field_1352 + var17.x, var11.field_1351 + var17.y, var11.field_1350 + var17.z);
                  if (var18 != null) {
                     this.dots.put(var16, var18);
                  }
               }
            }

            for (String[] var29 : fR.links(var10, var14)) {
               float[] var35 = this.dots.get(var29[0]);
               float[] var41 = this.dots.get(var29[1]);
               if (var35 != null && var41 != null) {
                  var12.add(new float[]{var35[0], var35[1], var41[0], var41[1], -1.5950223E9F, 1.2F});
               }
            }
         }

         if (this.ed.showIk && var10.fkTrusted()) {
            for (String var30 : eG.IK_ENDS) {
               if (fR.chainEndingAt(var10, var30) != null) {
                  Vector3f var36 = var10.pivot(var30);
                  if (var36 != null) {
                     float[] var42 = fX.project(var11.field_1352 + var36.x, var11.field_1351 + var36.y, var11.field_1350 + var36.z);
                     if (var42 != null) {
                        this.ikHandles.put(var30, var42);
                     }
                  }
               }
            }
         }

         if (this.ed.showRings) {
            this.frame = frameOf(var10, this.ed.bone, var11);
            if (this.frame != null && this.frame.screen != null) {
               switch (this.ed.tool) {
                  case ROTATE:
                     this.buildRings(var10, this.frame, var12);
                     break;
                  case MOVE:
                     this.buildArrows(this.frame, var12, var13, false);
                     break;
                  case SCALE:
                     this.buildArrows(this.frame, var12, var13, true);
               }
            }
         }

         lines(ctx, var12);

         for (float[] var31 : var13) {
            int var37 = Math.round(var31[0]);
            int var43 = Math.round(var31[1]);
            int var19 = (int)var31[3];
            ctx.method_25294(var37 - var19 - 1, var43 - var19 - 1, var37 + var19 + 2, var43 + var19 + 2, -1073741824);
            ctx.method_25294(var37 - var19, var43 - var19, var37 + var19 + 1, var43 + var19 + 1, (int)var31[2]);
         }

         for (Entry var32 : this.dots.entrySet()) {
            if (!this.centerHandleShown() || !((String)var32.getKey()).equals(this.ed.bone)) {
               boolean var38 = ((String)var32.getKey()).equals(this.ed.bone);
               boolean var44 = this.hoverKind == fl.BONE && ((String)var32.getKey()).equals(this.hoverBone);
               int var47 = !var38 && !var44 ? 2 : 3;
               int var20 = var44 ? -8090 : (var38 ? -45173 : -1186834);
               int var21 = Math.round(((float[])var32.getValue())[0]);
               int var22 = Math.round(((float[])var32.getValue())[1]);
               ctx.method_25294(var21 - var47 - 1, var22 - var47 - 1, var21 + var47 + 2, var22 + var47 + 2, -1073741824);
               ctx.method_25294(var21 - var47, var22 - var47, var21 + var47 + 1, var22 + var47 + 1, var20);
            }
         }

         for (Entry var33 : this.ikHandles.entrySet()) {
            boolean var39 = (this.hoverKind == fl.IK || this.dragKind == fl.IK) && ((String)var33.getKey()).equals(this.hoverBone);
            int var45 = Math.round(((float[])var33.getValue())[0]);
            int var48 = Math.round(((float[])var33.getValue())[1]);
            ctx.method_25294(var45 - 5, var48 - 5, var45 + 6, var48 + 6, -1073741824);
            ctx.method_49601(var45 - 4, var48 - 4, 9, 9, var39 ? -8090 : -24512);
            ctx.method_49601(var45 - 3, var48 - 3, 7, 7, var39 ? -8090 : -24512);
         }

         class_2561 var28 = this.dragLabel != null && this.dragging() ? this.dragLabel : this.hoverText();
         if (var28 != null) {
            int var34 = tr.method_27525(var28);
            int var40 = class_3532.method_15340(mx + 10, x0 + 2, x1 - var34 - 4);
            int var46 = class_3532.method_15340(my - 14, y0 + 2, y1 - 12);
            ctx.method_25294(var40 - 2, var46 - 2, var40 + var34 + 2, var46 + 10, -804253672);
            ctx.method_51439(tr, var28, var40, var46, -1186834, false);
         }

         ctx.method_44380();
      }
   }

   void ghost(fP s, class_243 origin, Set<String> shown, float t, int color, List<float[]> segs) {
      Map<java.lang.String, org.joml.Vector3f> var7 = fR.pivots(s, fR.valuesAt(s, this.ed.actor(), t), shown);
      HashMap<java.lang.String, float[]> var8 = new HashMap();

      for (Entry var10 : var7.entrySet()) {
         Vector3f var11 = (Vector3f)var10.getValue();
         float[] var12 = fX.project(origin.field_1352 + var11.x, origin.field_1351 + var11.y, origin.field_1350 + var11.z);
         if (var12 != null) {
            var8.put((String)var10.getKey(), var12);
         }
      }

      for (String[] var14 : fR.links(s, shown)) {
         float[] var15 = (float[])var8.get(var14[0]);
         float[] var16 = (float[])var8.get(var14[1]);
         if (var15 != null && var16 != null) {
            segs.add(new float[]{var15[0], var15[1], var16[0], var16[1], color, 2.0F});
         }
      }
   }

   class_2561 ringLabel(float f) {
        String string = this.dragAxis == 3 ? "\u27f2" : fm.axisName(this.dragAxis) + (this.ed.worldSpace || this.dragAxis == 3 ? "*" : "");
        return class_2561.method_43470((String)((Object)(((String)string) + "  " + (fh.fmt(f)) + "°")));
    }

   static void collect(GeoBone b, List<String> out) {
      out.add(b.getName());

      for (GeoBone var3 : b.getChildBones()) {
         collect(var3, out);
      }
   }

   void buildRings(fP s, fk f, List<float[]> segs) {
      class_243 var4 = f.center;
      class_243 var5 = fX.cameraPos().method_1020(var4);
      if (!(var5.method_1033() < 0.001)) {
         for (int var6 = 0; var6 <= 3; var6++) {
            Vector3f var7 = this.ringAxis(s, f, var6);
            if (var7 == null) {
               this.rings.add(null);
            } else {
               double var8 = var6 == 3 ? f.radius * 1.22 : f.radius;
               class_243 var10 = new class_243(var7.x, var7.y, var7.z);
               class_243 var11 = var10.method_1036(Math.abs(var10.field_1351) < 0.9 ? new class_243(0.0, 1.0, 0.0) : new class_243(1.0, 0.0, 0.0))
                  .method_1029();
               class_243 var12 = var10.method_1036(var11).method_1029();
               float[][] var13 = new float[57][];
               boolean[] var14 = new boolean[57];

               for (int var15 = 0; var15 <= 56; var15++) {
                  double var16 = (Math.PI * 2) * var15 / 56.0;
                  class_243 var18 = var11.method_1021(Math.cos(var16) * var8).method_1019(var12.method_1021(Math.sin(var16) * var8));
                  class_243 var19 = var4.method_1019(var18);
                  var13[var15] = fX.project(var19.field_1352, var19.field_1351, var19.field_1350);
                  var14[var15] = var6 == 3 || var18.method_1026(var5) >= 0.0;
               }

               this.rings.add(var13);
               boolean var20 = this.dragKind == fl.RING && this.dragAxis == var6 || this.hoverKind == fl.RING && this.hoverAxis == var6;
               int var21 = var20 ? -8090 : axisColor(var6);

               for (int var17 = 0; var17 < 56; var17++) {
                  if (var13[var17] != null && var13[var17 + 1] != null) {
                     int var22 = var14[var17] ? var21 : var21 & 16777215 | 1342177280;
                     segs.add(new float[]{var13[var17][0], var13[var17][1], var13[var17 + 1][0], var13[var17 + 1][1], var22, var20 ? 2.4F : 1.6F});
                  }
               }
            }
         }
      }
   }

   boolean startRing(double mx, double my) {
      GirlEntity var5 = this.ed.girl(this.ed.actor);
      fP var6 = fR.of(var5);
      if (var6 != null && this.frame != null && this.frame.screen != null) {
         Vector3f var7 = this.ringAxis(var6, this.frame, this.hoverAxis);
         if (var7 == null) {
            return false;
         } else {
            class_243 var8 = fX.cameraPos().method_1020(this.frame.center);
            this.dragSign = var8.method_1026(new class_243(var7.x, var7.y, var7.z)) >= 0.0 ? 1.0F : -1.0F;
            this.ed.pushUndo();
            this.ed.channel = sh.ROTATION;
            this.dragKind = fl.RING;
            this.dragAxis = this.hoverAxis;
            this.dragFrame = this.frame;
            this.dragDir = new class_243(var7.x, var7.y, var7.z);
            this.dragPrevInternal = new float[]{this.frame.values[0], this.frame.values[1], this.frame.values[2]};
            this.dragBase = this.dragAxis < 3 ? this.ed.value()[this.dragAxis] : 0.0F;
            this.dragPrevAngle = this.screenAngle(mx, my);
            this.dragAccum = 0.0;
            this.dragLabel = this.ringLabel(this.dragAxis < 3 && !this.ed.worldSpace ? this.dragBase : 0.0F);
            return true;
         }
      } else {
         return false;
      }
   }

   double screenAngle(double mx, double my) {
      float[] var5 = (this.dragFrame != null ? this.dragFrame : this.frame).screen;
      return Math.atan2(-(my - var5[1]), mx - var5[0]);
   }

   static double segmentDistance(double px, double py, float[] a, float[] b) {
      double var6 = b[0] - a[0];
      double var8 = b[1] - a[1];
      double var10 = var6 * var6 + var8 * var8;
      double var12 = var10 < 1.0E-9 ? 0.0 : class_3532.method_15350(((px - a[0]) * var6 + (py - a[1]) * var8) / var10, 0.0, 1.0);
      return Math.hypot(a[0] + var12 * var6 - px, a[1] + var12 * var8 - py);
   }

   static double near(double x, double ref) {
      double var4 = Math.PI * 2;
      return x + var4 * Math.round((ref - x) / var4);
   }

   static String axisName(int axis) {
      return axis == 0 ? "X" : (axis == 1 ? "Y" : "Z");
   }

   void turnAround(float degrees) {
      fk var2 = this.dragFrame;
      float var3 = this.ed.snap > 0.0F ? Math.round(degrees / this.ed.snap) * this.ed.snap : degrees;
      Quaternionf var4 = new Quaternionf()
         .rotationAxis((float)Math.toRadians(var3), (float)this.dragDir.field_1352, (float)this.dragDir.field_1351, (float)this.dragDir.field_1350);
      Quaternionf var5 = new Quaternionf(var2.parent).conjugate().mul(var4).mul(var2.parent).mul(var2.local);
      float[] var6 = nearestEuler(var5.get(new Matrix3f()), this.dragPrevInternal);
      this.dragPrevInternal = var6;
      float[] var7 = new float[3];
      float[] var8 = new float[]{var2.rest.getRotX(), var2.rest.getRotY(), var2.rest.getRotZ()};

      for (int var9 = 0; var9 < 3; var9++) {
         float var10 = fR.toFile(var8[var9], var9, var6[var9]);
         var7[var9] = class_3532.method_15363(Math.round(var10 * 10.0F) / 10.0F, -1080.0F, 1080.0F);
      }

      eY.setKey(this.ed.actor(), this.ed.bone, sh.ROTATION, this.ed.time, var7, this.ed.ease);
      this.ed.dirty = true;
      this.dragLabel = this.ringLabel(var3);
   }

   static List<String> allNames(fP s) {
      ArrayList<java.lang.String> var1 = new ArrayList();

      for (GeoBone var3 : s.model.topLevelBones()) {
         collect(var3, var1);
      }

      return var1;
   }

   public boolean drag(double mx, double my) {
      switch (this.dragKind) {
         case IK:
            GirlEntity var12 = this.ed.girl(this.ed.actor);
            fP var6 = fR.of(var12);
            class_243 var13 = fX.onPlane(mx, my, this.ikPoint, this.ikNormal);
            if (var6 != null && var13 != null) {
               class_243 var8 = var12.method_30950(PartialTick.now());
               Vector3f var14 = new Vector3f(
                  (float)(var13.field_1352 - var8.field_1352), (float)(var13.field_1351 - var8.field_1351), (float)(var13.field_1350 - var8.field_1350)
               );
               this.ikValues = fR.solve(var6, this.ed.actor(), this.ed.time, this.dragChain, this.ikValues, var14);
               eY.setKey(
                  this.ed.actor(),
                  this.dragChain.root(),
                  sh.ROTATION,
                  this.ed.time,
                  new float[]{this.ikValues[0], this.ikValues[1], this.ikValues[2]},
                  this.ed.ease
               );
               eY.setKey(
                  this.ed.actor(),
                  this.dragChain.mid(),
                  sh.ROTATION,
                  this.ed.time,
                  new float[]{this.ikValues[3], this.ikValues[4], this.ikValues[5]},
                  this.ed.ease
               );
               this.ed.dirty = true;
               return true;
            }

            return true;
         case RING:
            double var5 = this.screenAngle(mx, my);
            double var7 = var5 - this.dragPrevAngle;

            while (var7 > Math.PI) {
               var7 -= Math.PI * 2;
            }

            while (var7 < -Math.PI) {
               var7 += Math.PI * 2;
            }

            this.dragAccum += var7;
            this.dragPrevAngle = var5;
            float var9 = (float)Math.toDegrees(this.dragSign * this.dragAccum);
            if (this.dragAxis != 3 && !this.ed.worldSpace) {
               float var10 = this.dragAxis == 2 ? var9 : -var9;
               float var11 = class_3532.method_15363(this.snap(this.dragBase + var10), -1080.0F, 1080.0F);
               this.ed.setAxis(this.dragAxis, var11);
               this.dragLabel = this.ringLabel(var11);
               return true;
            } else {
               this.turnAround(var9);
               return true;
            }
         case ARROW:
         case FREE:
            this.move(mx, my);
            return true;
         case SCALE_AXIS:
         case SCALE_ALL:
            this.resize(mx, my);
            return true;
         default:
            return false;
      }
   }

   public boolean release() {
      boolean var1 = this.dragging();
      if (this.dragKind == fl.IK && this.dragChain != null) {
         this.ed.bone = this.dragChain.mid();
         this.ed.channel = sh.ROTATION;
         this.ed.tab = eW.BONE;
      }

      this.dragKind = fl.NONE;
      this.dragChain = null;
      this.dragLabel = null;
      this.dragFrame = null;
      return var1;
   }

   public void hover(double mx, double my) {
      if (!this.dragging()) {
         this.hoverKind = fl.NONE;
         this.hoverBone = null;
         this.hoverAxis = -1;
         double var5 = 6.5;

         for (Entry var8 : this.ikHandles.entrySet()) {
            double var9 = Math.hypot(((float[])var8.getValue())[0] - mx, ((float[])var8.getValue())[1] - my);
            if (var9 < var5) {
               var5 = var9;
               this.hoverKind = fl.IK;
               this.hoverBone = (String)var8.getKey();
            }
         }

         if (this.hoverKind == fl.NONE) {
            if (this.centerHandleShown() && Math.hypot(this.frame.screen[0] - mx, this.frame.screen[1] - my) < 6.0) {
               this.hoverKind = this.ed.tool == eX.SCALE ? fl.SCALE_ALL : fl.FREE;
            } else {
               var5 = 5.0;

               for (Entry var17 : this.dots.entrySet()) {
                  if (!this.centerHandleShown() || !((String)var17.getKey()).equals(this.ed.bone)) {
                     double var20 = Math.hypot(((float[])var17.getValue())[0] - mx, ((float[])var17.getValue())[1] - my);
                     if (var20 < var5) {
                        var5 = var20;
                        this.hoverKind = fl.BONE;
                        this.hoverBone = (String)var17.getKey();
                     }
                  }
               }

               if (this.hoverKind == fl.NONE) {
                  var5 = 4.5;

                  for (int var15 = 0; var15 < this.rings.size(); var15++) {
                     float[][] var18 = this.rings.get(var15);
                     if (var18 != null) {
                        for (int var21 = 0; var21 < var18.length - 1; var21++) {
                           if (var18[var21] != null && var18[var21 + 1] != null) {
                              double var10 = segmentDistance(mx, my, var18[var21], var18[var21 + 1]);
                              if (var10 < var5) {
                                 var5 = var10;
                                 this.hoverKind = fl.RING;
                                 this.hoverAxis = var15;
                              }
                           }
                        }
                     }
                  }

                  fl var16 = this.ed.tool == eX.SCALE ? fl.SCALE_AXIS : fl.ARROW;

                  for (int var19 = 0; var19 < 3; var19++) {
                     float[][] var22 = this.arrows[var19];
                     if (var22 != null) {
                        double var23 = Math.min(segmentDistance(mx, my, var22[0], var22[1]) + 1.5, Math.hypot(var22[1][0] - mx, var22[1][1] - my) - 1.5);
                        if (var23 < var5) {
                           var5 = var23;
                           this.hoverKind = var16;
                           this.hoverAxis = var19;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static fk frameOf(fP s, String bone, class_243 origin) {
      Matrix4f var3 = s.matrix(bone);
      float[] var4 = s.values.get(bone);
      GeoBone var5 = (GeoBone)s.model.getBone(bone).orElse(null);
      if (var3 != null && var4 != null && var5 != null && var4[6] != 0.0F && var4[7] != 0.0F && var4[8] != 0.0F) {
         fk var6 = new fk();
         Vector3f var7 = var3.getTranslation(new Vector3f());
         var6.center = origin.method_1031(var7.x, var7.y, var7.z);
         var6.values = (float[])var4.clone();
         var6.rest = var5.getInitialSnapshot();
         Matrix3f var8 = var3.get3x3(new Matrix3f()).scale(1.0F / var4[6], 1.0F / var4[7], 1.0F / var4[8]);
         Matrix3f var9 = new Matrix3f().rotateZ(var4[2]).rotateY(var4[1]).rotateX(var4[0]);
         Matrix3f var10 = new Matrix3f(var8).mul(new Matrix3f(var9).transpose());
         var6.parent = var10.getNormalizedRotation(new Quaternionf());
         var6.local = new Quaternionf().rotationZYX(var4[2], var4[1], var4[0]);
         var6.posToWorld = new Matrix3f(var10).scale(-0.0625F, 0.0625F, 0.0625F);
         Matrix3f var11 = new Matrix3f(var6.posToWorld);
         var6.worldToPos = Math.abs(var11.determinant()) < 1.0E-12F ? null : var11.invert();

         for (int var12 = 0; var12 < 3; var12++) {
            Vector3f var13 = var8.transform(unit(var12));
            float var14 = var13.length();
            var6.boneAxes[var12] = var14 < 1.0E-6F ? null : var13.div(var14);
         }

         class_243 var15 = fX.cameraPos().method_1020(var6.center);
         var6.radius = var15.method_1033() * 0.11;
         var6.screen = fX.project(var6.center.field_1352, var6.center.field_1351, var6.center.field_1350);
         return var6;
      } else {
         return null;
      }
   }

   Vector3f moveDir(fk f, int axis) {
      if (this.ed.worldSpace) {
         return unit(axis);
      } else {
         Vector3f var3 = f.posToWorld.transform(unit(axis));
         float var4 = var3.length();
         return var4 < 1.0E-9F ? null : var3.div(var4);
      }
   }

   public boolean dragging() {
      return this.dragKind != fl.NONE;
   }

   boolean startHandle(double mx, double my) {
      if (this.frame != null && this.frame.screen != null) {
         fl var5 = this.hoverKind;
         int var6 = this.hoverAxis;
         Vector3f var7 = null;
         if (var5 == fl.ARROW) {
            var7 = this.moveDir(this.frame, var6);
         }

         if (var5 == fl.SCALE_AXIS) {
            var7 = this.frame.boneAxes[var6];
         }

         if ((var5 == fl.ARROW || var5 == fl.FREE) && this.frame.worldToPos == null) {
            return false;
         } else {
            this.dragScreenDir = null;
            if (var7 != null) {
               double var8 = this.frame.radius * 1.1;
               float[] var10 = fX.project(
                  this.frame.center.field_1352 + var7.x * var8, this.frame.center.field_1351 + var7.y * var8, this.frame.center.field_1350 + var7.z * var8
               );
               if (var10 == null) {
                  return false;
               }

               float var11 = var10[0] - this.frame.screen[0];
               float var12 = var10[1] - this.frame.screen[1];
               if (var11 * var11 + var12 * var12 < 9.0F) {
                  return false;
               }

               this.dragScreenDir = new float[]{var11, var12, (float)var8};
               this.dragDir = new class_243(var7.x, var7.y, var7.z);
            }

            if (var5 == fl.FREE) {
               class_243 var13 = fX.cameraPos().method_1020(this.frame.center).method_1029();
               this.dragDir = var13;
               this.dragHit0 = fX.onPlane(mx, my, this.frame.center, var13);
               if (this.dragHit0 == null) {
                  return false;
               }
            }

            this.ed.pushUndo();
            this.ed.channel = var5 != fl.ARROW && var5 != fl.FREE ? sh.SCALE : sh.POSITION;
            this.dragKind = var5;
            this.dragAxis = var6;
            this.dragFrame = this.frame;
            this.dragStartX = mx;
            this.dragStartY = my;
            this.dragLabel = null;
            return true;
         }
      } else {
         return false;
      }
   }

   void buildArrows(fk f, List<float[]> segs, List<float[]> boxes, boolean scale) {
      float[] var5 = f.screen;

      for (int var6 = 0; var6 < 3; var6++) {
         Vector3f var7 = scale ? f.boneAxes[var6] : this.moveDir(f, var6);
         if (var7 != null) {
            double var8 = f.radius * 1.1;
            float[] var10 = fX.project(f.center.field_1352 + var7.x * var8, f.center.field_1351 + var7.y * var8, f.center.field_1350 + var7.z * var8);
            if (var10 != null) {
               this.arrows[var6] = new float[][]{var5, var10};
               fl var11 = scale ? fl.SCALE_AXIS : fl.ARROW;
               boolean var12 = this.dragKind == var11 && this.dragAxis == var6 || this.hoverKind == var11 && this.hoverAxis == var6;
               int var13 = var12 ? -8090 : axisColor(var6);
               segs.add(new float[]{var5[0], var5[1], var10[0], var10[1], var13, var12 ? 2.6F : 1.8F});
               if (scale) {
                  boxes.add(new float[]{var10[0], var10[1], var13, 3.0F});
               } else {
                  float var14 = var10[0] - var5[0];
                  float var15 = var10[1] - var5[1];
                  float var16 = (float)Math.sqrt(var14 * var14 + var15 * var15);
                  if (var16 > 4.0F) {
                     float var17 = var14 / var16;
                     float var18 = var15 / var16;
                     float var19 = 6.0F;
                     segs.add(
                        new float[]{
                           var10[0], var10[1], var10[0] - var17 * var19 - var18 * var19 * 0.6F, var10[1] - var18 * var19 + var17 * var19 * 0.6F, var13, 1.8F
                        }
                     );
                     segs.add(
                        new float[]{
                           var10[0], var10[1], var10[0] - var17 * var19 + var18 * var19 * 0.6F, var10[1] - var18 * var19 - var17 * var19 * 0.6F, var13, 1.8F
                        }
                     );
                  }
               }
            }
         }
      }

      fl var20 = scale ? fl.SCALE_ALL : fl.FREE;
      boolean var21 = this.dragKind == var20 || this.hoverKind == var20;
      boxes.add(new float[]{var5[0], var5[1], var21 ? -8090.0F : -2565920.0F, 4.0F});
   }

   void resize(double mx, double my) {
      fk var5 = this.dragFrame;
      float[] var6 = new float[]{var5.values[6], var5.values[7], var5.values[8]};
      float[] var7 = (float[])var6.clone();
      if (this.dragKind == fl.SCALE_ALL) {
         float var8 = (float)Math.exp((mx - this.dragStartX - (my - this.dragStartY)) / 80.0);

         for (int var9 = 0; var9 < 3; var9++) {
            var7[var9] = var6[var9] * var8;
         }
      } else {
         float var13 = this.dragScreenDir[0];
         float var15 = this.dragScreenDir[1];
         float var10 = (float)Math.max(0.02, 1.0 + ((mx - this.dragStartX) * var13 + (my - this.dragStartY) * var15) / (var13 * var13 + var15 * var15));
         var7[this.dragAxis] = var6[this.dragAxis] * var10;
         if (this.ed.keepVolume != class_437.method_25443()) {
            float var11 = (float)(1.0 / Math.sqrt(var10));

            for (int var12 = 0; var12 < 3; var12++) {
               if (var12 != this.dragAxis) {
                  var7[var12] = var6[var12] * var11;
               }
            }
         }
      }

      for (int var14 = 0; var14 < 3; var14++) {
         var7[var14] = class_3532.method_15363(Math.round(var7[var14] * 100.0F) / 100.0F, 0.01F, 8.0F);
      }

      eY.setKey(this.ed.actor(), this.ed.bone, sh.SCALE, this.ed.time, var7, this.ed.ease);
      this.ed.dirty = true;
      this.dragLabel = class_2561.method_43470(String.format(Locale.ROOT, "%.2f × %.2f × %.2f", var7[0], var7[1], var7[2]));
   }

   Set<String> shownBones(GirlEntity girl, fP s) {
      LinkedHashSet<java.lang.String> var3 = new LinkedHashSet();
      Set<java.lang.String> var4 = eG.headDetails(s.model);

      for (String var6 : allNames(s)) {
         if (this.ed.allBones || eG.isKnown(var6) || var4.contains(var6) || var6.equals(this.ed.bone)) {
            var3.add(var6);
         }
      }

      return var3;
   }

   static void lines(class_332 ctx, List<float[]> segs) {
      if (!segs.isEmpty()) {
         Matrix4f var2 = ctx.method_51448().method_23760().method_23761();
         RenderSystem.setShader(class_757::method_34540);
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableCull();
         class_287 var3 = class_289.method_1348().method_1349();
         var3.method_1328(class_5596.field_27382, class_290.field_1576);

         for (float[] var5 : segs) {
            float var6 = var5[2] - var5[0];
            float var7 = var5[3] - var5[1];
            float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
            if (!(var8 < 0.001F)) {
               float var9 = var5[5] / 2.0F;
               float var10 = -var7 / var8 * var9;
               float var11 = var6 / var8 * var9;
               int var12 = (int)var5[4];
               int var13 = var12 >>> 24;
               int var14 = var12 >> 16 & 0xFF;
               int var15 = var12 >> 8 & 0xFF;
               int var16 = var12 & 0xFF;
               var3.method_22918(var2, var5[0] + var10, var5[1] + var11, 0.0F).method_1336(var14, var15, var16, var13).method_1344();
               var3.method_22918(var2, var5[2] + var10, var5[3] + var11, 0.0F).method_1336(var14, var15, var16, var13).method_1344();
               var3.method_22918(var2, var5[2] - var10, var5[3] - var11, 0.0F).method_1336(var14, var15, var16, var13).method_1344();
               var3.method_22918(var2, var5[0] - var10, var5[1] - var11, 0.0F).method_1336(var14, var15, var16, var13).method_1344();
            }
         }

         class_286.method_43433(var3.method_1326());
         RenderSystem.enableCull();
         RenderSystem.disableBlend();
      }
   }

   float snap(float v) {
      return this.ed.snap > 0.0F ? Math.round(v / this.ed.snap) * this.ed.snap : Math.round(v * 10.0F) / 10.0F;
   }
}
