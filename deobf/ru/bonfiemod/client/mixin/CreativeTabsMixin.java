package ru.bonfiemod.client.mixin;

import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1761;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_465;
import net.minecraft.class_481;
import net.minecraft.class_7923;
import net.minecraft.class_1761.class_7915;
import net.minecraft.class_481.class_483;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.client.render.BonfieHeadIcon;
import ru.bonfiemod.obf.kP;
import ru.bonfiemod.obf.kQ;

@Mixin(class_481.class)
public abstract class CreativeTabsMixin extends class_465<class_483> {
   @Shadow
   private static class_1761 field_2896;

   @Shadow
   private int method_47422(class_1761 group) {
      throw new AssertionError();
   }

   @Shadow
   protected boolean method_2463(class_1761 group, double mouseX, double mouseY) {
      throw new AssertionError();
   }

   private CreativeTabsMixin(class_483 handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
   }

   @Redirect(
      method = "drawBackground",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIII)V")
   )
   private void bonfie$background(class_332 context, class_2960 texture, int x, int y, int u, int v, int width, int height) {
      kP var9 = kQ.palette(field_2896);
      if (var9 == null) {
         context.method_25302(texture, x, y, u, v, width, height);
      } else if (width == this.field_2792 && height == this.field_2779) {
         kQ.panel(context, x, y, width, height, var9);
      } else {
         context.method_25296(x + 2, y + 1, x + width - 2, y + height - 1, var9.light(), var9.accent());
         context.method_25294(x + 4, y + 6, x + width - 4, y + 7, -2142025627);
         context.method_25294(x + 4, y + 9, x + width - 4, y + 10, -2142025627);
      }
   }

   @Inject(method = "drawForeground", at = @At("HEAD"), cancellable = true)
   private void bonfie$title(class_332 context, int mouseX, int mouseY, CallbackInfo ci) {
      kP var5 = kQ.palette(field_2896);
      if (var5 != null) {
         context.method_51439(this.field_22793, field_2896.method_7737(), 8, 6, var5.light(), false);
         ci.cancel();
      }
   }

   @Inject(
      method = "renderTabIcon",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIII)V"),
      cancellable = true
   )
   private void bonfie$tab(class_332 context, class_1761 group, CallbackInfo ci) {
      kP var4 = kQ.palette(group);
      if (var4 != null) {
         boolean var5 = group == field_2896;
         boolean var6 = group.method_47309() == class_7915.field_41049;
         int var7 = this.field_2776 + this.method_47422(group);
         int var8 = this.field_2800 + (var6 ? -28 : this.field_2779 - 4);
         context.method_25296(var7 + 1, var8 + 1, var7 + 25, var8 + 31, var4.top(), var4.bottom());
         kQ.frame(context, var7, var8, 26, 32, var5 ? var4.light() : var4.accent());
         int var9 = var5 ? 160 + (int)(35.0 * (1.0 + Math.sin(kQ.time() * 3.0))) : 100;
         context.method_25294(var7 + 3, var8 + (var6 ? 3 : 28), var7 + 23, var8 + (var6 ? 4 : 29), var9 << 24 | var4.accent() & 16777215);
         context.method_51448().method_22903();
         context.method_51448().method_46416(0.0F, 0.0F, 100.0F);
         double var10 = var5 && kQ.time() > 0.0 ? Math.sin(kQ.time() * 2.0) * 0.7 : 0.0;
         context.method_51448().method_22904(0.0, var10, 0.0);
         kQ.icon(context, group, var7 + 4, var8 + (var6 ? 8 : 6), 18);
         context.method_51448().method_22909();
         ci.cancel();
      }
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void bonfie$headHover(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      if (kQ.palette(field_2896) != null) {
         class_1735 var6 = this.field_2787;
         BonfieHeadIcon.onHover(var6 != null && var6.method_7681() ? var6 : null);
      }
   }

   @Inject(method = "mouseScrolled", at = @At("HEAD"))
   private void bonfie$headScroll(double mouseX, double mouseY, double amount, CallbackInfoReturnable<Boolean> cir) {
      if (kQ.palette(field_2896) != null) {
         BonfieHeadIcon.onScroll();
      }
   }

   @Inject(method = "onMouseClick", at = @At("HEAD"))
   private void bonfie$headPick(class_1735 slot, int slotId, int button, class_1713 actionType, CallbackInfo ci) {
      if (slot != null && slot.method_7681() && kQ.palette(field_2896) != null) {
         BonfieHeadIcon.onPick();
      }
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"))
   private void bonfie$headPoke(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
      if (button == 0) {
         class_1761 var7 = (class_1761)class_7923.field_44687.method_10223(new class_2960("bonfie", "parts"));
         if (var7 != null && this.method_2463(var7, mouseX, mouseY)) {
            if (field_2896 == var7) {
               BonfieHeadIcon.onPoke();
            } else {
               BonfieHeadIcon.onGreet();
            }
         }
      }
   }
}
