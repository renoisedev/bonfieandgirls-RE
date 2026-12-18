package ru.bonfiemod.obf;

import com.google.gson.JsonObject;
import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1664;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import ru.bonfiemod.client.render.LapPlayerRig;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.model.GeoModel;

final class or extends GeoModel<ot> {
   public class_2960 getModelResource(ot s) {
      return new class_2960(
         "bonfie",
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/lap_player",".geo.json">(
            "slim".equals(s.player.method_3121()) ? "_slim" : ""
         )
      );
   }

   private void head(ot s) {
      float var2 = class_3532.method_15393(s.girl.getPattyYaw() + 180.0F);
      float var3 = class_3532.method_15363(class_3532.method_15393(s.player.method_5705(s.delta) - var2), -70.0F, 70.0F);
      float var4 = class_3532.method_15363(s.player.method_5695(s.delta), -60.0F, 50.0F);
      set(this.getAnimationProcessor().getBone("head2"), var4, -var3, 0.0F);
   }

   private static void set(CoreGeoBone bone, float x, float y, float z) {
      if (bone != null) {
         BoneSnapshot var4 = bone.getInitialSnapshot();
         bone.setRotX(var4.getRotX() - (float)Math.toRadians(x));
         bone.setRotY(var4.getRotY() - (float)Math.toRadians(y));
         bone.setRotZ(var4.getRotZ() + (float)Math.toRadians(z));
      }
   }

   private or() {
   }

   public void setCustomAnimations(ot s, long instanceId, AnimationState<ot> state) {
      class_310 var5 = class_310.method_1551();
      boolean var6 = s.player == var5.field_1724 && var5.field_1690.method_31044().method_31034();
      LapPlayerRig.showWholeBody(this);
      this.getAnimationProcessor().getBone("head2").setHidden(var6);

      for (String var10 : new String[]{"torso", "torso_overlay", "right_leg", "left_leg"}) {
         CoreGeoBone var11 = this.getAnimationProcessor().getBone(var10);
         if (var11 != null) {
            var11.setHidden(var6);
            var11.setChildrenHidden(var6 && !var10.equals("torso"));
         }
      }

      for (class_1664 var25 : class_1664.values()) {
         String var28 = switch (var25) {
            case field_7563 -> "head2_overlay";
            case field_7564 -> "torso_overlay";
            case field_7570 -> "right_arm_overlay";
            case field_7568 -> "left_arm_overlay";
            case field_7565 -> "right_leg_overlay";
            case field_7566 -> "left_leg_overlay";
            default -> null;
         };
         if (var28 != null) {
            this.getAnimationProcessor().getBone(var28).setHidden(!s.player.method_7348(var25) || var25 == class_1664.field_7563 && var6);
         }
      }

      this.getAnimationProcessor().getBone("group3_overlay").setHidden(!s.player.method_7348(class_1664.field_7570));
      this.getAnimationProcessor().getBone("group4_overlay").setHidden(!s.player.method_7348(class_1664.field_7568));
      this.getAnimationProcessor().getBone("group2_overlay").setHidden(!s.player.method_7348(class_1664.field_7565));
      this.getAnimationProcessor().getBone("group_overlay").setHidden(!s.player.method_7348(class_1664.field_7566));
      if (var6) {
         for (String var26 : new String[]{"torso_overlay", "right_leg_overlay", "left_leg_overlay", "group2_overlay", "group_overlay"}) {
            this.getAnimationProcessor().getBone(var26).setHidden(true);
         }
      }

      float var16 = ok.ms(s.girl, s.delta);
      if (Fb.game(s.girl) == 1) {
         String var20 = zn.minigame(s.girl.girlAssetId(), s.girl.rigId());
         float[] var24 = ny.rig(var20, nw.level(), var16, Fb.phase(s.girl) == 3);
         arm(this.getAnimationProcessor().getBone("right_arm"), this.getAnimationProcessor().getBone("group3"), var24);
         arm(this.getAnimationProcessor().getBone("left_arm"), this.getAnimationProcessor().getBone("group4"), new float[4]);
         this.head(s);
      } else {
         String var19 = zn.minigame(s.girl.girlAssetId(), s.girl.rigId());
         JsonObject var23 = op.of(var19);
         List var27 = ok.beats();
         int var29 = Fi.level(ok.level()).countMs();
         float[] var12 = op.rigArm(var23, "right", var27, ok.pressesRight(), var29, var16);
         float[] var13 = op.rigArm(var23, "left", var27, ok.pressesLeft(), var29, var16);
         if (Fb.phase(s.girl) == 3) {
            var12 = op.vec(var23, "rig", "ready_right");
            var13 = op.vec(var23, "rig", "ready_left");
         }

         arm(this.getAnimationProcessor().getBone("right_arm"), this.getAnimationProcessor().getBone("group3"), var12);
         arm(this.getAnimationProcessor().getBone("left_arm"), this.getAnimationProcessor().getBone("group4"), var13);
         this.head(s);
      }
   }

   private static void arm(CoreGeoBone shoulder, CoreGeoBone fore, float[] v) {
      set(shoulder, v[0], v[1], v[2]);
      set(fore, v[3], 0.0F, 0.0F);
   }

   public class_2960 getAnimationResource(ot s) {
      return new class_2960("bonfie", "animations/pattycake_player.animation.json");
   }

   public class_2960 getTextureResource(ot s) {
      return s.player.method_3117();
   }
}
