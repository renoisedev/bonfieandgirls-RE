package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_7923;
import net.minecraft.class_4185.class_4241;

public final class kN {
   public static void outline(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x + 2, y, x + w - 2, y + 1, color);
      ctx.method_25294(x + 2, y + h - 1, x + w - 2, y + h, color);
      ctx.method_25294(x, y + 2, x + 1, y + h - 2, color);
      ctx.method_25294(x + w - 1, y + 2, x + w, y + h - 2, color);
      ctx.method_25294(x + 1, y + 1, x + 2, y + 2, color);
      ctx.method_25294(x + w - 2, y + 1, x + w - 1, y + 2, color);
      ctx.method_25294(x + 1, y + h - 2, x + 2, y + h - 1, color);
      ctx.method_25294(x + w - 2, y + h - 2, x + w - 1, y + h - 1, color);
   }

   private kN() {
   }

   public static void panel(class_332 ctx, int x, int y, int w, int h, iV p) {
      ctx.method_25294(x + 4, y + 5, x + w + 3, y + h + 4, 939524096);
      ctx.method_25296(x + 1, y + 1, x + w - 1, y + h - 1, mix(-267053279, alpha(p.panelTop(), 240), 0.38F), -317714151);
      outline(ctx, x, y, w, h, mix(-13618112, p.accent(), 0.28F));
      outline(ctx, x + 2, y + 2, w - 4, h - 4, 419430399);
      ctx.method_25294(x + 12, y, x + Math.min(w - 12, 62), y + 1, p.accent());
      glyph(ctx, kL.DIAMOND, x + w - 19, y - 2, 5, p.accent());
      ctx.method_25294(x + 12, y + h - 1, x + w - 24, y + h, alpha(p.accent(), 55));
   }

   public static void glyph(class_332 ctx, kL glyph, int x, int y, int size, int color) {
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x, y, 0.0F);
      ctx.method_51448().method_22905(size / 9.0F, size / 9.0F, 1.0F);
      ctx.method_51741(() -> {
         for (int var3 = 0; var3 < 9; var3++) {
            int var4 = glyph.rows[var3];

            for (int var5 = 0; var5 < 9; var5++) {
               if ((var4 & 1 << 8 - var5) != 0) {
                  ctx.method_25294(var5, var3, var5 + 1, var3 + 1, color);
               }
            }
         }
      });
      ctx.method_51448().method_22909();
   }

   public static void inventory(class_332 ctx, int x, int y, int w, int h, int entityId, List<class_1735> slots) {
      iV var7 = iX.paletteFor(iX.companionVariant(entityId));
      panel(ctx, x, y, w, h, var7);

      for (class_1735 var9 : slots) {
         int var10 = x + var9.field_7873 - 1;
         int var11 = y + var9.field_7872 - 1;
         ctx.method_25294(var10, var11, var10 + 18, var11 + 18, -15723749);
         outline(ctx, var10, var11, 18, 18, alpha(var7.accent(), 65));
         ctx.method_25294(var10 + 1, var11 + 17, var10 + 17, var11 + 18, 857547311);
      }
   }

   public static void text(class_332 ctx, class_327 font, class_2561 text, int x, int y, int width, int color) {
      if (width > 0) {
         float var7 = Math.min(1.0F, Math.max(0.8F, (float)width / Math.max(1, font.method_27525(text))));
         Object var8 = text;
         int var9 = (int)(width / var7);
         if (font.method_27525(text) > var9) {
            var8 = class_2561.method_43470(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(
                  font.method_27523(text.getString(), Math.max(0, var9 - font.method_1727("…")))
               )
            );
         }

         ctx.method_51448().method_22903();
         ctx.method_51448().method_46416(x, y + (1.0F - var7) * 4.0F, 0.0F);
         ctx.method_51448().method_22905(var7, var7, 1.0F);
         ctx.method_51439(font, (class_2561)var8, 0, 0, color, false);
         ctx.method_51448().method_22909();
      }
   }

   public static void inventoryTitles(
      class_332 ctx, class_327 font, class_2561 title, class_2561 playerTitle, int titleX, int titleY, int inventoryX, int inventoryY, int entityId
   ) {
      iV var9 = iX.paletteFor(iX.companionVariant(entityId));
      ctx.method_51439(font, title, titleX, titleY, var9.title(), false);
      ctx.method_51439(font, playerTitle, inventoryX, inventoryY, var9.subtitle(), false);
   }

   static kL glyphFor(class_1799 item) {
      if (item != null && !item.method_7960()) {
         String var1 = class_7923.field_41178.method_10221(item.method_7909()).method_12832();

         return switch (var1) {
            case "compass", "recovery_compass" -> kL.COMPASS;
            case "writable_book", "paper" -> kL.CHAT;
            case "book", "written_book", "enchanted_book", "knowledge_book", "bookshelf", "guidebook" -> kL.BOOK;
            case "poppy", "pink_tulip", "rose_bush", "pink_petals", "peony", "sunflower", "lily_of_the_valley", "wither_rose", "red_tulip", "white_tulip", "oxeye_daisy" -> kL.TOUCH;
            case "nether_star", "firework_star", "end_crystal", "enchanting_table" -> kL.STAR;
            case "lodestone", "red_bed", "oak_door", "oak_boat" -> kL.HOME;
            case "chest", "ender_chest", "barrel", "bundle", "hopper" -> kL.BAG;
            case "comparator", "repeater", "lever", "observer", "tripwire_hook" -> kL.TOGGLE;
            case "arrow", "spectral_arrow" -> kL.BACK;
            case "ender_eye", "barrier" -> kL.CLOSE;
            case "shield", "iron_chestplate", "golden_chestplate", "chainmail_chestplate" -> kL.SHIELD;
            case "redstone", "pink_dye" -> kL.HEART;
            case "note_block", "jukebox" -> kL.MUSIC;
            case "spyglass", "ender_pearl" -> kL.EYE;
            case "leather_chestplate", "painting", "leather_boots", "leather_helmet", "golden_boots", "golden_helmet", "black_carpet", "loom", "leather", "rabbit_hide", "pink_wool", "white_wool", "phantom_membrane" -> kL.OUTFIT;
            case "amethyst_shard", "amethyst_cluster", "diamond", "emerald", "echo_shard", "lapis_lazuli", "heart_of_the_sea", "netherite_ingot", "gold_ingot", "gold_nugget", "gold_block" -> kL.DIAMOND;
            case "anvil", "iron_ingot", "iron_block", "raw_iron", "smithing_table", "stonecutter", "crafting_table", "furnace" -> kL.REPAIR;
            case "glowstone_dust", "lightning_rod", "redstone_block", "redstone_torch", "blaze_powder", "gunpowder" -> kL.BOLT;
            case "armor_stand", "name_tag", "saddle", "lead" -> kL.PERSON;
            case "glass_pane", "filled_map" -> kL.WINDOW;
            case "bell" -> kL.VOICE;
            case "clock" -> kL.CLOCK;
            case "cake" -> kL.CAKE;
            case "map", "area_selector" -> kL.MAP;
            case "firework_rocket", "tnt" -> kL.ROCKET;
            case "chain" -> kL.LINK;
            case "feather", "rabbit_foot" -> kL.PAW;
            case "water_bucket", "ice", "packed_ice", "ghast_tear", "nautilus_shell", "glass_bottle" -> kL.WATER;
            case "campfire", "torch", "lantern", "candle", "charcoal" -> kL.FIRE;
            case "iron_pickaxe" -> kL.PICK;
            case "iron_axe", "iron_shovel", "shears", "brush", "stick" -> kL.TOOL;
            case "iron_sword", "diamond_sword", "netherite_sword", "crossbow", "wither_skeleton_skull", "bone" -> kL.SWORD;
            case "acacia_log", "birch_log", "cherry_log", "dark_oak_log", "jungle_log", "mangrove_log", "oak_log", "spruce_log", "dead_bush", "oak_fence", "oak_sapling", "grass_block" -> kL.TREE;
            case "apple", "golden_apple", "enchanted_golden_apple", "golden_carrot", "cooked_beef", "cooked_chicken", "honey_bottle", "pumpkin_pie", "wheat", "wheat_seeds", "potion", "bread", "carrot", "cookie", "honeycomb", "spider_eye" -> kL.FOOD;
            case "brewing_stand", "experience_bottle" -> kL.DIAMOND;
            case "fishing_rod" -> kL.WATER;
            case "white_banner", "totem_of_undying" -> kL.SHIELD;
            case "command_block", "cobblestone", "dirt", "gravel", "sand", "slime_ball" -> kL.GRID;
            default -> var1.startsWith("music_disc_") || var1.endsWith("_disc")
               ? kL.MUSIC
               : (
                  var1.endsWith("_dye")
                     ? kL.OUTFIT
                     : (
                        var1.endsWith("_wool")
                           ? kL.OUTFIT
                           : (
                              var1.endsWith("_sapling") || var1.endsWith("_log")
                                 ? kL.TREE
                                 : (
                                    var1.endsWith("_tulip")
                                       ? kL.TOUCH
                                       : (
                                          var1.endsWith("_spawn_egg")
                                             ? kL.PERSON
                                             : (
                                                var1.equals("robot_head")
                                                   ? kL.ROBOT
                                                   : (
                                                      var1.contains("repair") || var1.contains("wrench")
                                                         ? kL.REPAIR
                                                         : (
                                                            var1.contains("sniper")
                                                               ? kL.TARGET
                                                               : (
                                                                  var1.contains("module") || var1.contains("robot_ai")
                                                                     ? kL.ROBOT
                                                                     : (
                                                                        var1.contains("remote")
                                                                           ? kL.TOGGLE
                                                                           : (
                                                                              var1.contains("cake")
                                                                                 ? kL.CAKE
                                                                                 : (
                                                                                    !var1.contains("amulet") && !var1.contains("ring")
                                                                                       ? (var1.contains("string") ? kL.LINK : kL.GRID)
                                                                                       : kL.DIAMOND
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               );
         };
      } else {
         return null;
      }
   }

   public static boolean isGirlInventory(class_2561 title) {
      return title.method_10851() instanceof class_2588 var1 && var1.method_11022().equals("bonfie.ui.inventory_of");
   }

   public static kM button(class_327 font, int entityId, class_2561 label, class_4241 action) {
      return new kM(font, entityId, label, action);
   }

   static void icon(class_332 ctx, class_1799 item, int x, int y, int size, int color) {
      kL var6 = glyphFor(item);
      if (var6 != null) {
         glyph(ctx, var6, x, y, size, color);
      }
   }

   public static int alpha(int color, int alpha) {
      return alpha << 24 | color & 16777215;
   }

   public static kL specialtyGlyph(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> kL.FOOD;
            case FEXA -> kL.COMPASS;
            case FRENNI -> kL.TREE;
            case MARIE -> kL.REPAIR;
            case ELORA -> kL.STAR;
            case LUCIA -> kL.SWORD;
            case RUBIE -> kL.PAW;
            case GOLDIE -> kL.ROBOT;
            case MALO -> kL.CHAT;
            case RENAMON -> kL.STAR;
            case ROXY -> kL.MUSIC;
            case MIKO -> kL.STAR;
            case NILE -> kL.EYE;
            case SAMMY -> kL.STAR;
            case POPPI -> kL.PAW;
            case CELESTIA -> kL.DIAMOND;
            case NYX -> kL.FIRE;
            case SKELLIGA -> kL.SHIELD;
            case KABOOM -> kL.BOLT;
            case BALLORA -> kL.MUSIC;
            case FFREDDY -> kL.STAR;
            case FFOXY -> kL.EYE;
            case LOLBIT -> kL.CHAT;
            case ANKHA -> kL.STAR;
            case VILMA -> kL.EYE;
            case ELIZA -> kL.STAR;
            case ENNI -> kL.CHAT;
            case FLUTTERSHY -> kL.PAW;
            case RORRE -> kL.DIAMOND;
            case ARI -> kL.EYE;
            case SIERA -> kL.DIAMOND;
            case FEMMI -> kL.TREE;
            case MAKIMA -> kL.EYE;
            case TSIRA -> kL.HEART;
            case TANGLE -> kL.HEART;
         };
      } else {
         return kL.HEART;
      }
   }

   public static void surface(class_332 ctx, int x, int y, int w, int h, iV p, float hover, boolean subdued) {
      int var8 = subdued ? 1712987431 : -870309074;
      ctx.method_25296(x + 1, y + 1, x + w - 1, y + h - 1, mix(var8, mix(-14078663, p.accent(), 0.22F), hover), -1206511583);
      outline(ctx, x, y, w, h, mix(-13355196, p.accent(), hover * 0.85F));
      ctx.method_25294(x + 3, y + 1, x + w - 3, y + 2, alpha(p.title(), (int)(10.0F + hover * 22.0F)));
   }

   public static int mix(int a, int b, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int var3 = 0;

      for (byte var4 = 0; var4 <= 24; var4 += 8) {
         int var5 = a >>> var4 & 0xFF;
         var3 |= Math.round(var5 + ((b >>> var4 & 0xFF) - var5) * t) << var4;
      }

      return var3;
   }
}
