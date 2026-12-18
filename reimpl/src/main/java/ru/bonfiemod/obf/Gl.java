package ru.bonfiemod.obf;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;

final class Gl {
   long transitionRevealStart;
   final Gi lines;
   byte phase;
   class_243 origin;
   final GirlEntity girl;
   final float yaw;
   long boundary;
   long nextExpression;
   final int variation;
   long transitionFadeStart;
   int sequence;
   class_243 playerAt;
   final int style;
   boolean settling;
   boolean stop;
   final class_3218 world;
   final long nonce = ThreadLocalRandom.current().nextLong(1L, Long.MAX_VALUE);
   float girlHealth;
   final Ge kind;
   long soundedMarker;
   int actionExpression;
   long started;
   int expressionStep;
   long heldUntil;
   boolean interrupted;
   final class_3222 owner;
   final String rig;
   byte heldAction;
   long nextLine;
   long created;
   byte action;
   float ownerHealth;

   Gl(GirlEntity girl, class_3222 owner, Ge kind, long now) {
      this.phase = 5;
      this.soundedMarker = -1L;
      this.transitionFadeStart = -1L;
      this.transitionRevealStart = -1L;
      this.sequence = -1;
      this.girl = girl;
      this.owner = owner;
      this.kind = kind;
      this.world = (class_3218)girl.method_37908();
      this.rig = Gg.rigId(girl);
      this.style = girl.getStyle().ordinal();
      this.variation = girl.getStyleVariant();
      this.lines = new Gi(girl.girlAssetId(), kind, girl.method_6051());
      this.playerAt = owner.method_19538();
      class_243 var6 = Gn.toWorld(class_243.field_1353, 0.0F, Gg.rig(kind, this.rig).playerOrigin());
      class_243 var7 = this.playerAt.method_1020(girl.method_19538());
      float var8 = (float)Math.toDegrees(Math.atan2(-var7.field_1352, var7.field_1350));
      float var9 = (float)Math.toDegrees(Math.atan2(-var6.field_1352, var6.field_1350));
      this.yaw = class_3532.method_15393(var8 - var9);
      this.origin = this.playerAt.method_1020(Gn.toWorld(class_243.field_1353, this.yaw, Gg.rig(kind, this.rig).playerOrigin()));
      this.girlHealth = girl.method_6032();
      this.ownerHealth = owner.method_6032();
      this.created = now;
   }
}
