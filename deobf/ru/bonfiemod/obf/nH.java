package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3486;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class nH implements HudRenderCallback {
   private long lastFrame;
   private GirlEntity previous;
   private static boolean registered;
   private float displayed;

   private static void drawName(class_332 context, class_327 font, class_2561 name, int x, int y, int width, int color) {
      int var7 = font.method_27525(class_2561.method_43470("…").method_10862(name.method_10866()));
      if (width >= var7) {
         Object var8 = font.method_27525(name) <= width
            ? name
            : class_2561.method_43470(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(
                     font.method_27527().method_27494(name.getString(), width - var7, name.method_10866())
                  )
               )
               .method_10862(name.method_10866());
         context.method_51439(font, (class_2561)var8, x, y, color, false);
      }
   }

   public static boolean replacesHearts(class_310 client, class_1309 entity) {
      return registered
         && entity instanceof GirlEntity var2
         && client.field_1724 != null
         && client.method_1560() == client.field_1724
         && client.field_1724.method_5854() == var2
         && !var2.isCarryingInArms();
   }

   public static int ornamentCode(String girl) {
      if ("bonfie".equals(girl)) {
         return 1;
      } else {
         for (CompanionVariant var4 : CompanionVariant.values()) {
            if (var4.getId().equals(girl)) {
               return var4.ordinal() + 2;
            }
         }

         return 1;
      }
   }

   public void onHudRender(class_332 context, float tickDelta) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1724 != null
         && var3.field_1687 != null
         && !var3.field_1690.field_1842
         && var3.field_1724.method_5854() instanceof GirlEntity var4
         && replacesHearts(var3, var4)) {
         float var27 = Math.max(0.0F, var4.method_6032());
         float var6 = Math.max(0.01F, var4.method_6063());
         float var7 = Math.max(0.0F, Math.min(1.0F, var27 / var6));
         long var8 = System.nanoTime();
         if (this.previous == var4 && this.lastFrame != 0L) {
            this.displayed = this.displayed + (var7 - this.displayed) * (1.0F - (float)Math.exp(-12.0 * Math.min(0.15, (var8 - this.lastFrame) / 1.0E9)));
         } else {
            this.displayed = var7;
         }

         this.previous = var4;
         this.lastFrame = var8;
         boolean var10 = var3.field_1761 != null
            && var3.field_1761.method_2908()
            && (var3.field_1724.method_5777(class_3486.field_15517) || var3.field_1724.method_5669() < var3.field_1724.method_5748());
         float var11 = var3.field_1705 instanceof nG var12 ? var12.bonfie$rideRetainedHealth() : var3.field_1724.method_6032();
         nI var28 = nJ.at(
            context.method_51421(),
            context.method_51443(),
            var3.field_1724.method_6063(),
            var3.field_1724.method_6032(),
            var11,
            var3.field_1724.method_6067(),
            var10
         );
         iV var29 = iX.paletteForGirl(var4);
         int var14 = var28.x();
         int var15 = var28.y();
         int var16 = var28.width();
         int var17 = var28.height();
         context.method_25296(var14 + 1, var15 + 1, var14 + var16 - 1, var15 + var17 - 1, kN.alpha(var29.panelTop(), 155), kN.alpha(var29.panelBot(), 140));
         kN.outline(context, var14, var15, var16, var17, kN.alpha(var29.accent(), 150));
         kN.glyph(context, kN.specialtyGlyph(var4), var14 + 6, var15 + 5, 9, var29.accent());
         ornaments(context, var4.girlAssetId(), var14, var15, var16, var29.accent());
         class_5250 var18 = class_2561.method_43469("bonfie.ride_health.value", new Object[]{dv.health(var27), dv.health(var6)});
         int var19 = var3.field_1772.method_27525(var18);
         int var20 = var7 < 0.25F ? kN.mix(var29.accent(), -30567, 0.65F + 0.25F * (float)Math.sin(var8 / 2.8E8)) : var29.title();
         int var21 = var7 < 0.25F ? var20 : var29.accent();
         drawName(
            context,
            var3.field_1772,
            var4.girlDisplayName().method_27661().method_27694(style -> style.method_10982(true)),
            var14 + 21,
            var15 + 4,
            Math.max(0, var16 - var19 - 46),
            var29.title()
         );
         kN.glyph(context, kL.HEART, var14 + var16 - var19 - 18, var15 + 5, 7, var20);
         context.method_51439(var3.field_1772, var18, var14 + var16 - var19 - 7, var15 + 4, var20, false);
         int var22 = var14 + 7;
         int var23 = var15 + 18;
         int var24 = var16 - 14;
         context.method_25294(var22, var23, var22 + var24, var23 + 6, -1726999523);
         int var25 = Math.round(var24 * this.displayed);
         if (var25 > 0) {
            context.method_25296(var22, var23, var22 + var25, var23 + 6, var21, kN.mix(var21, var29.accentDim(), 0.4F));
            context.method_25294(var22, var23, var22 + var25, var23 + 1, kN.mix(var21, -1, 0.3F));
         }

         for (int var26 = 1; var26 < 4; var26++) {
            context.method_25294(var22 + var24 * var26 / 4, var23, var22 + var24 * var26 / 4 + 1, var23 + 6, 1141904413);
         }
      } else {
         this.previous = null;
         this.lastFrame = 0L;
      }
   }

   public static void register() {
      if (!registered) {
         HudRenderCallback.EVENT.register(new nH());
         registered = true;
      }
   }

   private static void ornaments(class_332 context, String girl, int x, int y, int width, int color) {
      int var6 = ornamentCode(girl);
      context.method_25294(x + 6, y, x + 20, y + 1, color);

      for (int var7 = 0; var7 < 6; var7++) {
         if ((var6 & 1 << var7) != 0) {
            int var8 = x + width - 9 - var7 * 4;
            context.method_25294(var8, y, var8 + 2, y + 1, color);
            context.method_25294(var8 + 1, y + 1, var8 + 2, y + 2, kN.alpha(color, 130));
         }
      }
   }
}
