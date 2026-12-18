package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class jz extends iX {
   private final long romanticNonce;
   private final boolean romantic;

   public jz(int entityId, long romanticNonce) {
      this(entityId, romanticNoncex, true);
   }

   public jz(int entityId) {
      this(entityId, 0L, false);
   }

   protected void method_25426() {
      this.beginPanel(5, 224);
      this.pick("bonfie.sit_together.kind.any", new class_1799(class_1802.field_19050), (byte)0);
      boolean var1 = this.girl() != null && tP.ownSit(this.girl());
      this.pick(var1 ? "bonfie.sit_together.kind.celestia.shoulder" : "bonfie.sit_together.kind.shoulder", new class_1799(class_1802.field_19044), (byte)1);
      this.pick(var1 ? "bonfie.sit_together.kind.celestia.hug" : "bonfie.sit_together.kind.hug", new class_1799(class_1802.field_19058), (byte)2);
      this.pick(var1 ? "bonfie.sit_together.kind.celestia.pillow" : "bonfie.sit_together.kind.pillow", new class_1799(class_1802.field_19047), (byte)3);
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.method_25419());
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (this.romantic && !du.configurationAlive(this.entityId, this.romanticNonce) && this.field_22787 != null && this.field_22787.field_1755 == this) {
         this.field_22787.method_1507(null);
      }
   }

   private void pick(String key, class_1799 icon, byte kind) {
      this.row(key, icon, b -> {
         if (this.romantic) {
            du.configure(this.entityId, this.romanticNonce, GQ.SIT, kind);
         } else {
            this.sendByte(Ev.START_SIT_TOGETHER, kind);
         }

         this.field_22787.method_1507(null);
      });
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   private jz(int entityId, long romanticNonce, boolean romantic) {
      super("bonfie.sit_together.kind.title", speakerName(entityId), "bonfie.sit_together.kind.sub", entityId);
      this.romanticNonce = romanticNoncex;
      this.romantic = romanticx;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         if (this.romantic) {
            this.field_22787.method_1507(du.configurationAlive(this.entityId, this.romanticNonce) ? new lS(this.entityId) : null);
         } else {
            this.field_22787.method_1507(new gq(this.entityId));
         }
      }
   }
}
