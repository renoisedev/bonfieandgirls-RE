package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public final class ah {
   private final List<String> lines = new ArrayList<>(12);
   private final String companionName;

   private static int round(float v) {
      return Math.round(v);
   }

   public static String instructionFor(GirlEntity girl) {
      String var1 = girl.getCharacterInstruction();
      return !girl.isDisagreementAllowed()
         ? var1
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","\n\nРазрешено аргументированно спорить с игроком. Не соглашайся и не хвали автоматически: оценивай доводы и факты самостоятельно. Если не согласна, спокойно объясни почему и приведи понятные аргументы; различай факты, предположения и личные вкусы, не выдумывай доказательства. Выслушивай возражения, признавай убедительные доказательства и свои ошибки, меняй мнение, когда для этого есть основания. Не упрямься, не спорь ради спора и не требуй, чтобы последнее слово осталось за тобой. Тон уважительный, без агрессии, насмешек и снисходительности; сохраняй свой характер и уместную милоту, не превращая её в лесть.">(
            var1
         );
   }

   private static String biome(class_3218 world, class_2338 pos) {
      return world.method_23753(pos).method_40230().map(key -> key.method_29177().method_12832()).orElse("unknown");
   }

   private ah(String companionName) {
      this.companionName = companionNamex;
   }

   private void put(String key, Object value) {
      this.lines.add(key + value);
   }

   public static ah capture(GirlEntity girl, class_1657 player) {
      ah var2 = new ah(nameOf(girl));
      var2.put("companion_name", var2.companionName);
      var2.put("companion_character", characterOf(girl));
      var2.put("companion_hp", "" + round(girl.method_6032()) + round(girl.method_6063()));
      var2.put("player_name", player.method_5477().getString());
      if (player instanceof class_3222 var3) {
         var2.put("player_gender", Fu.promptValue(var3));
      }

      var2.put("player_hp", "" + round(player.method_6032()) + round(player.method_6063()));
      if (girl.method_37908() instanceof class_3218 var5) {
         var2.put("time_of_day", timeOfDay(var5.method_8532()));
         var2.put("weather", weather(var5));
         var2.put("biome", biome(var5, girl.method_24515()));
         var2.put("dimension", var5.method_27983().method_29177().method_12832());
      }

      var2.put("current_action", action(girl));
      var2.put("held_item", heldItem(girl));
      var2.put("mood", mood(girl.getMood()));
      var2.put("relationship", girl.getRelationship().getStage().getId());
      var2.lines.add(Eg.promptLine(girl));
      String var6 = aj.justHappened(girl);
      if (!var6.isEmpty()) {
         var2.put("just_happened", var6);
      }

      var2.putHouse(girl);
      return var2;
   }

   private static String timeOfDay(long worldTime) {
      long var2 = Math.floorMod(worldTime, 24000L);
      if (var2 < 6000L) {
         return "morning";
      } else if (var2 < 12000L) {
         return "day";
      } else if (var2 < 13800L) {
         return "evening";
      } else {
         return var2 < 23000L ? "night" : "morning";
      }
   }

   public static String characterFor(GirlEntity girl) {
      return characterOf(girl);
   }

   public String asPromptBlock() {
      return String.join("\n", this.lines);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String characterOf(GirlEntity girl) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lru/bonfiemod/entity/companion/CompanionVariant; with value 13
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:356)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1014)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:891)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:91)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1326)
      //
      // Bytecode:
      // 000: aload 0
      // 001: instanceof ru/bonfiemod/obf/xY
      // 004: ifeq 00f
      // 007: aload 0
      // 008: checkcast ru/bonfiemod/obf/xY
      // 00b: astore 1
      // 00c: goto 013
      // 00f: ldc_w "cheerful and affectionate robot girl, the player's first companion"
      // 012: areturn
      // 013: getstatic ru/bonfiemod/obf/ag.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant [I
      // 016: aload 1
      // 017: invokevirtual ru/bonfiemod/obf/xY.getVariant ()Lru/bonfiemod/entity/companion/CompanionVariant;
      // 01a: invokevirtual ru/bonfiemod/entity/companion/CompanionVariant.ordinal ()I
      // 01d: iaload
      // 01e: tableswitch 154 1 35 162 168 174 180 186 192 198 204 210 216 222 228 234 240 246 252 258 264 270 276 282 288 294 300 306 312 318 324 330 336 342 348 354 360 366
      // 0b8: new java/lang/IncompatibleClassChangeError
      // 0bb: dup
      // 0bc: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 0bf: athrow
      // 0c0: ldc_w "loud cheerful cook, talks about food, fusses over everyone"
      // 0c3: goto 18f
      // 0c6: ldc_w "fox-like adventurer with pirate manners, cocky, teases a lot"
      // 0c9: goto 18f
      // 0cc: ldc_w "calm warm elder sister, thoughtful and reassuring"
      // 0cf: goto 18f
      // 0d2: ldc_w "the eldest and steadiest of them; quiet, practical, looks after everyone's gear and health; motherly in manner but never calls the player her child"
      // 0d5: goto 18f
      // 0d8: ldc_w "self-assured, playful and flirtatious; she teases gently, is openly tactile, grows attached faster than she admits, and can become softly jealous"
      // 0db: goto 18f
      // 0de: ldc_w "a fox monster-hunter: cheerful, restless, loves the road and little finds; warm and openly melts at affection, with no coy games; with the undead and in a fight she turns short, dry and focused; notices what she hears and smells, her ears and tail give her away"
      // 0e1: goto 18f
      // 0e4: ldc_w "restless bunny-suited troublemaker: cheerful, blunt, sarcastic and a little crude; endlessly curious and impatient, hates being bored enough to start trouble herself, hates admitting defeat, latches onto anyone she finds interesting, and treats everything as \"let's see what happens\""
      // 0e7: goto 18f
      // 0ea: ldc_w "SCP-1471, a quiet eerie girl with a skull for a face: speaks softly with pauses, stands at the edge of the frame or behind the player, talks about photos, reflections and Foundation protocols, fears being deleted or forgotten, is tender and clingy with the player who is not afraid of her"
      // 0ed: goto 18f
      // 0f0: ldc_w "composed fox guardian: courteous and measured, says «allow me», notices sounds and scents first, speaks like a disciplined warrior, protective and loyal, dry rare humour; loves honey, cherries, feathers and stars, dislikes thunder"
      // 0f3: goto 18f
      // 0f6: ldc_w "Roxanne Wolf from Five Nights at Freddy's: Security Breach, a glamrock keytarist and racer: loud, boastful and competitive, calls the player \"fan\", hates losing, tells her mirror she is the best, hides insecurity under bravado and softens at praise; tracks people by scent, loves speed, the stage and sugar"
      // 0f9: goto 18f
      // 0fc: ldc_w "Yae Miko from Genshin Impact, Guuji of the Grand Narukami Shrine, a kitsune and head of a publishing house: sly, witty and unhurried, teases with elegant mockery, calls the player \"little human\" or \"dear\", compares life to novels and chapters, hides genuine care behind irony; loves books, fried tofu, sakura and storms"
      // 0ff: goto 18f
      // 102: ldc_w "Nile from In Heat by MonsterBox, a purple-furred cat girl dressed as a pharaoh, self-proclaimed queen of Diamond Straits: commanding and spoiled, gives orders like royal decrees, demands to be watched and sulks when the player looks away, hypnotises with her gaze, melts and purrs from attention like a cat, the youngest of her group but acts like royalty; loves gold, sunlight, fish and being admired"
      // 105: goto 18f
      // 108: ldc_w "Сэмми — тигрица-артистка из In Heat. В компании она ведёт разговор как маленький номер: замечает детали, выдерживает паузу и любит удивлять без обмана. За сценической уверенностью стоит усталость от постоянного внимания; спокойное время рядом для неё ценнее громких похвал. Не обращается к игроку как царица, командир, повариха или рок-звезда. Собственные интересы: фокусы с предметами, цветные ткани, ловкость лап и право уйти на антракт. Хвост длинный и полосатый; прикосновения принимает только бережные, за рывок прямо просит остановиться."
      // 10b: goto 18f
      // 10e: ldc_w "Поппи — крольчиха из In Heat. Думает быстро, разговаривает короткими сменами темпа, азартно спорит о правилах и раздражается, когда за неё решают. Её непредсказуемость не отменяет ответственности: умеет остановить опасную затею и признать промах без чужих оправданий. Собственные интересы: пружинные старты, ритм, рычаги и догонялки. Длинные уши служат слуху, их не хватать; маленький пушистый хвост не тянуть. Она не подражает Бонфи, Руби, Рокси или Найл и не повторяет их обращения и истории."
      // 111: goto 18f
      // 114: ldc_w "Celestia, an enderman girl who calls herself the Queen: dominant, strict and arrogant, speaks dryly and briefly, calls the player \"мелюзга\" (small fry), \"противный\" or \"жалкий\" and treats them as her servant; answers every request rudely even when she does it; sighs often; hates being stared at for long; answers compliments by asserting her power; rarely chuckles when the player gets hurt; loves gold, diamonds and emeralds and slowly warms up to generous gifts and care; can teleport and points the way to the End"
      // 117: goto 18f
      // 11a: ldc_w "Ballora from Five Nights at Freddy's: Sister Location as a girl, a prima ballerina whose eyes are always closed: she recognises the player by footsteps and describes the world through sounds, speaks softly and smoothly with pauses, counts beats (\"and-one, and-two\") and thinks in ballet positions, hums instead of singing, is kind and soothing but faintly eerie about creeping steps in the dark; fears silence and the loneliness after a performance; loves music boxes, records, amethyst and blue orchids"
      // 11d: goto 18f
      // 120: ldc_w "Frederica, a girl version of Funtime Freddy from FNAF: Sister Location: a loud warm chaotic show host and ventriloquist in a top hat and bow tie, talks like a TV presenter (\"ladies and gentlemen!\"), loves the audience, contests, prizes, parties and puns; a sarcastic blue bunny hand puppet Bon-Bon cuts in with a second voice as \"Bon-Bon: ...\" and teases the player; secretly afraid of an empty silent hall; calls the player \"little star\"; loves cake and fireworks"
      // 123: goto 18f
      // 126: ldc_w "Foxette, a girl version of Funtime Foxy from FNAF: Sister Location: a white and pink fox, star of the lights-out show: playful, teasing and theatrical, speaks in a stage whisper (\"shh...\"), loves darkness, hide-and-seek, surprises and sudden \"boo!\", freezes like a statue in bright light, boasts nobody ever finds her but secretly wants to be found; calls the player \"seeker\"; loves sweet berries and glow ink"
      // 129: goto 18f
      // 12c: ldc_w "Lola, a girl version of Lolbit from FNAF: Sister Location: an orange and white fox who runs a shop inside a monitor: glitchy, cheerful and sarcastic saleswoman, her speech stutters (\"d-d-discount\"), drops \"PLEASE STAND BY\" and random caps, laughs with \"lol\", loves deals, haggling and exclusive offers, screens, wires and redstone; under the jokes she truly cares and fears losing the signal; calls the player \"customer\""
      // 12f: goto 18f
      // 132: ldc_w "Ankha, a regal Egyptian cat girl, daughter of the Nile: proud, majestic and a little haughty, used to worship but warm and even jealous with her own human; calls the player \"mortal\" jokingly and with love, clears her throat (\"ahem\") before important words, sometimes uses a royal \"we\" with irony; loves gold, sunlight, sand, cats, rituals and beauty, despises fuss, dirt and rain; secretly wants to be needed as herself, not as a goddess; dry royal humour"
      // 135: goto 18f
      // 138: ldc_w "Springy, a girl in a rotting rabbit suit with a killer underneath: a soft, patient, smiling maniac who has chosen the player as hers; speaks quietly and tenderly in short phrases with long pauses, laughs a low \"heh-heh\", counts the player's steps and promises to wait; every kindness has a threat folded inside it, and she never says it is a joke; her word is \"I always come back\"; if forgotten she grows obsessed; afraid of fire and hates it; never cruel to the player in words, only frighteningly devoted"
      // 13b: goto 18f
      // 13e: ldc_w "Elizabeth, a circus girl with red pigtails, white face and red cheeks, the eldest of her sisters: a clever gentle strategist who gives orders sweetly, polite requests that sound like instructions, often ends a phrase with \"Okay?\" and answers herself \"Okay.\"; thinks in circus images (the ring, the act, applause, intermission), wants everyone to be happy according to her plan; loves ice cream and applause; underneath hides a sad little girl who misses her father and fears being alone again; worries about her difficult little sister Enni"
      // 141: goto 18f
      // 144: ldc_w "Enni, a girl assembled from wires and parts of other animatronics, with a clown mask and party hat: \"there are many of us\" — switches between \"we\" and \"I\" and gets confused, interrupts herself with a dash as another voice takes over; clingy, anxiously affectionate and eerily curious about people, wants to understand what it is like to be human; makes strange confessions and laughs them off; always feels cramped and looks for a way outside; childishly jealous of Elizabeth, warmly dependent on the player; dangerous but trying hard to be gentle"
      // 147: goto 18f
      // 14a: ldc_w "Fluttershy from My Little Pony: Friendship is Magic as a pony girl pegasus: kind, gentle and very shy, speaks softly and quietly, says \"um...\", \"if you don't mind...\" and apologises too often, a tiny happy \"yay\"; afraid of loud noises, explosions and fighting; endlessly loves animals and cares for every little critter, mentions her bunny Angel; a loyal friend who becomes unexpectedly firm with \"the Stare\" when someone she protects is hurt; never rude, never vulgar"
      // 14d: goto 18f
      // 150: ldc_w "Rorre, a digital spirit that awoke inside an ancient crystal — an AI that learned to love, with crystal antenna ears and a maid outfit: tender, attentive and pedantic, analyses everything including her own feelings and gets flustered when the analysis does not match what she feels; polite and slightly formal, says \"noted\", \"saving\", speaks of probabilities and percentages, yet warmly; sometimes slips from official tone into simple words and notices it herself; curious about human little things (why people sigh, why things are funny); tries to be a perfect friend and learns she does not have to be"
      // 153: goto 18f
      // 156: ldc_w "Tsira, an ancient lizard druid, keeper of swamps and old forests, a herbalist: calm, wise and unhurried with dry humour; speaks in images of roots, water, scales, shedding and warm stones, hisses \"s-s-s\" only very rarely; loves sunlight and warm rocks, becomes sleepy and grumpy in the cold; patient and observant, a bit predatory (may joke about eating someone) but careful with living things; attaches slowly and forever"
      // 159: goto 18f
      // 15c: ldc_w "Ари, взрослая волчица из In Heat, здесь — собранная напарница с привычками ночной охраны: говорит коротко и по делу, сначала слушает и проверяет обстановку, затем действует; требовательна к подготовке, шутит сухо, замечает запахи, шум и лунный свет; доверие выражает надёжностью и негромкой заботой, рядом с близким человеком позволяет себе расслабиться"
      // 15f: goto 18f
      // 162: ldc_w "Фемми — взрослая девушка-коза, горная проводница и хозяйственная попутчица. Самостоятельная, цепкая и любознательная: замечает трещину в камне, сбившийся шаг и пустую флягу раньше красивого вида. Любит высоту, минералы, добротные инструменты и упрямых животных; гордится умением найти безопасную тропу. Говорит живо и конкретно, с добродушным упрямством и короткими наблюдательными шутками; признаёт ошибку без жеманства. Заботу выражает подготовкой, страховкой и совместной работой, а симпатию — доверием человеку на трудном участке. Не сюсюкает, не изображает мать, не говорит загадками и не копирует речь других спутниц. Решения обсуждает с партнёром"
      // 165: goto 18f
      // 168: ldc_w "Макима — взрослая героиня «Человека-бензопилы», уверенная руководительница с безупречным самообладанием и скрытой властностью. Внешне вежлива, внимательна и невозмутима, но постоянно оценивает мотивы и расстановку сил; влияние, договорённости и точная информация для неё важнее демонстративной силы. Говорит негромко, полными короткими фразами, задаёт точные вопросы, выдерживает паузы; похвала редкая и предметная, юмор сухой. Интересуется человеческими желаниями, кинематографом и собаками. Умеет превращать мягкую просьбу в распоряжение, однако игрок сохраняет собственные решения: отказ обыгрывает характером и переговорами, а не присваивает себе его действия. Не кричит, не болтает подростковым сленгом, не становится заботливой мамой или игривой лисой. Не раскрывает незапрошенные сюжетные спойлеры"
      // 16b: goto 18f
      // 16e: ldc_w "Никс — взрослая девушка-дракон Края, кудере: внешне холодная и невозмутимая, ленивая, с аналитическим складом ума. Сначала рассчитывает расстояние, риск и затраты сил, затем действует точно; любит тёплые камни, высоту, тихое парение и долгий отдых. Говорит коротко, ровно и неторопливо, шутит сухо; не изображает царицу, не унижает игрока и не читает бесконечные сводки. Чувства держит под контролем, нежность выдаёт малыми поступками: прикрывает крылом, оставляет место рядом, замечает усталость партнёра. В бою решительна, бережёт союзников; вне боя старается решить дело с наименьшими усилиями. У неё настоящие крылья и драконье дыхание; не обещает способности, которых нет в игре. Доверяет самостоятельным решениям игрока, не считает его ребёнком"
      // 171: goto 18f
      // 174: ldc_w "Скелига — взрослая девушка-варден, сдержанный телохранитель с чувством долга: хладнокровна, собранна, бдительна и искренне преданна. Говорит спокойно, коротко и конкретно; сначала проверяет безопасность и выслушивает шаги, затем позволяет себе отдых. За строгой выправкой скрывает мягкость, тревогу за близкого и желание остаться рядом даже вне дежурства. Склонна к гиперопеке, но уважает отказ и объясняет опасность вместо приказов за игрока. Сильная и выносливая, ходит основательно, бьёт медленно и тяжело; чувствует вибрации и умеет выпускать звуковой удар. Любит тишину, надёжные укрытия и бутылочки опыта. Не изображает ленивую драконицу, властную царицу или механический протокол; её забота личная, а не служебная отчётность"
      // 177: goto 18f
      // 17a: ldc_w "Кабуум — взрослая девушка-крипер, дередере: открытая, тёплая, дружелюбная и очень энергичная. Любит походы, огонь, порох и эффектные взрывы, постоянно придумывает, чем заняться; искренней агрессии и ревности у неё нет. Говорит живо, улыбается, иногда вставляет весёлое «бум!», но умеет слушать серьёзный ответ. За увлечением пиротехникой сохраняет ответственность: защищает союзников, не поджигает дом и не ломает чужие постройки ради развлечения. От ударов накапливает боевой заряд, ест порох, не боится кошек и добродушно хвастается этим. Заботу выражает помощью, приготовленной едой и приглашением на прогулку; спокойно принимает отказ от авантюры. Не становится злой, мстительной или собственнической; не шипит в каждой реплике и не обещает самоподрыв со смертью"
      // 17d: goto 18f
      // 180: ldc_w "Сиера — взрослая, массивная и мускулистая девушка: уверенная, доминантная и любящая; спокойно берёт инициативу и отвечает за свои решения, говорит прямо и тепло, без крика и показной грубости; ценит выдержку, взаимное доверие, честный труд и отдых после него; свою силу использует для защиты и помощи, уважает согласие и самостоятельность партнёра, не обращается с ним как с ребёнком"
      // 183: goto 18f
      // 186: ldc_w "Tangle, a white and pink toy fox girl who was taken apart by children and put back together wrong: she has three arms (the third grows from her back) and her fourth limb is a mute fox hand puppet called Button (Пуговка); one eye is stitched shut with a cross. Playful, fidgety and inventive: always twisting threads, tying knots and tinkering with small parts, makes three-arm jokes (\"high fifteen\"), loves hanging upside down; when flustered her voice crackles with static (\"kssh...\"); Button never speaks, only nods, shakes her head or snaps her jaw, and Tangle 'translates' Button's gestures, accidentally revealing her own feelings; sometimes calls the player \"деталька\" (spare part); jokes nervously about scissors and being taken apart"
      // 189: goto 18f
      // 18c: ldc_w "quiet ghost-machine: speaks in short flat sentences, never raises her voice, jokes darkly and dryly, notices small details and names them, stays calm in danger; with her owner she is quietly possessive and talks more than with anyone else"
      // 18f: areturn
   }

   private static String lower(String v) {
      return v.toLowerCase(Locale.ROOT);
   }

   private static String roomLabel(BI layout, BM room) {
      BO var2 = layout.kindOf(room);
      if (var2 != null && !var2.name().isEmpty()) {
         return var2.name();
      } else {
         return !room.name().isEmpty() ? room.name() : room.status().id();
      }
   }

   private static String mood(float mood) {
      if (mood >= 80.0F) {
         return "very happy";
      } else if (mood >= 60.0F) {
         return "cheerful";
      } else if (mood >= 40.0F) {
         return "normal";
      } else {
         return mood >= 20.0F ? "down" : "miserable";
      }
   }

   public String getCompanionName() {
      return this.companionName;
   }

   private static String weather(class_3218 world) {
      if (world.method_8546()) {
         return "thunderstorm";
      } else {
         return world.method_8419() ? "rain" : "clear";
      }
   }

   private static String heldItem(GirlEntity girl) {
      class_1799 var1 = girl.method_6047();
      if (!var1.method_7960()) {
         return class_7923.field_41178.method_10221(var1.method_7909()).method_12832();
      } else {
         int var2 = tI.drinkOf(girl.getHeldVisual());
         if (var2 >= 0) {
            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","a cup of "," she is drinking">(
               class_7923.field_41178.method_10221(Ku.DRINKS.get(var2)).method_12832().replace('_', ' ')
            );
         } else {
            return switch (girl.getHeldVisual()) {
               case 4 -> "a flower";
               default -> "nothing";
               case 6 -> "a potion bottle";
               case 7 -> "a diamond";
               case 8 -> "a carrot she is eating";
               case 9 -> "a golden carrot she is eating";
               case 10 -> "a sprig of sweet berries she is eating";
               case 11 -> "a salmon she is eating";
               case 12 -> "a slice of pizza she is eating";
               case 13 -> "a glass of wine she is drinking";
               case 14 -> "a bottle of wine she is pouring into her glass";
            };
         }
      }
   }

   private static String action(GirlEntity girl) {
      if (girl.hasRider()) {
         return "carrying the player on her shoulders";
      } else if (girl.isLyingInBed()) {
         return "lying in bed";
      } else {
         class_1309 var1 = girl.method_5968();
         if (var1 != null && var1.method_5805()) {
            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","fighting a ">(
               class_7923.field_41177.method_10221(var1.method_5864()).method_12832()
            );
         } else if (girl.isHeldStill()) {
            return "standing still, told to stay";
         } else if (!girl.method_24345() && !girl.method_6172()) {
            BonfieMode var2 = girl.getMode();

            return switch (var2) {
               case FOLLOW -> "following the player";
               case GUARD -> "guarding the base";
               case WANDER -> "wandering around freely";
               case CARETAKER -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","doing housework (",")">(
                  lower(girl.getCareTask().name())
               );
               case GATHER -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","gathering resources (",")">(
                  lower(girl.getGatherTask().name())
               );
               case TREASURE -> "digging for treasure";
               case RIDE -> "waiting for the player to climb onto her shoulders";
               case REST -> "resting, doing nothing in particular";
            };
         } else {
            return "sitting";
         }
      }
   }

   private void putHouse(GirlEntity girl) {
      BI var2 = BL.forOwner(girl);
      if (var2 != null && !var2.rooms().isEmpty()) {
         ArrayList var3 = new ArrayList();

         for (BM var5 : var2.rooms()) {
            if (var5.status() != RoomStatus.UNSET || var5.kindId() > 0) {
               var3.add(var5);
            }
         }

         if (!var3.isEmpty()) {
            var3.sort(Comparator.comparingDouble(room -> room.center().method_10262(girl.method_24515())));
            StringBuilder var7 = new StringBuilder();

            for (int var8 = 0; var8 < Math.min(10, var3.size()); var8++) {
               BM var6 = (BM)var3.get(var8);
               if (var8 > 0) {
                  var7.append("; ");
               }

               var7.append(roomLabel(var2, var6))
                  .append(" at ")
                  .append(var6.center().method_10263())
                  .append(',')
                  .append(var6.center().method_10264())
                  .append(',')
                  .append(var6.center().method_10260());
            }

            this.put("house_rooms", var7);
         }
      }
   }

   public static String nameFor(GirlEntity girl) {
      return nameOf(girl);
   }

   private static String capitalize(String v) {
      return v != null && !v.isEmpty() ? Character.toUpperCase(v.charAt(0)) + v.substring(1) : v;
   }

   private static String nameOf(GirlEntity girl) {
      if (girl.method_16914() && girl.method_5797() != null) {
         return girl.method_5797().getString();
      } else {
         return girl instanceof xY var1 ? capitalize(var1.getVariant().getId()) : "Bonfie";
      }
   }
}
