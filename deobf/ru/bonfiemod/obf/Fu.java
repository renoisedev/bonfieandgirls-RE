package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class Fu extends class_18 {
   private final Map<UUID, Ft> genders = new HashMap<>();
   private static final String NBT_PLAYERS = "Players";
   private static final String KEY = "bonfie_player_identity";

   private static Fu get(MinecraftServer server) {
      return (Fu)server.method_30002().method_17983().method_17924(Fu::fromNbt, Fu::new, "bonfie_player_identity");
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry var4 : this.genders.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Id", ((UUID)var4.getKey()).toString());
         var5.method_10567("Gender", (byte)((Ft)var4.getValue()).ordinal());
         var2.add(var5);
      }

      nbt.method_10566("Players", var2);
      return nbt;
   }

   public static void setGender(class_3222 player, boolean female) {
      if (player.method_5682() != null) {
         Fu var2 = get(player.method_5682());
         Ft var3 = female ? Ft.FEMALE : Ft.MALE;
         if (var2.genders.put(player.method_5667(), var3) != var3) {
            var2.method_80();
         }
      }
   }

   private static Fu fromNbt(class_2487 nbt) {
      Fu var1 = new Fu();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            var1.genders.put(UUID.fromString(var4.method_10558("Id")), Ft.byId(var4.method_10571("Gender")));
         } catch (IllegalArgumentException var6) {
         }
      }

      return var1;
   }

   public static void register() {
   }

   public static String promptValue(class_3222 player) {
      if (player.method_5682() == null) {
         return "not chosen; use gender-neutral language";
      } else {
         Ft var1 = get(player.method_5682()).genders.get(player.method_5667());
         if (var1 == Ft.FEMALE) {
            return "female; address her with feminine grammar where the language has grammatical gender";
         } else {
            return var1 == Ft.MALE
               ? "male; address him with masculine grammar where the language has grammatical gender"
               : "not chosen; use gender-neutral language";
         }
      }
   }
}
