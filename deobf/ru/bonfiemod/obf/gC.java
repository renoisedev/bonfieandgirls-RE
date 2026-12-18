package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_407;
import net.minecraft.class_437;
import net.minecraft.class_5481;
import ru.bonfiemod.ai.AiProvider;

public class gC extends class_437 {
   private static final int PANEL_W = 300;
   private final class_437 parent;
   private static final int PANEL_H = 150;
   private final AiProvider provider;
   private List<class_5481> wrapped = List.of();

   public gC(AiProvider provider, class_437 parent) {
      super(class_2561.method_43469("bonfie.ui.ai_guide_title", new Object[]{providerx.getId()}));
      this.provider = providerx;
      this.parent = parentx;
   }

   private int girlId() {
      return this.parent instanceof iX var1 ? var1.entityId() : -1;
   }

   protected void method_25426() {
      int var1 = this.field_22789 / 2 - 150;
      int var2 = this.field_22790 / 2 - 75;
      this.wrapped = this.field_22793.method_1728(class_2561.method_43471(this.provider.getGuideKey()), 276);
      int var3 = var2 + 150 - 28;
      String var4 = this.provider.getKeyUrl();
      if (!var4.isBlank()) {
         this.method_37063(
            kN.button(
                  this.field_22793, this.girlId(), class_2561.method_43471("bonfie.ui.ai_guide_open"), b -> this.field_22787.method_1507(new class_407(ok -> {
                     if (ok) {
                        class_156.method_668().method_670(var4);
                     }

                     this.field_22787.method_1507(this);
                  }, var4, true))
               )
               .dimensions(var1 + 12, var3, 140, 20)
               .build()
         );
      }

      this.method_37063(
         kN.button(this.field_22793, this.girlId(), class_2561.method_43471("bonfie.ui.ai_key_back"), b -> this.field_22787.method_1507(this.parent))
            .dimensions(var1 + 300 - 92, var3, 80, 20)
            .build()
      );
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - 150;
      int var6 = this.field_22790 / 2 - 75;
      iX.drawPanel(context, var5, var6, 300, 150, iX.paletteFor(iX.companionVariant(this.girlId())));
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var6 + 10, -1);
      int var7 = var6 + 30;

      for (class_5481 var9 : this.wrapped) {
         context.method_35720(this.field_22793, var9, var5 + 12, var7, -2565928);
         var7 += 11;
      }

      String var10 = this.provider.getKeyUrl();
      if (!var10.isBlank()) {
         context.method_27535(this.field_22793, class_2561.method_43470(var10), var5 + 12, var6 + 150 - 46, -8410648);
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public boolean method_25421() {
      return false;
   }
}
