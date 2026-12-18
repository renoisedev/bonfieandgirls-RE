package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_2540;
import net.minecraft.class_3532;
import net.minecraft.class_7923;
import net.minecraft.class_2394.class_2395;

public final class EZ implements class_2394 {
   public static final int ARC = 0;
   private final int style;
   private final float blue;
   private final float green;
   private final float red;
   private final boolean spark;
   public static final int SMOKE = 4;
   public static final int MOTE = 1;
   public static final int BUBBLE = 3;
   public static final class_2395<EZ> WISP_FACTORY = new EY(false);
   public static final int STEAM = 2;
   public static final class_2395<EZ> SPARK_FACTORY = new EY(true);

   public void method_10294(class_2540 buf) {
      buf.writeFloat(this.red);
      buf.writeFloat(this.green);
      buf.writeFloat(this.blue);
      buf.writeByte(this.style);
   }

   public float red() {
      return this.red;
   }

   public EZ(float red, float green, float blue, int style) {
      this(stylex == 0 || stylex == 1, redx, greenx, bluex, stylex);
   }

   public float green() {
      return this.green;
   }

   private EZ(boolean spark, float red, float green, float blue, int style) {
      this.spark = sparkx;
      this.red = class_3532.method_15363(redx, 0.0F, 1.0F);
      this.green = class_3532.method_15363(greenx, 0.0F, 1.0F);
      this.blue = class_3532.method_15363(bluex, 0.0F, 1.0F);
      this.style = stylex;
   }

   public int style() {
      return this.style;
   }

   public class_2396<?> method_10295() {
      return this.spark ? EW.FACTORY_SPARK : EW.FACTORY_WISP;
   }

   public float blue() {
      return this.blue;
   }

   public String method_10293() {
      return String.format(
         Locale.ROOT, "%s %.2f %.2f %.2f %d", class_7923.field_41180.method_10221(this.method_10295()), this.red, this.green, this.blue, this.style
      );
   }
}
