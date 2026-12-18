package ru.bonfiemod.obf;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import ru.bonfiemod.scene.ContactGesture;

public final class K {
   private static final Set<ContactGesture> SELF_INITIATED = Set.of(ContactGesture.HUG, ContactGesture.PET, ContactGesture.HANDSHAKE);
   private static final String[][] ALIASES = new String[][]{
      {"hug", "hug", "embrace", "cuddle", "обним", "объят", "приобн"},
      {"pet", "pet", "pat", "head_pat", "pat_head", "stroke", "погла", "глад", "потрепа"},
      {"handshake", "handshake", "shake_hands", "hand_shake", "hands", "рукопож", "за руку", "за руки", "поручка"},
      {"kiss", "kiss", "поцел", "целу"},
      {"scratch_ear", "scratch_ear", "ear", "ears", "ушк", "ухо", "уши", "за ушком"},
      {"scratch_tail", "scratch_tail", "tail", "хвост"},
      {"touch_chest", "touch_chest", "chest", "boobs", "breast", "груд"},
      {"rub_belly", "rub_belly", "belly", "tummy", "tickle", "пуз", "живот", "щекот"},
      {"spank", "spank", "smack", "slap_butt", "шлеп", "шлёп", "поп"}
   };

   public static Set<ContactGesture> selfInitiatedFor(GirlEntity girl) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (ContactGesture var5 : ContactGesture.values()) {
         if (var5.availableFor(girl) && isSelfInitiated(var5)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   private K() {
   }

   public static ContactGesture byId(String raw) {
      if (raw == null) {
         return null;
      } else {
         String var1 = raw.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace('ё', 'е');
         if (var1.isEmpty()) {
            return null;
         } else {
            String var2 = var1.replace(' ', '_');
            if (var2.endsWith("_player")) {
               var2 = var2.substring(0, var2.length() - "_player".length());
            }

            ContactGesture var3 = ContactGesture.byId(var2);
            if (var3 != null) {
               return var3;
            } else {
               for (String[] var7 : ALIASES) {
                  for (int var8 = 1; var8 < var7.length; var8++) {
                     if (var2.equals(var7[var8].replace(' ', '_'))) {
                        return ContactGesture.byId(var7[0]);
                     }
                  }
               }

               for (String[] var12 : ALIASES) {
                  for (int var13 = 1; var13 < var12.length; var13++) {
                     if (var1.contains(var12[var13])) {
                        return ContactGesture.byId(var12[0]);
                     }
                  }
               }

               return null;
            }
         }
      }
   }

   public static boolean isSelfInitiated(ContactGesture gesture) {
      return SELF_INITIATED.contains(gesture);
   }

   public static String idsFor(GirlEntity girl) {
      StringBuilder var1 = new StringBuilder();

      for (ContactGesture var5 : ContactGesture.values()) {
         if (var5.availableFor(girl)) {
            if (var1.length() > 0) {
               var1.append(", ");
            }

            var1.append(var5.id());
         }
      }

      return var1.toString();
   }
}
