package ru.bonfiemod.client.render;

import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.za;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class NyxBreathBodyPose implements AutoCloseable {
   private final GeoBone bone;
   private final float rx;
   private final float ry;
   private final float rz;
   private final float px;
   private final float py;
   private final float pz;

   public static boolean enabled(xY girl) {
      return girl.isNyxBreathing() && !girl.hasRider() && !GirlPortrait.active() && !Gn.rigShown(girl) && !GW.rigShown(girl);
   }

   public static boolean body(GeoBone bone) {
      return "Body".equals(bonex.getName()) || "nyx_Body2".equals(bonex.getName()) || "nyx_Body3".equals(bonex.getName());
   }

   public NyxBreathBodyPose(xY girl, GeoBone bone, float partialTick) {
      this.bone = bonex;
      this.rx = bonex.getRotX();
      this.ry = bonex.getRotY();
      this.rz = bonex.getRotZ();
      this.px = bonex.getPosX();
      this.py = bonex.getPosY();
      this.pz = bonex.getPosZ();
      if (enabled(girl)) {
         BoneSnapshot var4 = bonex.getInitialSnapshot();
         double var5 = "Body".equals(bonex.getName()) ? za.bodyX(girl.nyxBreathAnimationTick(partialTick)) : 0.0;
         bonex.setRotX(var4.getRotX() - (float)Math.toRadians(var5));
         bonex.setRotY(var4.getRotY());
         bonex.setRotZ(var4.getRotZ());
         bonex.setPosX(0.0F);
         bonex.setPosY(0.0F);
         bonex.setPosZ(0.0F);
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
