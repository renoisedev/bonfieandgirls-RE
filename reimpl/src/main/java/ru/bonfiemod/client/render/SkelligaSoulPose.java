package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

public final class SkelligaSoulPose implements AutoCloseable {
   public static final String RIGHT = "skelliga_Ghost_on_right_breast_anim";
   public static final String LEFT = "skelliga_ghost_on_left_breast_anim";
   final GeoBone bone;
   final float x;
   final float y;
   final float z;
   final float scaleY;
   final float roll;
   final float alpha;

   public static boolean isSoul(GirlEntity girl, GeoBone bone) {
      return "skelliga".equals(girl.girlAssetId()) && isSoul(bone);
   }

   public static boolean isSoul(GeoBone bone) {
      return "skelliga_Ghost_on_right_breast_anim".equals(bone.getName()) || "skelliga_ghost_on_left_breast_anim".equals(bone.getName());
   }

   public static SkelligaSoulPose.Menu forMenu(BakedGeoModel model, float time) {
      return new SkelligaSoulPose.Menu(model, time);
   }

   public SkelligaSoulPose(GirlEntity girl, GeoBone bone, float partialTick) {
      this(bone, girl.field_6012 + partialTick, !girl.isPoweredOff() && !girl.isAwaitingBoot() && !girl.isDlcDormant(), girl.method_5968() != null);
   }

   SkelligaSoulPose(GeoBone bone, float time, boolean awake, boolean combat) {
      this.bone = bone;
      this.x = bone.getPosX();
      this.y = bone.getPosY();
      this.z = bone.getPosZ();
      this.scaleY = bone.getScaleY();
      this.roll = bone.getRotZ();
      float var5 = "skelliga_Ghost_on_right_breast_anim".equals(bone.getName()) ? 0.0F : 1.9F;
      float var6 = class_3532.method_15374(time * (combat ? 0.24F : 0.13F));
      float var7 = 0.55F + 0.45F * var6 * var6;
      this.alpha = awake ? var7 : 0.08F;
      if (awake) {
         bone.setPosX(this.x + class_3532.method_15374(time * 0.075F + var5) * 0.045F);
         bone.setPosY(this.y + class_3532.method_15374(time * 0.11F + var5) * 0.15F);
         bone.setScaleY(this.scaleY * (1.0F + class_3532.method_15374(time * 0.11F + var5) * 0.055F));
         bone.setRotZ(this.roll + class_3532.method_15374(time * 0.065F + var5) * 0.022F);
      }
   }

   public float alpha() {
      return this.alpha;
   }

   @Override
   public void close() {
      this.bone.setPosX(this.x);
      this.bone.setPosY(this.y);
      this.bone.setPosZ(this.z);
      this.bone.setScaleY(this.scaleY);
      this.bone.setRotZ(this.roll);
   }

   public static final class Menu implements AutoCloseable {
      final List<SkelligaSoulPose> poses = new ArrayList<>(2);

      Menu(BakedGeoModel model, float time) {
         for (String var4 : List.of("skelliga_Ghost_on_right_breast_anim", "skelliga_ghost_on_left_breast_anim")) {
            model.getBone(var4).ifPresent(bone -> this.poses.add(new SkelligaSoulPose(bone, time, true, false)));
         }
      }

      public float alpha() {
         return this.poses.isEmpty() ? 1.0F : this.poses.get(0).alpha();
      }

      @Override
      public void close() {
         for (int var1 = this.poses.size() - 1; var1 >= 0; var1--) {
            this.poses.get(var1).close();
         }
      }
   }
}
