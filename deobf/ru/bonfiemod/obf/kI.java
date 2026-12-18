package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class kI extends class_437 {
   private final List<class_4185> choices = new ArrayList<>();
   private int left;
   private int top;
   private final String game;
   private int panelW;
   private final int entityId;

   public kI(int entityId, String game) {
      super(class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.circus.game.">(gamex)));
      this.entityId = entityIdx;
      this.game = gamex;
   }

   private static void cup(class_332 context, int x, int y, int light, int dark, boolean revealed) {
      context.method_25294(x - 26, y + 23, x + 27, y + 27, -2011162335);
      if (revealed) {
         context.method_25294(x - 4, y + 17, x + 5, y + 26, -7870251);
         context.method_25294(x - 2, y + 15, x + 3, y + 28, -4587536);
      }

      int var6 = revealed ? 18 : 0;
      context.method_25294(x - 22, y - 18 - var6, x + 23, y + 20 - var6, dark);
      context.method_25294(x - 18, y - 22 - var6, x + 19, y - 17 - var6, light);
      context.method_25294(x - 25, y + 18 - var6, x + 26, y + 23 - var6, light);
      context.method_25294(x - 18, y - 14 - var6, x - 15, y + 15 - var6, lA.alpha(light, 176));
      lA.drawMotif(context, x - 4, y - 4 - var6, 8, light, ly.TICKET);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      lz var5 = lA.forEntity(this.entityId);
      lA.drawBackdrop(context, this.left, this.top, this.panelW, 218, var5, System.currentTimeMillis());
      lA.border(context, this.left, this.top, this.panelW, 218, var5.primary());
      context.method_27534(this.field_22793, this.field_22785, this.left + this.panelW / 2, this.top + 10, var5.light());
      cB var6 = cC.state(this.entityId);
      boolean var7 = var6 != null && var6.kind().equals(this.game);
      if (this.game.equals("cups")) {
         int var8 = var7 ? var6.phase() : 0;
         float var9 = var7 ? class_3532.method_15363((var6.elapsedNow() - 60.0F - (var8 - 1) * 20) / 20.0F, 0.0F, 1.0F) : 0.0F;

         for (int var10 = 0; var10 < 3; var10++) {
            float var11 = this.left + 48 + var10 * (this.panelW - 96) / 2.0F;
            float var12 = this.top + 91;
            if (var7 && var8 >= 1 && var8 <= 4) {
               float var13 = var9 * var9 * (3.0F - 2.0F * var9);
               if (var10 == var6.left()) {
                  var11 += (var6.right() - var10) * (this.panelW - 96) / 2.0F * var13;
                  var12 -= 14.0F * (float)Math.sin(var9 * Math.PI);
               }

               if (var10 == var6.right()) {
                  var11 += (var6.left() - var10) * (this.panelW - 96) / 2.0F * var13;
                  var12 += 14.0F * (float)Math.sin(var9 * Math.PI);
               }
            }

            cup(context, (int)var11, (int)var12, var5.primary(), var5.secondary(), var7 && var6.revealed() == var10);
         }

         String var18 = !var7 ? "ready" : (var8 == 0 ? "cups.watch" : (var8 < 5 ? "cups.shuffle" : "cups.choose"));
         context.method_27534(
            this.field_22793,
            class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.circus.">(var18)),
            this.left + this.panelW / 2,
            this.top + 124,
            var5.light()
         );

         for (class_4185 var22 : this.choices) {
            var22.field_22763 = var7 && var8 == 5;
         }
      } else {
         float var16 = var7 ? var6.nextNow() : 20.0F;
         int var17 = this.left + 24;
         int var19 = this.top + 78;
         int var21 = this.panelW - 48;
         context.method_25294(var17, var19, var17 + var21, var19 + 30, var5.deep());
         context.method_25294(var17 + var21 * 3 / 4, var19, var17 + var21, var19 + 30, lA.alpha(var5.primary(), 112));
         float var23 = 1.0F - class_3532.method_15363(var16 / 20.0F, 0.0F, 1.0F);
         int var24 = var17 + (int)((var21 - 5) * var23);
         context.method_25294(var24, var19 - 3, var24 + 4, var19 + 33, Math.abs(var16) <= 5.0F ? var5.light() : var5.primary());

         for (int var14 = 0; var14 < 6; var14++) {
            context.method_25294(
               this.left + this.panelW / 2 - 37 + var14 * 13,
               this.top + 117,
               this.left + this.panelW / 2 - 30 + var14 * 13,
               this.top + 124,
               var7 && var14 < var6.successes() ? var5.primary() : var5.secondary()
            );
         }

         context.method_27534(this.field_22793, class_2561.method_43471("bonfie.circus.meter.hint"), this.left + this.panelW / 2, this.top + 42, var5.light());

         for (class_4185 var15 : this.choices) {
            var15.field_22763 = var7;
         }
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   protected void method_25426() {
      this.panelW = Math.min(320, this.field_22789 - 16);
      this.left = (this.field_22789 - this.panelW) / 2;
      this.top = Math.max(6, (this.field_22790 - 226) / 2);
      this.choices.clear();
      if (this.game.equals("cups")) {
         int var1 = (this.panelW - 38) / 3;

         for (int var2 = 0; var2 < 3; var2++) {
            int var3 = var2;
            this.choices
               .add(
                  (class_4185)this.method_37063(
                     kN.button(
                           this.field_22793,
                           this.entityId,
                           class_2561.method_43469("bonfie.circus.cup", new Object[]{var2 + 1}),
                           button -> cC.request(this.entityId, var3 + "")
                        )
                        .dimensions(this.left + 12 + var2 * (var1 + 7), this.top + 145, var1, 23)
                        .build()
                  )
               );
         }
      } else {
         this.choices
            .add(
               (class_4185)this.method_37063(
                  kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.circus.tap"), button -> cC.request(this.entityId, "tap"))
                     .dimensions(this.left + 30, this.top + 145, this.panelW - 60, 23)
                     .build()
               )
            );
      }

      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.circus.again"), button -> cC.request(this.entityId, this.game))
            .dimensions(this.left + 12, this.top + 184, (this.panelW - 31) / 2, 22)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.settings_screen.14"), button -> this.method_25419())
            .dimensions(this.left + 19 + (this.panelW - 31) / 2, this.top + 184, (this.panelW - 31) / 2, 22)
            .build()
      );
   }

   public void method_25419() {
      cC.request(this.entityId, "cancel");
      this.field_22787.method_1507(new hl(this.entityId));
   }

   public boolean method_25421() {
      return false;
   }
}
