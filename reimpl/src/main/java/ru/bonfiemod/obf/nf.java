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
import net.minecraft.class_327;
import org.joml.Quaternionfc;
import ru.bonfiemod.obf.Bh;
import ru.bonfiemod.obf.Bk;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;

final class nf {
   nf() {
   }

   static void strip(class_4588 buffer, Matrix4f matrix, double ax, double az, double bx, double bz, double width, int[] color, int alpha) {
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

   static void vertex(class_4588 buffer, Matrix4f matrix, double x, double z, int[] color, int alpha) {
      buffer.method_22918(matrix, (float)x, 0.0F, (float)z).method_1336(color[0], color[1], color[2], alpha).method_1344();
   }

   static void render(Bk bk, Vector3d vector3d, Bh bh, class_4587 class_45872, class_4597 class_45972) {
        double d;
        double d2;
        double d3;
        int n;
        String[] stringArray;
        int[] nArray;
        if (!dl.detail(bk, dk.GUITAR_COMBOS)) {
            return;
        }
        double d4 = bk.song().notes().beatAt((double)bh.startMs() + bh.elapsedMs()) - bk.song().notes().beatAt(bh.startMs());
        double d5 = Math.pow(Math.max(0.0, 1.0 - d4 % 1.0), 2.0);
        switch (bk.song()) {
            case SOULMATE: {
                int[] nArray2 = new int[3];
                nArray2[0] = 255;
                nArray2[1] = 138;
                nArray = nArray2;
                nArray2[2] = 195;
                break;
            }
            case SOULMATE_HARD: {
                int[] nArray3 = new int[3];
                nArray3[0] = 255;
                nArray3[1] = 100;
                nArray = nArray3;
                nArray3[2] = 65;
                break;
            }
            case RABBIT_HOLE_HARD: {
                int[] nArray4 = new int[3];
                nArray4[0] = 186;
                nArray4[1] = 110;
                nArray = nArray4;
                nArray4[2] = 255;
                break;
            }
            case MY_HEART: {
                int[] nArray5 = new int[3];
                nArray5[0] = 255;
                nArray5[1] = 98;
                nArray = nArray5;
                nArray5[2] = 174;
                break;
            }
            case GENERAL_CONNECTION: {
                int[] nArray6 = new int[3];
                nArray6[0] = 90;
                nArray6[1] = 240;
                nArray = nArray6;
                nArray6[2] = 245;
                break;
            }
            case ELECTRIC_RAVE: {
                int[] nArray7 = new int[3];
                nArray7[0] = 135;
                nArray7[1] = 95;
                nArray = nArray7;
                nArray7[2] = 255;
                break;
            }
            case RAVE_FOR_BONFIE: {
                int[] nArray8 = new int[3];
                nArray8[0] = 110;
                nArray8[1] = 240;
                nArray = nArray8;
                nArray8[2] = 255;
                break;
            }
            case ROXY_WILL_SELF_ESTEEM: {
                int[] nArray9 = new int[3];
                nArray9[0] = 150;
                nArray9[1] = 255;
                nArray = nArray9;
                nArray9[2] = 90;
                break;
            }
            case ROXY_FAVORITO: {
                int[] nArray10 = new int[3];
                nArray10[0] = 255;
                nArray10[1] = 165;
                nArray = nArray10;
                nArray10[2] = 215;
                break;
            }
            case RISING_VOLTAGE: {
                int[] nArray11 = new int[3];
                nArray11[0] = 80;
                nArray11[1] = 175;
                nArray = nArray11;
                nArray11[2] = 255;
                break;
            }
            case RISING_VOLTAGE_HARD: 
            case FURY_STRINGS_HARD: {
                int[] nArray12 = new int[3];
                nArray12[0] = 255;
                nArray12[1] = 125;
                nArray = nArray12;
                nArray12[2] = 45;
                break;
            }
            case FURY_STRINGS: {
                int[] nArray13 = new int[3];
                nArray13[0] = 255;
                nArray13[1] = 65;
                nArray = nArray13;
                nArray13[2] = 90;
                break;
            }
            case SUSTAINED_FURY: {
                int[] nArray14 = new int[3];
                nArray14[0] = 255;
                nArray14[1] = 160;
                nArray = nArray14;
                nArray14[2] = 70;
                break;
            }
            default: {
                int[] nArray15 = new int[3];
                nArray15[0] = 112;
                nArray15[1] = 205;
                nArray = nArray15;
                nArray15[2] = 255;
            }
        }
        int[] nArray16 = nArray;
        float f = (float)Math.min(1.0, bh.elapsedMs() / 180.0);
        int n2 = bh.durationMs();
        f = (float)((double)f * Math.min(1.0, ((double)n2 - bh.elapsedMs()) / 250.0));
        int n3 = Math.min(3, (int)(bh.elapsedMs() * 4.0 / (double)n2));
        switch (bk.song()) {
            case SOULMATE: {
                String[] stringArray2 = new String[4];
                stringArray2[0] = "\u0412\u041c\u0415\u0421\u0422\u0415";
                stringArray2[1] = "\u0428\u0410\u0413";
                stringArray2[2] = "\u0412\u0417\u041b\u0401\u0422";
                stringArray = stringArray2;
                stringArray2[3] = "\u0420\u0415\u0412\u0415\u0420\u0410\u041d\u0421";
                break;
            }
            case SOULMATE_HARD: {
                String[] stringArray3 = new String[4];
                stringArray3[0] = "\u0420\u0410\u0417\u0413\u041e\u041d";
                stringArray3[1] = "\u0420\u0418\u0424\u0424";
                stringArray3[2] = "\u0412\u0417\u041b\u0401\u0422";
                stringArray = stringArray3;
                stringArray3[3] = "\u0423\u0414\u0410\u0420";
                break;
            }
            case RABBIT_HOLE_HARD: {
                String[] stringArray4 = new String[4];
                stringArray4[0] = "\u0420\u042b\u0412\u041e\u041a";
                stringArray4[1] = "\u0412\u0418\u0425\u0420\u042c";
                stringArray4[2] = "\u041f\u0420\u042b\u0416\u041e\u041a";
                stringArray = stringArray4;
                stringArray4[3] = "\u0424\u0418\u041d\u0410\u041b";
                break;
            }
            case MY_HEART: {
                String[] stringArray5 = new String[4];
                stringArray5[0] = "\u041f\u0423\u041b\u042c\u0421";
                stringArray5[1] = "\u0420\u0410\u0421\u041a\u0420\u042b\u0422\u0418\u0415";
                stringArray5[2] = "\u0412\u0421\u041f\u041b\u0415\u0421\u041a";
                stringArray = stringArray5;
                stringArray5[3] = "\u041f\u041e\u041a\u041b\u041e\u041d";
                break;
            }
            case GENERAL_CONNECTION: {
                String[] stringArray6 = new String[4];
                stringArray6[0] = "\u0421\u0418\u0413\u041d\u0410\u041b";
                stringArray6[1] = "\u041e\u0422\u0412\u0415\u0422";
                stringArray6[2] = "\u0412\u041c\u0415\u0421\u0422\u0415";
                stringArray = stringArray6;
                stringArray6[3] = "\u0410\u041a\u041a\u041e\u0420\u0414";
                break;
            }
            case ELECTRIC_RAVE: {
                String[] stringArray7 = new String[4];
                stringArray7[0] = "\u041b\u0410\u0417\u0415\u0420";
                stringArray7[1] = "\u0428\u0410\u0424\u0424\u041b";
                stringArray7[2] = "\u0414\u0420\u041e\u041f";
                stringArray = stringArray7;
                stringArray7[3] = "\u0424\u0418\u041d\u0410\u041b";
                break;
            }
            case RAVE_FOR_BONFIE: {
                String[] stringArray8 = new String[4];
                stringArray8[0] = "\u0420\u0410\u0417\u0413\u041e\u041d";
                stringArray8[1] = "\u0421\u0418\u041d\u041a\u041e\u041f\u0410";
                stringArray8[2] = "\u0420\u0418\u0424\u0424";
                stringArray = stringArray8;
                stringArray8[3] = "\u0420\u0415\u0419\u0412";
                break;
            }
            case ROXY_WILL_SELF_ESTEEM: {
                String[] stringArray9 = new String[4];
                stringArray9[0] = "\u0414\u0420\u0410\u0419\u0412";
                stringArray9[1] = "\u041e\u0422\u0412\u0415\u0422";
                stringArray9[2] = "\u0410\u041a\u0426\u0415\u041d\u0422";
                stringArray = stringArray9;
                stringArray9[3] = "\u041f\u041e\u0411\u0415\u0414\u0410";
                break;
            }
            case ROXY_FAVORITO: {
                String[] stringArray10 = new String[4];
                stringArray10[0] = "\u041b\u0423\u0427";
                stringArray10[1] = "\u0428\u0410\u0413";
                stringArray10[2] = "\u0410\u041a\u041a\u041e\u0420\u0414";
                stringArray = stringArray10;
                stringArray10[3] = "\u0411\u0418\u0421";
                break;
            }
            case RISING_VOLTAGE: 
            case RISING_VOLTAGE_HARD: {
                String[] stringArray11 = new String[4];
                stringArray11[0] = "\u0417\u0410\u0420\u042f\u0414";
                stringArray11[1] = "\u0414\u0423\u0413\u0410";
                stringArray11[2] = "\u041c\u041e\u041b\u041d\u0418\u042f";
                stringArray = stringArray11;
                stringArray11[3] = "\u0423\u0414\u0410\u0420";
                break;
            }
            case FURY_STRINGS_HARD: 
            case FURY_STRINGS: {
                String[] stringArray12 = new String[4];
                stringArray12[0] = "\u0410\u0422\u0410\u041a\u0410";
                stringArray12[1] = "\u0428\u0420\u0415\u0414";
                stringArray12[2] = "\u0420\u0418\u0424\u0424";
                stringArray = stringArray12;
                stringArray12[3] = "\u0424\u0418\u041d\u0410\u041b";
                break;
            }
            case SUSTAINED_FURY: 
            case SUSTAINED_NOTES: {
                String[] stringArray13 = new String[4];
                stringArray13[0] = "\u0412\u041e\u041b\u041d\u0410";
                stringArray13[1] = "\u041b\u0415\u0413\u0410\u0422\u041e";
                stringArray13[2] = "\u041f\u0418\u041a";
                stringArray = stringArray13;
                stringArray13[3] = "\u042d\u0425\u041e";
                break;
            }
            default: {
                String[] stringArray14 = new String[4];
                stringArray14[0] = "\u041e\u0411\u0415\u0429\u0410\u041d\u0418\u0415";
                stringArray14[1] = "\u042d\u0425\u041e";
                stringArray14[2] = "\u0427\u0423\u0412\u0421\u0422\u0412\u041e";
                stringArray = stringArray14;
                stringArray14[3] = "\u0420\u042f\u0414\u041e\u041c";
            }
        }
        String[] stringArray15 = stringArray;
        class_45872.method_22903();
        class_45872.method_22904(vector3d.x - bk.method_23317(), 0.035, vector3d.z - bk.method_23321());
        class_4588 class_45882 = class_45972.getBuffer(class_1921.method_23593());
        Matrix4f matrix4f = class_45872.method_23760().method_23761();
        double d6 = 0.48 + 0.32 * (1.0 - d5);
        for (n = 0; n < 48; ++n) {
            if (n % 12 > 8) continue;
            d3 = (double)n * Math.PI / 24.0 + d4 * 0.45;
            d2 = (double)(n + 1) * Math.PI / 24.0 + d4 * 0.45;
            d = d6;
            double d7 = d6;
            if (bk.song() == GuitarSong.RABBIT_HOLE_HARD) {
                d += 0.12 * Math.sin(d3 * 3.0);
                d7 += 0.12 * Math.sin(d2 * 3.0);
            }
            if (bk.song() == GuitarSong.SOULMATE_HARD) {
                d += (double)(n % 2) * 0.08;
                d7 += (double)((n + 1) % 2) * 0.08;
            }
            nf.strip(class_45882, matrix4f, Math.cos(d3) * d, Math.sin(d3) * d, Math.cos(d2) * d7, Math.sin(d2) * d7, 0.032 + 0.026 * d5, nArray16, (int)((80.0 + 110.0 * d5) * (double)f));
        }
        for (n = 0; n < 6; ++n) {
            d3 = (double)n * Math.PI / 3.0 + (double)n3 * 0.4;
            d2 = 0.8;
            d = 0.8 + 0.4 * d5;
            nf.strip(class_45882, matrix4f, Math.cos(d3) * d2, Math.sin(d3) * d2, Math.cos(d3) * d, Math.sin(d3) * d, 0.026, nArray16, (int)(150.0 * d5 * (double)f));
        }
        class_45872.method_22909();
        class_310 class_3102 = class_310.method_1551();
        Vector3f vector3f = new Vector3f(1.0f, 0.0f, 0.0f).rotate((Quaternionfc)class_3102.field_1773.method_19418().method_23767());
        class_45872.method_22903();
        class_45872.method_22904(vector3d.x - bk.method_23317() + (double)vector3f.x * 1.25, 1.85 + 0.09 * d5, vector3d.z - bk.method_23321() + (double)vector3f.z * 1.25);
        class_45872.method_22907(class_3102.field_1773.method_19418().method_23767());
        float f2 = 0.023f + 0.003f * (float)d5;
        class_45872.method_22905(-f2, -f2, f2);
        String callSite = (((int)(n3 + 1)) + "/4  " + (stringArray15[n3]));
        int n4 = (int)(230.0f * f) << 24 | nArray16[0] << 16 | nArray16[1] << 8 | nArray16[2];
        if (n4 >>> 24 > 4) {
            class_3102.field_1772.method_27521((String)((Object)callSite), (float)(-class_3102.field_1772.method_1727((String)((Object)callSite))) / 2.0f, 0.0f, n4, true, class_45872.method_23760().method_23761(), class_45972, class_327.class_6415.field_33993, 0, 0xF000F0);
        }
        class_45872.method_22909();
    }
}
