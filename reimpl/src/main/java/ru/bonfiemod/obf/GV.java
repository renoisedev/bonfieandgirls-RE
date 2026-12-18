package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_2540;

public class GV {
   public final int girlId;
   public final int playerId;
   public final byte phase;
   public final long started;
   public final long nonce;
   public final class_243 origin;
   public final class_243 playerAt;
   public final float yaw;
   public final String selected;
   public final boolean introRig;
   public final GT lapAnchor;
   public GV(int girlId, int playerId, byte phase, long started, long nonce, class_243 origin, class_243 playerAt, float yaw, String selected, boolean introRig, GT lapAnchor) { this.girlId = girlId; this.playerId = playerId; this.phase = phase; this.started = started; this.nonce = nonce; this.origin = origin; this.playerAt = playerAt; this.yaw = yaw; this.selected = selected; this.introRig = introRig; this.lapAnchor = lapAnchor; }
   public int girlId() { return this.girlId; }
   public int playerId() { return this.playerId; }
   public byte phase() { return this.phase; }
   public long started() { return this.started; }
   public long nonce() { return this.nonce; }
   public class_243 origin() { return this.origin; }
   public class_243 playerAt() { return this.playerAt; }
   public float yaw() { return this.yaw; }
   public String selected() { return this.selected; }
   public boolean introRig() { return this.introRig; }
   public GT lapAnchor() { return this.lapAnchor; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GV)) return false; GV o = (GV) other; return girlId == o.girlId && playerId == o.playerId && phase == o.phase && started == o.started && nonce == o.nonce && java.util.Objects.equals(origin, o.origin) && java.util.Objects.equals(playerAt, o.playerAt) && yaw == o.yaw && java.util.Objects.equals(selected, o.selected) && introRig == o.introRig && java.util.Objects.equals(lapAnchor, o.lapAnchor); }
   @Override public int hashCode() { return java.util.Objects.hash(girlId, playerId, phase, started, nonce, origin, playerAt, yaw, selected, introRig, lapAnchor); }
   @Override public String toString() { return "GV[" + "girlId=" + girlId + ", " + "playerId=" + playerId + ", " + "phase=" + phase + ", " + "started=" + started + ", " + "nonce=" + nonce + ", " + "origin=" + origin + ", " + "playerAt=" + playerAt + ", " + "yaw=" + yaw + ", " + "selected=" + selected + ", " + "introRig=" + introRig + ", " + "lapAnchor=" + lapAnchor + "]"; }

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
