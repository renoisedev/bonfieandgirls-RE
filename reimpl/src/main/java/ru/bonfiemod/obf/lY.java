package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2540;

public class lY {
   public final int entityId;
   public final byte stage;
   public final HH script;
   public final String ownerName;
   public final byte choice;
   public final List<lX> recalls;
   public lY(int entityId, byte stage, HH script, String ownerName, byte choice, List<lX> recalls) { this.entityId = entityId; this.stage = stage; this.script = script; this.ownerName = ownerName; this.choice = choice; this.recalls = recalls; }
   public int entityId() { return this.entityId; }
   public byte stage() { return this.stage; }
   public HH script() { return this.script; }
   public String ownerName() { return this.ownerName; }
   public byte choice() { return this.choice; }
   public List<lX> recalls() { return this.recalls; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lY)) return false; lY o = (lY) other; return entityId == o.entityId && stage == o.stage && java.util.Objects.equals(script, o.script) && java.util.Objects.equals(ownerName, o.ownerName) && choice == o.choice && java.util.Objects.equals(recalls, o.recalls); }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, stage, script, ownerName, choice, recalls); }
   @Override public String toString() { return "lY[" + "entityId=" + entityId + ", " + "stage=" + stage + ", " + "script=" + script + ", " + "ownerName=" + ownerName + ", " + "choice=" + choice + ", " + "recalls=" + recalls + "]"; }

   public static lY read(class_2540 buf) {
      int var1 = buf.readInt();
      byte var2 = buf.readByte();
      HH var3 = new HH(buf.method_10800(32), buf.method_10816(), buf.method_10816(), 0, buf.readBoolean());
      String var4 = buf.method_10800(48);
      byte var5 = buf.readByte();
      int var6 = buf.method_10816();
      ArrayList<lX> var7 = new ArrayList(var6);

      for (int var8 = 0; var8 < var6; var8++) {
         var7.add(new lX(buf.method_10800(32), buf.method_10816()));
      }

      return new lY(var1, var2, var3, var4, var5, List.copyOf(var7));
   }
}
