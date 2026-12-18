package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import ru.bonfiemod.voice.VoiceAudience;

public class kA extends iX {
   private float shown;
   private final class_437 parent;

   private static String shorten(String name) {
      return name.length() <= 24 ? name : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(name.substring(0, 23));
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      } else {
         super.method_25419();
      }
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      super.renderScaled(ctx, mouseX, mouseY, delta);
      this.drawLevelMeter(ctx);
   }

   private static String nextDevice(List<String> devices, String current) {
      if (devices.isEmpty()) {
         return "";
      } else {
         int var2 = devices.indexOf(current);
         if (current.isEmpty()) {
            return (String)devices.get(0);
         } else {
            return var2 >= 0 && var2 + 1 < devices.size() ? (String)devices.get(var2 + 1) : "";
         }
      }
   }

   private void drawLevelMeter(class_332 ctx) {
      int var2 = this.panelLeft + 10;
      int var3 = this.panelTop + this.headerH - 20;
      int var4 = this.panelW - 20;
      byte var5 = 8;
      ctx.method_25294(var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, -14671840);
      ctx.method_25294(var2, var3, var2 + var4, var3 + var5, -15724528);
      float var6 = cI.isVoiceMuted() ? 0.0F : rg.level();
      this.shown = this.shown + (var6 - this.shown) * 0.35F;
      int var7 = (int)(Math.min(1.0F, (float)Math.sqrt(this.shown)) * var4);
      boolean var8 = rg.isSpeaking();
      int var9 = var8 ? -11742342 : -11900022;
      if (var7 > 0) {
         ctx.method_25294(var2, var3, var2 + var7, var3 + var5, var9);
      }

      if (cI.isVoiceOpenMic()) {
         float var10 = 0.3F * (cI.getVoiceSensitivity() / 100.0F) * (cI.getVoiceSensitivity() / 100.0F);
         int var11 = var2 + (int)(Math.min(1.0F, (float)Math.sqrt(var10)) * var4);
         ctx.method_25294(var11, var3 - 2, var11 + 1, var3 + var5 + 2, -2047904);
      }

      class_5250 var12 = cI.isVoiceMuted()
         ? class_2561.method_43471("bonfie.voice.meter_muted")
         : class_2561.method_43471(var8 ? "bonfie.voice.meter_live" : "bonfie.voice.meter_idle");
      ctx.method_27535(this.field_22793, var12, var2, var3 - 12, -4669250);
   }

   public kA(class_437 parent) {
      super(class_2561.method_43471("bonfie.voice.title"), class_2561.method_43471("bonfie.voice.title"), class_2561.method_43471("bonfie.voice.subtitle"), -1);
      this.parent = parentx;
   }

   protected void method_25426() {
      this.beginPanel(9, 232, 26);
      VoiceAudience var1 = cI.getVoiceAudience();
      this.row(class_2561.method_43469("bonfie.voice.audience", new Object[]{var1.getDisplayName()}), new class_1799(class_1802.field_8643), b -> {
         cI.setVoiceAudience(var1.next());
         this.method_41843();
      });
      boolean var2 = cI.isVoiceOpenMic();
      this.row(class_2561.method_43471(var2 ? "bonfie.voice.mode_open" : "bonfie.voice.mode_key"), new class_1799(class_1802.field_8865), b -> {
         cI.setVoiceOpenMic(!var2);
         this.method_41843();
      });
      this.sliderRow(
         new class_1799(class_1802.field_8530),
         cI.getVoiceSensitivity() / 100.0,
         v -> class_2561.method_43469("bonfie.voice.sensitivity", new Object[]{percent(v)}),
         v -> cI.setVoiceSensitivity(percent(v))
      );
      this.sliderRow(
         new class_1799(class_1802.field_8620),
         (cI.getVoiceGain() - 50) / 250.0,
         v -> class_2561.method_43469("bonfie.voice.gain", new Object[]{gain(v)}),
         v -> cI.setVoiceGain(gain(v))
      );
      this.sliderRow(
         new class_1799(class_1802.field_8565),
         cI.getVoiceVolume() / 200.0,
         v -> class_2561.method_43469("bonfie.voice.volume", new Object[]{(int)Math.round(v * 200.0)}),
         v -> cI.setVoiceVolume((int)Math.round(v * 200.0))
      );
      boolean var3 = cI.isVoiceMuted();
      this.row(
         class_2561.method_43471(var3 ? "bonfie.voice.muted_on" : "bonfie.voice.muted_off"),
         new class_1799(var3 ? class_1802.field_8077 : class_1802.field_8643),
         b -> {
            cI.setVoiceMuted(!var3);
            this.method_41843();
         }
      );
      boolean var4 = cI.isVoiceMonitor();
      this.row(class_2561.method_43471(var4 ? "bonfie.voice.monitor_on" : "bonfie.voice.monitor_off"), new class_1799(class_1802.field_8449), b -> {
         cI.setVoiceMonitor(!var4);
         this.method_41843();
      });
      List var5 = rn.inputDevices();
      String var6 = cI.getVoiceDevice();
      this.row(
         class_2561.method_43469(
            "bonfie.voice.device",
            new Object[]{var6.isEmpty() ? class_2561.method_43471("bonfie.voice.device_default") : class_2561.method_43470(shorten(var6))}
         ),
         new class_1799(class_1802.field_8537),
         b -> {
            cI.setVoiceDevice(nextDevice(var5, var6));
            this.method_41843();
         }
      );
      this.row(this.parent == null ? "bonfie.voice.close" : "bonfie.voice.back", new class_1799(class_1802.field_8691), b -> this.method_25419());
   }

   private static int gain(double value) {
      return (int)(Math.round((50.0 + value * 250.0) / 10.0) * 10L);
   }
}
