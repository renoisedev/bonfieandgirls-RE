package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_7919;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class hS extends iX {
   private static final int PAGE_SIZE = 7;
   private final String girl;
   private int page;

   private void activate(um entry) {
      String var2 = entry.action().substring(entry.action().indexOf(95) + 1);
      if (entry.channel() == ul.CIRCUS && (var2.equals("cups") || var2.equals("meter"))) {
         this.field_22787.method_1507(new kI(this.entityId, var2));
      }

      cR.request(this.entityId, entry.action());
      if (entry.channel() == ul.CIRCUS && (var2.equals("tag") || var2.equals("mirror") || var2.equals("rest"))) {
         this.field_22787.method_1507(null);
      }
   }

   public hS(int entityId) {
      super("bonfie.abilities.title", speakerName(entityId), "bonfie.abilities.subtitle", entityId);
      CompanionVariant var2 = companionVariant(entityId);
      this.girl = var2 == null ? "bonfie" : var2.getId();
      cR.query(entityId);
   }

   protected void method_25426() {
      List var1 = uo.entries(this.girl);
      int var2 = Math.max(1, (var1.size() + 7 - 1) / 7);
      this.page = Math.min(this.page, var2 - 1);
      int var3 = this.page * 7;
      int var4 = Math.min(var3 + 7, var1.size());
      this.beginPanel(var4 - var3 + 3 + (var2 > 1 ? 3 : 0), 270);

      for (int var5 = var3; var5 < var4; var5++) {
         um var6 = (um)var1.get(var5);
         class_5250 var7 = class_2561.method_43471(var6.titleKey());
         class_5250 var8 = var6.passive() ? class_2561.method_43469("bonfie.mob_powers.passive", new Object[]{var7}) : var7;
         class_5250 var9 = class_2561.method_43471(var6.hintKey());
         if (!var6.passive()) {
            var9 = var9.method_27661()
               .method_27693("\n")
               .method_10852(class_2561.method_43471(var6.trigger() == un.NEVER ? "bonfie.abilities.manual_hint" : "bonfie.abilities.context_hint"));
         }

         int[] var10 = this.reserveRow();
         iU var11 = new iU(
            this.field_22793,
            var10[0],
            var10[1],
            var10[2],
            var10[3],
            var8,
            button -> this.activate(var6),
            new class_1799(var6.icon()),
            this.pal(),
            var6.passive()
         );
         var11.field_22763 = !var6.passive();
         var11.method_47400(class_7919.method_47407(var9));
         this.method_37063(var11);
      }

      this.automaticAbilitiesRow();
      if (var2 > 1) {
         this.row(class_2561.method_43469("bonfie.abilities.page", new Object[]{this.page + 1, var2}), new class_1799(class_1802.field_8407), button -> {});
         this.row("bonfie.abilities.previous", new class_1799(class_1802.field_8107), button -> {
            this.page = (this.page + var2 - 1) % var2;
            this.rebuild();
         });
         this.row("bonfie.abilities.next", new class_1799(class_1802.field_8107), button -> {
            this.page = (this.page + 1) % var2;
            this.rebuild();
         });
      }

      this.row("bonfie.abilities.full_menu", new class_1799(class_1802.field_8674), button -> this.field_22787.method_1507(new jI(this.entityId)));
      this.row("bonfie.abilities.close", new class_1799(class_1802.field_8449), button -> this.method_25419());
   }

   @Override
   protected int trackedSignature() {
      return cR.signature(this.entityId);
   }
}
