package ru.bonfiemod.obf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Set;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_3270;
import net.minecraft.class_3272;
import net.minecraft.class_7367;
import net.minecraft.class_2561.class_2562;
import net.minecraft.class_3262.class_7664;

final class En implements class_3262 {
   private static final class_2960 SOUNDS_JSON = new class_2960("bonfie", "sounds.json");
   private static final class_2561 DESCRIPTION = class_2561.method_43470("Bonfie: личная музыка");
   private final String name;

   public String method_14409() {
      return this.name;
   }

   public void close() {
   }

   public Set<String> method_14406(class_3264 type) {
      return type == class_3264.field_14188 ? Set.of("bonfie") : Set.of();
   }

   public class_7367<InputStream> method_14410(String... segments) {
      if (segments.length == 1 && "pack.mcmeta".equals(segments[0])) {
         byte[] var2 = metadataJson();
         return () -> new ByteArrayInputStream(var2);
      } else {
         return null;
      }
   }

   En(String name) {
      this.name = namex;
   }

   public class_7367<InputStream> method_14405(class_3264 type, class_2960 id) {
      if (type == class_3264.field_14188 && "bonfie".equals(id.method_12836())) {
         if (SOUNDS_JSON.equals(id)) {
            byte[] var5 = Em.soundsJson();
            return () -> new ByteArrayInputStream(var5);
         } else {
            for (Ek var4 : Em.entries()) {
               if (var4.resourceId().equals(id)) {
                  return () -> Files.newInputStream(var4.file());
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public void method_14408(class_3264 type, String namespace, String prefix, class_7664 consumer) {
      if (type == class_3264.field_14188 && "bonfie".equals(namespace)) {
         if (SOUNDS_JSON.method_12832().startsWith(prefix)) {
            byte[] var5 = Em.soundsJson();
            consumer.accept(SOUNDS_JSON, (class_7367)() -> new ByteArrayInputStream(var5));
         }

         for (Ek var6 : Em.entries()) {
            class_2960 var7 = var6.resourceId();
            if (var7.method_12832().startsWith(prefix)) {
               consumer.accept(var7, (class_7367)() -> Files.newInputStream(var6.file()));
            }
         }
      }
   }

   private static byte[] metadataJson() {
      String var0 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","{\"pack\":{\"pack_format\":15,\"description\":","}}">(
         class_2562.method_10867(DESCRIPTION)
      );
      return var0.getBytes(StandardCharsets.UTF_8);
   }

   public <T> T method_14407(class_3270<T> reader) throws IOException {
      return (T)(!"pack".equals(reader.method_14420()) ? null : new class_3272(DESCRIPTION, 15));
   }
}
