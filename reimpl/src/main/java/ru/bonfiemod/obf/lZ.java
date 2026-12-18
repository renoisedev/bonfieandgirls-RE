package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_2960;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.HH;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.lC;
import ru.bonfiemod.obf.lW;
import ru.bonfiemod.obf.lX;
import ru.bonfiemod.obf.lY;

public final class lZ extends class_437 {
   lY snapshot;
   boolean waitingReply;
   int page;
   static final int BUBBLE_PADDING = 12;
   static final int CONTROL_GAP = 3;
   static final int BUBBLE_MAX_WIDTH = 392;
   static final int CONTROL_HEIGHT = 20;

   public void closeFromServer() {
      if (this.field_22787 != null && this.field_22787.field_1755 == this) {
         this.field_22787.method_1507(null);
      }
   }

   int bubbleWidth() {
      return Math.min(392, Math.max(220, this.field_22789 - 24));
   }

   void drawBubble(class_332 context, lW bubble, iV palette) {
      iX.drawPanel(context, bubble.left(), bubble.top(), bubble.width(), bubble.height(), palette);
      int var4 = bubble.left() + 24;
      context.method_25294(var4, bubble.top() + bubble.height() - 1, var4 + 12, bubble.top() + bubble.height() + 4, palette.border());
      context.method_25294(var4 + 1, bubble.top() + bubble.height() - 1, var4 + 11, bubble.top() + bubble.height() + 3, palette.panelBot());
   }

   public boolean method_25422() {
      return false;
   }

   void choice(int x, int y, int value, String key) {
      class_4185 var5 = (class_4185)this.method_37063(lC.of(class_2561.method_43471(key), b -> {
         if (!this.waitingReply) {
            this.waitingReply = true;
            class_2540 var3 = PacketByteBufs.create();
            var3.writeInt(this.snapshot.entityId());
            var3.writeByte(value);
            ClientPlayNetworking.send(Ev.SURVIVAL_REPLY, var3);
            this.method_41843();
         }
      }).dimensions(x, y, this.bubbleWidth() - 24, 20).build());
      var5.field_22763 = !this.waitingReply;
   }

   public boolean method_25421() {
      return false;
   }

   protected void method_25426() {
      lW var1 = this.bubbleLayout();
      if (this.snapshot.stage() == 1) {
         if (this.page < this.pageCount()) {
            this.method_37063(lC.of(class_2561.method_43471("bonfie.survival.continue"), b -> {
               this.page++;
               this.method_41843();
            }).dimensions(var1.buttonX(), var1.controlsTop(), 104, 20).build());
         } else {
            for (int var2 = 0; var2 < 3; var2++) {
               this.choice(var1.left() + 12, var1.controlsTop() + 23 * var2, var2, this.snapshot.script().choiceKey(var2));
            }
         }
      } else if (this.snapshot.stage() == 2) {
         this.method_37063(
            lC.of(class_2561.method_43471("bonfie.survival.finish"), b -> this.closeFromServer())
               .dimensions(var1.buttonX(), var1.controlsTop(), 104, 20)
               .build()
         );
      }
   }

   class_2561 bodyText() {
        HH hH = this.snapshot.script();
        class_5250 class_52502 = class_2561.method_43470((String)this.snapshot.ownerName());
        if (this.snapshot.stage() == 0) {
            return class_2561.method_43469((String)"bonfie.survival.approach", (Object[])new Object[]{class_52502, hH.days()});
        }
        if (this.snapshot.stage() == 2) {
            return class_2561.method_43469((String)hH.resultKey(this.snapshot.choice()), (Object[])new Object[]{class_52502, hH.days()}).method_10852((class_2561)class_2561.method_43470((String)"\n")).method_10852((class_2561)class_2561.method_43469((String)hH.reactionKey(this.girlId()), (Object[])new Object[]{class_52502, hH.days()}));
        }
        if (this.page >= this.pageCount()) {
            return class_2561.method_43469((String)hH.questionKey(), (Object[])new Object[]{class_52502, hH.days()});
        }
        if (this.page < hH.lines()) {
            return class_2561.method_43469((String)hH.lineKey(this.page + 1), (Object[])new Object[]{class_52502, hH.days()});
        }
        int n = this.page - hH.lines();
        if (n < this.snapshot.recalls().size()) {
            lX lX2 = this.snapshot.recalls().get(n);
            return class_2561.method_43471((String)((Object)("bonfie.memory." + ((String)lX2.kind()) + "." + (this.girlId()) + "." + (lX2.variant()))));
        }
        return class_2561.method_43469((String)"bonfie.survival.prophecy", (Object[])new Object[]{class_52502, hH.days()});
    }

   int pageCount() {
      HH var1 = this.snapshot.script();
      return var1.lines() + this.snapshot.recalls().size() + (var1.prophecy() ? 1 : 0);
   }

   public int entityId() {
      return this.snapshot.entityId();
   }

   lW bubbleLayout() {
      List<net.minecraft.class_5481> var1 = this.field_22793.method_1728(this.bodyText(), this.bubbleWidth() - 24);

      int var2 = switch (this.snapshot.stage()) {
         case 0 -> 12;
         case 1 -> this.page < this.pageCount() ? 20 : 66;
         case 2 -> 20;
         default -> 0;
      };
      int var3 = 32 + var1.size() * 10 + (var2 == 0 ? 0 : var2 + 10);
      int var4 = this.field_22790 - Math.max(16, Math.round(this.field_22790 * 0.08F)) - 8;
      int var5 = this.field_22789 / 2 - this.bubbleWidth() / 2;
      int var6 = Math.max(8, var4 - var3);
      return new lW(var5, var6, this.bubbleWidth(), var3, var1, var6 + var3 - var2 - 5);
   }

   String girlId() {
      CompanionVariant var1 = iX.companionVariant(this.snapshot.entityId());
      return var1 == null ? "bonfie" : var1.getId();
   }

   static class_2561 titleOf(lY snapshot) {
      return class_2561.method_43471(snapshot.script().titleKey());
   }

   public lZ(lY snapshot) {
      super(titleOf(snapshot));
      this.snapshot = snapshot;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = iX.paletteFor(iX.companionVariant(this.snapshot.entityId()));
      lW var6 = this.bubbleLayout();
      this.drawBubble(context, var6, var5);
      class_2561 var7 = this.snapshot.stage() == 0 ? this.field_22785 : iX.speakerText(this.snapshot.entityId());
      context.method_27535(this.field_22793, var7, var6.left() + 12, var6.top() + 8, var5.title());
      int var8 = var6.top() + 24;

      for (class_5481 var10 : var6.bodyLines()) {
         context.method_35720(this.field_22793, var10, var6.left() + 12, var8, var5.label());
         var8 += 10;
      }

      if (this.snapshot.stage() == 0) {
         context.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.survival.approach_wait"), this.field_22789 / 2, var6.controlsTop(), var5.subtitle()
         );
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public void receive(lY value) {
      if (value.stage() == 3) {
         this.closeFromServer();
      } else {
         boolean var2 = this.snapshot.stage() != 1 && value.stage() == 1;
         this.snapshot = value;
         if (var2) {
            this.page = 0;
         }

         if (value.stage() == 2) {
            this.waitingReply = false;
         }

         this.method_41843();
      }
   }
}
