package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.home.RoomStatus;

public final class ib extends class_437 {
   private static final String[] MENU_ITEMS = new String[]{
      "bonfie.home.map.menu_rename", "bonfie.home.map.menu_kind", "bonfie.home.map.menu_merge", "bonfie.home.map.menu_delete"
   };
   private static final int STATUS_GAP = 2;
   private static final int STATUS_ROW_H = 15;
   private int[] canvas;
   private int dragFromY;
   private int dragToY;
   private int mapX;
   private int offsetY;
   private int menuX;
   private static final int PAD = 7;
   private int panelW;
   private static final int MENU_W = 126;
   private static final int FOOTER_H = 24;
   private int mapW;
   private boolean compactHeight;
   private int dragFromX;
   private final Set<Integer> selected;
   private class_2561 statusTooltip;
   private int statusTop;
   private static final int HEADER_H = 40;
   private int panelH;
   private int floorSlot;
   private int mapY;
   private int[] roomPixels;
   private int panelTop;
   private int mapH;
   private BM hoveredRoom;
   private int panelLeft;
   private int menuY;
   private static final int SIDE_W = 164;
   private Integer mergeSource;
   private int offsetX;
   private int dragToX;
   private static final kL[] MENU_GLYPHS = new kL[]{kL.CHAT, kL.STAR, kL.LINK, kL.CLOSE};
   private double scale;
   private static final int MENU_ROW_H = 17;
   private final int entityId;
   private int statusRowH = 15;
   private BI layout;
   private Integer menuRoom;
   private int[] roomEdges;

   private void sendMerge(int first, int second) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10804(first);
      var3.method_10804(second);
      ClientPlayNetworking.send(Ev.MERGE_ROOMS, var3);
   }

   private int cellZ(int py) {
      return this.layout.min().method_10260() + (int)Math.floor((py - this.offsetY) / this.scale);
   }

   private boolean inStatusList(double mouseX, double mouseY) {
      int var5 = this.panelLeft + this.panelW - 164 - 7 + 4;
      short var6 = 160;
      int var7 = (var6 - 2) / 2;
      RoomStatus[] var8 = RoomStatus.values();

      for (int var9 = 0; var9 < var8.length; var9++) {
         int var10 = var5 + var9 % 2 * (var7 + 2);
         int var11 = this.statusTop + var9 / 2 * this.statusRowH;
         if (!(mouseX < var10) && !(mouseX >= var10 + var7 - 2) && !(mouseY < var11) && !(mouseY >= var11 + this.statusRowH - 1)) {
            if (this.selected.isEmpty()) {
               return true;
            }

            this.sendStatus(var8[var9]);
            this.playClick(false);
            return true;
         }
      }

      return false;
   }

   private boolean handleContextMenu(double mouseX, double mouseY) {
      int var5 = MENU_ITEMS.length * 17 + 8;
      if (!(mouseX < this.menuX) && !(mouseX >= this.menuX + 126) && !(mouseY < this.menuY) && !(mouseY >= this.menuY + var5)) {
         if (!(mouseY < this.menuY + 4) && !(mouseY >= this.menuY + 4 + MENU_ITEMS.length * 17)) {
            int var6 = (int)((mouseY - this.menuY - 4.0) / 17.0);
            int var7 = this.menuRoom;
            this.menuRoom = null;
            switch (var6) {
               case 0:
                  this.openRename(var7);
                  break;
               case 1:
                  this.openKinds(var7);
                  break;
               case 2:
                  this.mergeSource = var7;
                  break;
               case 3:
                  this.sendRoom(Ev.DELETE_ROOM, var7);
            }

            if (var6 >= 0 && var6 < MENU_ITEMS.length) {
               this.playClick(var6 == 3);
            }

            return true;
         } else {
            this.menuRoom = null;
            return true;
         }
      } else {
         this.menuRoom = null;
         return true;
      }
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      if (this.dragFromX >= 0) {
         this.selectInRect();
         this.dragFromX = -1;
         this.rebuild();
         return true;
      } else {
         return super.method_25406(mouseX, mouseY, button);
      }
   }

   private int cellX(int px) {
      return this.layout.min().method_10263() + (int)Math.floor((px - this.offsetX) / this.scale);
   }

   private void sendId(class_2960 channel) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      ClientPlayNetworking.send(channel, var2);
   }

   public void refresh(BI fresh) {
      this.layout = fresh;
      this.selected.removeIf(id -> fresh.room(id) == null);
      if (this.floorSlot >= fresh.floors().size()) {
         this.floorSlot = 0;
      }

      this.method_41843();
   }

   private void sendText(class_2960 channel, String value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10788(value, 48);
      ClientPlayNetworking.send(channel, var3);
   }

   private class_2561 roomHint(BM room) {
      BO var2 = this.layout.kindOf(room);
      class_2561 var3 = var2 != null ? var2.displayName() : room.status().displayName();
      boolean var4 = var2 != null ? var2.isWork() : room.status().isWork();
      return class_2561.method_43469(
         "bonfie.home.map.room_hint", new Object[]{room.label(), var3, class_2561.method_43471(var4 ? "bonfie.home.kind.work" : "bonfie.home.kind.decor")}
      );
   }

   private void drawCanvas(class_332 ctx, iV p) {
      kN.surface(ctx, this.mapX - 2, this.mapY - 2, this.mapW + 4, this.mapH + 4, p, 0.12F, false);
      ctx.method_25294(this.mapX, this.mapY, this.mapX + this.mapW, this.mapY + this.mapH, kN.mix(-267645420, kN.alpha(p.panelTop(), 236), 0.2F));
      if (this.canvas.length == 0) {
         kN.glyph(ctx, kL.HOME, this.mapX + this.mapW / 2 - 7, this.mapY + this.mapH / 2 - 20, 14, kN.alpha(p.accent(), 150));
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43471("bonfie.home.map.empty"),
            this.mapX + 12,
            this.mapY + this.mapH / 2 + 1,
            this.mapW - 24,
            p.subtitle()
         );
      } else {
         for (int var3 = 0; var3 < this.mapH; var3++) {
            int var4 = 0;
            int var5 = this.canvas[var3 * this.mapW];

            for (int var6 = 1; var6 <= this.mapW; var6++) {
               int var7 = var6 < this.mapW ? this.canvas[var3 * this.mapW + var6] : ~var5;
               if (var7 != var5) {
                  if (var5 >>> 24 != 0) {
                     ctx.method_25294(this.mapX + var4, this.mapY + var3, this.mapX + var6, this.mapY + var3 + 1, var5);
                  }

                  var4 = var6;
                  var5 = var7;
               }
            }
         }

         this.drawMapGrid(ctx, p);
         this.drawRoomEdges(ctx);
         this.drawHoveredEdge(ctx, p);
         BH var14 = this.floor();
         if (var14 != null) {
            for (BM var17 : this.layout.rooms()) {
               if (var17.floor() == var14.index()) {
                  int var19 = this.offsetX + (int)((var17.center().method_10263() - this.layout.min().method_10263()) * this.scale);
                  int var21 = this.offsetY + (int)((var17.center().method_10260() - this.layout.min().method_10260()) * this.scale);
                  if (var19 >= 0 && var21 >= 0 && var19 < this.mapW && var21 < this.mapH) {
                     String var8 = String.valueOf(var17.id());
                     int var9 = this.mapX + var19 - this.field_22793.method_1727(var8) / 2;
                     int var10 = this.mapY + var21 - 4;
                     boolean var11 = this.selected.contains(var17.id());
                     int var12 = this.field_22793.method_1727(var8) + 8;
                     int var13 = var9 - 4;
                     ctx.method_25294(var13, var10 - 2, var13 + var12, var10 + 10, var11 ? kN.mix(-535817703, p.accent(), 0.32F) : -804253159);
                     kN.outline(ctx, var13, var10 - 2, var12, 12, var11 ? p.title() : -805306368 | this.roomColor(var17));
                     ctx.method_51433(this.field_22793, var8, var9, var10, var11 ? p.title() : -1, false);
                  }
               }
            }

            if (this.dragFromX >= 0) {
               int var16 = Math.min(this.dragFromX, this.dragToX);
               int var18 = Math.max(this.dragFromX, this.dragToX);
               int var20 = Math.min(this.dragFromY, this.dragToY);
               int var22 = Math.max(this.dragFromY, this.dragToY);
               ctx.method_25294(var16, var20, var18 + 1, var22 + 1, kN.alpha(p.accent(), 24));
               kN.outline(ctx, var16, var20, var18 - var16 + 1, var22 - var20 + 1, p.title());
            }

            this.drawMapCorners(ctx, p);
         }
      }
   }

   public int entityId() {
      return this.entityId;
   }

   public boolean method_25421() {
      return false;
   }

   private BM roomAtCell(int px, int py, BH floor) {
      if (this.scale <= 0.0) {
         return null;
      } else {
         int var4 = this.cellX(px);
         int var5 = this.cellZ(py);

         for (BM var7 : this.layout.rooms()) {
            if (var7.floor() == floor.index() && var7.covers(var4, var5)) {
               return var7;
            }
         }

         return null;
      }
   }

   private void changeFloor(int delta) {
      int var2 = this.layout.floors().size();
      if (var2 > 1) {
         this.floorSlot = Math.floorMod(this.floorSlot + delta, var2);
         this.rebuild();
      }
   }

   private void openKinds(Integer room) {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jp(this.entityId, this, this.layout, room));
      }
   }

   private boolean inMap(double mouseX, double mouseY) {
      return mouseX >= this.mapX && mouseX < this.mapX + this.mapW && mouseY >= this.mapY && mouseY < this.mapY + this.mapH;
   }

   public ib(int entityId, BI layout) {
      super(class_2561.method_43471("bonfie.home.map.title"));
      this.selected = new LinkedHashSet<>();
      this.canvas = new int[0];
      this.roomPixels = new int[0];
      this.roomEdges = new int[0];
      this.scale = 1.0;
      this.dragFromX = -1;
      this.dragFromY = -1;
      this.entityId = entityIdx;
      this.layout = layoutx;
   }

   private BH floor() {
      List var1 = this.layout.floors();
      return var1.isEmpty() ? null : (BH)var1.get(Math.min(this.floorSlot, var1.size() - 1));
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      if (this.dragFromX >= 0) {
         this.dragToX = (int)mouseX;
         this.dragToY = (int)mouseY;
         return true;
      } else {
         return super.method_25403(mouseX, mouseY, button, dx, dy);
      }
   }

   private void sendRoom(class_2960 channel, int roomId) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10804(roomId);
      ClientPlayNetworking.send(channel, var3);
   }

   private void drawMapCorners(class_332 ctx, iV p) {
      int var3 = kN.alpha(p.accent(), 210);
      int var4 = this.mapX;
      int var5 = this.mapX + this.mapW;
      int var6 = this.mapY;
      int var7 = this.mapY + this.mapH;
      ctx.method_25294(var4, var6, var4 + 10, var6 + 1, var3);
      ctx.method_25294(var4, var6, var4 + 1, var6 + 10, var3);
      ctx.method_25294(var5 - 10, var6, var5, var6 + 1, var3);
      ctx.method_25294(var5 - 1, var6, var5, var6 + 10, var3);
      ctx.method_25294(var4, var7 - 1, var4 + 10, var7, var3);
      ctx.method_25294(var4, var7 - 10, var4 + 1, var7, var3);
      ctx.method_25294(var5 - 10, var7 - 1, var5, var7, var3);
      ctx.method_25294(var5 - 1, var7 - 10, var5, var7, var3);
   }

   private void sendRoomText(int roomId, String value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10804(roomId);
      var3.method_10788(value, 48);
      ClientPlayNetworking.send(Ev.RENAME_ROOM, var3);
   }

   private void drawRoomEdges(class_332 ctx) {
      for (int var2 = 0; var2 < this.mapH; var2++) {
         int var3 = var2 * this.mapW;
         int var4 = 0;
         int var5 = this.roomEdges[var3];

         for (int var6 = 1; var6 <= this.mapW; var6++) {
            int var7 = var6 < this.mapW ? this.roomEdges[var3 + var6] : ~var5;
            if (var7 != var5) {
               if (var5 >>> 24 != 0) {
                  ctx.method_25294(
                     this.mapX + var4,
                     this.mapY + var2,
                     this.mapX + var6,
                     this.mapY + var2 + 1,
                     kN.alpha(var5, this.selected.contains(this.roomPixels[var3 + var4]) ? 245 : 150)
                  );
               }

               var4 = var6;
               var5 = var7;
            }
         }
      }
   }

   private iV pal() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? iX.paletteForGirl(var1)
         : iX.paletteFor(null);
   }

   protected void method_25426() {
      this.panelW = Math.min(this.field_22789 - 16, 520);
      this.panelH = Math.min(this.field_22790 - 16, 240);
      this.compactHeight = this.panelH < 210;
      int var1 = this.compactHeight ? 23 : 42;
      this.statusRowH = Math.max(9, Math.min(15, (this.panelH - 24 - 40 - var1 - 2) / ((RoomStatus.values().length + 1) / 2)));
      this.panelLeft = (this.field_22789 - this.panelW) / 2;
      this.panelTop = (this.field_22790 - this.panelH) / 2;
      this.mapX = this.panelLeft + 7;
      this.mapY = this.panelTop + 40;
      this.mapW = this.panelW - 164 - 21;
      this.mapH = this.panelH - 40 - 24 - 7;
      ia var2 = new ia(this.mapX, this.panelTop + 20, false, b -> this.changeFloor(-1), this.pal());
      ia var3 = new ia(this.mapX + 19, this.panelTop + 20, true, b -> this.changeFloor(1), this.pal());
      var2.field_22763 = this.layout.floors().size() > 1;
      var3.field_22763 = this.layout.floors().size() > 1;
      this.method_37063(var2);
      this.method_37063(var3);
      int var4 = this.panelTop + this.panelH - 24 + 3;
      int var5 = this.panelW - 14;
      byte var6 = 4;
      int var7 = Math.max(58, var5 / 5);
      int var8 = (var5 - var7 - var6 * 2) / 2;
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 7,
            var4,
            var8,
            17,
            class_2561.method_43471("bonfie.home.map.auto"),
            b -> this.sendId(Ev.AUTO_ROOMS),
            new class_1799(class_1802.field_8251),
            this.pal()
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 7 + var8 + var6,
            var4,
            var8,
            17,
            class_2561.method_43471("bonfie.home.map.rename_home"),
            b -> this.openRename(null),
            new class_1799(class_1802.field_8448),
            this.pal()
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + this.panelW - 7 - var7,
            var4,
            var7,
            17,
            class_2561.method_43471("bonfie.home.map.done"),
            b -> this.method_25419(),
            new class_1799(class_1802.field_8449),
            this.pal()
         )
      );
      this.rebuild();
   }

   private void drawSide(class_332 ctx, int mouseX, int mouseY, iV p) {
      int var5 = this.panelLeft + this.panelW - 164 - 7 + 4;
      int var6 = this.panelTop + 40;
      short var7 = 160;
      BM var8 = this.selected.size() == 1 ? this.layout.room(this.selected.iterator().next()) : null;
      BM var9 = var8 != null ? var8 : (this.selected.isEmpty() ? this.hoveredRoom : null);
      Object var10;
      if (var9 != null) {
         var10 = var9.label();
      } else if (this.selected.isEmpty()) {
         var10 = class_2561.method_43471("bonfie.home.map.pick_room");
      } else {
         var10 = class_2561.method_43469("bonfie.home.map.picked_many", new Object[]{this.selected.size()});
      }

      kN.surface(ctx, var5 - 3, var6 - 2, var7 + 3, this.compactHeight ? 20 : 38, p, var9 == this.hoveredRoom && var8 == null ? 0.32F : 0.08F, false);
      RoomStatus var11 = var9 == null ? RoomStatus.UNSET : var9.status();
      kN.icon(ctx, var11.icon(), var5 + 3, var6 + 5, this.compactHeight ? 8 : 10, var9 == null ? p.subtitle() : 0xFF000000 | this.roomColor(var9));
      kN.text(ctx, this.field_22793, (class_2561)var10, var5 + (this.compactHeight ? 15 : 18), var6 + 3, var7 - (this.compactHeight ? 19 : 22), p.title());
      if (!this.compactHeight && var9 != null) {
         BO var25 = this.layout.kindOf(var9);
         boolean var27 = var25 != null ? var25.isWork() : var9.status().isWork();
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43469(
               "bonfie.home.map.room_status",
               new Object[]{
                  class_2561.method_43469(
                     "bonfie.home.map.room_status_of",
                     new Object[]{
                        var25 != null ? var25.displayName() : var9.status().displayName(),
                        class_2561.method_43471(var27 ? "bonfie.home.kind.work" : "bonfie.home.kind.decor")
                     }
                  )
               }
            ),
            var5 + 18,
            var6 + 15,
            var7 - 22,
            p.subtitle()
         );
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43469("bonfie.home.map.room_area", new Object[]{var9.area()}),
            var5 + 18,
            var6 + 25,
            var7 - 22,
            p.subtitle()
         );
      } else if (!this.compactHeight && !this.selected.isEmpty()) {
         int var12 = 0;

         for (int var14 : this.selected) {
            BM var15 = this.layout.room(var14);
            if (var15 != null) {
               var12 += var15.area();
            }
         }

         kN.text(
            ctx, this.field_22793, class_2561.method_43469("bonfie.home.map.room_area", new Object[]{var12}), var5 + 18, var6 + 18, var7 - 22, p.subtitle()
         );
      }

      this.statusTop = var6 + (this.compactHeight ? 23 : 42);
      RoomStatus[] var26 = RoomStatus.values();
      int var28 = (var7 - 2) / 2;
      RoomStatus var29 = this.commonSelectedStatus();

      for (int var30 = 0; var30 < var26.length; var30++) {
         RoomStatus var16 = var26[var30];
         int var17 = var5 + var30 % 2 * (var28 + 2);
         int var18 = this.statusTop + var30 / 2 * this.statusRowH;
         boolean var19 = mouseX >= var17 && mouseX < var17 + var28 - 2 && mouseY >= var18 && mouseY < var18 + this.statusRowH - 1;
         boolean var20 = !this.selected.isEmpty();
         boolean var21 = var29 == var16;
         int var22 = 0xFF000000 | var16.color();
         ctx.method_25294(
            var17 + 1, var18 + 1, var17 + var28 - 2, var18 + this.statusRowH - 1, var20 ? kN.alpha(var22, var21 ? 78 : (var19 ? 54 : 25)) : 706222626
         );
         kN.outline(
            ctx,
            var17,
            var18,
            var28 - 1,
            this.statusRowH,
            var21 ? kN.mix(var22, p.title(), 0.34F) : kN.alpha(var19 && var20 ? p.accent() : var22, var20 ? 112 : 30)
         );
         if (var21) {
            ctx.method_25294(var17 + 3, var18 + 1, var17 + var28 - 4, var18 + 2, kN.alpha(p.title(), 155));
         }

         int var23 = Math.max(6, Math.min(8, this.statusRowH - 5));
         kN.icon(
            ctx, var16.icon(), var17 + 4, var18 + (this.statusRowH - var23) / 2, var23, var20 ? kN.mix(var22, p.title(), var19 ? 0.42F : 0.18F) : p.subtitle()
         );
         Object var24 = var16 == RoomStatus.UNSET ? class_2561.method_43471("bonfie.home.map.clear_status") : var16.displayName();
         if (var19) {
            this.statusTooltip = (class_2561)var24;
         }

         kN.text(
            ctx,
            this.field_22793,
            (class_2561)var24,
            var17 + 15,
            var18 + Math.max(1, (this.statusRowH - 8) / 2),
            var28 - 18,
            !var20 ? kN.alpha(p.subtitle(), 95) : (!var19 && !var21 ? p.subtitle() : p.title())
         );
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.menuRoom != null && this.handleContextMenu(mouseX, mouseY)) {
         return true;
      } else if (this.inStatusList(mouseX, mouseY)) {
         return true;
      } else if (this.inMap(mouseX, mouseY)) {
         BM var6 = this.roomAt(mouseX, mouseY);
         if (button == 1) {
            if (var6 != null) {
               this.menuRoom = var6.id();
               int var7 = MENU_ITEMS.length * 17 + 8;
               this.menuX = Math.max(this.panelLeft + 3, Math.min((int)mouseX, this.panelLeft + this.panelW - 126 - 3));
               this.menuY = Math.max(this.panelTop + 3, Math.min((int)mouseY, this.panelTop + this.panelH - var7 - 3));
               this.playClick(false);
            }

            return true;
         } else if (this.mergeSource != null && var6 != null) {
            this.sendMerge(this.mergeSource, var6.id());
            this.mergeSource = null;
            this.playClick(false);
            return true;
         } else if (var6 == null) {
            if (!method_25442()) {
               this.selected.clear();
            }

            this.dragFromX = (int)mouseX;
            this.dragFromY = (int)mouseY;
            this.dragToX = this.dragFromX;
            this.dragToY = this.dragFromY;
            this.rebuild();
            return true;
         } else {
            if (method_25442()) {
               if (!this.selected.remove(var6.id())) {
                  this.selected.add(var6.id());
               }
            } else {
               this.selected.clear();
               this.selected.add(var6.id());
            }

            this.playClick(false);
            this.rebuild();
            return true;
         }
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   private void drawHoveredEdge(class_332 ctx, iV p) {
      if (this.hoveredRoom != null) {
         int var3 = this.hoveredRoom.id();

         for (int var4 = 0; var4 < this.roomEdges.length; var4++) {
            if (this.roomEdges[var4] != 0 && this.roomPixels[var4] == var3) {
               int var5 = var4 % this.mapW;
               int var6 = var4 / this.mapW;
               ctx.method_25294(this.mapX + var5, this.mapY + var6, this.mapX + var5 + 1, this.mapY + var6 + 1, p.title());
            }
         }
      }
   }

   private void paintRooms() {
      BH var1 = this.floor();
      if (var1 != null) {
         for (BM var3 : this.layout.rooms()) {
            if (var3.floor() == var1.index()) {
               boolean var4 = this.selected.contains(var3.id());
               int var5 = this.roomColor(var3);

               for (int var6 = 0; var6 < this.mapH; var6++) {
                  int var7 = this.cellZ(var6);

                  for (int var8 = 0; var8 < this.mapW; var8++) {
                     int var9 = this.cellX(var8);
                     if (var3.covers(var9, var7)) {
                        int var10 = var6 * this.mapW + var8;
                        int var11 = this.canvas[var10];
                        this.canvas[var10] = 0xFF000000 | kN.mix(var11 & 16777215, var5, var4 ? 0.8F : 0.58F);
                        this.roomPixels[var10] = var3.id();
                        boolean var12 = var8 == 0
                           || var6 == 0
                           || var8 == this.mapW - 1
                           || var6 == this.mapH - 1
                           || !var3.covers(this.cellX(var8 - 1), var7)
                           || !var3.covers(this.cellX(var8 + 1), var7)
                           || !var3.covers(var9, this.cellZ(var6 - 1))
                           || !var3.covers(var9, this.cellZ(var6 + 1));
                        if (var12) {
                           this.roomEdges[var10] = var4 ? this.pal().title() : 0xFF000000 | var5;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private BM roomAt(double mouseX, double mouseY) {
      BH var5 = this.floor();
      return var5 == null ? null : this.roomAtCell((int)(mouseX - this.mapX), (int)(mouseY - this.mapY), var5);
   }

   private int roomColor(BM room) {
      BO var2 = this.layout.kindOf(room);
      return var2 == null ? room.status().color() : var2.color();
   }

   private void drawContextMenu(class_332 ctx, int mouseX, int mouseY, iV p) {
      BM var5 = this.layout.room(this.menuRoom);
      if (var5 == null) {
         this.menuRoom = null;
      } else {
         int var6 = MENU_ITEMS.length * 17 + 8;
         kN.panel(ctx, this.menuX, this.menuY, 126, var6, p);

         for (int var7 = 0; var7 < MENU_ITEMS.length; var7++) {
            int var8 = this.menuY + 4 + var7 * 17;
            boolean var9 = mouseX >= this.menuX + 3 && mouseX < this.menuX + 126 - 3 && mouseY >= var8 && mouseY < var8 + 17;
            int var10 = var7 == 2 ? -1741966 : p.accent();
            ctx.method_25294(this.menuX + 3, var8, this.menuX + 126 - 3, var8 + 17 - 1, var9 ? kN.alpha(var10, 46) : 907286046);
            kN.glyph(ctx, MENU_GLYPHS[var7], this.menuX + 8, var8 + 4, 8, var9 ? (var7 == 2 ? -24411 : p.title()) : var10);
            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43471(MENU_ITEMS[var7]),
               this.menuX + 21,
               var8 + 4,
               98,
               var9 ? p.title() : (var7 == 2 ? -1072730 : p.label())
            );
         }
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = this.pal();
      kN.panel(ctx, this.panelLeft, this.panelTop, this.panelW, this.panelH, var5);
      kN.glyph(ctx, kL.MAP, this.panelLeft + 7 + 1, this.panelTop + 7, 10, var5.accent());
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43471("bonfie.home.map.title").method_27661().method_27694(s -> s.method_10982(true)),
         this.panelLeft + 7 + 17,
         this.panelTop + 5,
         this.panelW - 164 - 68,
         var5.title()
      );
      kN.text(ctx, this.field_22793, this.layout.displayName(), this.panelLeft + 7 + 17, this.panelTop + 17, this.panelW - 164 - 68, var5.subtitle());
      ctx.method_25294(this.panelLeft + 7, this.panelTop + 40 - 4, this.panelLeft + this.panelW - 7, this.panelTop + 40 - 3, kN.alpha(var5.accent(), 48));
      BH var6 = this.floor();
      Object var7 = var6 == null ? class_2561.method_43471("bonfie.home.map.no_floors") : var6.displayName();
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.home.map.floor", new Object[]{var7}),
         this.mapX + 43,
         this.panelTop + 24,
         Math.max(20, this.mapW - 45),
         var5.accent()
      );
      this.hoveredRoom = this.inMap(mouseX, mouseY) ? this.roomAt(mouseX, mouseY) : null;
      this.statusTooltip = null;
      if (this.hoveredRoom != null && this.menuRoom == null) {
         this.statusTooltip = this.roomHint(this.hoveredRoom);
      }

      this.drawCanvas(ctx, var5);
      this.drawSide(ctx, mouseX, mouseY, var5);
      super.method_25394(ctx, mouseX, mouseY, delta);
      if (this.menuRoom != null) {
         this.drawContextMenu(ctx, mouseX, mouseY, var5);
      }

      if (this.mergeSource != null) {
         int var8 = Math.min(this.mapW - 12, this.field_22793.method_27525(class_2561.method_43471("bonfie.home.map.merge_pick")) + 16);
         int var9 = this.mapX + (this.mapW - var8) / 2;
         int var10 = this.mapY + this.mapH - 18;
         kN.surface(ctx, var9, var10, var8, 14, var5, 0.75F, false);
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43471("bonfie.home.map.merge_pick").method_27692(class_124.field_1054),
            var9 + 7,
            var10 + 3,
            var8 - 14,
            -8054
         );
      }

      if (this.statusTooltip != null && this.menuRoom == null) {
         ctx.method_51438(this.field_22793, this.statusTooltip, mouseX, mouseY);
      }
   }

   private void playClick(boolean back) {
      if (this.field_22787 != null) {
         kJ.play(this.field_22787.method_1483(), back);
      }
   }

   private void selectInRect() {
      BH var1 = this.floor();
      if (var1 != null) {
         int var2 = Math.min(this.dragFromX, this.dragToX);
         int var3 = Math.max(this.dragFromX, this.dragToX);
         int var4 = Math.min(this.dragFromY, this.dragToY);
         int var5 = Math.max(this.dragFromY, this.dragToY);

         for (int var6 = Math.max(0, var4 - this.mapY); var6 <= Math.min(this.mapH - 1, var5 - this.mapY); var6++) {
            for (int var7 = Math.max(0, var2 - this.mapX); var7 <= Math.min(this.mapW - 1, var3 - this.mapX); var7++) {
               BM var8 = this.roomAtCell(var7, var6, var1);
               if (var8 != null) {
                  this.selected.add(var8.id());
               }
            }
         }
      }
   }

   private void sendStatus(RoomStatus status) {
      ArrayList var2 = new ArrayList<>(this.selected);
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(status.ordinal());
      var3.method_10804(var2.size());

      for (int var5 : var2) {
         var3.method_10804(var5);
      }

      ClientPlayNetworking.send(Ev.SET_ROOM_STATUS, var3);
   }

   private RoomStatus commonSelectedStatus() {
      RoomStatus var1 = null;

      for (int var3 : this.selected) {
         BM var4 = this.layout.room(var3);
         if (var4 != null) {
            if (var1 == null) {
               var1 = var4.status();
            } else if (var1 != var4.status()) {
               return null;
            }
         }
      }

      return var1;
   }

   private void openRename(Integer room) {
      if (this.field_22787 != null) {
         BM var2 = room == null ? null : this.layout.room(room);
         String var3 = room == null ? this.layout.name() : (var2 == null ? "" : var2.name());
         this.field_22787
            .method_1507(
               new gN(
                  this.entityId,
                  this,
                  room == null ? "bonfie.home.map.rename_home" : "bonfie.home.map.menu_rename",
                  "bonfie.home.map.rename_hint",
                  var3,
                  value -> {
                     if (room == null) {
                        this.sendText(Ev.RENAME_HOME, value);
                     } else {
                        this.sendRoomText(room, value);
                     }
                  }
               )
            );
      }
   }

   private void drawMapGrid(class_332 ctx, iV p) {
      int var3 = kN.alpha(p.accent(), 16);

      for (int var4 = this.mapX + 16; var4 < this.mapX + this.mapW; var4 += 16) {
         ctx.method_25294(var4, this.mapY, var4 + 1, this.mapY + this.mapH, var3);
      }

      for (int var5 = this.mapY + 16; var5 < this.mapY + this.mapH; var5 += 16) {
         ctx.method_25294(this.mapX, var5, this.mapX + this.mapW, var5 + 1, var3);
      }
   }

   private void rebuild() {
      this.canvas = new int[0];
      this.roomPixels = new int[0];
      this.roomEdges = new int[0];
      BH var1 = this.floor();
      if (this.layout.isSet() && var1 != null && this.field_22787 != null && this.field_22787.field_1687 != null) {
         int var2 = this.layout.max().method_10263() - this.layout.min().method_10263() + 1;
         int var3 = this.layout.max().method_10260() - this.layout.min().method_10260() + 1;
         this.scale = Math.min((double)this.mapW / var2, (double)this.mapH / var3);
         if (!(this.scale <= 0.0)) {
            this.offsetX = (int)((this.mapW - var2 * this.scale) / 2.0);
            this.offsetY = (int)((this.mapH - var3 * this.scale) / 2.0);
            this.canvas = new int[this.mapW * this.mapH];
            this.roomPixels = new int[this.canvas.length];
            this.roomEdges = new int[this.canvas.length];
            class_2339 var4 = new class_2339();

            for (int var5 = 0; var5 < this.mapH; var5++) {
               int var6 = this.cellZ(var5);
               if (var6 >= this.layout.min().method_10260() && var6 <= this.layout.max().method_10260()) {
                  for (int var7 = 0; var7 < this.mapW; var7++) {
                     int var8 = this.cellX(var7);
                     if (var8 >= this.layout.min().method_10263() && var8 <= this.layout.max().method_10263()) {
                        int var9 = 0;

                        for (int var10 = var1.yMax(); var10 >= var1.yMin() - 1; var10--) {
                           var4.method_10103(var8, var10, var6);
                           class_2680 var11 = this.field_22787.field_1687.method_8320(var4);
                           if (!var11.method_26215()) {
                              var9 = var11.method_26205(this.field_22787.field_1687, var4).field_16011;
                              break;
                           }
                        }

                        this.canvas[var5 * this.mapW + var7] = var9 == 0 ? -15592934 : 0xFF000000 | var9;
                     }
                  }
               }
            }

            this.paintRooms();
         }
      }
   }
}
