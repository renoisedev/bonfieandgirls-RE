package ru.bonfiemod.client.mixin;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.ox;
import software.bernie.geckolib.cache.GeckoLibCache;

@Mixin(value = GeckoLibCache.class, remap = false)
public abstract class GeckoResourceReloadMixin {
   @Shadow
   @Final
   private static Set<String> EXCLUDED_NAMESPACES;

   @Inject(method = "loadResources", at = @At("HEAD"), cancellable = true, require = 0)
   private static <T> void bonfie$loadResources(
      Executor executor,
      class_3300 resources,
      String folder,
      Function<class_2960, T> loader,
      BiConsumer<class_2960, T> accept,
      CallbackInfoReturnable<CompletableFuture<Void>> callback
   ) {
      callback.setReturnValue(ox.load(executor, resources, folder, EXCLUDED_NAMESPACES, loader, accept));
   }
}
