package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DX implements Dv {
   private final boolean[] girlShot;
   public static final int SHIP = 4;
   public static final int HIT = 2;
   private boolean over;
   public static final int SIDE = 10;
   public static final int SUNK = 3;
   public static final int CELLS = 100;
   private int lastPlayerCell;
   public static final int MISS = 1;
   public static final int UNKNOWN = 0;
   private Dt lastGirlMove;
   private final boolean[] playerShot;
   private static final int[] FLEET = new int[]{4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
   public static final int SIZE = 200;
   private final Deque<Integer> hunt;
   private final int[] playerShips;
   private final int[] girlShips = new int[100];

   private int pickTarget(GameDifficulty difficulty, class_5819 random) {
      while (!this.hunt.isEmpty()) {
         int var6 = this.hunt.pollFirst();
         if (!this.girlShot[var6]) {
            return var6;
         }
      }

      ArrayList var3 = new ArrayList();
      boolean var4 = difficulty == GameDifficulty.HARD || difficulty == GameDifficulty.NORMAL && random.method_43056();

      for (int var5 = 0; var5 < 100; var5++) {
         if (!this.girlShot[var5] && (!var4 || (var5 % 10 + var5 / 10) % 2 == 0)) {
            var3.add(var5);
         }
      }

      if (var3.isEmpty()) {
         for (int var7 = 0; var7 < 100; var7++) {
            if (!this.girlShot[var7]) {
               var3.add(var7);
            }
         }
      }

      return var3.isEmpty() ? -1 : (Integer)var3.get(random.method_43048(var3.size()));
   }

   @Override
   public boolean wasSmart(int cell) {
      return cell >= 0 && cell < 100 && this.girlShips[cell] != 0 && sunk(this.girlShips, this.playerShot, this.girlShips[cell]);
   }

   @Override
   public void girlMove(GameDifficulty difficulty, class_5819 random) {
      boolean var3 = false;
      boolean var4 = false;

      while (!this.over) {
         int var5 = this.pickTarget(difficulty, random);
         if (var5 < 0) {
            this.over = true;
            break;
         }

         this.girlShot[var5] = true;
         if (this.playerShips[var5] == 0) {
            break;
         }

         var3 = true;
         if (sunk(this.playerShips, this.girlShot, this.playerShips[var5])) {
            var4 = true;
         }

         if (allSunk(this.playerShips, this.girlShot)) {
            this.over = true;
            break;
         }

         int var6 = var5 % 10;
         int var7 = var5 / 10;
         this.addTarget(var6 - 1, var7);
         this.addTarget(var6 + 1, var7);
         this.addTarget(var6, var7 - 1);
         this.addTarget(var6, var7 + 1);
      }

      this.lastGirlMove = Dt.of(var4 ? "sunk" : (var3 ? "hit" : "miss"));
   }

   @Override
   public int outcome() {
      if (!this.over) {
         return 0;
      } else if (allSunk(this.girlShips, this.playerShot)) {
         return 1;
      } else {
         return allSunk(this.playerShips, this.girlShot) ? 2 : 3;
      }
   }

   public DX(class_5819 random) {
      this.playerShips = new int[100];
      this.girlShot = new boolean[100];
      this.playerShot = new boolean[100];
      this.hunt = new ArrayDeque<>();
      this.lastPlayerCell = -1;
      this.lastGirlMove = Dt.of("miss");
      place(this.girlShips, random);
      place(this.playerShips, random);
   }

   @Override
   public Dt lastGirlMove() {
      return this.lastGirlMove;
   }

   private static boolean allSunk(int[] ships, boolean[] shots) {
      for (int var2 = 0; var2 < 100; var2++) {
         if (ships[var2] != 0 && !shots[var2]) {
            return false;
         }
      }

      return true;
   }

   @Override
   public int[] board() {
      int[] var1 = new int[200];

      for (int var2 = 0; var2 < 100; var2++) {
         var1[var2] = this.playerShot[var2] ? mark(this.girlShips, this.playerShot, var2) : 0;
         int var3 = this.girlShot[var2] ? mark(this.playerShips, this.girlShot, var2) : 0;
         var1[100 + var2] = var3 != 0 ? var3 : (this.playerShips[var2] != 0 ? 4 : 0);
      }

      return var1;
   }

   private static boolean sunk(int[] ships, boolean[] shots, int id) {
      for (int var3 = 0; var3 < 100; var3++) {
         if (ships[var3] == id && !shots[var3]) {
            return false;
         }
      }

      return true;
   }

   private static int mark(int[] ships, boolean[] shots, int cell) {
      if (ships[cell] == 0) {
         return 1;
      } else {
         return sunk(ships, shots, ships[cell]) ? 3 : 2;
      }
   }

   @Override
   public boolean playerMove(int cell) {
      if (!this.over && cell >= 0 && cell < 100 && !this.playerShot[cell]) {
         this.playerShot[cell] = true;
         this.lastPlayerCell = cell;
         if (allSunk(this.girlShips, this.playerShot)) {
            this.over = true;
         }

         return true;
      } else {
         return false;
      }
   }

   private void addTarget(int x, int y) {
      if (x >= 0 && y >= 0 && x < 10 && y < 10) {
         int var3 = y * 10 + x;
         if (!this.girlShot[var3]) {
            this.hunt.addLast(var3);
         }
      }
   }

   @Override
   public boolean girlToMove() {
      return !this.over && this.lastPlayerCell >= 0 && this.girlShips[this.lastPlayerCell] == 0;
   }

   @Override
   public boolean isOver() {
      return this.over;
   }

   private static void place(int[] field, class_5819 random) {
      int var2 = 1;

      for (int var6 : FLEET) {
         for (int var7 = 0; var7 < 500; var7++) {
            boolean var8 = random.method_43056();
            int var9 = random.method_43048(var8 ? 10 - var6 + 1 : 10);
            int var10 = random.method_43048(var8 ? 10 : 10 - var6 + 1);
            if (fits(field, var9, var10, var6, var8)) {
               for (int var11 = 0; var11 < var6; var11++) {
                  int var12 = var8 ? var9 + var11 : var9;
                  int var13 = var8 ? var10 : var10 + var11;
                  field[var13 * 10 + var12] = var2;
               }

               var2++;
               break;
            }
         }
      }
   }

   private static boolean fits(int[] field, int x, int y, int size, boolean horizontal) {
      for (int var5 = 0; var5 < size; var5++) {
         int var6 = horizontal ? x + var5 : x;
         int var7 = horizontal ? y : y + var5;

         for (int var8 = -1; var8 <= 1; var8++) {
            for (int var9 = -1; var9 <= 1; var9++) {
               int var10 = var6 + var9;
               int var11 = var7 + var8;
               if (var10 >= 0 && var11 >= 0 && var10 < 10 && var11 < 10 && field[var11 * 10 + var10] != 0) {
                  return false;
               }
            }
         }
      }

      return true;
   }
}
