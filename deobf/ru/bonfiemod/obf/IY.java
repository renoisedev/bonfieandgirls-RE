package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1361;
import net.minecraft.class_1376;
import net.minecraft.class_1394;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_2680;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3414;
import net.minecraft.class_5134;
import net.minecraft.class_5132.class_5133;
import ru.bonfiemod.virtual.fauna.VirtualFauna;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class IY extends class_1314 implements GeoEntity {
   private int petCooldown;
   private static final String[] CLIPS = new String[]{"idle", "walk", "fly", "glide", "perch", "land", "takeoff", "swim", "rest", "flee", "forage"};
   public static final int GLIDE = 3;
   public static final int LAND = 5;
   public static final int FORAGE = 10;
   public static final int FLY = 2;
   public final Ja kind;
   public static final int IDLE = 0;
   public static final int SWIM = 7;
   public static final int FLEE = 9;
   private int petHold;
   public static final int REST = 8;
   private class_1657 petter;
   private final AnimatableInstanceCache animationCache = GeckoLibUtil.createInstanceCache(this);
   private static final RawAnimation[] ANIMATIONS = Arrays.stream(CLIPS).map(name -> RawAnimation.begin().thenLoop(name)).toArray(RawAnimation[]::new);
   public static final int WALK = 1;
   private static final class_2940<Byte> MOTION = class_2945.method_12791(IY.class, class_2943.field_13319);
   public static final int PERCH = 4;
   public static final int TAKEOFF = 6;

   public IY(class_1299<? extends class_1314> type, class_1937 world, Ja kind) {
      super(type, world);
      this.kind = kindx;
      this.field_6194 = kindx == Ja.BROWN_BEAR ? 3 : 1;
   }

   protected class_3414 method_5994() {
      return VirtualFauna.sound(this.kind, "ambient");
   }

   protected void tickFauna() {
      this.setMotion(this.method_18798().method_37268() > 0.001 ? 1 : 0);
   }

   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      if (this.kind.pettable() && Jb.wants(player, hand)) {
         if (!this.method_37908().field_9236) {
            this.petBy(player);
         }

         return class_1269.method_29236(this.method_37908().field_9236);
      } else {
         return super.method_5992(player, hand);
      }
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(MOTION, (byte)0);
   }

   private void tickPetting() {
      if (this.petCooldown > 0) {
         this.petCooldown--;
      }

      if (this.petHold > 0) {
         this.petHold--;
         if (this.petter != null && this.petter.method_5805() && this.petter.method_37908() == this.method_37908() && !(this.method_5858(this.petter) > 36.0)) {
            if (!this.kind.flying()) {
               this.method_5942().method_6340();
            }

            this.method_5988().method_6226(this.petter, 30.0F, 30.0F);
            if (this.petHold == 0) {
               this.petter = null;
            }
         } else {
            this.petHold = 0;
         }
      }
   }

   protected class_3414 method_6002() {
      return VirtualFauna.sound(this.kind, "death");
   }

   public void setMotion(int state) {
      this.field_6011.method_12778(MOTION, (byte)Math.max(0, Math.min(10, state)));
   }

   protected void onPetted() {
   }

   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236) {
         this.tickFauna();
         this.tickPetting();
      }
   }

   public double getBoneResetTime() {
      return 5.0;
   }

   public static class_5133 attributes(Ja kind) {
      return method_26828()
         .method_26868(class_5134.field_23716, kindx.health)
         .method_26868(class_5134.field_23719, kindx.speed)
         .method_26868(class_5134.field_23717, 24.0);
   }

   protected float method_6107() {
      return this.kind == Ja.BROWN_BEAR ? 0.48F : 0.3F;
   }

   protected void method_5712(class_2338 pos, class_2680 state) {
      this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.13F, 0.94F + this.field_5974.method_43057() * 0.12F);
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(new AnimationController[]{new AnimationController(this, "movement", 5, state -> state.setAndContinue(ANIMATIONS[this.motion()]))});
   }

   public int motion() {
      return (Byte)this.field_6011.method_12789(MOTION);
   }

   public int method_5970() {
      return 180;
   }

   public void method_5711(byte status) {
      if (status != 7) {
         super.method_5711(status);
      } else {
         float var2 = Math.max(0.4F, this.kind.width);

         for (int var3 = 0; var3 < 5; var3++) {
            this.method_37908()
               .method_8406(
                  class_2398.field_11201, this.method_23322(var2), this.method_23318() + this.method_17682() + 0.15, this.method_23325(var2), 0.0, 0.02, 0.0
               );
         }
      }
   }

   protected void method_5959() {
      this.field_6201.method_6277(5, new class_1394(this, 0.8, 0.02F));
      this.field_6201.method_6277(6, new class_1361(this, class_1657.class, 7.0F));
      this.field_6201.method_6277(7, new class_1376(this));
   }

   protected void petBy(class_1657 player) {
      if (this.petCooldown <= 0) {
         this.petCooldown = 20;
         this.petHold = 30;
         this.petter = player;
         this.onPetted();
         Jb.pet(this, player, VirtualFauna.sound(this.kind, "ambient"), 1.3F);
      }
   }

   public boolean method_5974(double distanceSquared) {
      return !this.method_16914() && distanceSquared > 16384.0;
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.animationCache;
   }

   protected class_3414 method_6011(class_1282 source) {
      return VirtualFauna.sound(this.kind, "hurt");
   }

   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      nbt.method_10569("FaunaMotion", this.motion());
   }

   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      this.setMotion(nbt.method_10550("FaunaMotion"));
   }
}
