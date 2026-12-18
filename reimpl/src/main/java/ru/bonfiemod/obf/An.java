package ru.bonfiemod.obf;

import java.util.Arrays;
import net.minecraft.class_2487;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.obf.Ai;
import ru.bonfiemod.obf.Aj;
import ru.bonfiemod.obf.Ak;
import ru.bonfiemod.obf.Al;
import ru.bonfiemod.obf.Am;

public final class An {
   int slotIndex;
   public static final int K_MATERIAL = 12;
   public static final int K_PRODUCT = 9;
   public static final int[] DARK = new int[]{0, 1, 3, 7};
   public static final int K_SORT_FRAMES = 2;
   public static final int[] RADII = new int[]{8, 12, 16, 24, 32};
   public static final int[] HERDS = new int[]{4, 8, 12, 24, 48};
   final byte[][] values = new byte[32][20];
   public static final int K_REPLANT = 6;
   static final int TASKS = 32;
   final boolean[] doneSaid;
   public static final int K_TOOL = 11;
   public static final int K_TIER = 10;
   public static final int SLOTS = 6;
   public static final int[] LIMITS = new int[]{0, 16, 32, 64, 128, 256, 512};
   public static final int KEYS = 20;
   public static final int K_ANIMAL = 15;
   public static final int K_LIMIT = 0;
   public static final int K_CROP_BAG = 7;
   public static final int K_PLAIN_BOOKS = 14;
   public static final int K_PIECE = 13;
   int slotElapsed;
   public static final int K_HEARTH_FOOD = 18;
   public static final int K_SORT_AUTO = 1;
   final int[] produced = new int[32];
   public static final int K_HERD = 16;
   public static final int[] DURATIONS = new int[]{5, 10, 15, 20, 30, 45, 60, 90, 120};
   public static final int K_SEW = 19;
   public static final int K_DARK = 17;
   public static final int K_RADIUS = 8;
   public static final int K_SMELT_WHAT = 3;
   final byte[] slotTask;
   final byte[] slotDur;
   public static final int K_CROP = 5;
   public static final int K_FUEL = 4;

   public int slotMinutes(int slot) {
      return DURATIONS[clamp(this.slotDur[slot], DURATIONS.length)];
   }

   public int limit(BonfieCareTask task) {
      return LIMITS[clamp(this.get(task, 0), LIMITS.length)];
   }

   public boolean hasSchedule() {
      for (int var1 = 0; var1 < 6; var1++) {
         if (this.slotTask[var1] >= 0) {
            return true;
         }
      }

      return false;
   }

   public int slotElapsed() {
      return this.slotElapsed;
   }

   public void setSlotDur(int slot, int idx) {
      if (slot >= 0 && slot < 6) {
         this.slotDur[slot] = (byte)clamp(idx, DURATIONS.length);
      }
   }

   public static int options(int key) {
      return switch (key) {
         case 0 -> LIMITS.length;
         case 1, 2, 6, 7, 14 -> 2;
         case 3 -> Am.values().length;
         case 4 -> Ak.values().length;
         case 5 -> Aj.values().length;
         case 8 -> RADII.length;
         default -> 1;
         case 10 -> 4;
         case 11 -> 6;
         case 12 -> 5;
         case 13 -> 5;
         case 15 -> Ai.values().length;
         case 16 -> HERDS.length;
         case 17 -> DARK.length;
         case 18 -> Al.values().length;
         case 19 -> 5;
      };
   }

   public int radius(BonfieCareTask task) {
      return RADII[clamp(this.get(task, 8), RADII.length)];
   }

   public void clearSchedule() {
      Arrays.fill(this.slotTask, (byte)-1);
      this.slotIndex = -1;
      this.slotElapsed = 0;
   }

   public void tickSlot(int ticks) {
      this.slotElapsed += ticks;
   }

   public Aj crop() {
      return Aj.byId(this.get(BonfieCareTask.CROPS, 5));
   }

   public void setSlotTask(int slot, BonfieCareTask task) {
      if (slot >= 0 && slot < 6) {
         this.slotTask[slot] = task == null ? -1 : (byte)task.getId();
         if (slot == this.slotIndex) {
            this.slotElapsed = 0;
         }
      }
   }

   public void fromNbt(class_2487 class_24872) {
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 20; ++j) {
                this.values[i][j] = (byte)An.defaultValue(j);
            }
            if (!class_24872.method_10545((String)((Object)("T" + ((int)i))))) continue;
            byte[] byArray = class_24872.method_10547((String)((Object)("T" + ((int)i))));
            System.arraycopy(byArray, 0, this.values[i], 0, Math.min(byArray.length, 20));
        }
        int[] nArray = class_24872.method_10561("Produced");
        Arrays.fill(this.produced, 0);
        System.arraycopy(nArray, 0, this.produced, 0, Math.min(nArray.length, 32));
        if (class_24872.method_10545("SlotTask")) {
            byte[] byArray = class_24872.method_10547("SlotTask");
            byte[] byArray2 = class_24872.method_10547("SlotDur");
            for (int i = 0; i < 6; ++i) {
                int n = this.slotTask[i] = i < byArray.length ? byArray[i] : -1;
                if (i >= byArray2.length) continue;
                this.slotDur[i] = (byte)An.clamp(byArray2[i], DURATIONS.length);
            }
        }
        this.slotIndex = class_24872.method_10545("SlotIndex") ? class_24872.method_10550("SlotIndex") : -1;
        this.slotElapsed = class_24872.method_10550("SlotElapsed");
    }

   public int get(BonfieCareTask task, int key) {
      return this.values[task.getId()][key];
   }

   public int advanceSlot(boolean restart) {
      int var2 = restart ? -1 : this.slotIndex;

      for (int var3 = 1; var3 <= 6; var3++) {
         int var4 = Math.floorMod(var2 + var3, 6);
         if (this.slotTask[var4] >= 0) {
            this.slotIndex = var4;
            this.slotElapsed = 0;
            return var4;
         }
      }

      this.slotIndex = -1;
      this.slotElapsed = 0;
      return -1;
   }

   public int produced(BonfieCareTask task) {
      return this.produced[task.getId()];
   }

   public boolean apply(BonfieCareTask task, int key, int value, int productCount) {
      if (key >= 0 && key < 20) {
         int var5 = key == 9 ? Math.max(1, productCount) : options(key);
         this.values[task.getId()][key] = (byte)clamp(value, var5);
         if (key == 0) {
            this.doneSaid[task.getId()] = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean limitReached(BonfieCareTask task) {
      int var2 = this.limit(task);
      return var2 > 0 && this.produced[task.getId()] >= var2;
   }

   public BonfieCareTask slotTask(int slot) {
      return slot >= 0 && slot < 6 && this.slotTask[slot] >= 0 ? BonfieCareTask.byId(this.slotTask[slot]) : null;
   }

   public boolean addProduced(BonfieCareTask task, int n) {
      int var3 = task.getId();
      this.produced[var3] = this.produced[var3] + Math.max(0, n);
      if (this.limitReached(task) && !this.doneSaid[var3]) {
         this.doneSaid[var3] = true;
         return true;
      } else {
         return false;
      }
   }

   public int slotDurIdx(int slot) {
      return clamp(this.slotDur[slot], DURATIONS.length);
   }

   public boolean flag(BonfieCareTask task, int key) {
      return this.get(task, key) != 0;
   }

   public void beginTask(BonfieCareTask task) {
      if (task == BonfieCareTask.ALL) {
         Arrays.fill(this.produced, 0);
         Arrays.fill(this.doneSaid, false);
      } else {
         this.produced[task.getId()] = 0;
         this.doneSaid[task.getId()] = false;
      }
   }

   public class_2487 toNbt() {
        class_2487 class_24872 = new class_2487();
        for (int i = 0; i < 32; ++i) {
            boolean bl = true;
            for (int j = 0; j < 20; ++j) {
                if (this.values[i][j] == An.defaultValue(j)) continue;
                bl = false;
                break;
            }
            if (bl) continue;
            class_24872.method_10570((String)((Object)("T" + ((int)i))), (byte[])this.values[i].clone());
        }
        class_24872.method_10539("Produced", (int[])this.produced.clone());
        class_24872.method_10570("SlotTask", (byte[])this.slotTask.clone());
        class_24872.method_10570("SlotDur", (byte[])this.slotDur.clone());
        class_24872.method_10569("SlotIndex", this.slotIndex);
        class_24872.method_10569("SlotElapsed", this.slotElapsed);
        return class_24872;
    }

   public An() {
      this.doneSaid = new boolean[32];
      this.slotTask = new byte[6];
      this.slotDur = new byte[6];
      this.slotIndex = -1;

      for (int var1 = 0; var1 < 32; var1++) {
         for (int var2 = 0; var2 < 20; var2++) {
            this.values[var1][var2] = (byte)defaultValue(var2);
         }
      }

      for (int var3 = 0; var3 < 6; var3++) {
         this.slotTask[var3] = -1;
         this.slotDur[var3] = 3;
      }
   }

   public int herd() {
      return HERDS[clamp(this.get(BonfieCareTask.BREED, 16), HERDS.length)];
   }

   public int product(BonfieCareTask task) {
      return this.get(task, 9);
   }

   public Ai animal() {
      return Ai.byId(this.get(BonfieCareTask.BREED, 15));
   }

   public int slotIndex() {
      return this.slotIndex;
   }

   static int defaultValue(int key) {
      return switch (key) {
         case 1, 2, 6, 14 -> 1;
         default -> 0;
         case 8 -> 3;
         case 16 -> 2;
         case 17 -> 1;
      };
   }

   public int slotRemainingTicks() {
      return this.slotIndex >= 0 && this.slotTask(this.slotIndex) != null ? Math.max(0, this.slotMinutes(this.slotIndex) * 1200 - this.slotElapsed) : 0;
   }

   public Ak fuel() {
      return Ak.byId(this.get(BonfieCareTask.COOK, 4));
   }

   static int clamp(int i, int n) {
      return Math.max(0, Math.min(n - 1, i));
   }

   public Am smeltWhat() {
      return Am.byId(this.get(BonfieCareTask.COOK, 3));
   }

   public Al hearthFood() {
      return Al.byId(this.get(BonfieCareTask.HEARTH, 18));
   }

   public int darkLevel() {
      return DARK[clamp(this.get(BonfieCareTask.WARDS, 17), DARK.length)];
   }
}
