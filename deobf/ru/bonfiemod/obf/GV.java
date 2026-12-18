package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_2540;

public record GV(
   int girlId,
   int playerId,
   byte phase,
   long started,
   long nonce,
   class_243 origin,
   class_243 playerAt,
   float yaw,
   String selected,
   boolean introRig,
   GT lapAnchor
) {
   public static GV read(class_2540 buffer) {
      return new GV(
         buffer.readInt(),
         buffer.readInt(),
         buffer.readByte(),
         buffer.readLong(),
         buffer.readLong(),
         new class_243(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()),
         new class_243(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()),
         buffer.readFloat(),
         buffer.method_10800(24),
         buffer.readBoolean(),
         buffer.readBoolean()
            ? new GT(
               buffer.readLong(),
               buffer.readInt(),
               buffer.readByte(),
               new class_243(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()),
               buffer.readFloat()
            )
            : null
      );
   }

   public void write(class_2540 buffer) {
      buffer.writeInt(this.girlId);
      buffer.writeInt(this.playerId);
      buffer.writeByte(this.phase);
      buffer.writeLong(this.started);
      buffer.writeLong(this.nonce);
      buffer.writeDouble(this.origin.field_1352);
      buffer.writeDouble(this.origin.field_1351);
      buffer.writeDouble(this.origin.field_1350);
      buffer.writeDouble(this.playerAt.field_1352);
      buffer.writeDouble(this.playerAt.field_1351);
      buffer.writeDouble(this.playerAt.field_1350);
      buffer.writeFloat(this.yaw);
      buffer.method_10788(this.selected, 24);
      buffer.writeBoolean(this.introRig);
      buffer.writeBoolean(this.lapAnchor != null);
      if (this.lapAnchor != null) {
         buffer.writeLong(this.lapAnchor.nonce);
         buffer.writeInt(this.lapAnchor.started);
         buffer.writeByte(this.lapAnchor.kind);
         buffer.writeDouble(this.lapAnchor.origin.field_1352);
         buffer.writeDouble(this.lapAnchor.origin.field_1351);
         buffer.writeDouble(this.lapAnchor.origin.field_1350);
         buffer.writeFloat(this.lapAnchor.yaw);
      }
   }
}
