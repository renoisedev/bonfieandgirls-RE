package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public final class iI extends iX {
   private boolean requested;
   private int love;
   private int affection;
   private int mood;

   private void applyValues() {
      this.send((byte)16, this.mood);
      this.send((byte)17, this.affection);
      this.send((byte)18, this.love);
   }

   private void send(byte action, int value) {
      gy.send(this.entityId, action, (byte)Math.max(0, Math.min(100, value)));
   }

   protected void method_25426() {
      this.loadValues();
      this.beginPanel(7, 276);
      this.sliderRow(
         new class_1799(class_1802.field_17525),
         this.mood / 100.0,
         value -> class_2561.method_43469("bonfie.novel.director.mood", new Object[]{percent(value)}),
         value -> this.mood = percent(value)
      );
      this.sliderRow(
         new class_1799(class_1802.field_8880),
         this.affection / 100.0,
         value -> class_2561.method_43469("bonfie.novel.director.affection", new Object[]{percent(value)}),
         value -> this.affection = percent(value)
      );
      this.sliderRow(
         new class_1799(class_1802.field_8330),
         this.love / 100.0,
         value -> class_2561.method_43469("bonfie.novel.director.love", new Object[]{percent(value)}),
         value -> this.love = percent(value)
      );
      this.row("bonfie.novel.director.apply", new class_1799(class_1802.field_8725), b -> this.applyValues());
      this.row("bonfie.novel.director.pose", new class_1799(class_1802.field_8694), b -> this.field_22787.method_1507(new iF(this.entityId)));
      this.row("bonfie.novel.director.scene", new class_1799(class_1802.field_8137), b -> this.field_22787.method_1507(new iH(this.entityId)));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gx(this.entityId)));
      if (!this.requested) {
         this.requested = true;
         class_2540 var1 = PacketByteBufs.create();
         var1.writeInt(this.entityId);
         ClientPlayNetworking.send(Ev.REQUEST_NOVEL_SETTINGS, var1);
      }
   }

   public iI(int entityId) {
      super("bonfie.novel.director", speakerName(entityId), "bonfie.novel.director_sub", entityId);
   }

   public void updateDirector() {
      this.rebuild();
   }

   private void loadValues() {
      di var1 = dj.get(this.entityId);
      this.mood = Math.round(var1.mood());
      this.affection = Math.round(var1.affection());
      this.love = Math.round(var1.love());
   }
}
