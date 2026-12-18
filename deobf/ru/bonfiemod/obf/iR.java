package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.relationship.RelationshipStage;

public final class iR extends iX {
   private boolean requested;

   public iR(int entityId) {
      super("bonfie.novel.stats", speakerName(entityId), "bonfie.novel.stats_sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(8, 224);
      di var1 = dj.get(this.entityId);
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_messages", new Object[]{var1.messages()}), new class_1799(class_1802.field_8674));
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_compliments", new Object[]{var1.compliments()}), new class_1799(class_1802.field_17511));
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_gifts", new Object[]{var1.gifts()}), new class_1799(class_1802.field_8880));
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_adventures", new Object[]{var1.adventures()}), new class_1799(class_1802.field_8204));
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_days", new Object[]{var1.daysTogether()}), new class_1799(class_1802.field_8557));
      this.infoRow(
         class_2561.method_43469("bonfie.novel.stats_stage", new Object[]{stageName(var1.relationshipStage())}), new class_1799(class_1802.field_8137)
      );
      this.infoRow(class_2561.method_43469("bonfie.novel.stats_milestones", new Object[]{var1.milestones()}), new class_1799(class_1802.field_27063));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iQ(this.entityId)));
      if (!this.requested) {
         this.requested = true;
         this.sendEmpty(Ev.REQUEST_NOVEL_SETTINGS);
      }
   }

   private static class_2561 stageName(int value) {
      RelationshipStage[] var1 = RelationshipStage.values();
      return var1[Math.max(0, Math.min(var1.length - 1, value))].getDisplayName();
   }

   public void updateStats() {
      this.rebuild();
   }
}
