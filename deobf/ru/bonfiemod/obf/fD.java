package ru.bonfiemod.obf;

import java.io.IOException;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_7919;

@Environment(EnvType.CLIENT)
public final class fD extends fC<fS> {
   private class_2561 status;

   @Override
   protected void initButtons() {
      int var1 = this.field_22790 - 22;
      fV var2 = fW.builder(class_2561.method_43471("bonfie.director.btn.stop"), b -> {
         eJ.stopOwn();
         this.method_25419();
      }).dimensions(this.field_22789 / 2 - 154, var1, 74, 18).build();
      var2.field_22763 = eJ.isPlayingOwn();
      this.method_37063(var2);
      fV var3 = fW.builder(class_2561.method_43471("bonfie.director.btn.library"), b -> this.field_22787.method_1507(new fB(this)))
         .dimensions(this.field_22789 / 2 - 76, var1, 74, 18)
         .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_open")))
         .build();
      var3.field_22763 = fw.available();
      this.method_37063(var3);
      this.method_37063(fW.builder(class_2561.method_43471("bonfie.director.btn.folder"), b -> {
         try {
            class_156.method_668().method_672(fT.ensureFolder().toFile());
         } catch (IOException var2x) {
         }
      }).dimensions(this.field_22789 / 2 + 2, var1, 74, 18).build());
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.close"), b -> this.method_25419()).dimensions(this.field_22789 / 2 + 80, var1, 74, 18).build()
      );
   }

   protected void renderRow(class_332 ctx, fS e, int x, int y, int w, boolean hover) {
      ctx.method_51439(this.field_22793, class_2561.method_43470((hover ? "▶ " : "") + e.title()), x, y + 2, hover ? -1 : -1186834, false);
      class_5250 var7 = class_2561.method_43473();

      for (int var8 = 0; var8 < e.anim().actors.size(); var8++) {
         se var9 = e.anim().actors.get(var8);
         if (var8 > 0) {
            var7.method_27693(" + ");
         }

         var7.method_10852((class_2561)(var9.isPlayer() ? class_2561.method_43471("bonfie.director.you") : eJ.typeName(var9.type)));
      }

      class_5250 var10 = class_2561.method_43469(
         e.anim().loop ? "bonfie.director.menu_row_loop" : "bonfie.director.menu_row", new Object[]{fh.fmt(e.anim().length), var7}
      );
      ctx.method_51439(this.field_22793, var10, x, y + 12, -6516829, false);
      if (e.builtIn()) {
         class_5250 var11 = class_2561.method_43471("bonfie.director.builtin_mark");
         ctx.method_51439(this.field_22793, var11, x + w - this.field_22793.method_27525(var11), y + 2, -8399105, false);
      } else if (!e.anim().author.isEmpty()) {
         class_5250 var12 = class_2561.method_43469("bonfie.director.lib.by", new Object[]{e.anim().author});
         ctx.method_51439(this.field_22793, var12, x + w - this.field_22793.method_27525(var12), y + 2, -8399105, false);
      } else if (fw.isPublicHere(e.anim())) {
         class_5250 var13 = class_2561.method_43471("bonfie.director.lib.state_public");
         ctx.method_51439(this.field_22793, var13, x + w - this.field_22793.method_27525(var13), y + 2, -8519782, false);
      }
   }

   public fD(class_437 parent) {
      super(class_2561.method_43471("bonfie.director.menu_title"), parent);
   }

   @Override
   protected List<fS> load() {
      return fT.list();
   }

   @Override
   protected class_2561 emptyText() {
      return class_2561.method_43471("bonfie.director.menu_empty");
   }

   @Override
   protected class_2561 subtitle() {
      return (class_2561)(this.status != null ? this.status : class_2561.method_43471("bonfie.director.menu_sub"));
   }

   protected void clicked(fS e, int button, double mx, int rowX, int rowW) {
      eI var7 = eJ.cast(e.anim());
      if (var7.ids() == null) {
         this.status = var7.problem().method_27661().method_27692(class_124.field_1061);
      } else {
         eJ.play(e.anim(), var7.ids());
         if (var7.substituted() && this.field_22787.field_1724 != null) {
            this.field_22787.field_1724.method_7353(class_2561.method_43471("bonfie.director.msg.substituted").method_27692(class_124.field_1065), false);
         }

         this.field_22787.method_1507(null);
      }
   }
}
