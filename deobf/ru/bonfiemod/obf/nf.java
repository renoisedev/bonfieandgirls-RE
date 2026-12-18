package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import ru.bonfiemod.guitar.GuitarSong;

final class nf {
   private nf() {
   }

   private static void strip(class_4588 buffer, Matrix4f matrix, double ax, double az, double bx, double bz, double width, int[] color, int alpha) {
      double var14 = Math.hypot(bx - ax, bz - az);
      if (!(var14 < 1.0E-5) && alpha > 0) {
         double var16 = -(bz - az) / var14 * width;
         double var18 = (bx - ax) / var14 * width;
         vertex(buffer, matrix, ax + var16, az + var18, color, alpha);
         vertex(buffer, matrix, bx + var16, bz + var18, color, alpha);
         vertex(buffer, matrix, bx - var16, bz - var18, color, alpha);
         vertex(buffer, matrix, ax - var16, az - var18, color, alpha);
      }
   }

   private static void vertex(class_4588 buffer, Matrix4f matrix, double x, double z, int[] color, int alpha) {
      buffer.method_22918(matrix, (float)x, 0.0F, (float)z).method_1336(color[0], color[1], color[2], alpha).method_1344();
   }

   static void render(Bk scene, Vector3d anchor, Bh combo, class_4587 matrices, class_4597 vertices) {
      if (dl.detail(scene, dk.GUITAR_COMBOS)) {
         double var5 = scene.song().notes().beatAt(combo.startMs() + combo.elapsedMs()) - scene.song().notes().beatAt(combo.startMs());
         double var7 = Math.pow(Math.max(0.0, 1.0 - var5 % 1.0), 2.0);

         int[] var9 = switch (scene.song()) {
            case SOULMATE -> new int[]{255, 138, 195};
            case SOULMATE_HARD -> new int[]{255, 100, 65};
            case RABBIT_HOLE_HARD -> new int[]{186, 110, 255};
            case MY_HEART -> new int[]{255, 98, 174};
            case GENERAL_CONNECTION -> new int[]{90, 240, 245};
            case ELECTRIC_RAVE -> new int[]{135, 95, 255};
            case RAVE_FOR_BONFIE -> new int[]{110, 240, 255};
            case ROXY_WILL_SELF_ESTEEM -> new int[]{150, 255, 90};
            case ROXY_FAVORITO -> new int[]{255, 165, 215};
            case RISING_VOLTAGE -> new int[]{80, 175, 255};
            case RISING_VOLTAGE_HARD, FURY_STRINGS_HARD -> new int[]{255, 125, 45};
            case FURY_STRINGS -> new int[]{255, 65, 90};
            case SUSTAINED_FURY -> new int[]{255, 160, 70};
            default -> new int[]{112, 205, 255};
         };
         float var10 = (float)Math.min(1.0, combo.elapsedMs() / 180.0);
         int var11 = combo.durationMs();
         var10 = (float)(var10 * Math.min(1.0, (var11 - combo.elapsedMs()) / 250.0));
         int var12 = Math.min(3, (int)(combo.elapsedMs() * 4.0 / var11));

         String[] var13 = switch (scene.song()) {
            case SOULMATE -> new String[]{"ВМЕСТЕ", "ШАГ", "ВЗЛЁТ", "РЕВЕРАНС"};
            case SOULMATE_HARD -> new String[]{"РАЗГОН", "РИФФ", "ВЗЛЁТ", "УДАР"};
            case RABBIT_HOLE_HARD -> new String[]{"РЫВОК", "ВИХРЬ", "ПРЫЖОК", "ФИНАЛ"};
            case MY_HEART -> new String[]{"ПУЛЬС", "РАСКРЫТИЕ", "ВСПЛЕСК", "ПОКЛОН"};
            case GENERAL_CONNECTION -> new String[]{"СИГНАЛ", "ОТВЕТ", "ВМЕСТЕ", "АККОРД"};
            case ELECTRIC_RAVE -> new String[]{"ЛАЗЕР", "ШАФФЛ", "ДРОП", "ФИНАЛ"};
            case RAVE_FOR_BONFIE -> new String[]{"РАЗГОН", "СИНКОПА", "РИФФ", "РЕЙВ"};
            case ROXY_WILL_SELF_ESTEEM -> new String[]{"ДРАЙВ", "ОТВЕТ", "АКЦЕНТ", "ПОБЕДА"};
            case ROXY_FAVORITO -> new String[]{"ЛУЧ", "ШАГ", "АККОРД", "БИС"};
            case RISING_VOLTAGE, RISING_VOLTAGE_HARD -> new String[]{"ЗАРЯД", "ДУГА", "МОЛНИЯ", "УДАР"};
            case FURY_STRINGS_HARD, FURY_STRINGS -> new String[]{"АТАКА", "ШРЕД", "РИФФ", "ФИНАЛ"};
            case SUSTAINED_FURY, SUSTAINED_NOTES -> new String[]{"ВОЛНА", "ЛЕГАТО", "ПИК", "ЭХО"};
            default -> new String[]{"ОБЕЩАНИЕ", "ЭХО", "ЧУВСТВО", "РЯДОМ"};
         };
         matrices.method_22903();
         matrices.method_22904(anchor.x - scene.method_23317(), 0.035, anchor.z - scene.method_23321());
         class_4588 var14 = vertices.getBuffer(class_1921.method_23593());
         Matrix4f var15 = matrices.method_23760().method_23761();
         double var16 = 0.48 + 0.32 * (1.0 - var7);

         for (int var18 = 0; var18 < 48; var18++) {
            if (var18 % 12 <= 8) {
               double var19 = var18 * Math.PI / 24.0 + var5 * 0.45;
               double var21 = (var18 + 1) * Math.PI / 24.0 + var5 * 0.45;
               double var23 = var16;
               double var25 = var16;
               if (scene.song() == GuitarSong.RABBIT_HOLE_HARD) {
                  var23 = var16 + 0.12 * Math.sin(var19 * 3.0);
                  var25 = var16 + 0.12 * Math.sin(var21 * 3.0);
               }

               if (scene.song() == GuitarSong.SOULMATE_HARD) {
                  var23 += var18 % 2 * 0.08;
                  var25 += (var18 + 1) % 2 * 0.08;
               }

               strip(
                  var14,
                  var15,
                  Math.cos(var19) * var23,
                  Math.sin(var19) * var23,
                  Math.cos(var21) * var25,
                  Math.sin(var21) * var25,
                  0.032 + 0.026 * var7,
                  var9,
                  (int)((80.0 + 110.0 * var7) * var10)
               );
            }
         }

         for (int var28 = 0; var28 < 6; var28++) {
            double var30 = var28 * Math.PI / 3.0 + var12 * 0.4;
            double var32 = 0.8;
            double var34 = 0.8 + 0.4 * var7;
            strip(
               var14,
               var15,
               Math.cos(var30) * var32,
               Math.sin(var30) * var32,
               Math.cos(var30) * var34,
               Math.sin(var30) * var34,
               0.026,
               var9,
               (int)(150.0 * var7 * var10)
            );
         }

         matrices.method_22909();
         class_310 var29 = class_310.method_1551();
         Vector3f var31 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var29.field_1773.method_19418().method_23767());
         matrices.method_22903();
         matrices.method_22904(anchor.x - scene.method_23317() + var31.x * 1.25, 1.85 + 0.09 * var7, anchor.z - scene.method_23321() + var31.z * 1.25);
         matrices.method_22907(var29.field_1773.method_19418().method_23767());
         float var20 = 0.023F + 0.003F * (float)var7;
         matrices.method_22905(-var20, -var20, var20);
         String var33 = var12 + 1 + var13[var12];
         int var22 = (int)(230.0F * var10) << 24 | var9[0] << 16 | var9[1] << 8 | var9[2];
         if (var22 >>> 24 > 4) {
            var29.field_1772
               .method_27521(
                  var33,
                  -var29.field_1772.method_1727(var33) / 2.0F,
                  0.0F,
                  var22,
                  true,
                  matrices.method_23760().method_23761(),
                  vertices,
                  class_6415.field_33993,
                  0,
                  15728880
               );
         }

         matrices.method_22909();
      }
   }
}
