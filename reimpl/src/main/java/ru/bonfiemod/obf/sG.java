package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_3258;
import net.minecraft.class_3259;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_3285;
import net.minecraft.class_3288;
import net.minecraft.class_5250;
import net.minecraft.class_5352;
import net.minecraft.class_7699;
import net.minecraft.class_3288.class_3289;
import net.minecraft.class_3288.class_7679;
import net.minecraft.class_3288.class_7680;

public final class sG implements class_3285 {
   static final class_5352 SOURCE = class_5352.field_25349;
   final class_3264 type;

   int packFormat() {
      return this.type == class_3264.field_14190 ? 15 : 15;
   }

   class_3288 profileOf(sE pack) {
      boolean var2 = false;
      class_5250 var3 = class_2561.method_43470(pack.displayName(var2));
      String var4 = pack.packProfileName();

      try {
         class_7680 var5 = openName -> new sF(
            (class_3262)(pack.getKind() == sC.FOLDER
               ? new class_3259(openName, pack.getPath(), false)
               : new class_3258(openName, pack.getPath().toFile(), false)),
            openName,
            var3,
            this.type
         );
         return class_3288.method_14456(
            var4, var3, true, var5, new class_7679(var3, this.packFormat(), class_7699.method_45397()), this.type, class_3289.field_14280, true, SOURCE
         );
      } catch (Exception var6) {
         System.out.println("[Bonfie][DLC] не подключить ресурсы " + pack + ": " + var6);
         return null;
      }
   }

   public void method_14453(Consumer<class_3288> consumer) {
      for (sE var3 : DlcManager.enabledPacks()) {
         if (var3.hasResources()) {
            class_3288 var4 = this.profileOf(var3);
            if (var4 != null) {
               consumer.accept(var4);
            }
         }
      }
   }

   public sG(class_3264 type) {
      this.type = type;
   }
}
