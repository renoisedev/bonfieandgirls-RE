package ru.bonfiemod.obf;

import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class hZ extends iX {
   private static final Set<Byte> CLOSES_MENU = Set.of((byte)9, (byte)4, (byte)2, (byte)3, (byte)12, (byte)14, (byte)20, (byte)7);

   protected void method_25426() {
      CompanionVariant var1 = companionVariant(this.entityId);
      String var3 = var1 == null ? "bonfie" : var1.getId();

      byte var2 = switch (var3) {
         case "frenni", "chiku" -> 2;
         case "lucia" -> 2;
         case "goldie" -> 2;
         case "rubie" -> 2;
         case "fexa", "marie" -> 1;
         case "malo", "renamon" -> 1;
         case "miko" -> 1;
         case "roxy" -> 0;
         case "nile" -> 0;
         case "sammy", "poppi", "celestia", "ballora", "ffreddy", "ffoxy", "lolbit", "tangle", "ankha", "vilma", "eliza", "enni", "fluttershy", "rorre", "tsira", "ari", "siera" -> 0;
         default -> 1;
      };
      this.beginPanel(12 + var2 + (var1 == null ? 1 : 0), 248);
      this.hintRow("bonfie.abilities.reissue", "bonfie.abilities.reissue_hint", new class_1799(class_1802.field_8137), button -> cR.reissue(this.entityId));
      if (var1 == CompanionVariant.FRENNI) {
         this.hintRow(
            "bonfie.help_screen.4",
            "bonfie.help_screen.hint.ender_chest",
            new class_1799(class_1802.field_8466),
            b -> this.confirm("bonfie.help_screen.5", List.of("bonfie.help_screen.6", "bonfie.help_screen.7"), () -> this.sendHelp((byte)9))
         );
         this.hintRow(
            "bonfie.help_screen.8",
            "bonfie.help_screen.hint.music_disc",
            new class_1799(class_1802.field_8075),
            b -> this.confirm("bonfie.help_screen.9", List.of("bonfie.help_screen.10", "bonfie.help_screen.11"), () -> this.sendHelp((byte)10))
         );
      }

      if (var1 == CompanionVariant.MARIE) {
         this.hintRow(
            "bonfie.help_screen.73",
            "bonfie.help_screen.hint.repair_all",
            new class_1799(class_1802.field_8782),
            b -> this.confirm("bonfie.help_screen.74", List.of("bonfie.help_screen.75", "bonfie.help_screen.76"), () -> this.sendHelp((byte)15))
         );
      }

      if (var1 == CompanionVariant.FEXA) {
         this.hintRow(
            "bonfie.help_screen.12",
            "bonfie.help_screen.hint.smelt",
            new class_1799(class_1802.field_33400),
            b -> this.confirm("bonfie.help_screen.13", List.of("bonfie.help_screen.14", "bonfie.help_screen.15"), () -> this.sendHelp((byte)11))
         );
      }

      if (var1 == CompanionVariant.LUCIA) {
         this.hintRow("bonfie.help_screen.lucia_scent", "bonfie.help_screen.hint.scent", new class_1799(class_1802.field_8606), b -> this.sendHelp((byte)16));
         this.hintRow(
            "bonfie.help_screen.lucia_trophies", "bonfie.help_screen.hint.trophies", new class_1799(class_1802.field_8054), b -> this.sendHelp((byte)17)
         );
      }

      if (var1 == CompanionVariant.RUBIE) {
         this.hintRow("bonfie.help_screen.rubie_home", "bonfie.help_screen.hint.home_way", new class_1799(class_1802.field_8691), b -> this.sendHelp((byte)18));
         this.hintRow("bonfie.help_screen.rubie_larder", "bonfie.help_screen.hint.larder", new class_1799(class_1802.field_16307), b -> this.sendHelp((byte)19));
      }

      if (var1 == CompanionVariant.GOLDIE) {
         this.hintRow(
            "bonfie.help_screen.goldie_veil",
            "bonfie.help_screen.hint.veil",
            new class_1799(class_1802.field_8574),
            b -> this.confirm(
               "bonfie.help_screen.goldie_veil_title",
               List.of("bonfie.help_screen.goldie_veil_1", "bonfie.help_screen.goldie_veil_2"),
               () -> this.sendHelp((byte)20)
            )
         );
         this.hintRow(
            "bonfie.help_screen.goldie_apples",
            "bonfie.help_screen.hint.apples",
            new class_1799(class_1802.field_8463),
            b -> this.confirm(
               "bonfie.help_screen.goldie_apples_title",
               List.of("bonfie.help_screen.goldie_apples_1", "bonfie.help_screen.goldie_apples_2"),
               () -> this.sendHelp((byte)21)
            )
         );
      }

      if (var1 == CompanionVariant.MALO) {
         this.hintRow("bonfie.help_screen.malo_photo", "bonfie.help_screen.hint.photo", new class_1799(class_1802.field_8892), b -> this.sendHelp((byte)22));
      }

      if (var1 == CompanionVariant.RENAMON) {
         this.hintRow(
            "bonfie.help_screen.renamon_agility", "bonfie.help_screen.hint.agility", new class_1799(class_1802.field_8073), b -> this.sendHelp((byte)23)
         );
      }

      if (var1 == CompanionVariant.MIKO) {
         this.hintRow("bonfie.help_screen.miko_tenko", "bonfie.help_screen.hint.tenko", new class_1799(class_1802.field_27051), b -> this.sendHelp((byte)24));
      }

      if (var1 == CompanionVariant.CHIKU) {
         this.hintRow(
            "bonfie.help_screen.16",
            "bonfie.help_screen.hint.feed",
            new class_1799(class_1802.field_8741),
            b -> this.confirm("bonfie.help_screen.17", List.of("bonfie.help_screen.18", "bonfie.help_screen.19"), () -> this.sendHelp((byte)12))
         );
         this.hintRow(
            "bonfie.help_screen.20",
            "bonfie.help_screen.hint.take_apart",
            new class_1799(class_1802.field_8403),
            b -> this.confirm("bonfie.help_screen.21", List.of("bonfie.help_screen.22", "bonfie.help_screen.23"), () -> this.sendHelp((byte)13))
         );
      }

      if (var1 == null) {
         this.hintRow(
            "bonfie.help_screen.24",
            "bonfie.help_screen.hint.take_apart",
            new class_1799(class_1802.field_8403),
            b -> this.confirm("bonfie.help_screen.25", List.of("bonfie.help_screen.26", "bonfie.help_screen.27"), () -> this.sendHelp((byte)13))
         );
      }

      int var5 = storedXp(this.entityId);
      this.row(
         class_2561.method_43469("bonfie.ui.row_collect_xp", new Object[]{var5}),
         new class_1799(class_1802.field_8287),
         b -> this.confirmText(
            "bonfie.help_screen.28",
            List.of(
               class_2561.method_43471("bonfie.help_screen.29"),
               class_2561.method_43469("bonfie.ui.xp_stored", new Object[]{var5}),
               class_2561.method_43471("bonfie.help_screen.30")
            ),
            () -> this.sendHelp((byte)14)
         )
      );
      this.row(
         "bonfie.help_screen.31",
         new class_1799(class_1802.field_8657),
         b -> this.confirm(
            "bonfie.help_screen.32", List.of("bonfie.help_screen.33", "bonfie.help_screen.34", "bonfie.help_screen.35"), () -> this.sendHelp((byte)0)
         )
      );
      this.row(
         "bonfie.help_screen.36",
         new class_1799(class_1802.field_8782),
         b -> this.confirm("bonfie.help_screen.37", List.of("bonfie.help_screen.38", "bonfie.help_screen.39"), () -> this.sendHelp((byte)1))
      );
      this.row(
         "bonfie.help_screen.40",
         new class_1799(class_1802.field_8183),
         b -> this.confirm("bonfie.help_screen.41", List.of("bonfie.help_screen.42", "bonfie.help_screen.43"), () -> this.sendHelp((byte)2))
      );
      this.row(
         "bonfie.help_screen.44",
         new class_1799(class_1802.field_8463),
         b -> this.confirm("bonfie.help_screen.45", List.of("bonfie.help_screen.46", "bonfie.help_screen.47"), () -> this.sendHelp((byte)3))
      );
      this.row(
         "bonfie.help_screen.48",
         new class_1799(class_1802.field_8465),
         b -> this.confirm("bonfie.help_screen.49", List.of("bonfie.help_screen.50", "bonfie.help_screen.51"), () -> this.sendHelp((byte)4))
      );
      this.row(
         "bonfie.help_screen.52",
         new class_1799(class_1802.field_8204),
         b -> this.confirm("bonfie.help_screen.53", List.of("bonfie.help_screen.54", "bonfie.help_screen.55"), () -> this.sendHelp((byte)5))
      );
      this.row(
         "bonfie.help_screen.56",
         new class_1799(class_1802.field_8251),
         b -> this.confirm("bonfie.help_screen.57", List.of("bonfie.help_screen.58", "bonfie.help_screen.59"), () -> this.sendHelp((byte)6))
      );
      this.row(
         "bonfie.help_screen.60",
         new class_1799(class_1802.field_17346),
         b -> this.confirm("bonfie.help_screen.61", List.of("bonfie.help_screen.62", "bonfie.help_screen.63"), () -> this.sendHelp((byte)7))
      );
      this.row(
         "bonfie.help_screen.64",
         new class_1799(class_1802.field_8705),
         b -> this.confirm("bonfie.help_screen.65", List.of("bonfie.help_screen.66", "bonfie.help_screen.67"), () -> this.sendHelp((byte)8))
      );
      if (var1 == null) {
         this.row(
            "bonfie.help_screen.68",
            new class_1799(class_1802.field_22020),
            b -> this.confirm(
               "bonfie.help_screen.69", List.of("bonfie.help_screen.70", "bonfie.help_screen.71"), () -> this.field_22787.method_1507(new ht(this.entityId))
            )
         );
      }

      this.row("bonfie.help_screen.72", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new kd(this.entityId)));
   }

   private void confirm(String titleKey, List<String> lineKeys, Runnable onConfirm) {
      this.confirmText(titleKey, lineKeys.stream().map(k -> class_2561.method_43471(k)).toList(), onConfirm);
   }

   private void confirmText(String titleKey, List<class_2561> lines, Runnable onConfirm) {
      this.field_22787.method_1507(new ho(class_2561.method_43471(titleKey), this, lines, onConfirm));
   }

   private void sendHelp(byte action) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      var2.writeByte(action);
      ClientPlayNetworking.send(Ev.HELP_ACTION, var2);
      if (CLOSES_MENU.contains(action)) {
         this.field_22787.method_1507(null);
      } else {
         this.field_22787.method_1507(new hZ(this.entityId));
      }
   }

   public hZ(int entityId) {
      super("bonfie.help_screen.1", "bonfie.help_screen.2", "bonfie.help_screen.3", entityId);
   }
}
