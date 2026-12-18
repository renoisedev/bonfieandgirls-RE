package ru.bonfiemod.ai;

import java.util.Locale;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

public enum AiTask {
   FOLLOW("follow", BonfieMode.FOLLOW),
   GUARD("guard", BonfieMode.GUARD),
   WANDER("wander", BonfieMode.WANDER),
   REST("rest", BonfieMode.REST),
   TREASURE("treasure", BonfieMode.TREASURE),
   CHOP("chop", BonfieGatherTask.CHOP),
   MINE("mine", BonfieGatherTask.MINE, BonfieMineTask.ORES),
   TUNNEL("tunnel", BonfieGatherTask.MINE, BonfieMineTask.TUNNEL),
   HUNT("hunt", BonfieGatherTask.HUNT),
   FISH("fish", BonfieGatherTask.FISH),
   SHEAR("shear", BonfieGatherTask.SHEAR),
   DIG("dig", BonfieGatherTask.DIG, BonfieDigTask.DIRT),
   SAND("sand", BonfieGatherTask.DIG, BonfieDigTask.SAND),
   FLOWERS("flowers", BonfieGatherTask.FLOWERS),
   HONEY("honey", BonfieGatherTask.HONEY),
   SNOW("snow", BonfieGatherTask.SNOW_ICE),
   SEEDS("seeds", BonfieGatherTask.SEEDS),
   APPLES("apples", BonfieGatherTask.APPLES),
   DIG_TREASURE("dig_treasure", BonfieGatherTask.DIG_TREASURE),
   COOK("cook", BonfieCareTask.COOKFOOD),
   SMELT("smelt", BonfieCareTask.COOK),
   CROPS("crops", BonfieCareTask.CROPS),
   BREW("brew", BonfieCareTask.BREW),
   SORT("sort", BonfieCareTask.SORT),
   MASON("mason", BonfieCareTask.MASON),
   BOOKS("books", BonfieCareTask.BOOKS),
   SMITH("smith", BonfieCareTask.SMITH),
   BREED("breed", BonfieCareTask.BREED),
   ARMORER("armorer", BonfieCareTask.ARMORER),
   SEWING("sewing", BonfieCareTask.SEWING),
   PAINT("paint", BonfieCareTask.PAINT),
   HOUSEWORK("housework", BonfieCareTask.ALL);

   private final String id;
   private final BonfieMode mode;
   private final BonfieGatherTask gather;
   private final BonfieCareTask care;
   private final BonfieMineTask mine;
   private final BonfieDigTask dig;
   private static final String[][] ALIASES = new String[][]{
      {"follow", "follow", "иди за", "следуй", "за мной", "сопровожд", "пошли со мной"},
      {"guard", "guard", "protect", "defend", "охран", "стереги", "сторож", "защищ"},
      {"wander", "wander", "walk", "stroll", "гуля", "прогул", "погуляй", "побродь"},
      {"rest", "rest", "idle", "relax", "отдых", "отдохн", "передохн", "ничего не делай"},
      {"dig_treasure", "dig_treasure", "выкопай клад", "откопать клад", "выкопать клад"},
      {"treasure", "treasure", "клад", "сокровищ"},
      {"chop", "chop", "log", "wood", "logging", "lumber", "timber", "руб", "дров", "дерев", "лесопил", "топор"},
      {"tunnel", "tunnel", "туннел", "тоннел", "штольн", "прокоп"},
      {"dig", "dig", "dirt", "shovel", "земл", "лопат", "грунт"},
      {"sand", "sand", "gravel", "песок", "песк", "гравий"},
      {"mine", "mine", "mining", "ore", "ores", "шахт", "руд", "копа", "добыч"},
      {"hunt", "hunt", "meat", "охот", "мяс", "убей животн"},
      {"fish", "fish", "fishing", "рыб", "удочк", "на рыбалк"},
      {"shear", "shear", "wool", "стриг", "стрич", "шерст", "овец", "овц"},
      {"flowers", "flowers", "flower", "цвет", "букет"},
      {"honey", "honey", "bees", "мёд", "мед", "пчел", "улей", "ульи"},
      {"snow", "snow", "ice", "снег", "снеж", "лёд", "лед"},
      {"seeds", "seeds", "seed", "семен", "семян", "семечк"},
      {"apples", "apples", "apple", "яблок"},
      {"crops", "crops", "farm", "farming", "garden", "harvest", "огород", "грядк", "поле", "урожай", "фермер", "посад", "полив"},
      {"cook", "cook", "cooking", "food", "meal", "готов", "кухн", "повар", "еду", "блюд"},
      {"smelt", "smelt", "furnace", "печк", "печь", "переплав", "выплав", "обжиг"},
      {"brew", "brew", "potion", "зель", "варк", "варит зель", "алхим"},
      {"sort", "sort", "chest", "storage", "сортир", "разбер", "сундук", "склад"},
      {"mason", "mason", "stonecutter", "камен", "каменотёс", "каменотес", "плит"},
      {"books", "books", "book", "library", "книг", "библиотек", "полк"},
      {"smith", "smith", "anvil", "repair", "кузн", "наковальн", "почин", "инструмент"},
      {"breed", "breed", "animals", "cattle", "развед", "скот", "живот", "коров", "куриц"},
      {"armorer", "armorer", "armor", "брон", "доспех"},
      {"sewing", "sewing", "sew", "шить", "шитьё", "шитье", "шьёт", "ткан"},
      {"paint", "paint", "picture", "art", "рисов", "картин", "живопис", "мольберт"},
      {
            "housework",
            "housework",
            "chores",
            "clean",
            "tidy",
            "убор",
            "уберись",
            "прибра",
            "приберись",
            "порядок",
            "по дому",
            "хозяйств",
            "уход за базой",
            "домашн"
      }
   };

   private AiTask(String var3, BonfieMode var4) {
      this(var3, var4, null, null, null, null);
   }

   private AiTask(String var3, BonfieGatherTask var4) {
      this(var3, BonfieMode.GATHER, var4, null, null, null);
   }

   private AiTask(String var3, BonfieGatherTask var4, BonfieMineTask var5) {
      this(var3, BonfieMode.GATHER, var4, null, var5, null);
   }

   private AiTask(String var3, BonfieGatherTask var4, BonfieDigTask var5) {
      this(var3, BonfieMode.GATHER, var4, null, null, var5);
   }

   private AiTask(String var3, BonfieCareTask var4) {
      this(var3, BonfieMode.CARETAKER, null, var4, null, null);
   }

   private AiTask(String var3, BonfieMode var4, BonfieGatherTask var5, BonfieCareTask var6, BonfieMineTask var7, BonfieDigTask var8) {
      this.id = var3;
      this.mode = var4;
      this.gather = var5;
      this.care = var6;
      this.mine = var7;
      this.dig = var8;
   }

   public String getId() {
      return this.id;
   }

   public BonfieMode getMode() {
      return this.mode;
   }

   public class_2561 displayName() {
      if (this.gather != null) {
         return this.gather.getDisplayName();
      } else {
         return this.care != null ? this.care.getDisplayName() : this.mode.getDisplayName();
      }
   }

   public boolean availableFor(GirlEntity girl) {
      CompanionVariant var2 = girl instanceof xY var3 ? var3.getVariant() : null;
      if (this.gather != null) {
         return this.gather.availableFor(var2);
      } else {
         return this.care != null ? this.care.availableFor(var2) : true;
      }
   }

   public void applyTo(GirlEntity girl) {
      girl.setAutonomous(false);
      girl.setMode(this.mode);
      if (this.gather != null) {
         girl.setGatherTask(this.gather);
      }

      if (this.care != null) {
         girl.setCareTask(this.care);
      }

      if (this.mine != null) {
         girl.setMineTask(this.mine);
      }

      if (this.dig != null) {
         girl.setDigTask(this.dig);
      }

      if (this.gather == BonfieGatherTask.CHOP) {
         girl.setChopTask(BonfieChopTask.ALL);
      }
   }

   public static AiTask byId(String raw) {
      if (raw == null) {
         return null;
      } else {
         String var1 = raw.trim().toLowerCase(Locale.ROOT).replace('ё', 'е');
         if (var1.isEmpty()) {
            return null;
         } else {
            String var2 = var1.replace('-', '_').replace(' ', '_');

            for (AiTask var6 : values()) {
               if (var6.id.equals(var2)) {
                  return var6;
               }
            }

            for (String[] var14 : ALIASES) {
               for (int var7 = 1; var7 < var14.length; var7++) {
                  if (var2.equals(var14[var7].replace('ё', 'е').replace(' ', '_'))) {
                     return byExactId(var14[0]);
                  }
               }
            }

            for (String[] var15 : ALIASES) {
               for (int var16 = 1; var16 < var15.length; var16++) {
                  if (var1.contains(var15[var16].replace('ё', 'е'))) {
                     return byExactId(var15[0]);
                  }
               }
            }

            return null;
         }
      }
   }

   private static AiTask byExactId(String id) {
      for (AiTask var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }

   public static String idsFor(GirlEntity girl) {
      StringBuilder var1 = new StringBuilder();

      for (AiTask var5 : values()) {
         if (var5.availableFor(girl)) {
            if (var1.length() > 0) {
               var1.append(", ");
            }

            var1.append(var5.id);
         }
      }

      return var1.toString();
   }
}
