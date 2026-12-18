package ru.bonfiemod.obf;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.BonfieGatherTask;

public final class Av {
   private boolean depositPending;
   private int gathered;
   public static final int K_CHOP_KIND = 12;
   public static final int[] LIMITS = new int[]{0, 16, 32, 64, 128, 256, 512};
   public static final int K_RADIUS = 1;
   public static final int TUNNEL_WIDE = 1;
   public static final int FULL_TO_CHEST = 0;
   private int fullAction;
   public static final int[] TUNNEL_LENGTHS = new int[]{0, 16, 32, 64, 128};
   public static final int[] RADII = new int[]{8, 16, 24, 32, 48, 64};
   public static final int K_TORCHES = 8;
   public static final int K_ORE = 5;
   private String customBlock;
   public static final int K_PROTECT_HOME = 11;
   private int tunnelLenIdx;
   private Au status;
   public static final int K_LEAVES = 4;
   private final byte[] limitIdx = new byte[32];
   private boolean protectHome;
   private int tunnelSize;
   public static final int K_REPLANT = 3;
   private int depthIdx;
   private static final int TASKS = 32;
   public static final int K_MINE_KIND = 13;
   public static final int K_DIG_KIND = 14;
   public static final int K_FULL = 2;
   private At ore;
   public static final int[] DEPTHS = new int[]{1, 2, 3, 5};
   public static final int K_TUNNEL_LEN = 6;
   private boolean keepJunk;
   public static final int K_DEPTH = 9;
   private boolean replant;
   public static final int K_LIMIT = 0;
   private boolean torches;
   private boolean takeLeaves;
   private int statusArg;
   public static final int FULL_STOP = 1;
   public static final int K_TUNNEL_SIZE = 7;
   public static final int K_JUNK = 10;
   public static final int TUNNEL_NARROW = 0;
   private class_2338 digAnchor;
   private final byte[] radiusIdx = new byte[32];

   public class_2248 customBlock() {
      if (this.customBlock.isEmpty()) {
         return null;
      } else {
         class_2960 var1 = class_2960.method_12829(this.customBlock);
         if (var1 != null && class_7923.field_41175.method_10250(var1)) {
            class_2248 var2 = (class_2248)class_7923.field_41175.method_10223(var1);
            return var2 == class_2246.field_10124 ? null : var2;
         } else {
            return null;
         }
      }
   }

   public boolean replant() {
      return this.replant;
   }

   public boolean takeLeaves() {
      return this.takeLeaves;
   }

   private static int clamp(int i, int n) {
      return Math.max(0, Math.min(n - 1, i));
   }

   public boolean torches() {
      return this.torches;
   }

   public int fullAction() {
      return this.fullAction;
   }

   public int tunnelLenIdx() {
      return clamp(this.tunnelLenIdx, TUNNEL_LENGTHS.length);
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      var1.method_10570("Limit", (byte[])this.limitIdx.clone());
      var1.method_10570("Radius", (byte[])this.radiusIdx.clone());
      var1.method_10569("Full", this.fullAction);
      var1.method_10556("Replant", this.replant);
      var1.method_10556("Leaves", this.takeLeaves);
      var1.method_10569("Ore", this.ore.ordinal());
      var1.method_10569("TunnelLen", this.tunnelLenIdx);
      var1.method_10569("TunnelSize", this.tunnelSize);
      var1.method_10556("Torches", this.torches);
      var1.method_10569("Depth", this.depthIdx);
      var1.method_10556("Junk", this.keepJunk);
      var1.method_10556("ProtectHome", this.protectHome);
      var1.method_10582("Block", this.customBlock);
      var1.method_10569("Gathered", this.gathered);
      var1.method_10556("Deposit", this.depositPending);
      if (this.digAnchor != null) {
         var1.method_10544("DigAnchor", this.digAnchor.method_10063());
      }

      return var1;
   }

   public class_2487 toSyncNbt() {
      class_2487 var1 = this.toNbt();
      var1.method_10569("Status", this.status.ordinal());
      var1.method_10569("StatusArg", this.statusArg);
      return var1;
   }

   public int limit(BonfieGatherTask task) {
      return LIMITS[clamp(this.limitIdx[task.getId()], LIMITS.length)];
   }

   public int gathered() {
      return this.gathered;
   }

   public int radiusIdx(BonfieGatherTask task) {
      return clamp(this.radiusIdx[task.getId()], RADII.length);
   }

   private static void copyInto(byte[] from, byte[] to) {
      System.arraycopy(from, 0, to, 0, Math.min(from.length, to.length));
   }

   public void setStatus(Au status, int arg) {
      this.status = statusx;
      this.statusArg = arg;
   }

   public At ore() {
      return this.ore;
   }

   public int tunnelSize() {
      return this.tunnelSize;
   }

   public void setCustomBlock(String id) {
      this.customBlock = id == null ? "" : id;
   }

   public int limitIdx(BonfieGatherTask task) {
      return clamp(this.limitIdx[task.getId()], LIMITS.length);
   }

   public boolean keepJunk() {
      return this.keepJunk;
   }

   public boolean apply(BonfieGatherTask task, int key, int value) {
      switch (key) {
         case 0:
            this.limitIdx[task.getId()] = (byte)clamp(value, LIMITS.length);
            break;
         case 1:
            this.radiusIdx[task.getId()] = (byte)clamp(value, RADII.length);
            break;
         case 2:
            this.fullAction = value == 1 ? 1 : 0;
            break;
         case 3:
            this.replant = value != 0;
            break;
         case 4:
            this.takeLeaves = value != 0;
            break;
         case 5:
            this.ore = At.byId(value);
            break;
         case 6:
            this.tunnelLenIdx = clamp(value, TUNNEL_LENGTHS.length);
            break;
         case 7:
            this.tunnelSize = value == 0 ? 0 : 1;
            break;
         case 8:
            this.torches = value != 0;
            break;
         case 9:
            this.depthIdx = clamp(value, DEPTHS.length);
            break;
         case 10:
            this.keepJunk = value != 0;
            break;
         case 11:
            this.protectHome = value != 0;
            break;
         default:
            return false;
      }

      return true;
   }

   public int depthIdx() {
      return clamp(this.depthIdx, DEPTHS.length);
   }

   public void beginTask(class_2338 here) {
      this.gathered = 0;
      this.digAnchor = here == null ? null : here.method_10062();
      this.depositPending = false;
      this.status = Au.SEARCHING;
      this.statusArg = 0;
   }

   public boolean depositPending() {
      return this.depositPending;
   }

   public int depth() {
      return DEPTHS[clamp(this.depthIdx, DEPTHS.length)];
   }

   public Av() {
      this.fullAction = 0;
      this.replant = true;
      this.takeLeaves = true;
      this.ore = At.ALL;
      this.tunnelLenIdx = 0;
      this.tunnelSize = 1;
      this.torches = true;
      this.depthIdx = 1;
      this.keepJunk = false;
      this.protectHome = true;
      this.customBlock = "";
      this.status = Au.IDLE;

      for (BonfieGatherTask var4 : BonfieGatherTask.values()) {
         this.radiusIdx[var4.getId()] = (byte)defaultRadiusIdx(var4);
      }
   }

   public void addGathered(int n) {
      this.gathered = this.gathered + Math.max(0, n);
   }

   public void fromSyncNbt(class_2487 n) {
      this.fromNbt(n);
      this.status = Au.byId(n.method_10550("Status"));
      this.statusArg = n.method_10550("StatusArg");
   }

   public int tunnelLength() {
      return TUNNEL_LENGTHS[clamp(this.tunnelLenIdx, TUNNEL_LENGTHS.length)];
   }

   private static int defaultRadiusIdx(BonfieGatherTask task) {
      return switch (task) {
         case CHOP -> 4;
         case FISH -> 1;
         case DIG -> 2;
         case MINE -> 5;
         case MINE_BLOCK -> 3;
         default -> 2;
      };
   }

   public boolean protectHome() {
      return this.protectHome;
   }

   public void setDepositPending(boolean pending) {
      this.depositPending = pending;
   }

   public Au status() {
      return this.status;
   }

   public int radius(BonfieGatherTask task) {
      return RADII[clamp(this.radiusIdx[task.getId()], RADII.length)];
   }

   public String customBlockId() {
      return this.customBlock;
   }

   public class_2338 digAnchor() {
      return this.digAnchor;
   }

   public void fromNbt(class_2487 n) {
      copyInto(n.method_10547("Limit"), this.limitIdx);
      if (n.method_10545("Radius")) {
         copyInto(n.method_10547("Radius"), this.radiusIdx);
      }

      this.fullAction = n.method_10550("Full") == 1 ? 1 : 0;
      this.replant = !n.method_10545("Replant") || n.method_10577("Replant");
      this.takeLeaves = !n.method_10545("Leaves") || n.method_10577("Leaves");
      this.ore = At.byId(n.method_10550("Ore"));
      this.tunnelLenIdx = clamp(n.method_10550("TunnelLen"), TUNNEL_LENGTHS.length);
      this.tunnelSize = n.method_10545("TunnelSize") && n.method_10550("TunnelSize") == 0 ? 0 : 1;
      this.torches = !n.method_10545("Torches") || n.method_10577("Torches");
      this.depthIdx = n.method_10545("Depth") ? clamp(n.method_10550("Depth"), DEPTHS.length) : 1;
      this.keepJunk = n.method_10577("Junk");
      this.protectHome = !n.method_10545("ProtectHome") || n.method_10577("ProtectHome");
      this.customBlock = n.method_10558("Block");
      this.gathered = n.method_10550("Gathered");
      this.depositPending = n.method_10577("Deposit");
      this.digAnchor = n.method_10545("DigAnchor") ? class_2338.method_10092(n.method_10537("DigAnchor")) : null;
   }

   public int statusArg() {
      return this.statusArg;
   }
}
