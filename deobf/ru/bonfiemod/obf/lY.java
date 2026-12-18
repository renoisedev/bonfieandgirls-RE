package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2540;

public record lY(int entityId, byte stage, HH script, String ownerName, byte choice, List<lX> recalls) {
   public static lY read(class_2540 buf) {
      int var1 = buf.readInt();
      byte var2 = buf.readByte();
      HH var3 = new HH(buf.method_10800(32), buf.method_10816(), buf.method_10816(), 0, buf.readBoolean());
      String var4 = buf.method_10800(48);
      byte var5 = buf.readByte();
      int var6 = buf.method_10816();
      ArrayList var7 = new ArrayList(var6);

      for (int var8 = 0; var8 < var6; var8++) {
         var7.add(new lX(buf.method_10800(32), buf.method_10816()));
      }

      return new lY(var1, var2, var3, var4, var5, List.copyOf(var7));
   }
}
