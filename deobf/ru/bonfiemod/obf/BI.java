package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.home.HomeFocus;
import ru.bonfiemod.home.RoomStatus;

public final class BI {
   public static final int MAX_ROOMS = 64;
   private final List<BH> floors;
   private int nextRoomId;
   private class_2338 min;
   public static final int MAX_KINDS = 8;
   private class_5321<class_1937> world;
   private class_2338 max;
   private HomeFocus focus;
   private String name = "";
   private final List<BO> kinds;
   private String scanSummary;
   public static final int MAX_SIDE = 256;
   private int nextKindId;
   private final List<BM> rooms = new ArrayList<>();
   private class_2338 center;
   public static final int MIN_SIDE = 5;

   public List<BM> rooms() {
      return this.rooms;
   }

   public void setFocus(HomeFocus value) {
      this.focus = value == null ? HomeFocus.ALL : value;
   }

   public boolean hasStatus(RoomStatus status) {
      for (BM var3 : this.rooms) {
         if (var3.status() == status) {
            return true;
         }
      }

      return false;
   }

   public BM findRoom(String spoken, class_2338 from) {
      if (spoken != null && !this.rooms.isEmpty()) {
         String var3 = spoken.trim().toLowerCase(Locale.ROOT).replace('ё', 'е').replace('_', ' ');
         if (var3.isEmpty()) {
            return null;
         } else {
            BM var4 = this.pickNearest(from, room -> !room.name().isEmpty() && room.name().toLowerCase(Locale.ROOT).replace('ё', 'е').equals(var3));
            if (var4 != null) {
               return var4;
            } else {
               for (BO var6 : this.kinds) {
                  String var7 = var6.name().toLowerCase(Locale.ROOT).replace('ё', 'е');
                  if (!var7.isEmpty() && var7.equals(var3)) {
                     BM var8 = this.pickNearest(from, room -> room.kindId() == var6.id());
                     if (var8 != null) {
                        return var8;
                     }
                  }
               }

               RoomStatus var11 = RoomStatus.byIdOrNull(var3);
               if (var11 != null) {
                  BM var12 = this.pickNearest(from, room -> this.answersFor(room, var11));
                  if (var12 != null) {
                     return var12;
                  }
               }

               BM var13 = this.pickNearest(from, room -> {
                  if (room.name().isEmpty()) {
                     return false;
                  } else {
                     String var2 = room.name().toLowerCase(Locale.ROOT).replace('ё', 'е');
                     return var2.contains(var3) || var3.contains(var2);
                  }
               });
               if (var13 != null) {
                  return var13;
               } else {
                  for (BO var15 : this.kinds) {
                     String var9 = var15.name().toLowerCase(Locale.ROOT).replace('ё', 'е');
                     if (!var9.isEmpty() && (var9.contains(var3) || var3.contains(var9))) {
                        BM var10 = this.pickNearest(from, room -> room.kindId() == var15.id());
                        if (var10 != null) {
                           return var10;
                        }
                     }
                  }

                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public void replaceRooms(List<BM> found, List<BH> newFloors) {
      ArrayList var3 = new ArrayList<>(this.rooms);
      this.rooms.clear();
      this.floors.clear();
      this.floors.addAll(newFloors);
      this.nextRoomId = 1;
      found.sort(Comparator.comparingInt(BM::floor).thenComparing(r -> -r.area()));

      for (BM var5 : found) {
         if (this.rooms.size() >= 64) {
            break;
         }

         BM var6 = new BM(this.nextRoomId++, var5.name(), var5.status(), var5.floor(), var5.min(), var5.max(), var5.center(), var5.mask(), var5.area());
         Iterator var7 = var3.iterator();

         while (true) {
            if (var7.hasNext()) {
               BM var8 = (BM)var7.next();
               if (var8.status() == RoomStatus.UNSET && var8.name().isEmpty() && var8.kindId() == 0 || !var8.contains(var5.center())) {
                  continue;
               }

               var6.setStatus(var8.status());
               var6.setKindId(var8.kindId());
               if (!var8.name().isEmpty()) {
                  var6.setName(var8.name());
               }
            }

            this.rooms.add(var6);
            break;
         }
      }
   }

   public static BI fromNbt(class_2487 nbt) {
      BI var1 = new BI();
      if (nbt.method_10545("Focus")) {
         var1.focus = HomeFocus.byId(nbt.method_10558("Focus"));
      }

      int[] var2 = nbt.method_10561("Min");
      int[] var3 = nbt.method_10561("Max");
      int[] var4 = nbt.method_10561("Center");
      if (var2.length >= 3 && var3.length >= 3) {
         var1.min = new class_2338(var2[0], var2[1], var2[2]);
         var1.max = new class_2338(var3[0], var3[1], var3[2]);
         var1.center = var4.length >= 3 ? new class_2338(var4[0], var4[1], var4[2]) : var1.min;
         var1.name = nbt.method_10558("Name");
         var1.nextRoomId = Math.max(1, nbt.method_10550("NextRoom"));
         if (nbt.method_10545("World")) {
            class_2960 var5 = class_2960.method_12829(nbt.method_10558("World"));
            if (var5 != null) {
               var1.world = class_5321.method_29179(class_7924.field_41223, var5);
            }
         }

         class_2499 var10 = nbt.method_10554("Rooms", 10);

         for (int var6 = 0; var6 < var10.size(); var6++) {
            BM var7 = BM.fromNbt(var10.method_10602(var6));
            if (var7 != null) {
               var1.rooms.add(var7);
            }
         }

         class_2499 var11 = nbt.method_10554("Kinds", 10);

         for (int var12 = 0; var12 < var11.size(); var12++) {
            BO var8 = BO.fromNbt(var11.method_10602(var12));
            if (var8 != null) {
               var1.kinds.add(var8);
            }
         }

         var1.nextKindId = Math.max(1, nbt.method_10550("NextKind"));
         class_2499 var13 = nbt.method_10554("Floors", 10);

         for (int var14 = 0; var14 < var13.size(); var14++) {
            class_2487 var9 = var13.method_10602(var14);
            var1.floors.add(new BH(var9.method_10550("Index"), var9.method_10550("YMin"), var9.method_10550("YMax")));
         }

         return var1;
      } else {
         return var1;
      }
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      var1.method_10582("Focus", this.focus.id());
      if (!this.isSet()) {
         return var1;
      } else {
         var1.method_10539("Min", new int[]{this.min.method_10263(), this.min.method_10264(), this.min.method_10260()});
         var1.method_10539("Max", new int[]{this.max.method_10263(), this.max.method_10264(), this.max.method_10260()});
         var1.method_10539("Center", new int[]{this.center.method_10263(), this.center.method_10264(), this.center.method_10260()});
         var1.method_10582("Name", this.name);
         var1.method_10569("NextRoom", this.nextRoomId);
         if (this.world != null) {
            var1.method_10582("World", this.world.method_29177().toString());
         }

         class_2499 var2 = new class_2499();

         for (BM var4 : this.rooms) {
            var2.add(var4.toNbt());
         }

         var1.method_10566("Rooms", var2);
         class_2499 var8 = new class_2499();

         for (BO var5 : this.kinds) {
            var8.add(var5.toNbt());
         }

         var1.method_10566("Kinds", var8);
         var1.method_10569("NextKind", this.nextKindId);
         class_2499 var10 = new class_2499();

         for (BH var6 : this.floors) {
            class_2487 var7 = new class_2487();
            var7.method_10569("Index", var6.index());
            var7.method_10569("YMin", var6.yMin());
            var7.method_10569("YMax", var6.yMax());
            var10.add(var7);
         }

         var1.method_10566("Floors", var10);
         return var1;
      }
   }

   public void clear() {
      this.min = null;
      this.max = null;
      this.center = null;
      this.world = null;
      this.name = "";
      this.rooms.clear();
      this.floors.clear();
      this.nextRoomId = 1;
   }

   public boolean isSet() {
      return this.min != null && this.max != null;
   }

   public class_2338 center() {
      return this.center;
   }

   public void removeRoom(int id) {
      this.rooms.removeIf(room -> room.id() == id);
   }

   public BM room(int id) {
      for (BM var3 : this.rooms) {
         if (var3.id() == id) {
            return var3;
         }
      }

      return null;
   }

   public boolean removeKind(int id) {
      if (!this.kinds.removeIf(kind -> kind.id() == id)) {
         return false;
      } else {
         for (BM var3 : this.rooms) {
            if (var3.kindId() == id) {
               var3.setKindId(0);
            }
         }

         return true;
      }
   }

   public boolean overlaps(class_2338 otherMin, class_2338 otherMax) {
      return !this.isSet()
         ? false
         : this.min.method_10263() <= otherMax.method_10263()
            && this.max.method_10263() >= otherMin.method_10263()
            && this.min.method_10260() <= otherMax.method_10260()
            && this.max.method_10260() >= otherMin.method_10260();
   }

   public BO addKind(String name, int color, boolean work, BonfieCareTask task) {
      if (this.kinds.size() >= 8) {
         return null;
      } else {
         BO var5 = new BO(this.nextKindId++, namex, color, work, task);
         this.kinds.add(var5);
         return var5;
      }
   }

   public BO kind(int id) {
      if (id <= 0) {
         return null;
      } else {
         for (BO var3 : this.kinds) {
            if (var3.id() == id) {
               return var3;
            }
         }

         return null;
      }
   }

   public class_2338 nearestRoom(RoomStatus status, class_2338 from) {
      class_2338 var3 = null;
      double var4 = Double.MAX_VALUE;

      for (BM var7 : this.rooms) {
         if (this.answersFor(var7, status)) {
            double var8 = var7.center().method_10262(from);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7.center();
            }
         }
      }

      return var3;
   }

   public HomeFocus focus() {
      return this.focus;
   }

   public BO kindOf(BM room) {
      return room == null ? null : this.kind(room.kindId());
   }

   public List<BH> floors() {
      return this.floors;
   }

   public BI() {
      this.floors = new ArrayList<>();
      this.nextRoomId = 1;
      this.focus = HomeFocus.ALL;
      this.kinds = new ArrayList<>();
      this.nextKindId = 1;
      this.scanSummary = "";
   }

   public void setScanSummary(String value) {
      this.scanSummary = value == null ? "" : value;
   }

   public RoomStatus effectiveStatus(BM room) {
      if (room == null) {
         return RoomStatus.UNSET;
      } else {
         BO var2 = this.kindOf(room);
         if (var2 == null) {
            return room.status();
         } else {
            RoomStatus var3 = var2.asStatus();
            return var3 == null ? RoomStatus.UNSET : var3;
         }
      }
   }

   public static BI read(class_2540 buf) {
      BI var1 = new BI();
      var1.focus = HomeFocus.byIndex(buf.readByte());
      if (!buf.readBoolean()) {
         return var1;
      } else {
         var1.min = buf.method_10811();
         var1.max = buf.method_10811();
         var1.center = buf.method_10811();
         var1.name = buf.method_10800(64);
         int var2 = buf.method_10816();

         for (int var3 = 0; var3 < var2; var3++) {
            var1.floors.add(new BH(buf.method_10816(), buf.method_10816(), buf.method_10816()));
         }

         int var6 = buf.method_10816();

         for (int var4 = 0; var4 < var6; var4++) {
            var1.kinds.add(BO.read(buf));
         }

         int var7 = buf.method_10816();

         for (int var5 = 0; var5 < var7; var5++) {
            var1.rooms.add(BM.read(buf));
         }

         return var1;
      }
   }

   public class_2338 max() {
      return this.max;
   }

   public class_2561 displayName() {
      return this.name.isEmpty() ? class_2561.method_43471("bonfie.home.title_default") : class_2561.method_43470(this.name);
   }

   public List<BO> kinds() {
      return this.kinds;
   }

   public void setBounds(class_2338 a, class_2338 b, class_2338 centre, class_5321<class_1937> key) {
      this.min = new class_2338(
            Math.min(a.method_10263(), b.method_10263()), Math.min(a.method_10264(), b.method_10264()), Math.min(a.method_10260(), b.method_10260())
         )
         .method_10062();
      this.max = new class_2338(
            Math.max(a.method_10263(), b.method_10263()), Math.max(a.method_10264(), b.method_10264()), Math.max(a.method_10260(), b.method_10260())
         )
         .method_10062();
      this.center = centre.method_10062();
      this.world = key;
   }

   public boolean isInWorld(class_5321<class_1937> current) {
      return this.isSet() && (this.world == null || this.world.equals(current));
   }

   public String scanSummary() {
      return this.scanSummary;
   }

   public boolean coversColumn(class_2338 pos) {
      return this.isSet()
         && pos.method_10263() >= this.min.method_10263()
         && pos.method_10263() <= this.max.method_10263()
         && pos.method_10260() >= this.min.method_10260()
         && pos.method_10260() <= this.max.method_10260();
   }

   private boolean answersFor(BM room, RoomStatus status) {
      BO var3 = this.kindOf(room);
      return var3 != null ? var3.asStatus() == status : room.status() == status;
   }

   public void setName(String value) {
      this.name = value == null ? "" : value;
   }

   public void write(class_2540 buf) {
      buf.writeByte(this.focus.ordinal());
      buf.writeBoolean(this.isSet());
      if (this.isSet()) {
         buf.method_10807(this.min);
         buf.method_10807(this.max);
         buf.method_10807(this.center);
         buf.method_10788(this.name, 64);
         buf.method_10804(this.floors.size());

         for (BH var3 : this.floors) {
            buf.method_10804(var3.index());
            buf.method_10804(var3.yMin());
            buf.method_10804(var3.yMax());
         }

         buf.method_10804(this.kinds.size());

         for (BO var6 : this.kinds) {
            var6.write(buf);
         }

         buf.method_10804(this.rooms.size());

         for (BM var7 : this.rooms) {
            var7.write(buf);
         }
      }
   }

   private BM pickNearest(class_2338 from, Predicate<BM> match) {
      BM var3 = null;
      double var4 = Double.MAX_VALUE;

      for (BM var7 : this.rooms) {
         if (match.test(var7)) {
            double var8 = var7.center().method_10262(from);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   public String name() {
      return this.name;
   }

   public class_2338 min() {
      return this.min;
   }

   public boolean isConfigured() {
      if (this.isSet() && !this.rooms.isEmpty()) {
         for (BM var2 : this.rooms) {
            if (var2.status() != RoomStatus.UNSET) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
