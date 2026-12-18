package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents.ChatMessage;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.ai.AiTask;
import ru.bonfiemod.ai.AiTaskOffer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.profile.PlayerAction;
import net.minecraft.class_1657;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.A;
import ru.bonfiemod.obf.C;
import ru.bonfiemod.obf.Eg;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.F;
import ru.bonfiemod.obf.Fo;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.J;
import ru.bonfiemod.obf.K;
import ru.bonfiemod.obf.L;
import ru.bonfiemod.obf.Q;
import ru.bonfiemod.obf.T;
import ru.bonfiemod.obf.V;
import ru.bonfiemod.obf.ah;
import ru.bonfiemod.obf.aj;
import ru.bonfiemod.obf.am;
import ru.bonfiemod.obf.ao;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.i;
import ru.bonfiemod.obf.k;
import ru.bonfiemod.obf.l;
import ru.bonfiemod.obf.m;
import ru.bonfiemod.obf.o;
import ru.bonfiemod.obf.s;
import ru.bonfiemod.obf.u;
import ru.bonfiemod.obf.x;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.y;

public final class p {
   static final int DEEP_LENGTH_FACTOR = 4;
   static long sharedBusyUntil = -2305843009213693952L;
   static final Set<UUID> IN_FLIGHT = new HashSet<>();
   static final int MAX_QUESTION_CHARS = 400;
   static final String[] PLEASANT_WORDS = new String[]{
      "спасибо",
      "благодар",
      "красив",
      "мила",
      "прекрас",
      "чудес",
      "люблю",
      "нравишь",
      "умниц",
      "славн",
      "дорог",
      "солнышк",
      "лапочк",
      "добрая",
      "классн",
      "горжусь",
      "восхищ",
      "рад тебя",
      "рада тебя"
   };
   static final Pattern HEARD_MARKER = Pattern.compile("\\[\\s*heard\\s*:\\s*([^\\]]*)\\]", 2);
   static final String[][] FALLBACK_LINES = new String[][]{
      {"bonfie.ai.fallback.1", "bonfie.ai.fallback.2", "bonfie.ai.fallback.3", "bonfie.ai.fallback.4"},
      {"bonfie.ai.fallback.5", "bonfie.ai.fallback.6", "bonfie.ai.fallback.7", "bonfie.ai.fallback.8"},
      {"bonfie.ai.fallback.9", "bonfie.ai.fallback.10", "bonfie.ai.fallback.11", "bonfie.ai.fallback.12"},
      {"bonfie.ai.fallback.13", "bonfie.ai.fallback.14", "bonfie.ai.fallback.15", "bonfie.ai.fallback.16"},
      {"bonfie.ai.fallback.17", "bonfie.ai.fallback.18", "bonfie.ai.fallback.19", "bonfie.ai.fallback.20"},
      {
            "bonfie.elora.ai.fallback.1",
            "bonfie.elora.ai.fallback.2",
            "bonfie.elora.ai.fallback.3",
            "bonfie.elora.ai.fallback.4",
            "bonfie.elora.ai.fallback.5",
            "bonfie.elora.ai.fallback.6"
      },
      {
            "bonfie.lucia.ai.fallback.1",
            "bonfie.lucia.ai.fallback.2",
            "bonfie.lucia.ai.fallback.3",
            "bonfie.lucia.ai.fallback.4",
            "bonfie.lucia.ai.fallback.5",
            "bonfie.lucia.ai.fallback.6"
      },
      {
            "bonfie.rubie.ai.fallback.1",
            "bonfie.rubie.ai.fallback.2",
            "bonfie.rubie.ai.fallback.3",
            "bonfie.rubie.ai.fallback.4",
            "bonfie.rubie.ai.fallback.5",
            "bonfie.rubie.ai.fallback.6"
      },
      {
            "bonfie.goldie.ai.fallback.1",
            "bonfie.goldie.ai.fallback.2",
            "bonfie.goldie.ai.fallback.3",
            "bonfie.goldie.ai.fallback.4",
            "bonfie.goldie.ai.fallback.5",
            "bonfie.goldie.ai.fallback.6"
      },
      {
            "bonfie.malo.ai.fallback.1",
            "bonfie.malo.ai.fallback.2",
            "bonfie.malo.ai.fallback.3",
            "bonfie.malo.ai.fallback.4",
            "bonfie.malo.ai.fallback.5",
            "bonfie.malo.ai.fallback.6"
      },
      {
            "bonfie.renamon.ai.fallback.1",
            "bonfie.renamon.ai.fallback.2",
            "bonfie.renamon.ai.fallback.3",
            "bonfie.renamon.ai.fallback.4",
            "bonfie.renamon.ai.fallback.5",
            "bonfie.renamon.ai.fallback.6"
      },
      {
            "bonfie.roxy.ai.fallback.1",
            "bonfie.roxy.ai.fallback.2",
            "bonfie.roxy.ai.fallback.3",
            "bonfie.roxy.ai.fallback.4",
            "bonfie.roxy.ai.fallback.5",
            "bonfie.roxy.ai.fallback.6"
      },
      {
            "bonfie.miko.ai.fallback.1",
            "bonfie.miko.ai.fallback.2",
            "bonfie.miko.ai.fallback.3",
            "bonfie.miko.ai.fallback.4",
            "bonfie.miko.ai.fallback.5",
            "bonfie.miko.ai.fallback.6"
      },
      {
            "bonfie.nile.ai.fallback.1",
            "bonfie.nile.ai.fallback.2",
            "bonfie.nile.ai.fallback.3",
            "bonfie.nile.ai.fallback.4",
            "bonfie.nile.ai.fallback.5",
            "bonfie.nile.ai.fallback.6"
      },
      {
            "bonfie.sammy.ai.fallback.1",
            "bonfie.sammy.ai.fallback.2",
            "bonfie.sammy.ai.fallback.3",
            "bonfie.sammy.ai.fallback.4",
            "bonfie.sammy.ai.fallback.5",
            "bonfie.sammy.ai.fallback.6"
      },
      {
            "bonfie.poppi.ai.fallback.1",
            "bonfie.poppi.ai.fallback.2",
            "bonfie.poppi.ai.fallback.3",
            "bonfie.poppi.ai.fallback.4",
            "bonfie.poppi.ai.fallback.5",
            "bonfie.poppi.ai.fallback.6"
      },
      {
            "bonfie.celestia.ai.fallback.1",
            "bonfie.celestia.ai.fallback.2",
            "bonfie.celestia.ai.fallback.3",
            "bonfie.celestia.ai.fallback.4",
            "bonfie.celestia.ai.fallback.5",
            "bonfie.celestia.ai.fallback.6"
      },
      {
            "bonfie.ballora.ai.fallback.1",
            "bonfie.ballora.ai.fallback.2",
            "bonfie.ballora.ai.fallback.3",
            "bonfie.ballora.ai.fallback.4",
            "bonfie.ballora.ai.fallback.5",
            "bonfie.ballora.ai.fallback.6"
      },
      {
            "bonfie.ffreddy.ai.fallback.1",
            "bonfie.ffreddy.ai.fallback.2",
            "bonfie.ffreddy.ai.fallback.3",
            "bonfie.ffreddy.ai.fallback.4",
            "bonfie.ffreddy.ai.fallback.5",
            "bonfie.ffreddy.ai.fallback.6"
      },
      {
            "bonfie.ffoxy.ai.fallback.1",
            "bonfie.ffoxy.ai.fallback.2",
            "bonfie.ffoxy.ai.fallback.3",
            "bonfie.ffoxy.ai.fallback.4",
            "bonfie.ffoxy.ai.fallback.5",
            "bonfie.ffoxy.ai.fallback.6"
      },
      {
            "bonfie.lolbit.ai.fallback.1",
            "bonfie.lolbit.ai.fallback.2",
            "bonfie.lolbit.ai.fallback.3",
            "bonfie.lolbit.ai.fallback.4",
            "bonfie.lolbit.ai.fallback.5",
            "bonfie.lolbit.ai.fallback.6"
      },
      {
            "bonfie.tangle.ai.fallback.1",
            "bonfie.tangle.ai.fallback.2",
            "bonfie.tangle.ai.fallback.3",
            "bonfie.tangle.ai.fallback.4",
            "bonfie.tangle.ai.fallback.5",
            "bonfie.tangle.ai.fallback.6"
      },
      {
            "bonfie.ankha.ai.fallback.1",
            "bonfie.ankha.ai.fallback.2",
            "bonfie.ankha.ai.fallback.3",
            "bonfie.ankha.ai.fallback.4",
            "bonfie.ankha.ai.fallback.5",
            "bonfie.ankha.ai.fallback.6"
      },
      {
            "bonfie.vilma.ai.fallback.1",
            "bonfie.vilma.ai.fallback.2",
            "bonfie.vilma.ai.fallback.3",
            "bonfie.vilma.ai.fallback.4",
            "bonfie.vilma.ai.fallback.5",
            "bonfie.vilma.ai.fallback.6"
      },
      {
            "bonfie.eliza.ai.fallback.1",
            "bonfie.eliza.ai.fallback.2",
            "bonfie.eliza.ai.fallback.3",
            "bonfie.eliza.ai.fallback.4",
            "bonfie.eliza.ai.fallback.5",
            "bonfie.eliza.ai.fallback.6"
      },
      {
            "bonfie.enni.ai.fallback.1",
            "bonfie.enni.ai.fallback.2",
            "bonfie.enni.ai.fallback.3",
            "bonfie.enni.ai.fallback.4",
            "bonfie.enni.ai.fallback.5",
            "bonfie.enni.ai.fallback.6"
      },
      {
            "bonfie.fluttershy.ai.fallback.1",
            "bonfie.fluttershy.ai.fallback.2",
            "bonfie.fluttershy.ai.fallback.3",
            "bonfie.fluttershy.ai.fallback.4",
            "bonfie.fluttershy.ai.fallback.5",
            "bonfie.fluttershy.ai.fallback.6"
      },
      {
            "bonfie.rorre.ai.fallback.1",
            "bonfie.rorre.ai.fallback.2",
            "bonfie.rorre.ai.fallback.3",
            "bonfie.rorre.ai.fallback.4",
            "bonfie.rorre.ai.fallback.5",
            "bonfie.rorre.ai.fallback.6"
      },
      {
            "bonfie.tsira.ai.fallback.1",
            "bonfie.tsira.ai.fallback.2",
            "bonfie.tsira.ai.fallback.3",
            "bonfie.tsira.ai.fallback.4",
            "bonfie.tsira.ai.fallback.5",
            "bonfie.tsira.ai.fallback.6"
      },
      {
            "bonfie.ari.ai.fallback.1",
            "bonfie.ari.ai.fallback.2",
            "bonfie.ari.ai.fallback.3",
            "bonfie.ari.ai.fallback.4",
            "bonfie.ari.ai.fallback.5",
            "bonfie.ari.ai.fallback.6"
      },
      {
            "bonfie.siera.ai.fallback.1",
            "bonfie.siera.ai.fallback.2",
            "bonfie.siera.ai.fallback.3",
            "bonfie.siera.ai.fallback.4",
            "bonfie.siera.ai.fallback.5",
            "bonfie.siera.ai.fallback.6"
      },
      {
            "bonfie.femmi.ai.fallback.1",
            "bonfie.femmi.ai.fallback.2",
            "bonfie.femmi.ai.fallback.3",
            "bonfie.femmi.ai.fallback.4",
            "bonfie.femmi.ai.fallback.5",
            "bonfie.femmi.ai.fallback.6"
      },
      {
            "bonfie.makima.ai.fallback.1",
            "bonfie.makima.ai.fallback.2",
            "bonfie.makima.ai.fallback.3",
            "bonfie.makima.ai.fallback.4",
            "bonfie.makima.ai.fallback.5",
            "bonfie.makima.ai.fallback.6"
      },
      {"bonfie.mob.nyx.ambient.fallback"},
      {"bonfie.mob.skelliga.ambient.fallback"},
      {"bonfie.mob.kaboom.ambient.fallback"}
   };
   static final String[][] TOO_SAD_LINES = new String[][]{
      {"bonfie.ai.too_sad.1", "bonfie.ai.too_sad.2", "bonfie.ai.too_sad.3", "bonfie.ai.too_sad.4"},
      {"bonfie.ai.too_sad.5", "bonfie.ai.too_sad.6", "bonfie.ai.too_sad.7", "bonfie.ai.too_sad.8"},
      {"bonfie.ai.too_sad.9", "bonfie.ai.too_sad.10", "bonfie.ai.too_sad.11", "bonfie.ai.too_sad.12"},
      {"bonfie.ai.too_sad.13", "bonfie.ai.too_sad.14", "bonfie.ai.too_sad.15", "bonfie.ai.too_sad.16"},
      {"bonfie.ai.too_sad.17", "bonfie.ai.too_sad.18", "bonfie.ai.too_sad.19", "bonfie.ai.too_sad.20"},
      {
            "bonfie.elora.ai.too_sad.1",
            "bonfie.elora.ai.too_sad.2",
            "bonfie.elora.ai.too_sad.3",
            "bonfie.elora.ai.too_sad.4",
            "bonfie.elora.ai.too_sad.5",
            "bonfie.elora.ai.too_sad.6"
      },
      {
            "bonfie.lucia.ai.too_sad.1",
            "bonfie.lucia.ai.too_sad.2",
            "bonfie.lucia.ai.too_sad.3",
            "bonfie.lucia.ai.too_sad.4",
            "bonfie.lucia.ai.too_sad.5",
            "bonfie.lucia.ai.too_sad.6"
      },
      {
            "bonfie.rubie.ai.too_sad.1",
            "bonfie.rubie.ai.too_sad.2",
            "bonfie.rubie.ai.too_sad.3",
            "bonfie.rubie.ai.too_sad.4",
            "bonfie.rubie.ai.too_sad.5",
            "bonfie.rubie.ai.too_sad.6"
      },
      {
            "bonfie.goldie.ai.too_sad.1",
            "bonfie.goldie.ai.too_sad.2",
            "bonfie.goldie.ai.too_sad.3",
            "bonfie.goldie.ai.too_sad.4",
            "bonfie.goldie.ai.too_sad.5",
            "bonfie.goldie.ai.too_sad.6"
      },
      {
            "bonfie.malo.ai.too_sad.1",
            "bonfie.malo.ai.too_sad.2",
            "bonfie.malo.ai.too_sad.3",
            "bonfie.malo.ai.too_sad.4",
            "bonfie.malo.ai.too_sad.5",
            "bonfie.malo.ai.too_sad.6"
      },
      {
            "bonfie.renamon.ai.too_sad.1",
            "bonfie.renamon.ai.too_sad.2",
            "bonfie.renamon.ai.too_sad.3",
            "bonfie.renamon.ai.too_sad.4",
            "bonfie.renamon.ai.too_sad.5",
            "bonfie.renamon.ai.too_sad.6"
      },
      {
            "bonfie.roxy.ai.too_sad.1",
            "bonfie.roxy.ai.too_sad.2",
            "bonfie.roxy.ai.too_sad.3",
            "bonfie.roxy.ai.too_sad.4",
            "bonfie.roxy.ai.too_sad.5",
            "bonfie.roxy.ai.too_sad.6"
      },
      {
            "bonfie.miko.ai.too_sad.1",
            "bonfie.miko.ai.too_sad.2",
            "bonfie.miko.ai.too_sad.3",
            "bonfie.miko.ai.too_sad.4",
            "bonfie.miko.ai.too_sad.5",
            "bonfie.miko.ai.too_sad.6"
      },
      {
            "bonfie.nile.ai.too_sad.1",
            "bonfie.nile.ai.too_sad.2",
            "bonfie.nile.ai.too_sad.3",
            "bonfie.nile.ai.too_sad.4",
            "bonfie.nile.ai.too_sad.5",
            "bonfie.nile.ai.too_sad.6"
      },
      {
            "bonfie.sammy.ai.too_sad.1",
            "bonfie.sammy.ai.too_sad.2",
            "bonfie.sammy.ai.too_sad.3",
            "bonfie.sammy.ai.too_sad.4",
            "bonfie.sammy.ai.too_sad.5",
            "bonfie.sammy.ai.too_sad.6"
      },
      {
            "bonfie.poppi.ai.too_sad.1",
            "bonfie.poppi.ai.too_sad.2",
            "bonfie.poppi.ai.too_sad.3",
            "bonfie.poppi.ai.too_sad.4",
            "bonfie.poppi.ai.too_sad.5",
            "bonfie.poppi.ai.too_sad.6"
      },
      {
            "bonfie.celestia.ai.too_sad.1",
            "bonfie.celestia.ai.too_sad.2",
            "bonfie.celestia.ai.too_sad.3",
            "bonfie.celestia.ai.too_sad.4",
            "bonfie.celestia.ai.too_sad.5",
            "bonfie.celestia.ai.too_sad.6"
      },
      {
            "bonfie.ballora.ai.too_sad.1",
            "bonfie.ballora.ai.too_sad.2",
            "bonfie.ballora.ai.too_sad.3",
            "bonfie.ballora.ai.too_sad.4",
            "bonfie.ballora.ai.too_sad.5",
            "bonfie.ballora.ai.too_sad.6"
      },
      {
            "bonfie.ffreddy.ai.too_sad.1",
            "bonfie.ffreddy.ai.too_sad.2",
            "bonfie.ffreddy.ai.too_sad.3",
            "bonfie.ffreddy.ai.too_sad.4",
            "bonfie.ffreddy.ai.too_sad.5",
            "bonfie.ffreddy.ai.too_sad.6"
      },
      {
            "bonfie.ffoxy.ai.too_sad.1",
            "bonfie.ffoxy.ai.too_sad.2",
            "bonfie.ffoxy.ai.too_sad.3",
            "bonfie.ffoxy.ai.too_sad.4",
            "bonfie.ffoxy.ai.too_sad.5",
            "bonfie.ffoxy.ai.too_sad.6"
      },
      {
            "bonfie.lolbit.ai.too_sad.1",
            "bonfie.lolbit.ai.too_sad.2",
            "bonfie.lolbit.ai.too_sad.3",
            "bonfie.lolbit.ai.too_sad.4",
            "bonfie.lolbit.ai.too_sad.5",
            "bonfie.lolbit.ai.too_sad.6"
      },
      {
            "bonfie.tangle.ai.too_sad.1",
            "bonfie.tangle.ai.too_sad.2",
            "bonfie.tangle.ai.too_sad.3",
            "bonfie.tangle.ai.too_sad.4",
            "bonfie.tangle.ai.too_sad.5",
            "bonfie.tangle.ai.too_sad.6"
      },
      {
            "bonfie.ankha.ai.too_sad.1",
            "bonfie.ankha.ai.too_sad.2",
            "bonfie.ankha.ai.too_sad.3",
            "bonfie.ankha.ai.too_sad.4",
            "bonfie.ankha.ai.too_sad.5",
            "bonfie.ankha.ai.too_sad.6"
      },
      {
            "bonfie.vilma.ai.too_sad.1",
            "bonfie.vilma.ai.too_sad.2",
            "bonfie.vilma.ai.too_sad.3",
            "bonfie.vilma.ai.too_sad.4",
            "bonfie.vilma.ai.too_sad.5",
            "bonfie.vilma.ai.too_sad.6"
      },
      {
            "bonfie.eliza.ai.too_sad.1",
            "bonfie.eliza.ai.too_sad.2",
            "bonfie.eliza.ai.too_sad.3",
            "bonfie.eliza.ai.too_sad.4",
            "bonfie.eliza.ai.too_sad.5",
            "bonfie.eliza.ai.too_sad.6"
      },
      {
            "bonfie.enni.ai.too_sad.1",
            "bonfie.enni.ai.too_sad.2",
            "bonfie.enni.ai.too_sad.3",
            "bonfie.enni.ai.too_sad.4",
            "bonfie.enni.ai.too_sad.5",
            "bonfie.enni.ai.too_sad.6"
      },
      {
            "bonfie.fluttershy.ai.too_sad.1",
            "bonfie.fluttershy.ai.too_sad.2",
            "bonfie.fluttershy.ai.too_sad.3",
            "bonfie.fluttershy.ai.too_sad.4",
            "bonfie.fluttershy.ai.too_sad.5",
            "bonfie.fluttershy.ai.too_sad.6"
      },
      {
            "bonfie.rorre.ai.too_sad.1",
            "bonfie.rorre.ai.too_sad.2",
            "bonfie.rorre.ai.too_sad.3",
            "bonfie.rorre.ai.too_sad.4",
            "bonfie.rorre.ai.too_sad.5",
            "bonfie.rorre.ai.too_sad.6"
      },
      {
            "bonfie.tsira.ai.too_sad.1",
            "bonfie.tsira.ai.too_sad.2",
            "bonfie.tsira.ai.too_sad.3",
            "bonfie.tsira.ai.too_sad.4",
            "bonfie.tsira.ai.too_sad.5",
            "bonfie.tsira.ai.too_sad.6"
      },
      {
            "bonfie.ari.ai.too_sad.1",
            "bonfie.ari.ai.too_sad.2",
            "bonfie.ari.ai.too_sad.3",
            "bonfie.ari.ai.too_sad.4",
            "bonfie.ari.ai.too_sad.5",
            "bonfie.ari.ai.too_sad.6"
      },
      {
            "bonfie.siera.ai.too_sad.1",
            "bonfie.siera.ai.too_sad.2",
            "bonfie.siera.ai.too_sad.3",
            "bonfie.siera.ai.too_sad.4",
            "bonfie.siera.ai.too_sad.5",
            "bonfie.siera.ai.too_sad.6"
      },
      {
            "bonfie.femmi.ai.too_sad.1",
            "bonfie.femmi.ai.too_sad.2",
            "bonfie.femmi.ai.too_sad.3",
            "bonfie.femmi.ai.too_sad.4",
            "bonfie.femmi.ai.too_sad.5",
            "bonfie.femmi.ai.too_sad.6"
      },
      {
            "bonfie.makima.ai.too_sad.1",
            "bonfie.makima.ai.too_sad.2",
            "bonfie.makima.ai.too_sad.3",
            "bonfie.makima.ai.too_sad.4",
            "bonfie.makima.ai.too_sad.5",
            "bonfie.makima.ai.too_sad.6"
      },
      {"bonfie.mob.nyx.ambient.too_sad"},
      {"bonfie.mob.skelliga.ambient.too_sad"},
      {"bonfie.mob.kaboom.ambient.too_sad"}
   };
   static final Map<UUID, Long> LAST_ASK = new HashMap<>();

   static int variantIndex(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> 1;
            case FEXA -> 2;
            case FRENNI -> 3;
            case MARIE -> 4;
            case ELORA -> 5;
            case LUCIA -> 6;
            case RUBIE -> 7;
            case GOLDIE -> 8;
            case MALO -> 9;
            case RENAMON -> 10;
            case ROXY -> 11;
            case MIKO -> 12;
            case NILE -> 13;
            case SAMMY -> 14;
            case POPPI -> 15;
            case CELESTIA -> 16;
            case BALLORA -> 17;
            case FFREDDY -> 18;
            case FFOXY -> 19;
            case LOLBIT -> 20;
            case ANKHA -> 22;
            case VILMA -> 23;
            case ELIZA -> 24;
            case ENNI -> 25;
            case FLUTTERSHY -> 26;
            case RORRE -> 27;
            case TSIRA -> 28;
            case ARI -> 29;
            case SIERA -> 30;
            case FEMMI -> 31;
            case MAKIMA -> 32;
            case TANGLE -> 21;
            case NYX -> 33;
            case SKELLIGA -> 34;
            case KABOOM -> 35;
         };
      } else {
         return 0;
      }
   }

   static o takeHeard(String reply) {
      if (reply == null) {
         return new o(null, null);
      } else {
         Matcher var1 = HEARD_MARKER.matcher(reply);
         if (!var1.find()) {
            return new o(null, reply);
         } else {
            String var2 = var1.group(1).trim();
            return new o(var2, var1.replaceAll(" ").replaceAll("\\s+", " ").trim());
         }
      }
   }

   p() {
   }

   static void onChat(class_3222 player, String raw) {
      u var2 = u.get();
      if (var2.isEnabled()) {
         MinecraftServer var3 = player.method_5682();
         if (var3 != null) {
            k var4 = l.resolve(player, raw);
            if (var4 != null) {
               GirlEntity var5 = var4.girl();
               if (isPleasant(var4.text())) {
                  var5.triggerDynamicSmile();
               }

               ask(player, var5, var4.text(), null);
            }
         }
      }
   }

   static void ask(class_3222 player, GirlEntity girl, String text, byte[] audioWav) {
      u var4 = u.get();
      MinecraftServer var5 = player.method_5682();
      if (var5 != null) {
         if (girl.isChatEnabled()) {
            if (!girl.isPoweredOff()) {
               boolean var6 = audioWav != null && audioWav.length > 0;
               UUID var7 = player.method_5667();
               if (!IN_FLIGHT.contains(var7)) {
                  if (Eg.bandOf(girl).refusesToTalk()) {
                     long var18 = var5.method_3780();
                     Long var19 = LAST_ASK.get(var7);
                     if (var19 == null || var18 - var19 >= var4.getCooldownSeconds() * 20L) {
                        LAST_ASK.put(var7, var18);
                        girl.sayTo(player, co.pick(girl, "ai/too_sad", TOO_SAD_LINES[variantIndex(girl)]));
                     }
                  } else {
                     long var8 = var5.method_3780();
                     Long var10 = LAST_ASK.get(var7);
                     if (var10 == null || var8 - var10 >= var4.getCooldownSeconds() * 20L) {
                        LAST_ASK.put(var7, var8);
                        girl.markInteraction();
                        Fo.recordFor(girl, player, PlayerAction.TALK);
                        y.focus(var7, girl.method_5667(), var8);
                        A var11 = var4.resolveFor(var7);
                        List<A> var12 = var4.chainFor(var7);
                        if (!var11.isUsable()) {
                           fallback(girl, player);
                        } else {
                           if (var11.isShared()) {
                              if (var8 < sharedBusyUntil) {
                                 fallback(girl, player);
                                 return;
                              }

                              sharedBusyUntil = var8 + var4.getSharedGapSeconds() * 20L;
                           }

                           String var13 = trim(text, 400);
                           boolean var14 = girl.isDeepTalk();
                           String var15 = Q.build(
                              var4,
                              ah.capture(girl, player),
                              aj.capture(girl),
                              girl.getProfile().asPromptBlock(),
                              AiTask.idsFor(girl),
                              K.idsFor(girl),
                              var6,
                              L.rule(player),
                              var14,
                              ah.instructionFor(girl),
                              ao.forGirl(girl)
                           );
                           List<x> var16 = y.history(var7, girl.method_5667());
                           if (!var6) {
                              y.remember(var7, girl.method_5667(), true, var13);
                           }

                           IN_FLIGHT.add(var7);
                           girl.requestActionForced("think_pose");
                           m var17 = m.audio(audioWav);
                           if (am.wanted(var13) && s.supportsVision(var11)) {
                              am.request(player, png -> send(var5, var12, var4, var15, var16, var13, var17.withImage(png), var7, girl, var6));
                           } else {
                              send(var5, var12, var4, var15, var16, var13, var17, var7, girl, var6);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static void finish(MinecraftServer minecraftServer, UUID uUID, GirlEntity girlEntity, String string, Throwable throwable, boolean bl) {
        String string2;
        o o2;
        IN_FLIGHT.remove(uUID);
        class_3222 class_32222 = minecraftServer.method_3760().method_14602(uUID);
        if (class_32222 == null) {
            return;
        }
        if (girlEntity.method_31481() || !girlEntity.method_5805()) {
            return;
        }
        if (girlEntity.method_6113()) {
            return;
        }
        boolean bl2 = girlEntity.isDeepTalk();
        T t = u.get().isStructuredActions() ? T.parse(string) : T.plain(string);
        girlEntity.getThoughts().remember(t.thought());
        o o3 = o2 = t.heard() != null ? new o(t.heard(), t.dialogue()) : p.takeHeard(t.dialogue());
        if (bl && p.echoesGirl(o2.text(), y.history(uUID, girlEntity.method_5667()))) {
            class_32222.method_7353((class_2561)class_2561.method_43471((String)"bonfie.ai.voice_unclear").method_27692(class_124.field_1080), false);
            return;
        }
        if (girlEntity.getTalkNotes().remember(t.remember())) {
            System.out.println((String)((Object)("[Bonfie] " + ((String)girlEntity.method_5477().getString()) + " запомнила: " + (girlEntity.getTalkNotes().recent(1).get(0)))));
        }
        AiTaskOffer.Parsed parsed = AiTaskOffer.parse(o2.rest(), girlEntity);
        int n2 = u.get().getMaxReplyChars() * (bl2 ? 4 : 1);
        String string3 = string2 = throwable == null ? p.sanitize(parsed.text(), n2) : null;
        if (string2 == null || string2.isEmpty()) {
            if (throwable != null) {
                System.err.println((String)((Object)("[Bonfie] Свободный диалог: ответа нет — " + ((String)F.describe(throwable)) + " (подробнее: «Настройки» -> «Состояние ИИ»)")));
            }
            if (!bl) {
                y.forgetLast(uUID, girlEntity.method_5667());
            }
            p.fallback(girlEntity, class_32222);
            return;
        }
        if (bl) {
            String string4 = o2.text() == null || o2.text().isBlank() ? "(voice message)" : o2.text();
            y.remember(uUID, girlEntity.method_5667(), true, string4);
            if (p.isPleasant(string4)) {
                girlEntity.triggerDynamicSmile();
            }
            if (o2.text() != null && !o2.text().isBlank()) {
                class_32222.method_7353((class_2561)class_2561.method_43469((String)"bonfie.ai.voice_heard", (Object[])new Object[]{p.sanitize(o2.text(), 120)}).method_27692(class_124.field_1063), false);
            }
        }
        y.focus(uUID, girlEntity.method_5667(), minecraftServer.method_3780());
        if (bl2) {
            co.sayVoiced(girlEntity, (class_1657)class_32222, (class_2561)class_2561.method_43470((String)string2), SpeechPriority.RESPONSE, null);
        } else {
            co.sayTyped(girlEntity, (class_1657)class_32222, (class_2561)class_2561.method_43470((String)string2));
        }
        girlEntity.playTalkSound();
        i.run(girlEntity, class_32222, t);
        if (parsed.task() != null) {
            AiTaskOffer.offer(uUID, girlEntity.method_5667(), parsed.task(), minecraftServer.method_3780());
            Ev.sendAiTaskOffer(class_32222, girlEntity, parsed.task());
        }
    }

   static String trim(String text, int maxChars) {
      if (text.length() <= maxChars) {
         return text;
      } else {
         String var2 = text.substring(0, maxChars);
         int var3 = var2.lastIndexOf(32);
         if (var3 > maxChars / 2) {
            var2 = var2.substring(0, var3);
         }

         return (var2.trim()) + "…";
      }
   }

   public static void onVoice(class_3222 player, int girlEntityId, byte[] wav) {
      u var3 = u.get();
      if (var3.isEnabled()) {
         MinecraftServer var4 = player.method_5682();
         if (var4 != null) {
            GirlEntity var5 = l.listener(player, girlEntityId);
            if (var5 != null) {
               if (!s.supportsVoiceInput(var3.resolveFor(player.method_5667()))) {
                  player.method_7353(class_2561.method_43471("bonfie.ai.voice_unsupported").method_27692(class_124.field_1080), true);
               } else {
                  ask(player, var5, "", wav);
               }
            }
         }
      }
   }

   static String normalizeForEcho(String text) {
      if (text == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder(text.length());

         for (char var5 : text.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetterOrDigit(var5)) {
               var1.append(var5);
            }
         }

         return var1.toString();
      }
   }

   public static String sanitize(String raw, int maxChars) {
      if (raw == null) {
         return null;
      } else {
         String var2 = raw.replaceAll("(?s)§.", "").replace("§", "").replace("*", "").replace("`", "").replace("#", "").replaceAll("\\s+", " ").trim();
         if (var2.length() >= 2) {
            char var3 = var2.charAt(0);
            char var4 = var2.charAt(var2.length() - 1);
            boolean var5 = var3 == '"' && var4 == '"' || var3 == 171 && var4 == 187 || var3 == '\'' && var4 == '\'';
            if (var5) {
               var2 = var2.substring(1, var2.length() - 1).trim();
            }
         }

         return trim(var2, maxChars);
      }
   }

   public static void register() {
      ServerMessageEvents.CHAT_MESSAGE.register((ChatMessage)(message, sender, params) -> onChat(sender, message.method_46291().getString()));
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         UUID var2 = handler.field_14140.method_5667();
         y.forgetPlayer(var2);
         AiTaskOffer.forgetPlayer(var2);
         J.forgetPlayer(var2);
         V.forgetPlayer(var2);
         am.forgetPlayer(var2);
         LAST_ASK.remove(var2);
         IN_FLIGHT.remove(var2);
      });
   }

   static boolean echoesGirl(String heard, List<x> history) {
      String var2 = normalizeForEcho(heard);
      if (var2.length() < 8) {
         return false;
      } else {
         for (x var4 : history) {
            if (!var4.fromPlayer()) {
               String var5 = normalizeForEcho(var4.text());
               if (var5.length() >= 8 && (var5.contains(var2) || var2.contains(var5))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   static void send(
      MinecraftServer server,
      List<A> chain,
      u config,
      String system,
      List<x> history,
      String question,
      m attachments,
      UUID playerId,
      GirlEntity girl,
      boolean voice
   ) {
      s.askWithFailover(chain, config, system, history, question, attachments, C.CHAT)
         .whenComplete((reply, error) -> server.execute(() -> finish(server, playerId, girl, reply, error, voice)));
   }

   static void fallback(GirlEntity girl, class_3222 player) {
      String[] var2 = FALLBACK_LINES[variantIndex(girl)];
      String var3 = co.pick(girl, "ai/fallback", var2);
      girl.sayTo(player, var3);
   }

   static boolean isPleasant(String text) {
      if (text != null && !text.isBlank()) {
         String var1 = text.toLowerCase(Locale.ROOT);

         for (String var5 : PLEASANT_WORDS) {
            if (var1.contains(var5)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
