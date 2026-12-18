package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;

final class GU {
   float playerHealth;
   byte phase;
   final class_243 playerAt;
   final class_3222 player;
   String selected;
   GT lapAnchor;
   final class_243 origin;
   final float yaw;
   final GirlEntity girl;
   final String geo;
   boolean stopAfterSitting;
   int configuration;
   long started;
   float girlHealth;
   long created;
   boolean activityStarted;
   long nonce = GW.newNonce();
   class_243 handoffPlayerAt;
   final class_3218 world;
   boolean introRig;

   GU(GirlEntity girl, class_3222 player) {
      this.phase = 0;
      this.selected = "";
      this.configuration = -1;
      this.introRig = true;
      this.girl = girlx;
      this.player = playerx;
      this.world = (class_3218)girlx.method_37908();
      this.playerAt = playerx.method_19538();
      class_243 var3 = this.playerAt.method_1020(girlx.method_19538()).method_18805(1.0, 0.0, 1.0);
      if (var3.method_1027() < 0.01) {
         var3 = new class_243(-Math.sin(Math.toRadians(girlx.method_36454())), 0.0, Math.cos(Math.toRadians(girlx.method_36454())));
      }

      var3 = var3.method_1029();
      this.yaw = (float)Math.toDegrees(Math.atan2(-var3.field_1352, var3.field_1350));
      this.origin = this.playerAt.method_1020(var3.method_1021(GR.distance(girlx)));
      this.girlHealth = girlx.method_6032();
      this.playerHealth = playerx.method_6032();
      this.geo = girlx.getStyle().geoName(girlx.girlAssetId(), girlx.getStyleVariant());
      this.created = this.started = this.world.method_8510();
   }

   GV snapshot() {
      return new GV(
         this.girl.method_5628(),
         this.player.method_5628(),
         this.phase,
         this.started,
         this.nonce,
         this.origin,
         !this.introRig && this.handoffPlayerAt != null ? this.handoffPlayerAt : this.playerAt,
         this.yaw,
         this.selected,
         this.introRig,
         this.lapAnchor
      );
   }
}
