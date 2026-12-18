package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1299;
import net.minecraft.class_1352;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2494;
import net.minecraft.class_2499;
import net.minecraft.class_2561;
import net.minecraft.class_2609;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_8113.class_8122;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.RoomStatus;

public class uX extends class_1352 {
   private int placed;
   private class_2338 furnacePos;
   private static final int FURNACE_NEAR = 8;
   private boolean litByUs;
   static final String DISPLAY_TAG = "bonfie_cook_item";
   private static final int UNREACHABLE_COOLDOWN = 600;
   private class_2338 furnaceSpot;
   private class_2338 tableSpot;
   private final List<class_8122> displays = new ArrayList<>();
   private static final int APPROACH_TIMEOUT = 400;
   private static final int NO_TABLE_COOLDOWN = 200;
   private static final int MIX_TICKS = 96;
   private int nearTicks;
   private int stageTicks;
   private int cooldown;
   private uU dish;
   private static final int WAIT_MAX = 120;
   private static final Map<UUID, uX> LIVE_DISPLAYS = new HashMap<>();
   private class_2338 tablePos;
   private int approachTicks;
   private uV recipe;
   private uW stage;
   private static final double SPOT_NEAR = 1.6;
   private final AH furnaceVoice;
   private final GirlEntity bonfie;
   private static final int WAIT_MIN = 50;
   private static final uU[] CHIKU_DISHES = new uU[]{
      new uU(CF.APPLE_JUICE, 16, 2),
      new uU(CF.BAKED_APPLES, 16, 1),
      new uU(CF.BERRY_JAM, 15, 1),
      new uU(CF.PANCAKE, 15, 1),
      new uU(CF.CHEESE_SNACK, 14, 1),
      new uU(CF.MELON_JUICE, 14, 2),
      new uU(CF.NUGGETS, 13, 2),
      new uU(CF.SWEET_POTATO, 13, 1),
      new uU(CF.STRIPS, 12, 1),
      new uU(CF.PICKLED_CARROT, 12, 1),
      new uU(CF.BERRY_SMOOTHIE, 12, 1),
      new uU(CF.BERRY_CUPCAKE, 12, 1),
      new uU(CF.CHEESE_PANCAKE, 11, 1),
      new uU(CF.CHOPS, 11, 1),
      new uU(CF.CHICKEN_WINGS, 11, 1),
      new uU(CF.FISH_SOUP, 10, 1),
      new uU(CF.COFFEE, 10, 1),
      new uU(CF.APPLE_PIE, 9, 1),
      new uU(CF.BEEF_CUTLET, 9, 1),
      new uU(CF.ROAST_CHICKEN, 8, 1),
      new uU(CF.PORK_RIBS, 7, 1),
      new uU(CF.BURGER, 6, 1),
      new uU(CF.PIZZA_SLICE, 9, 2),
      new uU(CF.ULTIMATE_FOOD, 1, 1),
      new uU(class_1802.field_8229, 4, 2),
      new uU(class_1802.field_8423, 4, 3),
      new uU(class_1802.field_8512, 3, 1)
   };
   private static final int AFTER_DISH_COOLDOWN = 20;
   private int waitTicks;
   private static final double SPOT_SNAP = 0.1;
   private int mult;
   private final List<class_1799> onTable = new ArrayList<>();
   private static final uU[] DISHES = new uU[]{
      new uU(class_1802.field_8423, 20, 4),
      new uU(class_1802.field_8229, 18, 2),
      new uU(class_1802.field_8512, 15, 2),
      new uU(class_1802.field_8741, 12, 1),
      new uU(class_1802.field_8208, 10, 1),
      new uU(class_1802.field_8515, 8, 1),
      new uU(class_1802.field_8308, 6, 1),
      new uU(class_1802.field_8071, 5, 1),
      new uU(class_1802.field_17534, 4, 1),
      new uU(class_1802.field_8463, 2, 1)
   };
   private final AH voice = new AH("cook");

   private boolean walkTo(class_2338 spot, class_2338 station) {
      class_243 var3 = class_243.method_24955(spot)
         .method_1031((station.method_10263() - spot.method_10263()) * 0.18, 0.0, (station.method_10260() - spot.method_10260()) * 0.18);
      double var4 = var3.field_1352 - this.bonfie.method_23317();
      double var6 = var3.field_1350 - this.bonfie.method_23321();
      double var8 = var4 * var4 + var6 * var6;
      boolean var10 = Math.abs(var3.field_1351 - this.bonfie.method_23318()) <= 0.6;
      if (var8 > 0.010000000000000002 || !var10) {
         if (++this.approachTicks > 400) {
            this.tablePos = null;
            this.cooldown = xq.cooldownUntil(this.bonfie, 600);
            this.voice.newPause();
            this.voice.pause(this.bonfie, 600);
            return false;
         }

         if (!(var8 > 2.5600000000000005) && var10) {
            this.bonfie.method_5942().method_6340();
            this.bonfie.method_5962().method_6239(var3.field_1352, var3.field_1351, var3.field_1350, 0.5);
            if (++this.nearTicks < 40) {
               return false;
            }
         } else {
            this.nearTicks = 0;
            if (this.bonfie.method_5942().method_6357() || this.bonfie.field_6012 % 20 == 0) {
               this.bonfie.method_5942().method_6337(var3.field_1352, var3.field_1351, var3.field_1350, 0.8);
            }
         }

         if (var8 > 2.5600000000000005 || !var10) {
            return false;
         }
      }

      this.approachTicks = 0;
      this.nearTicks = 0;
      this.bonfie.method_5942().method_6340();
      this.bonfie.method_18800(0.0, this.bonfie.method_18798().field_1351, 0.0);
      this.bonfie.method_5808(var3.field_1352, this.bonfie.method_23318(), var3.field_1350, this.yawTo(station), 0.0F);
      this.face(station);
      return true;
   }

   public static void register() {
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (entity.method_5752().contains("bonfie_cook_item")) {
            uX var2 = LIVE_DISPLAYS.get(entity.method_5667());
            if (var2 == null || var2.bonfie.method_31481()) {
               LIVE_DISPLAYS.remove(entity.method_5667());
               entity.method_31472();
            } else if (entity instanceof class_8122 var3) {
               var2.relink(var3);
            }
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!LIVE_DISPLAYS.isEmpty() && server.method_3780() % 20 == 0) {
            for (uX var2 : new HashSet<>(LIVE_DISPLAYS.values())) {
               if (var2.bonfie.method_31481()) {
                  var2.abandon();
               }
            }
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> LIVE_DISPLAYS.clear());
   }

   private class_2338 findFurnace(class_2338 table) {
      return xq.nearestBlockEntity(this.bonfie.method_37908(), table, table, 8, 3, be -> isFurnace(be.method_11010()));
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed()) {
         return false;
      } else if (this.bonfie.getMode() != BonfieMode.CARETAKER) {
         return false;
      } else if (!this.bonfie.getCareTask().includes(BonfieCareTask.COOKFOOD)) {
         return false;
      } else if (!Ao.allowed(this.bonfie, BonfieCareTask.COOKFOOD)) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.tablePos = this.findTable();
         if (this.tablePos == null) {
            this.cooldown = xq.cooldownUntil(this.bonfie, 200);
            this.voice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.KITCHEN));
            return false;
         } else {
            this.furnacePos = this.findFurnace(this.tablePos);
            this.tableSpot = this.furnacePos == null ? null : this.spotFacing(this.tablePos);
            this.furnaceSpot = this.furnacePos == null ? null : this.spotFacing(this.furnacePos);
            if (this.furnacePos != null && this.tableSpot != null && this.furnaceSpot != null) {
               return true;
            } else {
               this.cooldown = xq.cooldownUntil(this.bonfie, 200);
               this.furnaceVoice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.KITCHEN));
               this.tablePos = this.furnacePos = null;
               return false;
            }
         }
      }
   }

   private void finish() {
      class_1799 var1 = new class_1799(this.dish.item(), this.dish.count() * this.mult);
      this.bonfie.setCookHeld(class_1799.field_8037);
      this.bonfie.setCookStage((byte)0);
      this.bonfie.addToInventoryOrDrop(var1);
      Ao.produced(this.bonfie, BonfieCareTask.COOKFOOD, var1.method_7947());
      this.bonfie.method_5783(class_3417.field_19149, 0.4F, 1.3F);
      this.bonfie
         .speakToOwner(
            this.mult > 1
               ? class_2561.method_43469("bonfie.msg.cooked_many", new Object[]{var1.method_7964(), var1.method_7947()})
               : class_2561.method_43469("bonfie.msg.cooked_one", new Object[]{var1.method_7964()}),
            500
         );
      if (this.bonfie.method_35057() instanceof class_3222 var2) {
         b.homeCooked(var2);
      }

      this.cooldown = xq.cooldownUntil(this.bonfie, 20);
      this.tablePos = null;
   }

   private void light(class_3218 world) {
      class_2680 var2 = world.method_8320(this.furnacePos);
      if (var2.method_28498(class_2741.field_12548) && !(Boolean)var2.method_11654(class_2741.field_12548)) {
         world.method_8652(this.furnacePos, (class_2680)var2.method_11657(class_2741.field_12548, true), 3);
         this.litByUs = true;
      }
   }

   private uU rollDish(uU[] table) {
      int var2 = 0;

      for (uU var6 : table) {
         var2 += var6.weight();
      }

      int var8 = this.bonfie.method_6051().method_43048(var2);

      for (uU var7 : table) {
         var8 -= var7.weight();
         if (var8 < 0) {
            return var7;
         }
      }

      return table[0];
   }

   private void face(class_2338 station) {
      float var2 = this.yawTo(station);
      this.bonfie.method_36456(var2);
      this.bonfie.method_5636(var2);
      this.bonfie.method_5847(var2);
      this.bonfie.method_5942().method_6340();
   }

   private void clearDisplays() {
      for (class_8122 var2 : this.displays) {
         LIVE_DISPLAYS.remove(var2.method_5667());
         var2.method_31472();
      }

      this.displays.clear();
      this.onTable.clear();
   }

   private static class_2499 floats(float... values) {
      class_2499 var1 = new class_2499();

      for (float var5 : values) {
         var1.add(class_2494.method_23244(var5));
      }

      return var1;
   }

   public void abandon() {
      this.clearDisplays();
      if (this.furnacePos != null && this.bonfie.method_37908().method_8393(this.furnacePos.method_10263() >> 4, this.furnacePos.method_10260() >> 4)) {
         this.unlight();
      }

      this.litByUs = false;
      this.bonfie.setCookScene(false);
   }

   private static boolean isFurnace(class_2680 state) {
      return state.method_27852(class_2246.field_10181) || state.method_27852(class_2246.field_16334);
   }

   public static class_1792[] dishItems(CompanionVariant variant) {
      uU[] var1 = variant == CompanionVariant.CHIKU ? CHIKU_DISHES : DISHES;
      class_1792[] var2 = new class_1792[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3].item();
      }

      return var2;
   }

   private uU[] dishTable() {
      return this.bonfie instanceof xY var1 && var1.getVariant() == CompanionVariant.CHIKU ? CHIKU_DISHES : DISHES;
   }

   public uX(GirlEntity bonfie) {
      this.furnaceVoice = new AH("cook_furnace");
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private uU pickDish() {
      uU[] var1 = this.dishTable();
      int var2 = this.bonfie.getCareSettings().product(BonfieCareTask.COOKFOOD);
      if (var2 > 0 && var2 <= var1.length) {
         return var1[var2 - 1];
      } else {
         uU var3 = this.rollDish(var1);
         if (!this.bonfie.cookQualityBoosted()) {
            return var3;
         } else {
            uU var4 = this.rollDish(var1);
            return var4.weight() < var3.weight() ? var4 : var3;
         }
      }
   }

   private void showOnTable(class_3218 world, class_1799 stack, int slot) {
      if (!stack.method_7960()) {
         float var4 = this.bonfie.method_36454();
         double var5 = Math.toRadians(var4);
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);
         double var11 = -Math.cos(var5);
         double var13 = -Math.sin(var5);
         double var15 = -Aq.SLOTS[slot][0] / 16.0;
         double var17 = -Aq.SLOTS[slot][1] / 16.0;
         double var19 = this.bonfie.method_23317() + var7 * var17 + var11 * var15;
         double var21 = this.bonfie.method_23321() + var9 * var17 + var13 * var15;
         double var23 = this.tablePos.method_10264() + 1.0;
         boolean var25 = stack.method_7909() instanceof class_1747;
         class_8122 var26 = (class_8122)class_1299.field_42456.method_5883(world);
         if (var26 != null) {
            class_2487 var27 = new class_2487();
            var26.method_5647(var27);
            var27.method_10566("item", stack.method_7953(new class_2487()));
            var27.method_10582("item_display", "fixed");
            class_2487 var28 = new class_2487();
            float var29 = var25 ? 0.3F : 0.42F;
            var28.method_10566("translation", floats(0.0F, var25 ? 0.15F : 0.02F, 0.0F));
            var28.method_10566("scale", floats(var29, var29, var29));
            float var30 = (float)Math.toRadians(-var4 - 18.0F + 18 * slot) / 2.0F;
            var28.method_10566("left_rotation", floats(0.0F, (float)Math.sin(var30), 0.0F, (float)Math.cos(var30)));
            var28.method_10566(
               "right_rotation", var25 ? floats(0.0F, 0.0F, 0.0F, 1.0F) : floats((float)(-Math.sin(Math.PI / 4)), 0.0F, 0.0F, (float)Math.cos(Math.PI / 4))
            );
            var27.method_10566("transformation", var28);
            var26.method_5651(var27);
            var26.method_5808(var19, var23, var21, 0.0F, 0.0F);
            var26.method_5780("bonfie_cook_item");
            LIVE_DISPLAYS.put(var26.method_5667(), this);
            world.method_8649(var26);
            this.displays.add(var26);
            this.onTable.add(stack.method_7972());
            world.method_14199(new class_2392(class_2398.field_11218, stack), var19, var23 + 0.05, var21, 3, 0.05, 0.02, 0.05, 0.02);
         }
      }
   }

   public boolean method_6266() {
      return !this.bonfie.isLyingInBed()
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.COOKFOOD)
         && this.tablePos != null
         && this.approachTicks < 400
         && this.bonfie.method_37908().method_8320(this.tablePos).method_27852(class_2246.field_9980)
         && isFurnace(this.bonfie.method_37908().method_8320(this.furnacePos));
   }

   private static uV r(class_1792 raw, class_1792... ingredients) {
      return new uV(raw, ingredients);
   }

   public void method_6270() {
      this.bonfie.setCookScene(false);
      this.clearDisplays();
      this.unlight();
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.tablePos = this.furnacePos = null;
      this.stage = null;
   }

   private void relink(class_8122 fresh) {
      for (int var2 = 0; var2 < this.displays.size(); var2++) {
         if (this.displays.get(var2).method_5667().equals(fresh.method_5667())) {
            this.displays.set(var2, fresh);
         }
      }
   }

   private void crumbs(class_3218 world) {
      if (!this.displays.isEmpty()) {
         int var2 = this.bonfie.method_6051().method_43048(this.displays.size());
         class_8122 var3 = this.displays.get(var2);
         world.method_14199(
            new class_2392(class_2398.field_11218, this.onTable.get(var2)),
            var3.method_23317(),
            var3.method_23318() + 0.05,
            var3.method_23321(),
            3,
            0.1,
            0.02,
            0.1,
            0.03
         );
      }
   }

   private static int release(int slot) {
      return switch (slot) {
         case 0 -> 14;
         case 1 -> 14;
         default -> 14;
      };
   }

   private static uV recipe(class_1792 dish) {
      if (dishx == class_1802.field_8423) {
         return r(class_1802.field_8116, class_1802.field_8861, class_1802.field_8479, class_1802.field_8116);
      } else if (dishx == class_1802.field_8229) {
         return r(class_1802.field_8861, class_1802.field_8861, class_1802.field_8861, class_1802.field_8861);
      } else if (dishx == class_1802.field_8512) {
         return r(class_1802.field_8567, class_1802.field_8567, class_1802.field_8567);
      } else if (dishx == class_1802.field_8741) {
         return r(class_1802.field_8741, class_1802.field_17518, class_1802.field_8479, class_1802.field_8803);
      } else if (dishx == class_1802.field_8208) {
         return r(class_1802.field_8428, class_1802.field_17516, class_1802.field_17517, class_1802.field_8428);
      } else if (dishx == class_1802.field_8515) {
         return r(class_1802.field_8428, class_1802.field_8186, class_1802.field_8186, class_1802.field_8428);
      } else if (dishx == class_1802.field_8308) {
         return r(class_1802.field_8504, class_1802.field_8504, class_1802.field_8179, class_1802.field_8567);
      } else if (dishx == class_1802.field_8071) {
         return r(class_1802.field_8179, class_1802.field_8179, class_1802.field_8397, class_1802.field_8397);
      } else if (dishx == class_1802.field_17534) {
         return r(class_1802.field_8803, class_1802.field_8103, class_1802.field_8479, class_1802.field_8861);
      } else if (dishx == class_1802.field_8463) {
         return r(class_1802.field_8279, class_1802.field_8279, class_1802.field_8695);
      } else if (dishx == CF.APPLE_JUICE || dishx == CF.BAKED_APPLES || dishx == CF.APPLE_PIE) {
         return r(class_1802.field_8279, class_1802.field_8279, class_1802.field_8479, class_1802.field_8861);
      } else if (dishx == CF.BERRY_JAM || dishx == CF.BERRY_SMOOTHIE) {
         return r(class_1802.field_16998, class_1802.field_16998, class_1802.field_8479, class_1802.field_8469);
      } else if (dishx == CF.BERRY_CUPCAKE) {
         return r(class_1802.field_16998, class_1802.field_8803, class_1802.field_8479, class_1802.field_8861);
      } else if (dishx == CF.PANCAKE || dishx == CF.CHEESE_PANCAKE) {
         return r(class_1802.field_8803, class_1802.field_8803, class_1802.field_8103, class_1802.field_8861);
      } else if (dishx == CF.CHEESE_SNACK) {
         return r(class_1802.field_8103, class_1802.field_8103, class_1802.field_8861);
      } else if (dishx == CF.MELON_JUICE) {
         return r(class_1802.field_8497, class_1802.field_8497, class_1802.field_8479, class_1802.field_8469);
      } else if (dishx == CF.COFFEE) {
         return r(class_1802.field_8116, class_1802.field_8116, class_1802.field_8479, class_1802.field_8103);
      } else if (dishx == CF.SWEET_POTATO) {
         return r(class_1802.field_8567, class_1802.field_8567, class_1802.field_8479);
      } else if (dishx == CF.PICKLED_CARROT) {
         return r(class_1802.field_8179, class_1802.field_8179, class_1802.field_8479);
      } else if (dishx == CF.FISH_SOUP) {
         return r(class_1802.field_8429, class_1802.field_8429, class_1802.field_8567, class_1802.field_8428);
      } else if (dishx == CF.CHOPS || dishx == CF.PORK_RIBS || dishx == CF.STRIPS) {
         return r(class_1802.field_8389, class_1802.field_8389, class_1802.field_8479);
      } else if (dishx == CF.BEEF_CUTLET || dishx == CF.BURGER) {
         return r(class_1802.field_8046, class_1802.field_8046, class_1802.field_8229, class_1802.field_8803);
      } else if (dishx == CF.NUGGETS || dishx == CF.CHICKEN_WINGS || dishx == CF.ROAST_CHICKEN) {
         return r(class_1802.field_8726, class_1802.field_8726, class_1802.field_8803, class_1802.field_8861);
      } else {
         return dishx == CF.ULTIMATE_FOOD
            ? r(class_1802.field_8463, class_1802.field_8463, class_1802.field_17534, class_1802.field_8071)
            : r(class_1802.field_8861, class_1802.field_8861, class_1802.field_8479, class_1802.field_8803);
      }
   }

   private float yawTo(class_2338 station) {
      double var2 = station.method_10263() + 0.5 - this.bonfie.method_23317();
      double var4 = station.method_10260() + 0.5 - this.bonfie.method_23321();
      return (float)(Math.toDegrees(Math.atan2(var4, var2)) - 90.0);
   }

   public void method_6269() {
      this.bonfie.setCookScene(true);
      this.approachTicks = 0;
      this.dish = this.pickDish();
      this.recipe = recipe(this.dish.item());
      this.mult = this.bonfie.cookBatchBoosted() ? 2 : 1;
      this.placed = 0;
      this.waitTicks = class_3532.method_15340(80 * this.bonfie.cookIntervalTicks() / 300, 50, 120);
      this.enter(uW.TO_TABLE);
   }

   private void unlight() {
      if (this.litByUs && this.furnacePos != null) {
         this.litByUs = false;
         class_2680 var1 = this.bonfie.method_37908().method_8320(this.furnacePos);
         boolean var2 = this.bonfie.method_37908().method_8321(this.furnacePos) instanceof class_2609 var3
            && !var3.method_5438(1).method_7960()
            && !var3.method_5438(0).method_7960();
         if (var1.method_28498(class_2741.field_12548) && (Boolean)var1.method_11654(class_2741.field_12548) && !var2) {
            this.bonfie.method_37908().method_8652(this.furnacePos, (class_2680)var1.method_11657(class_2741.field_12548, false), 3);
         }
      }
   }

   private static int placeTicks(int slot) {
      return switch (slot) {
         case 0 -> 26;
         case 1 -> 26;
         default -> 26;
      };
   }

   public void method_6268() {
      if (this.tablePos != null && this.stage != null && this.bonfie.method_37908() instanceof class_3218 var1) {
         this.stageTicks++;
         switch (this.stage) {
            case TAKE:
               this.face(this.tablePos);
               if (this.stageTicks == 11) {
                  this.bonfie.setCookHeld(new class_1799(this.recipe.ingredients()[this.placed]));
                  this.bonfie.method_5783(class_3417.field_34377, 0.5F, 1.1F);
               }

               if (this.stageTicks >= 24) {
                  this.enter(uW.PLACE);
               }
               break;
            case PLACE:
               this.face(this.tablePos);
               int var6 = Math.min(this.placed, 2);
               if (this.stageTicks == release(var6)) {
                  class_1799 var3 = this.bonfie.getCookHeld().method_7972();
                  this.bonfie.setCookHeld(class_1799.field_8037);
                  this.showOnTable(var1, var3, var6);
                  this.bonfie.method_5783(class_3417.field_34376, 0.5F, 0.9F + 0.1F * var6);
               }

               if (this.stageTicks >= placeTicks(var6)) {
                  this.placed++;
                  if (this.placed < Math.min(3, this.recipe.ingredients().length)) {
                     this.enter(uW.TAKE);
                  } else {
                     this.bonfie.triggerThoughtfulFace(96);
                     this.enter(uW.MIX);
                  }
               }
               break;
            case MIX:
               this.face(this.tablePos);
               int var5 = this.stageTicks % 32;
               if (var5 == 8 || var5 == 24) {
                  this.bonfie.method_5783(class_3417.field_37333, 0.35F, 1.3F + this.bonfie.method_6051().method_43057() * 0.2F);
                  this.crumbs(var1);
               }

               if (this.stageTicks == 48) {
                  this.bonfie.triggerDynamicSmile();
               }

               if (this.stageTicks >= 96) {
                  this.enter(uW.LIFT);
               }
               break;
            case LIFT:
               this.face(this.tablePos);
               if (this.stageTicks == 8) {
                  this.clearDisplays();
                  this.bonfie.setCookHeld(new class_1799(this.recipe.raw()));
                  this.bonfie.method_5783(class_3417.field_34375, 0.35F, 1.4F);
               }

               if (this.stageTicks >= 20) {
                  this.enter(uW.TO_FURNACE);
               }
               break;
            case FURNACE:
               this.face(this.furnacePos);
               if (this.stageTicks == 14) {
                  this.bonfie.setCookHeld(class_1799.field_8037);
                  this.light(var1);
                  this.bonfie.method_5783(class_3417.field_15013, 0.35F, 1.4F);
               }

               if (this.stageTicks == 20) {
                  this.bonfie.triggerSurpriseFace(24);
                  var1.method_14199(
                     class_2398.field_11251,
                     this.furnacePos.method_10263() + 0.5,
                     this.furnacePos.method_10264() + 1.1,
                     this.furnacePos.method_10260() + 0.5,
                     4,
                     0.15,
                     0.05,
                     0.15,
                     0.01
                  );
               }

               if (this.stageTicks >= 44) {
                  this.bonfie.triggerThoughtfulFace(this.waitTicks);
                  this.enter(uW.WAIT);
               }
               break;
            case WAIT:
               this.face(this.furnacePos);
               if (this.stageTicks % 6 == 0) {
                  var1.method_14199(
                     class_2398.field_11251,
                     this.furnacePos.method_10263() + 0.5,
                     this.furnacePos.method_10264() + 1.05,
                     this.furnacePos.method_10260() + 0.5,
                     1,
                     0.12,
                     0.02,
                     0.12,
                     0.005
                  );
               }

               if (this.stageTicks % 30 == 1) {
                  this.bonfie.method_5783(class_3417.field_15006, 0.6F, 1.0F);
               }

               if (this.stageTicks == this.waitTicks * 2 / 3) {
                  this.bonfie.triggerDynamicSmile();
               }

               if (this.stageTicks >= this.waitTicks) {
                  this.enter(uW.TAKE_OUT);
               }
               break;
            case TAKE_OUT:
               this.face(this.furnacePos);
               if (this.stageTicks == 12) {
                  this.unlight();
                  this.bonfie.setCookHeld(new class_1799(this.dish.item()));
                  this.bonfie.method_5783(class_3417.field_15197, 0.4F, 1.2F);
                  this.bonfie.triggerGiftWowFace(30);
               }

               if (this.stageTicks >= 24) {
                  this.enter(uW.TASTE);
               }
               break;
            case TASTE:
               this.face(this.furnacePos);
               if (this.stageTicks == 15) {
                  this.bonfie.method_5783(class_3417.field_20614, 0.5F, 1.2F);
                  class_243 var4 = this.bonfie.method_33571().method_1019(this.bonfie.method_5828(1.0F).method_1021(0.3));
                  var1.method_14199(
                     new class_2392(class_2398.field_11218, new class_1799(this.dish.item())),
                     var4.field_1352,
                     var4.field_1351 - 0.15,
                     var4.field_1350,
                     5,
                     0.06,
                     0.04,
                     0.06,
                     0.03
                  );
               }

               if (this.stageTicks == 27) {
                  this.bonfie.triggerDynamicSmile();
               }

               if (this.stageTicks >= 40) {
                  this.finish();
               }
               break;
            case TO_TABLE:
               if (this.walkTo(this.tableSpot, this.tablePos)) {
                  this.bonfie.triggerDynamicSmile();
                  this.enter(uW.TAKE);
               }
               break;
            case TO_FURNACE:
               if (this.walkTo(this.furnaceSpot, this.furnacePos)) {
                  this.enter(uW.FURNACE);
               }
         }
      }
   }

   private void enter(uW next) {
      this.stage = next;
      this.stageTicks = 0;

      this.bonfie.setCookStage(switch (next) {
         case TAKE -> 1;
         case PLACE -> (byte)(2 + Math.min(this.placed, 2));
         case MIX -> 5;
         case LIFT -> 6;
         case FURNACE -> 7;
         case WAIT -> 8;
         case TAKE_OUT -> 9;
         case TASTE -> 10;
         default -> 0;
      });
   }

   private class_2338 spotFacing(class_2338 station) {
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2350 var6 : class_2353.field_11062) {
         class_2338 var7 = station.method_10093(var6);
         if (xq.canStandAt(this.bonfie, var7)) {
            double var8 = var7.method_19770(this.bonfie.method_19538());
            if (var8 < var3) {
               var3 = var8;
               var2 = var7;
            }
         }
      }

      return var2;
   }

   private class_2338 findTable() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.KITCHEN, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      return xq.nearestBlock(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.KITCHEN),
         xq.stationHeight(this.bonfie, RoomStatus.KITCHEN),
         state -> state.method_27852(class_2246.field_9980)
      );
   }
}
