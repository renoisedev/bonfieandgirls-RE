package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1664;
import net.minecraft.class_2960;
import ru.bonfiemod.client.render.LapPlayerRig;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.model.GeoModel;

final class et extends GeoModel<ew> {
   public class_2960 getTextureResource(ew s) {
      return s.player.method_3117();
   }

   private static void comboPose(eu c, int kind, double u) {
      double var4 = 0.5 + 0.5 * Math.cos((Math.PI * 2) * u);
      switch (kind) {
         case 0:
            float var11 = ex.smooth((float)((u - 0.4) / 2.0));
            float var7 = ex.smooth((float)(u / 0.6));
            float var13 = ex.smooth((float)((u - 2.4) / 0.5));
            c.spin = 360.0F * var11;
            c.rArm[2] = 70.0F * var7 + 40.0F * var13;
            c.lArm[2] = -70.0F * var7 - 40.0F * var13;
            c.rArm[0] = -110.0F * var13;
            c.lArm[0] = -110.0F * var13;
            c.rElbow = -10.0F;
            c.lElbow = -10.0F;
            c.rKnee = c.lKnee = (float)(30.0F * (1.0F - var7) + 14.0 * var4);
            c.rThigh[0] = c.lThigh[0] = -c.rKnee / 2.0F;
            c.head[0] = -10.0F * var13;
            break;
         case 1:
            double var10 = (Math.PI * 2) * u;
            float var12 = (float)Math.max(0.0, Math.sin(var10));
            float var9 = (float)Math.max(0.0, -Math.sin(var10));
            c.rThigh[0] = -50.0F * var12;
            c.lThigh[0] = -50.0F * var9;
            c.rKnee = 70.0F * var12 + 10.0F;
            c.lKnee = 70.0F * var9 + 10.0F;
            c.rArm[0] = (float)(-40.0 * Math.sin(var10));
            c.lArm[0] = (float)(40.0 * Math.sin(var10));
            c.rElbow = c.lElbow = -80.0F;
            c.torso[0] = 10.0F;
            c.hop = 0.8F * (var12 + var9);
            break;
         default:
            double var6 = Math.sin((Math.PI * 2) * (u - 0.25) / 2.0);
            float var8 = u > 2.6 && u < 3.3 ? (float)Math.sin(Math.PI * (u - 2.6) / 0.7) : 0.0F;
            c.rArm[2] = (float)(80.0 + 20.0 * var6);
            c.lArm[2] = (float)(-80.0 + 20.0 * var6);
            c.rElbow = (float)(-40.0 * Math.max(0.0, var6));
            c.lElbow = (float)(-40.0 * Math.max(0.0, -var6));
            c.torso[2] = (float)(10.0 * var6);
            c.head[2] = (float)(-8.0 * var6);
            c.rKnee = c.lKnee = (float)(16.0 * var4) + 50.0F * var8;
            c.rThigh[0] = c.lThigh[0] = -c.rKnee / 2.0F;
            c.rArm[0] = c.rArm[0] - 120.0F * var8;
            c.lArm[0] = c.lArm[0] - 120.0F * var8;
            c.hop = 4.5F * var8;
      }
   }

   private et() {
   }

   public class_2960 getAnimationResource(ew s) {
      return new class_2960("bonfie", "animations/pattycake_player.animation.json");
   }

   private static void finalPose(eu f, rW song) {
      switch (song) {
         case BLUE:
            f.rArm[0] = -165.0F;
            f.rArm[2] = 28.0F;
            f.rElbow = -4.0F;
            hip(f, false);
            f.rThigh[0] = -10.0F;
            f.rThigh[2] = -7.0F;
            f.rKnee = 20.0F;
            f.lKnee = 4.0F;
            f.torso[2] = -6.0F;
            f.shift = -0.6F;
            f.head[0] = -14.0F;
            f.head[1] = -10.0F;
            break;
         case MONEY_ON_THE_DASH:
            f.rArm[0] = -72.0F;
            f.rArm[2] = -22.0F;
            f.rElbow = -112.0F;
            f.lArm[0] = -66.0F;
            f.lArm[2] = 22.0F;
            f.lElbow = -106.0F;
            f.rThigh[2] = 10.0F;
            f.lThigh[2] = -10.0F;
            f.rKnee = f.lKnee = 6.0F;
            f.torso[0] = -8.0F;
            f.torso[1] = 12.0F;
            f.head[0] = -12.0F;
            f.head[1] = -16.0F;
            break;
         case ON_THE_FLOOR:
            hip(f, true);
            f.lArm[0] = -150.0F;
            f.lArm[2] = -26.0F;
            f.lElbow = -46.0F;
            f.lThigh[0] = -12.0F;
            f.lKnee = 24.0F;
            f.rKnee = 3.0F;
            f.shift = 1.1F;
            f.torso[2] = 8.0F;
            f.spin = 18.0F;
            f.head[1] = -26.0F;
            f.head[2] = 8.0F;
            break;
         case ROCK_MY_BODY:
            f.rArm[0] = -172.0F;
            f.rArm[2] = 8.0F;
            f.rElbow = 0.0F;
            hip(f, false);
            f.rThigh[0] = f.lThigh[0] = -9.0F;
            f.rThigh[2] = 16.0F;
            f.lThigh[2] = -16.0F;
            f.rKnee = f.lKnee = 18.0F;
            f.head[0] = -16.0F;
            break;
         case BAD_BOY:
            f.rArm[0] = -160.0F;
            f.rArm[2] = 22.0F;
            f.rElbow = -28.0F;
            f.lArm[0] = -58.0F;
            f.lArm[2] = -14.0F;
            f.lElbow = -22.0F;
            f.rThigh[0] = f.lThigh[0] = -15.0F;
            f.rThigh[2] = 20.0F;
            f.lThigh[2] = -20.0F;
            f.rKnee = f.lKnee = 30.0F;
            f.torso[0] = -12.0F;
            f.head[0] = -22.0F;
            break;
         case ANGEL_OF_DARKNESS:
            f.rThigh[0] = -82.0F;
            f.rKnee = 86.0F;
            f.lThigh[0] = 10.0F;
            f.lKnee = 100.0F;
            f.rArm[0] = 26.0F;
            f.rArm[2] = 74.0F;
            f.rElbow = -24.0F;
            f.lArm[0] = 26.0F;
            f.lArm[2] = -74.0F;
            f.lElbow = -24.0F;
            f.torso[0] = 20.0F;
            f.head[0] = 24.0F;
            break;
         case WITHOUT_STOPPING:
            f.rArm[0] = -138.0F;
            f.rArm[2] = 18.0F;
            f.rElbow = -18.0F;
            f.lArm[0] = -60.0F;
            f.lArm[2] = -30.0F;
            f.lElbow = -22.0F;
            f.rThigh[0] = -10.0F;
            f.rKnee = 20.0F;
            f.lKnee = 5.0F;
            f.head[0] = -7.0F;
            break;
         case QUEEN_OF_THE_DANCE_FLOOR:
            f.rArm[0] = -150.0F;
            f.rArm[2] = 28.0F;
            f.rElbow = -35.0F;
            f.lArm[0] = -40.0F;
            f.lArm[2] = -65.0F;
            f.lElbow = -10.0F;
            f.rThigh[2] = 8.0F;
            f.lThigh[2] = -8.0F;
            f.rKnee = f.lKnee = 5.0F;
            f.head[0] = -6.0F;
            break;
         case TANGO:
            f.rArm[0] = -66.0F;
            f.rArm[2] = 48.0F;
            f.rElbow = -42.0F;
            f.lArm[0] = -72.0F;
            f.lArm[2] = -30.0F;
            f.lElbow = -18.0F;
            f.lThigh[0] = -12.0F;
            f.lKnee = 18.0F;
            f.rKnee = 4.0F;
            f.spin = 12.0F;
            f.head[1] = -12.0F;
            break;
         case SCARLET_LOVE:
            f.rArm[0] = -35.0F;
            f.rArm[2] = 65.0F;
            f.rElbow = -10.0F;
            f.lArm[0] = -145.0F;
            f.lArm[2] = -35.0F;
            f.lElbow = -30.0F;
            f.lThigh[0] = -8.0F;
            f.lKnee = 12.0F;
            f.rKnee = 4.0F;
            f.head[0] = -5.0F;
            f.head[2] = -3.0F;
            break;
         case QUEEN_OF_THE_NIGHT:
            f.rArm[0] = -145.0F;
            f.rArm[2] = 30.0F;
            f.rElbow = -30.0F;
            f.lArm[0] = -70.0F;
            f.lArm[2] = -45.0F;
            f.lElbow = -40.0F;
            f.rThigh[0] = -8.0F;
            f.rKnee = 14.0F;
            f.lKnee = 5.0F;
            f.spin = -8.0F;
            f.head[1] = -8.0F;
            break;
         case DRUNK_BAR:
            f.rArm[0] = -38.0F;
            f.rArm[2] = 65.0F;
            f.rElbow = -12.0F;
            f.lArm[0] = -65.0F;
            f.lArm[2] = -32.0F;
            f.lElbow = -24.0F;
            f.lThigh[0] = -10.0F;
            f.lKnee = 20.0F;
            f.rKnee = 6.0F;
            f.head[0] = -5.0F;
            f.head[1] = 8.0F;
            break;
         default:
            f.rArm[0] = -150.0F;
            f.rArm[2] = 52.0F;
            f.rElbow = -122.0F;
            f.lArm[0] = -150.0F;
            f.lArm[2] = -52.0F;
            f.lElbow = -122.0F;
            f.rThigh[0] = -8.0F;
            f.rThigh[2] = -8.0F;
            f.rKnee = 24.0F;
            f.shift = -1.0F;
            f.torso[2] = -7.0F;
            f.head[1] = 12.0F;
            f.head[2] = -10.0F;
      }
   }

   private static void hip(eu f, boolean right) {
      if (right) {
         f.rArm[0] = 12.0F;
         f.rArm[2] = 40.0F;
         f.rElbow = -88.0F;
      } else {
         f.lArm[0] = 12.0F;
         f.lArm[2] = -40.0F;
         f.lElbow = -88.0F;
      }
   }

   public void setCustomAnimations(ew s, long instanceId, AnimationState<ew> state) {
      LapPlayerRig.showWholeBody(this);

      for (class_1664 var8 : class_1664.values()) {
         String var9 = switch (var8) {
            case field_7563 -> "head2_overlay";
            case field_7564 -> "torso_overlay";
            case field_7570 -> "right_arm_overlay";
            case field_7568 -> "left_arm_overlay";
            case field_7565 -> "right_leg_overlay";
            case field_7566 -> "left_leg_overlay";
            default -> null;
         };
         if (var9 != null) {
            this.bone(var9).setHidden(!s.player.method_7348(var8));
         }
      }

      this.bone("group3_overlay").setHidden(!s.player.method_7348(class_1664.field_7570));
      this.bone("group4_overlay").setHidden(!s.player.method_7348(class_1664.field_7568));
      this.bone("group2_overlay").setHidden(!s.player.method_7348(class_1664.field_7565));
      this.bone("group_overlay").setHidden(!s.player.method_7348(class_1664.field_7566));
      this.pose();
   }

   public class_2960 getModelResource(ew s) {
      return new class_2960(
         "bonfie",
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/lap_player",".geo.json">(
            "slim".equals(s.player.method_3121()) ? "_slim" : ""
         )
      );
   }

   private static void sideStep(eu p, float w, int side) {
      if (!(w <= 0.0F)) {
         float[] var3 = side < 0 ? p.lThigh : p.rThigh;
         float[] var4 = side < 0 ? p.lArm : p.rArm;
         var3[2] += 24 * side * w;
         if (side < 0) {
            p.lKnee += 14.0F * w;
            p.lElbow += 30.0F * w;
         } else {
            p.rKnee += 14.0F * w;
            p.rElbow += 30.0F * w;
         }

         var4[2] += 70 * side * w;
         p.torso[2] = p.torso[2] + 6 * side * w;
         p.shift += 1.2F * side * w;
         p.head[1] = p.head[1] - 10 * side * w;
      }
   }

   private static void heelTap(eu p, float w, int side) {
      if (!(w <= 0.0F)) {
         float[] var3 = side < 0 ? p.lThigh : p.rThigh;
         float[] var4 = side < 0 ? p.lArm : p.rArm;
         float[] var5 = side < 0 ? p.rArm : p.lArm;
         var3[0] -= 32.0F * w;
         var3[2] += 12 * side * w;
         if (side < 0) {
            p.lKnee -= 14.0F * w;
            p.rKnee += 18.0F * w;
            p.lElbow -= 30.0F * w;
         } else {
            p.rKnee -= 14.0F * w;
            p.lKnee += 18.0F * w;
            p.rElbow -= 30.0F * w;
         }

         var4[0] -= 80.0F * w;
         var4[2] -= 20 * side * w;
         var5[0] += 25.0F * w;
         p.torso[1] = p.torso[1] + 18 * side * w;
         p.torso[0] = p.torso[0] - 4.0F * w;
         p.head[1] = p.head[1] - 6 * side * w;
      }
   }

   private static void set(CoreGeoBone bone, float x, float y, float z) {
      if (bone != null) {
         BoneSnapshot var4 = bone.getInitialSnapshot();
         bone.setRotX(var4.getRotX() - (float)Math.toRadians(x));
         bone.setRotY(var4.getRotY() - (float)Math.toRadians(y));
         bone.setRotZ(var4.getRotZ() + (float)Math.toRadians(z));
      }
   }

   private CoreGeoBone bone(String name) {
      return this.getAnimationProcessor().getBone(name);
   }

   private void apply(eu p, float jump) {
      p.rKnee = Math.max(0.0F, p.rKnee);
      p.lKnee = Math.max(0.0F, p.lKnee);
      float var3 = Math.max(ex.legHeight(p.rThigh[0], p.rKnee, p.rThigh[2]), ex.legHeight(p.lThigh[0], p.lKnee, p.lThigh[2]));
      float var4 = p.hop - (12.0F - var3) * (jump > 0.0F ? 1.0F - jump : 1.0F);
      CoreGeoBone var5 = this.bone("body2");
      var5.setPosY(var4);
      var5.setPosX(p.shift);
      set(var5, 0.0F, p.spin, 0.0F);
      set(this.bone("torso"), p.torso[0], p.torso[1], p.torso[2]);
      set(this.bone("head2"), p.head[0], p.head[1], p.head[2]);
      set(this.bone("right_leg"), p.rThigh[0], p.rThigh[1], p.rThigh[2]);
      set(this.bone("left_leg"), p.lThigh[0], p.lThigh[1], p.lThigh[2]);
      set(this.bone("group2"), p.rKnee, 0.0F, 0.0F);
      set(this.bone("group"), p.lKnee, 0.0F, 0.0F);
      set(this.bone("right_arm"), p.rArm[0], p.rArm[1], p.rArm[2]);
      set(this.bone("left_arm"), p.lArm[0], p.lArm[1], p.lArm[2]);
      set(this.bone("group3"), p.rElbow, 0.0F, 0.0F);
      set(this.bone("group4"), p.lElbow, 0.0F, 0.0F);
   }

   private void pose() {
      rW var1 = ei.song();
      double var2 = ei.songMsPrecise();
      double var4 = var1.beatAt(var2);
      float var6 = var2 < var1.startMs - 2350 ? 0.45F : 1.0F;
      float var7 = var2 > var1.endMs ? ex.arrive((float)((var2 - var1.endMs) / (1.5 * var1.beatMs))) : 0.0F;
      var6 *= 1.0F - var7;
      float var8 = (float)(0.5 + 0.5 * Math.cos((Math.PI * 2) * var4)) * var6;
      float var9 = (float)Math.sin(Math.PI * var4) * var6;
      eu var10 = new eu();
      var10.rThigh[0] = var10.lThigh[0] = -14.0F * var8;
      var10.rKnee = var10.lKnee = 26.0F * var8;
      var10.rArm[0] = 12.0F * var9 - 8.0F;
      var10.rArm[2] = 6.0F;
      var10.lArm[0] = -12.0F * var9 - 8.0F;
      var10.lArm[2] = -6.0F;
      var10.rElbow = var10.lElbow = -50.0F - 10.0F * var8;
      var10.torso[0] = 6.0F * var8;
      var10.torso[1] = 9.0F * var9;
      var10.head[0] = 5.0F * var8;
      var10.head[1] = -5.0F * var9;
      float var11 = ei.playerComboWeight(var2);
      if (var11 > 0.0F) {
         eu var12 = new eu();
         comboPose(var12, ei.playerComboKind(), var1.beatAt(var2) - var1.beatAt(ei.playerComboStartMs()));
         var10.mix(var12, var11);
      }

      float var24 = (1.0F - var11) * (1.0F - var7);
      float var13 = ex.envelope(var2 - ei.pressedAt(0)) * var24;
      float var14 = ex.envelope(var2 - ei.pressedAt(1)) * var24;
      float var15 = ex.envelope(var2 - ei.pressedAt(2)) * var24;
      float var16 = ex.envelope(var2 - ei.pressedAt(3)) * var24;
      int var17 = -1;
      int var18 = -1;

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = ei.pressedAt(var19);
         if (var2 - var20 < 380.0) {
            if (var17 < 0 || var20 > ei.pressedAt(var17)) {
               var18 = var17;
               var17 = var19;
            } else if (var18 < 0 || var20 > ei.pressedAt(var18)) {
               var18 = var19;
            }
         }
      }

      float var25 = 0.0F;
      boolean var26 = false;
      if (var17 >= 0 && var18 >= 0 && Math.abs(ei.pressedAt(var17) - ei.pressedAt(var18)) < 70) {
         double var21 = var2 - Math.max(ei.pressedAt(var17), ei.pressedAt(var18));
         var25 = !(var21 < 0.0) && !(var21 > 340.0) ? (float)Math.sin(Math.PI * var21 / 340.0) * var24 : 0.0F;
         var26 = ei.pressVariant(var17) == 1;
         var14 = 0.0F;
         var15 = 0.0F;
         var16 = 0.0F;
         var13 = 0.0F;
      }

      if (ei.pressVariant(0) == 0) {
         sideStep(var10, var13, -1);
      } else {
         heelTap(var10, var13, -1);
      }

      if (ei.pressVariant(3) == 0) {
         sideStep(var10, var16, 1);
      } else {
         heelTap(var10, var16, 1);
      }

      if (ei.pressVariant(2) == 0) {
         var10.rArm[0] = var10.rArm[0] - 150.0F * var15;
         var10.lArm[0] = var10.lArm[0] - 150.0F * var15;
         var10.rArm[2] = var10.rArm[2] + 10.0F * var15;
         var10.lArm[2] = var10.lArm[2] - 10.0F * var15;
         var10.rElbow += 40.0F * var15;
         var10.lElbow += 40.0F * var15;
         var10.head[0] = var10.head[0] - 12.0F * var15;
         var10.hop += 0.6F * var15;
      } else {
         var10.rArm[0] = var10.rArm[0] - 160.0F * var15;
         var10.rArm[2] = var10.rArm[2] + 30.0F * var15;
         var10.rElbow += 45.0F * var15;
         var10.lArm[0] = var10.lArm[0] + 10.0F * var15;
         var10.lArm[2] = var10.lArm[2] - 40.0F * var15;
         var10.lElbow -= 40.0F * var15;
         var10.torso[2] = var10.torso[2] - 8.0F * var15;
         var10.shift -= 0.9F * var15;
         var10.head[0] = var10.head[0] - 10.0F * var15;
         var10.head[1] = var10.head[1] - 12.0F * var15;
         var10.lKnee += 18.0F * var15;
         var10.lThigh[0] = var10.lThigh[0] - 8.0F * var15;
      }

      if (ei.pressVariant(1) == 0) {
         var10.rThigh[0] = var10.rThigh[0] - 45.0F * var14;
         var10.lThigh[0] = var10.lThigh[0] - 45.0F * var14;
         var10.rKnee += 75.0F * var14;
         var10.lKnee += 75.0F * var14;
         var10.torso[0] = var10.torso[0] + 18.0F * var14;
         var10.rArm[0] = var10.rArm[0] - 55.0F * var14;
         var10.lArm[0] = var10.lArm[0] - 55.0F * var14;
         var10.head[0] = var10.head[0] - 10.0F * var14;
      } else {
         var10.rThigh[0] = var10.rThigh[0] - 38.0F * var14;
         var10.lThigh[0] = var10.lThigh[0] - 38.0F * var14;
         var10.rThigh[2] = var10.rThigh[2] + 16.0F * var14;
         var10.lThigh[2] = var10.lThigh[2] - 16.0F * var14;
         var10.rKnee += 64.0F * var14;
         var10.lKnee += 64.0F * var14;
         var10.torso[0] = var10.torso[0] + 30.0F * var14;
         var10.rArm[0] = var10.rArm[0] - 20.0F * var14;
         var10.lArm[0] = var10.lArm[0] - 20.0F * var14;
         var10.rArm[2] = var10.rArm[2] - 8.0F * var14;
         var10.lArm[2] = var10.lArm[2] + 8.0F * var14;
         var10.rElbow += 40.0F * var14;
         var10.lElbow += 40.0F * var14;
         var10.head[0] = var10.head[0] + 6.0F * var14;
      }

      if (!var26) {
         var10.rThigh[0] = var10.rThigh[0] - 30.0F * var25;
         var10.lThigh[0] = var10.lThigh[0] - 30.0F * var25;
         var10.rKnee += 55.0F * var25;
         var10.lKnee += 55.0F * var25;
         var10.rArm[0] = var10.rArm[0] - 110.0F * var25;
         var10.lArm[0] = var10.lArm[0] - 110.0F * var25;
         var10.rArm[2] = var10.rArm[2] + 40.0F * var25;
         var10.lArm[2] = var10.lArm[2] - 40.0F * var25;
      } else {
         var10.rThigh[2] = var10.rThigh[2] + 26.0F * var25;
         var10.lThigh[2] = var10.lThigh[2] - 26.0F * var25;
         var10.rKnee += 6.0F * var25;
         var10.lKnee += 6.0F * var25;
         var10.rArm[2] = var10.rArm[2] + 120.0F * var25;
         var10.lArm[2] = var10.lArm[2] - 120.0F * var25;
         var10.rElbow += 45.0F * var25;
         var10.lElbow += 45.0F * var25;
         var10.head[0] = var10.head[0] - 12.0F * var25;
      }

      var10.hop += 4.5F * var25;
      if (var7 > 0.0F) {
         eu var27 = new eu();
         finalPose(var27, var1);
         var10.mix(var27, var7);
      }

      this.apply(var10, var25);
   }
}
