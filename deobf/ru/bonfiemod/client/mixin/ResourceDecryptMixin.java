package ru.bonfiemod.client.mixin;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_3262;
import net.minecraft.class_3294;
import net.minecraft.class_3298;
import net.minecraft.class_7367;
import net.minecraft.class_7368;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.Df;
import ru.bonfiemod.obf.DlcManager;
import ru.bonfiemod.obf.LicenseManager;

@Mixin(class_3294.class)
public abstract class ResourceDecryptMixin {
   @Inject(method = "createResource", at = @At("HEAD"), cancellable = true)
   private static void bonfie$decrypt(
      class_3262 pack, class_2960 id, class_7367<InputStream> supplier, class_7367<class_7368> metadata, CallbackInfoReturnable<class_3298> cir
   ) {
      if (bonfie$covers(id)) {
         cir.setReturnValue(new class_3298(pack, bonfie$wrap(pack, id, supplier), metadata));
      }
   }

   @Inject(method = "getAllResources", at = @At("RETURN"), cancellable = true)
   private void bonfie$decryptAll(class_2960 id, CallbackInfoReturnable<List<class_3298>> cir) {
      if (bonfie$covers(id)) {
         ArrayList var3 = new ArrayList();

         for (class_3298 var5 : (List)cir.getReturnValue()) {
            var3.add(new class_3298(var5.method_45304(), bonfie$wrap(var5.method_45304(), id, var5::method_14482), var5::method_14481));
         }

         cir.setReturnValue(var3);
      }
   }

   private static boolean bonfie$covers(class_2960 id) {
      return "bonfie".equals(id.method_12836()) && Df.rimbzjfweycvqazp(id.method_12832());
   }

   private static class_7367<InputStream> bonfie$wrap(class_3262 pack, class_2960 id, class_7367<InputStream> raw) {
      String var3 = id.method_12832();
      String var4 = pack == null ? "" : pack.method_14409();
      if (var4.startsWith("bonfie_dlc/")) {
         String var5 = var4.substring("bonfie_dlc/".length());
         return () -> Df.rdbsohkbswbutkbp((InputStream)raw.get(), LicenseManager.getDlcResourceKey(var5, DlcManager.resourceCheck(var5)), var3);
      } else {
         return () -> Df.rdbsohkbswbutkbp((InputStream)raw.get(), LicenseManager.getBaseResourceKey(), var3);
      }
   }
}
