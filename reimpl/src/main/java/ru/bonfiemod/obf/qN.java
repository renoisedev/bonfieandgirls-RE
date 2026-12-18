package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import ru.bonfiemod.entity.companion.GirlStyle;
import software.bernie.geckolib.cache.GeckoLibCache;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import ru.bonfiemod.obf.qM;

public class qN {
   public final GirlStyle style;
   public final int variant;
   public qN(GirlStyle style, int variant) { this.style = style; this.variant = variant; }
   public GirlStyle style() { return this.style; }
   public int variant() { return this.variant; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qN)) return false; qN o = (qN) other; return java.util.Objects.equals(style, o.style) && variant == o.variant; }
   @Override public int hashCode() { return java.util.Objects.hash(style, variant); }
   @Override public String toString() { return "qN[" + "style=" + style + ", " + "variant=" + variant + "]"; }

   static final Map<String, qM> AVAILABLE = new HashMap<>();

   public static qN parse(String key, String girlId) {
      String var2 = key;
      int var3 = 0;
      int var4 = key.indexOf(58);
      if (var4 >= 0) {
         var2 = key.substring(0, var4);

         try {
            var3 = Integer.parseInt(key.substring(var4 + 1));
         } catch (NumberFormatException var6) {
            var3 = 0;
         }
      }

      GirlStyle var5 = var2.isEmpty() ? GirlStyle.byIndex(0, girlId) : GirlStyle.byId(var2, girlId);
      return new qN(var5, var5.clampVariant(var3));
   }

   public String key() {
        return (((String)this.style.getId()) + ":" + ((int)this.variant));
    }

   public static List<qN> all(String girlId) {
      Map var1 = GeckoLibCache.getBakedModels();
      qM var2 = AVAILABLE.get(girlId);
      if (var2 != null && var2.models() == var1) {
         return var2.choices();
      } else {
         ArrayList<qN> var3 = new ArrayList();

         for (GirlStyle var5 : GirlStyle.forGirl(girlId)) {
            for (int var6 = 0; var6 < Math.max(1, var5.getVariants()); var6++) {
               class_2960 var7 = new class_2960(
                  "bonfie",
                  "geo/" + (var5.geoName(girlId, var6)) + ".geo.json"
               );
               class_2960 var8 = new class_2960(
                  "bonfie",
                  "textures/entity/" + (var5.textureName(girlId, var6)) + ".png"
               );
               if (GeckoLibCache.getBakedModels().containsKey(var7) && class_310.method_1551().method_1478().method_14486(var8).isPresent()) {
                  var3.add(new qN(var5, var6));
               }
            }
         }

         if (var3.isEmpty()) {
            var3.add(new qN(GirlStyle.DEFAULT, 0));
         }

         List var9 = List.copyOf(var3);
         AVAILABLE.put(girlId, new qM(var1, var9));
         return var9;
      }
   }
}
