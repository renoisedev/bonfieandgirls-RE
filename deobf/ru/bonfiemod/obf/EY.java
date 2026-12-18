package ru.bonfiemod.obf;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_2396;
import net.minecraft.class_2540;
import net.minecraft.class_2394.class_2395;

final class EY implements class_2395<EZ> {
   private final boolean spark;

   private EY(boolean spark) {
      this.spark = sparkx;
   }

   public EZ read(class_2396<EZ> type, StringReader reader) throws CommandSyntaxException {
      reader.expect(' ');
      float var3 = reader.readFloat();
      reader.expect(' ');
      float var4 = reader.readFloat();
      reader.expect(' ');
      float var5 = reader.readFloat();
      reader.expect(' ');
      int var6 = reader.readInt();
      return new EZ(this.spark, var3, var4, var5, var6);
   }

   public EZ read(class_2396<EZ> type, class_2540 buf) {
      return new EZ(this.spark, buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readByte());
   }
}
