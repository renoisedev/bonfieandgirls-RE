package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Matrix4d;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

final class nk {
   final Map<String, nl> source = new HashMap<>();
   nj errors;
   final Map<String, nl> visible = new HashMap<>();
   int revision;
   final List<nl> all = new ArrayList<>();

   Vector3d point(nl node, Vector3d offset, boolean scaled) {
      Vector3d var4 = node.matrix(this.revision).transformPosition(new Vector3d(offset));
      return scaled ? var4.mul(0.92F) : var4;
   }

   double solve(nl upper, nl lower, nl end, Vector3d tip, Vector3d target, Vector3d targetTip) {
      nl[] var7 = new nl[]{upper, lower};
      double[] var8 = new double[6];

      for (int var9 = 0; var9 < 6; var9++) {
         var8[var9] = var7[var9 / 3].angle[var9 % 3];
      }

      double var21 = 0.001;

      for (int var11 = 0; var11 < 12; var11++) {
         double[] var12 = this.residual(end, tip, target, targetTip);
         if (nm.norm(var12) < 0.025) {
            break;
         }

         double[][] var13 = new double[6][6];

         for (int var14 = 0; var14 < 6; var14++) {
            nl var15 = var7[var14 / 3];
            var15.angle[var14 % 3] = var15.angle[var14 % 3] + 0.001;
            double[] var16 = this.residual(end, tip, target, targetTip);
            var15.angle[var14 % 3] = var15.angle[var14 % 3] - 0.001;

            for (int var17 = 0; var17 < 6; var17++) {
               var13[var17][var14] = (var16[var17] - var12[var17]) / 0.001;
            }
         }

         double[][] var23 = new double[6][7];

         for (int var24 = 0; var24 < 6; var24++) {
            for (int var26 = 0; var26 < 6; var26++) {
               for (int var29 = 0; var29 < 6; var29++) {
                  var23[var24][var26] = var23[var24][var26] + var13[var29][var24] * var13[var29][var26];
               }

               if (var24 == var26) {
                  var23[var24][var26] = var23[var24][var26] + 0.035;
               }
            }

            for (int var27 = 0; var27 < 6; var27++) {
               var23[var24][6] = var23[var24][6] - var13[var27][var24] * var12[var27];
            }

            var23[var24][6] = var23[var24][6] - 0.002 * (var7[var24 / 3].angle[var24 % 3] - var8[var24]);
         }

         double[] var25 = nm.linear(var23);
         if (var25 == null) {
            break;
         }

         for (int var28 = 0; var28 < 6; var28++) {
            double var30 = var28 < 3 ? 0.9 : 1.3;
            double var19 = var7[var28 / 3].angle[var28 % 3] + nm.clamp(var25[var28], -0.22, 0.22);
            var7[var28 / 3].angle[var28 % 3] = nm.clamp(var19, var8[var28] - var30, var8[var28] + var30);
         }
      }

      double[] var22 = this.residual(end, tip, target, targetTip);
      return Math.max(
         Math.sqrt(var22[0] * var22[0] + var22[1] * var22[1] + var22[2] * var22[2]),
         Math.sqrt(var22[3] * var22[3] + var22[4] * var22[4] + var22[5] * var22[5]) / 0.7
      );
   }

   void apply() {
      for (nl var2 : this.source.values()) {
         var2.read();
      }

      for (Entry var15 : this.visible.entrySet()) {
         ((nl)var15.getValue()).copy(this.source.get(var15.getKey()));
      }

      this.visible.get("ALL").position.set(this.source.get("ALL").position).div(0.92F);
      this.revision++;
      Vector3d var14 = this.shoulders(this.source, false);
      Vector3d var16 = this.shoulders(this.visible, true);
      nl var3 = this.visible.get("Guitar");
      nl var4 = this.visible.get("ALL");
      Vector3d var5 = this.origin(this.source, "Guitar", false).sub(var14).mul(0.92F).add(var16);
      Vector3d var6 = var5.sub(this.origin(this.visible, "Guitar", true)).div(0.92F);
      new Matrix4d(var4.matrix(this.revision)).invert().transformDirection(var6);
      var3.position.add(var6);
      this.revision++;
      double var7 = 0.0;
      double var9 = 0.0;
      var7 = Math.max(var7, this.arm("RightArm", "bone4", "bone5", -3.0, var14, var16));
      var7 = Math.max(var7, this.arm("LeftArm", "bone18", "bone19", 3.0, var14, var16));
      var9 = Math.max(var9, this.leg("RightLeg", "r_lowerleg3", "bone3"));
      var9 = Math.max(var9, this.leg("LeftLeg", "r_lowerleg2", "bone2"));

      for (nl var12 : this.visible.values()) {
         var12.write();
      }

      this.errors = new nj(var7, var9);
   }

   double leg(String upper, String lower, String end) {
      Vector3d var4 = new Vector3d(0.0, 0.0, -3.0);
      return this.solve(
         this.visible.get(upper),
         this.visible.get(lower),
         this.visible.get(end),
         var4,
         this.origin(this.source, end, false),
         this.point(this.source.get(end), var4, false)
      );
   }

   Vector3d origin(Map<String, nl> rig, String name, boolean scaled) {
      return this.point((nl)rig.get(name), new Vector3d(), scaled);
   }

   nk(BakedGeoModel model) {
      this.errors = new nj(0.0, 0.0);

      for (GeoBone var3 : model.topLevelBones()) {
         this.collect(var3, null);
      }

      if (!this.source.containsKey("Guitar") || !this.visible.containsKey("Body2") || !this.visible.containsKey("Guitar")) {
         throw new IllegalStateException("Новая гитарная сцена не содержит раздельные исходный и видимый риги");
      }
   }

   void collect(GeoBone bone, nl parent) {
      nl var3 = new nl(bone);
      var3.parent = parent;
      this.all.add(var3);
      if (bone.getName().startsWith("overhaul_")) {
         this.visible.put(bone.getName().substring("overhaul_".length()), var3);
      } else {
         this.source.put(bone.getName(), var3);
      }

      for (GeoBone var5 : bone.getChildBones()) {
         this.collect(var5, var3);
      }
   }

   double[] residual(nl end, Vector3d tip, Vector3d target, Vector3d targetTip) {
      this.revision++;
      Vector3d var5 = this.point(end, new Vector3d(), true).sub(target);
      Vector3d var6 = this.point(end, tip, true).sub(targetTip);
      return new double[]{var5.x, var5.y, var5.z, var6.x * 0.7, var6.y * 0.7, var6.z * 0.7};
   }

   Vector3d shoulders(Map<String, nl> rig, boolean scaled) {
      return this.origin(rig, "RightArm", scaled).add(this.origin(rig, "LeftArm", scaled)).mul(0.5);
   }

   double arm(String upper, String lower, String end, double palm, Vector3d oldCenter, Vector3d newCenter) {
      Vector3d var8 = new Vector3d(palm, 0.0, 0.0);
      Vector3d var9 = this.origin(this.source, end, false).sub(oldCenter).mul(0.92F).add(newCenter);
      Vector3d var10 = this.point(this.source.get(end), var8, false).sub(oldCenter).mul(0.92F).add(newCenter);
      return this.solve(this.visible.get(upper), this.visible.get(lower), this.visible.get(end), var8, var9, var10);
   }
}
