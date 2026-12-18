package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class jN extends iX {
   public jN(int entityId) {
      super("bonfie.admin.super.title", speakerName(entityId), "bonfie.admin.super.sub", entityId);
   }

   private void test(String key, class_1792 icon, int index) {
      this.row(key, new class_1799(icon), b -> gy.send(this.entityId, (byte)42, (byte)index));
   }

   protected void method_25426() {
      this.beginPanel(14, 260);
      this.test("bonfie.admin.super.salon", class_1802.field_8862, 0);
      this.test("bonfie.admin.super.skywaltz", class_1802.field_8639, 1);
      this.test("bonfie.admin.super.endless", class_1802.field_8753, 2);
      this.test("bonfie.admin.super.strings", class_1802.field_8643, 3);
      this.test("bonfie.admin.super.hard_tour", class_1802.field_8565, 4);
      this.test("bonfie.admin.super.chamber", class_1802.field_8494, 5);
      this.test("bonfie.admin.super.companion", class_1802.field_8137, 6);
      this.test("bonfie.admin.super.user", class_1802.field_8857, 7);
      this.test("bonfie.admin.super.body", class_1802.field_22018, 8);
      this.test("bonfie.admin.super.dance", class_1802.field_23984, 9);
      this.test("bonfie.admin.super.virtual", class_1802.field_38747, 10);
      this.test("bonfie.admin.super.legend", class_1802.field_8367, 11);
      this.test("bonfie.admin.super.tea", class_1802.field_8074, 12);
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }
}
