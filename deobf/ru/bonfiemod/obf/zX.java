package ru.bonfiemod.obf;

import java.util.Map;

public final class zX {
   private static final Map<String, Float> CLOSE = Map.ofEntries(
      Map.entry("bonfie", 0.608F),
      Map.entry("fexa", 0.608F),
      Map.entry("marie", 0.449F),
      Map.entry("elora", 0.608F),
      Map.entry("lucia", 0.608F),
      Map.entry("roxy", 0.608F),
      Map.entry("miko", 0.616F),
      Map.entry("sammy", 0.432F),
      Map.entry("poppi", 0.387F),
      Map.entry("celestia", 0.506F),
      Map.entry("ffoxy", 0.608F),
      Map.entry("lolbit", 0.608F),
      Map.entry("tangle", 0.447F),
      Map.entry("vilma", 0.401F),
      Map.entry("eliza", 0.484F),
      Map.entry("enni", 0.484F),
      Map.entry("fluttershy", 0.541F),
      Map.entry("rorre", 0.54F),
      Map.entry("ankha", 0.608F),
      Map.entry("ffreddy", 0.673F),
      Map.entry("ari", 0.555F),
      Map.entry("ari_nude", 0.548F),
      Map.entry("ari_nude_v2", 0.555F),
      Map.entry("ari_full_nude", 0.555F),
      Map.entry("femmi", 0.566F),
      Map.entry("makima", 0.486F),
      Map.entry("makima_field_uniform", 0.486F),
      Map.entry("makima_nude", 0.486F),
      Map.entry("nyx", 0.435F),
      Map.entry("nyx_nude", 0.435F)
   );
   public static final float RUBIE_SQUEEZE = 0.5F;

   public static float strongClose(String assetId) {
      Float var1 = CLOSE.get(assetId);
      return var1 == null ? 0.0F : var1;
   }

   private zX() {
   }
}
