package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

public class gM extends class_437 {
   private int panelTop;
   private final gL status;
   private static final String[] CHANNEL_KEYS = new String[]{"bonfie.ai_status.ch_chat", "bonfie.ai_status.ch_event", "bonfie.ai_status.ch_voice"};
   private static final int LINE = 10;
   private static final int PANEL_W = 300;
   private int panelLeft;
   private static final int GAP = 6;
   private int panelH;
   private static final int PAD = 10;

   private int renderError(class_332 ctx, int x, int y, iV p) {
      int var5 = this.worstErrorIndex();
      if (var5 < 0) {
         this.line(ctx, x, y, class_2561.method_43471("bonfie.ai_status.no_error").method_27692(class_124.field_1060), p.label());
         return y + 10;
      } else {
         gJ var6 = this.status.channels().get(var5);
         this.line(
            ctx,
            x,
            y,
            class_2561.method_43469(
                  "bonfie.ai_status.error_where",
                  new Object[]{class_2561.method_43471(CHANNEL_KEYS[Math.min(var5, CHANNEL_KEYS.length - 1)]), ago(var6.errorSecondsAgo())}
               )
               .method_27692(class_124.field_1080),
            p.subtitle()
         );
         y += 10;

         for (class_5481 var8 : this.wrap(class_2561.method_43470(var6.error()).method_27692(class_124.field_1061))) {
            ctx.method_35720(this.field_22793, var8, x, y, -32640);
            y += 10;
         }

         if (var6.code() == 429) {
            for (class_5481 var11 : this.wrap(class_2561.method_43471("bonfie.ai_status.hint_limit"))) {
               ctx.method_35720(this.field_22793, var11, x, y, -2572176);
               y += 10;
            }
         }

         return y;
      }
   }

   public boolean method_25421() {
      return false;
   }

   private int worstErrorIndex() {
      int var1 = -1;
      List var2 = this.status.channels();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         if (((gJ)var2.get(var3)).hasError() && (var1 < 0 || ((gJ)var2.get(var3)).errorSecondsAgo() < ((gJ)var2.get(var1)).errorSecondsAgo())) {
            var1 = var3;
         }
      }

      return var1;
   }

   private class_2561 moneyLine() {
      gK var1 = this.status.spend();
      if (!var1.isKnown()) {
         return class_2561.method_43471("bonfie.ai_status.spend_unknown").method_27692(class_124.field_1080);
      } else {
         String var2 = String.format(Locale.ROOT, "%.3f", var1.dollars());
         return var1.incomplete()
            ? class_2561.method_43469("bonfie.ai_status.spend_partial", new Object[]{var2}).method_27692(class_124.field_1054)
            : class_2561.method_43469("bonfie.ai_status.spend", new Object[]{var2}).method_27692(class_124.field_1060);
      }
   }

   protected void method_25426() {
      this.panelLeft = this.field_22789 / 2 - 150;
      this.panelH = 88 + 10 * CHANNEL_KEYS.length + 6 + 10 + 6 + 20 + 6 + 10 + 6 + this.errorHeight() + 10 + 10;
      this.panelTop = Math.max(4, this.field_22790 / 2 - this.panelH / 2);
   }

   private static String orDash(String value) {
      return value != null && !value.isBlank() ? value : "—";
   }

   private void line(class_332 ctx, int x, int y, class_2561 text, int color) {
      ctx.method_27535(this.field_22793, text, x, y, color);
   }

   private class_2561 voiceName() {
      return switch (this.status.voiceMode()) {
         case 1 -> class_2561.method_43469("bonfie.ai_status.voice_cloud", new Object[]{orDash(this.status.voiceProvider()), orDash(this.status.voiceModel())});
         case 2 -> class_2561.method_43471("bonfie.ai_status.voice_local");
         default -> class_2561.method_43471("bonfie.ai_status.voice_off");
      };
   }

   private int errorHeight() {
      gJ var1 = this.worstError();
      if (var1 == null) {
         return 10;
      } else {
         int var2 = 10 + this.wrap(class_2561.method_43470(var1.error())).size() * 10;
         if (var1.code() == 429) {
            var2 += this.wrap(class_2561.method_43471("bonfie.ai_status.hint_limit")).size() * 10;
         }

         return var2;
      }
   }

   private gJ worstError() {
      int var1 = this.worstErrorIndex();
      return var1 < 0 ? null : this.status.channels().get(var1);
   }

   private class_2561 channelLine(int index, gJ channel) {
      class_5250 var3 = class_2561.method_43471(CHANNEL_KEYS[index]);
      if (index == 1 && !this.status.eventLines() && channel.total() == 0) {
         return class_2561.method_43469("bonfie.ai_status.off", new Object[]{var3}).method_27692(class_124.field_1063);
      } else {
         return channel.total() == 0
            ? class_2561.method_43469("bonfie.ai_status.none", new Object[]{var3}).method_27692(class_124.field_1080)
            : class_2561.method_43469("bonfie.ai_status.counts", new Object[]{var3, channel.total(), channel.failed()});
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.BONFIE_PALETTE;
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 300, this.panelH, var5);
      int var6 = this.panelLeft + 10;
      int var7 = this.panelTop + 10;
      ctx.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var7, var5.title());
      var7 += 16;
      this.line(ctx, var6, var7, class_2561.method_43469("bonfie.ai_status.row_source", new Object[]{this.sourceName()}), var5.label());
      var7 += 10;
      this.line(ctx, var6, var7, class_2561.method_43469("bonfie.ai_status.row_provider", new Object[]{orDash(this.status.provider())}), var5.subtitle());
      var7 += 10;
      this.line(ctx, var6, var7, class_2561.method_43469("bonfie.ai_status.row_model", new Object[]{orDash(this.status.model())}), var5.subtitle());
      var7 += 10;
      this.line(ctx, var6, var7, class_2561.method_43469("bonfie.ai_status.row_voice", new Object[]{this.voiceName()}), var5.subtitle());
      var7 += 16;
      this.line(ctx, var6, var7, class_2561.method_43471("bonfie.ai_status.head_requests"), var5.accent());
      var7 += 16;

      for (int var8 = 0; var8 < CHANNEL_KEYS.length && var8 < this.status.channels().size(); var8++) {
         this.line(ctx, var6, var7, this.channelLine(var8, this.status.channels().get(var8)), var5.label());
         var7 += 10;
      }

      var7 += 6;
      this.line(ctx, var6, var7, class_2561.method_43471("bonfie.ai_status.head_spend"), var5.accent());
      var7 += 16;
      this.line(ctx, var6, var7, this.moneyLine(), var5.label());
      var7 += 10;
      this.line(
         ctx,
         var6,
         var7,
         class_2561.method_43469(
            "bonfie.ai_status.tokens", new Object[]{this.status.spend().inputTokens(), this.status.spend().outputTokens(), this.status.spend().requests()}
         ),
         var5.subtitle()
      );
      var7 += 16;
      this.line(ctx, var6, var7, class_2561.method_43471("bonfie.ai_status.head_error"), var5.accent());
      var7 += 16;
      var7 = this.renderError(ctx, var6, var7, var5);
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.ai_status.close"), this.field_22789 / 2, var7, var5.subtitle());
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private List<class_5481> wrap(class_2561 text) {
      return new ArrayList<>(this.field_22793.method_1728(text, 280));
   }

   private static class_2561 ago(int seconds) {
      if (seconds < 5) {
         return class_2561.method_43471("bonfie.ai_status.ago_now");
      } else if (seconds < 60) {
         return class_2561.method_43469("bonfie.ai_status.ago_sec", new Object[]{seconds});
      } else {
         return seconds < 3600
            ? class_2561.method_43469("bonfie.ai_status.ago_min", new Object[]{seconds / 60})
            : class_2561.method_43469("bonfie.ai_status.ago_hour", new Object[]{seconds / 3600});
      }
   }

   public gM(gL status) {
      super(class_2561.method_43471("bonfie.ai_status.title"));
      this.status = statusx;
   }

   private class_2561 sourceName() {
      return switch ((byte)this.status.state()) {
         case 1 -> class_2561.method_43471("bonfie.ui.ai_state_none").method_27692(class_124.field_1061);
         case 2 -> class_2561.method_43471("bonfie.ui.ai_state_shared").method_27692(class_124.field_1054);
         case 3 -> class_2561.method_43471("bonfie.ui.ai_state_personal").method_27692(class_124.field_1060);
         default -> class_2561.method_43471("bonfie.ui.ai_state_off").method_27692(class_124.field_1080);
      };
   }
}
