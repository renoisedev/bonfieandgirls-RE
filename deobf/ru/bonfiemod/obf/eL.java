package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;

@Environment(EnvType.CLIENT)
public final class eL extends class_437 implements fL {
   private final class_437 parent;
   private final List<eK> choices;
   private final class_2561 message;

   public eL(class_437 parent, class_2561 message, List<eK> choices) {
      super(class_2561.method_43471("bonfie.director.title"));
      this.parent = parentx;
      this.message = messagex;
      this.choices = choicesx;
   }

   protected void method_25426() {
      short var1 = 180;
      int var2 = this.field_22790 / 2;

      for (eK var4 : this.choices) {
         this.method_37063(fW.builder(var4.label(), b -> var4.action().run()).dimensions(this.field_22789 / 2 - var1 / 2, var2, var1, 18).build());
         var2 += 21;
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -1341388272);
      int var5 = Math.min(316, this.field_22789 - 16);
      fW.panel(ctx, (this.field_22789 - var5) / 2, this.field_22790 / 2 - 68, var5, 81 + this.choices.size() * 21);
      int var6 = this.field_22790 / 2 - 14;
      List var7 = this.field_22793.method_1728(this.message, Math.min(300, this.field_22789 - 20));
      var6 -= var7.size() * 10;

      for (class_5481 var9 : var7) {
         ctx.method_35719(this.field_22793, var9, this.field_22789 / 2, var6, -1186834);
         var6 += 10;
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
   }
}
