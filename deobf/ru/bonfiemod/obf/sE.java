package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class sE {
   private final String version;
   private final Path path;
   private final String author;
   public static final String MANIFEST = "bonfie_dlc.json";
   private final String descriptionEn;
   private final sC kind;
   private final String description;
   private final String nameEn;
   private final String id;
   private final String name;
   private final String iconPath;
   private final sD source;

   private boolean hasDirectory(String name) {
      if (this.kind == sC.FOLDER) {
         return Files.isDirectory(this.path.resolve(namex));
      } else {
         try {
            boolean var3;
            try (ZipFile var2 = new ZipFile(this.path.toFile())) {
               var3 = var2.stream()
                  .anyMatch(e -> e.getName().startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","/">(namex)));
            }

            return var3;
         } catch (IOException var7) {
            return false;
         }
      }
   }

   public boolean hasResources() {
      return this.hasDirectory("assets") || this.hasDirectory("data");
   }

   sE(String id, Path path, sC kind, String name, String nameEn, String description, String descriptionEn, String version, String author, String iconPath) {
      this(idx, pathx, kindx, namex, nameEnx, descriptionx, descriptionEnx, versionx, authorx, iconPathx, new sD(pathx, null, 0L, "", ""));
   }

   public String getVersion() {
      return this.version;
   }

   public String displayName(boolean english) {
      return english && this.nameEn != null && !this.nameEn.isBlank() ? this.nameEn : this.name;
   }

   @Override
   public String toString() {
      return this.id + this.kind + this.path.getFileName();
   }

   public String getAuthor() {
      return this.author;
   }

   public byte[] read(String relative) {
      try {
         if (this.kind == sC.FOLDER) {
            Path var12 = this.path.resolve((String)relative).normalize();
            if (!var12.startsWith(this.path.normalize())) {
               return null;
            } else {
               return !Files.isRegularFile(var12) ? null : Files.readAllBytes(var12);
            }
         } else {
            byte[] var5;
            try (ZipFile var2 = new ZipFile(this.path.toFile())) {
               ZipEntry var3 = var2.getEntry((String)relative);
               if (var3 == null || var3.isDirectory()) {
                  return null;
               }

               try (InputStream var4 = var2.getInputStream(var3)) {
                  var5 = var4.readAllBytes();
               }
            }

            return var5;
         }
      } catch (IOException var11) {
         System.out.println(relative + this.path.getFileName() + var11.getMessage());
         return null;
      }
   }

   public sD source() {
      return this.source;
   }

   sE(
      String id,
      Path path,
      sC kind,
      String name,
      String nameEn,
      String description,
      String descriptionEn,
      String version,
      String author,
      String iconPath,
      sD source
   ) {
      this.id = idx;
      this.path = pathx;
      this.kind = kindx;
      this.name = namex;
      this.nameEn = nameEnx;
      this.description = descriptionx;
      this.descriptionEn = descriptionEnx;
      this.version = versionx;
      this.author = authorx;
      this.iconPath = iconPathx;
      this.source = sourcex;
   }

   public String getId() {
      return this.id;
   }

   public String displayDescription(boolean english) {
      return english && this.descriptionEn != null && !this.descriptionEn.isBlank() ? this.descriptionEn : this.description;
   }

   public String readText(String relative) {
      byte[] var2 = this.read(relative);
      return var2 == null ? null : new String(var2, StandardCharsets.UTF_8);
   }

   public Path getPath() {
      return this.path;
   }

   public String getIconPath() {
      return this.iconPath;
   }

   public String packProfileName() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie_dlc/">(this.id);
   }

   public sC getKind() {
      return this.kind;
   }
}
