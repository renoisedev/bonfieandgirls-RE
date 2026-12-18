package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.nio.file.LinkOption;
import ru.bonfiemod.obf.sC;
import ru.bonfiemod.obf.sD;

public final class sE {
   final String version;
   final Path path;
   final String author;
   public static final String MANIFEST = "bonfie_dlc.json";
   final String descriptionEn;
   final sC kind;
   final String description;
   final String nameEn;
   final String id;
   final String name;
   final String iconPath;
   final sD source;

   boolean hasDirectory(String name) {
      if (this.kind == sC.FOLDER) {
         return Files.isDirectory(this.path.resolve(name));
      } else {
         try {
            boolean var3;
            try (ZipFile var2 = new ZipFile(this.path.toFile())) {
               var3 = var2.stream()
                  .anyMatch(e -> e.getName().startsWith((name) + "/"));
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
      this(id, path, kind, name, nameEn, description, descriptionEn, version, author, iconPath, new sD(path, null, 0L, "", ""));
   }

   public String getVersion() {
      return this.version;
   }

   public String displayName(boolean english) {
      return english && this.nameEn != null && !this.nameEn.isBlank() ? this.nameEn : this.name;
   }

   @Override
   public String toString() {
        return (((String)this.id) + " (" + ((sC)this.kind) + ", " + (this.path.getFileName()) + ")");
    }

   public String getAuthor() {
      return this.author;
   }

   public byte[] read(String string) {
        try {
            if (this.kind == sC.FOLDER) {
                Path path = this.path.resolve(string).normalize();
                if (!path.startsWith(this.path.normalize())) {
                    return null;
                }
                if (!Files.isRegularFile(path, new LinkOption[0])) {
                    return null;
                }
                return Files.readAllBytes(path);
            }
            try (ZipFile zipFile = new ZipFile(this.path.toFile());){
                byte[] byArray;
                block18: {
                    ZipEntry zipEntry = zipFile.getEntry(string);
                    if (zipEntry == null || zipEntry.isDirectory()) {
                        byte[] byArray2 = null;
                        return byArray2;
                    }
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    try {
                        byArray = inputStream.readAllBytes();
                        if (inputStream == null) break block18;
                    }
                    catch (Throwable throwable) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            }
                            catch (Throwable throwable2) {
                                throwable.addSuppressed(throwable2);
                            }
                        }
                        throw throwable;
                    }
                    inputStream.close();
                }
                return byArray;
            }
        }
        catch (IOException iOException) {
            System.out.println((String)((Object)("[Bonfie][DLC] не прочитать '" + ((String)string) + "' из " + ((Path)this.path.getFileName()) + ": " + (iOException.getMessage()))));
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
      this.id = id;
      this.path = path;
      this.kind = kind;
      this.name = name;
      this.nameEn = nameEn;
      this.description = description;
      this.descriptionEn = descriptionEn;
      this.version = version;
      this.author = author;
      this.iconPath = iconPath;
      this.source = source;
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
      return "bonfie_dlc/" + (this.id);
   }

   public sC getKind() {
      return this.kind;
   }
}
