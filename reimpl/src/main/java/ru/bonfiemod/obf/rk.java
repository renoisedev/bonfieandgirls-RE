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
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import javax.sound.sampled.DataLine;
import ru.bonfiemod.obf.ri;
import ru.bonfiemod.obf.rj;
import ru.bonfiemod.obf.rs;

public final class rk {
   static BufferedWriter toWorker;
   static Process worker;
   static Thread pump;
   static final BlockingQueue<ri> QUEUE = new LinkedBlockingQueue<>();
   static volatile boolean unavailable;
   static Path scriptFile;
   static final String SCRIPT = String.join(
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
   static volatile int cutGeneration;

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

   static void play(File file) {
      play(file, 1.0F, QUEUE::isEmpty);
   }

   static void pump() {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(worker.getInputStream(), StandardCharsets.UTF_8));){
            while (worker.isAlive()) {
                ri ri2 = QUEUE.poll(30L, TimeUnit.SECONDS);
                if (ri2 == null) continue;
                String string = Base64.getEncoder().encodeToString(ri2.text().getBytes(StandardCharsets.UTF_8));
                toWorker.write((String)((Object)(((String)ri2.pitch()) + "|" + (ri2.rate()) + "|" + (string))));
                toWorker.newLine();
                toWorker.flush();
                String string2 = bufferedReader.readLine();
                if (string2 == null) {
                    break;
                }
                if (string2.startsWith("ERR ")) {
                    System.err.println((String)((Object)("[Bonfie] Системная озвучка: " + ((String)string2.substring(4)))));
                    continue;
                }
                rk.play(new File(string2));
            }
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Системная озвучка оборвалась: " + ((Exception)exception))));
        }
        finally {
            unavailable = true;
        }
    }

   static void start() throws Exception {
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

      for (int var4 = 0; var4 + 1 < len; var4 += 2) {
         short var5 = (short)(pcm[var4 + 1] << 8 | pcm[var4] & 255);
         int var6 = Math.max(-32768, Math.min(32767, Math.round(var5 * volume)));
         var3[var4] = (byte)(var6 & 0xFF);
         var3[var4 + 1] = (byte)(var6 >> 8 & 0xFF);
      }

      return var3;
   }

   rk() {
   }

   static void play(File file, float f, BooleanSupplier booleanSupplier) {
        class_310 class_3102 = class_310.method_1551();
        float f2 = class_3102.field_1690.method_1630(class_3419.field_15246) * class_3102.field_1690.method_1630(class_3419.field_15250);
        if (f2 <= 0.001f) {
            file.delete();
            return;
        }
        int n = cutGeneration;
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);){
            AudioFormat audioFormat = audioInputStream.getFormat();
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
            if (!AudioSystem.isLineSupported(info)) {
                return;
            }
            boolean bl = Math.abs(f - 1.0f) > 0.001f && audioFormat.getSampleSizeInBits() == 16 && audioFormat.getChannels() == 1;
            try (SourceDataLine sourceDataLine = (SourceDataLine)AudioSystem.getLine(info);){
                int n2;
                rj rj2;
                sourceDataLine.open(audioFormat);
                sourceDataLine.start();
                byte[] byArray = new byte[4096];
                rj rj3 = rj2 = bl ? new rj(f, audioFormat.isBigEndian()) : null;
                while ((n2 = audioInputStream.read(byArray)) > 0 && booleanSupplier.getAsBoolean() && n == cutGeneration) {
                    byte[] byArray2 = byArray;
                    if (rj2 != null && (n2 = (byArray2 = rj2.push(byArray, n2)).length) == 0) continue;
                    sourceDataLine.write(f2 >= 0.999f ? byArray2 : rk.scale(byArray2, n2, f2), 0, n2);
                }
                sourceDataLine.drain();
            }
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось проиграть местную озвучку: " + ((Exception)exception))));
        }
        finally {
            file.delete();
        }
    }

   static synchronized void ensureWorker() {
        if (unavailable) {
            return;
        }
        if (pump != null && pump.isAlive() && worker != null && worker.isAlive()) {
            return;
        }
        try {
            rk.start();
        }
        catch (Exception exception) {
            unavailable = true;
            System.err.println((String)((Object)("[Bonfie] Системная озвучка недоступна: " + ((Exception)exception))));
        }
    }

   public static boolean isAvailable() {
      return !unavailable && System.getProperty("os.name", "").toLowerCase().contains("win");
   }
}
