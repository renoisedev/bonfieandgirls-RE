package ru.bonfiemod.obf;

import net.minecraft.class_332;
import ru.bonfiemod.entity.companion.CompanionVariant;

final class lA {
   private static final lz MAKIMA = new lz(-3908795, -8307664, -4644, -15133931, -1717334, -9553872, -13550774, ly.CIRCUIT);
   private static final lz GOLDIE = new lz(-10400, -7706096, -1, -16185338, -1716085, -11057377, -15254447, ly.DIAMOND);
   private static final lz MIKO = new lz(-877910, -6286316, -3852, -15202288, -470822, -10481632, -15058400, ly.BLOOM);
   private static final lz SAMMY = new lz(-1460388, -8764115, -4400, -15462381, -1455712, -11062484, -12765617, ly.TICKET);
   private static final lz SIERA = new lz(-9416536, -11979922, -462081, -15725544, -2638603, -13097393, -13620919, ly.DIAMOND);
   private static final lz SKELLIGA = new lz(-11088951, -14129555, -1903119, -16312292, -3484227, -14334133, -15516346, ly.PULSE);
   private static final lz MARIE = new lz(-4832961, -10985107, -920587, -15855339, -3551791, -11511455, -14858146, ly.CIRCUIT);
   private static final lz CHIKU = new lz(-674241, -6592745, -4680, -14871545, -862313, -7643870, -14134423, ly.BLOOM);
   private static final lz TSIRA = new lz(-9715894, -13669830, -984852, -16314616, -4398419, -15123937, -14401218, ly.LEAF);
   private static final lz RENAMON = new lz(-472984, -8894328, -2856, -15594986, -1519456, -10995608, -14664624, ly.STAR);
   private static final lz RORRE = new lz(-6563851, -9810000, -656386, -15791334, -2953734, -12965024, -13223583, ly.GEM);
   private static final lz NYX = new lz(-3371829, -9088908, -594699, -15724779, -1849375, -11913905, -13623239, ly.SHARD);
   private static final lz NILE = new lz(-867792, -10859910, -2856, -15857130, -1517400, -12965296, -15177608, ly.GEM);
   private static final lz BALLORA = new lz(-7359233, -12628066, -1117441, -16052708, -3681281, -14406054, -14800304, ly.STAR);
   private static final lz ELIZA = new lz(-1556145, -7463380, -201491, -15399930, -742993, -11661288, -12506566, ly.TICKET);
   private static final lz MALO = new lz(-493560, -7716348, -6452, -16119286, -2051952, -11915232, -14930888, ly.CIRCUIT);
   private static final lz CELESTIA = new lz(-3974158, -9818474, -528897, -15922926, -2508560, -13952453, -14937040, ly.GEM);
   private static final lz BONFIE = new lz(-1548902, -8309666, -11544, -15332580, -1588267, -9355936, -14399645, ly.HEART);
   private static final lz FFOXY = new lz(-36952, -6410398, -3850, -15594992, -871220, -11920334, -14280144, ly.HEART);
   private static final lz LOLBIT = new lz(-30166, -7454962, -3612, -15725550, -998246, -11916776, -14800336, ly.CIRCUIT);
   private static final lz FLUTTERSHY = new lz(-546608, -4885606, -67846, -15003369, -272407, -10272940, -11778981, ly.BLOOM);
   private static final lz POPPI = new lz(-1620135, -7259319, -5407, -15658470, -1129788, -11590088, -14206902, ly.PULSE);
   private static final lz FRENNI = new lz(-2519509, -8826849, -9048, -15200505, -2245760, -9877720, -14071718, ly.STAR);
   private static final lz TANGLE = new lz(-894296, -7722402, -2822, -15397869, -604450, -11656896, -14016978, ly.ROPE);
   private static final lz FFREDDY = new lz(-796169, -5223782, -2821, -15463145, -997142, -11916728, -13753280, ly.TICKET);
   private static final lz ANKHA = new lz(-868018, -13739352, -132883, -16380647, -400465, -15126180, -14402465, ly.SHARD);
   private static final lz RUBIE = new lz(-1547730, -7596240, -11851, -15202549, -1854821, -9032136, -14336171, ly.SHARD);
   private static final lz ROXY = new lz(-4415003, -10878818, -594177, -15726568, -2570000, -12971936, -15058400, ly.DIAMOND);
   private static final lz KABOOM = new lz(-6564003, -947385, -984616, -15656690, -2692689, -12625361, -14400465, ly.STAR);
   private static final lz LUCIA = new lz(-7356593, -11701974, -1642307, -15919863, -2697306, -11377349, -14463143, ly.LEAF);
   private static final lz FEXA = new lz(-2079429, -8641242, -16216, -15267574, -3564936, -10340305, -15384745, ly.ROPE);
   private static final lz ELORA = new lz(-2564638, -8426099, -1, -15724266, -2040603, -9608587, -14071463, ly.GEM);
   private static final lz ARI = new lz(-11042929, -13347997, -985094, -15986408, -4859419, -14270643, -14795950, ly.STAR);
   private static final lz FEMMI = new lz(-4613270, -8822462, -2849, -15198961, -2044763, -10268361, -13350069, ly.LEAF);
   private static final lz VILMA = new lz(-7363750, -11906512, -789010, -16053241, -3353164, -14144230, -13878725, ly.PULSE);
   private static final lz ENNI = new lz(-5199672, -11778970, -526599, -16053745, -2369562, -14080712, -13814197, ly.CIRCUIT);

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void drawPattern(class_332 ctx, int x, int y, int w, int h, lz s, int drift) {
      int var7 = alpha(s.primary(), 24);
      switch (s.motif()) {
         case ROPE:
            for (int var14 = y + 8; var14 < y + h; var14 += 18) {
               ctx.method_25294(x, var14, x + w, var14 + 1, var7);

               for (int var16 = x + drift % 12; var16 < x + w; var16 += 12) {
                  ctx.method_25294(var16, var14 - 1, var16 + 2, var14 + 2, alpha(s.secondary(), 48));
               }
            }
            break;
         case STAR:
         case GEM:
         default:
            for (int var13 = y + 8; var13 < y + h; var13 += 20) {
               int var15 = x + (var13 / 20 & 1) * 13 - drift;

               for (int var10 = var15; var10 < x + w; var10 += 26) {
                  drawMotif(ctx, var10, var13, 5, var7, s.motif());
               }
            }
            break;
         case CIRCUIT:
            for (int var12 = x + 8; var12 < x + w; var12 += 22) {
               ctx.method_25294(var12, y, var12 + 1, y + h, var7);
               int var9 = y + (var12 + drift * 2) % Math.max(8, h - 4);
               ctx.method_25294(var12 - 1, var9, var12 + 3, var9 + 3, alpha(s.primary(), 56));
            }
            break;
         case DIAMOND:
            for (int var8 = y + drift % 8; var8 < y + h; var8 += 8) {
               ctx.method_25294(x, var8, x + w, var8 + 1, var7);
            }

            for (int var11 = x + 12; var11 < x + w; var11 += 28) {
               drawMotif(ctx, var11, y + 8 + var11 % 26, 5, alpha(s.primary(), 40), ly.DIAMOND);
            }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static lz forEntity(int entityId) {
      CompanionVariant var1 = iX.companionVariant(entityId);
      if (var1 == null) {
         return BONFIE;
      } else {
         return switch (var1) {
            case CHIKU -> CHIKU;
            case FEXA -> FEXA;
            case FRENNI -> FRENNI;
            case MARIE -> MARIE;
            case ELORA -> ELORA;
            case LUCIA -> LUCIA;
            case RUBIE -> RUBIE;
            case GOLDIE -> GOLDIE;
            case MALO -> MALO;
            case RENAMON -> RENAMON;
            case ROXY -> ROXY;
            case MIKO -> MIKO;
            case NILE -> NILE;
            case SAMMY -> SAMMY;
            case POPPI -> POPPI;
            case CELESTIA -> CELESTIA;
            case NYX -> NYX;
            case SKELLIGA -> SKELLIGA;
            case KABOOM -> KABOOM;
            case BALLORA -> BALLORA;
            case FFREDDY -> FFREDDY;
            case FFOXY -> FFOXY;
            case LOLBIT -> LOLBIT;
            case ANKHA -> ANKHA;
            case VILMA -> VILMA;
            case ELIZA -> ELIZA;
            case ENNI -> ENNI;
            case FLUTTERSHY -> FLUTTERSHY;
            case RORRE -> RORRE;
            case TSIRA -> TSIRA;
            case ARI -> ARI;
            case SIERA -> SIERA;
            case FEMMI -> FEMMI;
            case MAKIMA -> MAKIMA;
            case TANGLE -> TANGLE;
         };
      }
   }

   static void border(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }

   private lA() {
   }

   static int mix(int a, int b, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int var3 = Math.round((a >> 16 & 0xFF) * (1.0F - t) + (b >> 16 & 0xFF) * t);
      int var4 = Math.round((a >> 8 & 0xFF) * (1.0F - t) + (b >> 8 & 0xFF) * t);
      int var5 = Math.round((a & 0xFF) * (1.0F - t) + (b & 0xFF) * t);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   static void drawChatPanel(class_332 ctx, int x, int y, int w, int h, lz s) {
      ctx.method_25296(x, y, x + w, y + h, alpha(s.deep(), 200), alpha(mix(s.deep(), s.secondary(), 0.2F), 216));
      ctx.method_25294(x, y, x + 2, y + h, alpha(s.primary(), 192));
      ctx.method_25294(x + 4, y + 3, x + w - 4, y + 4, alpha(s.secondary(), 120));
      border(ctx, x, y, w, h, alpha(s.secondary(), 128));
      drawMotif(ctx, x + w - 12, y + 5, 7, alpha(s.primary(), 176), s.motif());
   }

   static void drawPortraitFrame(class_332 ctx, int x, int y, int w, int h, lz s) {
      ctx.method_25296(x, y, x + w, y + h, alpha(s.deep(), 232), alpha(mix(s.deep(), s.secondary(), 0.3F), 216));
      border(ctx, x, y, w, h, alpha(s.secondary(), 208));
      ctx.method_25294(x + 1, y + 1, x + w - 1, y + 3, alpha(s.primary(), 160));
      drawMotif(ctx, x + 6, y + h / 2 - 4, 8, s.primary(), s.motif());
      drawMotif(ctx, x + w - 14, y + h / 2 - 4, 8, s.primary(), s.motif());
   }

   static void drawCard(class_332 ctx, int x, int y, int w, int h, lz s, boolean hover, boolean selected) {
      int var8 = selected ? mix(s.secondary(), s.primary(), 0.55F) : (hover ? mix(s.deep(), s.primary(), 0.38F) : mix(s.deep(), s.secondary(), 0.18F));
      int var9 = selected ? mix(s.deep(), s.primary(), 0.35F) : (hover ? mix(s.deep(), s.secondary(), 0.42F) : s.deep());
      ctx.method_25294(x - 1, y - 1, x + w + 1, y + h + 1, alpha(!selected && !hover ? s.secondary() : s.primary(), selected ? 232 : 156));
      ctx.method_25296(x, y, x + w, y + h, alpha(var8, 232), alpha(var9, 244));
      ctx.method_25294(x + 2, y + 2, x + w - 2, y + 3, alpha(s.light(), hover ? 114 : 52));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void drawMotif(class_332 ctx, int x, int y, int size, int color, ly motif) {
      int var6 = Math.max(1, size / 5);
      switch (motif) {
         case HEART:
            ctx.method_25294(x + var6, y, x + 2 * var6, y + var6, color);
            ctx.method_25294(x + 3 * var6, y, x + 4 * var6, y + var6, color);
            ctx.method_25294(x, y + var6, x + 5 * var6, y + 3 * var6, color);
            ctx.method_25294(x + var6, y + 3 * var6, x + 4 * var6, y + 4 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 4 * var6, x + 3 * var6, y + 5 * var6, color);
            break;
         case BLOOM:
            ctx.method_25294(x + 2 * var6, y, x + 3 * var6, y + 5 * var6, color);
            ctx.method_25294(x, y + 2 * var6, x + 5 * var6, y + 3 * var6, color);
            ctx.method_25294(x + var6, y + var6, x + 4 * var6, y + 4 * var6, alpha(color, 192));
            ctx.method_25294(x + 2 * var6, y + 2 * var6, x + 3 * var6, y + 3 * var6, -1);
            break;
         case ROPE:
            ctx.method_25294(x + 2 * var6, y, x + 3 * var6, y + 4 * var6, color);
            ctx.method_25294(x + var6, y + var6, x + 4 * var6, y + 2 * var6, color);
            ctx.method_25294(x, y + 3 * var6, x + 2 * var6, y + 4 * var6, color);
            ctx.method_25294(x + 3 * var6, y + 3 * var6, x + 5 * var6, y + 4 * var6, color);
            ctx.method_25294(x + var6, y + 4 * var6, x + 4 * var6, y + 5 * var6, color);
            break;
         case STAR:
            ctx.method_25294(x + 2 * var6, y, x + 3 * var6, y + 5 * var6, color);
            ctx.method_25294(x, y + 2 * var6, x + 5 * var6, y + 3 * var6, color);
            ctx.method_25294(x + var6, y + var6, x + 4 * var6, y + 4 * var6, alpha(color, 184));
            break;
         case CIRCUIT:
            ctx.method_25294(x, y + var6, x + 3 * var6, y + 2 * var6, color);
            ctx.method_25294(x + 2 * var6, y + var6, x + 3 * var6, y + 4 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 3 * var6, x + 5 * var6, y + 4 * var6, color);
            ctx.method_25294(x, y, x + var6, y + 3 * var6, color);
            ctx.method_25294(x + 4 * var6, y + 2 * var6, x + 5 * var6, y + 5 * var6, color);
            break;
         case GEM:
         case DIAMOND:
            ctx.method_25294(x + 2 * var6, y, x + 3 * var6, y + var6, color);
            ctx.method_25294(x + var6, y + var6, x + 4 * var6, y + 2 * var6, color);
            ctx.method_25294(x, y + 2 * var6, x + 5 * var6, y + 3 * var6, color);
            ctx.method_25294(x + var6, y + 3 * var6, x + 4 * var6, y + 4 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 4 * var6, x + 3 * var6, y + 5 * var6, color);
            if (motif == ly.DIAMOND) {
               ctx.method_25294(x + 2 * var6, y + var6, x + 3 * var6, y + 4 * var6, -1);
            }
            break;
         case LEAF:
            ctx.method_25294(x + 2 * var6, y, x + 4 * var6, y + var6, color);
            ctx.method_25294(x + var6, y + var6, x + 5 * var6, y + 3 * var6, color);
            ctx.method_25294(x, y + 2 * var6, x + 4 * var6, y + 4 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 3 * var6, x + 3 * var6, y + 5 * var6, color);
            break;
         case TICKET:
            border(ctx, x, y + var6, 5 * var6, 3 * var6, color);
            ctx.method_25294(x + 2 * var6, y + var6, x + 3 * var6, y + 2 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 3 * var6, x + 3 * var6, y + 4 * var6, color);
            break;
         case PULSE:
            ctx.method_25294(x, y + 2 * var6, x + 2 * var6, y + 3 * var6, color);
            ctx.method_25294(x + var6, y, x + 2 * var6, y + 3 * var6, color);
            ctx.method_25294(x + 2 * var6, y + 2 * var6, x + 3 * var6, y + 5 * var6, color);
            ctx.method_25294(x + 3 * var6, y + var6, x + 4 * var6, y + 3 * var6, color);
            ctx.method_25294(x + 3 * var6, y + var6, x + 5 * var6, y + 2 * var6, color);
            break;
         case SHARD:
            ctx.method_25294(x + 2 * var6, y, x + 4 * var6, y + var6, color);
            ctx.method_25294(x + var6, y + var6, x + 4 * var6, y + 3 * var6, color);
            ctx.method_25294(x, y + 3 * var6, x + 3 * var6, y + 5 * var6, color);
            ctx.method_25294(x + 3 * var6, y + 2 * var6, x + 5 * var6, y + 4 * var6, alpha(color, 160));
      }
   }

   static int alpha(int color, int alpha) {
      return (alpha & 0xFF) << 24 | color & 16777215;
   }

   private static void corner(class_332 ctx, int x, int y, int size, int color, boolean right, boolean bottom) {
      int var7 = right ? -size : size;
      int var8 = bottom ? -size : size;
      ctx.method_25294(Math.min(x, x + var7), y, Math.max(x, x + var7) + 1, y + 1, color);
      ctx.method_25294(x, Math.min(y, y + var8), x + 1, Math.max(y, y + var8) + 1, color);
   }

   static void drawBackdrop(class_332 ctx, int x, int y, int w, int h, lz s, long time) {
      ctx.method_25296(x + 2, y + 2, x + w - 2, y + h - 2, alpha(s.deep(), 168), alpha(mix(s.deep(), s.secondary(), 0.22F), 184));
      int var8 = (int)(time / 90L % 18L);
      ctx.method_44379(x + 4, y + 22, x + w - 4, y + h - 5);
      drawPattern(ctx, x + 4, y + 22, w - 8, h - 27, s, var8);
      ctx.method_44380();
      ctx.method_25294(x + 4, y + 18, x + w - 4, y + 19, alpha(s.primary(), 184));
      ctx.method_25294(x + 4, y + 19, x + w - 4, y + 20, alpha(s.light(), 56));
      corner(ctx, x + 3, y + 3, 8, s.primary(), false, false);
      corner(ctx, x + w - 3, y + 3, 8, s.primary(), true, false);
      corner(ctx, x + 3, y + h - 3, 8, s.secondary(), false, true);
      corner(ctx, x + w - 3, y + h - 3, 8, s.secondary(), true, true);
      drawMotif(ctx, x + 9, y + 6, 8, s.primary(), s.motif());
      drawMotif(ctx, x + w - 17, y + 6, 8, s.primary(), s.motif());
   }

   static void drawBoardFrame(class_332 ctx, int x, int y, int w, int h, lz s) {
      ctx.method_25294(x - 4, y - 4, x + w + 4, y + h + 4, alpha(s.deep(), 238));
      border(ctx, x - 3, y - 3, w + 6, h + 6, alpha(s.secondary(), 232));
      border(ctx, x - 1, y - 1, w + 2, h + 2, alpha(s.light(), 82));
      corner(ctx, x - 3, y - 3, 6, s.primary(), false, false);
      corner(ctx, x + w + 3, y - 3, 6, s.primary(), true, false);
      corner(ctx, x - 3, y + h + 3, 6, s.primary(), false, true);
      corner(ctx, x + w + 3, y + h + 3, 6, s.primary(), true, true);
   }
}
