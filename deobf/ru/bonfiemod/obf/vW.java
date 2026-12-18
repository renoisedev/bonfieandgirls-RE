package ru.bonfiemod.obf;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1430;
import net.minecraft.class_1452;
import net.minecraft.class_1472;
import net.minecraft.class_1542;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public class vW extends class_1352 {
   private static final double LOOT_RADIUS = 12.0;
   private static final int SCAN_INTERVAL = 30;
   private static final int LOOT_FRESH_TICKS = 900;
   private static final double SEARCH_RADIUS = 70.0;
   private int scanTimer;
   private static final String[] HUNT_LINES = new String[]{"bonfie.hunt_food_goal.1", "bonfie.hunt_food_goal.2", "bonfie.hunt_food_goal.3"};
   private final GirlEntity bonfie;

   private boolean lootNearby() {
      class_238 var1 = this.bonfie.method_5829().method_1009(12.0, 8.0, 12.0);
      return !this.bonfie
         .method_37908()
         .method_8390(class_1542.class, var1, e -> e.method_5805() && !e.method_6983().method_7960() && e.method_6985() < 900)
         .isEmpty();
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (--this.scanTimer > 0) {
         return false;
      } else {
         this.scanTimer = 30;
         return this.bonfie.method_5968() == null && !this.lootNearby();
      }
   }

   public void method_6269() {
      class_238 var1 = this.bonfie.method_5829().method_1009(70.0, 24.0, 70.0);
      List var2 = this.bonfie
         .method_37908()
         .method_8390(
            class_1429.class,
            var1,
            e -> e.method_5805()
               && !e.method_6109()
               && (e instanceof class_1430 || e instanceof class_1452 || e instanceof class_1428 || e instanceof class_1472)
         );
      if (var2.isEmpty()) {
         this.bonfie.speakToOwner("bonfie.hunt_food_goal.4", 1800);
         this.bonfie.clearWorkState();
      } else {
         class_1309 var3 = var2.stream().min(Comparator.comparingDouble(this.bonfie::method_5858)).orElse(null);
         if (var3 != null) {
            this.bonfie.method_5980(var3);
            this.bonfie.speakToOwner(HUNT_LINES[this.bonfie.method_6051().method_43048(HUNT_LINES.length)], 600);
         }
      }
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.HUNT;
   }

   public vW(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.noneOf(class_4134.class));
   }

   public boolean method_6266() {
      return false;
   }
}
