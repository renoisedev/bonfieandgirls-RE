package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;

public final class ox {
   private static volatile Map<class_2960, ow> animations = Map.of();

   private static MessageDigest sha256() {
      try {
         return MessageDigest.getInstance("SHA-256");
      } catch (NoSuchAlgorithmException var1) {
         throw new IllegalStateException(var1);
      }
   }

   private static byte[] fingerprint(class_3298 resource, MessageDigest digest) {
      digest.reset();

      try {
         byte[] var3;
         try (DigestInputStream var2 = new DigestInputStream(resource.method_14482(), digest)) {
            var2.transferTo(OutputStream.nullOutputStream());
            var3 = digest.digest();
         }

         return var3;
      } catch (IOException var7) {
         return null;
      }
   }

   private static <T> T reuse(ow cached, byte[] fingerprint) {
      return (T)(cached != null && Arrays.equals(cached.digest(), fingerprint) ? cached.baked().get() : null);
   }

   public static <T> CompletableFuture<Void> load(
      Executor executor, class_3300 resources, String folder, Set<String> excluded, Function<class_2960, T> loader, BiConsumer<class_2960, T> accept
   ) {
      return CompletableFuture.runAsync(() -> {
         boolean var5 = folder.equals("animations");
         Map var6 = animations;
         Object var7 = var5 ? new HashMap() : Map.of();
         MessageDigest var8 = var5 ? sha256() : null;

         for (Entry var10 : resources.method_14488(folder, id -> id.method_12832().endsWith(".json")).entrySet()) {
            class_2960 var11 = (class_2960)var10.getKey();
            if (!excluded.contains(var11.method_12836().toLowerCase(Locale.ROOT))) {
               if (var5 && "bonfie".equals(var11.method_12836())) {
                  byte[] var12 = fingerprint((class_3298)var10.getValue(), var8);
                  Object var13 = reuse((ow)var6.get(var11), var12);
                  if (var13 == null) {
                     var13 = loader.apply(var11);
                  }

                  accept.accept(var11, var13);
                  if (var12 != null) {
                     var7.put(var11, new ow(var12, new WeakReference<>(var13)));
                  }
               } else {
                  accept.accept(var11, loader.apply(var11));
               }
            }
         }

         if (var5) {
            animations = Map.copyOf((Map<? extends class_2960, ? extends ow>)var7);
         }
      }, executor);
   }

   private ox() {
   }
}
