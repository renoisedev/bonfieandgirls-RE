package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.function.IntFunction;
import net.minecraft.class_1074;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import net.minecraft.class_5250;

public class gR extends iX {
   private final String[] anims;
   private int page;
   private static final int PAGE_SIZE = 10;
   private final IntFunction<class_437> back;

   public gR(int entityId, String category, String[] anims) {
      this(entityId, category, animsx, gT::new);
   }

   public gR(int entityId, String category, String[] anims, IntFunction<class_437> back) {
      super("bonfie.anim_test_list_screen.1", category, "bonfie.anim_test_list_screen.2", entityId);
      this.anims = animsx;
      this.back = backx;
   }

   protected void method_25426() {
      boolean var1 = this.anims.length > 0
         && this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof xY var2
         && yR.personal(this.anims[0])
         && this.anims[0].startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var2.girlAssetId()));
      int var9 = Math.max(1, (this.anims.length + 10 - 1) / 10);
      this.page = Math.max(0, Math.min(this.page, var9 - 1));
      int var10 = this.page * 10;
      int var4 = Math.min(this.anims.length, var10 + 10);
      this.beginPanel(var4 - var10 + 1 + (var1 ? 1 : 0) + (var9 > 1 ? 3 : 0), 220);
      if (var1) {
         this.row("bonfie.ui.style_picker_title", new class_1799(class_1802.field_8577), b -> this.field_22787.method_1507(new jM(this.entityId)));
      }

      for (int var5 = var10; var5 < var4; var5++) {
         String var6 = this.anims[var5];
         String var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.gesture.">(var6);
         class_5250 var8 = class_1074.method_4663(var7) ? class_2561.method_43471(var7) : class_2561.method_43470(var6);
         this.row(var8, new class_1799(class_1802.field_8600), b -> this.sendString(Ev.TEST_ANIM, var6));
      }

      if (var9 > 1) {
         this.infoRow(class_2561.method_43469("bonfie.ui.talk_notes_page", new Object[]{this.page + 1, var9}), new class_1799(class_1802.field_8407));
         if (this.page > 0) {
            this.row("bonfie.ui.remote_prev", new class_1799(class_1802.field_8107), b -> {
               this.page--;
               this.rebuild();
            });
         } else {
            this.infoRow(class_2561.method_43471("bonfie.ui.remote_prev"), new class_1799(class_1802.field_8107));
         }

         if (this.page + 1 < var9) {
            this.row("bonfie.ui.remote_next", new class_1799(class_1802.field_8107), b -> {
               this.page++;
               this.rebuild();
            });
         } else {
            this.infoRow(class_2561.method_43471("bonfie.ui.remote_next"), new class_1799(class_1802.field_8107));
         }
      }

      this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(this.back.apply(this.entityId)));
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }
}
