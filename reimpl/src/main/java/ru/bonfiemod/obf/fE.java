package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_332;

@Environment(EnvType.CLIENT)
public final class fE extends fC<GirlEntity> implements fL {
   final eY ed;

   @Override
   protected void initButtons() {
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.back"), b -> this.method_25419())
            .dimensions(this.field_22789 / 2 - 50, this.field_22790 - 22, 100, 18)
            .build()
      );
   }

   protected void clicked(GirlEntity g, int button, double mx, int rowX, int rowW) {
      this.ed.addGirl(g);
      this.field_22787.method_1507(new fh(this.ed));
   }

   @Override
   protected List<GirlEntity> load() {
      GirlEntity var1 = this.ed.girl(0);
      if (this.field_22787.field_1687 != null && var1 != null) {
         ArrayList<GirlEntity> var2 = new ArrayList(
            this.field_22787.field_1687.method_8390(GirlEntity.class, var1.method_5829().method_1014(16.0), class_1297::method_5805)
         );
         var2.removeIf(g -> this.ed.cast.contains(g.method_5628()));
         var2.sort(Comparator.comparingDouble(g -> g.method_5858(var1)));
         return var2;
      } else {
         return List.of();
      }
   }

   @Override
   protected class_2561 emptyText() {
      return class_2561.method_43471("bonfie.director.pick_empty");
   }

   protected void renderRow(class_332 ctx, GirlEntity g, int x, int y, int w, boolean hover) {
      ctx.method_51439(this.field_22793, g.method_5476(), x, y + 2, -1186834, false);
      GirlEntity var7 = this.ed.girl(0);
      double var8 = var7 == null ? 0.0 : Math.sqrt(g.method_5858(var7));
      ctx.method_51439(
         this.field_22793,
         class_2561.method_43469("bonfie.director.pick_row", new Object[]{fh.fmt((float)var8), eJ.typeName(eJ.typeId(g))}),
         x,
         y + 12,
         -6516829,
         false
      );
   }

   @Override
   public void method_25419() {
      this.field_22787.method_1507(new fh(this.ed));
   }

   @Override
   protected class_2561 subtitle() {
      return class_2561.method_43469("bonfie.director.pick_sub", new Object[]{this.ed.anim.actors.size(), 6});
   }

   public fE(fh parent, eY ed) {
      super(class_2561.method_43471("bonfie.director.pick_title"), parent);
      this.ed = ed;
   }
}
