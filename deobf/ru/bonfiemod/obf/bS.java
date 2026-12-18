package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1802;

public final class bS {
   private static final Map<String, bR> BY_ID = new LinkedHashMap<>();
   private static final List<bR> VISIBLE = new ArrayList<>();

   private bS() {
   }

   private static void decor() {
      show(
         offer(
            "lantern",
            class_1802.field_16539,
            16,
            18,
            bQ.DECOR,
            "Шестнадцать фонарей. Склад включил их в пути и потом долго искал выключатель.",
            "Sixteen lanterns. The warehouse turned them on in transit and then lost the switch."
         )
      );
      show(
         offer(
            "soul_lantern",
            class_1802.field_22016,
            16,
            22,
            bQ.DECOR,
            "Холодный свет. Курьер говорит, в телепорте от них тише обычного.",
            "Cold light. The courier says the teleport goes quieter around them."
         )
      );
      show(
         offer(
            "chain",
            class_1802.field_23983,
            16,
            14,
            bQ.DECOR,
            "Цепи для люстры, не для разговора. Мы проверяли формулировку.",
            "Chains for a chandelier, not for a conversation. We checked the wording."
         )
      );
      show(
         offer(
            "candle",
            class_1802.field_27024,
            16,
            12,
            bQ.DECOR,
            "Свечи. Огня в комплекте нет: огонь у нас и так случается без заказа.",
            "Candles. Fire is not included. Fire has a way of arriving unordered."
         )
      );
      show(
         offer(
            "sea_lantern",
            class_1802.field_8305,
            16,
            28,
            bQ.DECOR,
            "Морской фонарь. В пути слегка булькал и этим очень гордился.",
            "A sea lantern. It gurgled in transit and seemed proud of the fact."
         )
      );
      show(
         offer(
            "amethyst",
            class_1802.field_27064,
            16,
            24,
            bQ.DECOR,
            "Аметист. Звенит, если поставить рядом с другим. Склад просит не ставить.",
            "Amethyst. It sings next to more amethyst. The warehouse asks you not to."
         )
      );
      show(
         offer(
            "moss",
            class_1802.field_28654,
            64,
            16,
            bQ.DECOR,
            "Мох. Выглядит так, будто дом наконец выдохнул.",
            "Moss. It looks like the house finally exhaled."
         )
      );
      show(
         offer(
            "books",
            class_1802.field_8536,
            16,
            20,
            bQ.DECOR,
            "Полки. Книги внутри делают вид, что их читали. Это входит в цену.",
            "Shelves. The books inside pretend they have been read. That is included."
         )
      );
      show(
         offer(
            "quartz",
            class_1802.field_20402,
            64,
            26,
            bQ.DECOR,
            "Кварц для тех, кому надоело жить в булыжнике. Булыжник обиделся отдельно.",
            "Quartz for anyone tired of living in cobble. The cobble took it personally."
         )
      );
      show(
         offer(
            "calcite",
            class_1802.field_27020,
            64,
            16,
            bQ.DECOR,
            "Светлый камень. Пыли в телепорте на него село меньше, чем на нас.",
            "Pale stone. Less teleport dust stuck to it than to us."
         )
      );
      show(
         offer(
            "cherry",
            class_1802.field_42687,
            64,
            18,
            bQ.DECOR,
            "Вишнёвые доски. Пахнут так, будто весна согласилась на доставку.",
            "Cherry planks. They smell like spring agreed to be shipped."
         )
      );
      show(
         offer(
            "cherry_log",
            class_1802.field_42692,
            64,
            22,
            bQ.DECOR,
            "Брёвна. Пни снова остались на той стороне и пишут жалобы.",
            "Logs. The stumps stayed behind again and are filing complaints."
         )
      );
      show(
         offer(
            "end_rod",
            class_1802.field_8056,
            16,
            30,
            bQ.DECOR,
            "Стержни края. Светят ровно и ни о чём не спрашивают. Редкое свойство.",
            "End rods. They glow evenly and ask nothing. A rare property."
         )
      );
      show(
         offer(
            "shroom",
            class_1802.field_22017,
            16,
            32,
            bQ.DECOR,
            "Грибосвет. Тёплый, как лампа, которую забыли выключить в хорошем смысле.",
            "Shroomlight. Warm, like a lamp left on in the good way."
         )
      );
      show(
         offer(
            "cry",
            class_1802.field_22421,
            16,
            36,
            bQ.DECOR,
            "Плачущий обсидиан. Слёзы в этот раз хотя бы лежат на месте.",
            "Crying obsidian. This time the tears at least stay where they were put."
         )
      );
      show(
         offer(
            "petals",
            class_1802.field_42696,
            16,
            14,
            bQ.DECOR,
            "Лепестки. Телепорт чихнул и теперь делает вид, что так и задумано.",
            "Petals. The teleport sneezed and is pretending that was the plan."
         )
      );
   }

   private static void eggs() {
      show(
         offer(
            "cow",
            class_1802.field_8433,
            1,
            36,
            bQ.EGGS,
            "Корова прибывает туда же, куда посылка: к вам. Отойдите на шаг, если цените бока.",
            "The cow arrives where the parcel does: on you. Step aside if you like your ribs."
         )
      );
      show(
         offer(
            "sheep",
            class_1802.field_8607,
            1,
            36,
            bQ.EGGS,
            "Овца без ножниц. Договор с ножницами она не подписывала.",
            "A sheep, no shears. She did not sign the contract with the shears."
         )
      );
      show(
         offer(
            "chicken",
            class_1802.field_8835,
            1,
            28,
            bQ.EGGS,
            "Курица. В пути кудахтала на всю сеть. Соседи по телепорту подали жалобу.",
            "A chicken. She clucked across the whole network. The other parcels complained."
         )
      );
      show(
         offer(
            "pig",
            class_1802.field_8493,
            1,
            36,
            bQ.EGGS,
            "Свинья. Седло продаётся в редкостях и само на неё не прыгает.",
            "A pig. The saddle is under rarities and does not hop on by itself."
         )
      );
      show(
         offer(
            "wolf",
            class_1802.field_8485,
            1,
            48,
            bQ.EGGS,
            "Волк без хозяина. Кости в комплекте нет: мы не хотим решать за него.",
            "A wolf with no owner. No bone included: we will not choose for him."
         )
      );
      show(
         offer(
            "cat",
            class_1802.field_16314,
            1,
            44,
            bQ.EGGS,
            "Кот сам решает, прибыла ли посылка. Иногда посылка — это он, а вы — мебель.",
            "The cat decides whether the parcel arrived. Sometimes the parcel is him."
         )
      );
      show(
         offer(
            "villager",
            class_1802.field_8086,
            1,
            384,
            bQ.EGGS,
            "Житель. Дорого нарочно: кафедра в деревне всё ещё умнее нашей витрины.",
            "A villager. Expensive on purpose: a village lectern is still smarter than this counter."
         )
      );
      show(
         offer(
            "zombie",
            class_1802.field_8441,
            1,
            28,
            bQ.EGGS,
            "Зомби. Телепорт не лечит. Это написано внизу оферты самым мелким шрифтом.",
            "A zombie. The teleport does not cure him. That line is in the smallest type."
         )
      );
      show(
         offer(
            "skeleton",
            class_1802.field_8300,
            1,
            28,
            bQ.EGGS,
            "Скелет. Лук при нём свой. Наш лук он считает самодеятельностью.",
            "A skeleton. He brings his own bow and considers ours a hobby."
         )
      );
      show(
         offer(
            "creeper",
            class_1802.field_8503,
            1,
            36,
            bQ.EGGS,
            "Крипер. Просим не встречать посылку в упор. Склад уже один раз так встретил.",
            "A creeper. Please do not greet the parcel nose to nose. The warehouse did, once."
         )
      );
      show(
         offer(
            "enderman",
            class_1802.field_8374,
            1,
            80,
            bQ.EGGS,
            "Эндермен. В глаза посылке не смотреть. Она и так на вас смотрит.",
            "An enderman. Do not look the parcel in the eyes. It is already looking."
         )
      );
      show(
         offer(
            "blaze_egg",
            class_1802.field_8154,
            1,
            72,
            bQ.EGGS,
            "Всполох. Дыма в телепорте больше, чем в описи. Опись сделала вид, что так и надо.",
            "A blaze. There is more smoke in the teleport than on the invoice."
         )
      );
      show(
         offer(
            "witch",
            class_1802.field_8254,
            1,
            56,
            bQ.EGGS,
            "Ведьма. Зелья её собственные. Наши бутылочки опыта она считает любительскими.",
            "A witch. The potions are hers. She considers our experience bottles amateur."
         )
      );
      show(
         offer(
            "wither_sk",
            class_1802.field_8832,
            1,
            192,
            bQ.EGGS,
            "Визер-скелет. Череп он может и не отдать. Мы продаём встречу, не трофей.",
            "A wither skeleton. He may keep his skull. We sell the meeting, not the trophy."
         )
      );
      show(
         offer(
            "shulker_egg",
            class_1802.field_8480,
            1,
            256,
            bQ.EGGS,
            "Шалкер. Коробка из него — отдельная редкость и отдельный характер.",
            "A shulker. A box made from him is a different rarity and a different temperament."
         )
      );
   }

   private static bR offer(String id, class_1792 item, int count, int price, bQ category, String blurbRu, String blurbEn) {
      return new bR(id, item, count, price, category, blurbRu, blurbEn, false);
   }

   private static void building(String id, class_1792 item, int price, String ru, String en) {
      show(offer(id, item, 64, price, bQ.BLOCKS, ru, en));
   }

   public static List<bR> visible(bQ category) {
      ArrayList var1 = new ArrayList();

      for (bR var3 : VISIBLE) {
         if (var3.category == category) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static void tools() {
      show(
         offer(
            "iron_pick",
            class_1802.field_8403,
            1,
            9,
            bQ.TOOLS,
            "Без чар. Кузнец в настроении отдаст похожую дешевле. Кузнец не всегда в настроении.",
            "Unenchanted. A smith in a good mood sells one for less. Smiths have other moods."
         )
      );
      show(
         offer(
            "diamond_pick",
            class_1802.field_8377,
            1,
            32,
            bQ.TOOLS,
            "Голая алмазная кирка. У жителя иногда бывает зачарованная и за меньшее. Наша уже в руке.",
            "A bare diamond pick. A villager sometimes has an enchanted one for less. Ours is already in your hand."
         )
      );
      show(
         offer(
            "diamond_axe",
            class_1802.field_8556,
            1,
            29,
            bQ.TOOLS,
            "Рубит дерево, которое вы только что купили рядом. Круговорот, только с нашей наценкой.",
            "Chops the logs you just bought next door. A cycle, with our margin."
         )
      );
      show(
         offer(
            "diamond_shovel",
            class_1802.field_8250,
            1,
            21,
            bQ.TOOLS,
            "Для тех, кто уважает гравий, но не настолько, чтобы провести с ним вечер.",
            "For anyone who respects gravel, but not enough to spend an evening with it."
         )
      );
      show(
         offer(
            "shears",
            class_1802.field_8868,
            1,
            5,
            bQ.TOOLS,
            "Овца в комплекте не идёт. Она читала оферту и отказалась.",
            "The sheep is not included. She read the offer and declined."
         )
      );
      show(
         offer(
            "rod",
            class_1802.field_8378,
            1,
            6,
            bQ.TOOLS,
            "Клёва не обещаем. Телепорт доставляет удочку, не удачу.",
            "No bite is promised. The teleport delivers the rod, not the luck."
         )
      );
   }

   private static void hidden(bR offer) {
      BY_ID.put(offer.id, offer);
   }

   private static void goods() {
      show(
         offer(
            "iron",
            class_1802.field_8620,
            64,
            36,
            bQ.GOODS,
            "Слитки, которые не видели печи. Они немного этим гордятся.",
            "Ingots that never met a furnace. They are a little proud of it."
         )
      );
      show(
         offer(
            "gold",
            class_1802.field_8695,
            64,
            48,
            bQ.GOODS,
            "Блестит так, будто само напросилось в посылку.",
            "Shiny enough that it volunteered for the parcel."
         )
      );
      show(
         offer(
            "diamonds",
            class_1802.field_8477,
            4,
            72,
            bQ.GOODS,
            "Четыре алмаза. Броню из них собирать дороже, чем купить у бронника. Так и задумано.",
            "Four diamonds. Armor made from them costs more than the armorer. That is the point."
         )
      );
      show(
         offer(
            "debris",
            class_1802.field_22019,
            1,
            96,
            bQ.GOODS,
            "Один древний обломок. Остальные три остались в Нижнем мире и делают вид, что заняты.",
            "One ancient scrap. The other three stayed in the Nether and claim to be busy."
         )
      );
      show(
         offer(
            "pearls",
            class_1802.field_8634,
            4,
            36,
            bQ.GOODS,
            "Жемчуг телепортирует вас. Посылку телепортируем мы. Не перепутайте, клиент уже путал.",
            "The pearl teleports you. We teleport the parcel. Do not mix them up. A client did."
         )
      );
      show(
         offer(
            "blaze",
            class_1802.field_8894,
            4,
            32,
            bQ.GOODS,
            "Тёплые. Курьер клянётся, что это штатная температура телепорта.",
            "Warm. The courier swears that is the teleport's normal temperature."
         )
      );
      show(
         offer(
            "carrots",
            class_1802.field_8071,
            8,
            40,
            bQ.GOODS,
            "Фермер отдаст дешевле и ещё улыбнётся. Улыбка в наш тариф не входит.",
            "A farmer sells them cheaper and smiles. The smile is not in our rate."
         )
      );
      show(
         offer(
            "xp",
            class_1802.field_8287,
            8,
            64,
            bQ.GOODS,
            "Опыт в стекле. Жрец продаёт дешевле. У него есть приход, у нас только вспышка.",
            "Experience in glass. The cleric is cheaper. He has a parish. We have a flash."
         )
      );
   }

   static {
      blocks();
      buildingSupplies();
      decor();
      tools();
      gear();
      netherite();
      goods();
      eggs();
      rare();
      hidden(
         offer(
            "bill1987",
            class_1802.field_8407,
            1,
            1987,
            bQ.RARE,
            "Счёт, который склад сделал вид, что не получал.",
            "A bill the warehouse pretended not to receive."
         )
      );
   }

   public static bR byId(String id) {
      return id == null ? null : BY_ID.get(id);
   }

   private static void blocks() {
      show(
         offer(
            "cobble",
            class_1802.field_20412,
            64,
            8,
            bQ.BLOCKS,
            "Шестьдесят четыре камня. Телепорт не спрашивает, зачем они вам в руках.",
            "Sixty-four stones. The teleport does not ask why they are in your hands."
         )
      );
      show(
         offer(
            "logs",
            class_1802.field_8583,
            64,
            14,
            bQ.BLOCKS,
            "Лес, который не нужно сажать. Пни остались на той стороне телепорта и обиделись.",
            "A forest you do not have to plant. The stumps stayed behind and took it personally."
         )
      );
      show(
         offer(
            "glass",
            class_1802.field_8280,
            64,
            24,
            bQ.BLOCKS,
            "Дороже, чем у библиотекаря. Он варил его сам. Мы только моргнули.",
            "Pricier than the librarian. He smelted his. We only blinked."
         )
      );
      show(
         offer(
            "obsidian",
            class_1802.field_8281,
            64,
            56,
            bQ.BLOCKS,
            "Портал без слёз. Слёзы остаются в комплекте, просто приходят отдельной посылкой.",
            "A portal without the tears. The tears still ship, just in a separate parcel."
         )
      );
      show(
         offer(
            "endstone",
            class_1802.field_20399,
            64,
            20,
            bQ.BLOCKS,
            "Кусок края, который согласился уехать. Край об этом пока не знает.",
            "A piece of the End that agreed to leave. The End has not been told."
         )
      );
      show(
         offer(
            "glowstone",
            class_1802.field_8801,
            64,
            32,
            bQ.BLOCKS,
            "Светится в пути. Курьер жалуется, что посылка подмигивает.",
            "It glows in transit. The courier says the parcel keeps winking."
         )
      );
      show(
         offer(
            "deepslate",
            class_1802.field_28859,
            64,
            18,
            bQ.BLOCKS,
            "Стены, которые выглядят так, будто помнят что-то глубокое. Они не расскажут.",
            "Walls that look like they remember something deep. They will not say it."
         )
      );
      show(
         offer(
            "concrete",
            class_1802.field_8341,
            64,
            16,
            bQ.BLOCKS,
            "Белый, сухой и уже не думает о воде. Редкая посылка.",
            "White, dry, and done thinking about water. A rare parcel."
         )
      );
   }

   private static void buildingSupplies() {
      building("stone", class_1802.field_20391, 12, "Ровный камень для стен и дорожек.", "Smooth stone for walls and paths.");
      building("stone_bricks", class_1802.field_20395, 16, "Крепкая кладка для дома с историей.", "Sturdy masonry for a house with a story.");
      building(
         "mossy_bricks",
         class_1802.field_20396,
         20,
         "Мох уже вырос. Ждать дождливого лета не придётся.",
         "The moss is already there. No rainy summer required."
      );
      building("bricks", class_1802.field_20390, 24, "Красный кирпич для печей, труб и уютных фасадов.", "Red brick for fireplaces, chimneys and cosy facades.");
      building("mud_bricks", class_1802.field_37519, 18, "Тёплая земляная кладка, которая давно высохла.", "Warm earthen masonry, dried and ready to build.");
      building("granite", class_1802.field_20397, 16, "Полированный гранит для тёплых каменных акцентов.", "Polished granite for warm stone accents.");
      building("diorite", class_1802.field_20403, 16, "Светлые колонны начинаются с хорошего камня.", "Pale columns start with good stone.");
      building("andesite", class_1802.field_20411, 16, "Спокойный серый оттенок для мастерской и кухни.", "A quiet grey for workshops and kitchens.");
      building(
         "tuff",
         class_1802.field_27021,
         14,
         "Шероховатый камень для скал, подпорок и основания дома.",
         "Rough stone for cliffs, retaining walls and foundations."
      );
      building("deepslate_tiles", class_1802.field_28860, 20, "Тёмная плитка для крыши и строгих полов.", "Dark tiles for roofs and crisp floors.");
      building("sandstone", class_1802.field_20388, 18, "Песчаник, гладкий как стены южного дворика.", "Sandstone as smooth as a sunny courtyard wall.");
      building("red_sandstone", class_1802.field_20387, 22, "Тёплый красный камень для арок и террас.", "Warm red stone for arches and terraces.");
      building("blackstone", class_1802.field_23837, 24, "Чёрная кладка для контрастного фасада.", "Black masonry for a striking facade.");
      building("basalt", class_1802.field_23069, 20, "Базальтовые столбы. Лаву мы оставили на складе.", "Basalt columns. We left the lava behind.");
      building("nether_bricks", class_1802.field_20398, 24, "Тёмно-бордовая кладка с аккуратными швами.", "Deep burgundy masonry with neat joints.");
      building("red_nether_bricks", class_1802.field_20410, 30, "Насыщенный красный цвет для смелых построек.", "Rich red for bold builds.");
      building(
         "prismarine", class_1802.field_20405, 32, "Морская бирюза без экспедиции за каждой стеной.", "Ocean turquoise without an expedition for every wall."
      );
      building("dark_prismarine", class_1802.field_20406, 36, "Глубокий зелёный для крыши над водой.", "Deep green for a roof above the water.");
      building("purpur", class_1802.field_20393, 26, "Сиреневые блоки для дома, который узнают издалека.", "Lilac blocks for a home you can spot from afar.");
      building("copper", class_1802.field_27075, 40, "Медная отделка: дальше цвет изменит само время.", "Copper cladding. Time will choose its next colour.");
      building("oxidized_copper", class_1802.field_27030, 44, "Готовая патина для тех, кто не любит ждать.", "Ready-made patina for anyone tired of waiting.");
      building(
         "oak_planks",
         class_1802.field_8118,
         12,
         "Классические дубовые доски для первого и сотого дома.",
         "Classic oak boards for your first home or your hundredth."
      );
      building("spruce_planks", class_1802.field_8113, 14, "Тёмные доски для уютного дома у леса.", "Dark boards for a cosy woodland home.");
      building("birch_planks", class_1802.field_8191, 14, "Светлый пол, которому идёт утреннее солнце.", "A pale floor made for morning sunshine.");
      building("jungle_planks", class_1802.field_8842, 16, "Розоватая древесина для террасы среди зелени.", "Rosy timber for a terrace among the leaves.");
      building("acacia_planks", class_1802.field_8651, 16, "Яркие оранжевые доски для тёплых интерьеров.", "Bright orange boards for warm interiors.");
      building("dark_oak_planks", class_1802.field_8404, 18, "Глубокий коричневый оттенок для библиотеки.", "Deep brown timber for your library.");
      building("mangrove_planks", class_1802.field_37507, 18, "Красная древесина для выразительных деталей.", "Red timber for expressive details.");
      building("bamboo_planks", class_1802.field_40213, 18, "Лёгкий золотистый рисунок для летнего домика.", "A light golden grain for a summer cottage.");
      building("crimson_planks", class_1802.field_22031, 20, "Багровые доски: уют бывает и в Незере.", "Crimson boards. Even the Nether deserves a cosy home.");
      building("warped_planks", class_1802.field_22032, 20, "Холодная бирюза для необычных сочетаний.", "Cool turquoise for unusual combinations.");
      building(
         "terracotta", class_1802.field_8260, 18, "Матовая терракота для стен и цветовых переходов.", "Matte terracotta for walls and subtle colour shifts."
      );
      building("black_concrete", class_1802.field_8704, 18, "Глубокий чёрный без лишнего рисунка.", "Deep black without a busy pattern.");
      building("purple_concrete", class_1802.field_8411, 18, "Фиолетовый акцент для любимой комнаты.", "A purple accent for your favourite room.");
      building("pink_concrete", class_1802.field_8127, 18, "Нежный розовый для светлых интерьеров.", "Soft pink for bright interiors.");
      building("cyan_concrete", class_1802.field_8637, 18, "Бирюзовые стены для мастерской будущего.", "Cyan walls for a workshop of the future.");
   }

   private static void netherite() {
      show(
         offer(
            "netherite_pick",
            class_1802.field_22024,
            1,
            448,
            bQ.TOOLS,
            "Незеритовая кирка без чар. Готова к большой шахте.",
            "An unenchanted netherite pickaxe, ready for a serious mine."
         )
      );
      show(
         offer(
            "netherite_axe",
            class_1802.field_22025,
            1,
            432,
            bQ.TOOLS,
            "Прочный топор для больших запасов древесины.",
            "A sturdy axe for serious timber supplies."
         )
      );
      show(
         offer(
            "netherite_shovel",
            class_1802.field_22023,
            1,
            400,
            bQ.TOOLS,
            "Лопата для участка, который давно пора выровнять.",
            "A shovel for that plot you have been meaning to level."
         )
      );
      show(
         offer(
            "netherite_hoe",
            class_1802.field_22026,
            1,
            400,
            bQ.TOOLS,
            "Незеритовая мотыга для большой фермы и сбора листвы.",
            "A netherite hoe for a large farm and harvesting leaves."
         )
      );
      show(
         offer(
            "netherite_sword",
            class_1802.field_22022,
            1,
            480,
            bQ.GEAR,
            "Незеритовый меч. Зачарование выберете сами.",
            "A netherite sword. Choose your own enchantments."
         )
      );
      show(
         offer(
            "netherite_helmet",
            class_1802.field_22027,
            1,
            480,
            bQ.GEAR,
            "Шлем без чар, готовый к вашей наковальне.",
            "An unenchanted helmet, ready for your anvil."
         )
      );
      show(
         offer(
            "netherite_chestplate",
            class_1802.field_22028,
            1,
            640,
            bQ.GEAR,
            "Незеритовый нагрудник для серьёзных вылазок.",
            "A netherite chestplate for serious adventures."
         )
      );
      show(
         offer("netherite_leggings", class_1802.field_22029, 1, 592, bQ.GEAR, "Прочные поножи для полного комплекта.", "Sturdy leggings to complete your set.")
      );
      show(
         offer(
            "netherite_boots",
            class_1802.field_22030,
            1,
            448,
            bQ.GEAR,
            "Незеритовые ботинки. Берегите ноги в дальнем пути.",
            "Netherite boots. Take care of your feet on long journeys."
         )
      );
   }

   private static void rare() {
      show(
         offer(
            "elytra",
            class_1802.field_8833,
            1,
            640,
            bQ.RARE,
            "Крылья. Город края всё ещё отдаёт их бесплатно тем, кто дошёл ногами.",
            "Wings. An End city still gives them free to anyone who walks there."
         )
      );
      show(
         offer(
            "totem",
            class_1802.field_8288,
            1,
            176,
            bQ.RARE,
            "Тотем. Один раз прощает. Второй раз уже читает вам нотацию.",
            "A totem. It forgives once. The second time it starts a lecture."
         )
      );
      show(
         offer(
            "star",
            class_1802.field_8137,
            1,
            768,
            bQ.RARE,
            "Звезда Незера. Визер обходится дешевле, если у вас есть три черепа и нервы.",
            "A nether star. The wither is cheaper if you have three skulls and the nerve."
         )
      );
      show(
         offer(
            "shell",
            class_1802.field_8815,
            1,
            128,
            bQ.RARE,
            "Панцирь. Второй для сундука лежит такой же строкой. Мы не делаем комплектов.",
            "A shell. The second one for a box is the same line again. We do not bundle."
         )
      );
      show(
         offer(
            "gapple",
            class_1802.field_8367,
            1,
            288,
            bQ.RARE,
            "Яблоко, которое слишком золотое для обычной полки. Кусается в инвентаре само.",
            "An apple too golden for the ordinary shelf. It gleams even inside the inventory."
         )
      );
      show(
         offer(
            "netherite",
            class_1802.field_22020,
            1,
            256,
            bQ.RARE,
            "Слиток незерита. Обломки рядом выходят хлопотнее. Здесь вы платите за чужие хлопоты.",
            "A netherite ingot. Scraps next door are more of a chore. Here you pay for someone else's."
         )
      );
      show(
         offer(
            "heart",
            class_1802.field_8207,
            1,
            176,
            bQ.RARE,
            "Сердце моря. В пути тихо булькало. Курьер клянётся, что это нормально.",
            "A heart of the sea. It gurgled in transit. The courier swears that is normal."
         )
      );
      show(
         offer(
            "nametag",
            class_1802.field_8448,
            1,
            48,
            bQ.RARE,
            "Бирка. Библиотекарь напишет дешевле. Наша уже ни о ком не спрашивает.",
            "A name tag. The librarian writes one for less. Ours has stopped asking who."
         )
      );
      show(
         offer(
            "saddle",
            class_1802.field_8175,
            1,
            32,
            bQ.RARE,
            "Седло. Кожевник отдаёт за шесть. Мы добавляем телепорт и чувство, что вас торопят.",
            "A saddle. The leatherworker takes six. We add a teleport and a sense of hurry."
         )
      );
      show(
         offer(
            "compass",
            class_1802.field_38747,
            1,
            112,
            bQ.RARE,
            "Компас восстановления. Показывает место, о котором вы пожалеете, что спросили.",
            "A recovery compass. It points at the place you will wish you had not asked about."
         )
      );
   }

   public static List<bR> all() {
      return List.copyOf(BY_ID.values());
   }

   private static void gear() {
      show(
         offer(
            "sword",
            class_1802.field_8802,
            1,
            84,
            bQ.GEAR,
            "Без зачарований, зато сразу в руке. Оружейник качает головой отсюда не слышно.",
            "No enchantments, but it is already in your hand. The weaponsmith's sigh does not ship."
         )
      );
      show(
         offer(
            "helmet",
            class_1802.field_8805,
            1,
            24,
            bQ.GEAR,
            "Садится на голову телепортом. Если сидит криво, это уже ваша голова.",
            "Lands on your head by teleport. If it sits crooked, that is the head."
         )
      );
      show(
         offer(
            "chest",
            class_1802.field_8058,
            1,
            40,
            bQ.GEAR,
            "Житель продаст зачарованный дешевле. Мы продаём тишину: ни кафедры, ни лектория.",
            "A villager sells an enchanted one for less. We sell the quiet: no lectern, no waiting."
         )
      );
      show(
         offer(
            "legs",
            class_1802.field_8348,
            1,
            36,
            bQ.GEAR,
            "Поножи прибывают уже на вас. Оферта считает это комплиментом.",
            "The leggings arrive already on you. The offer considers this a compliment."
         )
      );
      show(
         offer(
            "boots",
            class_1802.field_8285,
            1,
            21,
            bQ.GEAR,
            "Пара ботинок. Второй не уехал в другой чанк. Мы проверяли дважды.",
            "A pair. The second boot did not leave for another chunk. We checked twice."
         )
      );
      show(
         offer(
            "shield",
            class_1802.field_8255,
            1,
            28,
            bQ.GEAR,
            "Держит удар. Не держит любопытство. Это разные услуги.",
            "It holds a blow. It does not hold curiosity. Those are different services."
         )
      );
      show(
         offer(
            "bow",
            class_1802.field_8102,
            1,
            32,
            bQ.GEAR,
            "Лук без стрел — это настроение. Стрелы лежат строкой ниже и стоят отдельно.",
            "A bow without arrows is a mood. The arrows are the next line and cost extra."
         )
      );
      show(
         offer(
            "arrows",
            class_1802.field_8107,
            64,
            16,
            bQ.GEAR,
            "Шестьдесят четыре аргумента. Лучник в деревне отдаст их почти даром. Мы — нет.",
            "Sixty-four arguments. The village fletcher nearly gives them away. We do not."
         )
      );
   }

   private static void show(bR offer) {
      VISIBLE.add(offer);
      BY_ID.put(offer.id, offer);
   }
}
