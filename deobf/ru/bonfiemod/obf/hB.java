package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.client.render.GirlPortrait;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class hB extends class_437 {
   private static final int HOTBAR_GAP = 31;
   private static final float TYPEWRITER_GLYPHS_PER_SECOND = 31.0F;
   private final boolean fromMenu;
   private static final int PANEL_MIN_W = 270;
   private int panelH;
   private int panelLeft;
   private float portraitHover;
   private long lastPortraitFrame;
   private int portraitIdleTicks;
   private final String speakerName;
   private int totalGlyphs;
   private int portraitHeight;
   private int panelTop;
   private int portraitSize;
   private final String dialogueKey;
   private final int entityId;
   private final GirlPortrait.Camera portraitCamera;
   private static final int RESPONSE_H = 27;
   private final List<iU> responseButtons;
   private boolean responsesAdded;
   private int portraitX;
   private List<String> wrappedLines = List.of();
   private boolean portraitBeside;
   private boolean responseSent;
   private iV palette;
   private static final int PANEL_PAD = 14;
   private int panelW;
   private final List<String> options;
   private static final int SCREEN_MARGIN = 8;
   private static final int SIDE_GAP = 11;
   private static final int PANEL_MAX_W = 410;
   private int textTop;
   private final String nodeId;
   private static final float DIALOGUE_GAZE_RAISE = 0.12F;
   private int portraitY;
   private int focusHeartbeat;
   private long typewriterStartedNanos;
   private static final int RESPONSE_GAP = 5;

   public void method_25393() {
      super.method_25393();
      if (!this.responsesAdded && this.visibleGlyphs() >= this.totalGlyphs) {
         this.addResponses();
      }

      if (--this.focusHeartbeat <= 0) {
         this.focusHeartbeat = 20;
         this.sendEntity(Ev.MENU_FOCUS);
      }

      if (--this.portraitIdleTicks <= 0) {
         this.portraitIdleTicks = 140 + ThreadLocalRandom.current().nextInt(121);
         if (this.girl() != null) {
            this.sendEntity(Ev.MENU_PORTRAIT_IDLE);
         }
      }
   }

   private void drawPortrait(class_332 context, int mouseX, int mouseY) {
      boolean var4 = this.portraitHovered(mouseX, mouseY);
      long var5 = System.nanoTime();
      float var7 = (float)Math.min(0.1, (var5 - this.lastPortraitFrame) / 1.0E9);
      this.portraitHover = this.portraitHover + ((var4 ? 1.0F : 0.0F) - this.portraitHover) * (1.0F - (float)Math.exp(-var7 * 14.0F));
      this.lastPortraitFrame = var5;
      context.method_25294(this.portraitX + 5, this.portraitY + 6, this.portraitX + this.portraitSize + 5, this.portraitY + this.portraitHeight + 6, 1107296256);
      kN.surface(context, this.portraitX, this.portraitY, this.portraitSize, this.portraitHeight, this.pal(), 0.22F + this.portraitHover * 0.78F, false);
      GirlEntity var8 = this.girl();
      if (var8 != null) {
         context.method_44379(this.portraitX + 3, this.portraitY + 3, this.portraitX + this.portraitSize - 3, this.portraitY + this.portraitHeight - 3);
         CompanionVariant var9 = iX.companionVariant(this.entityId);
         int var10 = ir.portraitScale(var9, var8, this.portraitSize + 4, this.portraitSize);
         float var11 = clamp((mouseX - (this.portraitX + this.portraitSize / 2.0F)) / Math.max(72.0F, this.portraitSize * 1.25F));
         float var12 = clamp((mouseY - (this.portraitY + this.portraitHeight / 2.0F)) / Math.max(58.0F, (float)this.portraitHeight));
         FaceAnimator var13 = FaceAnimator.of(var8);
         var13.beginPreviewGaze(var8, var11, var12);

         try {
            if (GirlPortrait.canFrameHead(var8)) {
               if (ir.usesMobPortrait(var8)) {
                  GirlPortrait.drawHead(context, this.portraitX, this.portraitY, this.portraitSize, var10, var8, this.portraitCamera);
               } else {
                  GirlPortrait.drawBust(context, this.portraitX, this.portraitY, this.portraitSize, var10, var8, this.portraitCamera);
               }
            } else {
               int var14 = ir.portraitRaise(var9, var8, var10, this.portraitHeight) + (ir.usesBonfiePortrait(var8) ? 0 : Math.round(var10 * 0.12F));
               GirlPortrait.draw(
                  context, this.portraitX + this.portraitSize / 2, this.portraitY + this.portraitHeight + Math.round(var10 * 2.09F) - var14, var10, var8
               );
            }
         } finally {
            var13.endPreviewGaze();
            context.method_44380();
         }

         int var20 = Math.max(9, this.portraitSize / 6);
         kN.glyph(
            context,
            kN.specialtyGlyph(var8),
            this.portraitX + this.portraitSize - var20 - 4,
            this.portraitY + this.portraitHeight - var20 - 4,
            var20,
            kN.mix(this.pal().accent(), this.pal().title(), this.portraitHover * 0.45F)
         );
      }

      byte var18 = 9;
      int var19 = kN.mix(this.pal().accent(), this.pal().title(), this.portraitHover * 0.35F);
      context.method_25294(this.portraitX - 1, this.portraitY - 1, this.portraitX + var18, this.portraitY + 1, var19);
      context.method_25294(this.portraitX - 1, this.portraitY - 1, this.portraitX + 1, this.portraitY + var18, var19);
      context.method_25294(this.portraitX + this.portraitSize - var18, this.portraitY - 1, this.portraitX + this.portraitSize + 1, this.portraitY + 1, var19);
      context.method_25294(this.portraitX + this.portraitSize - 1, this.portraitY - 1, this.portraitX + this.portraitSize + 1, this.portraitY + var18, var19);
   }

   private void choose(int index) {
      if (!this.responseSent) {
         this.responseSent = true;

         for (iU var3 : this.responseButtons) {
            var3.field_22763 = false;
         }

         class_2540 var4 = PacketByteBufs.create();
         var4.writeInt(this.entityId);
         var4.method_10814(this.nodeId);
         var4.writeInt(index);
         ClientPlayNetworking.send(Ev.DIALOGUE_CHOICE, var4);
      }
   }

   private static int glyphCount(String text) {
      return text.codePointCount(0, text.length());
   }

   public hB(int entityId, String speakerName, String nodeId, String dialogueKey, List<String> options, boolean fromMenu) {
      super(class_2561.method_43471(speakerNamex));
      this.responseButtons = new ArrayList<>();
      this.portraitIdleTicks = 55;
      this.lastPortraitFrame = System.nanoTime();
      this.portraitCamera = new GirlPortrait.Camera();
      this.entityId = entityIdx;
      this.speakerName = speakerNamex;
      this.nodeId = nodeIdx;
      this.dialogueKey = dialogueKeyx;
      this.options = List.copyOf(optionsx);
      this.fromMenu = fromMenux;
   }

   private int visibleGlyphs() {
      if (this.typewriterStartedNanos == 0L) {
         return 0;
      } else {
         double var1 = Math.max(0L, System.nanoTime() - this.typewriterStartedNanos) / 1.0E9;
         return Math.min(this.totalGlyphs, (int)(var1 * 31.0));
      }
   }

   private void addResponse(int index, int x, int y, int w) {
      boolean var5 = this.options.isEmpty();
      class_5250 var6 = var5 ? class_2561.method_43471("bonfie.dialogue_screen.1") : class_2561.method_43471(this.options.get(index));
      class_1799 var7 = var5 ? new class_1799(class_1802.field_8449) : class_1799.field_8037;
      iU var8 = new iU(this.field_22793, x, y, w, 27, var6, button -> {
         if (var5) {
            this.leave();
         } else {
            this.choose(index);
         }
      }, var7, this.pal());
      var8.field_22763 = !this.responseSent;
      this.responseButtons.add(var8);
      this.method_37063(var8);
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0 && this.girl() != null && this.portraitHovered(mouseX, mouseY)) {
         if (this.field_22787 != null) {
            kJ.play(this.field_22787.method_1483(), false);
         }

         this.sendEntity(Ev.MENU_PORTRAIT_PET);
         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   public boolean method_25422() {
      return !cK.active();
   }

   private static float clamp(float value) {
      return Math.max(-1.0F, Math.min(1.0F, value));
   }

   public boolean method_25421() {
      return false;
   }

   private int responseColumnY(int rows) {
      int var2 = columnHeight(rows);
      return var2 <= this.panelH ? this.panelTop + (this.panelH - var2) / 2 : this.panelTop + this.panelH - var2;
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   private void sendEntity(class_2960 channel) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      ClientPlayNetworking.send(channel, var2);
   }

   public void leave() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.fromMenu ? new hA(this.entityId) : null);
      }
   }

   public hB(int entityId, String nodeId, String dialogueKey, List<String> options) {
      this(entityIdx, "entity.bonfie.bonfie", nodeIdx, dialogueKeyx, optionsx, false);
   }

   private iV pal() {
      if (this.palette == null) {
         this.palette = iX.paletteFor(iX.companionVariant(this.entityId));
      }

      return this.palette;
   }

   private boolean portraitHovered(double mouseX, double mouseY) {
      return mouseX >= this.portraitX
         && mouseX < this.portraitX + this.portraitSize
         && mouseY >= this.portraitY
         && mouseY < this.portraitY + this.portraitHeight;
   }

   protected void method_25426() {
      this.responsesAdded = false;
      this.responseButtons.clear();
      this.panelW = Math.min(410, Math.max(270, Math.round(this.field_22789 * 0.52F)));
      this.panelW = Math.min(this.panelW, this.field_22789 - 16);
      this.portraitSize = this.field_22790 < 270 ? 58 : 78;
      int var1 = ir.portraitScale(iX.companionVariant(this.entityId), this.girl(), this.portraitSize + 4, this.portraitSize);
      this.portraitHeight = ir.portraitHeight(this.girl(), var1, this.portraitSize);
      this.portraitBeside = ir.usesFittedPortrait(this.girl()) && this.field_22790 < 270 && (this.field_22789 - this.panelW) / 2 - 11 - 8 < 116;
      if (this.portraitBeside) {
         this.panelW = Math.min(this.panelW, Math.max(80, this.field_22789 - 24 - 11 - this.portraitSize));
      }

      this.wrapDialogue();
      byte var2 = 10;
      int var3 = this.options.isEmpty() ? 1 : this.options.size();
      int var4 = (this.field_22789 - this.panelW) / 2 - 11 - 8;
      int var5 = this.field_22790 - 31 - this.panelH - this.portraitHeight - var2 - 5 - 8;
      if (!this.portraitBeside && ir.usesFittedPortrait(this.girl()) && var4 < 116 && var5 < columnHeight((var3 + 1) / 2)) {
         this.portraitBeside = true;
         this.panelW = Math.min(this.panelW, Math.max(80, this.field_22789 - 24 - 11 - this.portraitSize));
         this.wrapDialogue();
      }

      this.panelLeft = this.portraitBeside ? 8 + this.portraitSize + 11 : (this.field_22789 - this.panelW) / 2;
      this.panelTop = this.field_22790 - 31 - this.panelH;
      int var6 = 8 + (this.portraitBeside ? 0 : this.portraitHeight + var2);
      if (this.panelTop < var6) {
         this.panelTop = var6;
      }

      this.portraitX = this.portraitBeside ? 8 : this.field_22789 / 2 - this.portraitSize / 2;
      this.portraitY = this.portraitBeside ? Math.max(8, this.panelTop + this.panelH - this.portraitHeight) : this.panelTop - this.portraitHeight - var2;
      this.textTop = this.panelTop + 27;
      if (this.typewriterStartedNanos == 0L) {
         this.typewriterStartedNanos = System.nanoTime();
      }

      if (this.visibleGlyphs() >= this.totalGlyphs) {
         this.addResponses();
      }
   }

   private static String glyphPrefix(String text, int count) {
      if (count <= 0) {
         return "";
      } else {
         int var2 = glyphCount(text);
         return count >= var2 ? text : text.substring(0, text.offsetByCodePoints(0, count));
      }
   }

   private static String plain(class_5481 ordered) {
      StringBuilder var1 = new StringBuilder();
      ordered.accept((index, style, codePoint) -> {
         var1.appendCodePoint(codePoint);
         return true;
      });
      return var1.toString();
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      this.drawPortrait(context, mouseX, mouseY);
      this.renderDialogue(context);
      super.method_25394(context, mouseX, mouseY, delta);
      if (this.girl() != null && this.portraitHovered(mouseX, mouseY)) {
         context.method_51438(this.field_22793, class_2561.method_43471("bonfie.physical_screen.2"), mouseX, mouseY);
      }
   }

   private void addResponses() {
      if (!this.responsesAdded) {
         this.responsesAdded = true;
         int var1 = this.options.isEmpty() ? 1 : this.options.size();
         int var2 = (this.field_22789 - this.panelW) / 2 - 11 - 8;
         if (var2 >= 116 && !this.portraitBeside) {
            int var14 = Math.min(214, var2);
            int var15 = (var1 + 1) / 2;
            int var16 = var1 / 2;
            int var17 = this.responseColumnY(var15);
            int var18 = this.responseColumnY(var16);

            for (int var19 = 0; var19 < var1; var19++) {
               boolean var20 = (var19 & 1) == 0;
               int var21 = var20 ? this.panelLeft - 11 - var14 : this.panelLeft + this.panelW + 11;
               int var22 = var19 / 2;
               int var23 = (var20 ? var17 : var18) + var22 * 32;
               this.addResponse(var19, var21, var23, var14);
            }
         } else {
            int var3 = 2;
            int var4 = Math.min(this.portraitY, this.panelTop) - 5 - 8;

            while (var3 < var1 && columnHeight((var1 + var3 - 1) / var3) > var4 && (this.field_22789 - 16 - var3 * 5) / (var3 + 1) >= 116) {
               var3++;
            }

            int var5 = Math.max(80, (this.field_22789 - 16 - (var3 - 1) * 5) / var3);
            int var6 = (var1 + var3 - 1) / var3;
            int var7 = var6 <= 1 ? 0 : Math.min(5, Math.max(0, (var4 - var6 * 27) / (var6 - 1)));
            int var8 = var6 * 27 + (var6 - 1) * var7;
            int var9 = Math.max(8, Math.min(this.portraitY, this.panelTop) - 5 - var8);

            for (int var10 = 0; var10 < var1; var10++) {
               int var11 = var10 % var3;
               int var12 = var10 / var3;
               int var13 = 8 + var11 * (var5 + 5);
               this.addResponse(var10, var13, var9 + var12 * (27 + var7), var5);
            }
         }
      }
   }

   public boolean fromMenu() {
      return this.fromMenu;
   }

   private static int columnHeight(int rows) {
      return rows <= 0 ? 0 : rows * 27 + (rows - 1) * 5;
   }

   public int entityId() {
      return this.entityId;
   }

   private void renderDialogue(class_332 context) {
      kN.panel(context, this.panelLeft, this.panelTop, this.panelW, this.panelH, this.pal());
      int var2 = this.panelLeft + this.panelW / 2;
      context.method_25300(
         this.field_22793, String.format(this.pal().deco(), class_2561.method_43471(this.speakerName).getString()), var2, this.panelTop + 7, this.pal().title()
      );
      context.method_25294(this.panelLeft + 14, this.panelTop + 21, this.panelLeft + this.panelW - 14, this.panelTop + 22, kN.alpha(this.pal().accent(), 72));
      int var3 = this.visibleGlyphs();
      int var4 = this.textTop;
      byte var5 = 12;
      boolean var6 = false;

      for (String var8 : this.wrappedLines) {
         int var9 = glyphCount(var8);
         int var10 = Math.min(var3, var9);
         String var11 = glyphPrefix(var8, var10);
         context.method_51433(this.field_22793, var11, this.panelLeft + 14, var4, -1, true);
         if (!var6 && var10 < var9) {
            int var12 = this.panelLeft + 14 + this.field_22793.method_1727(var11) + 1;
            int var13 = 125 + (int)(Math.sin(System.nanoTime() / 1.1E8) * 70.0);
            context.method_25294(var12, var4 + 1, var12 + 1, var4 + 9, kN.alpha(this.pal().title(), var13));
            var6 = true;
         }

         var3 -= var10;
         var4 += var5;
      }
   }

   private void wrapDialogue() {
      int var1 = Math.max(40, this.panelW - 28);
      List var2 = this.field_22793.method_1728(class_2561.method_43471(this.dialogueKey), var1);
      ArrayList var3 = new ArrayList(var2.size());

      for (class_5481 var5 : var2) {
         var3.add(plain(var5));
      }

      if (var3.isEmpty()) {
         var3.add("");
      }

      this.wrappedLines = List.copyOf(var3);
      this.totalGlyphs = this.wrappedLines.stream().mapToInt(hB::glyphCount).sum();
      this.panelH = Math.max(62, 31 + this.wrappedLines.size() * 12 + 12);
   }
}
