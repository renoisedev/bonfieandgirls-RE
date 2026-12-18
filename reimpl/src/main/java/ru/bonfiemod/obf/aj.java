/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_7923
 */
package ru.bonfiemod.obf;

import java.lang.invoke.CallSite;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_7923;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.obf.Dk;
import ru.bonfiemod.obf.Dl;
import ru.bonfiemod.obf.Dm;
import ru.bonfiemod.obf.Dp;
import ru.bonfiemod.obf.Dq;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.KN;
import ru.bonfiemod.obf.KO;
import ru.bonfiemod.obf.KP;
import ru.bonfiemod.obf.KQ;
import ru.bonfiemod.obf.KR;

public final class aj {
    static final int MAX_FACTS = 4;
    static final long JUST_NOW_TICKS = 24000L;
    static final int MAX_JUST_NOW = 3;
    final List<String> lines = new ArrayList<String>(6);
    public static final int MAX_EPISODES = 5;

    public boolean isEmpty() {
        return this.lines.isEmpty();
    }

    static String goal(KP kP) {
        if (kP.kind() == KN.BRING && kP.item() != null) {
            return "bring you " + ((String)class_7923.field_41178.method_10221(kP.item()).method_12832());
        }
        return switch (kP.target()) {
            default -> throw new IncompatibleClassChangeError();
            case BIOME -> {                if (kP.biome() == null) {
                    yield "take you somewhere far away";
                }
                yield "take you to a " + ((String)kP.biome().method_29177().method_12832());
            }
            case VILLAGE -> "take you to a village";            case DIMENSION -> {                if (kP.dimension() == null) {
                    yield "take you to another world";
                }
                yield "take you to " + ((String)kP.dimension().method_29177().method_12832());
            }
            case HIGH -> "take you somewhere very high up";            case DEEP -> "take you deep underground";            case RAIN -> "stand out in the rain with you";            case CAMPFIRE -> "sit with you by a campfire at night";            case PET_DOG -> "get a tamed dog";            case PET_CAT -> "get a tamed cat";            case FURNISH -> "furnish your home properly";            case RIDE_MUSIC -> "carry you a long way with your music playing";            case BOSS -> {                if (kP.boss() == null) {
                    yield "defeat something huge";
                }
                yield "defeat a " + ((String)class_7923.field_41177.method_10221(kP.boss()).method_12832());
            }
            case NONE -> "do what you asked";        };
    }

    static String question(Dp dp) {
        return switch (dp) {
            default -> throw new IncompatibleClassChangeError();
            case PLACE -> "places he loves";            case DREAM -> "what he wants out of life";            case ABOUT_ME -> "what he likes about you";            case FEAR -> "what he is afraid of";            case FOOD -> "food he likes";            case EVENING -> "how he spends his evenings";            case HOME -> "what a home should be like";            case DANGER -> "how he feels about danger";            case LONELY -> "whether he gets lonely";            case WHY -> "why he built you";        };
    }

    public static aj capture(GirlEntity girlEntity) {
        List<String> list;
        String string;
        List<String> list2;
        String string2;
        String string3;
        aj aj2 = new aj();
        Dm dm = girlEntity.getMemory();
        long l = dm.firstDayOf(MemoryKind.FIRST_MEETING);
        if (l >= 0L) {
            aj2.put("days_together", Math.max(0L, dm.today() - l));
        }
        if (!(string3 = aj.describeEpisodes(dm)).isEmpty()) {
            aj2.put("you_lived_through", string3);
        }
        if (!(string2 = aj.describeFacts(girlEntity.getFacts())).isEmpty()) {
            aj2.put("what_he_told_you_about_himself", string2);
        }
        if (!(list2 = girlEntity.getTalkNotes().recent(8)).isEmpty()) {
            aj2.put("what_he_told_you_in_past_talks", String.join((CharSequence)"; ", list2));
        }
        if (!(string = aj.describeWish(girlEntity.getWishes())).isEmpty()) {
            aj2.put("your_own_request", string);
        }
        if (!(list = girlEntity.getThoughts().recent(3)).isEmpty()) {
            aj2.put("what_you_have_been_thinking", String.join((CharSequence)" | ", list));
        }
        return aj2;
    }

    public static String justHappened(GirlEntity girlEntity) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Dl dl : girlEntity.getMemory().recentWithin(24000L)) {
            if (!aj.isMoment(dl.kind())) continue;
            long l = Math.max(0L, girlEntity.method_37908().method_8510() - dl.worldTime()) / 1200L;
            arrayList.add(((String)aj.describe(dl.kind())) + " (" + ((String)(l < 1L ? "just now" : (l) + " min ago")) + ")");
            if (arrayList.size() < 3) continue;
            break;
        }
        return String.join((CharSequence)"; ", arrayList);
    }

    static boolean isMoment(MemoryKind memoryKind) {
        return switch (memoryKind) {
            default -> throw new IncompatibleClassChangeError();
            case FIRST_MEETING, CAVE, RAID, NETHER, END, RESCUE, GIFT, ACHIEVEMENT, ABANDONED, BOSS, DRAGON, RIDE, SLEEP, CLOSE_CALL, FIRST_DIAMOND, PLAYER_DEATH, WISH, NIGHT_HORDE, DEEP_MINING, STORM, NETHERITE, ELYTRA, TOTEM, BIRTHDAY -> true;            case NO_DEATHS, TOGETHER_WEEK, TOGETHER_FORTNIGHT, TOGETHER_MONTH, TOGETHER_HUNDRED, TALKS, CURIOUS, RIDE_MUSIC, SURVIVAL, JUBILEE -> false;        };
    }

    public String asPromptBlock() {
        return String.join((CharSequence)"\n", this.lines);
    }

    static String describeWish(KR kR) {
        KP kP = kR.getCurrent();
        if (kP == null) {
            return "";
        }
        return switch (kR.getState()) {
            default -> throw new IncompatibleClassChangeError();
            case NONE -> "";            case OFFERED -> "you have just asked him for something: " + ((String)aj.goal(kP)) + " — he has not answered yet";            case ACTIVE -> "he agreed to " + ((String)aj.goal(kP)) + ", and you are waiting (" + ((int)(kR.secondsLeft() / 60)) + " minutes left)";            case FULFILLED -> "he has just done what you asked: " + ((String)aj.goal(kP)) + " — you owe him a thank-you";        };
    }

    static String when(long l) {
        if (l <= 0L) {
            return "today";
        }
        if (l == 1L) {
            return "yesterday";
        }
        return ((long)l) + " days ago";
    }

    void put(String string, Object object) {
        this.lines.add((String)((Object)((String)string) + ": " + ((Object)object)));
    }

    static String describeEpisodes(Dm dm) {
        EnumMap<MemoryKind, Dk> enumMap = new EnumMap<MemoryKind, Dk>(MemoryKind.class);
        for (Dk object2 : dm.all()) {
            Dk n = (Dk)enumMap.get((Object)object2.kind());
            if (n != null && object2.day() <= n.day()) continue;
            enumMap.put(object2.kind(), object2);
        }
        enumMap.remove((Object)MemoryKind.FIRST_MEETING);
        ArrayList<Dk> arrayList = new ArrayList<>(enumMap.values());
        arrayList.sort((dk, dk2) -> {
            int n = Integer.compare(dk2.weight(), dk.weight());
            return n != 0 ? n : Long.compare(dk2.day(), dk.day());
        });
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Dk dk3 = (Dk)iterator.next();
            if (n >= 5) break;
            if (n > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append(aj.describe(dk3.kind())).append(" (").append(aj.when(dm.daysSince(dk3))).append(')');
            ++n;
        }
        return stringBuilder.toString();
    }

    static String describeFacts(Dq dq) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Dp dp : Dp.values()) {
            String string;
            int n = dq.answerIndex(dp);
            if (n < 0 || (string = class_2561.method_43471((String)dp.answerKey(n)).getString()).isBlank()) continue;
            arrayList.add(((String)aj.question(dp)) + " - " + (string.toLowerCase(Locale.ROOT)));
            if (arrayList.size() >= 4) break;
        }
        return String.join((CharSequence)"; ", arrayList);
    }

    static String describe(MemoryKind memoryKind) {
        return switch (memoryKind) {
            default -> throw new IncompatibleClassChangeError();
            case FIRST_MEETING -> "the day he built you and switched you on";            case CAVE -> "sitting deep underground together";            case RAID -> "a raid on a village you two lived through";            case NETHER -> "your trip to the Nether";            case END -> "your trip to the End";            case RESCUE -> "you pulling him back when he nearly died";            case GIFT -> "something he gave you";            case ACHIEVEMENT -> "an achievement he earned in front of you";            case ABANDONED -> "being left alone for a long time";            case BOSS -> "a big monster the two of you brought down";            case DRAGON -> "the Ender Dragon falling in front of you";            case RIDE -> "carrying him on your shoulders";            case SLEEP -> "sleeping side by side";            case CLOSE_CALL -> "your own brush with death";            case FIRST_DIAMOND -> "his first diamonds";            case PLAYER_DEATH -> "the time he died";            case NO_DEATHS -> "how long he has gone without dying";            case WISH -> "a request of yours that he granted";            case TOGETHER_WEEK -> "your first week together";            case TOGETHER_FORTNIGHT -> "two weeks together";            case TOGETHER_MONTH -> "a whole month together";            case TOGETHER_HUNDRED -> "a hundred days together";            case NIGHT_HORDE -> "the night a horde nearly finished him";            case DEEP_MINING -> "his long trip down in the mines";            case STORM -> "a thunderstorm you sat out together";            case NETHERITE -> "his first netherite";            case ELYTRA -> "his first elytra";            case TOTEM -> "his first totem of undying";            case TALKS -> "how much he talks to you";            case CURIOUS -> "how much he asks about you";            case RIDE_MUSIC -> "long roads ridden together with your music playing";            case BIRTHDAY -> "a birthday the two of you spent together";            case SURVIVAL -> "another milestone of days you have lived through together";            case JUBILEE -> "a great anniversary of your life together";        };
    }

    aj() {
    }
}
