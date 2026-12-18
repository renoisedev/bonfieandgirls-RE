package ru.bonfiemod.client.gui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_407;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.ai.AiProvider;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kN;

public final class TutorialScreen extends class_437 {
   private static final int PANEL_W = 330;
   private static final int PANEL_H = 236;
   private static final int LINE_H = 11;
   private final Tutorial tutorial;
   private final class_437 parent;
   private final int entityId;
   private final Runnable onFinish;
   private int page;
   private AiProvider provider;
   private int left;
   private int top;
   private int w;
   private int h;
   private int gridTop;
   private List<class_5481> lines = List.of();

   TutorialScreen(Tutorial tutorial, class_437 parent, int entityId, Runnable onFinish) {
      super(class_2561.method_43471(tutorialx.titleKey()));
      this.tutorial = tutorialx;
      this.parent = parentx;
      this.entityId = entityIdx;
      this.onFinish = onFinishx;
   }

   private iV pal() {
      return iX.paletteFor(iX.companionVariant(this.entityId));
   }

   private boolean hasPicker() {
      return this.tutorial == Tutorial.AI;
   }

   private int lastPage() {
      return this.tutorial.pages() - 1 + (this.hasPicker() ? 1 : 0);
   }

   private boolean onPicker() {
      return this.hasPicker() && this.page == this.tutorial.pages();
   }

   protected void method_25426() {
      this.w = Math.min(330, this.field_22789 - 16);
      this.h = Math.min(236, this.field_22790 - 16);
      this.left = (this.field_22789 - this.w) / 2;
      this.top = (this.field_22790 - this.h) / 2;
      int var1 = this.w - 28;
      ArrayList var2 = new ArrayList();
      if (this.onPicker() && this.provider != null) {
         var2.addAll(this.field_22793.method_1728(class_2561.method_43471(this.provider.getGuideKey()), var1));
         var2.add(class_5481.field_26385);
         var2.addAll(this.field_22793.method_1728(class_2561.method_43471("bonfie.tutorial.ai.key_where"), var1));
      } else if (this.onPicker()) {
         var2.addAll(this.field_22793.method_1728(class_2561.method_43471("bonfie.tutorial.ai.pick.text"), var1));
      } else {
         var2.addAll(this.field_22793.method_1728(class_2561.method_43471(this.tutorial.textKey(this.page)), var1));
      }

      this.lines = var2;
      int var3 = this.top + this.h - 28;
      if (this.onPicker() && this.provider == null) {
         this.addPickerButtons(var3);
      }

      if (this.onPicker() && this.provider != null) {
         String var4 = this.provider.getKeyUrl();
         if (!var4.isBlank()) {
            this.method_37063(
               kN.button(
                     this.field_22793,
                     this.entityId,
                     class_2561.method_43471("bonfie.ui.ai_guide_open"),
                     b -> this.field_22787.method_1507(new class_407(ok -> {
                        if (ok) {
                           class_156.method_668().method_670(var4);
                        }

                        this.field_22787.method_1507(this);
                     }, var4, true))
                  )
                  .dimensions(this.left + 12, var3 - 26, 120, 20)
                  .build()
            );
         }
      }

      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.tutorial.skip"), b -> this.finish())
            .dimensions(this.left + 12, var3, 92, 20)
            .build()
      );
      boolean var5 = this.page >= this.lastPage();
      this.method_37063(kN.button(this.field_22793, this.entityId, class_2561.method_43471(var5 ? "bonfie.tutorial.done" : "bonfie.tutorial.next"), b -> {
         if (var5) {
            this.finish();
         } else {
            this.turn(this.page + 1);
         }
      }).dimensions(this.left + this.w - 104, var3, 92, 20).build());
      if (this.page > 0 || this.provider != null) {
         this.method_37063(
            kN.button(
                  this.field_22793,
                  this.entityId,
                  class_2561.method_43471(this.provider != null ? "bonfie.tutorial.ai.to_list" : "bonfie.tutorial.back"),
                  b -> {
                     if (this.provider != null) {
                        this.provider = null;
                        this.method_41843();
                     } else {
                        this.turn(this.page - 1);
                     }
                  }
               )
               .dimensions(this.left + this.w - 104 - 84, var3, 80, 20)
               .build()
         );
      }
   }

   private void addPickerButtons(int btnY) {
      AiProvider[] var2 = AiProvider.values();
      byte var3 = 3;
      byte var4 = 3;
      int var5 = (this.w - 24 - var4 * (var3 - 1)) / var3;
      byte var6 = 16;
      int var7 = (var2.length + var3 - 1) / var3;
      this.gridTop = btnY - 8 - var7 * (var6 + var4);

      for (int var8 = 0; var8 < var2.length; var8++) {
         AiProvider var9 = var2[var8];
         int var10 = this.left + 12 + var8 % var3 * (var5 + var4);
         int var11 = this.gridTop + var8 / var3 * (var6 + var4);
         this.method_37063(kN.button(this.field_22793, this.entityId, class_2561.method_43470(var9.getId()), b -> {
            this.provider = var9;
            this.method_41843();
         }).dimensions(var10, var11, var5, var6).build());
      }
   }

   private void turn(int next) {
      this.page = Math.max(0, Math.min(this.lastPage(), next));
      this.provider = null;
      this.method_41843();
   }

   private void finish() {
      if (this.onFinish != null) {
         this.onFinish.run();
      } else {
         this.field_22787.method_1507(this.parent);
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = this.pal();
      kN.panel(ctx, this.left, this.top, this.w, this.h, var5);
      ctx.method_51427(new class_1799(this.tutorial.icon()), this.left + 12, this.top + 9);
      class_5250 var6 = class_2561.method_43469("bonfie.tutorial.page", new Object[]{this.page + 1, this.lastPage() + 1});
      int var7 = this.field_22793.method_27525(var6);
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43471("bonfie.tutorial.label").method_27693(" · ").method_10852(this.field_22785),
         this.left + 34,
         this.top + 13,
         this.w - 34 - var7 - 20,
         var5.title()
      );
      ctx.method_51439(this.field_22793, var6, this.left + this.w - 12 - var7, this.top + 13, var5.subtitle(), false);
      ctx.method_25294(this.left + 12, this.top + 30, this.left + this.w - 12, this.top + 31, kN.alpha(var5.accent(), 90));
      class_5250 var8;
      if (this.onPicker() && this.provider != null) {
         var8 = class_2561.method_43469(
            "bonfie.ui.ai_provider_row", new Object[]{this.provider.getId(), class_2561.method_43471("bonfie.ai.provider." + this.provider.getId())}
         );
      } else if (this.onPicker()) {
         var8 = class_2561.method_43471("bonfie.tutorial.ai.pick.head");
      } else {
         var8 = class_2561.method_43471(this.tutorial.headKey(this.page));
      }

      kN.text(ctx, this.field_22793, var8, this.left + 14, this.top + 38, this.w - 28, var5.accent());
      int var9 = this.top + 54;
      int var10 = this.onPicker() && this.provider != null ? this.top + this.h - 58 : (this.onPicker() ? this.gridTop - 3 : this.top + this.h - 40);
      float var11 = Math.max(0.7F, Math.min(1.0F, (float)(var10 - var9) / Math.max(1, this.lines.size() * 11)));
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(this.left + 14, var9, 0.0F);
      ctx.method_51448().method_22905(var11, var11, 1.0F);
      byte var12 = 0;

      for (class_5481 var14 : this.lines) {
         if (var9 + (var12 + 11) * var11 > var10) {
            break;
         }

         ctx.method_51430(this.field_22793, var14, 0, var12, var5.label(), false);
         var12 += 11;
      }

      ctx.method_51448().method_22909();
      if (this.onPicker() && this.provider != null && !this.provider.getKeyUrl().isBlank()) {
         ctx.method_51439(this.field_22793, class_2561.method_43470(this.provider.getKeyUrl()), this.left + 140, this.top + this.h - 48, -8410648, false);
      }

      if (this.onPicker() && this.provider != null) {
         super.method_25394(ctx, mouseX, mouseY, delta);
      } else {
         int var18 = this.lastPage() + 1;
         int var19 = var18 * 8 - 3;
         int var15 = this.left + (this.w - var19) / 2;

         for (int var16 = 0; var16 < var18; var16++) {
            int var17 = var16 == this.page ? var5.accent() : kN.alpha(var5.subtitle(), 90);
            ctx.method_25294(var15 + var16 * 8, this.top + this.h - 36, var15 + var16 * 8 + 5, this.top + this.h - 34, var17);
         }

         super.method_25394(ctx, mouseX, mouseY, delta);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
