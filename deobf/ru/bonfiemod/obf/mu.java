package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5481;

public final class mu {
   private final Set<String> subscribed;
   private int toastTicks;
   private boolean narrow;
   private static final String BOOSTY = "https://boosty.to/dragodast/showcase";
   private static final class_2960 COVER_CRAFT = id("cover_craft_v1.png");
   private String temperDraft;
   private static final class_2960 COVER_TUBE = id("cover_tube_v2.png");
   private static final class_2960 WM_VZHIK = id("wm_vzhik.png");
   private static final class_2960 WM_DRAGO = id("wm_drago.png");
   private boolean watchingVideo;
   private static final class_2960 COVER_SEE = id("cover_archive_v2.png");
   private boolean formLive;
   private static final class_2960 WM_TUBE = id("wm_tube.png");
   private int noraClicks;
   private static final class_2960 STICKER = id("rabbit_v2.png");
   private int scrollThumbH;
   private static final mp[] ARTICLES = new mp[]{
      new mp(
         "С улицы",
         "From the street",
         "see",
         new String[]{
            "Третью неделю стою напротив двери и делаю вид, что жду автобус. Автобус здесь не ходит.",
            "На стекле бумажка: технический простой. Чернила выцвели раньше, чем я к ним привык. Или я просто смотрю слишком часто.",
            "Клуб называется «Френни». Для гостей он закрыт. Я не гость, и меня всё равно не пустили, так что разница пока книжная.",
            "Это не отчёт. Отчёт просят подписать, а подписывать мне нечего, кроме собственных догадок и одной плёнки, которая обрывается на вдохе.",
            "Пишу с тротуара. За это время тротуар не стал ближе к двери, хотя я честно стоял.",
            "~если ты читаешь это изнутри, ты уже дальше меня"
         },
         new String[]{
            "Third week standing across from the door, pretending I am waiting for a bus. No bus runs here.",
            "A note on the glass: technical downtime. The ink faded before I got used to it. Or I have just been staring too long.",
            "The club is called Frenni. Closed to guests. I am not a guest, and they still would not let me in, so the difference is academic for now.",
            "This is not a report. Reports want a signature, and I have nothing to sign except my own guesses and one tape that cuts off on an inhale.",
            "I write from the pavement. The pavement has not moved any closer to the door, and I did stand there.",
            "~if you are reading this from inside, you are already further along than I am"
         }
      ),
      new mp(
         "Пожар",
         "The fire",
         "fire",
         new String[]{
            "Мне сказали «восьмидесятые», будто этого хватает. Потом нашлась газетная кромка. На кромке читается год: 1987.",
            "С одной стороны кромка обгорела. С другой кто-то аккуратно оторвал заголовок. Аккуратность пугает больше огня.",
            "Говорят, зал выгорел. Говорят, люди погибли. Говорят разное про то, кто успел выйти. Акта у меня нет. Если чужой акт и был, в открытый карман его не положили.",
            "Есть версия злее, и она не выходит из головы. Что огонь пришёл уже в пустой зал и закрыл вопрос, а не открыл его. Доказать нечем. Выбросить тоже нечем.",
            "@fire",
            "Подпись к снимку не ставил. На обороте дата стёрта ногтем, и стёрли её не вчера.",
            "Вместе с кромкой сунули накладную. На ней выведено 1987 и зачёркнут отдел. Какой отдел, не разобрать. Сумму не переписываю: для пожара она слишком круглая, для канцелярии слишком большая."
         },
         new String[]{
            "They told me the eighties, as if that were enough. Then a newspaper edge turned up. The edge still has a year on it: 1987.",
            "One side of the edge is burned. On the other, someone tore the headline off neatly. The neatness scares me more than the fire.",
            "People say the hall burned. People say people died. People disagree about who got out. I have no record. If someone else's record exists, it was not left where I could pick it up.",
            "There is a meaner version and it will not leave. That the fire arrived in a hall that was already empty, and closed a question instead of opening one. Nothing proves it. Nothing throws it out either.",
            "@fire",
            "I did not caption the picture. The date on the back is scratched off with a nail, and not yesterday.",
            "The edge came with an invoice. Someone wrote 1987 on it and crossed out a department. Which department, I cannot read. I am not copying the sum. It is too round for a fire and too large for a clerk."
         }
      ),
      new mp(
         "Старые имена",
         "Old names",
         "scorch",
         new String[]{
            "Не на афише. В разговорах. Четыре имени, и я сверял их по буквам: люди любят дослышать знакомое и успокоиться.",
            "Фредина. Боннита. Фрекса. Чика.",
            "На нынешней вывеске их нет. Боннита не становится той, кто висит сейчас, как бы ни хотелось рифмы. Фрекса не Фекса. Чика не Чику. Фредина не Френни.",
            "У ларька шепнули, что эти четверо сгорели. На следующий день у того же ларька, другим ртом, шепнули, что их сняли раньше, а пожар только расписался на пустых гримёрках.",
            "Ларьку я больше не верю. Имена пока не вычёркиваю. Вычеркнуть легко, вернуть на бумагу уже стыдно.",
            "Если вам скажут, что вывеску просто переписали, а люди те же, попросите показать старую. Её не покажут. Это ещё не доказательство. Это уже привычка города."
         },
         new String[]{
            "Not on the bill. In conversation. Four names, and I checked them letter by letter, because people love to hear a familiar one and relax.",
            "Fredina. Bonnita. Frexa. Chica.",
            "None of them is on the bill that hangs now. Bonnita does not become the one up there, however nicely it rhymes. Frexa is not Fexa. Chica is not Chiku. Fredina is not Frenni.",
            "At the kiosk someone whispered that those four burned. The next day, same kiosk, different mouth, someone whispered they were taken down earlier and the fire only signed the empty dressing rooms.",
            "I do not believe the kiosk anymore. I am not striking the names yet. Striking is easy. Putting them back later feels cheap.",
            "If someone tells you the bill was merely rewritten and the people are the same, ask to see the old one. They will not. That is not proof yet. It is already a habit of this town."
         }
      ),
      new mp(
         "1992",
         "1992",
         "see",
         new String[]{
            "В 1992 году компания открыла зал заново. Новые лица, свежая краска, коридор, который краска не вполне закрыла.",
            "Старые имена на новую афишу не перенесли. Так обновляют меню. Так хоронят составы. Так делают и то и другое в один вечер, а потом обижаются, если спросить, что именно.",
            "Мне говорили, что новые держатся так, будто помнят зал, в котором их не было. Это байка. Байки я вычёркиваю, а они к утру снова на полях, и почерк уже мой.",
            "Странности не кончились в ночь открытия. Я проверял по году. Год спокойно смотрит в ответ и ничего не объясняет. Годы так умеют.",
            "Компания на этом не остановилась. Я тоже не остановился, хотя тротуар уже выучил мои ботинки.",
            "@scorch"
         },
         new String[]{
            "In 1992 the company opened the hall again. New faces, fresh paint, a corridor the paint did not quite cover.",
            "The old names were not carried onto the new bill. That is how you update a menu. That is how you bury a cast. That is how you do both in one evening and then take offense if someone asks which.",
            "I was told the new ones carry themselves as if they remember a hall they were never in. That is a story. I cross stories out, and by morning they are back in the margin, in what is already my handwriting.",
            "The strangeness did not end on opening night. I checked it against the year. The year looks back calmly and explains nothing. Years are good at that.",
            "The company did not stop there. Neither did I, though the pavement has learned my boots.",
            "@scorch"
         }
      ),
      new mp(
         "Ночные",
         "Night work",
         "scorch",
         new String[]{
            "Не каждый, кто выходил на ночную смену, вернулся к завтраку. Это предложение я могу оставить. Следующее вымарало само себя.",
            "|",
            "Кто сторожит ночь сейчас, в лист не кладу. Такое в открытом деле становится уликой против того, кто писал, и против того, кого он ещё не видел.",
            "Рядом с простым висит объявление о ночном стороже. Единственная живая фраза, которую клуб сказал городу за долгое время. Зачем она понадобилась, дверь не рассказывает.",
            "Плёнку нашёл не внутри. Ящик забытых вещей у чёрного хода, а ход заперт с той стороны, куда меня не зовут.",
            "На ленте гул, как от плохой лампы. Потом короткий вдох. Потом тишина, будто ладонь легла на кнопку. Кто дышал, не разобрать. Кто выключил, тем более. След обязан куда-то вести. Эта лента ведёт в обрыв."
         },
         new String[]{
            "Not everyone who walked onto a night shift made it back for breakfast. I can leave that sentence. The next one crossed itself out.",
            "|",
            "I am not writing down who watches the night now. In an open file that becomes evidence against the person who wrote it, and against someone he has not seen.",
            "Next to the downtime notice hangs a call for a night guard. The only living sentence the club has said to the town in a long while. The door will not say why it was needed.",
            "I did not find the tape inside. A lost-and-found box by the back door, and the door is locked from the side I am not invited to.",
            "On the tape, a hum like a bad lamp. Then a short inhale. Then silence, as if a palm covered the button. I cannot tell who breathed. Even less who switched it off. A trail is supposed to lead somewhere. This one leads off a cut."
         }
      ),
      new mp(
         "Золотой шёпот",
         "A golden whisper",
         "gold",
         new String[]{
            "Про золотого медведя говорят шёпотом, и шёпот каждый раз из другого кармана.",
            "Первая версия: костюм, который не попал на афишу. Слишком заметный, слишком дорогой, слишком не к тому залу. Его вычеркнули из описи раньше, чем дошили.",
            "Вторая: блик. Камера ловит лампу и рисует шерсть там, где шерсти нет. Я смотрел, пока кадр не распался на квадраты. Лица от этого не прибавилось.",
            "Третью версию я не люблю, поэтому она здесь. Что в зале остался кто-то, кого нет ни в штате того пожарного года, ни в штате девяносто второго. В обеих описях такого экспоната нет. Вторая, правда, могла сгореть не целиком. На этом месте у меня кончаются честные слова.",
            "@gold",
            "Кадр без подписи. Кто на нём, я не говорю даже себе, когда перечитываю.",
            "~голди",
            "Слово стоит на полях. Почерк мой и не мой сразу. Я его не ставил. Клички нет в ведомости. Ведомость я сверял дважды и злился оба раза.",
            "В обрывке страховки оплачен «медведь», без какого именно. Может, это тот же шёпот. Может, два разных вранья одного цвета. Мне хватает обоих, и оба пока живут в этом листе."
         },
         new String[]{
            "They talk about a golden bear in a whisper, and the whisper comes from a different pocket every time.",
            "First version: a costume that never made the bill. Too visible, too expensive, wrong for that hall. Struck from the inventory before it was finished.",
            "Second: a flare. The camera catches a lamp and draws fur where there is no fur. I watched until the frame fell into squares. A face did not arrive to replace them.",
            "I dislike the third version, which is why it is here. That someone remained in the hall who is on neither the fire year's roster nor the ninety-two roster. Neither inventory has such an exhibit. The second one, to be fair, may have burned incomplete. This is where my honest words run out.",
            "@gold",
            "A frame with no caption. I do not tell even myself who is in it when I read this back.",
            "~goldie",
            "The word sits in the margin. The hand is mine and not mine at once. I did not put it there. The nickname is not on the payroll. I checked the payroll twice and got angry both times.",
            "A scrap of insurance pays for a bear, and does not say which. Maybe that is the same whisper. Maybe it is two different lies in one color. I have room for both, and both are still living on this page."
         }
      ),
      new mp(
         "Коридор",
         "The corridor",
         "scorch",
         new String[]{
            "После ремонта коридор выглядит так, будто ремонт очень спешил и не оглядывался.",
            "Краска легла на копоть и не подружилась с ней. В одном месте штукатурка вспомнила огонь и вспучилась.",
            "@scorch",
            "Обрывок страховки мне сунули в карман на остановке, не глядя в глаза. Документы так не передают. Поэтому я его и храню.",
            "На полях, уже моим почерком: золото на кадре и медведь в страховке могут быть одной строкой бюджета, которую очень хотели закрыть. Рядом приписано злее. Бюджет закрыли. Вопрос нет.",
            "|",
            "Внутрь коридора я не входил. Снимок принесли мне. Кто принёс, на обороте не подписался. Я перестал обижаться на людей без подписи. Их в этой истории больше, чем чернил."
         },
         new String[]{
            "After the repairs the corridor looks like the repairs were in a hurry and did not look back.",
            "Paint went down over soot and did not make friends with it. In one place the plaster remembered the fire and blistered.",
            "@scorch",
            "Someone put the insurance scrap in my pocket at the bus stop without meeting my eyes. That is not how documents are handed over. Which is why I kept it.",
            "In the margin, in my hand by then: the gold in the frame and the bear in the insurance may be one budget line someone badly wanted closed. A meaner note sits beside it. The budget was closed. The question was not.",
            "|",
            "I never walked into the corridor. The picture was brought to me. Whoever brought it did not sign the back. I have stopped resenting unsigned people. This story has more of them than it has ink."
         }
      ),
      new mp(
         "Поля",
         "Margins",
         "fire",
         new String[]{
            "Попасть внутрь нельзя. Я пробовал вежливо. Потом скучно. Потом просто стоял. Стоять вышло честнее всего.",
            "Дело штампую то открытым, то не закрытым. Это не игра канцелярии. Закрывать пока нечем, а открытым оно само не держится: слишком много дыр для одной печати.",
            "Если эти листы лежат на столе внутри клуба, их внёс кто-то другой. Я бы не отдал. Или отдал бы в тот день, когда дверь решит, что я имею право устать по ту сторону.",
            "Лампы за стеклом гудят той же нотой, что и плёнка. Я сверял, прислонив ухо. Стекло холодное. Нота та же. Вывода не делаю. Выводы в этом городе имеют привычку оказываться чужими.",
            "~не вслух",
            "Имена, год и золото уже написаны выше. Здесь только то, что не лезет в абзац и всё равно не даёт перевернуть лист."
         },
         new String[]{
            "There is no way in. I tried politely. Then dully. Then I just stood. Standing turned out the most honest of the three.",
            "I stamp the file open, then not closed. That is not a clerk's game. There is nothing to close it with yet, and it will not stay open on its own: too many holes for one stamp.",
            "If these pages are on a table inside the club, someone else carried them in. I would not have given them up. Or I would have, on the day the door decides I am allowed to be tired on the other side.",
            "The lamps behind the glass hum the same note as the tape. I checked with an ear against the pane. The glass is cold. The note is the same. I am drawing no conclusion. Conclusions in this town have a habit of turning out to belong to someone else.",
            "~not aloud",
            "The names, the year and the gold are already written above. This is only the part that will not fit in a paragraph and still will not let me turn the page."
         }
      )
   };
   private static final int PAPER = -15068144;
   private static final class_2583 BROWSER_STYLE = class_2583.field_24360.method_27704(new class_2960("bonfie", "browser"));
   private boolean dailyDeals;
   private mA reel;
   private static final ms[] ORDERS = new ms[]{
      new ms(
         CH.MALO_SPAWN_EGG,
         "МалО",
         "MalO",
         "Тихая спутница в оранжевом комбинезоне. Любит оставаться рядом, замечает ваше настроение и понемногу учится доверять. С ней ценнее всего те минуты, когда никуда не нужно спешить.",
         "A quiet companion in orange overalls. She notices your mood, likes staying close and gradually learns to trust. The best moments together are the ones with no need to hurry."
      ),
      new ms(
         CH.RENAMON_SPAWN_EGG,
         "Ренамон",
         "Renamon",
         "Внимательная, спокойная и удивительно тёплая, когда узнает вас поближе. Любит прогулки, умеет постоять за себя и не откажется от небольшого угощения мёдом.",
         "Attentive and calm, with a warm side that grows as you get acquainted. She enjoys walks, can take care of herself and appreciates a little honey."
      ),
      new ms(
         CH.ROXY_SPAWN_EGG,
         "Рокси",
         "Roxy",
         "Яркая гитаристка с азартом настоящей соперницы. Любит музыку, скорость и честные победы. За уверенной улыбкой — девушка, которой очень важно, чтобы вы заметили её старания.",
         "A bold guitarist with a true competitor’s spirit. She loves music, speed and a well-earned victory. Behind her confident smile is someone who hopes you notice how hard she tries."
      ),
      new ms(
         CH.MIKO_SPAWN_EGG,
         "Мико",
         "Miko",
         "Любит хороший разговор, красивые места и небольшие хитрости, от которых потом смеются оба. У неё найдётся и шутка, и вопрос, над которым захочется подумать.",
         "She enjoys good conversation, beautiful places and little tricks you can both laugh about later. Expect a joke, and perhaps a question worth thinking over."
      ),
      new ms(
         CH.NILE_SPAWN_EGG,
         "Найл",
         "Nile",
         "Гордая кошачья грация и вкус к красивым вещам. Она замечает заботу в деталях и охотно разделит с вами прогулку, если вы предложите ей что-нибудь по-настоящему любопытное.",
         "Feline grace, a proud bearing and a taste for beautiful things. She notices care in the details and enjoys a walk with someone who can offer something truly interesting."
      ),
      new ms(
         CH.SAMMY_SPAWN_EGG,
         "Сэмми",
         "Sammy",
         "Полосатая артистка, которая любит маленькие фокусы и внимательных зрителей. Может ловко отвлечь вас разговором, а после выступления предпочесть тихий вечер рядом.",
         "A striped performer who loves little tricks and an attentive audience. She may distract you with a story, then choose a quiet evening beside you after the show."
      ),
      new ms(
         CH.POPPI_SPAWN_EGG,
         "Поппи",
         "Poppi",
         "Любопытная крольчиха с длинными ушками и большой любовью к движению. Позовёт потренироваться, придумает небольшое состязание и будет искренне рада, если вы найдёте время для неё.",
         "A curious rabbit with long ears and a love of movement. She will invite you to practise, invent a friendly challenge and be delighted when you make time for her."
      ),
      new ms(
         CH.CELESTIA_SPAWN_EGG,
         "Селестия",
         "Celestia",
         "Королева Края, которая снисходит до вас — пока вы ей полезны. Строгая, властная и неравнодушная к золоту и камням; щедрость она запоминает надолго, а вот долгих взглядов не прощает.",
         "The Queen of the End, who condescends to you — as long as you are useful. Strict, imperious and fond of gold and gems; she remembers generosity for a long time, but never forgives a long stare."
      ),
      new ms(
         CH.BALLORA_SPAWN_EGG,
         "Баллора",
         "Ballora",
         "Прима-балерина, которая никогда не открывает глаз: узнаёт вас по шагам и слышит мир музыкой. Нежная и немного печальная; больше всего боится тишины, в которой кончается мелодия.",
         "A prima ballerina who never opens her eyes: she knows you by your footsteps and hears the world as music. Gentle and a little sad; what she fears most is the silence where the melody ends."
      ),
      new ms(
         CH.FFREDDY_SPAWN_EGG,
         "Фредерика",
         "Frederica",
         "Ведущая шоу в цилиндре и с куклой-зайкой на руке. Громкая, весёлая, обожает конкурсы, призы и аплодисменты — а её кукла Бон-Бон не упустит случая вас подколоть.",
         "A show host in a top hat with a bunny puppet on her hand. Loud and cheerful, she adores contests, prizes and applause — and her puppet Bon-Bon never misses a chance to tease you."
      ),
      new ms(
         CH.FFOXY_SPAWN_EGG,
         "Фоксетта",
         "Foxette",
         "Бело-розовая лиса, звезда шоу при выключенном свете. Дразнит, прячется и пугает своим «бу!»; хвастается, что её никто не находил, — но втайне очень хочет, чтобы нашли.",
         "A white and pink fox, star of the lights-out show. She teases, hides and startles you with her \"boo!\"; she boasts nobody has ever found her — but secretly hopes someone will."
      ),
      new ms(
         CH.LOLBIT_SPAWN_EGG,
         "Лола",
         "Lola",
         "Оранжевая лиса-продавщица из магазина в мониторе. Её речь сбоит, сделки у неё «эксклюзивные», а шутки — с помехами; под всем этим — забота и страх потерять связь.",
         "An orange fox saleswoman from a shop inside a monitor. Her speech glitches, her deals are \"exclusive\" and her jokes come with static; underneath it all are care and a fear of losing the signal."
      )
   };
   private static final mr[] SHOP_NOTES = new mr[]{
      new mr(
         "Катя Морозова",
         "март",
         5,
         "Купила стекло и ещё дочитывала цену, когда оно уже лежало в руке. Рука держала кружку. Где теперь кружка, вопрос к телепорту.",
         "Bought the glass and was still reading the price when it was already in my hand. The hand had been holding a mug. Where the mug went is a question for the teleport."
      ),
      new mr(
         "Илья Берестов",
         "январь",
         4,
         "Дороже, чем у бронника, если бронник не спит. В три часа ночи он спит. Нагрудник был на мне раньше, чем остыл чай.",
         "Pricier than the armorer, when the armorer is awake. At three in the morning he is not. The chestplate was on me before the tea cooled."
      ),
      new mr(
         "Марина Соколова",
         "июнь",
         5,
         "Овца прибыла. Ножницы нет. Овца прочитала условия внимательнее меня и, по-моему, права.",
         "The sheep arrived. The shears did not. She read the terms more carefully than I did, and I think she is right."
      ),
      new mr(
         "Павел Крот",
         "ноябрь",
         4,
         "Обсидиан пришёл тёплым. Курьера я не видел. Если курьер это читает: посылка подмигивала всю дорогу, которой не было.",
         "The obsidian arrived warm. I never saw a courier. If the courier is reading this, the parcel winked the whole way down a road that does not exist."
      ),
      new mr(
         "Ольга Вереск",
         "апрель",
         5,
         "Золотая морковь в деревне дешевле и с рассказом про грядку. Здесь морковь молчит. Мне так спокойнее, и я этим не горжусь.",
         "Golden carrots are cheaper in the village, and they come with a story about the garden. Here the carrots are quiet. I prefer that, and I am not proud of it."
      ),
      new mr(
         "Денис Левин",
         "август",
         3,
         "Крипер встретил меня носом. Мелкий шрифт предупреждал. Мелкий шрифт теперь часть стены. Стену я любил.",
         "The creeper met me nose to nose. The small print warned me. The small print is now part of the wall. I liked that wall."
      ),
      new mr(
         "Аня Полевая",
         "февраль",
         4,
         "Седло кусается. Зато второе не уехало в другой чанк. В прошлый раз уехало у соседа, не у вас, так что претензия была заранее несправедливая.",
         "The saddle bites. The second one did not leave for another chunk, though. Last time that happened to a neighbor, not to you, so the complaint was unfair in advance."
      ),
      new mr(
         "Глеб Шилов",
         "декабрь",
         5,
         "Директор Вжиков подписывает накладные так, будто извиняется. Извинение в скидку не входит. Подпись всё равно тёплая, этого я не ждал.",
         "Director Vzhikov signs the invoices as if he is apologizing. The apology is not discounted. The signature is warm anyway, which I did not expect."
      )
   };
   private boolean draggingScroll;
   private final Set<String> liked;
   private String videoId;
   private int formTop;
   private int goldTicks;
   private static final int STAMP = -3914436;
   private int vzhikClicks;
   private int scrollBarH;
   private boolean billUnlocked;
   private int article;
   private final class_310 client;
   private int clipTop;
   private static final class_2960 COVER_DRAGO = id("cover_drago_v2.png");
   private static final int TUBE_RED = -1950917;
   private static final int AMBER = -1662404;
   private int lookW;
   private int formBot;
   private int temperY;
   private static final class_2960 COVER_SHOP = id("cover_shop_v2.png");
   private int lookY;
   private int temperW;
   private static volatile int pending;
   private boolean stampOpen;
   private int seekX;
   private bQ category;
   private static final class_2960 PHOTO_GOLD = id("photo_gold.png");
   private final Map<String, Float> glide;
   private int clipBot;
   private mt page;
   private static final mr[] DRAGO_NOTES = new mr[]{
      new mr(
         "Аня Ветрова",
         "сентябрь",
         5,
         "Первую прогулку мы планировали на полчаса, а вернулись уже вечером. Она останавливалась у цветов и всё время спрашивала, что растёт у меня дома. Теперь у нас на подоконнике целая коллекция. Очень рада, что решилась познакомиться.",
         "Our first half-hour walk lasted until evening. She kept stopping by flowers and asking what I grew at home. Our windowsill now holds a whole collection. I am so glad we met."
      ),
      new mr(
         "Максим Орлов",
         "август",
         5,
         "Больше всего удивили движения рук. Передаёт маленькие вещи аккуратно, поворачивается плавно, во время разговора смотрит на тебя. Через пару дней перестал специально это замечать — просто стало привычно, что она рядом.",
         "Her hands surprised me most: careful with small objects, smooth movements, looking at you while you talk. A couple of days later I stopped noticing the engineering. Having her around just felt natural."
      ),
      new mr(
         "Лера Синицына",
         "июль",
         4,
         "С образом помогли разобраться очень терпеливо: я три раза меняла идеи для одежды. Получилось здорово. Срок вышел чуть длиннее ожидаемого, зато о задержке предупредили заранее и ответили на все вопросы.",
         "They were very patient while I changed my clothing ideas three times. The result is lovely. It took a little longer than expected, but they told me about the delay and answered my questions."
      ),
      new mr(
         "Илья Мельников",
         "июнь",
         5,
         "Думал, буду в основном настраивать и проверять функции. В итоге вчера спорили, куда лучше поставить кресло, а сегодня выбирали музыку. У неё оказался свой вкус, и это, пожалуй, самое приятное открытие.",
         "I thought I would spend my time adjusting settings and testing features. Yesterday we debated where to put an armchair; today we chose music. Discovering her own taste has been the nicest surprise."
      ),
      new mr(
         "Ника Белова",
         "май",
         5,
         "В описании понравилась любовь к пробежкам. Теперь она действительно зовёт меня выйти из дома, а после длинного маршрута сама предлагает передохнуть. Соревноваться весело, но наши спокойные прогулки я люблю ещё больше.",
         "Her love of running caught my eye. Now she really does invite me outside, and suggests a rest after a long route. Competing is fun, but I love our quiet walks even more."
      ),
      new mr(
         "Денис Савельев",
         "апрель",
         4,
         "Внешне всё очень аккуратно, голос приятный. На освоение настроек ушёл вечер; короткое обучение помогло. Хотелось бы сразу больше подсказок по уходу. Зато теперь понятно, за чем следить, и возвращаться домой стало намного уютнее.",
         "The finish is neat and her voice is pleasant. Learning the settings took an evening; the short tutorials helped. I would have liked more care advice at first. Now I know what to check, and home feels much cosier."
      )
   };
   private String toast;
   private long lastFrame;
   private int shopTab;
   private final Consumer<String> openLink;
   private final Set<String> armed;
   private int scrollThumbY;
   private int seekW;
   private static final int EMERALD = -12723049;
   private static final class_2960 PHOTO_SCORCH = id("photo_scorch.png");
   private String loadedId;
   private int buyCooldown;
   private static final int CHROME = 32;
   private static final class_2960 PHOTO_FIRE = id("photo_fire.png");
   private static final int CREAM = -1583165;
   private static final class_2960 WM_CRAFT = id("wm_craft.png");
   private static final class_2960 WM_NORA = id("wm_nora.png");
   private double scrollGrab;
   private int lookX;
   private int maxScroll;
   private int temperX;
   private final List<mq> hotspots = new ArrayList<>();
   private int scrollBarY;
   private float step;
   private float reveal;
   private static final class_2960 PEEK = id("rabbit_v2.png");
   private int scroll;
   private static final class_2960 WM_SEE = id("wm_see.png");
   private String lookDraft;
   private int dragoTab;
   private int scrollBarX;

   private void siteCard(
      class_332 ctx,
      int x,
      int y,
      int w,
      int h,
      class_2960 cover,
      int cw,
      int ch,
      int wash,
      int ink,
      String title,
      String host,
      String blurb,
      String id,
      int mouseX,
      int mouseY
   ) {
      float var17 = this.glide(id, inside(mouseX, mouseY, x, y, w, h) ? 1.0F : 0.0F);
      int var18 = y - Math.round(var17 * 2.0F);
      ctx.method_25294(x + 2, var18 + 3, x + w + 2, var18 + h + 3, 1711276032);
      ctx.method_25294(x, var18, x + w, var18 + h, mix(wash, -1, var17 * 0.07F));
      int var19 = Math.max(1, Math.round((w - 2.0F) * ch / cw));
      this.tex(ctx, cover, x + 1, var18 + 1, w - 2, var19, cw, ch);
      int var20 = var18 + var19 + 7;
      this.fit(ctx, title, x + 8, var20, w - 16, ink);
      this.fit(ctx, blurb, x + 8, var20 + 12, w - 16, -1778963);
      this.fit(ctx, host, x + 8, var20 + 24, w - 16, -5661515);
      outline(ctx, x, var18, w, h, mix(-11517605, ink, var17 * 0.7F));
      this.spotClip(x, var18, w, h, id);
   }

   public int lookX() {
      return this.lookX;
   }

   private int shopCounter(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      String[] var7 = this.en()
         ? new String[]{"Blocks", "Decor", "Tools", "Gear", "Goods", "Eggs", "Rares"}
         : new String[]{"Блоки", "Декор", "Инструменты", "Снаряжение", "Товары", "Яйца", "Редкости"};
      bQ[] var8 = bQ.values();
      String[] var9 = new String[var8.length];

      for (int var10 = 0; var10 < var8.length; var10++) {
         var9[var10] = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","cat:">(var8[var10].name());
      }

      int var16 = 0;

      for (int var11 = 0; var11 < var8.length; var11++) {
         if (var8[var11] == this.category) {
            var16 = var11;
         }
      }

      int var17 = Math.min(w - 16, this.textWidth(this.t("Скидки дня · 5 товаров", "Today's deals · 5 items")) + 16);
      ctx.method_25294(x + 8, y, x + 8 + var17, y + 18, this.dailyDeals ? -13276606 : -14664659);
      this.fit(ctx, this.t("Скидки дня · 5 товаров", "Today's deals · 5 items"), x + 15, y + 5, var17 - 12, -10104);
      this.spotClip(x + 8, y, var17, 18, "deals");
      int var12 = this.tabs(ctx, "vzhik-cat", var7, var9, this.dailyDeals ? -1 : var16, x + 8, y + 23, w - 16, mouseX, mouseY, -12723049, -7353424);
      var12 += 2;
      this.fit(
         ctx, this.t("Каждый игровой день: 5 новых скидок от 15 до 60%.", "Every game day: 5 new discounts from 15 to 60%."), x + 8, var12, w - 16, -7353424
      );
      var12 += 14;
      ArrayList var13 = new ArrayList<>(
         this.dailyDeals ? bS.all().stream().filter(offer -> !offer.hidden() && ml.discount(offer.id()) > 0).toList() : bS.visible(this.category)
      );
      if (!this.dailyDeals && this.billUnlocked && this.category == bQ.RARE) {
         bR var14 = bS.byId("bill1987");
         if (var14 != null) {
            var13.add(0, var14);
         }
      }

      for (bR var15 : var13) {
         var12 = this.offerRow(ctx, var15, x + 8, var12, w - 16, mouseX, mouseY);
      }

      if (!this.dailyDeals && this.category == bQ.RARE) {
         var12 = this.bearRow(ctx, x + 8, var12, w - 16, mouseX, mouseY);
      }

      return this.shopFooter(ctx, x, var12 + 6, w);
   }

   public void dispose() {
      if (this.reel != null) {
         this.reel.close();
         this.reel = null;
      }

      this.loadedId = "";
   }

   public int lookY() {
      return this.lookY;
   }

   public void render(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      this.beginFrame();
      this.hotspots.clear();
      this.maxScroll = 0;
      this.formLive = false;
      this.narrow = w < 460;
      this.clipTop = y + 32;
      this.clipBot = y + h;
      ctx.method_25294(x, y, x + w, y + h, -15594986);
      this.chrome(ctx, x, y, w, mouseX, mouseY);
      int var8 = y + 32;
      int var9 = Math.max(1, h - 32);
      switch (this.page) {
         case HOME:
            this.home(ctx, x, var8, w, var9, mouseX, mouseY);
            break;
         case SHOP:
            this.shop(ctx, x, var8, w, var9, mouseX, mouseY);
            break;
         case TUBE:
            this.tube(ctx, x, var8, w, var9, mouseX, mouseY);
            break;
         case DRAGO:
            this.drago(ctx, x, var8, w, var9, mouseX, mouseY);
            break;
         case DOSSIER:
            this.dossier(ctx, x, var8, w, var9, mouseX, mouseY);
            break;
         case CRAFT:
            this.craft(ctx, x, var8, w, var9, mouseX, mouseY);
      }

      if (this.scroll > this.maxScroll) {
         this.scroll = this.maxScroll;
      }

      this.renderScrollBar(ctx, x + w - 5);
      if (this.toastTicks > 0 && this.toast != null) {
         int var10 = y + h - 16;
         ctx.method_25294(x + 8, var10, x + w - 8, var10 + 13, -267121640);
         outline(ctx, x + 8, var10, w - 16, 13, this.accent());
         this.fit(ctx, this.toast, x + 12, var10 + 3, w - 24, -596024);
      }
   }

   private int tabs(class_332 ctx, String group, String[] labels, String[] ids, int selected, int x, int y, int maxW, int mouseX, int mouseY, int ink, int mute) {
      byte var13 = 16;
      int[] var14 = new int[labels.length];
      int[] var15 = new int[labels.length];
      int[] var16 = new int[labels.length];
      int var17 = x;
      int var18 = y;

      for (int var19 = 0; var19 < labels.length; var19++) {
         int var20 = this.textWidth(labels[var19]) + 12;
         if (var17 > x && var17 + var20 > x + maxW) {
            var17 = x;
            var18 += var13 + 3;
         }

         var14[var19] = var17;
         var15[var19] = var18;
         var16[var19] = var20;
         var17 += var20 + 3;
      }

      int var27 = Math.max(0, Math.min(selected, labels.length - 1));
      boolean var28 = this.armed.add(group);
      float var21 = var28
         ? this.put(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","x">(group), var14[var27])
         : this.glide(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","x">(group), var14[var27]);
      float var22 = var28
         ? this.put(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","w">(group), var16[var27])
         : this.glide(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","w">(group), var16[var27]);
      float var23 = var28
         ? this.put(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","y">(group), var15[var27])
         : this.glide(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","y">(group), var15[var27]);

      for (int var24 = 0; var24 < labels.length; var24++) {
         boolean var25 = selected >= 0 && var24 == var27;
         float var26 = this.glide(group + var24, inside(mouseX, mouseY, var14[var24], var15[var24], var16[var24], var13) ? 1.0F : 0.0F);
         if (var25 || var26 > 0.02F) {
            ctx.method_25294(var14[var24], var15[var24], var14[var24] + var16[var24], var15[var24] + var13, argb(var25 ? 48 : (int)(28.0F * var26), ink));
         }

         ctx.method_51439(this.client.field_1772, font(labels[var24]), var14[var24] + 6, var15[var24] + 4, var25 ? ink : mix(mute, -1, var26 * 0.4F), false);
         this.spotClip(var14[var24], var15[var24], var16[var24], var13, ids[var24]);
      }

      if (selected >= 0) {
         int var29 = Math.round(var23) + var13 - 1;
         ctx.method_25294(Math.round(var21) + 4, var29, Math.round(var21 + var22) - 4, var29 + 2, ink);
      }

      return var18 + var13 + 3;
   }

   private static class_2960 id(String file) {
      return new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","textures/gui/browser/">(file));
   }

   public int temperY() {
      return this.temperY;
   }

   private int shopReviews(class_332 ctx, int x, int y, int w) {
      int var5 = this.paragraph(
            ctx,
            this.t(
               "Пишут те, до кого посылка уже доморгалась. Мы письма не правим. Иногда хочется. Не правим.",
               "Written by people the parcel already blinked its way to. We do not edit the letters. Sometimes we want to. We don't."
            ),
            x + 8,
            y,
            w - 16,
            -3544872,
            11
         )
         + 4;

      for (mr var9 : SHOP_NOTES) {
         var5 = this.review(ctx, var9, x + 8, var5, w - 16, -12723049);
      }

      return this.shopFooter(ctx, x, var5 + 4, w);
   }

   private void open(mt next) {
      if (this.page == mt.TUBE && next != mt.TUBE && this.reel != null) {
         this.reel.silence();
      }

      this.page = next;
      this.scroll = 0;
      this.reveal = 0.0F;
      this.armed.clear();
      this.draggingScroll = false;
      this.scrollBarH = 0;
      if (next == mt.TUBE) {
         this.showVideoFeed();
      }

      if (next == mt.SHOP) {
         this.shopTab = 0;
         ml.refresh();
      }

      if (next == mt.DRAGO) {
         this.dragoTab = 0;
      }

      if (next == mt.DOSSIER) {
         this.article = -1;
      }
   }

   public void scroll(double amount) {
      int var3 = amount < 0.0 ? 18 : -18;
      this.scroll = Math.max(0, Math.min(this.maxScroll, this.scroll + var3));
   }

   private static int clampIndex(String raw, int length) {
      try {
         int var2 = Integer.parseInt(raw);
         return var2 >= 0 && var2 < length ? var2 : 0;
      } catch (NumberFormatException var3) {
         return 0;
      }
   }

   private void buy(String id) {
      if (this.buyCooldown <= 0) {
         bR var2 = bS.byId(id);
         if (var2 == null) {
            this.toast(this.t("Касса такое не проводит.", "The till will not ring that up."), 70);
         } else if (this.client.field_1724 == null || !ClientPlayNetworking.canSend(bV.BUY)) {
            this.toast(this.t("Касса молчит.", "The till is quiet."), 70);
         } else if (!ml.ready()) {
            ml.refresh();
            this.toast(this.t("Обновляем цены на сегодня…", "Updating today's prices…"), 50);
         } else {
            this.buyCooldown = 8;
            class_2540 var3 = PacketByteBufs.create();
            var3.method_10814(id);
            var3.writeLong(ml.day());
            var3.method_10804(ml.price(var2));
            ClientPlayNetworking.send(bV.BUY, var3);
         }
      }
   }

   private String t(String ru, String en) {
      return this.en() ? en : ru;
   }

   private int textWidth(String text) {
      return this.client.field_1772.method_27525(font(text));
   }

   public int temperX() {
      return this.temperX;
   }

   private static class_2561 font(String text) {
      return class_2561.method_43470(text).method_10862(BROWSER_STYLE);
   }

   private int shift() {
      return Math.round((1.0F - this.reveal) * 8.0F);
   }

   private static String group(int value) {
      String var1 = Integer.toString(value);
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1.length(); var3++) {
         if (var3 > 0 && (var1.length() - var3) % 3 == 0) {
            var2.append(' ');
         }

         var2.append(var1.charAt(var3));
      }

      return var2.toString();
   }

   private static int mix(int from, int to, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int var3 = from >> 16 & 0xFF;
      int var4 = from >> 8 & 0xFF;
      int var5 = from & 0xFF;
      int var6 = to >> 16 & 0xFF;
      int var7 = to >> 8 & 0xFF;
      int var8 = to & 0xFF;
      int var9 = Math.round(var3 + (var6 - var3) * t);
      int var10 = Math.round(var4 + (var7 - var4) * t);
      int var11 = Math.round(var5 + (var8 - var5) * t);
      return 0xFF000000 | var9 << 16 | var10 << 8 | var11;
   }

   private int photo(class_332 ctx, String kind, int x, int y, int maxW) {
      class_2960 var6 = PHOTO_SCORCH;
      short var7 = 480;
      short var8 = 270;
      boolean var9 = "gold".equals(kind);
      if ("fire".equals(kind)) {
         var6 = PHOTO_FIRE;
      } else if (var9) {
         var6 = PHOTO_GOLD;
         var7 = 320;
         var8 = 180;
      } else if ("see".equals(kind)) {
         var6 = COVER_SEE;
         var7 = 1672;
         var8 = 941;
      }

      int var10 = Math.min(maxW, var9 ? 360 : 440);
      x += (maxW - var10) / 2;
      int var11 = Math.max(20, var10 * var8 / var7);
      int var12 = 0;
      int var13 = 0;
      if (var9) {
         var12 = (int)Math.round(Math.sin(System.nanoTime() / 1.8E8));
         var13 = (int)Math.round(Math.cos(System.nanoTime() / 2.4E8));
      }

      this.tex(ctx, var6, x + var12, y + var13, var10, var11, var7, var8);
      if (var9) {
         int var14 = (int)(System.nanoTime() / 14000000L % Math.max(1, var11));
         ctx.method_25294(x, y + var14, x + var10, y + var14 + 1, 1442840575);
      }

      outline(ctx, x, y, var10, var11, -10729930);
      if (var9) {
         this.spotClip(x, y, var10, var11, "photo:gold");
      } else if ("fire".equals(kind)) {
         this.spotClip(x, y, var10, var11, "photo:fire");
      }

      return var11;
   }

   private int shopFooter(class_332 ctx, int x, int y, int w) {
      int var5 = y + 6;
      ctx.method_25294(x + 8, var5, x + w - 8, var5 + 1, -14718136);
      var5 += 8;
      String[] var6 = this.en()
         ? new String[]{
            "Vzhik Logistics",
            "Open since 12 March 2011",
            "Shop director: Semyon Vzhikov",
            "On paper the teleport is an ordinary postal item",
            "The legal address is wherever the parcel opened its eyes",
            "The lawyer promised to call back. His desk is still empty."
         }
         : new String[]{
            "Вжик Логистика",
            "На связи с 12 марта 2011 года",
            "Директор магазина: Семён Вжиков",
            "Телепорт в бумагах числится обычным почтовым отправлением",
            "Юридический адрес совпадает с местом, где посылка открыла глаза",
            "Юрист обещал перезвонить. Стол его пока свободен."
         };

      for (int var7 = 0; var7 < var6.length; var7++) {
         this.fit(ctx, var6[var7], x + 8, var5, w - 16, var7 == 0 ? -12723049 : -7353424);
         var5 += 12;
      }

      int var9 = (int)Math.round(Math.sin(System.nanoTime() / 1.0E9 * 1.8) * 2.0);
      this.tex(ctx, STICKER, x + w - 58, var5 - 28 + var9, 44, 44, 1254, 1254);
      return var5 + 8;
   }

   private int dragoExtra(class_332 ctx, int x, int y, int w) {
      int var5 = this.paragraph(ctx, this.t("Познакомимся поближе", "A closer look"), x + 12, y + 8, w - 24, -1662404, 12) + 12;

      for (mv var9 : mw.EXTRA) {
         var5 = this.roboticsSection(ctx, var9, x, var5, w);
      }

      return var5 + 12;
   }

   private int dragoOrder(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      int var7 = this.paragraph(
            ctx,
            this.t(
               "Расскажите, какой вы представляете вашу спутницу. Что ей интересно? Как она шутит, отдыхает, выбирает одежду? Начните с характера и внешности — остальное обсудим вместе.",
               "Tell us about the companion you imagine. What interests her? How does she joke, relax and choose her clothes? Start with personality and appearance; we can discuss the rest together."
            ),
            x + 8,
            y,
            w - 16,
            -2759435,
            11
         )
         + 8;
      this.fit(ctx, this.t("Нрав", "Temper"), x + 8, var7, w - 16, -1662404);
      int var8 = Math.max(40, w - 16);
      this.temperX = x + 8;
      this.temperY = var7 + 12;
      this.temperW = var8;
      ctx.method_25294(this.temperX, this.temperY, this.temperX + this.temperW, this.temperY + 16, -15721424);
      outline(ctx, this.temperX, this.temperY, this.temperW, 16, -9808848);
      this.fit(ctx, this.t("Облик", "Look"), x + 8, this.temperY + 20, w - 16, -1662404);
      this.lookX = x + 8;
      this.lookY = this.temperY + 32;
      this.lookW = var8;
      ctx.method_25294(this.lookX, this.lookY, this.lookX + this.lookW, this.lookY + 16, -15721424);
      outline(ctx, this.lookX, this.lookY, this.lookW, 16, -9808848);
      this.formLive = true;
      this.formTop = this.clipTop;
      this.formBot = this.clipBot;
      String var9 = this.t("Отправить бланк", "Send the form");
      int var10 = this.textWidth(var9) + 16;
      int var11 = this.lookY + 24;
      float var12 = this.glide("send", inside(mouseX, mouseY, x + 8, var11, var10, 18) ? 1.0F : 0.0F);
      ctx.method_25294(x + 8, var11, x + 8 + var10, var11 + 18, mix(-9811438, -7707624, var12));
      this.fit(ctx, var9, x + 16, var11 + 5, var10 - 12, -2332);
      this.spotClip(x + 8, var11, var10, 18, "order");
      var7 = this.paragraph(
         ctx,
         this.t(
            "Кнопка откроет страницу автора для обсуждения заказа. Написанное здесь остаётся черновиком: до перехода его можно спокойно изменить.",
            "The button opens the creator’s page to discuss your order. This is a draft; you can edit it before continuing."
         ),
         x + 8,
         var11 + 24,
         w - 16,
         -8481877,
         11
      );
      return var7 + 11;
   }

   public void tick() {
      if (this.page == mt.SHOP) {
         ml.refresh();
      }

      if (this.goldTicks > 0) {
         this.goldTicks--;
      }

      if (this.toastTicks > 0) {
         this.toastTicks--;
      }

      if (this.buyCooldown > 0) {
         this.buyCooldown--;
      }

      int var1 = pending;
      if (var1 != 0) {
         pending = 0;
         this.showStatus(var1);
      }

      if ((this.page != mt.TUBE || !this.watchingVideo) && this.reel != null) {
         this.reel.silence();
      } else if (this.reel != null) {
         this.reel.tick(this.client);
      }
   }

   private void spot(int x, int y, int w, int h, String id) {
      if (w > 0 && h > 0) {
         this.hotspots.add(new mq(x, y, w, h, id));
      }
   }

   private int dragoReviews(class_332 ctx, int x, int y, int w) {
      int var5 = this.paragraph(
            ctx,
            this.t(
               "Жизнь после знакомства: первые прогулки, любимые мелочи и впечатления владельцев. Здесь есть место и восторгу, и честным замечаниям.",
               "Life after you meet: first walks, favourite little habits and owners’ impressions. There is room for delight and honest criticism."
            ),
            x + 8,
            y,
            w - 16,
            -3812120,
            11
         )
         + 4;

      for (mr var9 : DRAGO_NOTES) {
         var5 = this.review(ctx, var9, x + 8, var5, w - 16, -1662404);
      }

      return var5 + 8;
   }

   private int headline(class_332 ctx, String text, int x, int y, int w, int color) {
      float var7 = 1.25F;
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x, y, 0.0F);
      ctx.method_51448().method_22905(var7, var7, 1.0F);
      byte var8 = 0;

      for (class_5481 var10 : this.client.field_1772.method_1728(font(text), Math.max(20, (int)(w / var7)))) {
         ctx.method_51430(this.client.field_1772, var10, 0, var8, color, false);
         var8 += 12;
      }

      ctx.method_51448().method_22909();
      return y + Math.round(var8 * var7);
   }

   private void toast(String text, int ticks) {
      this.toast = text;
      this.toastTicks = ticks;
   }

   private void shop(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25294(x, y, x + w, y + h, -16313329);
      int var8 = this.word(ctx, WM_VZHIK, 273, 63, x + 8, y + 4, 20, Math.min(180, w / 2));
      this.spot(x + 8, y + 4, Math.max(36, var8), 20, "vzhik");
      String var9 = this.t("в карманах ", "in your pockets ") + this.emeralds();
      int var10 = this.textWidth(var9);
      ctx.method_51427(new class_1799(class_1802.field_8687), x + w - var10 - 28, y + 4);
      this.fit(ctx, var9, x + w - var10 - 8, y + 8, var10 + 4, -12723049);
      String[] var11 = this.en() ? new String[]{"Home", "Counter", "Reviews"} : new String[]{"Главная", "Витрина", "Отзывы"};
      int var12 = this.tabs(
         ctx, "vzhik", var11, new String[]{"shop:0", "shop:1", "shop:2"}, this.shopTab, x + 8, y + 28, w - 16, mouseX, mouseY, -12723049, -7353424
      );
      int var13 = var12 + 2;
      int var14 = Math.max(8, y + h - var13 - 2);
      this.clipTop = var13;
      this.clipBot = var13 + var14;
      ctx.method_44379(x, var13, x + w, var13 + var14);

      try {
         int var15 = var13 - this.scroll + this.shift();

         int var16 = switch (this.shopTab) {
            case 1 -> this.shopCounter(ctx, x, var15, w, mouseX, mouseY);
            case 2 -> this.shopReviews(ctx, x, var15, w);
            default -> this.shopHome(ctx, x, var15, w);
         };
         this.maxScroll = Math.max(0, var16 - (var13 - this.scroll) - var14);
      } finally {
         ctx.method_44380();
      }
   }

   private void craft(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25296(x, y, x + w, y + h, -15258843, -15721701);
      this.word(ctx, WM_CRAFT, 423, 64, x + 12, y + 5, 20, w - 24);
      int var8 = y + 34;
      int var9 = Math.max(12, h - 36);
      this.clipTop = var8;
      this.clipBot = var8 + var9;
      ctx.method_44379(x, var8, x + w, var8 + var9);

      try {
         int var10 = var8 - this.scroll + this.shift();
         var10 = this.headline(ctx, this.t("Мир, в котором хочется остаться", "A world you want to call home"), x + 12, var10 + 10, w - 24, -1707823) + 7;
         var10 = this.paragraph(
               ctx,
               this.t(
                  "Сначала здесь появляется маленький дом. Потом — соседи, общие планы и истории, ради которых возвращаешься вечером.",
                  "First comes a little house. Then neighbours, shared plans and stories that bring you back in the evening."
               ),
               x + 12,
               var10,
               w - 24,
               -4862533,
               12
            )
            + 14;
         int var11 = imageHeight(w - 24);
         this.tex(ctx, COVER_CRAFT, x + 12, var10, w - 24, var11, 1672, 941);
         outline(ctx, x + 12, var10, w - 24, var11, -9467031);
         var10 += var11 + 15;
         var10 = this.craftLinks(ctx, x + 12, var10, w - 24, mouseX, mouseY) + 16;

         for (mm var15 : mn.SECTIONS) {
            ctx.method_25294(x + 12, var10 + 1, x + 15, var10 + 10, -5252180);
            var10 = this.headline(ctx, this.en() ? var15.titleEn() : var15.titleRu(), x + 23, var10, w - 35, -1707823) + 7;
            var10 = this.paragraph(ctx, this.en() ? var15.en() : var15.ru(), x + 12, var10, w - 24, -4862533, 12) + 13;
            ctx.method_25294(x + 12, var10, x + w - 12, var10 + 1, -13283260);
            var10 += 17;
         }

         var10 = this.headline(ctx, this.t("Загляните к нам в гости", "Come and say hello"), x + 12, var10, w - 24, -1707823) + 8;
         var10 = this.paragraph(
               ctx,
               this.t(
                  "На сайте — знакомство с сервером, в Discord — люди, с которыми можно придумать следующий большой проект. А пока можно посмотреть один вечер из нашей жизни.",
                  "Visit the website to get to know the server, or Discord to meet the people behind your next big project. For now, watch an evening from our life together."
               ),
               x + 12,
               var10,
               w - 24,
               -4862533,
               12
            )
            + 12;
         var10 = this.craftLinks(ctx, x + 12, var10, w - 24, mouseX, mouseY) + 20;
         this.fit(ctx, "BonfieCraft  ·  bonfieandgirls.ru", x + 12, var10, w - 24, -7491430);
         this.maxScroll = Math.max(0, var10 + 28 - (var8 - this.scroll) - var9);
      } finally {
         ctx.method_44380();
      }
   }

   private void dossier(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25296(x, y, x + w, y + h, -14607071, -15461091);
      this.word(ctx, WM_SEE, 439, 63, x + 12, y + 5, 18, Math.max(70, w - 140));
      String var8 = this.stampOpen ? this.t("ДЕЛО ОТКРЫТО", "FILE OPEN") : this.t("АРХИВ", "ARCHIVE");
      int var9 = this.textWidth(var8) + 18;
      int var10 = x + w - var9 - 12;
      ctx.method_25294(var10, y + 5, var10 + var9, y + 25, -12832720);
      outline(ctx, var10, y + 5, var9, 20, -7969454);
      this.fit(ctx, var8, var10 + 9, y + 10, var9 - 14, -1851503);
      this.spot(var10, y + 5, var9, 20, "stamp");
      int var11 = y + 34;
      int var12 = Math.max(12, h - 36);
      this.clipTop = var11;
      this.clipBot = var11 + var12;
      ctx.method_44379(x, var11, x + w, var11 + var12);

      try {
         int var13 = var11 - this.scroll + this.shift();
         int var14 = this.article < 0 ? this.archiveIndex(ctx, x, var13, w, mouseX, mouseY) : this.archiveArticle(ctx, x, var13, w);
         this.maxScroll = Math.max(0, var14 - (var11 - this.scroll) - var12);
      } finally {
         ctx.method_44380();
      }
   }

   private void ensureReel() {
      if (!this.videoId.equals(this.loadedId)) {
         if (this.reel != null) {
            this.reel.close();
         }

         this.reel = mA.load(this.client, this.videoId);
         this.loadedId = this.videoId;
      }
   }

   public String temperDraft() {
      return this.temperDraft;
   }

   public void silence() {
      if (this.reel != null) {
         this.reel.silence();
      }
   }

   private void chrome(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      ctx.method_25294(x, y, x + w, y + 32, -15265246);
      ctx.method_25294(x, y + 32 - 1, x + w, y + 32, -12307377);
      boolean var7 = this.page != mt.HOME;
      float var8 = this.glide("back", var7 && inside(mouseX, mouseY, x + 6, y + 6, 20, 20) ? 1.0F : 0.0F);
      ctx.method_25294(x + 6, y + 6, x + 26, y + 26, mix(-14410704, -11518619, var8));
      this.fit(ctx, "<", x + 12, y + 12, 10, var7 ? -727041 : -10004365);
      if (var7) {
         this.spot(x + 6, y + 6, 20, 20, "back");
      }

      int var9 = x + 32;
      int var10 = Math.max(24, w - 70);
      ctx.method_25294(var9, y + 6, var9 + var10, y + 26, -14410958);
      outline(ctx, var9, y + 6, var10, 20, -12701616);
      ctx.method_25294(var9 + 7, y + 14, var9 + 10, y + 17, this.accent());
      this.fit(ctx, this.address(), var9 + 16, y + 12, var10 - 22, this.goldTicks > 0 && this.page == mt.HOME ? -1653398 : -2503704);
      float var11 = this.glide("homebtn", inside(mouseX, mouseY, x + w - 30, y + 5, 24, 22) ? 1.0F : 0.0F);
      ctx.method_25294(x + w - 30, y + 5, x + w - 6, y + 27, mix(-14410704, -11518619, var11));
      this.tex(ctx, PEEK, x + w - 28, y + 6, 20, 20, 1254, 1254);
      this.spot(x + w - 30, y + 5, 24, 22, "go:HOME");
   }

   private int dragoHome(class_332 ctx, int x, int y, int w) {
      int var5 = this.paragraph(ctx, this.t("Самые живые роботы на свете", "The world's most lifelike robots"), x + 12, y + 8, w - 24, -1662404, 12) + 5;
      var5 = this.paragraph(
            ctx,
            this.t("Большая инженерия. Маленькие привычки, которые хочется узнавать.", "Extraordinary engineering. Everyday habits you want to discover."),
            x + 12,
            var5,
            w - 24,
            -1906190,
            11
         )
         + 10;
      int var6 = imageHeight(w - 24);
      this.tex(ctx, COVER_DRAGO, x + 12, var5, w - 24, var6, 1672, 941);
      outline(ctx, x + 12, var5, w - 24, var6, -10531010);
      var5 += var6 + 14;

      for (mv var10 : mw.HOME) {
         var5 = this.roboticsSection(ctx, var10, x, var5, w);
      }

      return var5 + 12;
   }

   private static boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
      return mouseX >= x && mouseY >= y && mouseX < x + w && mouseY < y + h;
   }

   private int review(class_332 ctx, mr note, int x, int y, int w, int ink) {
      String var7 = this.en() ? note.en : note.ru;
      int var8 = this.client.field_1772.method_1728(font(var7), Math.max(20, w - 16)).size();
      int var9 = 28 + var8 * 11;
      ctx.method_25294(x, y, x + w, y + var9, mix(-15592420, ink, 0.16F));
      outline(ctx, x, y, w, var9, 858406960);
      ctx.method_25294(x, y, x + 3, y + var9, ink);
      this.fit(ctx, note.name + note.when, x + 10, y + 5, w - 70, ink);
      int var10 = Math.max(1, Math.min(5, note.stars));

      for (int var11 = 0; var11 < 5; var11++) {
         ctx.method_25294(x + w - 46 + var11 * 8, y + 7, x + w - 42 + var11 * 8, y + 11, var11 < var10 ? ink : -12959688);
      }

      int var14 = y + 18;

      for (class_5481 var13 : this.client.field_1772.method_1728(font(var7), Math.max(20, w - 16))) {
         ctx.method_51430(this.client.field_1772, var13, x + 10, var14, -1576726, false);
         var14 += 11;
      }

      return y + var9 + 6;
   }

   private void renderScrollBar(class_332 ctx, int x) {
      this.scrollBarH = this.maxScroll > 0 ? Math.max(0, this.clipBot - this.clipTop - 4) : 0;
      if (this.scrollBarH < 18) {
         this.scrollBarH = 0;
      } else {
         this.scrollBarX = x;
         this.scrollBarY = this.clipTop + 2;
         this.scrollThumbH = Math.min(this.scrollBarH, Math.max(18, this.scrollBarH * this.scrollBarH / (this.scrollBarH + this.maxScroll)));
         this.scrollThumbY = this.scrollBarY + (int)Math.round((double)((this.scrollBarH - this.scrollThumbH) * this.scroll) / this.maxScroll);
         ctx.method_25294(x, this.scrollBarY, x + 2, this.scrollBarY + this.scrollBarH, 1615609943);
         ctx.method_25294(x, this.scrollThumbY, x + 2, this.scrollThumbY + this.scrollThumbH, mix(-8951424, this.accent(), this.draggingScroll ? 1.0F : 0.45F));
      }
   }

   private int word(class_332 ctx, class_2960 texture, int tw, int th, int x, int y, int maxH, int maxW) {
      int var9 = maxH;
      int var10 = Math.max(1, tw * maxH / Math.max(1, th));
      if (maxW > 0 && var10 > maxW) {
         var10 = maxW;
         var9 = Math.max(1, th * maxW / Math.max(1, tw));
      }

      this.tex(ctx, texture, x, y, var10, var9, tw, th);
      return var10;
   }

   private boolean en() {
      String var1 = this.client.method_1526().method_4669();
      return var1 != null && var1.toLowerCase(Locale.ROOT).startsWith("en");
   }

   private int accent() {
      return switch (this.page) {
         case HOME -> -3563296;
         case SHOP -> -12723049;
         case TUBE -> -1950917;
         case DRAGO -> -1662404;
         case DOSSIER -> -3914436;
         case CRAFT -> -5252180;
      };
   }

   private static int imageHeight(int width) {
      return Math.max(1, Math.round(width * 941.0F / 1672.0F));
   }

   private float glide(String key, float target) {
      float var3 = this.glide.getOrDefault(key, target);
      var3 += (target - var3) * this.step;
      if (Math.abs(var3 - target) < 0.001F) {
         var3 = target;
      }

      this.glide.put(key, var3);
      return var3;
   }

   private void beginFrame() {
      long var1 = System.nanoTime();
      float var3 = this.lastFrame == 0L ? 0.05F : (float)Math.min(0.1, (var1 - this.lastFrame) / 1.0E9);
      this.lastFrame = var1;
      this.step = (float)(1.0 - Math.exp(-var3 * 14.0));
      this.reveal = this.reveal + (1.0F - this.reveal) * this.step;
      if (this.reveal > 0.999F) {
         this.reveal = 1.0F;
      }
   }

   private int offerRow(class_332 ctx, bR offer, int x, int y, int w, int mouseX, int mouseY) {
      byte var8 = 52;
      if (y + var8 >= this.clipTop && y <= this.clipBot) {
         float var9 = this.glide(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","row:">(offer.id()),
            inside(mouseX, mouseY, x, y, w, var8 - 5) ? 1.0F : 0.0F
         );
         boolean var10 = "bill1987".equals(offer.id());
         int var11 = ml.price(offer);
         int var12 = ml.discount(offer.id());
         boolean var13 = this.emeralds() >= var11;
         ctx.method_25294(x, y, x + w, y + var8 - 5, mix(var10 ? -13423588 : -15520989, -14464197, var9));
         outline(ctx, x, y, w, var8 - 5, mix(-13544381, var10 ? -1662404 : -12723049, var9 * 0.8F));
         ctx.method_25294(x + 6, y + 8, x + 36, y + 38, -15917800);
         ctx.method_51427(new class_1799(offer.item()), x + 13, y + 15);
         String var14 = var10 ? this.t("Счёт за реконструкцию", "Reconstruction bill") : new class_1799(offer.item()).method_7964().getString();
         if (offer.count() > 1) {
            var14 = var14 + offer.count();
         }

         int var15 = this.en() ? 45 : 52;
         byte var16 = 56;
         int var17 = x + w - var15 - var16 - 10;
         this.fit(ctx, var14, x + 44, y + 8, Math.max(20, var17 - x - 48), -1640980);
         this.fit(ctx, this.en() ? offer.blurbEn() : offer.blurbRu(), x + 44, y + 24, Math.max(20, var17 - x - 48), -6241361);
         ctx.method_51427(new class_1799(class_1802.field_8687), var17, y + 17);
         this.fit(ctx, Integer.toString(var11), var17 + 17, y + 20, var16 - 18, var13 ? -12723049 : -1796201);
         if (var12 > 0) {
            this.fit(ctx, var12 + "", var17 + 2, y + 5, var16 - 4, -9842);
            String var18 = Integer.toString(offer.price());
            this.fit(ctx, var18, var17 + 17, y + 33, var16 - 18, -7232107);
            ctx.method_25294(var17 + 17, y + 37, var17 + 17 + Math.min(var16 - 18, this.textWidth(var18)), y + 38, -7232107);
         }

         int var21 = x + w - var15 - 7;
         int var19 = y + 16;
         float var20 = this.glide(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","buy:">(offer.id()),
            inside(mouseX, mouseY, var21, var19, var15, 20) ? 1.0F : 0.0F
         );
         ctx.method_25294(var21, var19, var21 + var15, var19 + 20, mix(var13 ? -14325175 : -13613508, -12871833, var20));
         this.fit(ctx, this.t("взять", "take"), var21 + 7, var19 + 5, var15 - 12, -1377808);
         this.spotClip(var21, var19, var15, 20, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","buy:">(offer.id()));
         return y + var8;
      } else {
         return y + var8;
      }
   }

   public void rememberDraft(String temper, String look) {
      this.temperDraft = temper == null ? "" : temper;
      this.lookDraft = look == null ? "" : look;
   }

   public boolean english() {
      return this.en();
   }

   public boolean releaseScroll() {
      boolean var1 = this.draggingScroll;
      this.draggingScroll = false;
      return var1;
   }

   private int paragraph(class_332 ctx, String text, int x, int y, int w, int color, int lead) {
      if (w < 8) {
         return y;
      } else {
         for (class_5481 var9 : this.client.field_1772.method_1728(font(text), w)) {
            ctx.method_51430(this.client.field_1772, var9, x, y, color, false);
            y += lead;
         }

         return y;
      }
   }

   private int tubeFeed(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      int var7 = this.headline(ctx, this.t("У этого вечера свой звук", "Every evening has its own sound"), x + 12, y + 8, w - 24, -11546) + 6;
      var7 = this.paragraph(
            ctx,
            this.t("Любимые лица, музыка и ролики, которыми хочется поделиться.", "Familiar faces, music and videos worth sharing."),
            x + 12,
            var7,
            w - 24,
            -4347705,
            12
         )
         + 12;
      int var8 = imageHeight(w - 24);
      this.tex(ctx, COVER_TUBE, x + 12, var7, w - 24, var8, 1672, 941);
      outline(ctx, x + 12, var7, w - 24, var8, -9285524);
      var7 += var8 + 16;
      var7 = this.headline(ctx, this.t("Сегодня в ленте", "On your feed today"), x + 12, var7, w - 24, -729876) + 10;
      return this.videoCards(ctx, x + 12, var7, w - 24, null, mouseX, mouseY) + 12;
   }

   private int videoCards(class_332 ctx, int x, int y, int w, String exclude, int mouseX, int mouseY) {
      int var8 = w >= 360 ? 2 : 1;
      byte var9 = 12;
      int var10 = Math.max(40, (w - var9 * (var8 - 1)) / var8);
      int var11 = imageHeight(var10 - 2);
      int var12 = var11 + 72;
      int var13 = 0;

      for (my var15 : mz.VIDEOS) {
         if (!var15.id().equals(exclude)) {
            int var16 = x + var13 % var8 * (var10 + var9);
            int var17 = y + var13 / var8 * (var12 + var9);
            float var18 = this.glide(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","video-card:">(var15.id()),
               inside(mouseX, mouseY, var16, var17, var10, var12) ? 1.0F : 0.0F
            );
            ctx.method_25294(var16, var17, var16 + var10, var17 + var12, mix(-13622477, -11915193, var18));
            this.tex(ctx, id(var15.thumbnail()), var16 + 1, var17 + 1, var10 - 2, var11, 1672, 941);
            int var19 = var17 + var11 + 8;
            int var20 = 0;

            for (class_5481 var22 : this.client.field_1772.method_1728(font(this.en() ? var15.titleEn() : var15.titleRu()), var10 - 16)) {
               if (var20++ >= 3) {
                  break;
               }

               ctx.method_51430(this.client.field_1772, var22, var16 + 8, var19, -793360, false);
               var19 += 12;
            }

            this.fit(ctx, var15.channelEn(), var16 + 8, var17 + var12 - 25, var10 - 16, -2382654);
            this.fit(ctx, group(var15.likes()) + this.t("отметок нравится", "likes"), var16 + 8, var17 + var12 - 12, var10 - 16, -5662035);
            outline(ctx, var16, var17, var10, var12, mix(-10599588, -1011014, var18));
            this.spotClip(
               var16, var17, var10, var12, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","watch:">(var15.id())
            );
            var13++;
         }
      }

      return y + (var13 + var8 - 1) / var8 * (var12 + var9);
   }

   private void tube(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25296(x, y, x + w, y + h, -14674142, -15724520);
      int var8 = this.word(ctx, WM_TUBE, 274, 71, x + 12, y + 5, 18, Math.min(150, w - 100));
      String var9 = this.watchingVideo ? this.t("К ленте", "Browse") : this.t("Видео и музыка", "Video and music");
      int var10 = x + 24 + var8;
      int var11 = Math.min(w - (var10 - x) - 12, this.textWidth(var9) + 16);
      ctx.method_25294(var10, y + 6, var10 + var11, y + 24, -13097164);
      this.fit(ctx, var9, var10 + 8, y + 10, var11 - 12, -1851951);
      if (this.watchingVideo) {
         this.spot(var10, y + 6, var11, 18, "tube:feed");
      }

      int var12 = y + 32;
      int var13 = Math.max(12, h - 34);
      this.clipTop = var12;
      this.clipBot = var12 + var13;
      ctx.method_44379(x, var12, x + w, var12 + var13);

      try {
         int var14 = var12 - this.scroll + this.shift();
         int var15 = this.watchingVideo ? this.tubeWatch(ctx, x, var14, w, var13, mouseX, mouseY) : this.tubeFeed(ctx, x, var14, w, mouseX, mouseY);
         this.maxScroll = Math.max(0, var15 - (var12 - this.scroll) - var13);
      } finally {
         ctx.method_44380();
      }
   }

   public mu(class_310 client, Consumer<String> openLink) {
      this.liked = new HashSet<>();
      this.subscribed = new HashSet<>();
      this.glide = new HashMap<>();
      this.armed = new HashSet<>();
      this.page = mt.HOME;
      this.category = bQ.BLOCKS;
      this.videoId = "bonfie";
      this.loadedId = "";
      this.article = -1;
      this.step = 1.0F;
      this.reveal = 1.0F;
      this.temperDraft = "";
      this.lookDraft = "";
      this.client = clientx;
      this.openLink = openLinkx;
   }

   private String address() {
      if (this.page == mt.HOME && this.goldTicks > 0) {
         return "nora://gold";
      } else {
         return switch (this.page) {
            case HOME -> "nora://home";
            case SHOP -> "nora://vzhik";
            case TUBE -> "nora://youhube";
            case DRAGO -> "nora://drago";
            case DOSSIER -> "nora://allseeing.note";
            case CRAFT -> "nora://bonfiecraft";
         };
      }
   }

   private int shopSection(class_332 ctx, String title, String body, int x, int y, int w) {
      ctx.method_25294(x + 12, y + 1, x + 15, y + 10, -12723049);
      int var7 = this.headline(ctx, title, x + 22, y, w - 34, -3411234) + 6;
      var7 = this.paragraph(ctx, body, x + 12, var7, w - 24, -5517893, 12);
      ctx.method_25294(x + 12, var7 + 9, x + w - 12, var7 + 10, -14071237);
      return var7 + 24;
   }

   private int archiveIndex(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      int var7 = this.headline(ctx, this.t("У каждой истории остаются следы", "Every story leaves traces"), x + 12, y + 8, w - 24, -927820) + 6;
      var7 = this.paragraph(
            ctx,
            this.t(
               "Личные заметки, старые фотографии и вопросы, которые пока остаются открытыми.",
               "Personal notes, old photographs and questions that remain unanswered."
            ),
            x + 12,
            var7,
            w - 24,
            -4149598,
            12
         )
         + 12;
      int var8 = imageHeight(w - 24);
      this.tex(ctx, COVER_SEE, x + 12, var7, w - 24, var8, 1672, 941);
      outline(ctx, x + 12, var7, w - 24, var8, -9743033);
      var7 = this.headline(ctx, this.t("Материалы архива", "From the archive"), x + 12, var7 + var8 + 16, w - 24, -1256523) + 12;

      for (int var9 = 0; var9 < ARTICLES.length; var9++) {
         mp var10 = ARTICLES[var9];
         String[] var11 = this.en() ? var10.en : var10.ru;
         String var12 = Arrays.stream(var11).filter(p -> !p.startsWith("@") && !p.startsWith("~") && !p.equals("|")).findFirst().orElse("");
         int var13 = Math.min(104, Math.max(62, w / 5));
         int var14 = var13 * 9 / 16;
         int var15 = Math.max(var14 + 20, 80);
         int var16 = x + 28 + var13;
         int var17 = w - var13 - 54;
         float var18 = this.glide(var9 + "", inside(mouseX, mouseY, x + 12, var7, w - 24, var15) ? 1.0F : 0.0F);
         ctx.method_25294(x + 12, var7, x + w - 12, var7 + var15, mix(-13620950, -12241357, var18));
         this.thumb(ctx, var10.shot, x + 21, var7 + 10, var13, var14);
         this.fit(ctx, this.en() ? var10.titleEn : var10.titleRu, var16, var7 + 10, var17, -927561);
         int var19 = var7 + 27;
         int var20 = 0;

         for (class_5481 var22 : this.client.field_1772.method_1728(font(var12), Math.max(20, var17))) {
            if (var20++ >= 3) {
               break;
            }

            ctx.method_51430(this.client.field_1772, var22, var16, var19, -4083802, false);
            var19 += 12;
         }

         outline(ctx, x + 12, var7, w - 24, var15, mix(-10531256, -1918073, var18));
         this.spotClip(x + 12, var7, w - 24, var15, var9 + "");
         var7 += var15 + 10;
      }

      return var7 + 12;
   }

   private void drago(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25294(x, y, x + w, y + h, -15985630);
      this.word(ctx, WM_DRAGO, 627, 61, x + 8, y + 3, 16, w - 16);
      String[] var8 = this.en() ? new String[]{"Home", "Floor", "Order", "Reviews", "Notes"} : new String[]{"Главная", "Витрина", "Заказ", "Отзывы", "Ещё"};
      int var9 = this.tabs(
         ctx,
         "drago",
         var8,
         new String[]{"drago:0", "drago:1", "drago:2", "drago:3", "drago:4"},
         this.dragoTab,
         x + 8,
         y + 22,
         w - 16,
         mouseX,
         mouseY,
         -1662404,
         -6573880
      );
      int var10 = var9 + 2;
      int var11 = Math.max(8, y + h - var10 - 2);
      this.clipTop = var10;
      this.clipBot = var10 + var11;
      ctx.method_44379(x, var10, x + w, var10 + var11);

      try {
         int var12 = var10 - this.scroll + this.shift();

         int var13 = switch (this.dragoTab) {
            case 1 -> this.dragoFloor(ctx, x, var12, w, mouseX, mouseY);
            case 2 -> this.dragoOrder(ctx, x, var12, w, mouseX, mouseY);
            case 3 -> this.dragoReviews(ctx, x, var12, w);
            case 4 -> this.dragoExtra(ctx, x, var12, w);
            default -> this.dragoHome(ctx, x, var12, w);
         };
         this.maxScroll = Math.max(0, var13 - (var10 - this.scroll) - var11);
      } finally {
         ctx.method_44380();
      }
   }

   private float put(String key, float value) {
      this.glide.put(key, value);
      return value;
   }

   private int bearRow(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      byte var7 = 40;
      float var8 = this.glide("bear", inside(mouseX, mouseY, x, y, w, var7 - 3) ? 1.0F : 0.0F);
      ctx.method_25294(x, y, x + w, y + var7 - 3, mix(-14410744, -12963824, var8));
      outline(ctx, x, y, w, var7 - 3, mix(-7704512, -1653398, var8));
      ctx.method_51427(new class_1799(class_1802.field_8695), x + 4, y + 10);
      this.fit(ctx, this.t("Золотой медведь. В описи его нет.", "Golden bear. Not on the inventory."), x + 24, y + 6, w - 36, -1653398);
      this.fit(
         ctx,
         this.t("Ни на полке, ни в подвале. Слух от этого не стыдится.", "Neither the shelf nor the basement. The rumor is not ashamed of that."),
         x + 24,
         y + 18,
         w - 36,
         -4740984
      );
      this.spotClip(x, y, w, var7 - 3, "bear");
      return y + var7;
   }

   public int temperW() {
      return this.temperW;
   }

   public int formBot() {
      return this.formBot;
   }

   private void tex(class_332 ctx, class_2960 texture, int x, int y, int w, int h, int tw, int th) {
      if (w > 0 && h > 0) {
         ctx.method_25293(texture, x, y, w, h, 0.0F, 0.0F, tw, th, tw, th);
      }
   }

   public static void acceptResult(int status) {
      pending = status;
   }

   public int formTop() {
      return this.formTop;
   }

   private int panel(class_332 ctx, int x, int y, int w, int fill, int bar, String text, int ink) {
      int var9 = this.client.field_1772.method_1728(font(text), Math.max(20, w - 18)).size();
      int var10 = 10 + var9 * 11;
      ctx.method_25294(x, y, x + w, y + var10, fill);
      ctx.method_25294(x, y, x + 3, y + var10, bar);
      int var11 = y + 5;

      for (class_5481 var13 : this.client.field_1772.method_1728(font(text), Math.max(20, w - 18))) {
         ctx.method_51430(this.client.field_1772, var13, x + 10, var11, ink, false);
         var11 += 11;
      }

      return y + var10 + 6;
   }

   public boolean formLive() {
      return this.formLive;
   }

   private int craftLinks(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      String[] var7 = new String[]{this.t("Сайт сервера", "Server website"), "Discord", this.t("Вечер на сервере", "An evening together")};
      String[] var8 = new String[]{"craft:site", "craft:discord", "craft:video"};
      int var9 = x;
      int var10 = y;

      for (int var11 = 0; var11 < var7.length; var11++) {
         int var12 = Math.min(w, this.textWidth(var7[var11]) + 22);
         if (var9 > x && var9 + var12 > x + w) {
            var9 = x;
            var10 += 29;
         }

         float var13 = this.glide(var8[var11], inside(mouseX, mouseY, var9, var10, var12, 22) ? 1.0F : 0.0F);
         ctx.method_25294(var9, var10, var9 + var12, var10 + 22, mix(-13611202, -11570351, var13));
         outline(ctx, var9, var10, var12, 22, -9202059);
         this.fit(ctx, var7[var11], var9 + 11, var10 + 6, var12 - 18, -1642024);
         this.spotClip(var9, var10, var12, 22, var8[var11]);
         var9 += var12 + 8;
      }

      return var10 + 22;
   }

   private void home(class_332 ctx, int x, int y, int w, int h, int mouseX, int mouseY) {
      ctx.method_25296(x, y, x + w, y + h, -14608593, -15725287);

      for (int var8 = x + 12; var8 < x + w; var8 += 24) {
         for (int var9 = y + 12; var9 < y + h; var9 += 24) {
            ctx.method_25294(var8, var9, var8 + 1, var9 + 1, -12767667);
         }
      }

      int var21 = this.word(ctx, WM_NORA, 237, 67, x + 12, y + 10, 25, Math.min(180, w - 90));
      this.spot(x + 12, y + 10, Math.max(48, var21), 25, "nora");
      this.fit(ctx, this.t("Хорошие места всегда рядом.", "Your favourite places, close at hand."), x + 12, y + 43, w - 86, -3359527);
      this.tex(ctx, STICKER, x + w - 64, y + 3, 56, 56, 1254, 1254);
      int var22 = y + 65;
      if (this.goldTicks > 0) {
         this.fit(
            ctx,
            this.t("Такой страницы нет. И этого медведя в штате нет.", "That page does not exist. And that bear is not on the roster."),
            x + 12,
            var22,
            w - 24,
            -1653398
         );
         var22 += 15;
      }

      int var10 = w >= 340 ? 2 : 1;
      byte var11 = 10;
      int var12 = Math.max(40, (w - 24 - var11 * (var10 - 1)) / var10);
      int var13 = imageHeight(var12 - 2) + 46;
      int var14 = (5 + var10 - 1) / var10;
      this.clipTop = var22;
      this.clipBot = y + h;
      ctx.method_44379(x, var22, x + w, y + h);

      try {
         for (int var15 = 0; var15 < 5; var15++) {
            int var16 = x + 12 + var15 % var10 * (var12 + var11);
            int var17 = var22 + 4 + var15 / var10 * (var13 + var11) - this.scroll + this.shift();
            switch (var15) {
               case 0:
                  this.siteCard(
                     ctx,
                     var16,
                     var17,
                     var12,
                     var13,
                     COVER_SHOP,
                     1672,
                     941,
                     -15455708,
                     -12723049,
                     "Вжик",
                     "vzhik",
                     this.t("Всё для новых планов", "Everything for your next plan"),
                     "go:SHOP",
                     mouseX,
                     mouseY
                  );
                  break;
               case 1:
                  this.siteCard(
                     ctx,
                     var16,
                     var17,
                     var12,
                     var13,
                     COVER_TUBE,
                     1672,
                     941,
                     -13623760,
                     -940857,
                     "Youhube",
                     "youhube",
                     this.t("Музыка и хорошие вечера", "Music and good evenings"),
                     "go:TUBE",
                     mouseX,
                     mouseY
                  );
                  break;
               case 2:
                  this.siteCard(
                     ctx,
                     var16,
                     var17,
                     var12,
                     var13,
                     COVER_DRAGO,
                     1672,
                     941,
                     -14669252,
                     -1662404,
                     "Drago-Robotics",
                     "drago",
                     this.t("Технологии живого характера", "Technology with personality"),
                     "go:DRAGO",
                     mouseX,
                     mouseY
                  );
                  break;
               case 3:
                  this.siteCard(
                     ctx,
                     var16,
                     var17,
                     var12,
                     var13,
                     COVER_SEE,
                     1672,
                     941,
                     -13621216,
                     -1583165,
                     "All-seeing",
                     "allseeing.note",
                     this.t("Истории, к которым возвращаются", "Stories worth returning to"),
                     "go:DOSSIER",
                     mouseX,
                     mouseY
                  );
                  break;
               default:
                  this.siteCard(
                     ctx,
                     var16,
                     var17,
                     var12,
                     var13,
                     COVER_CRAFT,
                     1672,
                     941,
                     -14665425,
                     -5252180,
                     "BonfieCraft",
                     "bonfieandgirls.ru",
                     this.t("Место для вашей большой истории", "A place for your own big story"),
                     "go:CRAFT",
                     mouseX,
                     mouseY
                  );
            }
         }
      } finally {
         ctx.method_44380();
      }

      this.maxScroll = Math.max(0, var14 * (var13 + var11) + 4 - (y + h - var22));
   }

   private void spotClip(int x, int y, int w, int h, String id) {
      int var6 = Math.max(y, this.clipTop);
      int var7 = Math.min(y + h, this.clipBot);
      if (w > 0 && var7 - var6 >= 6) {
         this.hotspots.add(new mq(x, var6, w, var7 - var6, id));
      }
   }

   private boolean act(String id, double mouseX) {
      this.draggingScroll = false;
      if ("back".equals(id)) {
         if (this.page == mt.TUBE && this.watchingVideo) {
            this.showVideoFeed();
            return true;
         } else if (this.page == mt.DOSSIER && this.article >= 0) {
            this.article = -1;
            this.scroll = 0;
            this.reveal = 0.0F;
            return true;
         } else if (this.page == mt.SHOP && this.shopTab != 0) {
            this.shopTab = 0;
            this.scroll = 0;
            this.reveal = 0.0F;
            return true;
         } else if (this.page == mt.DRAGO && this.dragoTab != 0) {
            this.dragoTab = 0;
            this.scroll = 0;
            this.reveal = 0.0F;
            return true;
         } else {
            this.open(mt.HOME);
            return true;
         }
      } else if (id.startsWith("go:")) {
         this.open(mt.valueOf(id.substring(3)));
         return true;
      } else if ("nora".equals(id)) {
         this.noraClicks++;
         if (this.noraClicks >= 3) {
            this.noraClicks = 0;
            this.goldTicks = 80;
         }

         return true;
      } else if ("vzhik".equals(id)) {
         this.vzhikClicks++;
         if (!this.billUnlocked && this.vzhikClicks >= 7) {
            this.billUnlocked = true;
            this.toast(this.t("В подвале нашлась жёлтая бумага. Год на ней старый.", "A yellow paper turned up in the basement. The year on it is old."), 120);
         }

         return true;
      } else if (id.startsWith("shop:")) {
         this.shopTab = clampIndex(id.substring(5), 3);
         this.scroll = 0;
         this.reveal = 0.0F;
         return true;
      } else if (id.startsWith("drago:")) {
         this.dragoTab = clampIndex(id.substring(6), 5);
         this.scroll = 0;
         this.reveal = 0.0F;
         return true;
      } else if (id.startsWith("cat:")) {
         this.dailyDeals = false;
         this.category = bQ.valueOf(id.substring(4));
         this.scroll = 0;
         this.reveal = 0.0F;
         return true;
      } else if ("deals".equals(id)) {
         this.dailyDeals = true;
         this.scroll = 0;
         this.reveal = 0.0F;
         ml.refresh();
         return true;
      } else if (id.startsWith("buy:")) {
         this.buy(id.substring(4));
         return true;
      } else if ("bear".equals(id)) {
         this.toast(
            this.t(
               "В описи такого нет. Ни в новой, ни в той, что могла сгореть. Слух от этого не стихает.",
               "No inventory has it. Not the new one, not the one that may have burned. The rumor does not quiet down."
            ),
            140
         );
         return true;
      } else if ("toggle".equals(id)) {
         if (this.reel == null) {
            this.loadedId = "";
            this.ensureReel();
         }

         if (this.reel != null) {
            this.reel.toggle(this.client);
         } else {
            this.toast(this.t("Плёнка ещё не вложена.", "The reel is not in the box yet."), 60);
         }

         return true;
      } else if ("seek".equals(id)) {
         if (this.reel != null && this.seekW > 0) {
            this.reel.seek(this.client, (float)((mouseX - this.seekX) / this.seekW));
         }

         return true;
      } else if ("like".equals(id)) {
         if (!this.liked.add(this.videoId)) {
            this.liked.remove(this.videoId);
         }

         return true;
      } else if ("sub".equals(id)) {
         if (!this.subscribed.add(this.videoId)) {
            this.subscribed.remove(this.videoId);
         }

         return true;
      } else if (id.startsWith("watch:")) {
         if (this.page != mt.TUBE) {
            this.open(mt.TUBE);
         }

         String var7 = id.substring(6);
         this.watchingVideo = true;
         this.scroll = 0;
         this.reveal = 0.0F;
         if (!var7.equals(this.videoId) || this.reel == null) {
            this.videoId = var7;
            if (this.reel != null) {
               this.reel.close();
            }

            this.reel = null;
            this.loadedId = "";
         }

         return true;
      } else if ("tube:feed".equals(id)) {
         this.showVideoFeed();
         return true;
      } else if ("craft:site".equals(id)) {
         this.openLink.accept("https://bonfieandgirls.ru/");
         return true;
      } else if ("craft:discord".equals(id)) {
         this.openLink.accept("https://discord.gg/VZ76fGvMx");
         return true;
      } else if ("craft:video".equals(id)) {
         return this.act("watch:life", mouseX);
      } else if ("order".equals(id)) {
         String var4 = this.temperDraft.trim();
         String var5 = this.lookDraft.trim();
         if (var4.isEmpty()) {
            var4 = this.t("не указан", "not given");
         }

         if (var5.isEmpty()) {
            var5 = this.t("не указан", "not given");
         }

         String var6 = this.t(var4 + var5, var4 + var5);
         this.openLink
            .accept(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","https://t.me/Shadowraze_31?text=">(
                  URLEncoder.encode(var6, StandardCharsets.UTF_8)
               )
            );
         return true;
      } else if ("boosty".equals(id)) {
         this.openLink.accept("https://boosty.to/dragodast/showcase");
         return true;
      } else if ("stamp".equals(id)) {
         this.stampOpen = !this.stampOpen;
         return true;
      } else if ("scribble".equals(id)) {
         this.toast(this.t("Чужая рука на моём листе. Больше она ничего не говорит.", "Someone else's hand on my page. It does not say anything else."), 120);
         return true;
      } else if ("photo:gold".equals(id)) {
         this.toast(this.t("Кадр не фокусируется. Он и раньше не обещал.", "The frame will not focus. It never promised to."), 100);
         return true;
      } else if ("photo:fire".equals(id)) {
         this.toast(this.t("На обороте пусто. Год я прочитал на другой бумаге.", "The back is blank. I read the year on a different scrap."), 100);
         return true;
      } else if ("archive:index".equals(id)) {
         this.article = -1;
         this.scroll = 0;
         this.reveal = 0.0F;
         return true;
      } else if (id.startsWith("art:")) {
         this.article = clampIndex(id.substring(4), ARTICLES.length);
         this.scroll = 0;
         this.reveal = 0.0F;
         return true;
      } else {
         return false;
      }
   }

   private int tubeWatch(class_332 ctx, int x, int y, int w, int viewportH, int mouseX, int mouseY) {
      this.ensureReel();
      my var8 = mz.byId(this.videoId);
      int var9 = x + 12;
      int var10 = w - 24;
      int var11 = Math.max(72, Math.min(imageHeight(var10), viewportH - 28));
      ctx.method_25294(var9, y, var9 + var10, y + var11, -16184816);
      if (this.reel != null && this.reel.texture() != null) {
         float var26 = Math.min((float)var10 / Math.max(1, this.reel.width()), (float)var11 / Math.max(1, this.reel.height()));
         int var28 = Math.round(this.reel.width() * var26);
         int var14 = Math.round(this.reel.height() * var26);
         ctx.method_25293(
            this.reel.texture(),
            var9 + (var10 - var28) / 2,
            y + (var11 - var14) / 2,
            var28,
            var14,
            0.0F,
            0.0F,
            this.reel.width(),
            this.reel.height(),
            this.reel.width(),
            this.reel.height()
         );
      } else {
         int var12 = Math.min(var11, imageHeight(var10));
         int var13 = Math.round(var12 * 1672.0F / 941.0F);
         this.tex(ctx, id(var8.thumbnail()), var9 + (var10 - var13) / 2, y + (var11 - var12) / 2, var13, var12, 1672, 941);
      }

      outline(ctx, var9, y, var10, var11, -11057569);
      int var27 = y + var11 + 4;
      String var29 = this.reel != null && this.reel.playing() ? this.t("Пауза", "Pause") : this.t("Смотреть", "Play");
      int var30 = this.textWidth(var29) + 18;
      ctx.method_25294(var9, var27, var9 + var30, var27 + 20, -7454109);
      this.fit(ctx, var29, var9 + 9, var27 + 5, var30 - 14, -5388);
      this.spotClip(var9, var27, var30, 20, "toggle");
      this.seekX = var9 + var30 + 10;
      this.seekW = Math.max(10, var10 - var30 - 10);
      ctx.method_25294(this.seekX, var27 + 8, this.seekX + this.seekW, var27 + 12, -11978166);
      int var15 = this.reel == null ? 0 : Math.round(this.seekW * this.reel.progress());
      ctx.method_25294(this.seekX, var27 + 8, this.seekX + var15, var27 + 12, -1011014);
      this.spotClip(this.seekX, var27, this.seekW, 20, "seek");
      int var16 = this.headline(ctx, this.en() ? var8.titleEn() : var8.titleRu(), var9, var27 + 34, var10, -595982) + 10;
      ctx.method_25294(var9, var16, var9 + 26, var16 + 26, -9354145);
      this.fit(ctx, var8.channelEn().substring(0, 1), var9 + 10, var16 + 8, 14, -5388);
      this.fit(ctx, var8.channelEn(), var9 + 35, var16 + 1, var10 - 45, -1590577);
      this.fit(ctx, group(var8.subscribers()) + this.t("подписчиков", "subscribers"), var9 + 35, var16 + 14, var10 - 45, -5203281);
      var16 += 36;
      String var17 = (this.liked.contains(var8.id()) ? "♥ " : "♡ ") + group(var8.likes() + (this.liked.contains(var8.id()) ? 1 : 0));
      String var18 = this.subscribed.contains(var8.id()) ? this.t("Вы подписаны", "Subscribed") : this.t("Подписаться", "Subscribe");
      int var19 = this.textWidth(var17) + 18;
      int var20 = this.textWidth(var18) + 18;
      ctx.method_25294(var9, var16, var9 + var19, var16 + 22, -11980732);
      this.fit(ctx, var17, var9 + 9, var16 + 6, var19 - 14, -940345);
      this.spotClip(var9, var16, var19, 22, "like");
      ctx.method_25294(var9 + var19 + 8, var16, var9 + var19 + 8 + var20, var16 + 22, -10600089);
      this.fit(ctx, var18, var9 + var19 + 17, var16 + 6, var20 - 14, -530700);
      this.spotClip(var9 + var19 + 8, var16, var20, 22, "sub");
      var16 = this.headline(ctx, this.t("Обсуждение", "Conversation"), var9, var16 + 39, var10, -1521442) + 12;

      for (mx var22 : var8.comments()) {
         String var23 = this.en() ? var22.en() : var22.ru();
         int var24 = this.client.field_1772.method_1728(font(var23), Math.max(20, var10 - 22)).size();
         int var25 = 32 + var24 * 12;
         ctx.method_25294(var9, var16, var9 + var10, var16 + var25, -14213330);
         ctx.method_25294(var9, var16 + 7, var9 + 2, var16 + var25 - 7, -4690796);
         this.fit(ctx, var22.author(), var9 + 11, var16 + 8, var10 - 22, -1332532);
         this.paragraph(ctx, var23, var9 + 11, var16 + 23, var10 - 22, -3227949, 12);
         var16 += var25 + 8;
      }

      var16 = this.headline(ctx, this.t("Продолжить вечер", "Keep the evening going"), var9, var16 + 10, var10, -1521442) + 12;
      return this.videoCards(ctx, var9, var16, var10, var8.id(), mouseX, mouseY) + 14;
   }

   private static int argb(int alpha, int rgb) {
      return Math.max(0, Math.min(255, alpha)) << 24 | rgb & 16777215;
   }

   private void showVideoFeed() {
      this.watchingVideo = false;
      this.scroll = 0;
      this.reveal = 0.0F;
      if (this.reel != null) {
         this.reel.close();
         this.reel = null;
      }

      this.loadedId = "";
   }

   private int shopHome(class_332 ctx, int x, int y, int w) {
      int var5 = this.headline(
            ctx, this.t("Стройте смелее. Остальное привезём.", "Build something bold. We will bring the rest."), x + 12, y + 10, w - 24, -2098707
         )
         + 6;
      var5 = this.paragraph(
            ctx,
            this.t("Материалы, инструменты и хорошие находки — с доставкой прямо к вам.", "Materials, tools and good finds, delivered straight to you."),
            x + 12,
            var5,
            w - 24,
            -5714757,
            12
         )
         + 12;
      int var6 = imageHeight(w - 24);
      this.tex(ctx, COVER_SHOP, x + 12, var5, w - 24, var6, 1672, 941);
      outline(ctx, x + 12, var5, w - 24, var6, -12293033);
      var5 += var6 + 16;
      var5 = this.shopSection(
         ctx,
         this.t("Для дома, который вы придумали", "For the home you have imagined"),
         this.t(
            "От дубовых полов до тёмной черепицы, от медной отделки до бирюзового призмарина. На прилавке есть камень, древесина и цветные блоки для самых разных построек. Выберите материал, а за удачной идеей можно вернуться ещё раз.",
            "From oak floors to dark roof tiles, copper cladding to turquoise prismarine. Explore stone, timber and colourful blocks for all kinds of builds. Choose a material, and come back whenever a new idea strikes."
         ),
         x,
         var5,
         w
      );
      var5 = this.shopSection(
         ctx,
         this.t("Снаряжение для большого пути", "Equipment for a long journey"),
         this.t(
            "Алмазные и незеритовые инструменты, мечи и полный комплект брони. Всё без зачарований: вы сами решаете, что добавить на своей наковальне. Прочные вещи удобнее выбирать до вылазки, а не посреди неё.",
            "Diamond and netherite tools, swords and complete armour sets. Everything comes unenchanted, ready for your own anvil. Good equipment is best chosen before an adventure rather than halfway through it."
         ),
         x,
         var5,
         w
      );
      var5 = this.shopSection(
         ctx,
         this.t("Каждый день — пять приятных цен", "Five good deals, every day"),
         this.t(
            "С началом нового игрового дня мы выбираем пять случайных товаров и снижаем цены на 15–60%. Все предложения собраны в разделе «Скидки дня». Цена в изумрудах округляется вверх до целого: итоговая сумма всегда видна перед покупкой.",
            "Each new game day brings five randomly selected discounts of 15–60%. Find them together under Today's deals. Emerald prices round up to whole units; the final amount is shown before you buy."
         ),
         x,
         var5,
         w
      );
      var5 = this.shopSection(
         ctx,
         this.t("Посылка уже рядом", "Your parcel is already close"),
         this.t(
            "Оплата изумрудами из вашего инвентаря, доставка сразу после покупки. Если свободного места не осталось, предметы появятся рядом с вами — заберите их с земли. Доставка быстрая, а за порядок в рюкзаке, увы, всё ещё отвечаете вы.",
            "Pay with emeralds from your inventory and receive your order immediately. If your bags are full, the items appear beside you; pick them up from the ground. Delivery is quick, but organising your backpack is still your job."
         ),
         x,
         var5,
         w
      );
      return this.shopFooter(ctx, x, var5 + 6, w);
   }

   private int archiveArticle(class_332 ctx, int x, int y, int w) {
      int var5 = Math.max(40, Math.min(440, w - 32));
      int var6 = x + (w - var5) / 2;
      String var7 = this.t("< Все материалы", "< All articles");
      int var8 = this.textWidth(var7) + 16;
      ctx.method_25294(var6, y + 4, var6 + var8, y + 24, -12766926);
      this.fit(ctx, var7, var6 + 8, y + 9, var8 - 12, -2443889);
      this.spotClip(var6, y + 4, var8, 20, "archive:index");
      mp var9 = ARTICLES[Math.max(0, Math.min(ARTICLES.length - 1, this.article))];
      int var10 = this.headline(ctx, this.en() ? var9.titleEn : var9.titleRu, var6, y + 39, var5, -860737) + 8;
      this.fit(
         ctx,
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ALL-SEEING  /  ">(
            String.format(Locale.ROOT, "%02d", this.article + 1)
         ),
         var6,
         var10,
         var5,
         -6715265
      );
      var10 += 22;

      for (String var14 : this.en() ? var9.en : var9.ru) {
         if (var14.startsWith("@")) {
            var10 += this.photo(ctx, var14.substring(1), var6, var10, var5) + 15;
         } else if ("|".equals(var14)) {
            ctx.method_25294(var6, var10 + 2, var6 + Math.min(190, var5), var10 + 11, -16119024);
            var10 += 23;
         } else if (var14.startsWith("~")) {
            String var15 = var14.substring(1);
            var10 = this.panel(ctx, var6, var10, var5, -13029333, -5141926, var15, -2640508);
            String var17 = var15.toLowerCase(Locale.ROOT);
            if (var17.contains("голди") || var17.contains("gold")) {
               this.spotClip(var6, var10, var5, var10 - var10, "scribble");
            }

            var10 += 6;
         } else {
            var10 = this.paragraph(ctx, var14, var6, var10, var5, -2174781, 13) + 11;
         }
      }

      return var10 + 18;
   }

   private int dragoFloor(class_332 ctx, int x, int y, int w, int mouseX, int mouseY) {
      int var7 = this.paragraph(
            ctx,
            this.t(
               "Познакомьтесь с нашими девушками. Здесь собраны разные характеры и увлечения — откройте карточку понравившейся модели, чтобы узнать больше.",
               "Meet our companions. Explore their different personalities and interests, then open a model card to learn more."
            ),
            x + 8,
            y,
            w - 16,
            -3812120,
            11
         )
         + 4;

      for (ms var11 : ORDERS) {
         int var12 = this.client.field_1772.method_1728(font(this.en() ? var11.en : var11.ru), Math.max(20, w - 120)).size();
         int var13 = Math.max(62, 27 + var12 * 10);
         float var14 = this.glide(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ord:">(var11.nameEn),
            inside(mouseX, mouseY, x + 8, var7, w - 16, var13 - 4) ? 1.0F : 0.0F
         );
         ctx.method_25294(x + 8, var7, x + w - 8, var7 + var13 - 4, mix(-15721424, -14929840, var14));
         outline(ctx, x + 8, var7, w - 16, var13 - 4, mix(-12955024, -1662404, var14 * 0.7F));
         ctx.method_51427(new class_1799(var11.item), x + 12, var7 + 16);
         int var15 = this.textWidth(this.t("открыть", "open")) + 12;
         this.fit(ctx, this.en() ? var11.nameEn : var11.nameRu, x + 34, var7 + 4, w - 56 - var15, -859452);
         int var16 = 0;
         int var17 = Math.max(20, w - 56 - var15);

         for (class_5481 var19 : this.client.field_1772.method_1728(font(this.en() ? var11.en : var11.ru), var17)) {
            ctx.method_51430(this.client.field_1772, var19, x + 34, var7 + 16 + var16 * 10, -4732708, false);
            var16++;
         }

         int var21 = x + w - var15 - 14;
         int var22 = var7 + 20;
         float var20 = this.glide(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","open:">(var11.nameEn),
            inside(mouseX, mouseY, var21, var22, var15, 16) ? 1.0F : 0.0F
         );
         ctx.method_25294(var21, var22, var21 + var15, var22 + 16, mix(-12964332, -7707624, var20));
         this.fit(ctx, this.t("открыть", "open"), var21 + 6, var22 + 4, var15 - 8, -1662404);
         this.spotClip(var21, var22, var15, 16, "boosty");
         var7 += var13;
      }

      return var7 + 8;
   }

   private int emeralds() {
      if (this.client.field_1724 == null) {
         return 0;
      } else {
         int var1 = 0;

         for (int var2 = 0; var2 < this.client.field_1724.method_31548().method_5439(); var2++) {
            class_1799 var3 = this.client.field_1724.method_31548().method_5438(var2);
            if (var3.method_31574(class_1802.field_8687)) {
               var1 += var3.method_7947();
            }
         }

         return var1;
      }
   }

   public boolean drag(double mouseX, double mouseY) {
      if (!this.draggingScroll) {
         return false;
      } else {
         double var5 = (mouseY - this.scrollBarY - this.scrollGrab) / Math.max(1, this.scrollBarH - this.scrollThumbH);
         this.scroll = (int)Math.round(Math.max(0.0, Math.min(1.0, var5)) * this.maxScroll);
         return true;
      }
   }

   public int lookW() {
      return this.lookW;
   }

   private void thumb(class_332 ctx, String shot, int x, int y, int w, int h) {
      class_2960 var7 = COVER_SEE;
      short var8 = 1672;
      short var9 = 941;
      if ("fire".equals(shot)) {
         var7 = PHOTO_FIRE;
         var8 = 480;
         var9 = 270;
      } else if ("gold".equals(shot)) {
         var7 = PHOTO_GOLD;
         var8 = 320;
         var9 = 180;
      } else if ("scorch".equals(shot)) {
         var7 = PHOTO_SCORCH;
         var8 = 480;
         var9 = 270;
      }

      this.tex(ctx, var7, x, y, w, h, var8, var9);
   }

   private void fit(class_332 ctx, String text, int x, int y, int maxW, int color) {
      if (maxW > 4 && text != null) {
         String var7 = this.client.field_1772.method_27527().method_27494(text, maxW, BROWSER_STYLE);
         if (!var7.equals(text)) {
            var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","...">(
               this.client.field_1772.method_27527().method_27494(text, Math.max(0, maxW - this.textWidth("...")), BROWSER_STYLE)
            );
         }

         ctx.method_51439(this.client.field_1772, font(var7), x, y, color, false);
      }
   }

   public String lookDraft() {
      return this.lookDraft;
   }

   private int roboticsSection(class_332 ctx, mv section, int x, int y, int w) {
      ctx.method_25294(x + 12, y, x + 15, y + 9, -1662404);
      int var6 = this.headline(ctx, this.en() ? section.enTitle() : section.ruTitle(), x + 22, y, w - 34, -9824) + 7;
      var6 = this.paragraph(ctx, this.en() ? section.en() : section.ru(), x + 12, var6, w - 24, -3286553, 12);
      ctx.method_25294(x + 12, var6 + 8, x + w - 12, var6 + 9, -14076086);
      return var6 + 23;
   }

   private void showStatus(int status) {
      this.toast(
         switch (status) {
            case 1 -> this.t("Посылка уже у вас. Чека телепорт не оставил.", "The parcel is already with you. The teleport left no receipt.");
            case 2 -> this.t("Изумрудов не хватает. Ферма ещё моргает.", "Not enough emeralds. The farm is still blinking.");
            case 3 -> this.t(
               "В руках тесно. Посылка легла к ногам и считает это вручением.",
               "Your hands are full. The parcel lay down at your feet and calls that delivery."
            );
            default -> this.t("Касса такое не проводит.", "The till will not ring that up.");
            case 5 -> this.t(
               "Наступил новый день: цены обновились. Проверьте сумму и повторите покупку.", "A new day brought new prices. Check the amount and buy again."
            );
         },
         90
      );
   }

   public boolean click(double mouseX, double mouseY) {
      if (this.scrollBarH > 0 && inside(mouseX, mouseY, this.scrollBarX - 2, this.scrollBarY, 6, this.scrollBarH)) {
         this.draggingScroll = true;
         this.scrollGrab = mouseY >= this.scrollThumbY && mouseY < this.scrollThumbY + this.scrollThumbH ? mouseY - this.scrollThumbY : this.scrollThumbH / 2.0;
         this.drag(mouseX, mouseY);
         return true;
      } else {
         for (int var5 = this.hotspots.size() - 1; var5 >= 0; var5--) {
            mq var6 = this.hotspots.get(var5);
            if (mouseX >= var6.x && mouseY >= var6.y && mouseX < var6.x + var6.w && mouseY < var6.y + var6.h) {
               return this.act(var6.id, mouseX);
            }
         }

         return false;
      }
   }

   private static void outline(class_332 ctx, int x, int y, int w, int h, int color) {
      if (w > 0 && h > 0) {
         ctx.method_25294(x, y, x + w, y + 1, color);
         ctx.method_25294(x, y + h - 1, x + w, y + h, color);
         ctx.method_25294(x, y, x + 1, y + h, color);
         ctx.method_25294(x + w - 1, y, x + w, y + h, color);
      }
   }
}
