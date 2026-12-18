package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.zip.CRC32;

public final class a {
   public static final String LICENSE_BOT = "Bonfie_and_Girls_bot";
   public static final String MOD_NAME = "Bonfie and Girls";
   static final String H3 = new String(new char[]{'d', 'a', 's', 't'});
   public static final String YOUTUBE = "https://youtube.com/@dragodast12";
   public static final String AUTHOR = "Dragodast";
   static final String H1 = new String(new char[]{'d', 'r', 'a'});
   public static final String MARK2 = "wm:dragodast12:bonfie:v3";
   public static final String MARK = new String(new char[]{'d', 'r', 'a', 'g'}) + "od" + new String(new char[]{'a', 's', 't'}) + ":bonfie-and-girls:2026";
   static final String H2 = new String(new char[]{'g', 'o'});
   public static final String BOOSTY = "https://boosty.to/dragodast";
   static final String H4 = "12";
   public static final String CREDIT = "Bonfie and Girls — автор Dragodast (https://t.me/dragodast)";
   public static final String TELEGRAM = "https://t.me/dragodast";

   public static String handle() {
        return (((String)H1) + (H2) + (H3) + (H4));
    }

   public static String watermark() {
      return "Bonfie and Girls · Dragodast (@" + (handle()) + ") · https://t.me/dragodast · https://youtube.com/@dragodast12";
   }

   public static void announce() {
        System.out.println("[Bonfie] Bonfie and Girls \u2014 \u0430\u0432\u0442\u043e\u0440 Dragodast (https://t.me/dragodast)");
        System.out.println((String)((Object)("[Bonfie] " + ((String)a.watermark()) + " [" + (Long.toHexString(a.fingerprint())) + "]")));
    }

   public static long fingerprint() {
        CRC32 cRC32 = new CRC32();
        cRC32.update(((String)((Object)(((String)MARK) + "|wm:dragodast12:bonfie:v3|" + (a.handle())))).getBytes(StandardCharsets.UTF_8));
        return cRC32.getValue();
    }

   a() {
   }
}
