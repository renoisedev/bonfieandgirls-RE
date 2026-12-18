package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import ru.bonfiemod.home.RoomStatus;

public final class BM {
   public static final int MIN_HEIGHT = 2;
   private int kindId;
   private final int area;
   private final class_2338 center;
   public static final int MAX_HEIGHT = 16;
   private final byte[] footprint;
   private final int id;
   private String name;
   public static final int MIN_SIDE = 3;
   private final class_2338 min;
   private final class_2338 max;
   private RoomStatus status;
   public static final int MAX_SIDE = 32;
   private int floor;

   public BM(int id, String name, RoomStatus status, int floor, class_2338 min, class_2338 max, class_2338 center, byte[] footprint, int area) {
      this.id = idx;
      this.name = namex == null ? "" : namex;
      this.status = statusx == null ? RoomStatus.UNSET : statusx;
      this.floor = floorx;
      this.min = minx.method_10062();
      this.max = maxx.method_10062();
      this.center = centerx.method_10062();
      this.footprint = footprintx;
      this.area = areax;
   }

   public static BM read(class_2540 buf) {
      int var1 = buf.method_10816();
      String var2 = buf.method_10800(64);
      RoomStatus var3 = RoomStatus.byIndex(buf.readByte());
      int var4 = buf.method_10816();
      class_2338 var5 = buf.method_10811();
      class_2338 var6 = buf.method_10811();
      class_2338 var7 = buf.method_10811();
      int var8 = buf.method_10816();
      int var9 = buf.method_10816();
      byte[] var10 = buf.method_10795();
      BM var11 = new BM(var1, var2, var3, var4, var5, var6, var7, var10, var8);
      var11.kindId = var9;
      return var11;
   }

   byte[] mask() {
      return this.footprint;
   }

   public class_2338 min() {
      return this.min;
   }

   public void setFloor(int value) {
      this.floor = value;
   }

   public String name() {
      return this.name;
   }

   public void write(class_2540 buf) {
      buf.method_10804(this.id);
      buf.method_10788(this.name, 64);
      buf.writeByte(this.status.ordinal());
      buf.method_10804(this.floor);
      buf.method_10807(this.min);
      buf.method_10807(this.max);
      buf.method_10807(this.center);
      buf.method_10804(this.area);
      buf.method_10804(this.kindId);
      buf.method_10813(this.footprint);
   }

   public boolean contains(class_2338 pos) {
      return pos.method_10264() >= this.min.method_10264()
         && pos.method_10264() <= this.max.method_10264()
         && this.covers(pos.method_10263(), pos.method_10260());
   }

   public int floor() {
      return this.floor;
   }

   public int width() {
      return this.max.method_10263() - this.min.method_10263() + 1;
   }

   public class_2338 center() {
      return this.center;
   }

   public int area() {
      return this.area;
   }

   public int id() {
      return this.id;
   }

   public boolean covers(int x, int z) {
      int var3 = x - this.min.method_10263();
      int var4 = z - this.min.method_10260();
      if (var3 >= 0 && var4 >= 0 && var3 < this.width() && var4 < this.depth()) {
         int var5 = var4 * this.width() + var3;
         int var6 = var5 >> 3;
         return var6 < this.footprint.length && (this.footprint[var6] & 1 << (var5 & 7)) != 0;
      } else {
         return false;
      }
   }

   public RoomStatus status() {
      return this.status;
   }

   public class_2338 max() {
      return this.max;
   }

   public int depth() {
      return this.max.method_10260() - this.min.method_10260() + 1;
   }

   public void setName(String value) {
      this.name = value == null ? "" : value;
   }

   public int kindId() {
      return this.kindId;
   }

   public void setStatus(RoomStatus value) {
      this.status = value == null ? RoomStatus.UNSET : value;
   }

   public class_2561 label() {
      return this.name.isEmpty() ? class_2561.method_43469("bonfie.home.room.unnamed", new Object[]{this.id}) : class_2561.method_43470(this.name);
   }

   public void setKindId(int value) {
      this.kindId = Math.max(0, value);
   }

   public static BM fromNbt(class_2487 nbt) {
      int[] var1 = nbt.method_10561("Min");
      int[] var2 = nbt.method_10561("Max");
      int[] var3 = nbt.method_10561("Center");
      if (var1.length >= 3 && var2.length >= 3 && var3.length >= 3) {
         BM var4 = new BM(
            nbt.method_10550("Id"),
            nbt.method_10558("Name"),
            RoomStatus.byId(nbt.method_10558("Status")),
            nbt.method_10550("Floor"),
            new class_2338(var1[0], var1[1], var1[2]),
            new class_2338(var2[0], var2[1], var2[2]),
            new class_2338(var3[0], var3[1], var3[2]),
            nbt.method_10547("Mask"),
            nbt.method_10550("Area")
         );
         var4.kindId = Math.max(0, nbt.method_10550("Kind"));
         return var4;
      } else {
         return null;
      }
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      var1.method_10569("Id", this.id);
      var1.method_10582("Name", this.name);
      var1.method_10582("Status", this.status.id());
      var1.method_10569("Floor", this.floor);
      var1.method_10539("Min", new int[]{this.min.method_10263(), this.min.method_10264(), this.min.method_10260()});
      var1.method_10539("Max", new int[]{this.max.method_10263(), this.max.method_10264(), this.max.method_10260()});
      var1.method_10539("Center", new int[]{this.center.method_10263(), this.center.method_10264(), this.center.method_10260()});
      var1.method_10570("Mask", this.footprint);
      var1.method_10569("Area", this.area);
      if (this.kindId > 0) {
         var1.method_10569("Kind", this.kindId);
      }

      return var1;
   }
}
