package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class iH extends iX {
   private static final iG[] SCENES = new iG[]{
      new iG((byte)0, "bonfie.novel.scene.moonlit_walk.title", class_1802.field_8557),
      new iG((byte)1, "bonfie.novel.scene.confession.title", class_1802.field_8207),
      new iG((byte)2, "bonfie.novel.scene.symbolic_promise.title", class_1802.field_8137),
      new iG((byte)3, "bonfie.novel.scene.chronicle.title", class_1802.field_8360),
      new iG((byte)4, "bonfie.novel.scene.epilogue.title", class_1802.field_8301)
   };

   public iH(int entityId) {
      super("bonfie.novel.director.scene", speakerName(entityId), "bonfie.novel.director.scene_sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(SCENES.length + 1, 258);

      for (iG var4 : SCENES) {
         this.row(
            class_2561.method_43469("bonfie.novel.director.scene.show", new Object[]{class_2561.method_43471(var4.titleKey())}),
            new class_1799(var4.icon()),
            b -> {
               gy.send(this.entityId, (byte)20, var4.id());
               this.field_22787.method_1507(new iI(this.entityId));
            }
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iI(this.entityId)));
   }
}
