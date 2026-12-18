package ru.bonfiemod.client.render;

import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.za;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class NyxBreathBodyPose implements AutoCloseable {
   final GeoBone bone;
   final float rx;
   final float ry;
   final float rz;
   final float px;
   final float py;
   final float pz;

   public static boolean enabled(xY girl) {
      return girl.isNyxBreathing() && !girl.hasRider() && !GirlPortrait.active() && !Gn.rigShown(girl) && !GW.rigShown(girl);
   }

   public static boolean body(GeoBone bone) {
      return "Body".equals(bone.getName()) || "nyx_Body2".equals(bone.getName()) || "nyx_Body3".equals(bone.getName());
   }

   public NyxBreathBodyPose(xY girl, GeoBone bone, float partialTick) {
      this.bone = bone;
      this.rx = bone.getRotX();
      this.ry = bone.getRotY();
      this.rz = bone.getRotZ();
      this.px = bone.getPosX();
      this.py = bone.getPosY();
      this.pz = bone.getPosZ();
      if (enabled(girl)) {
         BoneSnapshot var4 = bone.getInitialSnapshot();
         double var5 = "Body".equals(bone.getName()) ? za.bodyX(girl.nyxBreathAnimationTick(partialTick)) : 0.0;
         bone.setRotX(var4.getRotX() - (float)Math.toRadians(var5));
         bone.setRotY(var4.getRotY());
         bone.setRotZ(var4.getRotZ());
         bone.setPosX(0.0F);
         bone.setPosY(0.0F);
         bone.setPosZ(0.0F);
      }
   }

   @Override
   public void close() {
      this.bone.setRotX(this.rx);
      this.bone.setRotY(this.ry);
      this.bone.setRotZ(this.rz);
      this.bone.setPosX(this.px);
      this.bone.setPosY(this.py);
      this.bone.setPosZ(this.pz);
   }
}
