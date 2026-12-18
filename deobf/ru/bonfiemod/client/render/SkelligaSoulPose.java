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
   private final GeoBone bone;
   private final float x;
   private final float y;
   private final float z;
   private final float scaleY;
   private final float roll;
   private final float alpha;

   public static boolean isSoul(GirlEntity girl, GeoBone bone) {
      return "skelliga".equals(girl.girlAssetId()) && isSoul(bonex);
   }

   public static boolean isSoul(GeoBone bone) {
      return "skelliga_Ghost_on_right_breast_anim".equals(bonex.getName()) || "skelliga_ghost_on_left_breast_anim".equals(bonex.getName());
   }

   public static SkelligaSoulPose.Menu forMenu(BakedGeoModel model, float time) {
      return new SkelligaSoulPose.Menu(model, time);
   }

   public SkelligaSoulPose(GirlEntity girl, GeoBone bone, float partialTick) {
      this(bonex, girl.field_6012 + partialTick, !girl.isPoweredOff() && !girl.isAwaitingBoot() && !girl.isDlcDormant(), girl.method_5968() != null);
   }

   SkelligaSoulPose(GeoBone bone, float time, boolean awake, boolean combat) {
      this.bone = bonex;
      this.x = bonex.getPosX();
      this.y = bonex.getPosY();
      this.z = bonex.getPosZ();
      this.scaleY = bonex.getScaleY();
      this.roll = bonex.getRotZ();
      float var5 = "skelliga_Ghost_on_right_breast_anim".equals(bonex.getName()) ? 0.0F : 1.9F;
      float var6 = class_3532.method_15374(time * (combat ? 0.24F : 0.13F));
      float var7 = 0.55F + 0.45F * var6 * var6;
      this.alpha = awake ? var7 : 0.08F;
      if (awake) {
         bonex.setPosX(this.x + class_3532.method_15374(time * 0.075F + var5) * 0.045F);
         bonex.setPosY(this.y + class_3532.method_15374(time * 0.11F + var5) * 0.15F);
         bonex.setScaleY(this.scaleY * (1.0F + class_3532.method_15374(time * 0.11F + var5) * 0.055F));
         bonex.setRotZ(this.roll + class_3532.method_15374(time * 0.065F + var5) * 0.022F);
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
      private final List<SkelligaSoulPose> poses = new ArrayList<>(2);

      private Menu(BakedGeoModel model, float time) {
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
