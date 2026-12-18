package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class qb {
   public int nextPaintingNumber;
   public long nextPaintingId;
   public int cursor;
   public int clickSound;
   public Map<String, pY> desktopIcons;
   public long lastOpened;
   public List<qc> reminders;
   public long opens;
   public List<pZ> outbox;
   public int effects;
   public int musicVolume;
   public long nextAutoMailAt;
   public String notes;
   public List<qa> paintings;
   public String id = "";
   public int selectedTrack;
   public long firstOpened;
   public List<pZ> inbox;
   public String paint;
   public int autoMailSequence;
   public boolean reminderSound;
   public String girl;
   public int snakeBest;
   public List<String> usedApps;
   public String name = "Девушка";
   public long desktopTicks;
   public int wallpaper;
   public long activePaintingId;

   private void repair() {
      if (this.id == null) {
         this.id = "";
      }

      if (this.name == null || this.name.isBlank()) {
         this.name = "Девушка";
      }

      if (this.girl == null || this.girl.isBlank()) {
         this.girl = "bonfie";
      }

      if (this.notes == null) {
         this.notes = "";
      }

      if (this.usedApps == null) {
         this.usedApps = new ArrayList<>();
      }

      if (this.reminders == null) {
         this.reminders = new ArrayList<>();
      }

      if (this.inbox == null) {
         this.inbox = new ArrayList<>();
      }

      if (this.outbox == null) {
         this.outbox = new ArrayList<>();
      }

      this.inbox.removeIf(mail -> mail == null || this.name.equals(mail.from));
      this.outbox.removeIf(mail -> mail == null || this.name.equals(mail.from));
      if (this.desktopIcons == null) {
         this.desktopIcons = new LinkedHashMap<>();
      }

      if (this.paint == null || this.paint.length() != 160) {
         this.paint = "0".repeat(160);
      }

      if (this.paintings == null) {
         this.paintings = new ArrayList<>();
      }

      this.paintings.removeIf(value -> value == null);
      long var1 = 0L;
      int var3 = 0;

      for (qa var5 : this.paintings) {
         var5.repair();
         var1 = Math.max(var1, var5.id);
         var3 = Math.max(var3, var5.number);
      }

      this.nextPaintingId = Math.max(Math.max(1L, this.nextPaintingId), var1 + 1L);
      this.nextPaintingNumber = Math.max(Math.max(1, this.nextPaintingNumber), var3 + 1);
      if (this.paintings.isEmpty() && !this.paint.equals("0".repeat(160))) {
         qa var6 = new qa(this.nextPaintingId++, this.nextPaintingNumber++, this.paint, System.currentTimeMillis());
         this.paintings.add(var6);
         this.activePaintingId = var6.id;
      }

      if (this.activePaintingId != 0L && this.paintings.stream().noneMatch(value -> value.id == this.activePaintingId)) {
         this.activePaintingId = 0L;
      }

      this.cursor = Math.floorMod(this.cursor, 3);
      this.clickSound = Math.floorMod(this.clickSound, 4);
      this.effects = Math.floorMod(this.effects, 4);
      this.wallpaper = Math.floorMod(this.wallpaper, 6);
      this.musicVolume = Math.max(0, Math.min(100, this.musicVolume));
      this.desktopIcons.entrySet().removeIf(entry -> entry.getKey() == null || entry.getValue() == null);

      for (pY var8 : this.desktopIcons.values()) {
         var8.repair();
      }
   }

   public qb() {
      this.girl = "bonfie";
      this.notes = "";
      this.effects = 1;
      this.musicVolume = 70;
      this.reminderSound = true;
      this.desktopIcons = new LinkedHashMap<>();
      this.usedApps = new ArrayList<>();
      this.reminders = new ArrayList<>();
      this.inbox = new ArrayList<>();
      this.outbox = new ArrayList<>();
      this.paint = "0".repeat(160);
      this.paintings = new ArrayList<>();
      this.nextPaintingId = 1L;
      this.nextPaintingNumber = 1;
   }

   public List<qc> upcoming() {
      return this.reminders.stream().filter(value -> !value.delivered).sorted(Comparator.comparingLong(value -> value.atMillis)).toList();
   }
}
