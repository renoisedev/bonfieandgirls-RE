package ru.bonfiemod.obf;

import java.io.IOException;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_7919;

@Environment(EnvType.CLIENT)
public final class fi extends fC<fS> implements fL {
   private String armedOpen;
   private final eY ed;
   private String armedDelete;

   protected void renderRow(class_332 ctx, fS e, int x, int y, int w, boolean hover) {
      class_5250 var7 = class_2561.method_43470(e.title());
      ctx.method_51439(this.field_22793, var7, x, y + 2, -1186834, false);
      class_5250 var8 = class_2561.method_43469(
         e.builtIn() ? "bonfie.director.files_row_builtin" : "bonfie.director.files_row",
         new Object[]{fh.fmt(e.anim().length), e.anim().actors.size(), e.file()}
      );
      ctx.method_51439(this.field_22793, var8, x, y + 12, -6516829, false);
      if (!e.builtIn() && fw.isPublicHere(e.anim())) {
         class_5250 var9 = class_2561.method_43471("bonfie.director.lib.state_public");
         ctx.method_51439(this.field_22793, var9, x + this.field_22793.method_27525(var7) + 8, y + 2, -8519782, false);
      }

      if (!e.builtIn()) {
         boolean var12 = e.file().equals(this.armedDelete);
         class_5250 var10 = class_2561.method_43471(var12 ? "bonfie.director.btn.delete_sure" : "bonfie.director.btn.delete");
         int var11 = this.field_22793.method_27525(var10);
         ctx.method_51439(this.field_22793, var10, x + w - var11, y + 7, var12 ? -43691 : -5218192, false);
      }

      if (e.file().equals(this.armedOpen)) {
         class_5250 var13 = class_2561.method_43471("bonfie.director.files_open_sure").method_27692(class_124.field_1065);
         ctx.method_51439(this.field_22793, var13, x + w - this.field_22793.method_27525(var13) - 70, y + 2, -22016, false);
      }
   }

   @Override
   protected void initButtons() {
      int var1 = this.field_22790 - 22;
      this.method_37063(fW.builder(class_2561.method_43471("bonfie.director.btn.folder"), b -> {
         try {
            class_156.method_668().method_672(fT.ensureFolder().toFile());
         } catch (IOException var2x) {
         }
      }).dimensions(this.field_22789 / 2 - 154, var1, 74, 18).build());
      fV var2 = fW.builder(class_2561.method_43471("bonfie.director.btn.library"), b -> this.field_22787.method_1507(new fB(this)))
         .dimensions(this.field_22789 / 2 - 76, var1, 74, 18)
         .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.director.lib.tip_open")))
         .build();
      var2.field_22763 = fw.available();
      this.method_37063(var2);
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.refresh"), b -> this.method_41843())
            .dimensions(this.field_22789 / 2 + 2, var1, 74, 18)
            .build()
      );
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.back"), b -> this.method_25419()).dimensions(this.field_22789 / 2 + 80, var1, 74, 18).build()
      );
   }

   protected void clicked(fS e, int button, double mx, int rowX, int rowW) {
      boolean var7 = !e.builtIn() && mx > rowX + rowW - 60;
      if (var7) {
         if (e.file().equals(this.armedDelete)) {
            fT.delete(e.file());
            if (e.file().equals(this.ed.file)) {
               this.ed.file = null;
            }

            this.armedDelete = null;
            this.method_41843();
         } else {
            this.armedDelete = e.file();
         }
      } else {
         this.armedDelete = null;
         if (this.ed.dirty && !e.file().equals(this.armedOpen)) {
            this.armedOpen = e.file();
         } else {
            this.ed.replace(e.anim().deepCopy(), e.builtIn() ? null : e.file());
            this.field_22787.method_1507(new fh(this.ed));
         }
      }
   }

   @Override
   protected List<fS> load() {
      return fT.list();
   }

   @Override
   protected class_2561 subtitle() {
      return this.ed.dirty
         ? class_2561.method_43471("bonfie.director.files_dirty").method_27692(class_124.field_1065)
         : class_2561.method_43471("bonfie.director.files_sub");
   }

   public fi(fh parent, eY ed) {
      super(class_2561.method_43471("bonfie.director.files_title"), parent);
      this.ed = edx;
   }

   @Override
   protected class_2561 emptyText() {
      return class_2561.method_43471("bonfie.director.files_empty");
   }
}
