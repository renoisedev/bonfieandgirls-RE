package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.zs;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class BalloraEyes {
   public static final String BONE = "ballora_veki";
   private static final float LIFT = 1.4F;
   private static final float SPEED = 0.25F;
   private static final Map<GirlEntity, float[]> STATE = new WeakHashMap<>();

   private BalloraEyes() {
   }

   public static void apply(BakedGeoModel model, GirlEntity girl) {
      if ("ballora".equals(girl.girlAssetId())) {
         float var2 = girl.field_6012 + PartialTick.now();
         float[] var3 = STATE.computeIfAbsent(girl, k -> new float[]{0.0F, var2});
         float var4 = zs.faceOpen(girl) ? 1.0F : 0.0F;
         float var5 = Math.max(0.0F, Math.min(4.0F, var2 - var3[1])) * 0.25F;
         var3[0] = var3[0] < var4 ? Math.min(var4, var3[0] + var5) : Math.max(var4, var3[0] - var5);
         var3[1] = var2;
         set(model, var3[0]);
      }
   }

   public static void applyCanonical(BakedGeoModel model) {
      set(model, 0.0F);
   }

   private static void set(BakedGeoModel model, float open) {
      model.getBone("ballora_veki").ifPresent(b -> b.setPosY(1.4F * open));
   }
}
