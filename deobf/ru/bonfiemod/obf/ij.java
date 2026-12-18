package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Objects;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public final class ij extends iX {
   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new ju(this.entityId));
      }
   }

   @Override
   protected int trackedSignature() {
      GirlEntity var1 = this.girl();
      return var1 == null ? 0 : Objects.hash(var1.isLegendary(), var1.getLegendaryEffects(), var1.getSoftware());
   }

   protected void method_25426() {
      if (this.girl() != null && this.girl().isLegendary()) {
         this.beginPanel(5, 260);
         this.infoRow(class_2561.method_43471("bonfie.legendary.status"), new class_1799(class_1802.field_8862));
         int[] var1 = new int[]{1, 2, 4};
         String[] var2 = new String[]{"glint", "aura", "sparks"};

         for (int var3 = 0; var3 < var1.length; var3++) {
            int var4 = var1[var3];
            GirlEntity var5 = this.girl();
            boolean var6 = var5 != null && var5.hasLegendaryEffect(var4);
            this.row(
               class_2561.method_43469(
                  "bonfie.legendary.effect",
                  new Object[]{
                     class_2561.method_43471(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.legendary.">(var2[var3])
                     ),
                     class_2561.method_43471(var6 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")
                  }
               ),
               new class_1799(class_1802.field_8601),
               b -> {
                  GirlEntity var3x = this.girl();
                  if (var3x != null && var3x.isLegendary()) {
                     class_2540 var4x = PacketByteBufs.create();
                     var4x.writeInt(this.entityId);
                     var4x.writeByte(23);
                     var4x.writeByte(var3x.getLegendaryEffects() ^ var4);
                     ClientPlayNetworking.send(Ev.SET_SETTING, var4x);
                  }
               }
            );
         }

         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8107), b -> this.method_25419());
      } else {
         this.beginPanel(7, 300);
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.title"), new class_1799(CH.LEGENDARY_UPGRADE));
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.software"), new class_1799(class_1802.field_8857));
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.alloy"), new class_1799(CH.LEGENDARY_ALLOY));
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.core"), new class_1799(CH.LEGENDARY_CORE));
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.processor"), new class_1799(CH.LEGENDARY_PROCESSOR));
         this.infoRow(class_2561.method_43471("bonfie.legendary.craft.upgrade"), new class_1799(CH.LEGENDARY_UPGRADE));
         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8107), b -> this.method_25419());
      }
   }

   public ij(int entityId) {
      super("bonfie.legendary.settings", speakerName(entityId), "bonfie.legendary.visual_hint", entityId);
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }
}
