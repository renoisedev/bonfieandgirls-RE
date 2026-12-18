package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.novel.NovelPose;

public final class iF extends iX {
   private static final iE[] POSES = new iE[]{
      new iE("bonfie.novel.director.pose.neutral", NovelPose.NEUTRAL, class_1802.field_8895),
      new iE("bonfie.novel.director.pose.cute", NovelPose.CUTE, class_1802.field_8330),
      new iE("bonfie.novel.director.pose.flirt", NovelPose.FLIRT, class_1802.field_17527),
      new iE("bonfie.novel.director.pose.sad", NovelPose.SAD, class_1802.field_8345),
      new iE("bonfie.novel.director.pose.angry", NovelPose.ANGRY, class_1802.field_8183),
      new iE("bonfie.novel.director.pose.shy", NovelPose.SHY, class_1802.field_17510),
      new iE("bonfie.novel.director.pose.passionate", NovelPose.PASSIONATE, class_1802.field_8264),
      new iE("bonfie.novel.director.pose.surprised", NovelPose.SURPRISED, class_1802.field_8153),
      new iE("bonfie.novel.director.pose.happy", NovelPose.HAPPY, class_1802.field_17525),
      new iE("bonfie.novel.director.pose.thoughtful", NovelPose.THOUGHTFUL, class_1802.field_8529),
      new iE("bonfie.novel.director.pose.crying", NovelPose.CRYING, class_1802.field_8705)
   };

   public iF(int entityId) {
      super("bonfie.novel.director.pose", speakerName(entityId), "bonfie.novel.director.pose_sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(POSES.length + 1, 258);

      for (iE var4 : POSES) {
         this.row(var4.key(), new class_1799(var4.icon()), b -> {
            gy.send(this.entityId, (byte)19, var4.pose().id());
            this.field_22787.method_1507(new iI(this.entityId));
         });
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iI(this.entityId)));
   }
}
