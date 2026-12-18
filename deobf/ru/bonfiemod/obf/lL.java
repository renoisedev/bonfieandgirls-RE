package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import ru.bonfiemod.entity.BonfieMode;

public final class lL extends class_437 {
   private static final List<lK> COMMANDS = List.of(
      new lK("bonfie.quick.inventory", kL.BAG, lJ.INVENTORY),
      new lK("bonfie.quick.follow", kL.PERSON, lJ.FOLLOW),
      new lK("bonfie.quick.sit", kL.HOME, lJ.SIT),
      new lK("bonfie.quick.select", kL.GRID, lJ.SELECT),
      new lK("bonfie.quick.touch", kL.TOUCH, lJ.TOUCH),
      new lK("bonfie.hand_hold.quick", kL.TOUCH, lJ.HAND_HOLD),
      new lK("bonfie.quick.cancel", kL.BACK, lJ.CANCEL)
   );
   private static final float FIRST_CENTER = -90.0F;
   private static final int OUTER_RADIUS = 112;
   private int selected = -1;
   private static final int LABEL_RADIUS = 80;
   private static final float SECTOR = 51.42857F;
   private static final int INNER_RADIUS = 36;
   private final int entityId;

   private void activate() {
      if (this.selected >= 0 && this.selected < COMMANDS.size()) {
         lJ var1 = COMMANDS.get(this.selected).action();
         switch (var1) {
            case INVENTORY:
               this.sendEntity(Ev.OPEN_INVENTORY);
               break;
            case FOLLOW:
               this.sendMode(BonfieMode.FOLLOW);
               break;
            case SIT:
               this.sendEntity(Ev.SIT_AND_WAIT);
               break;
            case SELECT:
               this.playClick();
               if (this.field_22787 != null) {
                  this.field_22787.method_1507(new lO(this.entityId));
               }

               return;
            case TOUCH:
               this.playClick();
               GirlEntity var2 = this.girl();
               if (var2 != null) {
                  dH.toggle(var2);
               }

               this.method_25419();
               return;
            case CANCEL:
               this.sendEntity(Ev.CANCEL_TASKS);
               break;
            case HAND_HOLD:
               this.sendEntity(Ev.TOGGLE_HAND_HOLD);
         }

         this.playClick();
         this.method_25419();
      } else {
         this.method_25419();
      }
   }

   private void drawLabel(class_332 context, lK command, int cx, int cy, float angle, int color) {
      double var7 = Math.toRadians(angle);
      int var9 = cx + (int)Math.round(Math.cos(var7) * 80.0);
      int var10 = cy + (int)Math.round(Math.sin(var7) * 80.0);
      kN.glyph(context, command.glyph(), var9 - 5, var10 - 12, 10, color);
      String var11 = command.action() == lJ.HAND_HOLD && this.girl() != null && this.girl().getHandHolderId() >= 0 ? "bonfie.hand_hold.release" : command.key();
      List var12 = this.field_22793.method_1728(class_2561.method_43471(var11), 58);
      int var13 = var10 + 1 - Math.max(0, var12.size() - 1) * 4;

      for (class_5481 var15 : var12) {
         context.method_35719(this.field_22793, var15, var9, var13, color);
         var13 += 9;
      }
   }

   public boolean method_25421() {
      return false;
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   private int selectedAt(double dx, double dy) {
      double var5 = Math.sqrt(dx * dx + dy * dy);
      if (!(var5 < 36.0) && !(var5 > 130.0)) {
         double var7 = Math.toDegrees(Math.atan2(dy, dx));
         double var9 = (var7 - -90.0 + 25.714285F + 360.0) % 360.0;
         return Math.min(COMMANDS.size() - 1, (int)(var9 / 51.42857F));
      } else {
         return -1;
      }
   }

   private void sendEntity(class_2960 channel) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      ClientPlayNetworking.send(channel, var2);
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0) {
         this.activate();
      } else {
         this.method_25419();
      }

      return true;
   }

   private void playClick() {
      if (this.field_22787 != null) {
         boolean var1 = this.selected >= 0 && this.selected < COMMANDS.size() && COMMANDS.get(this.selected).action() == lJ.CANCEL;
         kJ.play(this.field_22787.method_1483(), var1);
      }
   }

   private void sendMode(BonfieMode mode) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      var2.writeByte(mode.getId());
      ClientPlayNetworking.send(Ev.SET_MODE, var2);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      int var5 = this.field_22789 / 2;
      int var6 = this.field_22790 / 2;
      this.selected = this.selectedAt(mouseX - var5, mouseY - var6);
      iV var7 = this.palette();
      context.method_25294(0, 0, this.field_22789, this.field_22790, 1912998416);
      wedge(context, var5, var6, 116.0F, 124.0F, 0.0F, 360.0F, kN.alpha(var7.accentDim(), 80));
      wedge(context, var5, var6, 121.0F, 123.0F, 0.0F, 360.0F, kN.alpha(var7.title(), 145));

      for (int var8 = 0; var8 < COMMANDS.size(); var8++) {
         float var9 = -90.0F + var8 * 51.42857F;
         int var10 = var8 == this.selected ? kN.alpha(kN.mix(var7.accentDim(), var7.accent(), 0.42F), 216) : kN.alpha(var7.panelTop(), 198);
         wedge(context, var5, var6, 38.0F, 109.0F, var9 - 25.714285F + 2.5F, var9 + 25.714285F - 2.5F, var10);
         wedge(
            context,
            var5,
            var6,
            109.0F,
            112.0F,
            var9 - 25.714285F + 2.5F,
            var9 + 25.714285F - 2.5F,
            kN.alpha(var8 == this.selected ? var7.title() : var7.accent(), 235)
         );
         wedge(context, var5, var6, 36.0F, 38.0F, var9 - 25.714285F + 2.5F, var9 + 25.714285F - 2.5F, kN.alpha(var7.accent(), 185));
         this.drawLabel(context, COMMANDS.get(var8), var5, var6, var9, var8 == this.selected ? var7.title() : var7.label());
      }

      wedge(context, var5, var6, 0.0F, 33.0F, 0.0F, 360.0F, kN.alpha(var7.panelBot(), 238));
      GirlEntity var15 = this.girl();
      if (var15 != null) {
         kL var16 = kN.specialtyGlyph(var15);
         kN.glyph(context, var16, var5 - 8, var6 - 13, 16, var7.accent());

         for (int var18 = 0; var18 < 4; var18++) {
            double var11 = Math.toRadians(45 + var18 * 90);
            int var13 = var5 + (int)Math.round(Math.cos(var11) * 132.0);
            int var14 = var6 + (int)Math.round(Math.sin(var11) * 132.0);
            kN.glyph(context, var16, var13 - 4, var14 - 4, 8, kN.alpha(var7.accent(), 150));
         }
      }

      Object var17 = var15 == null ? class_2561.method_43471("bonfie.quick.title") : var15.girlDisplayName();
      context.method_27534(this.field_22793, (class_2561)var17, var5, var6 + 9, var7.title());
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.quick.hint"), var5, var6 + 112 + 12, -2632482);
   }

   private static void wedge(class_332 context, int cx, int cy, float inner, float outer, float start, float end, int color) {
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShader(class_757::method_34540);
      Matrix4f var8 = context.method_51448().method_23760().method_23761();
      class_287 var9 = class_289.method_1348().method_1349();
      var9.method_1328(class_5596.field_27382, class_290.field_1576);
      int var10 = Math.max(8, (int)Math.ceil(Math.abs(end - start) / 4.0F));

      for (int var11 = 0; var11 < var10; var11++) {
         double var12 = Math.toRadians(start + (end - start) * var11 / var10);
         double var14 = Math.toRadians(start + (end - start) * (var11 + 1) / var10);
         vertex(var9, var8, cx + Math.cos(var12) * inner, cy + Math.sin(var12) * inner, color);
         vertex(var9, var8, cx + Math.cos(var12) * outer, cy + Math.sin(var12) * outer, color);
         vertex(var9, var8, cx + Math.cos(var14) * outer, cy + Math.sin(var14) * outer, color);
         vertex(var9, var8, cx + Math.cos(var14) * inner, cy + Math.sin(var14) * inner, color);
      }

      class_289.method_1348().method_1350();
      RenderSystem.disableBlend();
   }

   private static void vertex(class_287 buffer, Matrix4f matrix, double x, double y, int color) {
      buffer.method_22918(matrix, (float)x, (float)y, 0.0F).method_1336(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, color >>> 24 & 0xFF).method_1344();
   }

   public lL(int entityId) {
      super(class_2561.method_43471("bonfie.quick.title"));
      this.entityId = entityIdx;
   }

   public boolean method_16803(int keyCode, int scanCode, int modifiers) {
      if (dp.matches(keyCode, scanCode)) {
         this.activate();
         return true;
      } else {
         return super.method_16803(keyCode, scanCode, modifiers);
      }
   }

   private iV palette() {
      GirlEntity var1 = this.girl();
      return var1 == null ? iX.paletteFor(null) : iX.paletteForGirl(var1);
   }
}
