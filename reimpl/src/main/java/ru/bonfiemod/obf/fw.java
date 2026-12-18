package ru.bonfiemod.obf;

import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5218;
import net.minecraft.class_5250;
import java.net.SocketAddress;
import java.nio.file.Path;
import net.minecraft.class_2960;
import ru.bonfiemod.obf.eY;
import ru.bonfiemod.obf.fT;
import ru.bonfiemod.obf.fr;
import ru.bonfiemod.obf.fs;
import ru.bonfiemod.obf.ft;
import ru.bonfiemod.obf.fu;
import ru.bonfiemod.obf.fv;
import ru.bonfiemod.obf.sl;
import ru.bonfiemod.obf.st;

@Environment(EnvType.CLIENT)
public final class fw {
   static final Map<Integer, Consumer<fs>> PAGES = new HashMap<>();
   static final fv SERVER = new fu();
   static final Map<Integer, Consumer<sl>> FILES = new HashMap<>();
   static int nextRequest = 1;
   static final Map<Integer, Consumer<ft>> RESULTS = new HashMap<>();

   public static void unpublish(String id, Consumer<ft> done) {
      String var2 = serverKey();
      source().unpublish(id, r -> {
         if (r.ok()) {
            String var4 = fT.fileFor(var2, id);
            if (var4 != null) {
               mark(var4, var2, null);
            }
         }

         done.accept(r);
      });
   }

   static void forget() {
      PAGES.clear();
      FILES.clear();
      RESULTS.clear();
   }

   public static fv source() {
      return SERVER;
   }

   static fr readMeta(class_2540 buf) {
      String var1 = buf.method_10800(16);
      String var2 = buf.method_10800(64);
      String var3 = buf.method_10800(32);
      boolean var4 = buf.readBoolean();
      float var5 = buf.readFloat();
      boolean var6 = buf.readBoolean();
      boolean var7 = buf.readBoolean();
      int var8 = Math.min(buf.method_10816(), 6);
      ArrayList<java.lang.String> var9 = new ArrayList();

      for (int var10 = 0; var10 < var8; var10++) {
         var9.add(buf.method_10800(64));
      }

      long var14 = buf.readLong();
      int var12 = buf.method_10816();
      String var13 = buf.method_10800(32);
      return new fr(var1, var2, var3, var4, var5, var6, var7, var9, var14, var12, var13);
   }

   public static void publish(String file, Consumer<ft> done) {
      String var2 = serverKey();
      sl var3 = fT.read(fT.folder().resolve(file));
      if (var2 != null && var3 != null) {
         String var4 = var3.shared == null ? "" : var3.shared.getOrDefault(var2, "");
         source().publish(var3, var4, r -> {
            if (r.ok()) {
               mark(file, var2, r.id());
            }

            done.accept(r);
         });
      } else {
         done.accept(new ft(false, "", class_2561.method_43471("bonfie.director.lib.err.no_file")));
      }
   }

   public static void unpublishFile(String file, Consumer<ft> done) {
      String var2 = serverKey();
      sl var3 = fT.read(fT.folder().resolve(file));
      String var4 = var3 != null && var3.shared != null && var2 != null ? var3.shared.get(var2) : null;
      if (var4 == null) {
         done.accept(new ft(true, "", class_2561.method_43471("bonfie.director.lib.ok.unpublished")));
      } else {
         source().unpublish(var4, r -> {
            if (r.ok()) {
               mark(file, var2, null);
            }

            done.accept(r);
         });
      }
   }

   static void apply(sl anim, String key, String id) {
      LinkedHashMap<java.lang.String, java.lang.String> var3 = anim.shared == null ? new LinkedHashMap() : new LinkedHashMap<>(anim.shared);
      if (id == null) {
         var3.remove(key);
      } else {
         var3.put(key, id);
      }

      anim.shared = var3.isEmpty() ? null : var3;
   }

   public static String serverKey() {
        class_310 class_3102 = class_310.method_1551();
        if (class_3102.method_1576() != null) {
            return ("local:" + ((Path)class_3102.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize().getFileName()));
        }
        if (class_3102.method_1558() != null) {
            return ("server:" + ((String)class_3102.method_1558().field_3761.trim().toLowerCase(Locale.ROOT)));
        }
        if (class_3102.method_1562() != null) {
            return ("server:" + ((SocketAddress)class_3102.method_1562().method_48296().method_10755()));
        }
        return null;
    }

   static void init() {
      ClientPlayNetworking.registerGlobalReceiver(st.S2C_PAGE, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         int var5 = buf.method_10816();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         boolean var8 = buf.readBoolean();
         int var9 = Math.min(buf.method_10816(), 20);
         ArrayList var10 = new ArrayList();

         for (int var11 = 0; var11 < var9; var11++) {
            var10.add(readMeta(buf));
         }

         fs var12 = new fs(var10, var5, var6, var7, var8);
         client.execute(() -> {
            Consumer var2 = PAGES.remove(var4);
            if (var2 != null) {
               var2.accept(var12);
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(st.S2C_FILE, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         String var5 = buf.method_10800(16);
         byte[] var6 = buf.method_10803(262144);
         client.execute(() -> {
            Consumer var3 = FILES.remove(var4);
            Consumer var4x = RESULTS.remove(var4);
            if (var3 != null) {
               try {
                  sl var5x = sl.fromWire(var6).sanitize();
                  var5x.origin = sl.safeLibraryId(var5);
                  var5x.shared = null;
                  var3.accept(var5x);
               } catch (RuntimeException | IOException var6x) {
                  if (var4x != null) {
                     var4x.accept(new ft(false, var5, class_2561.method_43471("bonfie.director.msg.bad_file")));
                  }
               }
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(st.S2C_RESULT, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         boolean var5 = buf.readBoolean();
         String var6 = buf.method_10800(16);
         String var7 = buf.method_10800(96);
         client.execute(() -> {
            FILES.remove(var4);
            Consumer var4x = RESULTS.remove(var4);
            class_5250 var5x = class_2561.method_43471(var7.startsWith("bonfie.director.lib.") ? var7 : "bonfie.director.lib.err.io");
            if (var4x != null) {
               var4x.accept(new ft(var5, var6, var5x));
            }
         });
      });
   }

   static void mark(String file, String key, String id) {
      sl var3 = fT.read(fT.folder().resolve(file));
      if (var3 != null) {
         apply(var3, key, id);

         try {
            fT.save(var3, file);
         } catch (IOException var5) {
         }

         eY var4 = eY.current();
         if (var4 != null && file.equals(var4.file)) {
            apply(var4.anim, key, id);
         }
      }
   }

   public static boolean isPublicHere(sl a) {
      String var1 = serverKey();
      return var1 != null && a.shared != null && a.shared.containsKey(var1);
   }

   fw() {
   }

   public static void install(String id, Consumer<ft> done) {
      String var2 = serverKey();
      source().fetch(id, done, anim -> {
         try {
            String var4 = fT.fileFor(var2, id);
            sl var5 = var4 == null ? null : fT.read(fT.folder().resolve(var4));
            if (var5 != null && var5.shared != null && id.equals(var5.shared.get(var2))) {
               anim.shared = var5.shared;
               anim.origin = "";
            }

            String var6 = fT.save(anim, var4);
            done.accept(new ft(true, id, class_2561.method_43469("bonfie.director.lib.ok.installed", new Object[]{var6})));
         } catch (RuntimeException | IOException var7) {
            done.accept(new ft(false, id, class_2561.method_43469("bonfie.director.lib.err.save", new Object[]{String.valueOf(var7.getMessage())})));
         }
      });
   }

   public static boolean available() {
      return class_310.method_1551().method_1562() != null && ClientPlayNetworking.canSend(st.LIST);
   }
}
