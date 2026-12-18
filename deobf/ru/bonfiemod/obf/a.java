package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.zip.CRC32;

public final class a {
   public static final String LICENSE_BOT = "Bonfie_and_Girls_bot";
   public static final String MOD_NAME = "Bonfie and Girls";
   private static final String H3 = new String(new char[]{'d', 'a', 's', 't'});
   public static final String YOUTUBE = "https://youtube.com/@dragodast12";
   public static final String AUTHOR = "Dragodast";
   private static final String H1 = new String(new char[]{'d', 'r', 'a'});
   public static final String MARK2 = "wm:dragodast12:bonfie:v3";
   public static final String MARK = new String(new char[]{'d', 'r', 'a', 'g'}) + new String(new char[]{'a', 's', 't'});
   private static final String H2 = new String(new char[]{'g', 'o'});
   public static final String BOOSTY = "https://boosty.to/dragodast";
   private static final String H4 = "12";
   public static final String CREDIT = "Bonfie and Girls — автор Dragodast (https://t.me/dragodast)";
   public static final String TELEGRAM = "https://t.me/dragodast";

   public static String handle() {
      return H1 + H2 + H3;
   }

   public static String watermark() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","Bonfie and Girls · Dragodast (@",") · https://t.me/dragodast · https://youtube.com/@dragodast12">(
         handle()
      );
   }

   public static void announce() {
      System.out.println("[Bonfie] Bonfie and Girls — автор Dragodast (https://t.me/dragodast)");
      System.out.println(watermark() + Long.toHexString(fingerprint()));
   }

   public static long fingerprint() {
      CRC32 var0 = new CRC32();
      var0.update((MARK + handle()).getBytes(StandardCharsets.UTF_8));
      return var0.getValue();
   }

   private a() {
   }
}
