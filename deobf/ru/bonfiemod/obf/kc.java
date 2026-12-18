package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_339;
import net.minecraft.class_7919;

public class kc extends iX {
   private final List<String> notes;
   private static final int PER_PAGE = 8;
   private int page;

   private class_339 lastRow() {
      return (class_339)this.method_25396().get(this.method_25396().size() - 1);
   }

   public int page() {
      return this.page;
   }

   public kc(int entityId, List<String> notes, int page) {
      super("bonfie.ui.talk_notes_title", speakerName(entityId), "bonfie.ui.talk_notes_sub", entityId);
      this.notes = notesx;
      this.page = pagex;
   }

   protected void method_25426() {
      this.page = Math.max(0, Math.min(this.page, this.pages() - 1));
      int var1 = this.page * 8;
      int var2 = Math.min(this.notes.size(), var1 + 8);
      int var3 = var2 - var1;
      boolean var4 = this.pages() > 1;
      int var5 = Math.max(1, var3) + (var4 ? 1 : 0) + (this.notes.isEmpty() ? 0 : 1) + 1;
      this.beginPanel(var5, 300);
      if (this.notes.isEmpty()) {
         this.infoRow(class_2561.method_43471("bonfie.ui.talk_notes_empty"), new class_1799(class_1802.field_8407));
      }

      for (int var6 = var1; var6 < var2; var6++) {
         int var7 = this.notes.size() - 1 - var6;
         String var8 = this.notes.get(var7);
         this.row(class_2561.method_43470(var8), new class_1799(class_1802.field_8407), b -> this.confirmForget(var7, var8));
         this.lastRow().method_47400(class_7919.method_47407(class_2561.method_43470(var8)));
      }

      if (var4) {
         int var9 = (this.page + 1) % this.pages();
         this.row(
            class_2561.method_43469("bonfie.ui.talk_notes_page", new Object[]{this.page + 1, this.pages()}),
            new class_1799(class_1802.field_8107),
            b -> this.field_22787.method_1507(new kc(this.entityId, this.notes, var9))
         );
      }

      if (!this.notes.isEmpty()) {
         this.row(
            class_2561.method_43471("bonfie.ui.talk_notes_forget_all"),
            new class_1799(class_1802.field_8077),
            b -> this.field_22787
               .method_1507(
                  new ho(
                     class_2561.method_43471("bonfie.ui.talk_notes_title"),
                     this,
                     List.of(class_2561.method_43471("bonfie.ui.talk_notes_forget_all_q")),
                     () -> this.forget(-1, "")
                  )
               )
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> gI.request(this.entityId));
   }

   private void forget(int index, String note) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeInt(index);
      var3.method_10788(note, 128);
      ClientPlayNetworking.send(Ev.FORGET_TALK_NOTE, var3);
   }

   private int pages() {
      return Math.max(1, (this.notes.size() + 8 - 1) / 8);
   }

   public static void request(int entityId) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(entityId);
      ClientPlayNetworking.send(Ev.REQUEST_TALK_NOTES, var1);
   }

   private void confirmForget(int index, String note) {
      this.field_22787
         .method_1507(
            new ho(
               class_2561.method_43471("bonfie.ui.talk_notes_title"),
               this,
               List.of(
                  class_2561.method_43471("bonfie.ui.talk_notes_forget_q"),
                  class_2561.method_43470(
                     note.length() > 44
                        ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(note.substring(0, 44).trim())
                        : note
                  )
               ),
               () -> this.forget(index, note)
            )
         );
   }
}
