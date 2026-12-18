package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import net.minecraft.class_1113;
import net.minecraft.class_3414;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.pX;
import ru.bonfiemod.obf.pZ;
import ru.bonfiemod.obf.qb;
import ru.bonfiemod.obf.qc;
import ru.bonfiemod.obf.qd;
import ru.bonfiemod.obf.qf;
import ru.bonfiemod.obf.qg;

public final class qe {
   static final long NEXT_MAIL_SPREAD_MILLIS = 420000L;
   static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   static final long FIRST_MAIL_SPREAD_MILLIS = 75000L;
   static final int SAVE_INTERVAL = 600;
   static boolean loaded;
   static boolean dirty;
   static int tick;
   static qd store = new qd();
   static final long NEXT_MAIL_MIN_MILLIS = 300000L;
   static final long FIRST_MAIL_MIN_MILLIS = 45000L;

   public static void save() {
        if (!dirty) {
            return;
        }
        try {
            Path path = qe.file();
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Path path2 = path.resolveSibling((String)((Object)(((Path)path.getFileName()) + ".tmp")));
            Files.writeString(path2, (CharSequence)GSON.toJson((Object)store), StandardCharsets.UTF_8, new OpenOption[0]);
            try {
                Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING);
            }
            dirty = false;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось сохранить рабочий стол: " + ((Exception)exception))));
        }
    }

   static void deliverLetter(qb sender, qb recipient, qf letter, long now) {
      if (sender != recipient && !sender.id.equals(recipient.id) && !sender.girl.equals(recipient.girl) && !sender.name.equals(recipient.name)) {
         recipient.inbox.add(new pZ(sender.name, letter.subject(), letter.body(), now));
         pZ var5 = new pZ(recipient.name, letter.subject(), letter.body(), now);
         var5.read = true;
         sender.outbox.add(var5);
         trimMail(recipient.inbox);
         trimMail(sender.outbox);
         dirty = true;
      }
   }

   qe() {
   }

   static Path file() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1697.toPath().resolve("config/bonfie/girl_system.json");
   }

   public static Collection<qb> profiles() {
      ensureLoaded();
      return store.profiles.values().stream().sorted(Comparator.<qb>comparingLong(p -> p.lastOpened).reversed()).toList();
   }

   static void tickAutomaticMail(long now) {
      pX.tick(now);
      if (store.profiles.size() >= 2) {
         LinkedHashMap<java.lang.String, qb> var2 = new LinkedHashMap();

         for (qb var4 : store.profiles.values()) {
            qb var5 = (qb)var2.get(var4.girl);
            if (var5 == null || var4.lastOpened > var5.lastOpened) {
               var2.put(var4.girl, var4);
            }
         }

         ArrayList<qb> var9 = new ArrayList<>(var2.values());
         if (var9.size() >= 2) {
            for (qb var11 : (Iterable<qb>)(var9)) {
               if (var11.nextAutoMailAt <= 0L) {
                  var11.nextAutoMailAt = now + 45000L + ThreadLocalRandom.current().nextLong(75001L);
                  dirty = true;
               } else if (var11.nextAutoMailAt <= now) {
                  List<qb> var6 = var9.stream()
                     .filter(value -> !value.id.equals(var11.id) && !value.girl.equals(var11.girl) && !value.name.equals(var11.name))
                     .toList();
                  if (!var6.isEmpty()) {
                     qb var7 = (qb)var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
                     qf var8 = qg.letter(var11, var7);
                     if (!pX.request(var11, var7, var8)) {
                        deliverLetter(var11, var7, var8, now);
                     }

                     var11.nextAutoMailAt = now + 300000L + ThreadLocalRandom.current().nextLong(420001L);
                     dirty = true;
                  }
               }
            }
         }
      }
   }

   public static void opened(qb profile) {
      long var1 = System.currentTimeMillis();
      if (profile.firstOpened == 0L) {
         profile.firstOpened = var1;
      }

      profile.lastOpened = var1;
      profile.opens++;
      dirty = true;
      save();
   }

   static void trimMail(List<pZ> letters) {
      while (letters.size() > 200) {
         letters.remove(0);
      }
   }

   public static void tick(class_310 client) {
      ensureLoaded();
      if (++tick % 20 == 0 && client.field_1724 != null) {
         long var1 = System.currentTimeMillis();

         for (qb var4 : store.profiles.values()) {
            var4.repair();

            for (qc var6 : var4.reminders) {
               if (!var6.delivered && var6.atMillis <= var1) {
                  var6.delivered = true;
                  client.field_1724.method_7353(class_2561.method_43469("bonfie.system.reminder.message", new Object[]{var4.name, var6.text}), false);
                  if (var6.sound) {
                     client.method_1483().method_4873(class_1109.method_4757(class_3417.field_15195, 1.0F, 0.92F));
                  }

                  dirty = true;
               }
            }
         }

         tickAutomaticMail(var1);
         if (dirty && tick % 600 == 0) {
            save();
         }
      }
   }

   public static void changed() {
      dirty = true;
   }

   static void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        Path path = qe.file();
        if (Files.isRegularFile(path, new LinkOption[0])) {
            try {
                qd qd2 = (qd)GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), qd.class);
                if (qd2 != null) {
                    store = qd2;
                }
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Не удалось прочитать рабочий стол: " + ((Exception)exception))));
            }
        }
        if (qe.store.profiles == null) {
            qe.store.profiles = new LinkedHashMap<String, qb>();
        }
        qe.store.version = 3;
        for (qb qb2 : qe.store.profiles.values()) {
            qb2.repair();
        }
    }

   public static boolean deliverMail(String recipientId, pZ mail) {
      ensureLoaded();
      qb var2 = store.profiles.get(recipientId);
      if (var2 != null && mail != null) {
         var2.inbox.add(mail);
         dirty = true;
         save();
         return true;
      } else {
         return false;
      }
   }

   public static void used(qb profile, String app) {
      if (app != null && !profile.usedApps.contains(app)) {
         profile.usedApps.add(app);
         dirty = true;
      }
   }

   public static qb profile(GirlEntity girl) {
      ensureLoaded();
      String var1 = girl == null ? "unknown" : girl.method_5845();
      qb var2 = store.profiles.computeIfAbsent(var1, ignored -> new qb());
      var2.id = var1;
      if (girl != null) {
         var2.name = girl.method_5476().getString();
         var2.girl = girl.girlAssetId();
      }

      var2.repair();
      return var2;
   }
}
