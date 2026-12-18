package ru.bonfiemod.obf;

import java.util.Objects;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieOutfit;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class gV extends iX {
   private final boolean frenni;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String tint(BonfieOutfit color) {
      return switch (gU.$SwitchMap$ru$bonfiemod$entity$BonfieOutfit[color.ordinal()]) {
         case 1 -> "§7";
         case 2 -> "§a";
         case 3 -> "§8";
         case 4 -> "§9";
         case 5 -> "§e";
         case 6 -> "§d";
         case 7 -> "§f";
         default -> throw new IncompatibleClassChangeError();
      };
   }

   private class_1792 dye(BonfieOutfit color, boolean blankable) {
      return switch (color) {
         case DEFAULT -> blankable ? class_1802.field_8469 : (this.frenni ? class_1802.field_8759 : class_1802.field_8264);
         case GREEN -> class_1802.field_8408;
         case BLACK -> class_1802.field_8226;
         case BLUE -> class_1802.field_8345;
         case YELLOW -> class_1802.field_8192;
         case PINK -> class_1802.field_8330;
         case WHITE -> class_1802.field_8446;
      };
   }

   @Override
   protected int trackedSignature() {
      return Objects.hash(outfitColor(this.entityId), makeupColor(this.entityId), hairColor(this.entityId));
   }

   private String name(BonfieOutfit color, boolean blankable) {
      if (color != BonfieOutfit.DEFAULT) {
         return color.getDisplayName(this.frenni);
      } else {
         return blankable ? "bonfie.appearance_screen.7" : color.getDisplayName(this.frenni);
      }
   }

   public gV(int entityId) {
      super("bonfie.appearance_screen.1", speakerName(entityId), "bonfie.appearance_screen.2", entityId);
      this.frenni = companionVariant(entityId) == CompanionVariant.FRENNI;
   }

   protected void method_25426() {
      this.beginPanel(5, 250);
      this.colorRow("bonfie.appearance_screen.3", BonfieOutfit.byId(outfitColor(this.entityId)), (byte)5, false);
      this.colorRow("bonfie.appearance_screen.4", BonfieOutfit.byId(makeupColor(this.entityId)), (byte)6, true);
      this.colorRow("bonfie.appearance_screen.5", BonfieOutfit.byId(hairColor(this.entityId)), (byte)7, true);
      boolean var1 = outfitColor(this.entityId) == 0 && makeupColor(this.entityId) == 0 && hairColor(this.entityId) == 0;
      this.row(
         class_2561.method_43470(var1 ? "§7" : "").method_10852(class_2561.method_43471("bonfie.ui.look_reset")),
         new class_1799(class_1802.field_8705),
         b -> this.sendSetting((byte)8, 0)
      );
      this.row("bonfie.appearance_screen.6", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(ju.appearance(this.entityId)));
   }

   private void colorRow(String title, BonfieOutfit current, byte key, boolean blankable) {
      BonfieOutfit var5 = current.next();
      this.row(
         class_2561.method_43469(
            "bonfie.ui.color_row",
            new Object[]{
               class_2561.method_43471(title),
               class_2561.method_43470(tint(current)).method_10852(class_2561.method_43471(this.name(current, blankable))),
               class_2561.method_43471(this.name(var5, blankable))
            }
         ),
         new class_1799(this.dye(current, blankable)),
         b -> this.sendSetting(key, var5.getId())
      );
   }

   private void sendSetting(byte key, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(key);
      var3.writeByte(value);
      ClientPlayNetworking.send(Ev.SET_SETTING, var3);
   }
}
