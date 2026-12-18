package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;

public final class ug {
   public static final int LOOP_TICKS = 168;
   public static final int PET_TICKS = 84;
   public static final int STRONG_TICKS = 92;
   public static final int LIGHT_TICKS = 112;
   private static final Map<String, uf> GIRLS = new HashMap<>();

   static {
      put("bonfie", 1.127F, new float[]{0.0F, 5.331F, 1.525F}, new float[]{0.127F, 17.396F, 3.368F}, new float[]{0.0F, 8.081F, 0.896F});
      put("chiku", 2.195F, new float[]{0.0F, 6.399F, 1.525F}, new float[]{0.085F, 17.563F, 4.257F}, new float[]{0.0F, 9.109F, 0.74F});
      put("fexa", 1.616F, new float[]{0.0F, 5.594F, 2.242F}, new float[]{0.33F, 19.138F, 4.156F}, new float[]{0.0F, 8.336F, 1.574F});
      put("frenni", 1.365F, new float[]{0.0F, 5.568F, 1.525F}, new float[]{0.035F, 16.753F, 2.183F}, new float[]{0.0F, 8.311F, 0.861F});
      put("marie", 2.158F, new float[]{0.0F, 7.066F, 2.262F}, new float[]{0.1F, 19.085F, 3.284F}, new float[]{0.0F, 9.747F, 1.38F});
      put("elora", 1.616F, new float[]{0.0F, 5.594F, 2.242F}, new float[]{0.296F, 18.819F, 4.41F}, new float[]{0.0F, 8.336F, 1.574F});
      put("lucia", 1.616F, new float[]{0.0F, 5.594F, 2.242F}, new float[]{0.197F, 18.54F, 5.438F}, new float[]{0.0F, 8.336F, 1.574F});
      put("rubie", 5.246F, new float[]{0.0F, 4.647F, 0.737F}, new float[]{0.152F, 17.401F, 2.782F}, new float[]{0.0F, 7.431F, 0.276F});
      put("goldie", 1.365F, new float[]{0.0F, 5.568F, 1.525F}, new float[]{-0.363F, 16.632F, 1.938F}, new float[]{0.0F, 8.311F, 0.861F});
      put("malo", 1.616F, new float[]{0.0F, 5.594F, 2.242F}, new float[]{0.144F, 17.018F, 5.884F}, new float[]{0.0F, 8.336F, 1.574F});
      put("renamon", 2.261F, new float[]{0.0F, 7.169F, 2.262F}, new float[]{0.059F, 18.304F, 3.267F}, new float[]{0.0F, 9.844F, 1.365F});
      put("roxy", 1.616F, new float[]{0.0F, 5.594F, 2.242F}, new float[]{0.182F, 18.494F, 4.937F}, new float[]{0.0F, 8.336F, 1.574F});
      put("miko", 1.705F, new float[]{0.0F, 5.908F, 1.525F}, new float[]{0.197F, 19.837F, 3.631F}, new float[]{0.0F, 8.638F, 0.812F});
      put("nile", 1.337F, new float[]{0.0F, 5.54F, 1.525F}, new float[]{0.095F, 18.654F, 0.803F}, new float[]{0.0F, 8.284F, 0.865F});
      put("sammy", -0.494F, new float[]{0.0F, 5.371F, 2.824F}, new float[]{0.16F, 16.454F, 4.668F}, new float[]{0.0F, 8.121F, 2.19F});
      put("poppi", -0.152F, new float[]{0.0F, 5.55F, 0.071F}, new float[]{-0.037F, 15.091F, 2.179F}, new float[]{0.0F, 8.294F, -0.589F});
      put("bonfie_overhaul", 0.489F, new float[]{0.0F, 6.837F, 2.381F}, new float[]{0.189F, 19.803F, 4.753F}, new float[]{0.0F, 9.529F, 1.533F});
      put("ari", 0.998F, new float[]{0.0F, 6.577F, 0.672F}, new float[]{0.126F, 19.12F, 1.779F}, new float[]{0.0F, 9.294F, -0.089F});
      put("siera", -1.543F, new float[]{0.0F, 5.719F, 3.124F}, new float[]{0.084F, 17.962F, 5.775F}, new float[]{0.0F, 8.458F, 2.444F});
   }

   private ug() {
   }

   public static uf of(String rig) {
      uf var1 = GIRLS.get(rig);
      return var1 != null ? var1 : GIRLS.get("bonfie");
   }

   private static void put(String id, float lift, float[] head, float[] face, float[] eye) {
      GIRLS.put(id, new uf(lift, head, face, eye));
   }
}
