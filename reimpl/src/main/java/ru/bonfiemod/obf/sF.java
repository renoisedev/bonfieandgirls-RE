package ru.bonfiemod.obf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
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

public final class sF implements class_3262 {
   final class_2561 description;
   final String name;
   final int packFormat;
   final class_3262 delegate;

   public Set<String> method_14406(class_3264 type) {
      return this.delegate.method_14406(type);
   }

   public <T> T method_14407(class_3270<T> reader) throws IOException {
      Object var2 = this.delegate.method_14407(reader);
      if (var2 != null) {
         return (T)var2;
      } else {
         return (T)("pack".equals(reader.method_14420()) ? new class_3272(this.description, this.packFormat) : null);
      }
   }

   public sF(class_3262 delegate, String name, class_2561 description, class_3264 type) {
      this.delegate = delegate;
      this.name = name;
      this.description = description;
      this.packFormat = type == class_3264.field_14190 ? 15 : 15;
   }

   public class_7367<InputStream> method_14410(String... segments) {
      class_7367<java.io.InputStream> var2 = this.delegate.method_14410(segments);
      if (var2 != null) {
         return var2;
      } else if (segments.length == 1 && "pack.mcmeta".equals(segments[0])) {
         byte[] var3 = this.syntheticMeta();
         return () -> new ByteArrayInputStream(var3);
      } else {
         return null;
      }
   }

   public String method_14409() {
      return this.name;
   }

   public void method_14408(class_3264 type, String namespace, String prefix, class_7664 consumer) {
      this.delegate.method_14408(type, namespace, prefix, consumer);
   }

   byte[] syntheticMeta() {
        String callSite = ("{\"pack\":{\"pack_format\":" + ((int)this.packFormat) + ",\"description\":" + (class_2561.class_2562.method_10867((class_2561)this.description)) + "}}");
        return ((String)((Object)callSite)).getBytes(StandardCharsets.UTF_8);
    }

   public class_7367<InputStream> method_14405(class_3264 type, class_2960 id) {
      return this.delegate.method_14405(type, id);
   }

   public void close() {
      this.delegate.close();
   }
}
