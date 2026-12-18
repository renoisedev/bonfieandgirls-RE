package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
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
import ru.bonfiemod.obf.ap;
import ru.bonfiemod.obf.gi;
import ru.bonfiemod.obf.gj;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.lC;

public final class gk extends class_437 {
   static final int GIRL_SENTENCE_COUNT = 20;
   static final int BUBBLE_PADDING = 12;
   static final int CONTROL_HEIGHT = 20;
   static final int GIRL_SENTENCES_PER_PAGE = 4;
   static final String[] CAKE = new String[]{"no", "yes"};
   static final int PLAYER_SENTENCE_COUNT = 12;
   static final int CONTROL_GAP = 3;
   int line;
   static final String[] TIERS = new String[]{"perfect", "good", "plain", "sad"};
   static final String[] SWEETS = new String[]{"none", "few", "enough", "many"};
   static final int EVENING_PAGES = 5;
   static final int BUBBLE_MAX_WIDTH = 392;
   static final int PLAYER_SENTENCES_PER_PAGE = 3;
   gj snapshot;
   boolean waitingReply;
   static final String[] NOISE = new String[]{"none", "some", "lots"};

   class_2561 ageText(int value) {
      String var2 = this.snapshot.playerBirthday() ? "bonfie.birthday.age.years." : "bonfie.birthday.age.months.";
      int var3 = Math.abs(value) % 10;
      int var4 = Math.abs(value) % 100;
      String var5;
      if (value == 1) {
         var5 = "one";
      } else if (var3 == 1 && var4 != 11) {
         var5 = "one_plus";
      } else if (var3 < 2 || var3 > 4 || var4 >= 12 && var4 <= 14) {
         var5 = "many";
      } else {
         var5 = "few";
      }

      return class_2561.method_43469(var2 + var5, new Object[]{value});
   }

   public void receive(gj value) {
      if (value.stage() == 3) {
         this.closeFromServer();
      } else {
         boolean var2 = this.snapshot.stage() != 1 && value.stage() == 1 || this.snapshot.stage() != 4 && value.stage() == 4;
         this.snapshot = value;
         if (var2) {
            this.line = 0;
         }

         if (value.stage() == 2) {
            this.waitingReply = false;
         }

         this.method_41843();
      }
   }

   protected void method_25426() {
      gi var1 = this.bubbleLayout();
      if (this.snapshot.stage() == 1) {
         if (this.line < this.pageCount()) {
            this.method_37063(lC.of(class_2561.method_43471(this.key("bonfie.birthday.morning.continue", "bonfie.birthday.player_scene.continue")), b -> {
               this.line++;
               this.method_41843();
            }).dimensions(var1.buttonX(), var1.controlsTop(), 104, 20).build());
         } else {
            this.choice(var1.left() + 12, var1.controlsTop(), 0, this.key("bonfie.birthday.morning.choice.warm", "bonfie.birthday.player_scene.choice.warm"));
            this.choice(
               var1.left() + 12, var1.controlsTop() + 20 + 3, 1, this.key("bonfie.birthday.morning.choice.joke", "bonfie.birthday.player_scene.choice.joke")
            );
            this.choice(
               var1.left() + 12, var1.controlsTop() + 46, 2, this.key("bonfie.birthday.morning.choice.accept", "bonfie.birthday.player_scene.choice.accept")
            );
         }
      } else if (this.snapshot.stage() == 4) {
         if (this.line < 4) {
            this.method_37063(lC.of(class_2561.method_43471("bonfie.birthday.evening.continue"), b -> {
               this.line++;
               this.method_41843();
            }).dimensions(var1.buttonX(), var1.controlsTop(), 104, 20).build());
         } else {
            this.method_37063(lC.of(class_2561.method_43471("bonfie.birthday.evening.hug"), b -> {
               if (!this.waitingReply) {
                  this.waitingReply = true;
                  class_2540 var2 = PacketByteBufs.create();
                  var2.writeInt(this.snapshot.entityId());
                  var2.writeByte(9);
                  ClientPlayNetworking.send(Ev.BIRTHDAY_REPLY, var2);
                  this.closeFromServer();
               }
            }).dimensions(var1.buttonX(), var1.controlsTop(), 104, 20).build());
         }
      } else if (this.snapshot.stage() == 2) {
         this.method_37063(
            lC.of(class_2561.method_43471(this.key("bonfie.birthday.morning.finish", "bonfie.birthday.player_scene.finish")), b -> this.closeFromServer())
               .dimensions(var1.buttonX(), var1.controlsTop(), 104, 20)
               .build()
         );
      }
   }

   void choice(int x, int y, int value, String key) {
      class_4185 var5 = (class_4185)this.method_37063(lC.of(class_2561.method_43471(key), b -> {
         if (!this.waitingReply) {
            this.waitingReply = true;
            class_2540 var3 = PacketByteBufs.create();
            var3.writeInt(this.snapshot.entityId());
            var3.writeByte(value);
            ClientPlayNetworking.send(Ev.BIRTHDAY_REPLY, var3);
            this.method_41843();
         }
      }).dimensions(x, y, this.bubbleWidth() - 24, 20).build());
      var5.field_22763 = !this.waitingReply;
   }

   class_2561 bodyText() {
      if (this.snapshot.stage() == 4) {
         return class_2561.method_43469(this.eveningKey(), new Object[]{class_2561.method_43470(this.snapshot.ownerName())});
      } else if (this.snapshot.stage() == 0) {
         return class_2561.method_43469(
            this.key("bonfie.birthday.morning.approach", "bonfie.birthday.player_scene.approach"),
            new Object[]{class_2561.method_43470(this.snapshot.ownerName())}
         );
      } else if (this.snapshot.stage() == 2) {
         String var5 = this.key("bonfie.birthday.morning.result.", "bonfie.birthday.player_scene.result.") + this.snapshot.choice();
         return class_2561.method_43469(var5, new Object[]{class_2561.method_43470(this.snapshot.ownerName())});
      } else if (this.line >= this.pageCount()) {
         return class_2561.method_43469(
            this.key("bonfie.birthday.morning.question", "bonfie.birthday.player_scene.question"),
            new Object[]{class_2561.method_43470(this.snapshot.ownerName())}
         );
      } else {
         class_5250 var1 = class_2561.method_43473();
         int var2 = this.line * this.sentencesPerPage() + 1;
         int var3 = Math.min(var2 + this.sentencesPerPage() - 1, this.sentenceCount());

         for (int var4 = var2; var4 <= var3; var4++) {
            if (var4 > var2) {
               var1.method_10852(class_2561.method_43470("\n"));
            }

            var1.method_10852(this.sentenceText(var4));
         }

         return var1;
      }
   }

   public void closeFromServer() {
      if (this.field_22787 != null && this.field_22787.field_1755 == this) {
         this.field_22787.method_1507(null);
      }
   }

   String girlId() {
      CompanionVariant var1 = iX.companionVariant(this.snapshot.entityId());
      return var1 == null ? "bonfie" : var1.getId();
   }

   void drawBubble(class_332 context, gi bubble, iV palette) {
      iX.drawPanel(context, bubble.left(), bubble.top(), bubble.width(), bubble.height(), palette);
      int var4 = bubble.left() + 24;
      context.method_25294(var4, bubble.top() + bubble.height() - 1, var4 + 12, bubble.top() + bubble.height() + 4, palette.border());
      context.method_25294(var4 + 1, bubble.top() + bubble.height() - 1, var4 + 11, bubble.top() + bubble.height() + 3, palette.panelBot());
   }

   static String pick(String[] names, int index) {
      return names[Math.max(0, Math.min(names.length - 1, index))];
   }

   gi bubbleLayout() {
      List<net.minecraft.class_5481> var1 = this.field_22793.method_1728(this.bodyText(), this.bubbleWidth() - 24);

      int var2 = switch (this.snapshot.stage()) {
         case 0 -> 12;
         case 1 -> this.line < this.pageCount() ? 20 : 66;
         case 2 -> 20;
         default -> 0;
         case 4 -> 20;
      };
      int var3 = 32 + var1.size() * 10 + (var2 == 0 ? 0 : var2 + 10);
      int var4 = this.field_22790 - Math.max(16, Math.round(this.field_22790 * 0.08F)) - 8;
      int var5 = this.field_22789 / 2 - this.bubbleWidth() / 2;
      int var6 = Math.max(8, var4 - var3);
      return new gi(var5, var6, this.bubbleWidth(), var3, var1, var6 + var3 - var2 - 5);
   }

   public int entityId() {
      return this.snapshot.entityId();
   }

   int sentencesPerPage() {
      return this.snapshot.playerBirthday() ? 3 : 4;
   }

   int bubbleWidth() {
      return Math.min(392, Math.max(220, this.field_22789 - 24));
   }

   String key(String girlKey, String playerKey) {
      return this.snapshot.playerBirthday() ? playerKey : girlKey;
   }

   int sentenceCount() {
      return this.snapshot.playerBirthday() ? 12 : 20;
   }

   public gk(gj snapshot) {
      super(class_2561.method_43471("bonfie.birthday.morning.title"));
      this.snapshot = snapshot;
   }

   int pageCount() {
      return (this.sentenceCount() + this.sentencesPerPage() - 1) / this.sentencesPerPage();
   }

   class_2561 sentenceText(int sentence) {
      String var2 = this.key("bonfie.birthday.morning.line.", "bonfie.birthday.player_scene.line.") + sentence;
      String var3 = "bonfie.birthday.profile.option." + (this.snapshot.favoriteColor().getId());
      String var4 = "bonfie.birthday.profile.option." + (this.snapshot.favoriteAnimal().getId());
      int var5 = this.snapshot.playerBirthday() ? this.snapshot.age() : this.snapshot.girlAgeMonths();
      class_5250 var6 = this.snapshot.hasMemory()
         ? class_2561.method_43471("bonfie.birthday.morning.memory.yes")
         : class_2561.method_43471("bonfie.birthday.morning.memory.no");

      return switch (sentence) {
         case 1, 17 -> class_2561.method_43469(var2, new Object[]{class_2561.method_43470(this.snapshot.ownerName())});
         case 2 -> class_2561.method_43469(var2, new Object[]{this.ageText(var5)});
         case 3 -> class_2561.method_43469(var2, new Object[]{class_2561.method_43471(var3)});
         case 4 -> class_2561.method_43469(var2, new Object[]{class_2561.method_43471(var4)});
         case 5 -> class_2561.method_43469(var2, new Object[]{var6});
         default -> class_2561.method_43471(var2);
         case 12 -> this.snapshot.playerBirthday()
            ? class_2561.method_43469(var2, new Object[]{class_2561.method_43470(this.snapshot.ownerName())})
            : class_2561.method_43471(var2);
      };
   }

   String eveningKey() {
        ap ap2 = ap.unpack(this.snapshot.facts());
        String string = this.girlId();
        return switch (this.line) {
            case 0 -> ("bonfie.birthday.evening.hello." + ((String)string));
            case 1 -> ("bonfie.birthday.evening.sweets." + ((String)gk.pick(SWEETS, ap2.sweets())) + "." + (string));
            case 2 -> ("bonfie.birthday.evening.cake." + ((String)gk.pick(CAKE, ap2.cake())) + "." + (string));
            case 3 -> ("bonfie.birthday.evening.noise." + ((String)gk.pick(NOISE, ap2.noise())) + "." + (string));
            default -> ("bonfie.birthday.evening.final." + ((String)gk.pick(TIERS, ap2.tier())) + "." + (string));
        };
    }

   public boolean method_25422() {
      return false;
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = iX.paletteFor(iX.companionVariant(this.snapshot.entityId()));
      gi var6 = this.bubbleLayout();
      this.drawBubble(context, var6, var5);
      Object var7;
      if (this.snapshot.stage() == 0) {
         var7 = class_2561.method_43471(this.key("bonfie.birthday.morning.approach_title", "bonfie.birthday.player_scene.approach_title"));
      } else if (this.snapshot.stage() == 4) {
         var7 = class_2561.method_43471("bonfie.birthday.evening.title");
      } else {
         var7 = iX.speakerText(this.snapshot.entityId());
      }

      context.method_27535(this.field_22793, (class_2561)var7, var6.left() + 12, var6.top() + 8, var5.title());
      int var8 = var6.top() + 24;

      for (class_5481 var10 : var6.bodyLines()) {
         context.method_35720(this.field_22793, var10, var6.left() + 12, var8, var5.label());
         var8 += 10;
      }

      if (this.snapshot.stage() == 0) {
         context.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.birthday.morning.approach_wait"), this.field_22789 / 2, var6.controlsTop(), var5.subtitle()
         );
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }
}
