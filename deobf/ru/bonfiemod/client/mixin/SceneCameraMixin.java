package ru.bonfiemod.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.AuthoredContactPlayer;
import ru.bonfiemod.client.render.AuthoredRestPlayer;
import ru.bonfiemod.client.render.LapPlayerRig;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.dC;
import ru.bonfiemod.obf.fM;
import ru.bonfiemod.obf.oB;
import ru.bonfiemod.obf.oP;
import ru.bonfiemod.obf.ou;
import ru.bonfiemod.obf.xY;

@Mixin(class_4184.class)
public abstract class SceneCameraMixin {
   @Shadow
   private float field_18721;
   @Shadow
   private float field_18722;

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Shadow
   protected abstract void method_19324(double var1, double var3, double var5);

   @Shadow
   protected abstract double method_19318(double var1);

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Inject(method = "update", at = @At("HEAD"))
   private void bonfie$aimSceneCamera(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      oP.beforeCameraUpdate(tickDelta);
      fM.beforeCameraUpdate(tickDelta);
   }

   @Inject(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V", ordinal = 0, shift = Shift.AFTER))
   private void bonfie$nyxRideCentre(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      class_310 var7 = class_310.method_1551();
      if (focusedEntity == var7.field_1724
         && var7.method_1560() == focusedEntity
         && focusedEntity.method_5854() instanceof xY var8
         && FD.isNyx(var8)
         && !var8.isCarryingInArms()
         && !var8.inContactSequence()
         && !Gn.active(var8)
         && !GW.active(var8)
         && !oP.active()
         && !fM.active()
         && !dC.active()) {
         class_243 var11 = FD.cameraOffset(var8, (float)var8.method_37908().method_8510() + tickDelta);
         class_243 var10 = oB.cameraEye(
            var8.method_19538(),
            new class_243(var8.field_6038, var8.field_5971, var8.field_5989),
            var8.field_6220,
            var8.field_6283,
            tickDelta,
            var11,
            class_3532.method_16439(tickDelta, this.field_18722, this.field_18721)
         );
         this.method_19327(var10.field_1352, var10.field_1351, var10.field_1350);
      }
   }

   @Inject(method = "update", at = @At("TAIL"))
   private void bonfie$contactEyes(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      if (thirdPerson) {
         class_243 var10 = dC.thirdPersonCentre(focusedEntity);
         if (var10 != null) {
            this.method_19327(var10.field_1352, var10.field_1351, var10.field_1350);
            this.method_19324(-this.method_19318(2.2), 0.0, 0.0);
         } else {
            class_243 var11 = focusedEntity.method_30950(tickDelta)
               .method_1031(0.0, class_3532.method_16439(tickDelta, this.field_18722, this.field_18721), 0.0);
            AuthoredRestPlayer.ThirdPersonView var9 = AuthoredRestPlayer.thirdPersonView(focusedEntity, tickDelta, var11);
            if (var9 != null) {
               this.method_19325(var9.yaw() + (inverseView ? 180 : 0), inverseView ? -var9.pitch() : var9.pitch());
               this.method_19327(var9.centre().field_1352, var9.centre().field_1351, var9.centre().field_1350);
               this.method_19324(-this.method_19318(var9.distance()), 0.0, 0.0);
            }
         }
      } else {
         AuthoredRestPlayer.CameraPose var7 = AuthoredRestPlayer.firstPersonCamera(focusedEntity, tickDelta);
         if (var7 != null) {
            this.method_19327(var7.position().field_1352, var7.position().field_1351, var7.position().field_1350);
            this.method_19325(var7.yaw(), var7.pitch());
         } else {
            class_243 var8 = AuthoredContactPlayer.firstPersonCamera(focusedEntity, tickDelta);
            if (var8 == null) {
               var8 = LapPlayerRig.firstPersonCamera(focusedEntity, tickDelta);
            }

            if (var8 == null) {
               var8 = ou.firstPersonCamera(focusedEntity, tickDelta);
            }

            if (var8 != null) {
               this.method_19327(var8.field_1352, var8.field_1351, var8.field_1350);
            }
         }
      }
   }
}
