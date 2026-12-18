package ru.bonfiemod.obf;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine.Info;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class rk {
   private static BufferedWriter toWorker;
   private static Process worker;
   private static Thread pump;
   private static final BlockingQueue<ri> QUEUE = new LinkedBlockingQueue<>();
   private static volatile boolean unavailable;
   private static Path scriptFile;
   private static final String SCRIPT = String.join(
      "\n",
      "$ErrorActionPreference = 'Stop'",
      "try { Add-Type -AssemblyName System.Speech } catch { Write-Output 'ERR нет System.Speech'; exit }",
      "$s = New-Object System.Speech.Synthesis.SpeechSynthesizer",
      "$lang = $env:BONFIE_TTS_LANG",
      "if (-not $lang) { $lang = 'ru' }",
      "$v = $s.GetInstalledVoices() | Where-Object { $_.VoiceInfo.Culture.Name -like ($lang + '*') } | Select-Object -First 1",
      "if ($v) { $s.SelectVoice($v.VoiceInfo.Name) }",
      "$fmt = New-Object System.Speech.AudioFormat.SpeechAudioFormatInfo(24000,[System.Speech.AudioFormat.AudioBitsPerSample]::Sixteen,[System.Speech.AudioFormat.AudioChannel]::Mono)",
      "while ($true) {",
      "  $line = [Console]::In.ReadLine()",
      "  if ($null -eq $line) { break }",
      "  try {",
      "    $p = $line.Split('|')",
      "    $text = [System.Text.Encoding]::UTF8.GetString([Convert]::FromBase64String($p[2]))",
      "    $esc = [System.Security.SecurityElement]::Escape($text)",
      "    $f = [System.IO.Path]::GetTempPath() + [System.Guid]::NewGuid().ToString() + '.wav'",
      "    $s.SetOutputToWaveFile($f, $fmt)",
      "    $ssml = \"<speak version='1.0' xmlns='http://www.w3.org/2001/10/synthesis' xml:lang='\" + $lang + \"'><prosody pitch='\" + $p[0] + \"' rate='\" + $p[1] + \"'>\" + $esc + '</prosody></speak>'",
      "    $s.SpeakSsml($ssml)",
      "    $s.SetOutputToNull()",
      "    [Console]::Out.WriteLine($f)",
      "  } catch {",
      "    [Console]::Out.WriteLine('ERR ' + $_.Exception.Message)",
      "  }",
      "}"
   );
   private static volatile int cutGeneration;

   public static void cut() {
      cutGeneration++;
      QUEUE.clear();
      rs.dropQueued();
   }

   public static void speak(String text, CompanionVariant variant) {
      if (text != null && !text.isBlank() && isAvailable()) {
         String var2 = "+10%";
         String var3 = "+0%";
         if (variant != null) {
            switch (variant) {
               case CHIKU:
                  var2 = "+20%";
                  var3 = "+12%";
                  break;
               case FEXA:
                  var2 = "-18%";
                  var3 = "-8%";
                  break;
               case FRENNI:
                  var2 = "-6%";
                  var3 = "-5%";
                  break;
               case MARIE:
                  var2 = "-12%";
                  var3 = "-9%";
                  break;
               case ELORA:
                  var2 = "+7%";
                  var3 = "+5%";
                  break;
               case LUCIA:
                  var2 = "+4%";
                  var3 = "+9%";
                  break;
               case RUBIE:
                  var2 = "+24%";
                  var3 = "+6%";
                  break;
               case GOLDIE:
                  var2 = "-26%";
                  var3 = "-8%";
                  break;
               case MALO:
                  var2 = "-14%";
                  var3 = "-12%";
                  break;
               case RENAMON:
                  var2 = "-8%";
                  var3 = "-3%";
                  break;
               case ROXY:
                  var2 = "+4%";
                  var3 = "+8%";
                  break;
               case MIKO:
                  var2 = "-4%";
                  var3 = "-6%";
                  break;
               case NILE:
                  var2 = "+2%";
                  var3 = "-2%";
                  break;
               case SAMMY:
                  var2 = "-6%";
                  var3 = "-4%";
                  break;
               case POPPI:
                  var2 = "+9%";
                  var3 = "+8%";
                  break;
               case CELESTIA:
                  var2 = "-15%";
                  var3 = "-10%";
                  break;
               case BALLORA:
                  var2 = "-3%";
                  var3 = "-12%";
                  break;
               case FFREDDY:
                  var2 = "+3%";
                  var3 = "+10%";
                  break;
               case FFOXY:
                  var2 = "+8%";
                  var3 = "+2%";
                  break;
               case LOLBIT:
                  var2 = "+12%";
                  var3 = "+12%";
                  break;
               case TANGLE:
                  var2 = "+14%";
                  var3 = "+6%";
                  break;
               case NYX:
                  var2 = "-18%";
                  var3 = "-10%";
                  break;
               case SKELLIGA:
                  var2 = "-22%";
                  var3 = "-7%";
                  break;
               case KABOOM:
                  var2 = "+16%";
                  var3 = "+12%";
                  break;
               case ANKHA:
                  var2 = "-2%";
                  var3 = "-6%";
                  break;
               case VILMA:
                  var2 = "-14%";
                  var3 = "-8%";
                  break;
               case ELIZA:
                  var2 = "+6%";
                  var3 = "-2%";
                  break;
               case ENNI:
                  var2 = "-4%";
                  var3 = "+4%";
                  break;
               case FLUTTERSHY:
                  var2 = "+10%";
                  var3 = "-14%";
                  break;
               case RORRE:
                  var2 = "+4%";
                  var3 = "+0%";
                  break;
               case ARI:
                  var2 = "-7%";
                  var3 = "-2%";
                  break;
               case SIERA:
                  var2 = "-13%";
                  var3 = "-5%";
                  break;
               case FEMMI:
                  var2 = "-2%";
                  var3 = "+2%";
                  break;
               case MAKIMA:
                  var2 = "-8%";
                  var3 = "-7%";
                  break;
               case TSIRA:
                  var2 = "-10%";
                  var3 = "-12%";
            }
         }

         QUEUE.offer(new ri(text, var2, var3));
         ensureWorker();
      }
   }

   public static void stop() {
      QUEUE.clear();
   }

   private static void play(File file) {
      play(file, 1.0F, QUEUE::isEmpty);
   }

   private static void pump() {
      try (BufferedReader var0 = new BufferedReader(new InputStreamReader(worker.getInputStream(), StandardCharsets.UTF_8))) {
         while (worker.isAlive()) {
            ri var1 = QUEUE.poll(30L, TimeUnit.SECONDS);
            if (var1 != null) {
               String var2 = Base64.getEncoder().encodeToString(var1.text().getBytes(StandardCharsets.UTF_8));
               toWorker.write(var1.pitch() + var1.rate() + var2);
               toWorker.newLine();
               toWorker.flush();
               String var3 = var0.readLine();
               if (var3 == null) {
                  break;
               }

               if (var3.startsWith("ERR ")) {
                  System.err
                     .println(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie] Системная озвучка: ">(var3.substring(4))
                     );
               } else {
                  play(new File(var3));
               }
            }
         }
      } catch (InterruptedException var12) {
         Thread.currentThread().interrupt();
      } catch (Exception var13) {
         System.err.println(var13 + "");
      } finally {
         unavailable = true;
      }
   }

   private static void start() throws Exception {
      if (scriptFile == null || !Files.exists(scriptFile)) {
         scriptFile = Files.createTempFile("bonfie-tts", ".ps1");
         scriptFile.toFile().deleteOnExit();
         byte[] var0 = new byte[]{-17, -69, -65};
         byte[] var1 = SCRIPT.getBytes(StandardCharsets.UTF_8);
         byte[] var2 = new byte[var0.length + var1.length];
         System.arraycopy(var0, 0, var2, 0, var0.length);
         System.arraycopy(var1, 0, var2, var0.length, var1.length);
         Files.write(scriptFile, var2);
      }

      ProcessBuilder var3 = new ProcessBuilder(
         "powershell", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File", scriptFile.toAbsolutePath().toString()
      );
      var3.redirectErrorStream(false);
      String var4 = class_310.method_1551().field_1690.field_1883;
      int var5 = var4 == null ? -1 : var4.indexOf(95);
      var3.environment().put("BONFIE_TTS_LANG", var5 > 0 ? var4.substring(0, var5) : (var4 == null ? "ru" : var4));
      worker = var3.start();
      toWorker = new BufferedWriter(new OutputStreamWriter(worker.getOutputStream(), StandardCharsets.UTF_8));
      pump = new Thread(rk::pump, "bonfie-local-tts");
      pump.setDaemon(true);
      pump.start();
   }

   static byte[] scale(byte[] pcm, int len, float volume) {
      byte[] var3 = new byte[len];

      for (byte var4 = 0; var4 + 1 < len; var4 += 2) {
         short var5 = (short)(pcm[var4 + 1] << 8 | pcm[var4] & 255);
         int var6 = Math.max(-32768, Math.min(32767, Math.round(var5 * volume)));
         var3[var4] = (byte)(var6 & 0xFF);
         var3[var4 + 1] = (byte)(var6 >> 8 & 0xFF);
      }

      return var3;
   }

   private rk() {
   }

   static void play(File file, float speed, BooleanSupplier keepGoing) {
      class_310 var3 = class_310.method_1551();
      float var4 = var3.field_1690.method_1630(class_3419.field_15246) * var3.field_1690.method_1630(class_3419.field_15250);
      if (var4 <= 0.001F) {
         file.delete();
      } else {
         int var5 = cutGeneration;

         try (AudioInputStream var6 = AudioSystem.getAudioInputStream(file)) {
            AudioFormat var7 = var6.getFormat();
            Info var8 = new Info(SourceDataLine.class, var7);
            if (AudioSystem.isLineSupported(var8)) {
               boolean var9 = Math.abs(speed - 1.0F) > 0.001F && var7.getSampleSizeInBits() == 16 && var7.getChannels() == 1;

               try (SourceDataLine var10 = (SourceDataLine)AudioSystem.getLine(var8)) {
                  var10.open(var7);
                  var10.start();
                  byte[] var11 = new byte[4096];
                  rj var13 = var9 ? new rj(speed, var7.isBigEndian()) : null;

                  int var12;
                  while ((var12 = var6.read(var11)) > 0 && keepGoing.getAsBoolean() && var5 == cutGeneration) {
                     byte[] var14 = var11;
                     if (var13 != null) {
                        var14 = var13.push(var11, var12);
                        var12 = var14.length;
                        if (var12 == 0) {
                           continue;
                        }
                     }

                     var10.write(var4 >= 0.999F ? var14 : scale(var14, var12, var4), 0, var12);
                  }

                  var10.drain();
                  return;
               }
            }
         } catch (Exception var26) {
            System.err.println(var26 + "");
            return;
         } finally {
            file.delete();
         }
      }
   }

   private static synchronized void ensureWorker() {
      if (!unavailable) {
         if (pump == null || !pump.isAlive() || worker == null || !worker.isAlive()) {
            try {
               start();
            } catch (Exception var1) {
               unavailable = true;
               System.err.println(var1 + "");
            }
         }
      }
   }

   public static boolean isAvailable() {
      return !unavailable && System.getProperty("os.name", "").toLowerCase().contains("win");
   }
}
