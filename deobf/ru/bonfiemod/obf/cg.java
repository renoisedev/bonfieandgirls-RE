package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1738;
import net.minecraft.class_1740;
import net.minecraft.class_1741;
import net.minecraft.class_1743;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1792;
import net.minecraft.class_1794;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1810;
import net.minecraft.class_1821;
import net.minecraft.class_1829;
import net.minecraft.class_1831;
import net.minecraft.class_1832;
import net.minecraft.class_1834;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2199;
import net.minecraft.class_2238;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2363;
import net.minecraft.class_2387;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2619;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3468;
import net.minecraft.class_3481;
import net.minecraft.class_3708;
import net.minecraft.class_3765;
import net.minecraft.class_3922;
import net.minecraft.class_4174;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.memory.MemoryKind;

public final class cg {
   private static final int CAVE_CD = 3600;
   private static final String[][][] SURFACE_LINES = new String[][][]{
      {
            {
                  "bonfie.liveliness_reactions.105",
                  "bonfie.liveliness_reactions.106",
                  "bonfie.liveliness_reactions.107",
                  "bonfie.liveliness_reactions.108",
                  "bonfie.liveliness_reactions.109"
            },
            {
                  "bonfie.liveliness_reactions.110",
                  "bonfie.liveliness_reactions.111",
                  "bonfie.liveliness_reactions.112",
                  "bonfie.liveliness_reactions.113",
                  "bonfie.liveliness_reactions.114"
            },
            {
                  "bonfie.liveliness_reactions.115",
                  "bonfie.liveliness_reactions.116",
                  "bonfie.liveliness_reactions.117",
                  "bonfie.liveliness_reactions.118",
                  "bonfie.liveliness_reactions.119"
            },
            {
                  "bonfie.liveliness_reactions.120",
                  "bonfie.liveliness_reactions.121",
                  "bonfie.liveliness_reactions.122",
                  "bonfie.liveliness_reactions.123",
                  "bonfie.liveliness_reactions.124"
            },
            {
                  "bonfie.liveliness_reactions.531",
                  "bonfie.liveliness_reactions.532",
                  "bonfie.liveliness_reactions.533",
                  "bonfie.liveliness_reactions.534",
                  "bonfie.liveliness_reactions.535"
            },
            {
                  "bonfie.elora.liveliness.surface_stone.1",
                  "bonfie.elora.liveliness.surface_stone.2",
                  "bonfie.elora.liveliness.surface_stone.3",
                  "bonfie.elora.liveliness.surface_stone.4",
                  "bonfie.elora.liveliness.surface_stone.5"
            },
            {
                  "bonfie.lucia.liveliness.surface_stone.1",
                  "bonfie.lucia.liveliness.surface_stone.2",
                  "bonfie.lucia.liveliness.surface_stone.3",
                  "bonfie.lucia.liveliness.surface_stone.4",
                  "bonfie.lucia.liveliness.surface_stone.5"
            },
            {
                  "bonfie.rubie.liveliness.surface_stone.1",
                  "bonfie.rubie.liveliness.surface_stone.2",
                  "bonfie.rubie.liveliness.surface_stone.3",
                  "bonfie.rubie.liveliness.surface_stone.4",
                  "bonfie.rubie.liveliness.surface_stone.5"
            },
            {
                  "bonfie.goldie.liveliness.surface_stone.1",
                  "bonfie.goldie.liveliness.surface_stone.2",
                  "bonfie.goldie.liveliness.surface_stone.3",
                  "bonfie.goldie.liveliness.surface_stone.4",
                  "bonfie.goldie.liveliness.surface_stone.5"
            },
            {
                  "bonfie.malo.liveliness.surface_stone.1",
                  "bonfie.malo.liveliness.surface_stone.2",
                  "bonfie.malo.liveliness.surface_stone.3",
                  "bonfie.malo.liveliness.surface_stone.4",
                  "bonfie.malo.liveliness.surface_stone.5"
            },
            {
                  "bonfie.renamon.liveliness.surface_stone.1",
                  "bonfie.renamon.liveliness.surface_stone.2",
                  "bonfie.renamon.liveliness.surface_stone.3",
                  "bonfie.renamon.liveliness.surface_stone.4",
                  "bonfie.renamon.liveliness.surface_stone.5"
            },
            {
                  "bonfie.roxy.liveliness.surface_stone.1",
                  "bonfie.roxy.liveliness.surface_stone.2",
                  "bonfie.roxy.liveliness.surface_stone.3",
                  "bonfie.roxy.liveliness.surface_stone.4",
                  "bonfie.roxy.liveliness.surface_stone.5"
            },
            {
                  "bonfie.miko.liveliness.surface_stone.1",
                  "bonfie.miko.liveliness.surface_stone.2",
                  "bonfie.miko.liveliness.surface_stone.3",
                  "bonfie.miko.liveliness.surface_stone.4",
                  "bonfie.miko.liveliness.surface_stone.5"
            },
            {
                  "bonfie.nile.liveliness.surface_stone.1",
                  "bonfie.nile.liveliness.surface_stone.2",
                  "bonfie.nile.liveliness.surface_stone.3",
                  "bonfie.nile.liveliness.surface_stone.4",
                  "bonfie.nile.liveliness.surface_stone.5"
            },
            {
                  "bonfie.sammy.liveliness.surface_stone.1",
                  "bonfie.sammy.liveliness.surface_stone.2",
                  "bonfie.sammy.liveliness.surface_stone.3",
                  "bonfie.sammy.liveliness.surface_stone.4",
                  "bonfie.sammy.liveliness.surface_stone.5"
            },
            {
                  "bonfie.poppi.liveliness.surface_stone.1",
                  "bonfie.poppi.liveliness.surface_stone.2",
                  "bonfie.poppi.liveliness.surface_stone.3",
                  "bonfie.poppi.liveliness.surface_stone.4",
                  "bonfie.poppi.liveliness.surface_stone.5"
            },
            {
                  "bonfie.celestia.liveliness.surface_stone.1",
                  "bonfie.celestia.liveliness.surface_stone.2",
                  "bonfie.celestia.liveliness.surface_stone.3",
                  "bonfie.celestia.liveliness.surface_stone.4",
                  "bonfie.celestia.liveliness.surface_stone.5"
            },
            {
                  "bonfie.ballora.liveliness.surface_stone.1",
                  "bonfie.ballora.liveliness.surface_stone.2",
                  "bonfie.ballora.liveliness.surface_stone.3",
                  "bonfie.ballora.liveliness.surface_stone.4",
                  "bonfie.ballora.liveliness.surface_stone.5"
            },
            {
                  "bonfie.ffreddy.liveliness.surface_stone.1",
                  "bonfie.ffreddy.liveliness.surface_stone.2",
                  "bonfie.ffreddy.liveliness.surface_stone.3",
                  "bonfie.ffreddy.liveliness.surface_stone.4",
                  "bonfie.ffreddy.liveliness.surface_stone.5"
            },
            {
                  "bonfie.ffoxy.liveliness.surface_stone.1",
                  "bonfie.ffoxy.liveliness.surface_stone.2",
                  "bonfie.ffoxy.liveliness.surface_stone.3",
                  "bonfie.ffoxy.liveliness.surface_stone.4",
                  "bonfie.ffoxy.liveliness.surface_stone.5"
            },
            {
                  "bonfie.lolbit.liveliness.surface_stone.1",
                  "bonfie.lolbit.liveliness.surface_stone.2",
                  "bonfie.lolbit.liveliness.surface_stone.3",
                  "bonfie.lolbit.liveliness.surface_stone.4",
                  "bonfie.lolbit.liveliness.surface_stone.5"
            },
            {
                  "bonfie.tangle.liveliness.surface_stone.1",
                  "bonfie.tangle.liveliness.surface_stone.2",
                  "bonfie.tangle.liveliness.surface_stone.3",
                  "bonfie.tangle.liveliness.surface_stone.4",
                  "bonfie.tangle.liveliness.surface_stone.5"
            },
            {
                  "bonfie.ankha.liveliness.surface_stone.1",
                  "bonfie.ankha.liveliness.surface_stone.2",
                  "bonfie.ankha.liveliness.surface_stone.3",
                  "bonfie.ankha.liveliness.surface_stone.4",
                  "bonfie.ankha.liveliness.surface_stone.5"
            },
            {
                  "bonfie.vilma.liveliness.surface_stone.1",
                  "bonfie.vilma.liveliness.surface_stone.2",
                  "bonfie.vilma.liveliness.surface_stone.3",
                  "bonfie.vilma.liveliness.surface_stone.4",
                  "bonfie.vilma.liveliness.surface_stone.5"
            },
            {
                  "bonfie.eliza.liveliness.surface_stone.1",
                  "bonfie.eliza.liveliness.surface_stone.2",
                  "bonfie.eliza.liveliness.surface_stone.3",
                  "bonfie.eliza.liveliness.surface_stone.4",
                  "bonfie.eliza.liveliness.surface_stone.5"
            },
            {
                  "bonfie.enni.liveliness.surface_stone.1",
                  "bonfie.enni.liveliness.surface_stone.2",
                  "bonfie.enni.liveliness.surface_stone.3",
                  "bonfie.enni.liveliness.surface_stone.4",
                  "bonfie.enni.liveliness.surface_stone.5"
            },
            {
                  "bonfie.fluttershy.liveliness.surface_stone.1",
                  "bonfie.fluttershy.liveliness.surface_stone.2",
                  "bonfie.fluttershy.liveliness.surface_stone.3",
                  "bonfie.fluttershy.liveliness.surface_stone.4",
                  "bonfie.fluttershy.liveliness.surface_stone.5"
            },
            {
                  "bonfie.rorre.liveliness.surface_stone.1",
                  "bonfie.rorre.liveliness.surface_stone.2",
                  "bonfie.rorre.liveliness.surface_stone.3",
                  "bonfie.rorre.liveliness.surface_stone.4",
                  "bonfie.rorre.liveliness.surface_stone.5"
            },
            {
                  "bonfie.tsira.liveliness.surface_stone.1",
                  "bonfie.tsira.liveliness.surface_stone.2",
                  "bonfie.tsira.liveliness.surface_stone.3",
                  "bonfie.tsira.liveliness.surface_stone.4",
                  "bonfie.tsira.liveliness.surface_stone.5"
            },
            {
                  "bonfie.ari.liveliness.surface_stone.1",
                  "bonfie.ari.liveliness.surface_stone.2",
                  "bonfie.ari.liveliness.surface_stone.3",
                  "bonfie.ari.liveliness.surface_stone.4",
                  "bonfie.ari.liveliness.surface_stone.5"
            },
            {
                  "bonfie.siera.liveliness.surface_stone.1",
                  "bonfie.siera.liveliness.surface_stone.2",
                  "bonfie.siera.liveliness.surface_stone.3",
                  "bonfie.siera.liveliness.surface_stone.4",
                  "bonfie.siera.liveliness.surface_stone.5"
            },
            {
                  "bonfie.femmi.liveliness.surface_stone.1",
                  "bonfie.femmi.liveliness.surface_stone.2",
                  "bonfie.femmi.liveliness.surface_stone.3",
                  "bonfie.femmi.liveliness.surface_stone.4",
                  "bonfie.femmi.liveliness.surface_stone.5"
            },
            {
                  "bonfie.makima.liveliness.surface_stone.1",
                  "bonfie.makima.liveliness.surface_stone.2",
                  "bonfie.makima.liveliness.surface_stone.3",
                  "bonfie.makima.liveliness.surface_stone.4",
                  "bonfie.makima.liveliness.surface_stone.5"
            },
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      },
      {
            {
                  "bonfie.liveliness_reactions.125",
                  "bonfie.liveliness_reactions.126",
                  "bonfie.liveliness_reactions.127",
                  "bonfie.liveliness_reactions.128",
                  "bonfie.liveliness_reactions.129"
            },
            {
                  "bonfie.liveliness_reactions.130",
                  "bonfie.liveliness_reactions.131",
                  "bonfie.liveliness_reactions.132",
                  "bonfie.liveliness_reactions.133",
                  "bonfie.liveliness_reactions.134"
            },
            {
                  "bonfie.liveliness_reactions.135",
                  "bonfie.liveliness_reactions.136",
                  "bonfie.liveliness_reactions.137",
                  "bonfie.liveliness_reactions.138",
                  "bonfie.liveliness_reactions.139"
            },
            {
                  "bonfie.liveliness_reactions.140",
                  "bonfie.liveliness_reactions.141",
                  "bonfie.liveliness_reactions.142",
                  "bonfie.liveliness_reactions.143",
                  "bonfie.liveliness_reactions.144"
            },
            {
                  "bonfie.liveliness_reactions.536",
                  "bonfie.liveliness_reactions.537",
                  "bonfie.liveliness_reactions.538",
                  "bonfie.liveliness_reactions.539",
                  "bonfie.liveliness_reactions.540"
            },
            {
                  "bonfie.elora.liveliness.surface_snow.1",
                  "bonfie.elora.liveliness.surface_snow.2",
                  "bonfie.elora.liveliness.surface_snow.3",
                  "bonfie.elora.liveliness.surface_snow.4",
                  "bonfie.elora.liveliness.surface_snow.5"
            },
            {
                  "bonfie.lucia.liveliness.surface_snow.1",
                  "bonfie.lucia.liveliness.surface_snow.2",
                  "bonfie.lucia.liveliness.surface_snow.3",
                  "bonfie.lucia.liveliness.surface_snow.4",
                  "bonfie.lucia.liveliness.surface_snow.5"
            },
            {
                  "bonfie.rubie.liveliness.surface_snow.1",
                  "bonfie.rubie.liveliness.surface_snow.2",
                  "bonfie.rubie.liveliness.surface_snow.3",
                  "bonfie.rubie.liveliness.surface_snow.4",
                  "bonfie.rubie.liveliness.surface_snow.5"
            },
            {
                  "bonfie.goldie.liveliness.surface_snow.1",
                  "bonfie.goldie.liveliness.surface_snow.2",
                  "bonfie.goldie.liveliness.surface_snow.3",
                  "bonfie.goldie.liveliness.surface_snow.4",
                  "bonfie.goldie.liveliness.surface_snow.5"
            },
            {
                  "bonfie.malo.liveliness.surface_snow.1",
                  "bonfie.malo.liveliness.surface_snow.2",
                  "bonfie.malo.liveliness.surface_snow.3",
                  "bonfie.malo.liveliness.surface_snow.4",
                  "bonfie.malo.liveliness.surface_snow.5"
            },
            {
                  "bonfie.renamon.liveliness.surface_snow.1",
                  "bonfie.renamon.liveliness.surface_snow.2",
                  "bonfie.renamon.liveliness.surface_snow.3",
                  "bonfie.renamon.liveliness.surface_snow.4",
                  "bonfie.renamon.liveliness.surface_snow.5"
            },
            {
                  "bonfie.roxy.liveliness.surface_snow.1",
                  "bonfie.roxy.liveliness.surface_snow.2",
                  "bonfie.roxy.liveliness.surface_snow.3",
                  "bonfie.roxy.liveliness.surface_snow.4",
                  "bonfie.roxy.liveliness.surface_snow.5"
            },
            {
                  "bonfie.miko.liveliness.surface_snow.1",
                  "bonfie.miko.liveliness.surface_snow.2",
                  "bonfie.miko.liveliness.surface_snow.3",
                  "bonfie.miko.liveliness.surface_snow.4",
                  "bonfie.miko.liveliness.surface_snow.5"
            },
            {
                  "bonfie.nile.liveliness.surface_snow.1",
                  "bonfie.nile.liveliness.surface_snow.2",
                  "bonfie.nile.liveliness.surface_snow.3",
                  "bonfie.nile.liveliness.surface_snow.4",
                  "bonfie.nile.liveliness.surface_snow.5"
            },
            {
                  "bonfie.sammy.liveliness.surface_snow.1",
                  "bonfie.sammy.liveliness.surface_snow.2",
                  "bonfie.sammy.liveliness.surface_snow.3",
                  "bonfie.sammy.liveliness.surface_snow.4",
                  "bonfie.sammy.liveliness.surface_snow.5"
            },
            {
                  "bonfie.poppi.liveliness.surface_snow.1",
                  "bonfie.poppi.liveliness.surface_snow.2",
                  "bonfie.poppi.liveliness.surface_snow.3",
                  "bonfie.poppi.liveliness.surface_snow.4",
                  "bonfie.poppi.liveliness.surface_snow.5"
            },
            {
                  "bonfie.celestia.liveliness.surface_snow.1",
                  "bonfie.celestia.liveliness.surface_snow.2",
                  "bonfie.celestia.liveliness.surface_snow.3",
                  "bonfie.celestia.liveliness.surface_snow.4",
                  "bonfie.celestia.liveliness.surface_snow.5"
            },
            {
                  "bonfie.ballora.liveliness.surface_snow.1",
                  "bonfie.ballora.liveliness.surface_snow.2",
                  "bonfie.ballora.liveliness.surface_snow.3",
                  "bonfie.ballora.liveliness.surface_snow.4",
                  "bonfie.ballora.liveliness.surface_snow.5"
            },
            {
                  "bonfie.ffreddy.liveliness.surface_snow.1",
                  "bonfie.ffreddy.liveliness.surface_snow.2",
                  "bonfie.ffreddy.liveliness.surface_snow.3",
                  "bonfie.ffreddy.liveliness.surface_snow.4",
                  "bonfie.ffreddy.liveliness.surface_snow.5"
            },
            {
                  "bonfie.ffoxy.liveliness.surface_snow.1",
                  "bonfie.ffoxy.liveliness.surface_snow.2",
                  "bonfie.ffoxy.liveliness.surface_snow.3",
                  "bonfie.ffoxy.liveliness.surface_snow.4",
                  "bonfie.ffoxy.liveliness.surface_snow.5"
            },
            {
                  "bonfie.lolbit.liveliness.surface_snow.1",
                  "bonfie.lolbit.liveliness.surface_snow.2",
                  "bonfie.lolbit.liveliness.surface_snow.3",
                  "bonfie.lolbit.liveliness.surface_snow.4",
                  "bonfie.lolbit.liveliness.surface_snow.5"
            },
            {
                  "bonfie.tangle.liveliness.surface_snow.1",
                  "bonfie.tangle.liveliness.surface_snow.2",
                  "bonfie.tangle.liveliness.surface_snow.3",
                  "bonfie.tangle.liveliness.surface_snow.4",
                  "bonfie.tangle.liveliness.surface_snow.5"
            },
            {
                  "bonfie.ankha.liveliness.surface_snow.1",
                  "bonfie.ankha.liveliness.surface_snow.2",
                  "bonfie.ankha.liveliness.surface_snow.3",
                  "bonfie.ankha.liveliness.surface_snow.4",
                  "bonfie.ankha.liveliness.surface_snow.5"
            },
            {
                  "bonfie.vilma.liveliness.surface_snow.1",
                  "bonfie.vilma.liveliness.surface_snow.2",
                  "bonfie.vilma.liveliness.surface_snow.3",
                  "bonfie.vilma.liveliness.surface_snow.4",
                  "bonfie.vilma.liveliness.surface_snow.5"
            },
            {
                  "bonfie.eliza.liveliness.surface_snow.1",
                  "bonfie.eliza.liveliness.surface_snow.2",
                  "bonfie.eliza.liveliness.surface_snow.3",
                  "bonfie.eliza.liveliness.surface_snow.4",
                  "bonfie.eliza.liveliness.surface_snow.5"
            },
            {
                  "bonfie.enni.liveliness.surface_snow.1",
                  "bonfie.enni.liveliness.surface_snow.2",
                  "bonfie.enni.liveliness.surface_snow.3",
                  "bonfie.enni.liveliness.surface_snow.4",
                  "bonfie.enni.liveliness.surface_snow.5"
            },
            {
                  "bonfie.fluttershy.liveliness.surface_snow.1",
                  "bonfie.fluttershy.liveliness.surface_snow.2",
                  "bonfie.fluttershy.liveliness.surface_snow.3",
                  "bonfie.fluttershy.liveliness.surface_snow.4",
                  "bonfie.fluttershy.liveliness.surface_snow.5"
            },
            {
                  "bonfie.rorre.liveliness.surface_snow.1",
                  "bonfie.rorre.liveliness.surface_snow.2",
                  "bonfie.rorre.liveliness.surface_snow.3",
                  "bonfie.rorre.liveliness.surface_snow.4",
                  "bonfie.rorre.liveliness.surface_snow.5"
            },
            {
                  "bonfie.tsira.liveliness.surface_snow.1",
                  "bonfie.tsira.liveliness.surface_snow.2",
                  "bonfie.tsira.liveliness.surface_snow.3",
                  "bonfie.tsira.liveliness.surface_snow.4",
                  "bonfie.tsira.liveliness.surface_snow.5"
            },
            {
                  "bonfie.ari.liveliness.surface_snow.1",
                  "bonfie.ari.liveliness.surface_snow.2",
                  "bonfie.ari.liveliness.surface_snow.3",
                  "bonfie.ari.liveliness.surface_snow.4",
                  "bonfie.ari.liveliness.surface_snow.5"
            },
            {
                  "bonfie.siera.liveliness.surface_snow.1",
                  "bonfie.siera.liveliness.surface_snow.2",
                  "bonfie.siera.liveliness.surface_snow.3",
                  "bonfie.siera.liveliness.surface_snow.4",
                  "bonfie.siera.liveliness.surface_snow.5"
            },
            {
                  "bonfie.femmi.liveliness.surface_snow.1",
                  "bonfie.femmi.liveliness.surface_snow.2",
                  "bonfie.femmi.liveliness.surface_snow.3",
                  "bonfie.femmi.liveliness.surface_snow.4",
                  "bonfie.femmi.liveliness.surface_snow.5"
            },
            {
                  "bonfie.makima.liveliness.surface_snow.1",
                  "bonfie.makima.liveliness.surface_snow.2",
                  "bonfie.makima.liveliness.surface_snow.3",
                  "bonfie.makima.liveliness.surface_snow.4",
                  "bonfie.makima.liveliness.surface_snow.5"
            },
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      },
      {
            {
                  "bonfie.liveliness_reactions.145",
                  "bonfie.liveliness_reactions.146",
                  "bonfie.liveliness_reactions.147",
                  "bonfie.liveliness_reactions.148",
                  "bonfie.liveliness_reactions.149"
            },
            {
                  "bonfie.liveliness_reactions.150",
                  "bonfie.liveliness_reactions.151",
                  "bonfie.liveliness_reactions.152",
                  "bonfie.liveliness_reactions.153",
                  "bonfie.liveliness_reactions.154"
            },
            {
                  "bonfie.liveliness_reactions.155",
                  "bonfie.liveliness_reactions.156",
                  "bonfie.liveliness_reactions.157",
                  "bonfie.liveliness_reactions.158",
                  "bonfie.liveliness_reactions.159"
            },
            {
                  "bonfie.liveliness_reactions.160",
                  "bonfie.liveliness_reactions.161",
                  "bonfie.liveliness_reactions.162",
                  "bonfie.liveliness_reactions.163",
                  "bonfie.liveliness_reactions.164"
            },
            {
                  "bonfie.liveliness_reactions.541",
                  "bonfie.liveliness_reactions.542",
                  "bonfie.liveliness_reactions.543",
                  "bonfie.liveliness_reactions.544",
                  "bonfie.liveliness_reactions.545"
            },
            {
                  "bonfie.elora.liveliness.surface_soil.1",
                  "bonfie.elora.liveliness.surface_soil.2",
                  "bonfie.elora.liveliness.surface_soil.3",
                  "bonfie.elora.liveliness.surface_soil.4",
                  "bonfie.elora.liveliness.surface_soil.5"
            },
            {
                  "bonfie.lucia.liveliness.surface_soil.1",
                  "bonfie.lucia.liveliness.surface_soil.2",
                  "bonfie.lucia.liveliness.surface_soil.3",
                  "bonfie.lucia.liveliness.surface_soil.4",
                  "bonfie.lucia.liveliness.surface_soil.5"
            },
            {
                  "bonfie.rubie.liveliness.surface_soil.1",
                  "bonfie.rubie.liveliness.surface_soil.2",
                  "bonfie.rubie.liveliness.surface_soil.3",
                  "bonfie.rubie.liveliness.surface_soil.4",
                  "bonfie.rubie.liveliness.surface_soil.5"
            },
            {
                  "bonfie.goldie.liveliness.surface_soil.1",
                  "bonfie.goldie.liveliness.surface_soil.2",
                  "bonfie.goldie.liveliness.surface_soil.3",
                  "bonfie.goldie.liveliness.surface_soil.4",
                  "bonfie.goldie.liveliness.surface_soil.5"
            },
            {
                  "bonfie.malo.liveliness.surface_soil.1",
                  "bonfie.malo.liveliness.surface_soil.2",
                  "bonfie.malo.liveliness.surface_soil.3",
                  "bonfie.malo.liveliness.surface_soil.4",
                  "bonfie.malo.liveliness.surface_soil.5"
            },
            {
                  "bonfie.renamon.liveliness.surface_soil.1",
                  "bonfie.renamon.liveliness.surface_soil.2",
                  "bonfie.renamon.liveliness.surface_soil.3",
                  "bonfie.renamon.liveliness.surface_soil.4",
                  "bonfie.renamon.liveliness.surface_soil.5"
            },
            {
                  "bonfie.roxy.liveliness.surface_soil.1",
                  "bonfie.roxy.liveliness.surface_soil.2",
                  "bonfie.roxy.liveliness.surface_soil.3",
                  "bonfie.roxy.liveliness.surface_soil.4",
                  "bonfie.roxy.liveliness.surface_soil.5"
            },
            {
                  "bonfie.miko.liveliness.surface_soil.1",
                  "bonfie.miko.liveliness.surface_soil.2",
                  "bonfie.miko.liveliness.surface_soil.3",
                  "bonfie.miko.liveliness.surface_soil.4",
                  "bonfie.miko.liveliness.surface_soil.5"
            },
            {
                  "bonfie.nile.liveliness.surface_soil.1",
                  "bonfie.nile.liveliness.surface_soil.2",
                  "bonfie.nile.liveliness.surface_soil.3",
                  "bonfie.nile.liveliness.surface_soil.4",
                  "bonfie.nile.liveliness.surface_soil.5"
            },
            {
                  "bonfie.sammy.liveliness.surface_soil.1",
                  "bonfie.sammy.liveliness.surface_soil.2",
                  "bonfie.sammy.liveliness.surface_soil.3",
                  "bonfie.sammy.liveliness.surface_soil.4",
                  "bonfie.sammy.liveliness.surface_soil.5"
            },
            {
                  "bonfie.poppi.liveliness.surface_soil.1",
                  "bonfie.poppi.liveliness.surface_soil.2",
                  "bonfie.poppi.liveliness.surface_soil.3",
                  "bonfie.poppi.liveliness.surface_soil.4",
                  "bonfie.poppi.liveliness.surface_soil.5"
            },
            {
                  "bonfie.celestia.liveliness.surface_soil.1",
                  "bonfie.celestia.liveliness.surface_soil.2",
                  "bonfie.celestia.liveliness.surface_soil.3",
                  "bonfie.celestia.liveliness.surface_soil.4",
                  "bonfie.celestia.liveliness.surface_soil.5"
            },
            {
                  "bonfie.ballora.liveliness.surface_soil.1",
                  "bonfie.ballora.liveliness.surface_soil.2",
                  "bonfie.ballora.liveliness.surface_soil.3",
                  "bonfie.ballora.liveliness.surface_soil.4",
                  "bonfie.ballora.liveliness.surface_soil.5"
            },
            {
                  "bonfie.ffreddy.liveliness.surface_soil.1",
                  "bonfie.ffreddy.liveliness.surface_soil.2",
                  "bonfie.ffreddy.liveliness.surface_soil.3",
                  "bonfie.ffreddy.liveliness.surface_soil.4",
                  "bonfie.ffreddy.liveliness.surface_soil.5"
            },
            {
                  "bonfie.ffoxy.liveliness.surface_soil.1",
                  "bonfie.ffoxy.liveliness.surface_soil.2",
                  "bonfie.ffoxy.liveliness.surface_soil.3",
                  "bonfie.ffoxy.liveliness.surface_soil.4",
                  "bonfie.ffoxy.liveliness.surface_soil.5"
            },
            {
                  "bonfie.lolbit.liveliness.surface_soil.1",
                  "bonfie.lolbit.liveliness.surface_soil.2",
                  "bonfie.lolbit.liveliness.surface_soil.3",
                  "bonfie.lolbit.liveliness.surface_soil.4",
                  "bonfie.lolbit.liveliness.surface_soil.5"
            },
            {
                  "bonfie.tangle.liveliness.surface_soil.1",
                  "bonfie.tangle.liveliness.surface_soil.2",
                  "bonfie.tangle.liveliness.surface_soil.3",
                  "bonfie.tangle.liveliness.surface_soil.4",
                  "bonfie.tangle.liveliness.surface_soil.5"
            },
            {
                  "bonfie.ankha.liveliness.surface_soil.1",
                  "bonfie.ankha.liveliness.surface_soil.2",
                  "bonfie.ankha.liveliness.surface_soil.3",
                  "bonfie.ankha.liveliness.surface_soil.4",
                  "bonfie.ankha.liveliness.surface_soil.5"
            },
            {
                  "bonfie.vilma.liveliness.surface_soil.1",
                  "bonfie.vilma.liveliness.surface_soil.2",
                  "bonfie.vilma.liveliness.surface_soil.3",
                  "bonfie.vilma.liveliness.surface_soil.4",
                  "bonfie.vilma.liveliness.surface_soil.5"
            },
            {
                  "bonfie.eliza.liveliness.surface_soil.1",
                  "bonfie.eliza.liveliness.surface_soil.2",
                  "bonfie.eliza.liveliness.surface_soil.3",
                  "bonfie.eliza.liveliness.surface_soil.4",
                  "bonfie.eliza.liveliness.surface_soil.5"
            },
            {
                  "bonfie.enni.liveliness.surface_soil.1",
                  "bonfie.enni.liveliness.surface_soil.2",
                  "bonfie.enni.liveliness.surface_soil.3",
                  "bonfie.enni.liveliness.surface_soil.4",
                  "bonfie.enni.liveliness.surface_soil.5"
            },
            {
                  "bonfie.fluttershy.liveliness.surface_soil.1",
                  "bonfie.fluttershy.liveliness.surface_soil.2",
                  "bonfie.fluttershy.liveliness.surface_soil.3",
                  "bonfie.fluttershy.liveliness.surface_soil.4",
                  "bonfie.fluttershy.liveliness.surface_soil.5"
            },
            {
                  "bonfie.rorre.liveliness.surface_soil.1",
                  "bonfie.rorre.liveliness.surface_soil.2",
                  "bonfie.rorre.liveliness.surface_soil.3",
                  "bonfie.rorre.liveliness.surface_soil.4",
                  "bonfie.rorre.liveliness.surface_soil.5"
            },
            {
                  "bonfie.tsira.liveliness.surface_soil.1",
                  "bonfie.tsira.liveliness.surface_soil.2",
                  "bonfie.tsira.liveliness.surface_soil.3",
                  "bonfie.tsira.liveliness.surface_soil.4",
                  "bonfie.tsira.liveliness.surface_soil.5"
            },
            {
                  "bonfie.ari.liveliness.surface_soil.1",
                  "bonfie.ari.liveliness.surface_soil.2",
                  "bonfie.ari.liveliness.surface_soil.3",
                  "bonfie.ari.liveliness.surface_soil.4",
                  "bonfie.ari.liveliness.surface_soil.5"
            },
            {
                  "bonfie.siera.liveliness.surface_soil.1",
                  "bonfie.siera.liveliness.surface_soil.2",
                  "bonfie.siera.liveliness.surface_soil.3",
                  "bonfie.siera.liveliness.surface_soil.4",
                  "bonfie.siera.liveliness.surface_soil.5"
            },
            {
                  "bonfie.femmi.liveliness.surface_soil.1",
                  "bonfie.femmi.liveliness.surface_soil.2",
                  "bonfie.femmi.liveliness.surface_soil.3",
                  "bonfie.femmi.liveliness.surface_soil.4",
                  "bonfie.femmi.liveliness.surface_soil.5"
            },
            {
                  "bonfie.makima.liveliness.surface_soil.1",
                  "bonfie.makima.liveliness.surface_soil.2",
                  "bonfie.makima.liveliness.surface_soil.3",
                  "bonfie.makima.liveliness.surface_soil.4",
                  "bonfie.makima.liveliness.surface_soil.5"
            },
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      },
      {
            {
                  "bonfie.liveliness_reactions.165",
                  "bonfie.liveliness_reactions.166",
                  "bonfie.liveliness_reactions.167",
                  "bonfie.liveliness_reactions.168",
                  "bonfie.liveliness_reactions.169"
            },
            {
                  "bonfie.liveliness_reactions.170",
                  "bonfie.liveliness_reactions.171",
                  "bonfie.liveliness_reactions.172",
                  "bonfie.liveliness_reactions.173",
                  "bonfie.liveliness_reactions.174"
            },
            {
                  "bonfie.liveliness_reactions.175",
                  "bonfie.liveliness_reactions.176",
                  "bonfie.liveliness_reactions.177",
                  "bonfie.liveliness_reactions.178",
                  "bonfie.liveliness_reactions.179"
            },
            {
                  "bonfie.liveliness_reactions.180",
                  "bonfie.liveliness_reactions.181",
                  "bonfie.liveliness_reactions.182",
                  "bonfie.liveliness_reactions.183",
                  "bonfie.liveliness_reactions.184"
            },
            {
                  "bonfie.liveliness_reactions.546",
                  "bonfie.liveliness_reactions.547",
                  "bonfie.liveliness_reactions.548",
                  "bonfie.liveliness_reactions.549",
                  "bonfie.liveliness_reactions.550"
            },
            {
                  "bonfie.elora.liveliness.surface_planks.1",
                  "bonfie.elora.liveliness.surface_planks.2",
                  "bonfie.elora.liveliness.surface_planks.3",
                  "bonfie.elora.liveliness.surface_planks.4",
                  "bonfie.elora.liveliness.surface_planks.5"
            },
            {
                  "bonfie.lucia.liveliness.surface_planks.1",
                  "bonfie.lucia.liveliness.surface_planks.2",
                  "bonfie.lucia.liveliness.surface_planks.3",
                  "bonfie.lucia.liveliness.surface_planks.4",
                  "bonfie.lucia.liveliness.surface_planks.5"
            },
            {
                  "bonfie.rubie.liveliness.surface_planks.1",
                  "bonfie.rubie.liveliness.surface_planks.2",
                  "bonfie.rubie.liveliness.surface_planks.3",
                  "bonfie.rubie.liveliness.surface_planks.4",
                  "bonfie.rubie.liveliness.surface_planks.5"
            },
            {
                  "bonfie.goldie.liveliness.surface_planks.1",
                  "bonfie.goldie.liveliness.surface_planks.2",
                  "bonfie.goldie.liveliness.surface_planks.3",
                  "bonfie.goldie.liveliness.surface_planks.4",
                  "bonfie.goldie.liveliness.surface_planks.5"
            },
            {
                  "bonfie.malo.liveliness.surface_planks.1",
                  "bonfie.malo.liveliness.surface_planks.2",
                  "bonfie.malo.liveliness.surface_planks.3",
                  "bonfie.malo.liveliness.surface_planks.4",
                  "bonfie.malo.liveliness.surface_planks.5"
            },
            {
                  "bonfie.renamon.liveliness.surface_planks.1",
                  "bonfie.renamon.liveliness.surface_planks.2",
                  "bonfie.renamon.liveliness.surface_planks.3",
                  "bonfie.renamon.liveliness.surface_planks.4",
                  "bonfie.renamon.liveliness.surface_planks.5"
            },
            {
                  "bonfie.roxy.liveliness.surface_planks.1",
                  "bonfie.roxy.liveliness.surface_planks.2",
                  "bonfie.roxy.liveliness.surface_planks.3",
                  "bonfie.roxy.liveliness.surface_planks.4",
                  "bonfie.roxy.liveliness.surface_planks.5"
            },
            {
                  "bonfie.miko.liveliness.surface_planks.1",
                  "bonfie.miko.liveliness.surface_planks.2",
                  "bonfie.miko.liveliness.surface_planks.3",
                  "bonfie.miko.liveliness.surface_planks.4",
                  "bonfie.miko.liveliness.surface_planks.5"
            },
            {
                  "bonfie.nile.liveliness.surface_planks.1",
                  "bonfie.nile.liveliness.surface_planks.2",
                  "bonfie.nile.liveliness.surface_planks.3",
                  "bonfie.nile.liveliness.surface_planks.4",
                  "bonfie.nile.liveliness.surface_planks.5"
            },
            {
                  "bonfie.sammy.liveliness.surface_planks.1",
                  "bonfie.sammy.liveliness.surface_planks.2",
                  "bonfie.sammy.liveliness.surface_planks.3",
                  "bonfie.sammy.liveliness.surface_planks.4",
                  "bonfie.sammy.liveliness.surface_planks.5"
            },
            {
                  "bonfie.poppi.liveliness.surface_planks.1",
                  "bonfie.poppi.liveliness.surface_planks.2",
                  "bonfie.poppi.liveliness.surface_planks.3",
                  "bonfie.poppi.liveliness.surface_planks.4",
                  "bonfie.poppi.liveliness.surface_planks.5"
            },
            {
                  "bonfie.celestia.liveliness.surface_planks.1",
                  "bonfie.celestia.liveliness.surface_planks.2",
                  "bonfie.celestia.liveliness.surface_planks.3",
                  "bonfie.celestia.liveliness.surface_planks.4",
                  "bonfie.celestia.liveliness.surface_planks.5"
            },
            {
                  "bonfie.ballora.liveliness.surface_planks.1",
                  "bonfie.ballora.liveliness.surface_planks.2",
                  "bonfie.ballora.liveliness.surface_planks.3",
                  "bonfie.ballora.liveliness.surface_planks.4",
                  "bonfie.ballora.liveliness.surface_planks.5"
            },
            {
                  "bonfie.ffreddy.liveliness.surface_planks.1",
                  "bonfie.ffreddy.liveliness.surface_planks.2",
                  "bonfie.ffreddy.liveliness.surface_planks.3",
                  "bonfie.ffreddy.liveliness.surface_planks.4",
                  "bonfie.ffreddy.liveliness.surface_planks.5"
            },
            {
                  "bonfie.ffoxy.liveliness.surface_planks.1",
                  "bonfie.ffoxy.liveliness.surface_planks.2",
                  "bonfie.ffoxy.liveliness.surface_planks.3",
                  "bonfie.ffoxy.liveliness.surface_planks.4",
                  "bonfie.ffoxy.liveliness.surface_planks.5"
            },
            {
                  "bonfie.lolbit.liveliness.surface_planks.1",
                  "bonfie.lolbit.liveliness.surface_planks.2",
                  "bonfie.lolbit.liveliness.surface_planks.3",
                  "bonfie.lolbit.liveliness.surface_planks.4",
                  "bonfie.lolbit.liveliness.surface_planks.5"
            },
            {
                  "bonfie.tangle.liveliness.surface_planks.1",
                  "bonfie.tangle.liveliness.surface_planks.2",
                  "bonfie.tangle.liveliness.surface_planks.3",
                  "bonfie.tangle.liveliness.surface_planks.4",
                  "bonfie.tangle.liveliness.surface_planks.5"
            },
            {
                  "bonfie.ankha.liveliness.surface_planks.1",
                  "bonfie.ankha.liveliness.surface_planks.2",
                  "bonfie.ankha.liveliness.surface_planks.3",
                  "bonfie.ankha.liveliness.surface_planks.4",
                  "bonfie.ankha.liveliness.surface_planks.5"
            },
            {
                  "bonfie.vilma.liveliness.surface_planks.1",
                  "bonfie.vilma.liveliness.surface_planks.2",
                  "bonfie.vilma.liveliness.surface_planks.3",
                  "bonfie.vilma.liveliness.surface_planks.4",
                  "bonfie.vilma.liveliness.surface_planks.5"
            },
            {
                  "bonfie.eliza.liveliness.surface_planks.1",
                  "bonfie.eliza.liveliness.surface_planks.2",
                  "bonfie.eliza.liveliness.surface_planks.3",
                  "bonfie.eliza.liveliness.surface_planks.4",
                  "bonfie.eliza.liveliness.surface_planks.5"
            },
            {
                  "bonfie.enni.liveliness.surface_planks.1",
                  "bonfie.enni.liveliness.surface_planks.2",
                  "bonfie.enni.liveliness.surface_planks.3",
                  "bonfie.enni.liveliness.surface_planks.4",
                  "bonfie.enni.liveliness.surface_planks.5"
            },
            {
                  "bonfie.fluttershy.liveliness.surface_planks.1",
                  "bonfie.fluttershy.liveliness.surface_planks.2",
                  "bonfie.fluttershy.liveliness.surface_planks.3",
                  "bonfie.fluttershy.liveliness.surface_planks.4",
                  "bonfie.fluttershy.liveliness.surface_planks.5"
            },
            {
                  "bonfie.rorre.liveliness.surface_planks.1",
                  "bonfie.rorre.liveliness.surface_planks.2",
                  "bonfie.rorre.liveliness.surface_planks.3",
                  "bonfie.rorre.liveliness.surface_planks.4",
                  "bonfie.rorre.liveliness.surface_planks.5"
            },
            {
                  "bonfie.tsira.liveliness.surface_planks.1",
                  "bonfie.tsira.liveliness.surface_planks.2",
                  "bonfie.tsira.liveliness.surface_planks.3",
                  "bonfie.tsira.liveliness.surface_planks.4",
                  "bonfie.tsira.liveliness.surface_planks.5"
            },
            {
                  "bonfie.ari.liveliness.surface_planks.1",
                  "bonfie.ari.liveliness.surface_planks.2",
                  "bonfie.ari.liveliness.surface_planks.3",
                  "bonfie.ari.liveliness.surface_planks.4",
                  "bonfie.ari.liveliness.surface_planks.5"
            },
            {
                  "bonfie.siera.liveliness.surface_planks.1",
                  "bonfie.siera.liveliness.surface_planks.2",
                  "bonfie.siera.liveliness.surface_planks.3",
                  "bonfie.siera.liveliness.surface_planks.4",
                  "bonfie.siera.liveliness.surface_planks.5"
            },
            {
                  "bonfie.femmi.liveliness.surface_planks.1",
                  "bonfie.femmi.liveliness.surface_planks.2",
                  "bonfie.femmi.liveliness.surface_planks.3",
                  "bonfie.femmi.liveliness.surface_planks.4",
                  "bonfie.femmi.liveliness.surface_planks.5"
            },
            {
                  "bonfie.makima.liveliness.surface_planks.1",
                  "bonfie.makima.liveliness.surface_planks.2",
                  "bonfie.makima.liveliness.surface_planks.3",
                  "bonfie.makima.liveliness.surface_planks.4",
                  "bonfie.makima.liveliness.surface_planks.5"
            },
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      },
      {
            {"bonfie.react.polished.bonfie.1", "bonfie.react.polished.bonfie.2", "bonfie.react.polished.bonfie.3"},
            {"bonfie.react.polished.chiku.1", "bonfie.react.polished.chiku.2", "bonfie.react.polished.chiku.3"},
            {"bonfie.react.polished.fexa.1", "bonfie.react.polished.fexa.2", "bonfie.react.polished.fexa.3"},
            {"bonfie.react.polished.frenni.1", "bonfie.react.polished.frenni.2", "bonfie.react.polished.frenni.3"},
            {"bonfie.liveliness_reactions.551", "bonfie.liveliness_reactions.552", "bonfie.liveliness_reactions.553"},
            {"bonfie.elora.liveliness.surface_polished.1", "bonfie.elora.liveliness.surface_polished.2", "bonfie.elora.liveliness.surface_polished.3"},
            {"bonfie.lucia.liveliness.surface_polished.1", "bonfie.lucia.liveliness.surface_polished.2", "bonfie.lucia.liveliness.surface_polished.3"},
            {"bonfie.rubie.liveliness.surface_polished.1", "bonfie.rubie.liveliness.surface_polished.2", "bonfie.rubie.liveliness.surface_polished.3"},
            {"bonfie.goldie.liveliness.surface_polished.1", "bonfie.goldie.liveliness.surface_polished.2", "bonfie.goldie.liveliness.surface_polished.3"},
            {"bonfie.malo.liveliness.surface_polished.1", "bonfie.malo.liveliness.surface_polished.2", "bonfie.malo.liveliness.surface_polished.3"},
            {"bonfie.renamon.liveliness.surface_polished.1", "bonfie.renamon.liveliness.surface_polished.2", "bonfie.renamon.liveliness.surface_polished.3"},
            {"bonfie.roxy.liveliness.surface_polished.1", "bonfie.roxy.liveliness.surface_polished.2", "bonfie.roxy.liveliness.surface_polished.3"},
            {"bonfie.miko.liveliness.surface_polished.1", "bonfie.miko.liveliness.surface_polished.2", "bonfie.miko.liveliness.surface_polished.3"},
            {"bonfie.nile.liveliness.surface_polished.1", "bonfie.nile.liveliness.surface_polished.2", "bonfie.nile.liveliness.surface_polished.3"},
            {"bonfie.sammy.liveliness.surface_polished.1", "bonfie.sammy.liveliness.surface_polished.2", "bonfie.sammy.liveliness.surface_polished.3"},
            {"bonfie.poppi.liveliness.surface_polished.1", "bonfie.poppi.liveliness.surface_polished.2", "bonfie.poppi.liveliness.surface_polished.3"},
            {"bonfie.celestia.liveliness.surface_polished.1", "bonfie.celestia.liveliness.surface_polished.2", "bonfie.celestia.liveliness.surface_polished.3"},
            {"bonfie.ballora.liveliness.surface_polished.1", "bonfie.ballora.liveliness.surface_polished.2", "bonfie.ballora.liveliness.surface_polished.3"},
            {"bonfie.ffreddy.liveliness.surface_polished.1", "bonfie.ffreddy.liveliness.surface_polished.2", "bonfie.ffreddy.liveliness.surface_polished.3"},
            {"bonfie.ffoxy.liveliness.surface_polished.1", "bonfie.ffoxy.liveliness.surface_polished.2", "bonfie.ffoxy.liveliness.surface_polished.3"},
            {"bonfie.lolbit.liveliness.surface_polished.1", "bonfie.lolbit.liveliness.surface_polished.2", "bonfie.lolbit.liveliness.surface_polished.3"},
            {"bonfie.tangle.liveliness.surface_polished.1", "bonfie.tangle.liveliness.surface_polished.2", "bonfie.tangle.liveliness.surface_polished.3"},
            {"bonfie.ankha.liveliness.surface_polished.1", "bonfie.ankha.liveliness.surface_polished.2", "bonfie.ankha.liveliness.surface_polished.3"},
            {"bonfie.vilma.liveliness.surface_polished.1", "bonfie.vilma.liveliness.surface_polished.2", "bonfie.vilma.liveliness.surface_polished.3"},
            {"bonfie.eliza.liveliness.surface_polished.1", "bonfie.eliza.liveliness.surface_polished.2", "bonfie.eliza.liveliness.surface_polished.3"},
            {"bonfie.enni.liveliness.surface_polished.1", "bonfie.enni.liveliness.surface_polished.2", "bonfie.enni.liveliness.surface_polished.3"},
            {
                  "bonfie.fluttershy.liveliness.surface_polished.1",
                  "bonfie.fluttershy.liveliness.surface_polished.2",
                  "bonfie.fluttershy.liveliness.surface_polished.3"
            },
            {"bonfie.rorre.liveliness.surface_polished.1", "bonfie.rorre.liveliness.surface_polished.2", "bonfie.rorre.liveliness.surface_polished.3"},
            {"bonfie.tsira.liveliness.surface_polished.1", "bonfie.tsira.liveliness.surface_polished.2", "bonfie.tsira.liveliness.surface_polished.3"},
            {"bonfie.ari.liveliness.surface_polished.1", "bonfie.ari.liveliness.surface_polished.2", "bonfie.ari.liveliness.surface_polished.3"},
            {"bonfie.siera.liveliness.surface_polished.1", "bonfie.siera.liveliness.surface_polished.2", "bonfie.siera.liveliness.surface_polished.3"},
            {"bonfie.femmi.liveliness.surface_polished.1", "bonfie.femmi.liveliness.surface_polished.2", "bonfie.femmi.liveliness.surface_polished.3"},
            {"bonfie.makima.liveliness.surface_polished.1", "bonfie.makima.liveliness.surface_polished.2", "bonfie.makima.liveliness.surface_polished.3"},
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      },
      {
            {"bonfie.react.carpet.bonfie.1", "bonfie.react.carpet.bonfie.2", "bonfie.react.carpet.bonfie.3"},
            {"bonfie.react.carpet.chiku.1", "bonfie.react.carpet.chiku.2", "bonfie.react.carpet.chiku.3"},
            {"bonfie.react.carpet.fexa.1", "bonfie.react.carpet.fexa.2", "bonfie.react.carpet.fexa.3"},
            {"bonfie.react.carpet.frenni.1", "bonfie.react.carpet.frenni.2", "bonfie.react.carpet.frenni.3"},
            {"bonfie.liveliness_reactions.554", "bonfie.liveliness_reactions.555", "bonfie.liveliness_reactions.556"},
            {"bonfie.elora.liveliness.surface_carpet.1", "bonfie.elora.liveliness.surface_carpet.2", "bonfie.elora.liveliness.surface_carpet.3"},
            {"bonfie.lucia.liveliness.surface_carpet.1", "bonfie.lucia.liveliness.surface_carpet.2", "bonfie.lucia.liveliness.surface_carpet.3"},
            {"bonfie.rubie.liveliness.surface_carpet.1", "bonfie.rubie.liveliness.surface_carpet.2", "bonfie.rubie.liveliness.surface_carpet.3"},
            {"bonfie.goldie.liveliness.surface_carpet.1", "bonfie.goldie.liveliness.surface_carpet.2", "bonfie.goldie.liveliness.surface_carpet.3"},
            {"bonfie.malo.liveliness.surface_carpet.1", "bonfie.malo.liveliness.surface_carpet.2", "bonfie.malo.liveliness.surface_carpet.3"},
            {"bonfie.renamon.liveliness.surface_carpet.1", "bonfie.renamon.liveliness.surface_carpet.2", "bonfie.renamon.liveliness.surface_carpet.3"},
            {"bonfie.roxy.liveliness.surface_carpet.1", "bonfie.roxy.liveliness.surface_carpet.2", "bonfie.roxy.liveliness.surface_carpet.3"},
            {"bonfie.miko.liveliness.surface_carpet.1", "bonfie.miko.liveliness.surface_carpet.2", "bonfie.miko.liveliness.surface_carpet.3"},
            {"bonfie.nile.liveliness.surface_carpet.1", "bonfie.nile.liveliness.surface_carpet.2", "bonfie.nile.liveliness.surface_carpet.3"},
            {"bonfie.sammy.liveliness.surface_carpet.1", "bonfie.sammy.liveliness.surface_carpet.2", "bonfie.sammy.liveliness.surface_carpet.3"},
            {"bonfie.poppi.liveliness.surface_carpet.1", "bonfie.poppi.liveliness.surface_carpet.2", "bonfie.poppi.liveliness.surface_carpet.3"},
            {"bonfie.celestia.liveliness.surface_carpet.1", "bonfie.celestia.liveliness.surface_carpet.2", "bonfie.celestia.liveliness.surface_carpet.3"},
            {"bonfie.ballora.liveliness.surface_carpet.1", "bonfie.ballora.liveliness.surface_carpet.2", "bonfie.ballora.liveliness.surface_carpet.3"},
            {"bonfie.ffreddy.liveliness.surface_carpet.1", "bonfie.ffreddy.liveliness.surface_carpet.2", "bonfie.ffreddy.liveliness.surface_carpet.3"},
            {"bonfie.ffoxy.liveliness.surface_carpet.1", "bonfie.ffoxy.liveliness.surface_carpet.2", "bonfie.ffoxy.liveliness.surface_carpet.3"},
            {"bonfie.lolbit.liveliness.surface_carpet.1", "bonfie.lolbit.liveliness.surface_carpet.2", "bonfie.lolbit.liveliness.surface_carpet.3"},
            {"bonfie.tangle.liveliness.surface_carpet.1", "bonfie.tangle.liveliness.surface_carpet.2", "bonfie.tangle.liveliness.surface_carpet.3"},
            {"bonfie.ankha.liveliness.surface_carpet.1", "bonfie.ankha.liveliness.surface_carpet.2", "bonfie.ankha.liveliness.surface_carpet.3"},
            {"bonfie.vilma.liveliness.surface_carpet.1", "bonfie.vilma.liveliness.surface_carpet.2", "bonfie.vilma.liveliness.surface_carpet.3"},
            {"bonfie.eliza.liveliness.surface_carpet.1", "bonfie.eliza.liveliness.surface_carpet.2", "bonfie.eliza.liveliness.surface_carpet.3"},
            {"bonfie.enni.liveliness.surface_carpet.1", "bonfie.enni.liveliness.surface_carpet.2", "bonfie.enni.liveliness.surface_carpet.3"},
            {"bonfie.fluttershy.liveliness.surface_carpet.1", "bonfie.fluttershy.liveliness.surface_carpet.2", "bonfie.fluttershy.liveliness.surface_carpet.3"},
            {"bonfie.rorre.liveliness.surface_carpet.1", "bonfie.rorre.liveliness.surface_carpet.2", "bonfie.rorre.liveliness.surface_carpet.3"},
            {"bonfie.tsira.liveliness.surface_carpet.1", "bonfie.tsira.liveliness.surface_carpet.2", "bonfie.tsira.liveliness.surface_carpet.3"},
            {"bonfie.ari.liveliness.surface_carpet.1", "bonfie.ari.liveliness.surface_carpet.2", "bonfie.ari.liveliness.surface_carpet.3"},
            {"bonfie.siera.liveliness.surface_carpet.1", "bonfie.siera.liveliness.surface_carpet.2", "bonfie.siera.liveliness.surface_carpet.3"},
            {"bonfie.femmi.liveliness.surface_carpet.1", "bonfie.femmi.liveliness.surface_carpet.2", "bonfie.femmi.liveliness.surface_carpet.3"},
            {"bonfie.makima.liveliness.surface_carpet.1", "bonfie.makima.liveliness.surface_carpet.2", "bonfie.makima.liveliness.surface_carpet.3"},
            {"bonfie.mob.nyx.ambient.surface"},
            {"bonfie.mob.skelliga.ambient.surface"},
            {"bonfie.mob.kaboom.ambient.surface"}
      }
   };
   private static final int OFFER_CD = 36000;
   private static final String[][] BIOME_LINES = new String[][]{
      {"bonfie.react.biome.bonfie.1", "bonfie.react.biome.bonfie.2", "bonfie.react.biome.bonfie.3", "bonfie.react.biome.bonfie.4"},
      {"bonfie.react.biome.chiku.1", "bonfie.react.biome.chiku.2", "bonfie.react.biome.chiku.3", "bonfie.react.biome.chiku.4"},
      {"bonfie.react.biome.fexa.1", "bonfie.react.biome.fexa.2", "bonfie.react.biome.fexa.3", "bonfie.react.biome.fexa.4"},
      {"bonfie.react.biome.frenni.1", "bonfie.react.biome.frenni.2", "bonfie.react.biome.frenni.3", "bonfie.react.biome.frenni.4"},
      {"bonfie.liveliness_reactions.566", "bonfie.liveliness_reactions.567", "bonfie.liveliness_reactions.568", "bonfie.liveliness_reactions.569"},
      {"bonfie.elora.liveliness.biome.1", "bonfie.elora.liveliness.biome.2", "bonfie.elora.liveliness.biome.3", "bonfie.elora.liveliness.biome.4"},
      {"bonfie.lucia.liveliness.biome.1", "bonfie.lucia.liveliness.biome.2", "bonfie.lucia.liveliness.biome.3", "bonfie.lucia.liveliness.biome.4"},
      {"bonfie.rubie.liveliness.biome.1", "bonfie.rubie.liveliness.biome.2", "bonfie.rubie.liveliness.biome.3", "bonfie.rubie.liveliness.biome.4"},
      {"bonfie.goldie.liveliness.biome.1", "bonfie.goldie.liveliness.biome.2", "bonfie.goldie.liveliness.biome.3", "bonfie.goldie.liveliness.biome.4"},
      {"bonfie.malo.liveliness.biome.1", "bonfie.malo.liveliness.biome.2", "bonfie.malo.liveliness.biome.3", "bonfie.malo.liveliness.biome.4"},
      {"bonfie.renamon.liveliness.biome.1", "bonfie.renamon.liveliness.biome.2", "bonfie.renamon.liveliness.biome.3", "bonfie.renamon.liveliness.biome.4"},
      {"bonfie.roxy.liveliness.biome.1", "bonfie.roxy.liveliness.biome.2", "bonfie.roxy.liveliness.biome.3", "bonfie.roxy.liveliness.biome.4"},
      {"bonfie.miko.liveliness.biome.1", "bonfie.miko.liveliness.biome.2", "bonfie.miko.liveliness.biome.3", "bonfie.miko.liveliness.biome.4"},
      {"bonfie.nile.liveliness.biome.1", "bonfie.nile.liveliness.biome.2", "bonfie.nile.liveliness.biome.3", "bonfie.nile.liveliness.biome.4"},
      {"bonfie.sammy.liveliness.biome.1", "bonfie.sammy.liveliness.biome.2", "bonfie.sammy.liveliness.biome.3", "bonfie.sammy.liveliness.biome.4"},
      {"bonfie.poppi.liveliness.biome.1", "bonfie.poppi.liveliness.biome.2", "bonfie.poppi.liveliness.biome.3", "bonfie.poppi.liveliness.biome.4"},
      {"bonfie.celestia.liveliness.biome.1", "bonfie.celestia.liveliness.biome.2", "bonfie.celestia.liveliness.biome.3", "bonfie.celestia.liveliness.biome.4"},
      {"bonfie.ballora.liveliness.biome.1", "bonfie.ballora.liveliness.biome.2", "bonfie.ballora.liveliness.biome.3", "bonfie.ballora.liveliness.biome.4"},
      {"bonfie.ffreddy.liveliness.biome.1", "bonfie.ffreddy.liveliness.biome.2", "bonfie.ffreddy.liveliness.biome.3", "bonfie.ffreddy.liveliness.biome.4"},
      {"bonfie.ffoxy.liveliness.biome.1", "bonfie.ffoxy.liveliness.biome.2", "bonfie.ffoxy.liveliness.biome.3", "bonfie.ffoxy.liveliness.biome.4"},
      {"bonfie.lolbit.liveliness.biome.1", "bonfie.lolbit.liveliness.biome.2", "bonfie.lolbit.liveliness.biome.3", "bonfie.lolbit.liveliness.biome.4"},
      {"bonfie.tangle.liveliness.biome.1", "bonfie.tangle.liveliness.biome.2", "bonfie.tangle.liveliness.biome.3", "bonfie.tangle.liveliness.biome.4"},
      {"bonfie.ankha.liveliness.biome.1", "bonfie.ankha.liveliness.biome.2", "bonfie.ankha.liveliness.biome.3", "bonfie.ankha.liveliness.biome.4"},
      {"bonfie.vilma.liveliness.biome.1", "bonfie.vilma.liveliness.biome.2", "bonfie.vilma.liveliness.biome.3", "bonfie.vilma.liveliness.biome.4"},
      {"bonfie.eliza.liveliness.biome.1", "bonfie.eliza.liveliness.biome.2", "bonfie.eliza.liveliness.biome.3", "bonfie.eliza.liveliness.biome.4"},
      {"bonfie.enni.liveliness.biome.1", "bonfie.enni.liveliness.biome.2", "bonfie.enni.liveliness.biome.3", "bonfie.enni.liveliness.biome.4"},
      {
            "bonfie.fluttershy.liveliness.biome.1",
            "bonfie.fluttershy.liveliness.biome.2",
            "bonfie.fluttershy.liveliness.biome.3",
            "bonfie.fluttershy.liveliness.biome.4"
      },
      {"bonfie.rorre.liveliness.biome.1", "bonfie.rorre.liveliness.biome.2", "bonfie.rorre.liveliness.biome.3", "bonfie.rorre.liveliness.biome.4"},
      {"bonfie.tsira.liveliness.biome.1", "bonfie.tsira.liveliness.biome.2", "bonfie.tsira.liveliness.biome.3", "bonfie.tsira.liveliness.biome.4"},
      {"bonfie.ari.liveliness.biome.1", "bonfie.ari.liveliness.biome.2", "bonfie.ari.liveliness.biome.3", "bonfie.ari.liveliness.biome.4"},
      {"bonfie.siera.liveliness.biome.1", "bonfie.siera.liveliness.biome.2", "bonfie.siera.liveliness.biome.3", "bonfie.siera.liveliness.biome.4"},
      {"bonfie.femmi.liveliness.biome.1", "bonfie.femmi.liveliness.biome.2", "bonfie.femmi.liveliness.biome.3", "bonfie.femmi.liveliness.biome.4"},
      {"bonfie.makima.liveliness.biome.1", "bonfie.makima.liveliness.biome.2", "bonfie.makima.liveliness.biome.3", "bonfie.makima.liveliness.biome.4"},
      {"bonfie.mob.nyx.ambient.biome"},
      {"bonfie.mob.skelliga.ambient.biome"},
      {"bonfie.mob.kaboom.ambient.biome"}
   };
   private static final int CAVE_MAX_Y = 40;
   private static final double AMBIENT_RANGE = 32.0;
   private static final int ARMOR_MEDIUM = 1;
   private static final int MINUTE = 1200;
   private static final String[][] END_LINES = new String[][]{
      {"bonfie.react.end.bonfie.1", "bonfie.react.end.bonfie.2", "bonfie.react.end.bonfie.3"},
      {"bonfie.react.end.chiku.1", "bonfie.react.end.chiku.2", "bonfie.react.end.chiku.3"},
      {"bonfie.react.end.fexa.1", "bonfie.react.end.fexa.2", "bonfie.react.end.fexa.3"},
      {"bonfie.react.end.frenni.1", "bonfie.react.end.frenni.2", "bonfie.react.end.frenni.3"},
      {"bonfie.liveliness_reactions.560", "bonfie.liveliness_reactions.561", "bonfie.liveliness_reactions.562"},
      {"bonfie.elora.liveliness.end.1", "bonfie.elora.liveliness.end.2", "bonfie.elora.liveliness.end.3"},
      {"bonfie.lucia.liveliness.end.1", "bonfie.lucia.liveliness.end.2", "bonfie.lucia.liveliness.end.3"},
      {"bonfie.rubie.liveliness.end.1", "bonfie.rubie.liveliness.end.2", "bonfie.rubie.liveliness.end.3"},
      {"bonfie.goldie.liveliness.end.1", "bonfie.goldie.liveliness.end.2", "bonfie.goldie.liveliness.end.3"},
      {"bonfie.malo.liveliness.end.1", "bonfie.malo.liveliness.end.2", "bonfie.malo.liveliness.end.3"},
      {"bonfie.renamon.liveliness.end.1", "bonfie.renamon.liveliness.end.2", "bonfie.renamon.liveliness.end.3"},
      {"bonfie.roxy.liveliness.end.1", "bonfie.roxy.liveliness.end.2", "bonfie.roxy.liveliness.end.3"},
      {"bonfie.miko.liveliness.end.1", "bonfie.miko.liveliness.end.2", "bonfie.miko.liveliness.end.3"},
      {"bonfie.nile.liveliness.end.1", "bonfie.nile.liveliness.end.2", "bonfie.nile.liveliness.end.3"},
      {"bonfie.sammy.liveliness.end.1", "bonfie.sammy.liveliness.end.2", "bonfie.sammy.liveliness.end.3"},
      {"bonfie.poppi.liveliness.end.1", "bonfie.poppi.liveliness.end.2", "bonfie.poppi.liveliness.end.3"},
      {"bonfie.celestia.liveliness.end.1", "bonfie.celestia.liveliness.end.2", "bonfie.celestia.liveliness.end.3"},
      {"bonfie.ballora.liveliness.end.1", "bonfie.ballora.liveliness.end.2", "bonfie.ballora.liveliness.end.3"},
      {"bonfie.ffreddy.liveliness.end.1", "bonfie.ffreddy.liveliness.end.2", "bonfie.ffreddy.liveliness.end.3"},
      {"bonfie.ffoxy.liveliness.end.1", "bonfie.ffoxy.liveliness.end.2", "bonfie.ffoxy.liveliness.end.3"},
      {"bonfie.lolbit.liveliness.end.1", "bonfie.lolbit.liveliness.end.2", "bonfie.lolbit.liveliness.end.3"},
      {"bonfie.tangle.liveliness.end.1", "bonfie.tangle.liveliness.end.2", "bonfie.tangle.liveliness.end.3"},
      {"bonfie.ankha.liveliness.end.1", "bonfie.ankha.liveliness.end.2", "bonfie.ankha.liveliness.end.3"},
      {"bonfie.vilma.liveliness.end.1", "bonfie.vilma.liveliness.end.2", "bonfie.vilma.liveliness.end.3"},
      {"bonfie.eliza.liveliness.end.1", "bonfie.eliza.liveliness.end.2", "bonfie.eliza.liveliness.end.3"},
      {"bonfie.enni.liveliness.end.1", "bonfie.enni.liveliness.end.2", "bonfie.enni.liveliness.end.3"},
      {"bonfie.fluttershy.liveliness.end.1", "bonfie.fluttershy.liveliness.end.2", "bonfie.fluttershy.liveliness.end.3"},
      {"bonfie.rorre.liveliness.end.1", "bonfie.rorre.liveliness.end.2", "bonfie.rorre.liveliness.end.3"},
      {"bonfie.tsira.liveliness.end.1", "bonfie.tsira.liveliness.end.2", "bonfie.tsira.liveliness.end.3"},
      {"bonfie.ari.liveliness.end.1", "bonfie.ari.liveliness.end.2", "bonfie.ari.liveliness.end.3"},
      {"bonfie.siera.liveliness.end.1", "bonfie.siera.liveliness.end.2", "bonfie.siera.liveliness.end.3"},
      {"bonfie.femmi.liveliness.end.1", "bonfie.femmi.liveliness.end.2", "bonfie.femmi.liveliness.end.3"},
      {"bonfie.makima.liveliness.end.1", "bonfie.makima.liveliness.end.2", "bonfie.makima.liveliness.end.3"},
      {"bonfie.mob.nyx.ambient.end"},
      {"bonfie.mob.skelliga.ambient.end"},
      {"bonfie.mob.kaboom.ambient.end"}
   };
   private static final double OFFER_NEAR_SQ = 64.0;
   private static final double STARE_COS = 0.966;
   private static final double COMBAT_RANGE = 24.0;
   private static final int FOOD_MEAT = 1;
   private static final int PEACEFUL_CD = 300;
   private static final int ARMOR_LIGHT = 0;
   private static final Map<UUID, int[]> DEATH_VOICES = new HashMap<>();
   private static final int CAMPFIRE_R = 2;
   private static final int FOOD_VEG = 0;
   private static final int SURF_CARPET = 5;
   private static final int ARMOR_DIAMOND = 2;
   private static final int CAT_CAVE = 7;
   private static final double STARE_MAX_DIST = 20.0;
   private static final int CAT_HOME = 8;
   private static final String[][][] FOOD_LINES = new String[][][]{
      {
            {"bonfie.liveliness_reactions.349", "bonfie.liveliness_reactions.350", "bonfie.liveliness_reactions.351"},
            {"bonfie.liveliness_reactions.352", "bonfie.liveliness_reactions.353", "bonfie.liveliness_reactions.354"},
            {"bonfie.liveliness_reactions.355", "bonfie.liveliness_reactions.356", "bonfie.liveliness_reactions.357"},
            {"bonfie.liveliness_reactions.358", "bonfie.liveliness_reactions.359", "bonfie.liveliness_reactions.360"},
            {"bonfie.liveliness_reactions.614", "bonfie.liveliness_reactions.615", "bonfie.liveliness_reactions.616"},
            {"bonfie.elora.liveliness.food_veg.1", "bonfie.elora.liveliness.food_veg.2", "bonfie.elora.liveliness.food_veg.3"},
            {"bonfie.lucia.liveliness.food_veg.1", "bonfie.lucia.liveliness.food_veg.2", "bonfie.lucia.liveliness.food_veg.3"},
            {"bonfie.rubie.liveliness.food_veg.1", "bonfie.rubie.liveliness.food_veg.2", "bonfie.rubie.liveliness.food_veg.3"},
            {"bonfie.goldie.liveliness.food_veg.1", "bonfie.goldie.liveliness.food_veg.2", "bonfie.goldie.liveliness.food_veg.3"},
            {"bonfie.malo.liveliness.food_veg.1", "bonfie.malo.liveliness.food_veg.2", "bonfie.malo.liveliness.food_veg.3"},
            {"bonfie.renamon.liveliness.food_veg.1", "bonfie.renamon.liveliness.food_veg.2", "bonfie.renamon.liveliness.food_veg.3"},
            {"bonfie.roxy.liveliness.food_veg.1", "bonfie.roxy.liveliness.food_veg.2", "bonfie.roxy.liveliness.food_veg.3"},
            {"bonfie.miko.liveliness.food_veg.1", "bonfie.miko.liveliness.food_veg.2", "bonfie.miko.liveliness.food_veg.3"},
            {"bonfie.nile.liveliness.food_veg.1", "bonfie.nile.liveliness.food_veg.2", "bonfie.nile.liveliness.food_veg.3"},
            {"bonfie.sammy.liveliness.food_veg.1", "bonfie.sammy.liveliness.food_veg.2", "bonfie.sammy.liveliness.food_veg.3"},
            {"bonfie.poppi.liveliness.food_veg.1", "bonfie.poppi.liveliness.food_veg.2", "bonfie.poppi.liveliness.food_veg.3"},
            {"bonfie.celestia.liveliness.food_veg.1", "bonfie.celestia.liveliness.food_veg.2", "bonfie.celestia.liveliness.food_veg.3"},
            {"bonfie.ballora.liveliness.food_veg.1", "bonfie.ballora.liveliness.food_veg.2", "bonfie.ballora.liveliness.food_veg.3"},
            {"bonfie.ffreddy.liveliness.food_veg.1", "bonfie.ffreddy.liveliness.food_veg.2", "bonfie.ffreddy.liveliness.food_veg.3"},
            {"bonfie.ffoxy.liveliness.food_veg.1", "bonfie.ffoxy.liveliness.food_veg.2", "bonfie.ffoxy.liveliness.food_veg.3"},
            {"bonfie.lolbit.liveliness.food_veg.1", "bonfie.lolbit.liveliness.food_veg.2", "bonfie.lolbit.liveliness.food_veg.3"},
            {"bonfie.tangle.liveliness.food_veg.1", "bonfie.tangle.liveliness.food_veg.2", "bonfie.tangle.liveliness.food_veg.3"},
            {"bonfie.ankha.liveliness.food_veg.1", "bonfie.ankha.liveliness.food_veg.2", "bonfie.ankha.liveliness.food_veg.3"},
            {"bonfie.vilma.liveliness.food_veg.1", "bonfie.vilma.liveliness.food_veg.2", "bonfie.vilma.liveliness.food_veg.3"},
            {"bonfie.eliza.liveliness.food_veg.1", "bonfie.eliza.liveliness.food_veg.2", "bonfie.eliza.liveliness.food_veg.3"},
            {"bonfie.enni.liveliness.food_veg.1", "bonfie.enni.liveliness.food_veg.2", "bonfie.enni.liveliness.food_veg.3"},
            {"bonfie.fluttershy.liveliness.food_veg.1", "bonfie.fluttershy.liveliness.food_veg.2", "bonfie.fluttershy.liveliness.food_veg.3"},
            {"bonfie.rorre.liveliness.food_veg.1", "bonfie.rorre.liveliness.food_veg.2", "bonfie.rorre.liveliness.food_veg.3"},
            {"bonfie.tsira.liveliness.food_veg.1", "bonfie.tsira.liveliness.food_veg.2", "bonfie.tsira.liveliness.food_veg.3"},
            {"bonfie.ari.liveliness.food_veg.1", "bonfie.ari.liveliness.food_veg.2", "bonfie.ari.liveliness.food_veg.3"},
            {"bonfie.siera.liveliness.food_veg.1", "bonfie.siera.liveliness.food_veg.2", "bonfie.siera.liveliness.food_veg.3"},
            {"bonfie.femmi.liveliness.food_veg.1", "bonfie.femmi.liveliness.food_veg.2", "bonfie.femmi.liveliness.food_veg.3"},
            {"bonfie.makima.liveliness.food_veg.1", "bonfie.makima.liveliness.food_veg.2", "bonfie.makima.liveliness.food_veg.3"},
            {"bonfie.mob.nyx.ambient.food"},
            {"bonfie.mob.skelliga.ambient.food"},
            {"bonfie.mob.kaboom.ambient.food"}
      },
      {
            {"bonfie.liveliness_reactions.361", "bonfie.liveliness_reactions.362", "bonfie.liveliness_reactions.363"},
            {"bonfie.liveliness_reactions.364", "bonfie.liveliness_reactions.365", "bonfie.liveliness_reactions.366"},
            {"bonfie.liveliness_reactions.367", "bonfie.liveliness_reactions.368", "bonfie.liveliness_reactions.369"},
            {"bonfie.liveliness_reactions.370", "bonfie.liveliness_reactions.371", "bonfie.liveliness_reactions.372"},
            {"bonfie.liveliness_reactions.617", "bonfie.liveliness_reactions.618", "bonfie.liveliness_reactions.619"},
            {"bonfie.elora.liveliness.food_meat.1", "bonfie.elora.liveliness.food_meat.2", "bonfie.elora.liveliness.food_meat.3"},
            {"bonfie.lucia.liveliness.food_meat.1", "bonfie.lucia.liveliness.food_meat.2", "bonfie.lucia.liveliness.food_meat.3"},
            {"bonfie.rubie.liveliness.food_meat.1", "bonfie.rubie.liveliness.food_meat.2", "bonfie.rubie.liveliness.food_meat.3"},
            {"bonfie.goldie.liveliness.food_meat.1", "bonfie.goldie.liveliness.food_meat.2", "bonfie.goldie.liveliness.food_meat.3"},
            {"bonfie.malo.liveliness.food_meat.1", "bonfie.malo.liveliness.food_meat.2", "bonfie.malo.liveliness.food_meat.3"},
            {"bonfie.renamon.liveliness.food_meat.1", "bonfie.renamon.liveliness.food_meat.2", "bonfie.renamon.liveliness.food_meat.3"},
            {"bonfie.roxy.liveliness.food_meat.1", "bonfie.roxy.liveliness.food_meat.2", "bonfie.roxy.liveliness.food_meat.3"},
            {"bonfie.miko.liveliness.food_meat.1", "bonfie.miko.liveliness.food_meat.2", "bonfie.miko.liveliness.food_meat.3"},
            {"bonfie.nile.liveliness.food_meat.1", "bonfie.nile.liveliness.food_meat.2", "bonfie.nile.liveliness.food_meat.3"},
            {"bonfie.sammy.liveliness.food_meat.1", "bonfie.sammy.liveliness.food_meat.2", "bonfie.sammy.liveliness.food_meat.3"},
            {"bonfie.poppi.liveliness.food_meat.1", "bonfie.poppi.liveliness.food_meat.2", "bonfie.poppi.liveliness.food_meat.3"},
            {"bonfie.celestia.liveliness.food_meat.1", "bonfie.celestia.liveliness.food_meat.2", "bonfie.celestia.liveliness.food_meat.3"},
            {"bonfie.ballora.liveliness.food_meat.1", "bonfie.ballora.liveliness.food_meat.2", "bonfie.ballora.liveliness.food_meat.3"},
            {"bonfie.ffreddy.liveliness.food_meat.1", "bonfie.ffreddy.liveliness.food_meat.2", "bonfie.ffreddy.liveliness.food_meat.3"},
            {"bonfie.ffoxy.liveliness.food_meat.1", "bonfie.ffoxy.liveliness.food_meat.2", "bonfie.ffoxy.liveliness.food_meat.3"},
            {"bonfie.lolbit.liveliness.food_meat.1", "bonfie.lolbit.liveliness.food_meat.2", "bonfie.lolbit.liveliness.food_meat.3"},
            {"bonfie.tangle.liveliness.food_meat.1", "bonfie.tangle.liveliness.food_meat.2", "bonfie.tangle.liveliness.food_meat.3"},
            {"bonfie.ankha.liveliness.food_meat.1", "bonfie.ankha.liveliness.food_meat.2", "bonfie.ankha.liveliness.food_meat.3"},
            {"bonfie.vilma.liveliness.food_meat.1", "bonfie.vilma.liveliness.food_meat.2", "bonfie.vilma.liveliness.food_meat.3"},
            {"bonfie.eliza.liveliness.food_meat.1", "bonfie.eliza.liveliness.food_meat.2", "bonfie.eliza.liveliness.food_meat.3"},
            {"bonfie.enni.liveliness.food_meat.1", "bonfie.enni.liveliness.food_meat.2", "bonfie.enni.liveliness.food_meat.3"},
            {"bonfie.fluttershy.liveliness.food_meat.1", "bonfie.fluttershy.liveliness.food_meat.2", "bonfie.fluttershy.liveliness.food_meat.3"},
            {"bonfie.rorre.liveliness.food_meat.1", "bonfie.rorre.liveliness.food_meat.2", "bonfie.rorre.liveliness.food_meat.3"},
            {"bonfie.tsira.liveliness.food_meat.1", "bonfie.tsira.liveliness.food_meat.2", "bonfie.tsira.liveliness.food_meat.3"},
            {"bonfie.ari.liveliness.food_meat.1", "bonfie.ari.liveliness.food_meat.2", "bonfie.ari.liveliness.food_meat.3"},
            {"bonfie.siera.liveliness.food_meat.1", "bonfie.siera.liveliness.food_meat.2", "bonfie.siera.liveliness.food_meat.3"},
            {"bonfie.femmi.liveliness.food_meat.1", "bonfie.femmi.liveliness.food_meat.2", "bonfie.femmi.liveliness.food_meat.3"},
            {"bonfie.makima.liveliness.food_meat.1", "bonfie.makima.liveliness.food_meat.2", "bonfie.makima.liveliness.food_meat.3"},
            {"bonfie.mob.nyx.ambient.food"},
            {"bonfie.mob.skelliga.ambient.food"},
            {"bonfie.mob.kaboom.ambient.food"}
      },
      {
            {"bonfie.liveliness_reactions.373", "bonfie.liveliness_reactions.374", "bonfie.liveliness_reactions.375"},
            {"bonfie.liveliness_reactions.376", "bonfie.liveliness_reactions.377", "bonfie.liveliness_reactions.378"},
            {"bonfie.liveliness_reactions.379", "bonfie.liveliness_reactions.380", "bonfie.liveliness_reactions.381"},
            {"bonfie.liveliness_reactions.382", "bonfie.liveliness_reactions.383", "bonfie.liveliness_reactions.384"},
            {"bonfie.liveliness_reactions.620", "bonfie.liveliness_reactions.621", "bonfie.liveliness_reactions.622"},
            {"bonfie.elora.liveliness.food_berry.1", "bonfie.elora.liveliness.food_berry.2", "bonfie.elora.liveliness.food_berry.3"},
            {"bonfie.lucia.liveliness.food_berry.1", "bonfie.lucia.liveliness.food_berry.2", "bonfie.lucia.liveliness.food_berry.3"},
            {"bonfie.rubie.liveliness.food_berry.1", "bonfie.rubie.liveliness.food_berry.2", "bonfie.rubie.liveliness.food_berry.3"},
            {"bonfie.goldie.liveliness.food_berry.1", "bonfie.goldie.liveliness.food_berry.2", "bonfie.goldie.liveliness.food_berry.3"},
            {"bonfie.malo.liveliness.food_berry.1", "bonfie.malo.liveliness.food_berry.2", "bonfie.malo.liveliness.food_berry.3"},
            {"bonfie.renamon.liveliness.food_berry.1", "bonfie.renamon.liveliness.food_berry.2", "bonfie.renamon.liveliness.food_berry.3"},
            {"bonfie.roxy.liveliness.food_berry.1", "bonfie.roxy.liveliness.food_berry.2", "bonfie.roxy.liveliness.food_berry.3"},
            {"bonfie.miko.liveliness.food_berry.1", "bonfie.miko.liveliness.food_berry.2", "bonfie.miko.liveliness.food_berry.3"},
            {"bonfie.nile.liveliness.food_berry.1", "bonfie.nile.liveliness.food_berry.2", "bonfie.nile.liveliness.food_berry.3"},
            {"bonfie.sammy.liveliness.food_berry.1", "bonfie.sammy.liveliness.food_berry.2", "bonfie.sammy.liveliness.food_berry.3"},
            {"bonfie.poppi.liveliness.food_berry.1", "bonfie.poppi.liveliness.food_berry.2", "bonfie.poppi.liveliness.food_berry.3"},
            {"bonfie.celestia.liveliness.food_berry.1", "bonfie.celestia.liveliness.food_berry.2", "bonfie.celestia.liveliness.food_berry.3"},
            {"bonfie.ballora.liveliness.food_berry.1", "bonfie.ballora.liveliness.food_berry.2", "bonfie.ballora.liveliness.food_berry.3"},
            {"bonfie.ffreddy.liveliness.food_berry.1", "bonfie.ffreddy.liveliness.food_berry.2", "bonfie.ffreddy.liveliness.food_berry.3"},
            {"bonfie.ffoxy.liveliness.food_berry.1", "bonfie.ffoxy.liveliness.food_berry.2", "bonfie.ffoxy.liveliness.food_berry.3"},
            {"bonfie.lolbit.liveliness.food_berry.1", "bonfie.lolbit.liveliness.food_berry.2", "bonfie.lolbit.liveliness.food_berry.3"},
            {"bonfie.tangle.liveliness.food_berry.1", "bonfie.tangle.liveliness.food_berry.2", "bonfie.tangle.liveliness.food_berry.3"},
            {"bonfie.ankha.liveliness.food_berry.1", "bonfie.ankha.liveliness.food_berry.2", "bonfie.ankha.liveliness.food_berry.3"},
            {"bonfie.vilma.liveliness.food_berry.1", "bonfie.vilma.liveliness.food_berry.2", "bonfie.vilma.liveliness.food_berry.3"},
            {"bonfie.eliza.liveliness.food_berry.1", "bonfie.eliza.liveliness.food_berry.2", "bonfie.eliza.liveliness.food_berry.3"},
            {"bonfie.enni.liveliness.food_berry.1", "bonfie.enni.liveliness.food_berry.2", "bonfie.enni.liveliness.food_berry.3"},
            {"bonfie.fluttershy.liveliness.food_berry.1", "bonfie.fluttershy.liveliness.food_berry.2", "bonfie.fluttershy.liveliness.food_berry.3"},
            {"bonfie.rorre.liveliness.food_berry.1", "bonfie.rorre.liveliness.food_berry.2", "bonfie.rorre.liveliness.food_berry.3"},
            {"bonfie.tsira.liveliness.food_berry.1", "bonfie.tsira.liveliness.food_berry.2", "bonfie.tsira.liveliness.food_berry.3"},
            {"bonfie.ari.liveliness.food_berry.1", "bonfie.ari.liveliness.food_berry.2", "bonfie.ari.liveliness.food_berry.3"},
            {"bonfie.siera.liveliness.food_berry.1", "bonfie.siera.liveliness.food_berry.2", "bonfie.siera.liveliness.food_berry.3"},
            {"bonfie.femmi.liveliness.food_berry.1", "bonfie.femmi.liveliness.food_berry.2", "bonfie.femmi.liveliness.food_berry.3"},
            {"bonfie.makima.liveliness.food_berry.1", "bonfie.makima.liveliness.food_berry.2", "bonfie.makima.liveliness.food_berry.3"},
            {"bonfie.mob.nyx.ambient.food"},
            {"bonfie.mob.skelliga.ambient.food"},
            {"bonfie.mob.kaboom.ambient.food"}
      },
      {
            {"bonfie.liveliness_reactions.385", "bonfie.liveliness_reactions.386", "bonfie.liveliness_reactions.387"},
            {"bonfie.liveliness_reactions.388", "bonfie.liveliness_reactions.389", "bonfie.liveliness_reactions.390"},
            {"bonfie.liveliness_reactions.391", "bonfie.liveliness_reactions.392", "bonfie.liveliness_reactions.393"},
            {"bonfie.liveliness_reactions.394", "bonfie.liveliness_reactions.395", "bonfie.liveliness_reactions.396"},
            {"bonfie.liveliness_reactions.623", "bonfie.liveliness_reactions.624", "bonfie.liveliness_reactions.625"},
            {"bonfie.elora.liveliness.food_sweet.1", "bonfie.elora.liveliness.food_sweet.2", "bonfie.elora.liveliness.food_sweet.3"},
            {"bonfie.lucia.liveliness.food_sweet.1", "bonfie.lucia.liveliness.food_sweet.2", "bonfie.lucia.liveliness.food_sweet.3"},
            {"bonfie.rubie.liveliness.food_sweet.1", "bonfie.rubie.liveliness.food_sweet.2", "bonfie.rubie.liveliness.food_sweet.3"},
            {"bonfie.goldie.liveliness.food_sweet.1", "bonfie.goldie.liveliness.food_sweet.2", "bonfie.goldie.liveliness.food_sweet.3"},
            {"bonfie.malo.liveliness.food_sweet.1", "bonfie.malo.liveliness.food_sweet.2", "bonfie.malo.liveliness.food_sweet.3"},
            {"bonfie.renamon.liveliness.food_sweet.1", "bonfie.renamon.liveliness.food_sweet.2", "bonfie.renamon.liveliness.food_sweet.3"},
            {"bonfie.roxy.liveliness.food_sweet.1", "bonfie.roxy.liveliness.food_sweet.2", "bonfie.roxy.liveliness.food_sweet.3"},
            {"bonfie.miko.liveliness.food_sweet.1", "bonfie.miko.liveliness.food_sweet.2", "bonfie.miko.liveliness.food_sweet.3"},
            {"bonfie.nile.liveliness.food_sweet.1", "bonfie.nile.liveliness.food_sweet.2", "bonfie.nile.liveliness.food_sweet.3"},
            {"bonfie.sammy.liveliness.food_sweet.1", "bonfie.sammy.liveliness.food_sweet.2", "bonfie.sammy.liveliness.food_sweet.3"},
            {"bonfie.poppi.liveliness.food_sweet.1", "bonfie.poppi.liveliness.food_sweet.2", "bonfie.poppi.liveliness.food_sweet.3"},
            {"bonfie.celestia.liveliness.food_sweet.1", "bonfie.celestia.liveliness.food_sweet.2", "bonfie.celestia.liveliness.food_sweet.3"},
            {"bonfie.ballora.liveliness.food_sweet.1", "bonfie.ballora.liveliness.food_sweet.2", "bonfie.ballora.liveliness.food_sweet.3"},
            {"bonfie.ffreddy.liveliness.food_sweet.1", "bonfie.ffreddy.liveliness.food_sweet.2", "bonfie.ffreddy.liveliness.food_sweet.3"},
            {"bonfie.ffoxy.liveliness.food_sweet.1", "bonfie.ffoxy.liveliness.food_sweet.2", "bonfie.ffoxy.liveliness.food_sweet.3"},
            {"bonfie.lolbit.liveliness.food_sweet.1", "bonfie.lolbit.liveliness.food_sweet.2", "bonfie.lolbit.liveliness.food_sweet.3"},
            {"bonfie.tangle.liveliness.food_sweet.1", "bonfie.tangle.liveliness.food_sweet.2", "bonfie.tangle.liveliness.food_sweet.3"},
            {"bonfie.ankha.liveliness.food_sweet.1", "bonfie.ankha.liveliness.food_sweet.2", "bonfie.ankha.liveliness.food_sweet.3"},
            {"bonfie.vilma.liveliness.food_sweet.1", "bonfie.vilma.liveliness.food_sweet.2", "bonfie.vilma.liveliness.food_sweet.3"},
            {"bonfie.eliza.liveliness.food_sweet.1", "bonfie.eliza.liveliness.food_sweet.2", "bonfie.eliza.liveliness.food_sweet.3"},
            {"bonfie.enni.liveliness.food_sweet.1", "bonfie.enni.liveliness.food_sweet.2", "bonfie.enni.liveliness.food_sweet.3"},
            {"bonfie.fluttershy.liveliness.food_sweet.1", "bonfie.fluttershy.liveliness.food_sweet.2", "bonfie.fluttershy.liveliness.food_sweet.3"},
            {"bonfie.rorre.liveliness.food_sweet.1", "bonfie.rorre.liveliness.food_sweet.2", "bonfie.rorre.liveliness.food_sweet.3"},
            {"bonfie.tsira.liveliness.food_sweet.1", "bonfie.tsira.liveliness.food_sweet.2", "bonfie.tsira.liveliness.food_sweet.3"},
            {"bonfie.ari.liveliness.food_sweet.1", "bonfie.ari.liveliness.food_sweet.2", "bonfie.ari.liveliness.food_sweet.3"},
            {"bonfie.siera.liveliness.food_sweet.1", "bonfie.siera.liveliness.food_sweet.2", "bonfie.siera.liveliness.food_sweet.3"},
            {"bonfie.femmi.liveliness.food_sweet.1", "bonfie.femmi.liveliness.food_sweet.2", "bonfie.femmi.liveliness.food_sweet.3"},
            {"bonfie.makima.liveliness.food_sweet.1", "bonfie.makima.liveliness.food_sweet.2", "bonfie.makima.liveliness.food_sweet.3"},
            {"bonfie.mob.nyx.ambient.food"},
            {"bonfie.mob.skelliga.ambient.food"},
            {"bonfie.mob.kaboom.ambient.food"}
      },
      {
            {"bonfie.liveliness_reactions.397", "bonfie.liveliness_reactions.398", "bonfie.liveliness_reactions.399"},
            {"bonfie.liveliness_reactions.400", "bonfie.liveliness_reactions.401", "bonfie.liveliness_reactions.402"},
            {"bonfie.liveliness_reactions.403", "bonfie.liveliness_reactions.404", "bonfie.liveliness_reactions.405"},
            {"bonfie.liveliness_reactions.406", "bonfie.liveliness_reactions.407", "bonfie.liveliness_reactions.408"},
            {"bonfie.liveliness_reactions.626", "bonfie.liveliness_reactions.627", "bonfie.liveliness_reactions.628"},
            {"bonfie.elora.liveliness.food_special.1", "bonfie.elora.liveliness.food_special.2", "bonfie.elora.liveliness.food_special.3"},
            {"bonfie.lucia.liveliness.food_special.1", "bonfie.lucia.liveliness.food_special.2", "bonfie.lucia.liveliness.food_special.3"},
            {"bonfie.rubie.liveliness.food_special.1", "bonfie.rubie.liveliness.food_special.2", "bonfie.rubie.liveliness.food_special.3"},
            {"bonfie.goldie.liveliness.food_special.1", "bonfie.goldie.liveliness.food_special.2", "bonfie.goldie.liveliness.food_special.3"},
            {"bonfie.malo.liveliness.food_special.1", "bonfie.malo.liveliness.food_special.2", "bonfie.malo.liveliness.food_special.3"},
            {"bonfie.renamon.liveliness.food_special.1", "bonfie.renamon.liveliness.food_special.2", "bonfie.renamon.liveliness.food_special.3"},
            {"bonfie.roxy.liveliness.food_special.1", "bonfie.roxy.liveliness.food_special.2", "bonfie.roxy.liveliness.food_special.3"},
            {"bonfie.miko.liveliness.food_special.1", "bonfie.miko.liveliness.food_special.2", "bonfie.miko.liveliness.food_special.3"},
            {"bonfie.nile.liveliness.food_special.1", "bonfie.nile.liveliness.food_special.2", "bonfie.nile.liveliness.food_special.3"},
            {"bonfie.sammy.liveliness.food_special.1", "bonfie.sammy.liveliness.food_special.2", "bonfie.sammy.liveliness.food_special.3"},
            {"bonfie.poppi.liveliness.food_special.1", "bonfie.poppi.liveliness.food_special.2", "bonfie.poppi.liveliness.food_special.3"},
            {"bonfie.celestia.liveliness.food_special.1", "bonfie.celestia.liveliness.food_special.2", "bonfie.celestia.liveliness.food_special.3"},
            {"bonfie.ballora.liveliness.food_special.1", "bonfie.ballora.liveliness.food_special.2", "bonfie.ballora.liveliness.food_special.3"},
            {"bonfie.ffreddy.liveliness.food_special.1", "bonfie.ffreddy.liveliness.food_special.2", "bonfie.ffreddy.liveliness.food_special.3"},
            {"bonfie.ffoxy.liveliness.food_special.1", "bonfie.ffoxy.liveliness.food_special.2", "bonfie.ffoxy.liveliness.food_special.3"},
            {"bonfie.lolbit.liveliness.food_special.1", "bonfie.lolbit.liveliness.food_special.2", "bonfie.lolbit.liveliness.food_special.3"},
            {"bonfie.tangle.liveliness.food_special.1", "bonfie.tangle.liveliness.food_special.2", "bonfie.tangle.liveliness.food_special.3"},
            {"bonfie.ankha.liveliness.food_special.1", "bonfie.ankha.liveliness.food_special.2", "bonfie.ankha.liveliness.food_special.3"},
            {"bonfie.vilma.liveliness.food_special.1", "bonfie.vilma.liveliness.food_special.2", "bonfie.vilma.liveliness.food_special.3"},
            {"bonfie.eliza.liveliness.food_special.1", "bonfie.eliza.liveliness.food_special.2", "bonfie.eliza.liveliness.food_special.3"},
            {"bonfie.enni.liveliness.food_special.1", "bonfie.enni.liveliness.food_special.2", "bonfie.enni.liveliness.food_special.3"},
            {"bonfie.fluttershy.liveliness.food_special.1", "bonfie.fluttershy.liveliness.food_special.2", "bonfie.fluttershy.liveliness.food_special.3"},
            {"bonfie.rorre.liveliness.food_special.1", "bonfie.rorre.liveliness.food_special.2", "bonfie.rorre.liveliness.food_special.3"},
            {"bonfie.tsira.liveliness.food_special.1", "bonfie.tsira.liveliness.food_special.2", "bonfie.tsira.liveliness.food_special.3"},
            {"bonfie.ari.liveliness.food_special.1", "bonfie.ari.liveliness.food_special.2", "bonfie.ari.liveliness.food_special.3"},
            {"bonfie.siera.liveliness.food_special.1", "bonfie.siera.liveliness.food_special.2", "bonfie.siera.liveliness.food_special.3"},
            {"bonfie.femmi.liveliness.food_special.1", "bonfie.femmi.liveliness.food_special.2", "bonfie.femmi.liveliness.food_special.3"},
            {"bonfie.makima.liveliness.food_special.1", "bonfie.makima.liveliness.food_special.2", "bonfie.makima.liveliness.food_special.3"},
            {"bonfie.mob.nyx.ambient.food"},
            {"bonfie.mob.skelliga.ambient.food"},
            {"bonfie.mob.kaboom.ambient.food"}
      }
   };
   private static final int CAT_FOOD = 13;
   private static final int CAT_GEAR = 14;
   private static final int GEAR_CROSSBOW = 4;
   private static final Map<UUID, cf> STATE = new HashMap<>();
   private static final int DISC_RADIUS = 8;
   private static final String[][] CHEST_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.1",
            "bonfie.liveliness_reactions.2",
            "bonfie.liveliness_reactions.3",
            "bonfie.liveliness_reactions.4",
            "bonfie.liveliness_reactions.5",
            "bonfie.liveliness_reactions.6"
      },
      {
            "bonfie.liveliness_reactions.7",
            "bonfie.liveliness_reactions.8",
            "bonfie.liveliness_reactions.9",
            "bonfie.liveliness_reactions.10",
            "bonfie.liveliness_reactions.11",
            "bonfie.liveliness_reactions.12"
      },
      {
            "bonfie.liveliness_reactions.13",
            "bonfie.liveliness_reactions.14",
            "bonfie.liveliness_reactions.15",
            "bonfie.liveliness_reactions.16",
            "bonfie.liveliness_reactions.17",
            "bonfie.liveliness_reactions.18"
      },
      {
            "bonfie.liveliness_reactions.19",
            "bonfie.liveliness_reactions.20",
            "bonfie.liveliness_reactions.21",
            "bonfie.liveliness_reactions.22",
            "bonfie.liveliness_reactions.23",
            "bonfie.liveliness_reactions.24"
      },
      {
            "bonfie.liveliness_reactions.505",
            "bonfie.liveliness_reactions.506",
            "bonfie.liveliness_reactions.507",
            "bonfie.liveliness_reactions.508",
            "bonfie.liveliness_reactions.509",
            "bonfie.liveliness_reactions.510"
      },
      {
            "bonfie.elora.liveliness.chest.1",
            "bonfie.elora.liveliness.chest.2",
            "bonfie.elora.liveliness.chest.3",
            "bonfie.elora.liveliness.chest.4",
            "bonfie.elora.liveliness.chest.5",
            "bonfie.elora.liveliness.chest.6"
      },
      {
            "bonfie.lucia.liveliness.chest.1",
            "bonfie.lucia.liveliness.chest.2",
            "bonfie.lucia.liveliness.chest.3",
            "bonfie.lucia.liveliness.chest.4",
            "bonfie.lucia.liveliness.chest.5",
            "bonfie.lucia.liveliness.chest.6"
      },
      {
            "bonfie.rubie.liveliness.chest.1",
            "bonfie.rubie.liveliness.chest.2",
            "bonfie.rubie.liveliness.chest.3",
            "bonfie.rubie.liveliness.chest.4",
            "bonfie.rubie.liveliness.chest.5",
            "bonfie.rubie.liveliness.chest.6"
      },
      {
            "bonfie.goldie.liveliness.chest.1",
            "bonfie.goldie.liveliness.chest.2",
            "bonfie.goldie.liveliness.chest.3",
            "bonfie.goldie.liveliness.chest.4",
            "bonfie.goldie.liveliness.chest.5",
            "bonfie.goldie.liveliness.chest.6"
      },
      {
            "bonfie.malo.liveliness.chest.1",
            "bonfie.malo.liveliness.chest.2",
            "bonfie.malo.liveliness.chest.3",
            "bonfie.malo.liveliness.chest.4",
            "bonfie.malo.liveliness.chest.5",
            "bonfie.malo.liveliness.chest.6"
      },
      {
            "bonfie.renamon.liveliness.chest.1",
            "bonfie.renamon.liveliness.chest.2",
            "bonfie.renamon.liveliness.chest.3",
            "bonfie.renamon.liveliness.chest.4",
            "bonfie.renamon.liveliness.chest.5",
            "bonfie.renamon.liveliness.chest.6"
      },
      {
            "bonfie.roxy.liveliness.chest.1",
            "bonfie.roxy.liveliness.chest.2",
            "bonfie.roxy.liveliness.chest.3",
            "bonfie.roxy.liveliness.chest.4",
            "bonfie.roxy.liveliness.chest.5",
            "bonfie.roxy.liveliness.chest.6"
      },
      {
            "bonfie.miko.liveliness.chest.1",
            "bonfie.miko.liveliness.chest.2",
            "bonfie.miko.liveliness.chest.3",
            "bonfie.miko.liveliness.chest.4",
            "bonfie.miko.liveliness.chest.5",
            "bonfie.miko.liveliness.chest.6"
      },
      {
            "bonfie.nile.liveliness.chest.1",
            "bonfie.nile.liveliness.chest.2",
            "bonfie.nile.liveliness.chest.3",
            "bonfie.nile.liveliness.chest.4",
            "bonfie.nile.liveliness.chest.5",
            "bonfie.nile.liveliness.chest.6"
      },
      {
            "bonfie.sammy.liveliness.chest.1",
            "bonfie.sammy.liveliness.chest.2",
            "bonfie.sammy.liveliness.chest.3",
            "bonfie.sammy.liveliness.chest.4",
            "bonfie.sammy.liveliness.chest.5",
            "bonfie.sammy.liveliness.chest.6"
      },
      {
            "bonfie.poppi.liveliness.chest.1",
            "bonfie.poppi.liveliness.chest.2",
            "bonfie.poppi.liveliness.chest.3",
            "bonfie.poppi.liveliness.chest.4",
            "bonfie.poppi.liveliness.chest.5",
            "bonfie.poppi.liveliness.chest.6"
      },
      {
            "bonfie.celestia.liveliness.chest.1",
            "bonfie.celestia.liveliness.chest.2",
            "bonfie.celestia.liveliness.chest.3",
            "bonfie.celestia.liveliness.chest.4",
            "bonfie.celestia.liveliness.chest.5",
            "bonfie.celestia.liveliness.chest.6"
      },
      {
            "bonfie.ballora.liveliness.chest.1",
            "bonfie.ballora.liveliness.chest.2",
            "bonfie.ballora.liveliness.chest.3",
            "bonfie.ballora.liveliness.chest.4",
            "bonfie.ballora.liveliness.chest.5",
            "bonfie.ballora.liveliness.chest.6"
      },
      {
            "bonfie.ffreddy.liveliness.chest.1",
            "bonfie.ffreddy.liveliness.chest.2",
            "bonfie.ffreddy.liveliness.chest.3",
            "bonfie.ffreddy.liveliness.chest.4",
            "bonfie.ffreddy.liveliness.chest.5",
            "bonfie.ffreddy.liveliness.chest.6"
      },
      {
            "bonfie.ffoxy.liveliness.chest.1",
            "bonfie.ffoxy.liveliness.chest.2",
            "bonfie.ffoxy.liveliness.chest.3",
            "bonfie.ffoxy.liveliness.chest.4",
            "bonfie.ffoxy.liveliness.chest.5",
            "bonfie.ffoxy.liveliness.chest.6"
      },
      {
            "bonfie.lolbit.liveliness.chest.1",
            "bonfie.lolbit.liveliness.chest.2",
            "bonfie.lolbit.liveliness.chest.3",
            "bonfie.lolbit.liveliness.chest.4",
            "bonfie.lolbit.liveliness.chest.5",
            "bonfie.lolbit.liveliness.chest.6"
      },
      {
            "bonfie.tangle.liveliness.chest.1",
            "bonfie.tangle.liveliness.chest.2",
            "bonfie.tangle.liveliness.chest.3",
            "bonfie.tangle.liveliness.chest.4",
            "bonfie.tangle.liveliness.chest.5",
            "bonfie.tangle.liveliness.chest.6"
      },
      {
            "bonfie.ankha.liveliness.chest.1",
            "bonfie.ankha.liveliness.chest.2",
            "bonfie.ankha.liveliness.chest.3",
            "bonfie.ankha.liveliness.chest.4",
            "bonfie.ankha.liveliness.chest.5",
            "bonfie.ankha.liveliness.chest.6"
      },
      {
            "bonfie.vilma.liveliness.chest.1",
            "bonfie.vilma.liveliness.chest.2",
            "bonfie.vilma.liveliness.chest.3",
            "bonfie.vilma.liveliness.chest.4",
            "bonfie.vilma.liveliness.chest.5",
            "bonfie.vilma.liveliness.chest.6"
      },
      {
            "bonfie.eliza.liveliness.chest.1",
            "bonfie.eliza.liveliness.chest.2",
            "bonfie.eliza.liveliness.chest.3",
            "bonfie.eliza.liveliness.chest.4",
            "bonfie.eliza.liveliness.chest.5",
            "bonfie.eliza.liveliness.chest.6"
      },
      {
            "bonfie.enni.liveliness.chest.1",
            "bonfie.enni.liveliness.chest.2",
            "bonfie.enni.liveliness.chest.3",
            "bonfie.enni.liveliness.chest.4",
            "bonfie.enni.liveliness.chest.5",
            "bonfie.enni.liveliness.chest.6"
      },
      {
            "bonfie.fluttershy.liveliness.chest.1",
            "bonfie.fluttershy.liveliness.chest.2",
            "bonfie.fluttershy.liveliness.chest.3",
            "bonfie.fluttershy.liveliness.chest.4",
            "bonfie.fluttershy.liveliness.chest.5",
            "bonfie.fluttershy.liveliness.chest.6"
      },
      {
            "bonfie.rorre.liveliness.chest.1",
            "bonfie.rorre.liveliness.chest.2",
            "bonfie.rorre.liveliness.chest.3",
            "bonfie.rorre.liveliness.chest.4",
            "bonfie.rorre.liveliness.chest.5",
            "bonfie.rorre.liveliness.chest.6"
      },
      {
            "bonfie.tsira.liveliness.chest.1",
            "bonfie.tsira.liveliness.chest.2",
            "bonfie.tsira.liveliness.chest.3",
            "bonfie.tsira.liveliness.chest.4",
            "bonfie.tsira.liveliness.chest.5",
            "bonfie.tsira.liveliness.chest.6"
      },
      {
            "bonfie.ari.liveliness.chest.1",
            "bonfie.ari.liveliness.chest.2",
            "bonfie.ari.liveliness.chest.3",
            "bonfie.ari.liveliness.chest.4",
            "bonfie.ari.liveliness.chest.5",
            "bonfie.ari.liveliness.chest.6"
      },
      {
            "bonfie.siera.liveliness.chest.1",
            "bonfie.siera.liveliness.chest.2",
            "bonfie.siera.liveliness.chest.3",
            "bonfie.siera.liveliness.chest.4",
            "bonfie.siera.liveliness.chest.5",
            "bonfie.siera.liveliness.chest.6"
      },
      {
            "bonfie.femmi.liveliness.chest.1",
            "bonfie.femmi.liveliness.chest.2",
            "bonfie.femmi.liveliness.chest.3",
            "bonfie.femmi.liveliness.chest.4",
            "bonfie.femmi.liveliness.chest.5",
            "bonfie.femmi.liveliness.chest.6"
      },
      {
            "bonfie.makima.liveliness.chest.1",
            "bonfie.makima.liveliness.chest.2",
            "bonfie.makima.liveliness.chest.3",
            "bonfie.makima.liveliness.chest.4",
            "bonfie.makima.liveliness.chest.5",
            "bonfie.makima.liveliness.chest.6"
      },
      {"bonfie.mob.nyx.ambient.chest"},
      {"bonfie.mob.skelliga.ambient.chest"},
      {"bonfie.mob.kaboom.ambient.chest"}
   };
   private static final int CAT_STARE = 15;
   private static final int FOOD_SPECIAL = 4;
   private static final String[][] NETHER_LINES = new String[][]{
      {"bonfie.react.nether.bonfie.1", "bonfie.react.nether.bonfie.2", "bonfie.react.nether.bonfie.3"},
      {"bonfie.react.nether.chiku.1", "bonfie.react.nether.chiku.2", "bonfie.react.nether.chiku.3"},
      {"bonfie.react.nether.fexa.1", "bonfie.react.nether.fexa.2", "bonfie.react.nether.fexa.3"},
      {"bonfie.react.nether.frenni.1", "bonfie.react.nether.frenni.2", "bonfie.react.nether.frenni.3"},
      {"bonfie.liveliness_reactions.557", "bonfie.liveliness_reactions.558", "bonfie.liveliness_reactions.559"},
      {"bonfie.elora.liveliness.nether.1", "bonfie.elora.liveliness.nether.2", "bonfie.elora.liveliness.nether.3"},
      {"bonfie.lucia.liveliness.nether.1", "bonfie.lucia.liveliness.nether.2", "bonfie.lucia.liveliness.nether.3"},
      {"bonfie.rubie.liveliness.nether.1", "bonfie.rubie.liveliness.nether.2", "bonfie.rubie.liveliness.nether.3"},
      {"bonfie.goldie.liveliness.nether.1", "bonfie.goldie.liveliness.nether.2", "bonfie.goldie.liveliness.nether.3"},
      {"bonfie.malo.liveliness.nether.1", "bonfie.malo.liveliness.nether.2", "bonfie.malo.liveliness.nether.3"},
      {"bonfie.renamon.liveliness.nether.1", "bonfie.renamon.liveliness.nether.2", "bonfie.renamon.liveliness.nether.3"},
      {"bonfie.roxy.liveliness.nether.1", "bonfie.roxy.liveliness.nether.2", "bonfie.roxy.liveliness.nether.3"},
      {"bonfie.miko.liveliness.nether.1", "bonfie.miko.liveliness.nether.2", "bonfie.miko.liveliness.nether.3"},
      {"bonfie.nile.liveliness.nether.1", "bonfie.nile.liveliness.nether.2", "bonfie.nile.liveliness.nether.3"},
      {"bonfie.sammy.liveliness.nether.1", "bonfie.sammy.liveliness.nether.2", "bonfie.sammy.liveliness.nether.3"},
      {"bonfie.poppi.liveliness.nether.1", "bonfie.poppi.liveliness.nether.2", "bonfie.poppi.liveliness.nether.3"},
      {"bonfie.celestia.liveliness.nether.1", "bonfie.celestia.liveliness.nether.2", "bonfie.celestia.liveliness.nether.3"},
      {"bonfie.ballora.liveliness.nether.1", "bonfie.ballora.liveliness.nether.2", "bonfie.ballora.liveliness.nether.3"},
      {"bonfie.ffreddy.liveliness.nether.1", "bonfie.ffreddy.liveliness.nether.2", "bonfie.ffreddy.liveliness.nether.3"},
      {"bonfie.ffoxy.liveliness.nether.1", "bonfie.ffoxy.liveliness.nether.2", "bonfie.ffoxy.liveliness.nether.3"},
      {"bonfie.lolbit.liveliness.nether.1", "bonfie.lolbit.liveliness.nether.2", "bonfie.lolbit.liveliness.nether.3"},
      {"bonfie.tangle.liveliness.nether.1", "bonfie.tangle.liveliness.nether.2", "bonfie.tangle.liveliness.nether.3"},
      {"bonfie.ankha.liveliness.nether.1", "bonfie.ankha.liveliness.nether.2", "bonfie.ankha.liveliness.nether.3"},
      {"bonfie.vilma.liveliness.nether.1", "bonfie.vilma.liveliness.nether.2", "bonfie.vilma.liveliness.nether.3"},
      {"bonfie.eliza.liveliness.nether.1", "bonfie.eliza.liveliness.nether.2", "bonfie.eliza.liveliness.nether.3"},
      {"bonfie.enni.liveliness.nether.1", "bonfie.enni.liveliness.nether.2", "bonfie.enni.liveliness.nether.3"},
      {"bonfie.fluttershy.liveliness.nether.1", "bonfie.fluttershy.liveliness.nether.2", "bonfie.fluttershy.liveliness.nether.3"},
      {"bonfie.rorre.liveliness.nether.1", "bonfie.rorre.liveliness.nether.2", "bonfie.rorre.liveliness.nether.3"},
      {"bonfie.tsira.liveliness.nether.1", "bonfie.tsira.liveliness.nether.2", "bonfie.tsira.liveliness.nether.3"},
      {"bonfie.ari.liveliness.nether.1", "bonfie.ari.liveliness.nether.2", "bonfie.ari.liveliness.nether.3"},
      {"bonfie.siera.liveliness.nether.1", "bonfie.siera.liveliness.nether.2", "bonfie.siera.liveliness.nether.3"},
      {"bonfie.femmi.liveliness.nether.1", "bonfie.femmi.liveliness.nether.2", "bonfie.femmi.liveliness.nether.3"},
      {"bonfie.makima.liveliness.nether.1", "bonfie.makima.liveliness.nether.2", "bonfie.makima.liveliness.nether.3"},
      {"bonfie.mob.nyx.ambient.nether"},
      {"bonfie.mob.skelliga.ambient.nether"},
      {"bonfie.mob.kaboom.ambient.nether"}
   };
   private static final int GEAR_SWORD = 1;
   private static final int FOOD_BERRY = 2;
   private static final String[][] BANNER_LINES = new String[][]{
      {"bonfie.react.banner.bonfie.1", "bonfie.react.banner.bonfie.2", "bonfie.react.banner.bonfie.3"},
      {"bonfie.react.banner.chiku.1", "bonfie.react.banner.chiku.2", "bonfie.react.banner.chiku.3"},
      {"bonfie.react.banner.fexa.1", "bonfie.react.banner.fexa.2", "bonfie.react.banner.fexa.3"},
      {"bonfie.react.banner.frenni.1", "bonfie.react.banner.frenni.2", "bonfie.react.banner.frenni.3"},
      {"bonfie.liveliness_reactions.570", "bonfie.liveliness_reactions.571", "bonfie.liveliness_reactions.572"},
      {"bonfie.elora.liveliness.banner.1", "bonfie.elora.liveliness.banner.2", "bonfie.elora.liveliness.banner.3"},
      {"bonfie.lucia.liveliness.banner.1", "bonfie.lucia.liveliness.banner.2", "bonfie.lucia.liveliness.banner.3"},
      {"bonfie.rubie.liveliness.banner.1", "bonfie.rubie.liveliness.banner.2", "bonfie.rubie.liveliness.banner.3"},
      {"bonfie.goldie.liveliness.banner.1", "bonfie.goldie.liveliness.banner.2", "bonfie.goldie.liveliness.banner.3"},
      {"bonfie.malo.liveliness.banner.1", "bonfie.malo.liveliness.banner.2", "bonfie.malo.liveliness.banner.3"},
      {"bonfie.renamon.liveliness.banner.1", "bonfie.renamon.liveliness.banner.2", "bonfie.renamon.liveliness.banner.3"},
      {"bonfie.roxy.liveliness.banner.1", "bonfie.roxy.liveliness.banner.2", "bonfie.roxy.liveliness.banner.3"},
      {"bonfie.miko.liveliness.banner.1", "bonfie.miko.liveliness.banner.2", "bonfie.miko.liveliness.banner.3"},
      {"bonfie.nile.liveliness.banner.1", "bonfie.nile.liveliness.banner.2", "bonfie.nile.liveliness.banner.3"},
      {"bonfie.sammy.liveliness.banner.1", "bonfie.sammy.liveliness.banner.2", "bonfie.sammy.liveliness.banner.3"},
      {"bonfie.poppi.liveliness.banner.1", "bonfie.poppi.liveliness.banner.2", "bonfie.poppi.liveliness.banner.3"},
      {"bonfie.celestia.liveliness.banner.1", "bonfie.celestia.liveliness.banner.2", "bonfie.celestia.liveliness.banner.3"},
      {"bonfie.ballora.liveliness.banner.1", "bonfie.ballora.liveliness.banner.2", "bonfie.ballora.liveliness.banner.3"},
      {"bonfie.ffreddy.liveliness.banner.1", "bonfie.ffreddy.liveliness.banner.2", "bonfie.ffreddy.liveliness.banner.3"},
      {"bonfie.ffoxy.liveliness.banner.1", "bonfie.ffoxy.liveliness.banner.2", "bonfie.ffoxy.liveliness.banner.3"},
      {"bonfie.lolbit.liveliness.banner.1", "bonfie.lolbit.liveliness.banner.2", "bonfie.lolbit.liveliness.banner.3"},
      {"bonfie.tangle.liveliness.banner.1", "bonfie.tangle.liveliness.banner.2", "bonfie.tangle.liveliness.banner.3"},
      {"bonfie.ankha.liveliness.banner.1", "bonfie.ankha.liveliness.banner.2", "bonfie.ankha.liveliness.banner.3"},
      {"bonfie.vilma.liveliness.banner.1", "bonfie.vilma.liveliness.banner.2", "bonfie.vilma.liveliness.banner.3"},
      {"bonfie.eliza.liveliness.banner.1", "bonfie.eliza.liveliness.banner.2", "bonfie.eliza.liveliness.banner.3"},
      {"bonfie.enni.liveliness.banner.1", "bonfie.enni.liveliness.banner.2", "bonfie.enni.liveliness.banner.3"},
      {"bonfie.fluttershy.liveliness.banner.1", "bonfie.fluttershy.liveliness.banner.2", "bonfie.fluttershy.liveliness.banner.3"},
      {"bonfie.rorre.liveliness.banner.1", "bonfie.rorre.liveliness.banner.2", "bonfie.rorre.liveliness.banner.3"},
      {"bonfie.tsira.liveliness.banner.1", "bonfie.tsira.liveliness.banner.2", "bonfie.tsira.liveliness.banner.3"},
      {"bonfie.ari.liveliness.banner.1", "bonfie.ari.liveliness.banner.2", "bonfie.ari.liveliness.banner.3"},
      {"bonfie.siera.liveliness.banner.1", "bonfie.siera.liveliness.banner.2", "bonfie.siera.liveliness.banner.3"},
      {"bonfie.femmi.liveliness.banner.1", "bonfie.femmi.liveliness.banner.2", "bonfie.femmi.liveliness.banner.3"},
      {"bonfie.makima.liveliness.banner.1", "bonfie.makima.liveliness.banner.2", "bonfie.makima.liveliness.banner.3"},
      {"bonfie.mob.nyx.ambient.banner"},
      {"bonfie.mob.skelliga.ambient.banner"},
      {"bonfie.mob.kaboom.ambient.banner"}
   };
   private static final int STARE_REQUIRED_TICKS = 1200;
   private static final double CONTAINER_RANGE = 24.0;
   private static final int GEAR_BOW = 3;
   private static final int BEACON_CD = 14400;
   private static final int STARE_CD = 3600;
   private static final int CAT_BIOME = 19;
   private static final int SURFACE_CD = 18000;
   private static final String[][] HOME_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.213",
            "bonfie.liveliness_reactions.214",
            "bonfie.liveliness_reactions.215",
            "bonfie.liveliness_reactions.216",
            "bonfie.liveliness_reactions.217",
            "bonfie.liveliness_reactions.218",
            "bonfie.liveliness_reactions.219"
      },
      {
            "bonfie.liveliness_reactions.220",
            "bonfie.liveliness_reactions.221",
            "bonfie.liveliness_reactions.222",
            "bonfie.liveliness_reactions.223",
            "bonfie.liveliness_reactions.224",
            "bonfie.liveliness_reactions.225",
            "bonfie.liveliness_reactions.226"
      },
      {
            "bonfie.liveliness_reactions.227",
            "bonfie.liveliness_reactions.228",
            "bonfie.liveliness_reactions.229",
            "bonfie.liveliness_reactions.230",
            "bonfie.liveliness_reactions.231",
            "bonfie.liveliness_reactions.232",
            "bonfie.liveliness_reactions.233"
      },
      {
            "bonfie.liveliness_reactions.234",
            "bonfie.liveliness_reactions.235",
            "bonfie.liveliness_reactions.236",
            "bonfie.liveliness_reactions.237",
            "bonfie.liveliness_reactions.238",
            "bonfie.liveliness_reactions.239",
            "bonfie.liveliness_reactions.240"
      },
      {
            "bonfie.liveliness_reactions.580",
            "bonfie.liveliness_reactions.581",
            "bonfie.liveliness_reactions.582",
            "bonfie.liveliness_reactions.583",
            "bonfie.liveliness_reactions.584",
            "bonfie.liveliness_reactions.585",
            "bonfie.liveliness_reactions.586"
      },
      {
            "bonfie.elora.liveliness.home.1",
            "bonfie.elora.liveliness.home.2",
            "bonfie.elora.liveliness.home.3",
            "bonfie.elora.liveliness.home.4",
            "bonfie.elora.liveliness.home.5",
            "bonfie.elora.liveliness.home.6",
            "bonfie.elora.liveliness.home.7"
      },
      {
            "bonfie.lucia.liveliness.home.1",
            "bonfie.lucia.liveliness.home.2",
            "bonfie.lucia.liveliness.home.3",
            "bonfie.lucia.liveliness.home.4",
            "bonfie.lucia.liveliness.home.5",
            "bonfie.lucia.liveliness.home.6",
            "bonfie.lucia.liveliness.home.7"
      },
      {
            "bonfie.rubie.liveliness.home.1",
            "bonfie.rubie.liveliness.home.2",
            "bonfie.rubie.liveliness.home.3",
            "bonfie.rubie.liveliness.home.4",
            "bonfie.rubie.liveliness.home.5",
            "bonfie.rubie.liveliness.home.6",
            "bonfie.rubie.liveliness.home.7"
      },
      {
            "bonfie.goldie.liveliness.home.1",
            "bonfie.goldie.liveliness.home.2",
            "bonfie.goldie.liveliness.home.3",
            "bonfie.goldie.liveliness.home.4",
            "bonfie.goldie.liveliness.home.5",
            "bonfie.goldie.liveliness.home.6",
            "bonfie.goldie.liveliness.home.7"
      },
      {
            "bonfie.malo.liveliness.home.1",
            "bonfie.malo.liveliness.home.2",
            "bonfie.malo.liveliness.home.3",
            "bonfie.malo.liveliness.home.4",
            "bonfie.malo.liveliness.home.5",
            "bonfie.malo.liveliness.home.6",
            "bonfie.malo.liveliness.home.7"
      },
      {
            "bonfie.renamon.liveliness.home.1",
            "bonfie.renamon.liveliness.home.2",
            "bonfie.renamon.liveliness.home.3",
            "bonfie.renamon.liveliness.home.4",
            "bonfie.renamon.liveliness.home.5",
            "bonfie.renamon.liveliness.home.6",
            "bonfie.renamon.liveliness.home.7"
      },
      {
            "bonfie.roxy.liveliness.home.1",
            "bonfie.roxy.liveliness.home.2",
            "bonfie.roxy.liveliness.home.3",
            "bonfie.roxy.liveliness.home.4",
            "bonfie.roxy.liveliness.home.5",
            "bonfie.roxy.liveliness.home.6",
            "bonfie.roxy.liveliness.home.7"
      },
      {
            "bonfie.miko.liveliness.home.1",
            "bonfie.miko.liveliness.home.2",
            "bonfie.miko.liveliness.home.3",
            "bonfie.miko.liveliness.home.4",
            "bonfie.miko.liveliness.home.5",
            "bonfie.miko.liveliness.home.6",
            "bonfie.miko.liveliness.home.7"
      },
      {
            "bonfie.nile.liveliness.home.1",
            "bonfie.nile.liveliness.home.2",
            "bonfie.nile.liveliness.home.3",
            "bonfie.nile.liveliness.home.4",
            "bonfie.nile.liveliness.home.5",
            "bonfie.nile.liveliness.home.6",
            "bonfie.nile.liveliness.home.7"
      },
      {
            "bonfie.sammy.liveliness.home.1",
            "bonfie.sammy.liveliness.home.2",
            "bonfie.sammy.liveliness.home.3",
            "bonfie.sammy.liveliness.home.4",
            "bonfie.sammy.liveliness.home.5",
            "bonfie.sammy.liveliness.home.6",
            "bonfie.sammy.liveliness.home.7"
      },
      {
            "bonfie.poppi.liveliness.home.1",
            "bonfie.poppi.liveliness.home.2",
            "bonfie.poppi.liveliness.home.3",
            "bonfie.poppi.liveliness.home.4",
            "bonfie.poppi.liveliness.home.5",
            "bonfie.poppi.liveliness.home.6",
            "bonfie.poppi.liveliness.home.7"
      },
      {
            "bonfie.celestia.liveliness.home.1",
            "bonfie.celestia.liveliness.home.2",
            "bonfie.celestia.liveliness.home.3",
            "bonfie.celestia.liveliness.home.4",
            "bonfie.celestia.liveliness.home.5",
            "bonfie.celestia.liveliness.home.6",
            "bonfie.celestia.liveliness.home.7"
      },
      {
            "bonfie.ballora.liveliness.home.1",
            "bonfie.ballora.liveliness.home.2",
            "bonfie.ballora.liveliness.home.3",
            "bonfie.ballora.liveliness.home.4",
            "bonfie.ballora.liveliness.home.5",
            "bonfie.ballora.liveliness.home.6",
            "bonfie.ballora.liveliness.home.7"
      },
      {
            "bonfie.ffreddy.liveliness.home.1",
            "bonfie.ffreddy.liveliness.home.2",
            "bonfie.ffreddy.liveliness.home.3",
            "bonfie.ffreddy.liveliness.home.4",
            "bonfie.ffreddy.liveliness.home.5",
            "bonfie.ffreddy.liveliness.home.6",
            "bonfie.ffreddy.liveliness.home.7"
      },
      {
            "bonfie.ffoxy.liveliness.home.1",
            "bonfie.ffoxy.liveliness.home.2",
            "bonfie.ffoxy.liveliness.home.3",
            "bonfie.ffoxy.liveliness.home.4",
            "bonfie.ffoxy.liveliness.home.5",
            "bonfie.ffoxy.liveliness.home.6",
            "bonfie.ffoxy.liveliness.home.7"
      },
      {
            "bonfie.lolbit.liveliness.home.1",
            "bonfie.lolbit.liveliness.home.2",
            "bonfie.lolbit.liveliness.home.3",
            "bonfie.lolbit.liveliness.home.4",
            "bonfie.lolbit.liveliness.home.5",
            "bonfie.lolbit.liveliness.home.6",
            "bonfie.lolbit.liveliness.home.7"
      },
      {
            "bonfie.tangle.liveliness.home.1",
            "bonfie.tangle.liveliness.home.2",
            "bonfie.tangle.liveliness.home.3",
            "bonfie.tangle.liveliness.home.4",
            "bonfie.tangle.liveliness.home.5",
            "bonfie.tangle.liveliness.home.6",
            "bonfie.tangle.liveliness.home.7"
      },
      {
            "bonfie.ankha.liveliness.home.1",
            "bonfie.ankha.liveliness.home.2",
            "bonfie.ankha.liveliness.home.3",
            "bonfie.ankha.liveliness.home.4",
            "bonfie.ankha.liveliness.home.5",
            "bonfie.ankha.liveliness.home.6",
            "bonfie.ankha.liveliness.home.7"
      },
      {
            "bonfie.vilma.liveliness.home.1",
            "bonfie.vilma.liveliness.home.2",
            "bonfie.vilma.liveliness.home.3",
            "bonfie.vilma.liveliness.home.4",
            "bonfie.vilma.liveliness.home.5",
            "bonfie.vilma.liveliness.home.6",
            "bonfie.vilma.liveliness.home.7"
      },
      {
            "bonfie.eliza.liveliness.home.1",
            "bonfie.eliza.liveliness.home.2",
            "bonfie.eliza.liveliness.home.3",
            "bonfie.eliza.liveliness.home.4",
            "bonfie.eliza.liveliness.home.5",
            "bonfie.eliza.liveliness.home.6",
            "bonfie.eliza.liveliness.home.7"
      },
      {
            "bonfie.enni.liveliness.home.1",
            "bonfie.enni.liveliness.home.2",
            "bonfie.enni.liveliness.home.3",
            "bonfie.enni.liveliness.home.4",
            "bonfie.enni.liveliness.home.5",
            "bonfie.enni.liveliness.home.6",
            "bonfie.enni.liveliness.home.7"
      },
      {
            "bonfie.fluttershy.liveliness.home.1",
            "bonfie.fluttershy.liveliness.home.2",
            "bonfie.fluttershy.liveliness.home.3",
            "bonfie.fluttershy.liveliness.home.4",
            "bonfie.fluttershy.liveliness.home.5",
            "bonfie.fluttershy.liveliness.home.6",
            "bonfie.fluttershy.liveliness.home.7"
      },
      {
            "bonfie.rorre.liveliness.home.1",
            "bonfie.rorre.liveliness.home.2",
            "bonfie.rorre.liveliness.home.3",
            "bonfie.rorre.liveliness.home.4",
            "bonfie.rorre.liveliness.home.5",
            "bonfie.rorre.liveliness.home.6",
            "bonfie.rorre.liveliness.home.7"
      },
      {
            "bonfie.tsira.liveliness.home.1",
            "bonfie.tsira.liveliness.home.2",
            "bonfie.tsira.liveliness.home.3",
            "bonfie.tsira.liveliness.home.4",
            "bonfie.tsira.liveliness.home.5",
            "bonfie.tsira.liveliness.home.6",
            "bonfie.tsira.liveliness.home.7"
      },
      {
            "bonfie.ari.liveliness.home.1",
            "bonfie.ari.liveliness.home.2",
            "bonfie.ari.liveliness.home.3",
            "bonfie.ari.liveliness.home.4",
            "bonfie.ari.liveliness.home.5",
            "bonfie.ari.liveliness.home.6",
            "bonfie.ari.liveliness.home.7"
      },
      {
            "bonfie.siera.liveliness.home.1",
            "bonfie.siera.liveliness.home.2",
            "bonfie.siera.liveliness.home.3",
            "bonfie.siera.liveliness.home.4",
            "bonfie.siera.liveliness.home.5",
            "bonfie.siera.liveliness.home.6",
            "bonfie.siera.liveliness.home.7"
      },
      {
            "bonfie.femmi.liveliness.home.1",
            "bonfie.femmi.liveliness.home.2",
            "bonfie.femmi.liveliness.home.3",
            "bonfie.femmi.liveliness.home.4",
            "bonfie.femmi.liveliness.home.5",
            "bonfie.femmi.liveliness.home.6",
            "bonfie.femmi.liveliness.home.7"
      },
      {
            "bonfie.makima.liveliness.home.1",
            "bonfie.makima.liveliness.home.2",
            "bonfie.makima.liveliness.home.3",
            "bonfie.makima.liveliness.home.4",
            "bonfie.makima.liveliness.home.5",
            "bonfie.makima.liveliness.home.6",
            "bonfie.makima.liveliness.home.7"
      },
      {"bonfie.mob.nyx.ambient.home"},
      {"bonfie.mob.skelliga.ambient.home"},
      {"bonfie.mob.kaboom.ambient.home"}
   };
   private static final int GEAR_TOOL = 0;
   private static final String[][] ANVIL_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.65",
            "bonfie.liveliness_reactions.66",
            "bonfie.liveliness_reactions.67",
            "bonfie.liveliness_reactions.68",
            "bonfie.liveliness_reactions.69"
      },
      {
            "bonfie.liveliness_reactions.70",
            "bonfie.liveliness_reactions.71",
            "bonfie.liveliness_reactions.72",
            "bonfie.liveliness_reactions.73",
            "bonfie.liveliness_reactions.74"
      },
      {
            "bonfie.liveliness_reactions.75",
            "bonfie.liveliness_reactions.76",
            "bonfie.liveliness_reactions.77",
            "bonfie.liveliness_reactions.78",
            "bonfie.liveliness_reactions.79"
      },
      {
            "bonfie.liveliness_reactions.80",
            "bonfie.liveliness_reactions.81",
            "bonfie.liveliness_reactions.82",
            "bonfie.liveliness_reactions.83",
            "bonfie.liveliness_reactions.84"
      },
      {
            "bonfie.liveliness_reactions.521",
            "bonfie.liveliness_reactions.522",
            "bonfie.liveliness_reactions.523",
            "bonfie.liveliness_reactions.524",
            "bonfie.liveliness_reactions.525"
      },
      {
            "bonfie.elora.liveliness.anvil.1",
            "bonfie.elora.liveliness.anvil.2",
            "bonfie.elora.liveliness.anvil.3",
            "bonfie.elora.liveliness.anvil.4",
            "bonfie.elora.liveliness.anvil.5"
      },
      {
            "bonfie.lucia.liveliness.anvil.1",
            "bonfie.lucia.liveliness.anvil.2",
            "bonfie.lucia.liveliness.anvil.3",
            "bonfie.lucia.liveliness.anvil.4",
            "bonfie.lucia.liveliness.anvil.5"
      },
      {
            "bonfie.rubie.liveliness.anvil.1",
            "bonfie.rubie.liveliness.anvil.2",
            "bonfie.rubie.liveliness.anvil.3",
            "bonfie.rubie.liveliness.anvil.4",
            "bonfie.rubie.liveliness.anvil.5"
      },
      {
            "bonfie.goldie.liveliness.anvil.1",
            "bonfie.goldie.liveliness.anvil.2",
            "bonfie.goldie.liveliness.anvil.3",
            "bonfie.goldie.liveliness.anvil.4",
            "bonfie.goldie.liveliness.anvil.5"
      },
      {
            "bonfie.malo.liveliness.anvil.1",
            "bonfie.malo.liveliness.anvil.2",
            "bonfie.malo.liveliness.anvil.3",
            "bonfie.malo.liveliness.anvil.4",
            "bonfie.malo.liveliness.anvil.5"
      },
      {
            "bonfie.renamon.liveliness.anvil.1",
            "bonfie.renamon.liveliness.anvil.2",
            "bonfie.renamon.liveliness.anvil.3",
            "bonfie.renamon.liveliness.anvil.4",
            "bonfie.renamon.liveliness.anvil.5"
      },
      {
            "bonfie.roxy.liveliness.anvil.1",
            "bonfie.roxy.liveliness.anvil.2",
            "bonfie.roxy.liveliness.anvil.3",
            "bonfie.roxy.liveliness.anvil.4",
            "bonfie.roxy.liveliness.anvil.5"
      },
      {
            "bonfie.miko.liveliness.anvil.1",
            "bonfie.miko.liveliness.anvil.2",
            "bonfie.miko.liveliness.anvil.3",
            "bonfie.miko.liveliness.anvil.4",
            "bonfie.miko.liveliness.anvil.5"
      },
      {
            "bonfie.nile.liveliness.anvil.1",
            "bonfie.nile.liveliness.anvil.2",
            "bonfie.nile.liveliness.anvil.3",
            "bonfie.nile.liveliness.anvil.4",
            "bonfie.nile.liveliness.anvil.5"
      },
      {
            "bonfie.sammy.liveliness.anvil.1",
            "bonfie.sammy.liveliness.anvil.2",
            "bonfie.sammy.liveliness.anvil.3",
            "bonfie.sammy.liveliness.anvil.4",
            "bonfie.sammy.liveliness.anvil.5"
      },
      {
            "bonfie.poppi.liveliness.anvil.1",
            "bonfie.poppi.liveliness.anvil.2",
            "bonfie.poppi.liveliness.anvil.3",
            "bonfie.poppi.liveliness.anvil.4",
            "bonfie.poppi.liveliness.anvil.5"
      },
      {
            "bonfie.celestia.liveliness.anvil.1",
            "bonfie.celestia.liveliness.anvil.2",
            "bonfie.celestia.liveliness.anvil.3",
            "bonfie.celestia.liveliness.anvil.4",
            "bonfie.celestia.liveliness.anvil.5"
      },
      {
            "bonfie.ballora.liveliness.anvil.1",
            "bonfie.ballora.liveliness.anvil.2",
            "bonfie.ballora.liveliness.anvil.3",
            "bonfie.ballora.liveliness.anvil.4",
            "bonfie.ballora.liveliness.anvil.5"
      },
      {
            "bonfie.ffreddy.liveliness.anvil.1",
            "bonfie.ffreddy.liveliness.anvil.2",
            "bonfie.ffreddy.liveliness.anvil.3",
            "bonfie.ffreddy.liveliness.anvil.4",
            "bonfie.ffreddy.liveliness.anvil.5"
      },
      {
            "bonfie.ffoxy.liveliness.anvil.1",
            "bonfie.ffoxy.liveliness.anvil.2",
            "bonfie.ffoxy.liveliness.anvil.3",
            "bonfie.ffoxy.liveliness.anvil.4",
            "bonfie.ffoxy.liveliness.anvil.5"
      },
      {
            "bonfie.lolbit.liveliness.anvil.1",
            "bonfie.lolbit.liveliness.anvil.2",
            "bonfie.lolbit.liveliness.anvil.3",
            "bonfie.lolbit.liveliness.anvil.4",
            "bonfie.lolbit.liveliness.anvil.5"
      },
      {
            "bonfie.tangle.liveliness.anvil.1",
            "bonfie.tangle.liveliness.anvil.2",
            "bonfie.tangle.liveliness.anvil.3",
            "bonfie.tangle.liveliness.anvil.4",
            "bonfie.tangle.liveliness.anvil.5"
      },
      {
            "bonfie.ankha.liveliness.anvil.1",
            "bonfie.ankha.liveliness.anvil.2",
            "bonfie.ankha.liveliness.anvil.3",
            "bonfie.ankha.liveliness.anvil.4",
            "bonfie.ankha.liveliness.anvil.5"
      },
      {
            "bonfie.vilma.liveliness.anvil.1",
            "bonfie.vilma.liveliness.anvil.2",
            "bonfie.vilma.liveliness.anvil.3",
            "bonfie.vilma.liveliness.anvil.4",
            "bonfie.vilma.liveliness.anvil.5"
      },
      {
            "bonfie.eliza.liveliness.anvil.1",
            "bonfie.eliza.liveliness.anvil.2",
            "bonfie.eliza.liveliness.anvil.3",
            "bonfie.eliza.liveliness.anvil.4",
            "bonfie.eliza.liveliness.anvil.5"
      },
      {
            "bonfie.enni.liveliness.anvil.1",
            "bonfie.enni.liveliness.anvil.2",
            "bonfie.enni.liveliness.anvil.3",
            "bonfie.enni.liveliness.anvil.4",
            "bonfie.enni.liveliness.anvil.5"
      },
      {
            "bonfie.fluttershy.liveliness.anvil.1",
            "bonfie.fluttershy.liveliness.anvil.2",
            "bonfie.fluttershy.liveliness.anvil.3",
            "bonfie.fluttershy.liveliness.anvil.4",
            "bonfie.fluttershy.liveliness.anvil.5"
      },
      {
            "bonfie.rorre.liveliness.anvil.1",
            "bonfie.rorre.liveliness.anvil.2",
            "bonfie.rorre.liveliness.anvil.3",
            "bonfie.rorre.liveliness.anvil.4",
            "bonfie.rorre.liveliness.anvil.5"
      },
      {
            "bonfie.tsira.liveliness.anvil.1",
            "bonfie.tsira.liveliness.anvil.2",
            "bonfie.tsira.liveliness.anvil.3",
            "bonfie.tsira.liveliness.anvil.4",
            "bonfie.tsira.liveliness.anvil.5"
      },
      {
            "bonfie.ari.liveliness.anvil.1",
            "bonfie.ari.liveliness.anvil.2",
            "bonfie.ari.liveliness.anvil.3",
            "bonfie.ari.liveliness.anvil.4",
            "bonfie.ari.liveliness.anvil.5"
      },
      {
            "bonfie.siera.liveliness.anvil.1",
            "bonfie.siera.liveliness.anvil.2",
            "bonfie.siera.liveliness.anvil.3",
            "bonfie.siera.liveliness.anvil.4",
            "bonfie.siera.liveliness.anvil.5"
      },
      {
            "bonfie.femmi.liveliness.anvil.1",
            "bonfie.femmi.liveliness.anvil.2",
            "bonfie.femmi.liveliness.anvil.3",
            "bonfie.femmi.liveliness.anvil.4",
            "bonfie.femmi.liveliness.anvil.5"
      },
      {
            "bonfie.makima.liveliness.anvil.1",
            "bonfie.makima.liveliness.anvil.2",
            "bonfie.makima.liveliness.anvil.3",
            "bonfie.makima.liveliness.anvil.4",
            "bonfie.makima.liveliness.anvil.5"
      },
      {"bonfie.mob.nyx.ambient.anvil"},
      {"bonfie.mob.skelliga.ambient.anvil"},
      {"bonfie.mob.kaboom.ambient.anvil"}
   };
   private static final String[][] RAID_START_LINES = new String[][]{
      {"bonfie.liveliness_reactions.241", "bonfie.liveliness_reactions.242", "bonfie.liveliness_reactions.243"},
      {"bonfie.liveliness_reactions.244", "bonfie.liveliness_reactions.245", "bonfie.liveliness_reactions.246"},
      {"bonfie.liveliness_reactions.247", "bonfie.liveliness_reactions.248", "bonfie.liveliness_reactions.249"},
      {"bonfie.liveliness_reactions.250", "bonfie.liveliness_reactions.251", "bonfie.liveliness_reactions.252"},
      {"bonfie.liveliness_reactions.587", "bonfie.liveliness_reactions.588", "bonfie.liveliness_reactions.589"},
      {"bonfie.elora.liveliness.raid_start.1", "bonfie.elora.liveliness.raid_start.2", "bonfie.elora.liveliness.raid_start.3"},
      {"bonfie.lucia.liveliness.raid_start.1", "bonfie.lucia.liveliness.raid_start.2", "bonfie.lucia.liveliness.raid_start.3"},
      {"bonfie.rubie.liveliness.raid_start.1", "bonfie.rubie.liveliness.raid_start.2", "bonfie.rubie.liveliness.raid_start.3"},
      {"bonfie.goldie.liveliness.raid_start.1", "bonfie.goldie.liveliness.raid_start.2", "bonfie.goldie.liveliness.raid_start.3"},
      {"bonfie.malo.liveliness.raid_start.1", "bonfie.malo.liveliness.raid_start.2", "bonfie.malo.liveliness.raid_start.3"},
      {"bonfie.renamon.liveliness.raid_start.1", "bonfie.renamon.liveliness.raid_start.2", "bonfie.renamon.liveliness.raid_start.3"},
      {"bonfie.roxy.liveliness.raid_start.1", "bonfie.roxy.liveliness.raid_start.2", "bonfie.roxy.liveliness.raid_start.3"},
      {"bonfie.miko.liveliness.raid_start.1", "bonfie.miko.liveliness.raid_start.2", "bonfie.miko.liveliness.raid_start.3"},
      {"bonfie.nile.liveliness.raid_start.1", "bonfie.nile.liveliness.raid_start.2", "bonfie.nile.liveliness.raid_start.3"},
      {"bonfie.sammy.liveliness.raid_start.1", "bonfie.sammy.liveliness.raid_start.2", "bonfie.sammy.liveliness.raid_start.3"},
      {"bonfie.poppi.liveliness.raid_start.1", "bonfie.poppi.liveliness.raid_start.2", "bonfie.poppi.liveliness.raid_start.3"},
      {"bonfie.celestia.liveliness.raid_start.1", "bonfie.celestia.liveliness.raid_start.2", "bonfie.celestia.liveliness.raid_start.3"},
      {"bonfie.ballora.liveliness.raid_start.1", "bonfie.ballora.liveliness.raid_start.2", "bonfie.ballora.liveliness.raid_start.3"},
      {"bonfie.ffreddy.liveliness.raid_start.1", "bonfie.ffreddy.liveliness.raid_start.2", "bonfie.ffreddy.liveliness.raid_start.3"},
      {"bonfie.ffoxy.liveliness.raid_start.1", "bonfie.ffoxy.liveliness.raid_start.2", "bonfie.ffoxy.liveliness.raid_start.3"},
      {"bonfie.lolbit.liveliness.raid_start.1", "bonfie.lolbit.liveliness.raid_start.2", "bonfie.lolbit.liveliness.raid_start.3"},
      {"bonfie.tangle.liveliness.raid_start.1", "bonfie.tangle.liveliness.raid_start.2", "bonfie.tangle.liveliness.raid_start.3"},
      {"bonfie.ankha.liveliness.raid_start.1", "bonfie.ankha.liveliness.raid_start.2", "bonfie.ankha.liveliness.raid_start.3"},
      {"bonfie.vilma.liveliness.raid_start.1", "bonfie.vilma.liveliness.raid_start.2", "bonfie.vilma.liveliness.raid_start.3"},
      {"bonfie.eliza.liveliness.raid_start.1", "bonfie.eliza.liveliness.raid_start.2", "bonfie.eliza.liveliness.raid_start.3"},
      {"bonfie.enni.liveliness.raid_start.1", "bonfie.enni.liveliness.raid_start.2", "bonfie.enni.liveliness.raid_start.3"},
      {"bonfie.fluttershy.liveliness.raid_start.1", "bonfie.fluttershy.liveliness.raid_start.2", "bonfie.fluttershy.liveliness.raid_start.3"},
      {"bonfie.rorre.liveliness.raid_start.1", "bonfie.rorre.liveliness.raid_start.2", "bonfie.rorre.liveliness.raid_start.3"},
      {"bonfie.tsira.liveliness.raid_start.1", "bonfie.tsira.liveliness.raid_start.2", "bonfie.tsira.liveliness.raid_start.3"},
      {"bonfie.ari.liveliness.raid_start.1", "bonfie.ari.liveliness.raid_start.2", "bonfie.ari.liveliness.raid_start.3"},
      {"bonfie.siera.liveliness.raid_start.1", "bonfie.siera.liveliness.raid_start.2", "bonfie.siera.liveliness.raid_start.3"},
      {"bonfie.femmi.liveliness.raid_start.1", "bonfie.femmi.liveliness.raid_start.2", "bonfie.femmi.liveliness.raid_start.3"},
      {"bonfie.makima.liveliness.raid_start.1", "bonfie.makima.liveliness.raid_start.2", "bonfie.makima.liveliness.raid_start.3"},
      {"bonfie.mob.nyx.ambient.raid_start"},
      {"bonfie.mob.skelliga.ambient.raid_start"},
      {"bonfie.mob.kaboom.ambient.raid_start"}
   };
   private static final int HOME_CD = 18000;
   private static final int CAT_BANNER = 17;
   private static final String[][] GIFT_PASSION_DISC_LINES = new String[][]{
      {"bonfie.liveliness.gift_disc.passion.1", "bonfie.liveliness.gift_disc.passion.2", "bonfie.liveliness.gift_disc.passion.3"}
   };
   private static final int TICK_INTERVAL = 20;
   private static final String[][][] GEAR_LINES = new String[][][]{
      {
            {"bonfie.liveliness_reactions.433", "bonfie.liveliness_reactions.434", "bonfie.liveliness_reactions.435"},
            {"bonfie.liveliness_reactions.436", "bonfie.liveliness_reactions.437", "bonfie.liveliness_reactions.438"},
            {"bonfie.liveliness_reactions.439", "bonfie.liveliness_reactions.440", "bonfie.liveliness_reactions.441"},
            {"bonfie.liveliness_reactions.442", "bonfie.liveliness_reactions.443", "bonfie.liveliness_reactions.444"},
            {"bonfie.liveliness_reactions.635", "bonfie.liveliness_reactions.636", "bonfie.liveliness_reactions.637"},
            {"bonfie.elora.liveliness.gear_tool.1", "bonfie.elora.liveliness.gear_tool.2", "bonfie.elora.liveliness.gear_tool.3"},
            {"bonfie.lucia.liveliness.gear_tool.1", "bonfie.lucia.liveliness.gear_tool.2", "bonfie.lucia.liveliness.gear_tool.3"},
            {"bonfie.rubie.liveliness.gear_tool.1", "bonfie.rubie.liveliness.gear_tool.2", "bonfie.rubie.liveliness.gear_tool.3"},
            {"bonfie.goldie.liveliness.gear_tool.1", "bonfie.goldie.liveliness.gear_tool.2", "bonfie.goldie.liveliness.gear_tool.3"},
            {"bonfie.malo.liveliness.gear_tool.1", "bonfie.malo.liveliness.gear_tool.2", "bonfie.malo.liveliness.gear_tool.3"},
            {"bonfie.renamon.liveliness.gear_tool.1", "bonfie.renamon.liveliness.gear_tool.2", "bonfie.renamon.liveliness.gear_tool.3"},
            {"bonfie.roxy.liveliness.gear_tool.1", "bonfie.roxy.liveliness.gear_tool.2", "bonfie.roxy.liveliness.gear_tool.3"},
            {"bonfie.miko.liveliness.gear_tool.1", "bonfie.miko.liveliness.gear_tool.2", "bonfie.miko.liveliness.gear_tool.3"},
            {"bonfie.nile.liveliness.gear_tool.1", "bonfie.nile.liveliness.gear_tool.2", "bonfie.nile.liveliness.gear_tool.3"},
            {"bonfie.sammy.liveliness.gear_tool.1", "bonfie.sammy.liveliness.gear_tool.2", "bonfie.sammy.liveliness.gear_tool.3"},
            {"bonfie.poppi.liveliness.gear_tool.1", "bonfie.poppi.liveliness.gear_tool.2", "bonfie.poppi.liveliness.gear_tool.3"},
            {"bonfie.celestia.liveliness.gear_tool.1", "bonfie.celestia.liveliness.gear_tool.2", "bonfie.celestia.liveliness.gear_tool.3"},
            {"bonfie.ballora.liveliness.gear_tool.1", "bonfie.ballora.liveliness.gear_tool.2", "bonfie.ballora.liveliness.gear_tool.3"},
            {"bonfie.ffreddy.liveliness.gear_tool.1", "bonfie.ffreddy.liveliness.gear_tool.2", "bonfie.ffreddy.liveliness.gear_tool.3"},
            {"bonfie.ffoxy.liveliness.gear_tool.1", "bonfie.ffoxy.liveliness.gear_tool.2", "bonfie.ffoxy.liveliness.gear_tool.3"},
            {"bonfie.lolbit.liveliness.gear_tool.1", "bonfie.lolbit.liveliness.gear_tool.2", "bonfie.lolbit.liveliness.gear_tool.3"},
            {"bonfie.tangle.liveliness.gear_tool.1", "bonfie.tangle.liveliness.gear_tool.2", "bonfie.tangle.liveliness.gear_tool.3"},
            {"bonfie.ankha.liveliness.gear_tool.1", "bonfie.ankha.liveliness.gear_tool.2", "bonfie.ankha.liveliness.gear_tool.3"},
            {"bonfie.vilma.liveliness.gear_tool.1", "bonfie.vilma.liveliness.gear_tool.2", "bonfie.vilma.liveliness.gear_tool.3"},
            {"bonfie.eliza.liveliness.gear_tool.1", "bonfie.eliza.liveliness.gear_tool.2", "bonfie.eliza.liveliness.gear_tool.3"},
            {"bonfie.enni.liveliness.gear_tool.1", "bonfie.enni.liveliness.gear_tool.2", "bonfie.enni.liveliness.gear_tool.3"},
            {"bonfie.fluttershy.liveliness.gear_tool.1", "bonfie.fluttershy.liveliness.gear_tool.2", "bonfie.fluttershy.liveliness.gear_tool.3"},
            {"bonfie.rorre.liveliness.gear_tool.1", "bonfie.rorre.liveliness.gear_tool.2", "bonfie.rorre.liveliness.gear_tool.3"},
            {"bonfie.tsira.liveliness.gear_tool.1", "bonfie.tsira.liveliness.gear_tool.2", "bonfie.tsira.liveliness.gear_tool.3"},
            {"bonfie.ari.liveliness.gear_tool.1", "bonfie.ari.liveliness.gear_tool.2", "bonfie.ari.liveliness.gear_tool.3"},
            {"bonfie.siera.liveliness.gear_tool.1", "bonfie.siera.liveliness.gear_tool.2", "bonfie.siera.liveliness.gear_tool.3"},
            {"bonfie.femmi.liveliness.gear_tool.1", "bonfie.femmi.liveliness.gear_tool.2", "bonfie.femmi.liveliness.gear_tool.3"},
            {"bonfie.makima.liveliness.gear_tool.1", "bonfie.makima.liveliness.gear_tool.2", "bonfie.makima.liveliness.gear_tool.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      },
      {
            {"bonfie.liveliness_reactions.445", "bonfie.liveliness_reactions.446", "bonfie.liveliness_reactions.447"},
            {"bonfie.liveliness_reactions.448", "bonfie.liveliness_reactions.449", "bonfie.liveliness_reactions.450"},
            {"bonfie.liveliness_reactions.451", "bonfie.liveliness_reactions.452", "bonfie.liveliness_reactions.453"},
            {"bonfie.liveliness_reactions.454", "bonfie.liveliness_reactions.455", "bonfie.liveliness_reactions.456"},
            {"bonfie.liveliness_reactions.638", "bonfie.liveliness_reactions.639", "bonfie.liveliness_reactions.640"},
            {"bonfie.elora.liveliness.gear_sword.1", "bonfie.elora.liveliness.gear_sword.2", "bonfie.elora.liveliness.gear_sword.3"},
            {"bonfie.lucia.liveliness.gear_sword.1", "bonfie.lucia.liveliness.gear_sword.2", "bonfie.lucia.liveliness.gear_sword.3"},
            {"bonfie.rubie.liveliness.gear_sword.1", "bonfie.rubie.liveliness.gear_sword.2", "bonfie.rubie.liveliness.gear_sword.3"},
            {"bonfie.goldie.liveliness.gear_sword.1", "bonfie.goldie.liveliness.gear_sword.2", "bonfie.goldie.liveliness.gear_sword.3"},
            {"bonfie.malo.liveliness.gear_sword.1", "bonfie.malo.liveliness.gear_sword.2", "bonfie.malo.liveliness.gear_sword.3"},
            {"bonfie.renamon.liveliness.gear_sword.1", "bonfie.renamon.liveliness.gear_sword.2", "bonfie.renamon.liveliness.gear_sword.3"},
            {"bonfie.roxy.liveliness.gear_sword.1", "bonfie.roxy.liveliness.gear_sword.2", "bonfie.roxy.liveliness.gear_sword.3"},
            {"bonfie.miko.liveliness.gear_sword.1", "bonfie.miko.liveliness.gear_sword.2", "bonfie.miko.liveliness.gear_sword.3"},
            {"bonfie.nile.liveliness.gear_sword.1", "bonfie.nile.liveliness.gear_sword.2", "bonfie.nile.liveliness.gear_sword.3"},
            {"bonfie.sammy.liveliness.gear_sword.1", "bonfie.sammy.liveliness.gear_sword.2", "bonfie.sammy.liveliness.gear_sword.3"},
            {"bonfie.poppi.liveliness.gear_sword.1", "bonfie.poppi.liveliness.gear_sword.2", "bonfie.poppi.liveliness.gear_sword.3"},
            {"bonfie.celestia.liveliness.gear_sword.1", "bonfie.celestia.liveliness.gear_sword.2", "bonfie.celestia.liveliness.gear_sword.3"},
            {"bonfie.ballora.liveliness.gear_sword.1", "bonfie.ballora.liveliness.gear_sword.2", "bonfie.ballora.liveliness.gear_sword.3"},
            {"bonfie.ffreddy.liveliness.gear_sword.1", "bonfie.ffreddy.liveliness.gear_sword.2", "bonfie.ffreddy.liveliness.gear_sword.3"},
            {"bonfie.ffoxy.liveliness.gear_sword.1", "bonfie.ffoxy.liveliness.gear_sword.2", "bonfie.ffoxy.liveliness.gear_sword.3"},
            {"bonfie.lolbit.liveliness.gear_sword.1", "bonfie.lolbit.liveliness.gear_sword.2", "bonfie.lolbit.liveliness.gear_sword.3"},
            {"bonfie.tangle.liveliness.gear_sword.1", "bonfie.tangle.liveliness.gear_sword.2", "bonfie.tangle.liveliness.gear_sword.3"},
            {"bonfie.ankha.liveliness.gear_sword.1", "bonfie.ankha.liveliness.gear_sword.2", "bonfie.ankha.liveliness.gear_sword.3"},
            {"bonfie.vilma.liveliness.gear_sword.1", "bonfie.vilma.liveliness.gear_sword.2", "bonfie.vilma.liveliness.gear_sword.3"},
            {"bonfie.eliza.liveliness.gear_sword.1", "bonfie.eliza.liveliness.gear_sword.2", "bonfie.eliza.liveliness.gear_sword.3"},
            {"bonfie.enni.liveliness.gear_sword.1", "bonfie.enni.liveliness.gear_sword.2", "bonfie.enni.liveliness.gear_sword.3"},
            {"bonfie.fluttershy.liveliness.gear_sword.1", "bonfie.fluttershy.liveliness.gear_sword.2", "bonfie.fluttershy.liveliness.gear_sword.3"},
            {"bonfie.rorre.liveliness.gear_sword.1", "bonfie.rorre.liveliness.gear_sword.2", "bonfie.rorre.liveliness.gear_sword.3"},
            {"bonfie.tsira.liveliness.gear_sword.1", "bonfie.tsira.liveliness.gear_sword.2", "bonfie.tsira.liveliness.gear_sword.3"},
            {"bonfie.ari.liveliness.gear_sword.1", "bonfie.ari.liveliness.gear_sword.2", "bonfie.ari.liveliness.gear_sword.3"},
            {"bonfie.siera.liveliness.gear_sword.1", "bonfie.siera.liveliness.gear_sword.2", "bonfie.siera.liveliness.gear_sword.3"},
            {"bonfie.femmi.liveliness.gear_sword.1", "bonfie.femmi.liveliness.gear_sword.2", "bonfie.femmi.liveliness.gear_sword.3"},
            {"bonfie.makima.liveliness.gear_sword.1", "bonfie.makima.liveliness.gear_sword.2", "bonfie.makima.liveliness.gear_sword.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      },
      {
            {"bonfie.liveliness_reactions.457", "bonfie.liveliness_reactions.458", "bonfie.liveliness_reactions.459"},
            {"bonfie.liveliness_reactions.460", "bonfie.liveliness_reactions.461", "bonfie.liveliness_reactions.462"},
            {"bonfie.liveliness_reactions.463", "bonfie.liveliness_reactions.464", "bonfie.liveliness_reactions.465"},
            {"bonfie.liveliness_reactions.466", "bonfie.liveliness_reactions.467", "bonfie.liveliness_reactions.468"},
            {"bonfie.liveliness_reactions.641", "bonfie.liveliness_reactions.642", "bonfie.liveliness_reactions.643"},
            {"bonfie.elora.liveliness.gear_trident.1", "bonfie.elora.liveliness.gear_trident.2", "bonfie.elora.liveliness.gear_trident.3"},
            {"bonfie.lucia.liveliness.gear_trident.1", "bonfie.lucia.liveliness.gear_trident.2", "bonfie.lucia.liveliness.gear_trident.3"},
            {"bonfie.rubie.liveliness.gear_trident.1", "bonfie.rubie.liveliness.gear_trident.2", "bonfie.rubie.liveliness.gear_trident.3"},
            {"bonfie.goldie.liveliness.gear_trident.1", "bonfie.goldie.liveliness.gear_trident.2", "bonfie.goldie.liveliness.gear_trident.3"},
            {"bonfie.malo.liveliness.gear_trident.1", "bonfie.malo.liveliness.gear_trident.2", "bonfie.malo.liveliness.gear_trident.3"},
            {"bonfie.renamon.liveliness.gear_trident.1", "bonfie.renamon.liveliness.gear_trident.2", "bonfie.renamon.liveliness.gear_trident.3"},
            {"bonfie.roxy.liveliness.gear_trident.1", "bonfie.roxy.liveliness.gear_trident.2", "bonfie.roxy.liveliness.gear_trident.3"},
            {"bonfie.miko.liveliness.gear_trident.1", "bonfie.miko.liveliness.gear_trident.2", "bonfie.miko.liveliness.gear_trident.3"},
            {"bonfie.nile.liveliness.gear_trident.1", "bonfie.nile.liveliness.gear_trident.2", "bonfie.nile.liveliness.gear_trident.3"},
            {"bonfie.sammy.liveliness.gear_trident.1", "bonfie.sammy.liveliness.gear_trident.2", "bonfie.sammy.liveliness.gear_trident.3"},
            {"bonfie.poppi.liveliness.gear_trident.1", "bonfie.poppi.liveliness.gear_trident.2", "bonfie.poppi.liveliness.gear_trident.3"},
            {"bonfie.celestia.liveliness.gear_trident.1", "bonfie.celestia.liveliness.gear_trident.2", "bonfie.celestia.liveliness.gear_trident.3"},
            {"bonfie.ballora.liveliness.gear_trident.1", "bonfie.ballora.liveliness.gear_trident.2", "bonfie.ballora.liveliness.gear_trident.3"},
            {"bonfie.ffreddy.liveliness.gear_trident.1", "bonfie.ffreddy.liveliness.gear_trident.2", "bonfie.ffreddy.liveliness.gear_trident.3"},
            {"bonfie.ffoxy.liveliness.gear_trident.1", "bonfie.ffoxy.liveliness.gear_trident.2", "bonfie.ffoxy.liveliness.gear_trident.3"},
            {"bonfie.lolbit.liveliness.gear_trident.1", "bonfie.lolbit.liveliness.gear_trident.2", "bonfie.lolbit.liveliness.gear_trident.3"},
            {"bonfie.tangle.liveliness.gear_trident.1", "bonfie.tangle.liveliness.gear_trident.2", "bonfie.tangle.liveliness.gear_trident.3"},
            {"bonfie.ankha.liveliness.gear_trident.1", "bonfie.ankha.liveliness.gear_trident.2", "bonfie.ankha.liveliness.gear_trident.3"},
            {"bonfie.vilma.liveliness.gear_trident.1", "bonfie.vilma.liveliness.gear_trident.2", "bonfie.vilma.liveliness.gear_trident.3"},
            {"bonfie.eliza.liveliness.gear_trident.1", "bonfie.eliza.liveliness.gear_trident.2", "bonfie.eliza.liveliness.gear_trident.3"},
            {"bonfie.enni.liveliness.gear_trident.1", "bonfie.enni.liveliness.gear_trident.2", "bonfie.enni.liveliness.gear_trident.3"},
            {"bonfie.fluttershy.liveliness.gear_trident.1", "bonfie.fluttershy.liveliness.gear_trident.2", "bonfie.fluttershy.liveliness.gear_trident.3"},
            {"bonfie.rorre.liveliness.gear_trident.1", "bonfie.rorre.liveliness.gear_trident.2", "bonfie.rorre.liveliness.gear_trident.3"},
            {"bonfie.tsira.liveliness.gear_trident.1", "bonfie.tsira.liveliness.gear_trident.2", "bonfie.tsira.liveliness.gear_trident.3"},
            {"bonfie.ari.liveliness.gear_trident.1", "bonfie.ari.liveliness.gear_trident.2", "bonfie.ari.liveliness.gear_trident.3"},
            {"bonfie.siera.liveliness.gear_trident.1", "bonfie.siera.liveliness.gear_trident.2", "bonfie.siera.liveliness.gear_trident.3"},
            {"bonfie.femmi.liveliness.gear_trident.1", "bonfie.femmi.liveliness.gear_trident.2", "bonfie.femmi.liveliness.gear_trident.3"},
            {"bonfie.makima.liveliness.gear_trident.1", "bonfie.makima.liveliness.gear_trident.2", "bonfie.makima.liveliness.gear_trident.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      },
      {
            {"bonfie.liveliness_reactions.469", "bonfie.liveliness_reactions.470", "bonfie.liveliness_reactions.471"},
            {"bonfie.liveliness_reactions.472", "bonfie.liveliness_reactions.473", "bonfie.liveliness_reactions.474"},
            {"bonfie.liveliness_reactions.475", "bonfie.liveliness_reactions.476", "bonfie.liveliness_reactions.477"},
            {"bonfie.liveliness_reactions.478", "bonfie.liveliness_reactions.479", "bonfie.liveliness_reactions.480"},
            {"bonfie.liveliness_reactions.644", "bonfie.liveliness_reactions.645", "bonfie.liveliness_reactions.646"},
            {"bonfie.elora.liveliness.gear_bow.1", "bonfie.elora.liveliness.gear_bow.2", "bonfie.elora.liveliness.gear_bow.3"},
            {"bonfie.lucia.liveliness.gear_bow.1", "bonfie.lucia.liveliness.gear_bow.2", "bonfie.lucia.liveliness.gear_bow.3"},
            {"bonfie.rubie.liveliness.gear_bow.1", "bonfie.rubie.liveliness.gear_bow.2", "bonfie.rubie.liveliness.gear_bow.3"},
            {"bonfie.goldie.liveliness.gear_bow.1", "bonfie.goldie.liveliness.gear_bow.2", "bonfie.goldie.liveliness.gear_bow.3"},
            {"bonfie.malo.liveliness.gear_bow.1", "bonfie.malo.liveliness.gear_bow.2", "bonfie.malo.liveliness.gear_bow.3"},
            {"bonfie.renamon.liveliness.gear_bow.1", "bonfie.renamon.liveliness.gear_bow.2", "bonfie.renamon.liveliness.gear_bow.3"},
            {"bonfie.roxy.liveliness.gear_bow.1", "bonfie.roxy.liveliness.gear_bow.2", "bonfie.roxy.liveliness.gear_bow.3"},
            {"bonfie.miko.liveliness.gear_bow.1", "bonfie.miko.liveliness.gear_bow.2", "bonfie.miko.liveliness.gear_bow.3"},
            {"bonfie.nile.liveliness.gear_bow.1", "bonfie.nile.liveliness.gear_bow.2", "bonfie.nile.liveliness.gear_bow.3"},
            {"bonfie.sammy.liveliness.gear_bow.1", "bonfie.sammy.liveliness.gear_bow.2", "bonfie.sammy.liveliness.gear_bow.3"},
            {"bonfie.poppi.liveliness.gear_bow.1", "bonfie.poppi.liveliness.gear_bow.2", "bonfie.poppi.liveliness.gear_bow.3"},
            {"bonfie.celestia.liveliness.gear_bow.1", "bonfie.celestia.liveliness.gear_bow.2", "bonfie.celestia.liveliness.gear_bow.3"},
            {"bonfie.ballora.liveliness.gear_bow.1", "bonfie.ballora.liveliness.gear_bow.2", "bonfie.ballora.liveliness.gear_bow.3"},
            {"bonfie.ffreddy.liveliness.gear_bow.1", "bonfie.ffreddy.liveliness.gear_bow.2", "bonfie.ffreddy.liveliness.gear_bow.3"},
            {"bonfie.ffoxy.liveliness.gear_bow.1", "bonfie.ffoxy.liveliness.gear_bow.2", "bonfie.ffoxy.liveliness.gear_bow.3"},
            {"bonfie.lolbit.liveliness.gear_bow.1", "bonfie.lolbit.liveliness.gear_bow.2", "bonfie.lolbit.liveliness.gear_bow.3"},
            {"bonfie.tangle.liveliness.gear_bow.1", "bonfie.tangle.liveliness.gear_bow.2", "bonfie.tangle.liveliness.gear_bow.3"},
            {"bonfie.ankha.liveliness.gear_bow.1", "bonfie.ankha.liveliness.gear_bow.2", "bonfie.ankha.liveliness.gear_bow.3"},
            {"bonfie.vilma.liveliness.gear_bow.1", "bonfie.vilma.liveliness.gear_bow.2", "bonfie.vilma.liveliness.gear_bow.3"},
            {"bonfie.eliza.liveliness.gear_bow.1", "bonfie.eliza.liveliness.gear_bow.2", "bonfie.eliza.liveliness.gear_bow.3"},
            {"bonfie.enni.liveliness.gear_bow.1", "bonfie.enni.liveliness.gear_bow.2", "bonfie.enni.liveliness.gear_bow.3"},
            {"bonfie.fluttershy.liveliness.gear_bow.1", "bonfie.fluttershy.liveliness.gear_bow.2", "bonfie.fluttershy.liveliness.gear_bow.3"},
            {"bonfie.rorre.liveliness.gear_bow.1", "bonfie.rorre.liveliness.gear_bow.2", "bonfie.rorre.liveliness.gear_bow.3"},
            {"bonfie.tsira.liveliness.gear_bow.1", "bonfie.tsira.liveliness.gear_bow.2", "bonfie.tsira.liveliness.gear_bow.3"},
            {"bonfie.ari.liveliness.gear_bow.1", "bonfie.ari.liveliness.gear_bow.2", "bonfie.ari.liveliness.gear_bow.3"},
            {"bonfie.siera.liveliness.gear_bow.1", "bonfie.siera.liveliness.gear_bow.2", "bonfie.siera.liveliness.gear_bow.3"},
            {"bonfie.femmi.liveliness.gear_bow.1", "bonfie.femmi.liveliness.gear_bow.2", "bonfie.femmi.liveliness.gear_bow.3"},
            {"bonfie.makima.liveliness.gear_bow.1", "bonfie.makima.liveliness.gear_bow.2", "bonfie.makima.liveliness.gear_bow.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      },
      {
            {"bonfie.liveliness_reactions.481", "bonfie.liveliness_reactions.482", "bonfie.liveliness_reactions.483"},
            {"bonfie.liveliness_reactions.484", "bonfie.liveliness_reactions.485", "bonfie.liveliness_reactions.486"},
            {"bonfie.liveliness_reactions.487", "bonfie.liveliness_reactions.488", "bonfie.liveliness_reactions.489"},
            {"bonfie.liveliness_reactions.490", "bonfie.liveliness_reactions.491", "bonfie.liveliness_reactions.492"},
            {"bonfie.liveliness_reactions.647", "bonfie.liveliness_reactions.648", "bonfie.liveliness_reactions.649"},
            {"bonfie.elora.liveliness.gear_crossbow.1", "bonfie.elora.liveliness.gear_crossbow.2", "bonfie.elora.liveliness.gear_crossbow.3"},
            {"bonfie.lucia.liveliness.gear_crossbow.1", "bonfie.lucia.liveliness.gear_crossbow.2", "bonfie.lucia.liveliness.gear_crossbow.3"},
            {"bonfie.rubie.liveliness.gear_crossbow.1", "bonfie.rubie.liveliness.gear_crossbow.2", "bonfie.rubie.liveliness.gear_crossbow.3"},
            {"bonfie.goldie.liveliness.gear_crossbow.1", "bonfie.goldie.liveliness.gear_crossbow.2", "bonfie.goldie.liveliness.gear_crossbow.3"},
            {"bonfie.malo.liveliness.gear_crossbow.1", "bonfie.malo.liveliness.gear_crossbow.2", "bonfie.malo.liveliness.gear_crossbow.3"},
            {"bonfie.renamon.liveliness.gear_crossbow.1", "bonfie.renamon.liveliness.gear_crossbow.2", "bonfie.renamon.liveliness.gear_crossbow.3"},
            {"bonfie.roxy.liveliness.gear_crossbow.1", "bonfie.roxy.liveliness.gear_crossbow.2", "bonfie.roxy.liveliness.gear_crossbow.3"},
            {"bonfie.miko.liveliness.gear_crossbow.1", "bonfie.miko.liveliness.gear_crossbow.2", "bonfie.miko.liveliness.gear_crossbow.3"},
            {"bonfie.nile.liveliness.gear_crossbow.1", "bonfie.nile.liveliness.gear_crossbow.2", "bonfie.nile.liveliness.gear_crossbow.3"},
            {"bonfie.sammy.liveliness.gear_crossbow.1", "bonfie.sammy.liveliness.gear_crossbow.2", "bonfie.sammy.liveliness.gear_crossbow.3"},
            {"bonfie.poppi.liveliness.gear_crossbow.1", "bonfie.poppi.liveliness.gear_crossbow.2", "bonfie.poppi.liveliness.gear_crossbow.3"},
            {"bonfie.celestia.liveliness.gear_crossbow.1", "bonfie.celestia.liveliness.gear_crossbow.2", "bonfie.celestia.liveliness.gear_crossbow.3"},
            {"bonfie.ballora.liveliness.gear_crossbow.1", "bonfie.ballora.liveliness.gear_crossbow.2", "bonfie.ballora.liveliness.gear_crossbow.3"},
            {"bonfie.ffreddy.liveliness.gear_crossbow.1", "bonfie.ffreddy.liveliness.gear_crossbow.2", "bonfie.ffreddy.liveliness.gear_crossbow.3"},
            {"bonfie.ffoxy.liveliness.gear_crossbow.1", "bonfie.ffoxy.liveliness.gear_crossbow.2", "bonfie.ffoxy.liveliness.gear_crossbow.3"},
            {"bonfie.lolbit.liveliness.gear_crossbow.1", "bonfie.lolbit.liveliness.gear_crossbow.2", "bonfie.lolbit.liveliness.gear_crossbow.3"},
            {"bonfie.tangle.liveliness.gear_crossbow.1", "bonfie.tangle.liveliness.gear_crossbow.2", "bonfie.tangle.liveliness.gear_crossbow.3"},
            {"bonfie.ankha.liveliness.gear_crossbow.1", "bonfie.ankha.liveliness.gear_crossbow.2", "bonfie.ankha.liveliness.gear_crossbow.3"},
            {"bonfie.vilma.liveliness.gear_crossbow.1", "bonfie.vilma.liveliness.gear_crossbow.2", "bonfie.vilma.liveliness.gear_crossbow.3"},
            {"bonfie.eliza.liveliness.gear_crossbow.1", "bonfie.eliza.liveliness.gear_crossbow.2", "bonfie.eliza.liveliness.gear_crossbow.3"},
            {"bonfie.enni.liveliness.gear_crossbow.1", "bonfie.enni.liveliness.gear_crossbow.2", "bonfie.enni.liveliness.gear_crossbow.3"},
            {"bonfie.fluttershy.liveliness.gear_crossbow.1", "bonfie.fluttershy.liveliness.gear_crossbow.2", "bonfie.fluttershy.liveliness.gear_crossbow.3"},
            {"bonfie.rorre.liveliness.gear_crossbow.1", "bonfie.rorre.liveliness.gear_crossbow.2", "bonfie.rorre.liveliness.gear_crossbow.3"},
            {"bonfie.tsira.liveliness.gear_crossbow.1", "bonfie.tsira.liveliness.gear_crossbow.2", "bonfie.tsira.liveliness.gear_crossbow.3"},
            {"bonfie.ari.liveliness.gear_crossbow.1", "bonfie.ari.liveliness.gear_crossbow.2", "bonfie.ari.liveliness.gear_crossbow.3"},
            {"bonfie.siera.liveliness.gear_crossbow.1", "bonfie.siera.liveliness.gear_crossbow.2", "bonfie.siera.liveliness.gear_crossbow.3"},
            {"bonfie.femmi.liveliness.gear_crossbow.1", "bonfie.femmi.liveliness.gear_crossbow.2", "bonfie.femmi.liveliness.gear_crossbow.3"},
            {"bonfie.makima.liveliness.gear_crossbow.1", "bonfie.makima.liveliness.gear_crossbow.2", "bonfie.makima.liveliness.gear_crossbow.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      },
      {
            {"bonfie.liveliness_reactions.493", "bonfie.liveliness_reactions.494", "bonfie.liveliness_reactions.495"},
            {"bonfie.liveliness_reactions.496", "bonfie.liveliness_reactions.497", "bonfie.liveliness_reactions.498"},
            {"bonfie.liveliness_reactions.499", "bonfie.liveliness_reactions.500", "bonfie.liveliness_reactions.501"},
            {"bonfie.liveliness_reactions.502", "bonfie.liveliness_reactions.503", "bonfie.liveliness_reactions.504"},
            {"bonfie.liveliness_reactions.650", "bonfie.liveliness_reactions.651", "bonfie.liveliness_reactions.652"},
            {"bonfie.elora.liveliness.gear_enchanted.1", "bonfie.elora.liveliness.gear_enchanted.2", "bonfie.elora.liveliness.gear_enchanted.3"},
            {"bonfie.lucia.liveliness.gear_enchanted.1", "bonfie.lucia.liveliness.gear_enchanted.2", "bonfie.lucia.liveliness.gear_enchanted.3"},
            {"bonfie.rubie.liveliness.gear_enchanted.1", "bonfie.rubie.liveliness.gear_enchanted.2", "bonfie.rubie.liveliness.gear_enchanted.3"},
            {"bonfie.goldie.liveliness.gear_enchanted.1", "bonfie.goldie.liveliness.gear_enchanted.2", "bonfie.goldie.liveliness.gear_enchanted.3"},
            {"bonfie.malo.liveliness.gear_enchanted.1", "bonfie.malo.liveliness.gear_enchanted.2", "bonfie.malo.liveliness.gear_enchanted.3"},
            {"bonfie.renamon.liveliness.gear_enchanted.1", "bonfie.renamon.liveliness.gear_enchanted.2", "bonfie.renamon.liveliness.gear_enchanted.3"},
            {"bonfie.roxy.liveliness.gear_enchanted.1", "bonfie.roxy.liveliness.gear_enchanted.2", "bonfie.roxy.liveliness.gear_enchanted.3"},
            {"bonfie.miko.liveliness.gear_enchanted.1", "bonfie.miko.liveliness.gear_enchanted.2", "bonfie.miko.liveliness.gear_enchanted.3"},
            {"bonfie.nile.liveliness.gear_enchanted.1", "bonfie.nile.liveliness.gear_enchanted.2", "bonfie.nile.liveliness.gear_enchanted.3"},
            {"bonfie.sammy.liveliness.gear_enchanted.1", "bonfie.sammy.liveliness.gear_enchanted.2", "bonfie.sammy.liveliness.gear_enchanted.3"},
            {"bonfie.poppi.liveliness.gear_enchanted.1", "bonfie.poppi.liveliness.gear_enchanted.2", "bonfie.poppi.liveliness.gear_enchanted.3"},
            {"bonfie.celestia.liveliness.gear_enchanted.1", "bonfie.celestia.liveliness.gear_enchanted.2", "bonfie.celestia.liveliness.gear_enchanted.3"},
            {"bonfie.ballora.liveliness.gear_enchanted.1", "bonfie.ballora.liveliness.gear_enchanted.2", "bonfie.ballora.liveliness.gear_enchanted.3"},
            {"bonfie.ffreddy.liveliness.gear_enchanted.1", "bonfie.ffreddy.liveliness.gear_enchanted.2", "bonfie.ffreddy.liveliness.gear_enchanted.3"},
            {"bonfie.ffoxy.liveliness.gear_enchanted.1", "bonfie.ffoxy.liveliness.gear_enchanted.2", "bonfie.ffoxy.liveliness.gear_enchanted.3"},
            {"bonfie.lolbit.liveliness.gear_enchanted.1", "bonfie.lolbit.liveliness.gear_enchanted.2", "bonfie.lolbit.liveliness.gear_enchanted.3"},
            {"bonfie.tangle.liveliness.gear_enchanted.1", "bonfie.tangle.liveliness.gear_enchanted.2", "bonfie.tangle.liveliness.gear_enchanted.3"},
            {"bonfie.ankha.liveliness.gear_enchanted.1", "bonfie.ankha.liveliness.gear_enchanted.2", "bonfie.ankha.liveliness.gear_enchanted.3"},
            {"bonfie.vilma.liveliness.gear_enchanted.1", "bonfie.vilma.liveliness.gear_enchanted.2", "bonfie.vilma.liveliness.gear_enchanted.3"},
            {"bonfie.eliza.liveliness.gear_enchanted.1", "bonfie.eliza.liveliness.gear_enchanted.2", "bonfie.eliza.liveliness.gear_enchanted.3"},
            {"bonfie.enni.liveliness.gear_enchanted.1", "bonfie.enni.liveliness.gear_enchanted.2", "bonfie.enni.liveliness.gear_enchanted.3"},
            {"bonfie.fluttershy.liveliness.gear_enchanted.1", "bonfie.fluttershy.liveliness.gear_enchanted.2", "bonfie.fluttershy.liveliness.gear_enchanted.3"},
            {"bonfie.rorre.liveliness.gear_enchanted.1", "bonfie.rorre.liveliness.gear_enchanted.2", "bonfie.rorre.liveliness.gear_enchanted.3"},
            {"bonfie.tsira.liveliness.gear_enchanted.1", "bonfie.tsira.liveliness.gear_enchanted.2", "bonfie.tsira.liveliness.gear_enchanted.3"},
            {"bonfie.ari.liveliness.gear_enchanted.1", "bonfie.ari.liveliness.gear_enchanted.2", "bonfie.ari.liveliness.gear_enchanted.3"},
            {"bonfie.siera.liveliness.gear_enchanted.1", "bonfie.siera.liveliness.gear_enchanted.2", "bonfie.siera.liveliness.gear_enchanted.3"},
            {"bonfie.femmi.liveliness.gear_enchanted.1", "bonfie.femmi.liveliness.gear_enchanted.2", "bonfie.femmi.liveliness.gear_enchanted.3"},
            {"bonfie.makima.liveliness.gear_enchanted.1", "bonfie.makima.liveliness.gear_enchanted.2", "bonfie.makima.liveliness.gear_enchanted.3"},
            {"bonfie.mob.nyx.ambient.gear"},
            {"bonfie.mob.skelliga.ambient.gear"},
            {"bonfie.mob.kaboom.ambient.gear"}
      }
   };
   private static final String[][] CAMPFIRE_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.85",
            "bonfie.liveliness_reactions.86",
            "bonfie.liveliness_reactions.87",
            "bonfie.liveliness_reactions.88",
            "bonfie.liveliness_reactions.89"
      },
      {
            "bonfie.liveliness_reactions.90",
            "bonfie.liveliness_reactions.91",
            "bonfie.liveliness_reactions.92",
            "bonfie.liveliness_reactions.93",
            "bonfie.liveliness_reactions.94"
      },
      {
            "bonfie.liveliness_reactions.95",
            "bonfie.liveliness_reactions.96",
            "bonfie.liveliness_reactions.97",
            "bonfie.liveliness_reactions.98",
            "bonfie.liveliness_reactions.99"
      },
      {
            "bonfie.liveliness_reactions.100",
            "bonfie.liveliness_reactions.101",
            "bonfie.liveliness_reactions.102",
            "bonfie.liveliness_reactions.103",
            "bonfie.liveliness_reactions.104"
      },
      {
            "bonfie.liveliness_reactions.526",
            "bonfie.liveliness_reactions.527",
            "bonfie.liveliness_reactions.528",
            "bonfie.liveliness_reactions.529",
            "bonfie.liveliness_reactions.530"
      },
      {
            "bonfie.elora.liveliness.campfire.1",
            "bonfie.elora.liveliness.campfire.2",
            "bonfie.elora.liveliness.campfire.3",
            "bonfie.elora.liveliness.campfire.4",
            "bonfie.elora.liveliness.campfire.5"
      },
      {
            "bonfie.lucia.liveliness.campfire.1",
            "bonfie.lucia.liveliness.campfire.2",
            "bonfie.lucia.liveliness.campfire.3",
            "bonfie.lucia.liveliness.campfire.4",
            "bonfie.lucia.liveliness.campfire.5"
      },
      {
            "bonfie.rubie.liveliness.campfire.1",
            "bonfie.rubie.liveliness.campfire.2",
            "bonfie.rubie.liveliness.campfire.3",
            "bonfie.rubie.liveliness.campfire.4",
            "bonfie.rubie.liveliness.campfire.5"
      },
      {
            "bonfie.goldie.liveliness.campfire.1",
            "bonfie.goldie.liveliness.campfire.2",
            "bonfie.goldie.liveliness.campfire.3",
            "bonfie.goldie.liveliness.campfire.4",
            "bonfie.goldie.liveliness.campfire.5"
      },
      {
            "bonfie.malo.liveliness.campfire.1",
            "bonfie.malo.liveliness.campfire.2",
            "bonfie.malo.liveliness.campfire.3",
            "bonfie.malo.liveliness.campfire.4",
            "bonfie.malo.liveliness.campfire.5"
      },
      {
            "bonfie.renamon.liveliness.campfire.1",
            "bonfie.renamon.liveliness.campfire.2",
            "bonfie.renamon.liveliness.campfire.3",
            "bonfie.renamon.liveliness.campfire.4",
            "bonfie.renamon.liveliness.campfire.5"
      },
      {
            "bonfie.roxy.liveliness.campfire.1",
            "bonfie.roxy.liveliness.campfire.2",
            "bonfie.roxy.liveliness.campfire.3",
            "bonfie.roxy.liveliness.campfire.4",
            "bonfie.roxy.liveliness.campfire.5"
      },
      {
            "bonfie.miko.liveliness.campfire.1",
            "bonfie.miko.liveliness.campfire.2",
            "bonfie.miko.liveliness.campfire.3",
            "bonfie.miko.liveliness.campfire.4",
            "bonfie.miko.liveliness.campfire.5"
      },
      {
            "bonfie.nile.liveliness.campfire.1",
            "bonfie.nile.liveliness.campfire.2",
            "bonfie.nile.liveliness.campfire.3",
            "bonfie.nile.liveliness.campfire.4",
            "bonfie.nile.liveliness.campfire.5"
      },
      {
            "bonfie.sammy.liveliness.campfire.1",
            "bonfie.sammy.liveliness.campfire.2",
            "bonfie.sammy.liveliness.campfire.3",
            "bonfie.sammy.liveliness.campfire.4",
            "bonfie.sammy.liveliness.campfire.5"
      },
      {
            "bonfie.poppi.liveliness.campfire.1",
            "bonfie.poppi.liveliness.campfire.2",
            "bonfie.poppi.liveliness.campfire.3",
            "bonfie.poppi.liveliness.campfire.4",
            "bonfie.poppi.liveliness.campfire.5"
      },
      {
            "bonfie.celestia.liveliness.campfire.1",
            "bonfie.celestia.liveliness.campfire.2",
            "bonfie.celestia.liveliness.campfire.3",
            "bonfie.celestia.liveliness.campfire.4",
            "bonfie.celestia.liveliness.campfire.5"
      },
      {
            "bonfie.ballora.liveliness.campfire.1",
            "bonfie.ballora.liveliness.campfire.2",
            "bonfie.ballora.liveliness.campfire.3",
            "bonfie.ballora.liveliness.campfire.4",
            "bonfie.ballora.liveliness.campfire.5"
      },
      {
            "bonfie.ffreddy.liveliness.campfire.1",
            "bonfie.ffreddy.liveliness.campfire.2",
            "bonfie.ffreddy.liveliness.campfire.3",
            "bonfie.ffreddy.liveliness.campfire.4",
            "bonfie.ffreddy.liveliness.campfire.5"
      },
      {
            "bonfie.ffoxy.liveliness.campfire.1",
            "bonfie.ffoxy.liveliness.campfire.2",
            "bonfie.ffoxy.liveliness.campfire.3",
            "bonfie.ffoxy.liveliness.campfire.4",
            "bonfie.ffoxy.liveliness.campfire.5"
      },
      {
            "bonfie.lolbit.liveliness.campfire.1",
            "bonfie.lolbit.liveliness.campfire.2",
            "bonfie.lolbit.liveliness.campfire.3",
            "bonfie.lolbit.liveliness.campfire.4",
            "bonfie.lolbit.liveliness.campfire.5"
      },
      {
            "bonfie.tangle.liveliness.campfire.1",
            "bonfie.tangle.liveliness.campfire.2",
            "bonfie.tangle.liveliness.campfire.3",
            "bonfie.tangle.liveliness.campfire.4",
            "bonfie.tangle.liveliness.campfire.5"
      },
      {
            "bonfie.ankha.liveliness.campfire.1",
            "bonfie.ankha.liveliness.campfire.2",
            "bonfie.ankha.liveliness.campfire.3",
            "bonfie.ankha.liveliness.campfire.4",
            "bonfie.ankha.liveliness.campfire.5"
      },
      {
            "bonfie.vilma.liveliness.campfire.1",
            "bonfie.vilma.liveliness.campfire.2",
            "bonfie.vilma.liveliness.campfire.3",
            "bonfie.vilma.liveliness.campfire.4",
            "bonfie.vilma.liveliness.campfire.5"
      },
      {
            "bonfie.eliza.liveliness.campfire.1",
            "bonfie.eliza.liveliness.campfire.2",
            "bonfie.eliza.liveliness.campfire.3",
            "bonfie.eliza.liveliness.campfire.4",
            "bonfie.eliza.liveliness.campfire.5"
      },
      {
            "bonfie.enni.liveliness.campfire.1",
            "bonfie.enni.liveliness.campfire.2",
            "bonfie.enni.liveliness.campfire.3",
            "bonfie.enni.liveliness.campfire.4",
            "bonfie.enni.liveliness.campfire.5"
      },
      {
            "bonfie.fluttershy.liveliness.campfire.1",
            "bonfie.fluttershy.liveliness.campfire.2",
            "bonfie.fluttershy.liveliness.campfire.3",
            "bonfie.fluttershy.liveliness.campfire.4",
            "bonfie.fluttershy.liveliness.campfire.5"
      },
      {
            "bonfie.rorre.liveliness.campfire.1",
            "bonfie.rorre.liveliness.campfire.2",
            "bonfie.rorre.liveliness.campfire.3",
            "bonfie.rorre.liveliness.campfire.4",
            "bonfie.rorre.liveliness.campfire.5"
      },
      {
            "bonfie.tsira.liveliness.campfire.1",
            "bonfie.tsira.liveliness.campfire.2",
            "bonfie.tsira.liveliness.campfire.3",
            "bonfie.tsira.liveliness.campfire.4",
            "bonfie.tsira.liveliness.campfire.5"
      },
      {
            "bonfie.ari.liveliness.campfire.1",
            "bonfie.ari.liveliness.campfire.2",
            "bonfie.ari.liveliness.campfire.3",
            "bonfie.ari.liveliness.campfire.4",
            "bonfie.ari.liveliness.campfire.5"
      },
      {
            "bonfie.siera.liveliness.campfire.1",
            "bonfie.siera.liveliness.campfire.2",
            "bonfie.siera.liveliness.campfire.3",
            "bonfie.siera.liveliness.campfire.4",
            "bonfie.siera.liveliness.campfire.5"
      },
      {
            "bonfie.femmi.liveliness.campfire.1",
            "bonfie.femmi.liveliness.campfire.2",
            "bonfie.femmi.liveliness.campfire.3",
            "bonfie.femmi.liveliness.campfire.4",
            "bonfie.femmi.liveliness.campfire.5"
      },
      {
            "bonfie.makima.liveliness.campfire.1",
            "bonfie.makima.liveliness.campfire.2",
            "bonfie.makima.liveliness.campfire.3",
            "bonfie.makima.liveliness.campfire.4",
            "bonfie.makima.liveliness.campfire.5"
      },
      {"bonfie.mob.nyx.ambient.campfire"},
      {"bonfie.mob.skelliga.ambient.campfire"},
      {"bonfie.mob.kaboom.ambient.campfire"}
   };
   private static final int CAT_DIMENSION = 16;
   private static final String[][] GIFT_SOULMATE_DISC_LINES = new String[][]{
      {"bonfie.liveliness.gift_disc.soulmate.1", "bonfie.liveliness.gift_disc.soulmate.2", "bonfie.liveliness.gift_disc.soulmate.3"}
   };
   private static final String[][] CRAFTING_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.45",
            "bonfie.liveliness_reactions.46",
            "bonfie.liveliness_reactions.47",
            "bonfie.liveliness_reactions.48",
            "bonfie.liveliness_reactions.49"
      },
      {
            "bonfie.liveliness_reactions.50",
            "bonfie.liveliness_reactions.51",
            "bonfie.liveliness_reactions.52",
            "bonfie.liveliness_reactions.53",
            "bonfie.liveliness_reactions.54"
      },
      {
            "bonfie.liveliness_reactions.55",
            "bonfie.liveliness_reactions.56",
            "bonfie.liveliness_reactions.57",
            "bonfie.liveliness_reactions.58",
            "bonfie.liveliness_reactions.59"
      },
      {
            "bonfie.liveliness_reactions.60",
            "bonfie.liveliness_reactions.61",
            "bonfie.liveliness_reactions.62",
            "bonfie.liveliness_reactions.63",
            "bonfie.liveliness_reactions.64"
      },
      {
            "bonfie.liveliness_reactions.516",
            "bonfie.liveliness_reactions.517",
            "bonfie.liveliness_reactions.518",
            "bonfie.liveliness_reactions.519",
            "bonfie.liveliness_reactions.520"
      },
      {
            "bonfie.elora.liveliness.craft.1",
            "bonfie.elora.liveliness.craft.2",
            "bonfie.elora.liveliness.craft.3",
            "bonfie.elora.liveliness.craft.4",
            "bonfie.elora.liveliness.craft.5"
      },
      {
            "bonfie.lucia.liveliness.craft.1",
            "bonfie.lucia.liveliness.craft.2",
            "bonfie.lucia.liveliness.craft.3",
            "bonfie.lucia.liveliness.craft.4",
            "bonfie.lucia.liveliness.craft.5"
      },
      {
            "bonfie.rubie.liveliness.craft.1",
            "bonfie.rubie.liveliness.craft.2",
            "bonfie.rubie.liveliness.craft.3",
            "bonfie.rubie.liveliness.craft.4",
            "bonfie.rubie.liveliness.craft.5"
      },
      {
            "bonfie.goldie.liveliness.craft.1",
            "bonfie.goldie.liveliness.craft.2",
            "bonfie.goldie.liveliness.craft.3",
            "bonfie.goldie.liveliness.craft.4",
            "bonfie.goldie.liveliness.craft.5"
      },
      {
            "bonfie.malo.liveliness.craft.1",
            "bonfie.malo.liveliness.craft.2",
            "bonfie.malo.liveliness.craft.3",
            "bonfie.malo.liveliness.craft.4",
            "bonfie.malo.liveliness.craft.5"
      },
      {
            "bonfie.renamon.liveliness.craft.1",
            "bonfie.renamon.liveliness.craft.2",
            "bonfie.renamon.liveliness.craft.3",
            "bonfie.renamon.liveliness.craft.4",
            "bonfie.renamon.liveliness.craft.5"
      },
      {
            "bonfie.roxy.liveliness.craft.1",
            "bonfie.roxy.liveliness.craft.2",
            "bonfie.roxy.liveliness.craft.3",
            "bonfie.roxy.liveliness.craft.4",
            "bonfie.roxy.liveliness.craft.5"
      },
      {
            "bonfie.miko.liveliness.craft.1",
            "bonfie.miko.liveliness.craft.2",
            "bonfie.miko.liveliness.craft.3",
            "bonfie.miko.liveliness.craft.4",
            "bonfie.miko.liveliness.craft.5"
      },
      {
            "bonfie.nile.liveliness.craft.1",
            "bonfie.nile.liveliness.craft.2",
            "bonfie.nile.liveliness.craft.3",
            "bonfie.nile.liveliness.craft.4",
            "bonfie.nile.liveliness.craft.5"
      },
      {
            "bonfie.sammy.liveliness.craft.1",
            "bonfie.sammy.liveliness.craft.2",
            "bonfie.sammy.liveliness.craft.3",
            "bonfie.sammy.liveliness.craft.4",
            "bonfie.sammy.liveliness.craft.5"
      },
      {
            "bonfie.poppi.liveliness.craft.1",
            "bonfie.poppi.liveliness.craft.2",
            "bonfie.poppi.liveliness.craft.3",
            "bonfie.poppi.liveliness.craft.4",
            "bonfie.poppi.liveliness.craft.5"
      },
      {
            "bonfie.celestia.liveliness.craft.1",
            "bonfie.celestia.liveliness.craft.2",
            "bonfie.celestia.liveliness.craft.3",
            "bonfie.celestia.liveliness.craft.4",
            "bonfie.celestia.liveliness.craft.5"
      },
      {
            "bonfie.ballora.liveliness.craft.1",
            "bonfie.ballora.liveliness.craft.2",
            "bonfie.ballora.liveliness.craft.3",
            "bonfie.ballora.liveliness.craft.4",
            "bonfie.ballora.liveliness.craft.5"
      },
      {
            "bonfie.ffreddy.liveliness.craft.1",
            "bonfie.ffreddy.liveliness.craft.2",
            "bonfie.ffreddy.liveliness.craft.3",
            "bonfie.ffreddy.liveliness.craft.4",
            "bonfie.ffreddy.liveliness.craft.5"
      },
      {
            "bonfie.ffoxy.liveliness.craft.1",
            "bonfie.ffoxy.liveliness.craft.2",
            "bonfie.ffoxy.liveliness.craft.3",
            "bonfie.ffoxy.liveliness.craft.4",
            "bonfie.ffoxy.liveliness.craft.5"
      },
      {
            "bonfie.lolbit.liveliness.craft.1",
            "bonfie.lolbit.liveliness.craft.2",
            "bonfie.lolbit.liveliness.craft.3",
            "bonfie.lolbit.liveliness.craft.4",
            "bonfie.lolbit.liveliness.craft.5"
      },
      {
            "bonfie.tangle.liveliness.craft.1",
            "bonfie.tangle.liveliness.craft.2",
            "bonfie.tangle.liveliness.craft.3",
            "bonfie.tangle.liveliness.craft.4",
            "bonfie.tangle.liveliness.craft.5"
      },
      {
            "bonfie.ankha.liveliness.craft.1",
            "bonfie.ankha.liveliness.craft.2",
            "bonfie.ankha.liveliness.craft.3",
            "bonfie.ankha.liveliness.craft.4",
            "bonfie.ankha.liveliness.craft.5"
      },
      {
            "bonfie.vilma.liveliness.craft.1",
            "bonfie.vilma.liveliness.craft.2",
            "bonfie.vilma.liveliness.craft.3",
            "bonfie.vilma.liveliness.craft.4",
            "bonfie.vilma.liveliness.craft.5"
      },
      {
            "bonfie.eliza.liveliness.craft.1",
            "bonfie.eliza.liveliness.craft.2",
            "bonfie.eliza.liveliness.craft.3",
            "bonfie.eliza.liveliness.craft.4",
            "bonfie.eliza.liveliness.craft.5"
      },
      {
            "bonfie.enni.liveliness.craft.1",
            "bonfie.enni.liveliness.craft.2",
            "bonfie.enni.liveliness.craft.3",
            "bonfie.enni.liveliness.craft.4",
            "bonfie.enni.liveliness.craft.5"
      },
      {
            "bonfie.fluttershy.liveliness.craft.1",
            "bonfie.fluttershy.liveliness.craft.2",
            "bonfie.fluttershy.liveliness.craft.3",
            "bonfie.fluttershy.liveliness.craft.4",
            "bonfie.fluttershy.liveliness.craft.5"
      },
      {
            "bonfie.rorre.liveliness.craft.1",
            "bonfie.rorre.liveliness.craft.2",
            "bonfie.rorre.liveliness.craft.3",
            "bonfie.rorre.liveliness.craft.4",
            "bonfie.rorre.liveliness.craft.5"
      },
      {
            "bonfie.tsira.liveliness.craft.1",
            "bonfie.tsira.liveliness.craft.2",
            "bonfie.tsira.liveliness.craft.3",
            "bonfie.tsira.liveliness.craft.4",
            "bonfie.tsira.liveliness.craft.5"
      },
      {
            "bonfie.ari.liveliness.craft.1",
            "bonfie.ari.liveliness.craft.2",
            "bonfie.ari.liveliness.craft.3",
            "bonfie.ari.liveliness.craft.4",
            "bonfie.ari.liveliness.craft.5"
      },
      {
            "bonfie.siera.liveliness.craft.1",
            "bonfie.siera.liveliness.craft.2",
            "bonfie.siera.liveliness.craft.3",
            "bonfie.siera.liveliness.craft.4",
            "bonfie.siera.liveliness.craft.5"
      },
      {
            "bonfie.femmi.liveliness.craft.1",
            "bonfie.femmi.liveliness.craft.2",
            "bonfie.femmi.liveliness.craft.3",
            "bonfie.femmi.liveliness.craft.4",
            "bonfie.femmi.liveliness.craft.5"
      },
      {
            "bonfie.makima.liveliness.craft.1",
            "bonfie.makima.liveliness.craft.2",
            "bonfie.makima.liveliness.craft.3",
            "bonfie.makima.liveliness.craft.4",
            "bonfie.makima.liveliness.craft.5"
      },
      {"bonfie.mob.nyx.ambient.crafting"},
      {"bonfie.mob.skelliga.ambient.crafting"},
      {"bonfie.mob.kaboom.ambient.crafting"}
   };
   private static final int SURF_STONE = 0;
   private static final int GEAR_ENCHANTED = 5;
   private static final String[][][] ARMOR_LINES = new String[][][]{
      {
            {"bonfie.liveliness_reactions.277", "bonfie.liveliness_reactions.278", "bonfie.liveliness_reactions.279"},
            {"bonfie.liveliness_reactions.280", "bonfie.liveliness_reactions.281", "bonfie.liveliness_reactions.282"},
            {"bonfie.liveliness_reactions.283", "bonfie.liveliness_reactions.284", "bonfie.liveliness_reactions.285"},
            {"bonfie.liveliness_reactions.286", "bonfie.liveliness_reactions.287", "bonfie.liveliness_reactions.288"},
            {"bonfie.liveliness_reactions.596", "bonfie.liveliness_reactions.597", "bonfie.liveliness_reactions.598"},
            {"bonfie.elora.liveliness.armor_light.1", "bonfie.elora.liveliness.armor_light.2", "bonfie.elora.liveliness.armor_light.3"},
            {"bonfie.lucia.liveliness.armor_light.1", "bonfie.lucia.liveliness.armor_light.2", "bonfie.lucia.liveliness.armor_light.3"},
            {"bonfie.rubie.liveliness.armor_light.1", "bonfie.rubie.liveliness.armor_light.2", "bonfie.rubie.liveliness.armor_light.3"},
            {"bonfie.goldie.liveliness.armor_light.1", "bonfie.goldie.liveliness.armor_light.2", "bonfie.goldie.liveliness.armor_light.3"},
            {"bonfie.malo.liveliness.armor_light.1", "bonfie.malo.liveliness.armor_light.2", "bonfie.malo.liveliness.armor_light.3"},
            {"bonfie.renamon.liveliness.armor_light.1", "bonfie.renamon.liveliness.armor_light.2", "bonfie.renamon.liveliness.armor_light.3"},
            {"bonfie.roxy.liveliness.armor_light.1", "bonfie.roxy.liveliness.armor_light.2", "bonfie.roxy.liveliness.armor_light.3"},
            {"bonfie.miko.liveliness.armor_light.1", "bonfie.miko.liveliness.armor_light.2", "bonfie.miko.liveliness.armor_light.3"},
            {"bonfie.nile.liveliness.armor_light.1", "bonfie.nile.liveliness.armor_light.2", "bonfie.nile.liveliness.armor_light.3"},
            {"bonfie.sammy.liveliness.armor_light.1", "bonfie.sammy.liveliness.armor_light.2", "bonfie.sammy.liveliness.armor_light.3"},
            {"bonfie.poppi.liveliness.armor_light.1", "bonfie.poppi.liveliness.armor_light.2", "bonfie.poppi.liveliness.armor_light.3"},
            {"bonfie.celestia.liveliness.armor_light.1", "bonfie.celestia.liveliness.armor_light.2", "bonfie.celestia.liveliness.armor_light.3"},
            {"bonfie.ballora.liveliness.armor_light.1", "bonfie.ballora.liveliness.armor_light.2", "bonfie.ballora.liveliness.armor_light.3"},
            {"bonfie.ffreddy.liveliness.armor_light.1", "bonfie.ffreddy.liveliness.armor_light.2", "bonfie.ffreddy.liveliness.armor_light.3"},
            {"bonfie.ffoxy.liveliness.armor_light.1", "bonfie.ffoxy.liveliness.armor_light.2", "bonfie.ffoxy.liveliness.armor_light.3"},
            {"bonfie.lolbit.liveliness.armor_light.1", "bonfie.lolbit.liveliness.armor_light.2", "bonfie.lolbit.liveliness.armor_light.3"},
            {"bonfie.tangle.liveliness.armor_light.1", "bonfie.tangle.liveliness.armor_light.2", "bonfie.tangle.liveliness.armor_light.3"},
            {"bonfie.ankha.liveliness.armor_light.1", "bonfie.ankha.liveliness.armor_light.2", "bonfie.ankha.liveliness.armor_light.3"},
            {"bonfie.vilma.liveliness.armor_light.1", "bonfie.vilma.liveliness.armor_light.2", "bonfie.vilma.liveliness.armor_light.3"},
            {"bonfie.eliza.liveliness.armor_light.1", "bonfie.eliza.liveliness.armor_light.2", "bonfie.eliza.liveliness.armor_light.3"},
            {"bonfie.enni.liveliness.armor_light.1", "bonfie.enni.liveliness.armor_light.2", "bonfie.enni.liveliness.armor_light.3"},
            {"bonfie.fluttershy.liveliness.armor_light.1", "bonfie.fluttershy.liveliness.armor_light.2", "bonfie.fluttershy.liveliness.armor_light.3"},
            {"bonfie.rorre.liveliness.armor_light.1", "bonfie.rorre.liveliness.armor_light.2", "bonfie.rorre.liveliness.armor_light.3"},
            {"bonfie.tsira.liveliness.armor_light.1", "bonfie.tsira.liveliness.armor_light.2", "bonfie.tsira.liveliness.armor_light.3"},
            {"bonfie.ari.liveliness.armor_light.1", "bonfie.ari.liveliness.armor_light.2", "bonfie.ari.liveliness.armor_light.3"},
            {"bonfie.siera.liveliness.armor_light.1", "bonfie.siera.liveliness.armor_light.2", "bonfie.siera.liveliness.armor_light.3"},
            {"bonfie.femmi.liveliness.armor_light.1", "bonfie.femmi.liveliness.armor_light.2", "bonfie.femmi.liveliness.armor_light.3"},
            {"bonfie.makima.liveliness.armor_light.1", "bonfie.makima.liveliness.armor_light.2", "bonfie.makima.liveliness.armor_light.3"},
            {"bonfie.mob.nyx.ambient.armor"},
            {"bonfie.mob.skelliga.ambient.armor"},
            {"bonfie.mob.kaboom.ambient.armor"}
      },
      {
            {"bonfie.liveliness_reactions.289", "bonfie.liveliness_reactions.290", "bonfie.liveliness_reactions.291"},
            {"bonfie.liveliness_reactions.292", "bonfie.liveliness_reactions.293", "bonfie.liveliness_reactions.294"},
            {"bonfie.liveliness_reactions.295", "bonfie.liveliness_reactions.296", "bonfie.liveliness_reactions.297"},
            {"bonfie.liveliness_reactions.298", "bonfie.liveliness_reactions.299", "bonfie.liveliness_reactions.300"},
            {"bonfie.liveliness_reactions.599", "bonfie.liveliness_reactions.600", "bonfie.liveliness_reactions.601"},
            {"bonfie.elora.liveliness.armor_medium.1", "bonfie.elora.liveliness.armor_medium.2", "bonfie.elora.liveliness.armor_medium.3"},
            {"bonfie.lucia.liveliness.armor_medium.1", "bonfie.lucia.liveliness.armor_medium.2", "bonfie.lucia.liveliness.armor_medium.3"},
            {"bonfie.rubie.liveliness.armor_medium.1", "bonfie.rubie.liveliness.armor_medium.2", "bonfie.rubie.liveliness.armor_medium.3"},
            {"bonfie.goldie.liveliness.armor_medium.1", "bonfie.goldie.liveliness.armor_medium.2", "bonfie.goldie.liveliness.armor_medium.3"},
            {"bonfie.malo.liveliness.armor_medium.1", "bonfie.malo.liveliness.armor_medium.2", "bonfie.malo.liveliness.armor_medium.3"},
            {"bonfie.renamon.liveliness.armor_medium.1", "bonfie.renamon.liveliness.armor_medium.2", "bonfie.renamon.liveliness.armor_medium.3"},
            {"bonfie.roxy.liveliness.armor_medium.1", "bonfie.roxy.liveliness.armor_medium.2", "bonfie.roxy.liveliness.armor_medium.3"},
            {"bonfie.miko.liveliness.armor_medium.1", "bonfie.miko.liveliness.armor_medium.2", "bonfie.miko.liveliness.armor_medium.3"},
            {"bonfie.nile.liveliness.armor_medium.1", "bonfie.nile.liveliness.armor_medium.2", "bonfie.nile.liveliness.armor_medium.3"},
            {"bonfie.sammy.liveliness.armor_medium.1", "bonfie.sammy.liveliness.armor_medium.2", "bonfie.sammy.liveliness.armor_medium.3"},
            {"bonfie.poppi.liveliness.armor_medium.1", "bonfie.poppi.liveliness.armor_medium.2", "bonfie.poppi.liveliness.armor_medium.3"},
            {"bonfie.celestia.liveliness.armor_medium.1", "bonfie.celestia.liveliness.armor_medium.2", "bonfie.celestia.liveliness.armor_medium.3"},
            {"bonfie.ballora.liveliness.armor_medium.1", "bonfie.ballora.liveliness.armor_medium.2", "bonfie.ballora.liveliness.armor_medium.3"},
            {"bonfie.ffreddy.liveliness.armor_medium.1", "bonfie.ffreddy.liveliness.armor_medium.2", "bonfie.ffreddy.liveliness.armor_medium.3"},
            {"bonfie.ffoxy.liveliness.armor_medium.1", "bonfie.ffoxy.liveliness.armor_medium.2", "bonfie.ffoxy.liveliness.armor_medium.3"},
            {"bonfie.lolbit.liveliness.armor_medium.1", "bonfie.lolbit.liveliness.armor_medium.2", "bonfie.lolbit.liveliness.armor_medium.3"},
            {"bonfie.tangle.liveliness.armor_medium.1", "bonfie.tangle.liveliness.armor_medium.2", "bonfie.tangle.liveliness.armor_medium.3"},
            {"bonfie.ankha.liveliness.armor_medium.1", "bonfie.ankha.liveliness.armor_medium.2", "bonfie.ankha.liveliness.armor_medium.3"},
            {"bonfie.vilma.liveliness.armor_medium.1", "bonfie.vilma.liveliness.armor_medium.2", "bonfie.vilma.liveliness.armor_medium.3"},
            {"bonfie.eliza.liveliness.armor_medium.1", "bonfie.eliza.liveliness.armor_medium.2", "bonfie.eliza.liveliness.armor_medium.3"},
            {"bonfie.enni.liveliness.armor_medium.1", "bonfie.enni.liveliness.armor_medium.2", "bonfie.enni.liveliness.armor_medium.3"},
            {"bonfie.fluttershy.liveliness.armor_medium.1", "bonfie.fluttershy.liveliness.armor_medium.2", "bonfie.fluttershy.liveliness.armor_medium.3"},
            {"bonfie.rorre.liveliness.armor_medium.1", "bonfie.rorre.liveliness.armor_medium.2", "bonfie.rorre.liveliness.armor_medium.3"},
            {"bonfie.tsira.liveliness.armor_medium.1", "bonfie.tsira.liveliness.armor_medium.2", "bonfie.tsira.liveliness.armor_medium.3"},
            {"bonfie.ari.liveliness.armor_medium.1", "bonfie.ari.liveliness.armor_medium.2", "bonfie.ari.liveliness.armor_medium.3"},
            {"bonfie.siera.liveliness.armor_medium.1", "bonfie.siera.liveliness.armor_medium.2", "bonfie.siera.liveliness.armor_medium.3"},
            {"bonfie.femmi.liveliness.armor_medium.1", "bonfie.femmi.liveliness.armor_medium.2", "bonfie.femmi.liveliness.armor_medium.3"},
            {"bonfie.makima.liveliness.armor_medium.1", "bonfie.makima.liveliness.armor_medium.2", "bonfie.makima.liveliness.armor_medium.3"},
            {"bonfie.mob.nyx.ambient.armor"},
            {"bonfie.mob.skelliga.ambient.armor"},
            {"bonfie.mob.kaboom.ambient.armor"}
      },
      {
            {"bonfie.liveliness_reactions.301", "bonfie.liveliness_reactions.302", "bonfie.liveliness_reactions.303"},
            {"bonfie.liveliness_reactions.304", "bonfie.liveliness_reactions.305", "bonfie.liveliness_reactions.306"},
            {"bonfie.liveliness_reactions.307", "bonfie.liveliness_reactions.308", "bonfie.liveliness_reactions.309"},
            {"bonfie.liveliness_reactions.310", "bonfie.liveliness_reactions.311", "bonfie.liveliness_reactions.312"},
            {"bonfie.liveliness_reactions.602", "bonfie.liveliness_reactions.603", "bonfie.liveliness_reactions.604"},
            {"bonfie.elora.liveliness.armor_diamond.1", "bonfie.elora.liveliness.armor_diamond.2", "bonfie.elora.liveliness.armor_diamond.3"},
            {"bonfie.lucia.liveliness.armor_diamond.1", "bonfie.lucia.liveliness.armor_diamond.2", "bonfie.lucia.liveliness.armor_diamond.3"},
            {"bonfie.rubie.liveliness.armor_diamond.1", "bonfie.rubie.liveliness.armor_diamond.2", "bonfie.rubie.liveliness.armor_diamond.3"},
            {"bonfie.goldie.liveliness.armor_diamond.1", "bonfie.goldie.liveliness.armor_diamond.2", "bonfie.goldie.liveliness.armor_diamond.3"},
            {"bonfie.malo.liveliness.armor_diamond.1", "bonfie.malo.liveliness.armor_diamond.2", "bonfie.malo.liveliness.armor_diamond.3"},
            {"bonfie.renamon.liveliness.armor_diamond.1", "bonfie.renamon.liveliness.armor_diamond.2", "bonfie.renamon.liveliness.armor_diamond.3"},
            {"bonfie.roxy.liveliness.armor_diamond.1", "bonfie.roxy.liveliness.armor_diamond.2", "bonfie.roxy.liveliness.armor_diamond.3"},
            {"bonfie.miko.liveliness.armor_diamond.1", "bonfie.miko.liveliness.armor_diamond.2", "bonfie.miko.liveliness.armor_diamond.3"},
            {"bonfie.nile.liveliness.armor_diamond.1", "bonfie.nile.liveliness.armor_diamond.2", "bonfie.nile.liveliness.armor_diamond.3"},
            {"bonfie.sammy.liveliness.armor_diamond.1", "bonfie.sammy.liveliness.armor_diamond.2", "bonfie.sammy.liveliness.armor_diamond.3"},
            {"bonfie.poppi.liveliness.armor_diamond.1", "bonfie.poppi.liveliness.armor_diamond.2", "bonfie.poppi.liveliness.armor_diamond.3"},
            {"bonfie.celestia.liveliness.armor_diamond.1", "bonfie.celestia.liveliness.armor_diamond.2", "bonfie.celestia.liveliness.armor_diamond.3"},
            {"bonfie.ballora.liveliness.armor_diamond.1", "bonfie.ballora.liveliness.armor_diamond.2", "bonfie.ballora.liveliness.armor_diamond.3"},
            {"bonfie.ffreddy.liveliness.armor_diamond.1", "bonfie.ffreddy.liveliness.armor_diamond.2", "bonfie.ffreddy.liveliness.armor_diamond.3"},
            {"bonfie.ffoxy.liveliness.armor_diamond.1", "bonfie.ffoxy.liveliness.armor_diamond.2", "bonfie.ffoxy.liveliness.armor_diamond.3"},
            {"bonfie.lolbit.liveliness.armor_diamond.1", "bonfie.lolbit.liveliness.armor_diamond.2", "bonfie.lolbit.liveliness.armor_diamond.3"},
            {"bonfie.tangle.liveliness.armor_diamond.1", "bonfie.tangle.liveliness.armor_diamond.2", "bonfie.tangle.liveliness.armor_diamond.3"},
            {"bonfie.ankha.liveliness.armor_diamond.1", "bonfie.ankha.liveliness.armor_diamond.2", "bonfie.ankha.liveliness.armor_diamond.3"},
            {"bonfie.vilma.liveliness.armor_diamond.1", "bonfie.vilma.liveliness.armor_diamond.2", "bonfie.vilma.liveliness.armor_diamond.3"},
            {"bonfie.eliza.liveliness.armor_diamond.1", "bonfie.eliza.liveliness.armor_diamond.2", "bonfie.eliza.liveliness.armor_diamond.3"},
            {"bonfie.enni.liveliness.armor_diamond.1", "bonfie.enni.liveliness.armor_diamond.2", "bonfie.enni.liveliness.armor_diamond.3"},
            {"bonfie.fluttershy.liveliness.armor_diamond.1", "bonfie.fluttershy.liveliness.armor_diamond.2", "bonfie.fluttershy.liveliness.armor_diamond.3"},
            {"bonfie.rorre.liveliness.armor_diamond.1", "bonfie.rorre.liveliness.armor_diamond.2", "bonfie.rorre.liveliness.armor_diamond.3"},
            {"bonfie.tsira.liveliness.armor_diamond.1", "bonfie.tsira.liveliness.armor_diamond.2", "bonfie.tsira.liveliness.armor_diamond.3"},
            {"bonfie.ari.liveliness.armor_diamond.1", "bonfie.ari.liveliness.armor_diamond.2", "bonfie.ari.liveliness.armor_diamond.3"},
            {"bonfie.siera.liveliness.armor_diamond.1", "bonfie.siera.liveliness.armor_diamond.2", "bonfie.siera.liveliness.armor_diamond.3"},
            {"bonfie.femmi.liveliness.armor_diamond.1", "bonfie.femmi.liveliness.armor_diamond.2", "bonfie.femmi.liveliness.armor_diamond.3"},
            {"bonfie.makima.liveliness.armor_diamond.1", "bonfie.makima.liveliness.armor_diamond.2", "bonfie.makima.liveliness.armor_diamond.3"},
            {"bonfie.mob.nyx.ambient.armor"},
            {"bonfie.mob.skelliga.ambient.armor"},
            {"bonfie.mob.kaboom.ambient.armor"}
      },
      {
            {"bonfie.liveliness_reactions.313", "bonfie.liveliness_reactions.314", "bonfie.liveliness_reactions.315"},
            {"bonfie.liveliness_reactions.316", "bonfie.liveliness_reactions.317", "bonfie.liveliness_reactions.318"},
            {"bonfie.liveliness_reactions.319", "bonfie.liveliness_reactions.320", "bonfie.liveliness_reactions.321"},
            {"bonfie.liveliness_reactions.322", "bonfie.liveliness_reactions.323", "bonfie.liveliness_reactions.324"},
            {"bonfie.liveliness_reactions.605", "bonfie.liveliness_reactions.606", "bonfie.liveliness_reactions.607"},
            {"bonfie.elora.liveliness.armor_netherite.1", "bonfie.elora.liveliness.armor_netherite.2", "bonfie.elora.liveliness.armor_netherite.3"},
            {"bonfie.lucia.liveliness.armor_netherite.1", "bonfie.lucia.liveliness.armor_netherite.2", "bonfie.lucia.liveliness.armor_netherite.3"},
            {"bonfie.rubie.liveliness.armor_netherite.1", "bonfie.rubie.liveliness.armor_netherite.2", "bonfie.rubie.liveliness.armor_netherite.3"},
            {"bonfie.goldie.liveliness.armor_netherite.1", "bonfie.goldie.liveliness.armor_netherite.2", "bonfie.goldie.liveliness.armor_netherite.3"},
            {"bonfie.malo.liveliness.armor_netherite.1", "bonfie.malo.liveliness.armor_netherite.2", "bonfie.malo.liveliness.armor_netherite.3"},
            {"bonfie.renamon.liveliness.armor_netherite.1", "bonfie.renamon.liveliness.armor_netherite.2", "bonfie.renamon.liveliness.armor_netherite.3"},
            {"bonfie.roxy.liveliness.armor_netherite.1", "bonfie.roxy.liveliness.armor_netherite.2", "bonfie.roxy.liveliness.armor_netherite.3"},
            {"bonfie.miko.liveliness.armor_netherite.1", "bonfie.miko.liveliness.armor_netherite.2", "bonfie.miko.liveliness.armor_netherite.3"},
            {"bonfie.nile.liveliness.armor_netherite.1", "bonfie.nile.liveliness.armor_netherite.2", "bonfie.nile.liveliness.armor_netherite.3"},
            {"bonfie.sammy.liveliness.armor_netherite.1", "bonfie.sammy.liveliness.armor_netherite.2", "bonfie.sammy.liveliness.armor_netherite.3"},
            {"bonfie.poppi.liveliness.armor_netherite.1", "bonfie.poppi.liveliness.armor_netherite.2", "bonfie.poppi.liveliness.armor_netherite.3"},
            {"bonfie.celestia.liveliness.armor_netherite.1", "bonfie.celestia.liveliness.armor_netherite.2", "bonfie.celestia.liveliness.armor_netherite.3"},
            {"bonfie.ballora.liveliness.armor_netherite.1", "bonfie.ballora.liveliness.armor_netherite.2", "bonfie.ballora.liveliness.armor_netherite.3"},
            {"bonfie.ffreddy.liveliness.armor_netherite.1", "bonfie.ffreddy.liveliness.armor_netherite.2", "bonfie.ffreddy.liveliness.armor_netherite.3"},
            {"bonfie.ffoxy.liveliness.armor_netherite.1", "bonfie.ffoxy.liveliness.armor_netherite.2", "bonfie.ffoxy.liveliness.armor_netherite.3"},
            {"bonfie.lolbit.liveliness.armor_netherite.1", "bonfie.lolbit.liveliness.armor_netherite.2", "bonfie.lolbit.liveliness.armor_netherite.3"},
            {"bonfie.tangle.liveliness.armor_netherite.1", "bonfie.tangle.liveliness.armor_netherite.2", "bonfie.tangle.liveliness.armor_netherite.3"},
            {"bonfie.ankha.liveliness.armor_netherite.1", "bonfie.ankha.liveliness.armor_netherite.2", "bonfie.ankha.liveliness.armor_netherite.3"},
            {"bonfie.vilma.liveliness.armor_netherite.1", "bonfie.vilma.liveliness.armor_netherite.2", "bonfie.vilma.liveliness.armor_netherite.3"},
            {"bonfie.eliza.liveliness.armor_netherite.1", "bonfie.eliza.liveliness.armor_netherite.2", "bonfie.eliza.liveliness.armor_netherite.3"},
            {"bonfie.enni.liveliness.armor_netherite.1", "bonfie.enni.liveliness.armor_netherite.2", "bonfie.enni.liveliness.armor_netherite.3"},
            {
                  "bonfie.fluttershy.liveliness.armor_netherite.1",
                  "bonfie.fluttershy.liveliness.armor_netherite.2",
                  "bonfie.fluttershy.liveliness.armor_netherite.3"
            },
            {"bonfie.rorre.liveliness.armor_netherite.1", "bonfie.rorre.liveliness.armor_netherite.2", "bonfie.rorre.liveliness.armor_netherite.3"},
            {"bonfie.tsira.liveliness.armor_netherite.1", "bonfie.tsira.liveliness.armor_netherite.2", "bonfie.tsira.liveliness.armor_netherite.3"},
            {"bonfie.ari.liveliness.armor_netherite.1", "bonfie.ari.liveliness.armor_netherite.2", "bonfie.ari.liveliness.armor_netherite.3"},
            {"bonfie.siera.liveliness.armor_netherite.1", "bonfie.siera.liveliness.armor_netherite.2", "bonfie.siera.liveliness.armor_netherite.3"},
            {"bonfie.femmi.liveliness.armor_netherite.1", "bonfie.femmi.liveliness.armor_netherite.2", "bonfie.femmi.liveliness.armor_netherite.3"},
            {"bonfie.makima.liveliness.armor_netherite.1", "bonfie.makima.liveliness.armor_netherite.2", "bonfie.makima.liveliness.armor_netherite.3"},
            {"bonfie.mob.nyx.ambient.armor"},
            {"bonfie.mob.skelliga.ambient.armor"},
            {"bonfie.mob.kaboom.ambient.armor"}
      }
   };
   private static final String[][] STARE_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.409",
            "bonfie.liveliness_reactions.410",
            "bonfie.liveliness_reactions.411",
            "bonfie.liveliness_reactions.412",
            "bonfie.liveliness_reactions.413",
            "bonfie.liveliness_reactions.414"
      },
      {
            "bonfie.liveliness_reactions.415",
            "bonfie.liveliness_reactions.416",
            "bonfie.liveliness_reactions.417",
            "bonfie.liveliness_reactions.418",
            "bonfie.liveliness_reactions.419",
            "bonfie.liveliness_reactions.420"
      },
      {
            "bonfie.liveliness_reactions.421",
            "bonfie.liveliness_reactions.422",
            "bonfie.liveliness_reactions.423",
            "bonfie.liveliness_reactions.424",
            "bonfie.liveliness_reactions.425",
            "bonfie.liveliness_reactions.426"
      },
      {
            "bonfie.liveliness_reactions.427",
            "bonfie.liveliness_reactions.428",
            "bonfie.liveliness_reactions.429",
            "bonfie.liveliness_reactions.430",
            "bonfie.liveliness_reactions.431",
            "bonfie.liveliness_reactions.432"
      },
      {
            "bonfie.liveliness_reactions.629",
            "bonfie.liveliness_reactions.630",
            "bonfie.liveliness_reactions.631",
            "bonfie.liveliness_reactions.632",
            "bonfie.liveliness_reactions.633",
            "bonfie.liveliness_reactions.634"
      },
      {
            "bonfie.elora.liveliness.stare.1",
            "bonfie.elora.liveliness.stare.2",
            "bonfie.elora.liveliness.stare.3",
            "bonfie.elora.liveliness.stare.4",
            "bonfie.elora.liveliness.stare.5",
            "bonfie.elora.liveliness.stare.6"
      },
      {
            "bonfie.lucia.liveliness.stare.1",
            "bonfie.lucia.liveliness.stare.2",
            "bonfie.lucia.liveliness.stare.3",
            "bonfie.lucia.liveliness.stare.4",
            "bonfie.lucia.liveliness.stare.5",
            "bonfie.lucia.liveliness.stare.6"
      },
      {
            "bonfie.rubie.liveliness.stare.1",
            "bonfie.rubie.liveliness.stare.2",
            "bonfie.rubie.liveliness.stare.3",
            "bonfie.rubie.liveliness.stare.4",
            "bonfie.rubie.liveliness.stare.5",
            "bonfie.rubie.liveliness.stare.6"
      },
      {
            "bonfie.goldie.liveliness.stare.1",
            "bonfie.goldie.liveliness.stare.2",
            "bonfie.goldie.liveliness.stare.3",
            "bonfie.goldie.liveliness.stare.4",
            "bonfie.goldie.liveliness.stare.5",
            "bonfie.goldie.liveliness.stare.6"
      },
      {
            "bonfie.malo.liveliness.stare.1",
            "bonfie.malo.liveliness.stare.2",
            "bonfie.malo.liveliness.stare.3",
            "bonfie.malo.liveliness.stare.4",
            "bonfie.malo.liveliness.stare.5",
            "bonfie.malo.liveliness.stare.6"
      },
      {
            "bonfie.renamon.liveliness.stare.1",
            "bonfie.renamon.liveliness.stare.2",
            "bonfie.renamon.liveliness.stare.3",
            "bonfie.renamon.liveliness.stare.4",
            "bonfie.renamon.liveliness.stare.5",
            "bonfie.renamon.liveliness.stare.6"
      },
      {
            "bonfie.roxy.liveliness.stare.1",
            "bonfie.roxy.liveliness.stare.2",
            "bonfie.roxy.liveliness.stare.3",
            "bonfie.roxy.liveliness.stare.4",
            "bonfie.roxy.liveliness.stare.5",
            "bonfie.roxy.liveliness.stare.6"
      },
      {
            "bonfie.miko.liveliness.stare.1",
            "bonfie.miko.liveliness.stare.2",
            "bonfie.miko.liveliness.stare.3",
            "bonfie.miko.liveliness.stare.4",
            "bonfie.miko.liveliness.stare.5",
            "bonfie.miko.liveliness.stare.6"
      },
      {
            "bonfie.nile.liveliness.stare.1",
            "bonfie.nile.liveliness.stare.2",
            "bonfie.nile.liveliness.stare.3",
            "bonfie.nile.liveliness.stare.4",
            "bonfie.nile.liveliness.stare.5",
            "bonfie.nile.liveliness.stare.6"
      },
      {
            "bonfie.sammy.liveliness.stare.1",
            "bonfie.sammy.liveliness.stare.2",
            "bonfie.sammy.liveliness.stare.3",
            "bonfie.sammy.liveliness.stare.4",
            "bonfie.sammy.liveliness.stare.5",
            "bonfie.sammy.liveliness.stare.6"
      },
      {
            "bonfie.poppi.liveliness.stare.1",
            "bonfie.poppi.liveliness.stare.2",
            "bonfie.poppi.liveliness.stare.3",
            "bonfie.poppi.liveliness.stare.4",
            "bonfie.poppi.liveliness.stare.5",
            "bonfie.poppi.liveliness.stare.6"
      },
      {
            "bonfie.celestia.liveliness.stare.1",
            "bonfie.celestia.liveliness.stare.2",
            "bonfie.celestia.liveliness.stare.3",
            "bonfie.celestia.liveliness.stare.4",
            "bonfie.celestia.liveliness.stare.5",
            "bonfie.celestia.liveliness.stare.6"
      },
      {
            "bonfie.ballora.liveliness.stare.1",
            "bonfie.ballora.liveliness.stare.2",
            "bonfie.ballora.liveliness.stare.3",
            "bonfie.ballora.liveliness.stare.4",
            "bonfie.ballora.liveliness.stare.5",
            "bonfie.ballora.liveliness.stare.6"
      },
      {
            "bonfie.ffreddy.liveliness.stare.1",
            "bonfie.ffreddy.liveliness.stare.2",
            "bonfie.ffreddy.liveliness.stare.3",
            "bonfie.ffreddy.liveliness.stare.4",
            "bonfie.ffreddy.liveliness.stare.5",
            "bonfie.ffreddy.liveliness.stare.6"
      },
      {
            "bonfie.ffoxy.liveliness.stare.1",
            "bonfie.ffoxy.liveliness.stare.2",
            "bonfie.ffoxy.liveliness.stare.3",
            "bonfie.ffoxy.liveliness.stare.4",
            "bonfie.ffoxy.liveliness.stare.5",
            "bonfie.ffoxy.liveliness.stare.6"
      },
      {
            "bonfie.lolbit.liveliness.stare.1",
            "bonfie.lolbit.liveliness.stare.2",
            "bonfie.lolbit.liveliness.stare.3",
            "bonfie.lolbit.liveliness.stare.4",
            "bonfie.lolbit.liveliness.stare.5",
            "bonfie.lolbit.liveliness.stare.6"
      },
      {
            "bonfie.tangle.liveliness.stare.1",
            "bonfie.tangle.liveliness.stare.2",
            "bonfie.tangle.liveliness.stare.3",
            "bonfie.tangle.liveliness.stare.4",
            "bonfie.tangle.liveliness.stare.5",
            "bonfie.tangle.liveliness.stare.6"
      },
      {
            "bonfie.ankha.liveliness.stare.1",
            "bonfie.ankha.liveliness.stare.2",
            "bonfie.ankha.liveliness.stare.3",
            "bonfie.ankha.liveliness.stare.4",
            "bonfie.ankha.liveliness.stare.5",
            "bonfie.ankha.liveliness.stare.6"
      },
      {
            "bonfie.vilma.liveliness.stare.1",
            "bonfie.vilma.liveliness.stare.2",
            "bonfie.vilma.liveliness.stare.3",
            "bonfie.vilma.liveliness.stare.4",
            "bonfie.vilma.liveliness.stare.5",
            "bonfie.vilma.liveliness.stare.6"
      },
      {
            "bonfie.eliza.liveliness.stare.1",
            "bonfie.eliza.liveliness.stare.2",
            "bonfie.eliza.liveliness.stare.3",
            "bonfie.eliza.liveliness.stare.4",
            "bonfie.eliza.liveliness.stare.5",
            "bonfie.eliza.liveliness.stare.6"
      },
      {
            "bonfie.enni.liveliness.stare.1",
            "bonfie.enni.liveliness.stare.2",
            "bonfie.enni.liveliness.stare.3",
            "bonfie.enni.liveliness.stare.4",
            "bonfie.enni.liveliness.stare.5",
            "bonfie.enni.liveliness.stare.6"
      },
      {
            "bonfie.fluttershy.liveliness.stare.1",
            "bonfie.fluttershy.liveliness.stare.2",
            "bonfie.fluttershy.liveliness.stare.3",
            "bonfie.fluttershy.liveliness.stare.4",
            "bonfie.fluttershy.liveliness.stare.5",
            "bonfie.fluttershy.liveliness.stare.6"
      },
      {
            "bonfie.rorre.liveliness.stare.1",
            "bonfie.rorre.liveliness.stare.2",
            "bonfie.rorre.liveliness.stare.3",
            "bonfie.rorre.liveliness.stare.4",
            "bonfie.rorre.liveliness.stare.5",
            "bonfie.rorre.liveliness.stare.6"
      },
      {
            "bonfie.tsira.liveliness.stare.1",
            "bonfie.tsira.liveliness.stare.2",
            "bonfie.tsira.liveliness.stare.3",
            "bonfie.tsira.liveliness.stare.4",
            "bonfie.tsira.liveliness.stare.5",
            "bonfie.tsira.liveliness.stare.6"
      },
      {
            "bonfie.ari.liveliness.stare.1",
            "bonfie.ari.liveliness.stare.2",
            "bonfie.ari.liveliness.stare.3",
            "bonfie.ari.liveliness.stare.4",
            "bonfie.ari.liveliness.stare.5",
            "bonfie.ari.liveliness.stare.6"
      },
      {
            "bonfie.siera.liveliness.stare.1",
            "bonfie.siera.liveliness.stare.2",
            "bonfie.siera.liveliness.stare.3",
            "bonfie.siera.liveliness.stare.4",
            "bonfie.siera.liveliness.stare.5",
            "bonfie.siera.liveliness.stare.6"
      },
      {
            "bonfie.femmi.liveliness.stare.1",
            "bonfie.femmi.liveliness.stare.2",
            "bonfie.femmi.liveliness.stare.3",
            "bonfie.femmi.liveliness.stare.4",
            "bonfie.femmi.liveliness.stare.5",
            "bonfie.femmi.liveliness.stare.6"
      },
      {
            "bonfie.makima.liveliness.stare.1",
            "bonfie.makima.liveliness.stare.2",
            "bonfie.makima.liveliness.stare.3",
            "bonfie.makima.liveliness.stare.4",
            "bonfie.makima.liveliness.stare.5",
            "bonfie.makima.liveliness.stare.6"
      },
      {"bonfie.mob.nyx.ambient.stare"},
      {"bonfie.mob.skelliga.ambient.stare"},
      {"bonfie.mob.kaboom.ambient.stare"}
   };
   private static final String[][] GIFT_GASMIC_DISC_LINES = new String[][]{
      {"bonfie.liveliness.gift_disc.gasmic.1", "bonfie.liveliness.gift_disc.gasmic.2", "bonfie.liveliness.gift_disc.gasmic.3"}
   };
   private static final int CAT_DISC = 12;
   private static final String[][] FURNACE_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.25",
            "bonfie.liveliness_reactions.26",
            "bonfie.liveliness_reactions.27",
            "bonfie.liveliness_reactions.28",
            "bonfie.liveliness_reactions.29"
      },
      {
            "bonfie.liveliness_reactions.30",
            "bonfie.liveliness_reactions.31",
            "bonfie.liveliness_reactions.32",
            "bonfie.liveliness_reactions.33",
            "bonfie.liveliness_reactions.34"
      },
      {
            "bonfie.liveliness_reactions.35",
            "bonfie.liveliness_reactions.36",
            "bonfie.liveliness_reactions.37",
            "bonfie.liveliness_reactions.38",
            "bonfie.liveliness_reactions.39"
      },
      {
            "bonfie.liveliness_reactions.40",
            "bonfie.liveliness_reactions.41",
            "bonfie.liveliness_reactions.42",
            "bonfie.liveliness_reactions.43",
            "bonfie.liveliness_reactions.44"
      },
      {
            "bonfie.liveliness_reactions.511",
            "bonfie.liveliness_reactions.512",
            "bonfie.liveliness_reactions.513",
            "bonfie.liveliness_reactions.514",
            "bonfie.liveliness_reactions.515"
      },
      {
            "bonfie.elora.liveliness.furnace.1",
            "bonfie.elora.liveliness.furnace.2",
            "bonfie.elora.liveliness.furnace.3",
            "bonfie.elora.liveliness.furnace.4",
            "bonfie.elora.liveliness.furnace.5"
      },
      {
            "bonfie.lucia.liveliness.furnace.1",
            "bonfie.lucia.liveliness.furnace.2",
            "bonfie.lucia.liveliness.furnace.3",
            "bonfie.lucia.liveliness.furnace.4",
            "bonfie.lucia.liveliness.furnace.5"
      },
      {
            "bonfie.rubie.liveliness.furnace.1",
            "bonfie.rubie.liveliness.furnace.2",
            "bonfie.rubie.liveliness.furnace.3",
            "bonfie.rubie.liveliness.furnace.4",
            "bonfie.rubie.liveliness.furnace.5"
      },
      {
            "bonfie.goldie.liveliness.furnace.1",
            "bonfie.goldie.liveliness.furnace.2",
            "bonfie.goldie.liveliness.furnace.3",
            "bonfie.goldie.liveliness.furnace.4",
            "bonfie.goldie.liveliness.furnace.5"
      },
      {
            "bonfie.malo.liveliness.furnace.1",
            "bonfie.malo.liveliness.furnace.2",
            "bonfie.malo.liveliness.furnace.3",
            "bonfie.malo.liveliness.furnace.4",
            "bonfie.malo.liveliness.furnace.5"
      },
      {
            "bonfie.renamon.liveliness.furnace.1",
            "bonfie.renamon.liveliness.furnace.2",
            "bonfie.renamon.liveliness.furnace.3",
            "bonfie.renamon.liveliness.furnace.4",
            "bonfie.renamon.liveliness.furnace.5"
      },
      {
            "bonfie.roxy.liveliness.furnace.1",
            "bonfie.roxy.liveliness.furnace.2",
            "bonfie.roxy.liveliness.furnace.3",
            "bonfie.roxy.liveliness.furnace.4",
            "bonfie.roxy.liveliness.furnace.5"
      },
      {
            "bonfie.miko.liveliness.furnace.1",
            "bonfie.miko.liveliness.furnace.2",
            "bonfie.miko.liveliness.furnace.3",
            "bonfie.miko.liveliness.furnace.4",
            "bonfie.miko.liveliness.furnace.5"
      },
      {
            "bonfie.nile.liveliness.furnace.1",
            "bonfie.nile.liveliness.furnace.2",
            "bonfie.nile.liveliness.furnace.3",
            "bonfie.nile.liveliness.furnace.4",
            "bonfie.nile.liveliness.furnace.5"
      },
      {
            "bonfie.sammy.liveliness.furnace.1",
            "bonfie.sammy.liveliness.furnace.2",
            "bonfie.sammy.liveliness.furnace.3",
            "bonfie.sammy.liveliness.furnace.4",
            "bonfie.sammy.liveliness.furnace.5"
      },
      {
            "bonfie.poppi.liveliness.furnace.1",
            "bonfie.poppi.liveliness.furnace.2",
            "bonfie.poppi.liveliness.furnace.3",
            "bonfie.poppi.liveliness.furnace.4",
            "bonfie.poppi.liveliness.furnace.5"
      },
      {
            "bonfie.celestia.liveliness.furnace.1",
            "bonfie.celestia.liveliness.furnace.2",
            "bonfie.celestia.liveliness.furnace.3",
            "bonfie.celestia.liveliness.furnace.4",
            "bonfie.celestia.liveliness.furnace.5"
      },
      {
            "bonfie.ballora.liveliness.furnace.1",
            "bonfie.ballora.liveliness.furnace.2",
            "bonfie.ballora.liveliness.furnace.3",
            "bonfie.ballora.liveliness.furnace.4",
            "bonfie.ballora.liveliness.furnace.5"
      },
      {
            "bonfie.ffreddy.liveliness.furnace.1",
            "bonfie.ffreddy.liveliness.furnace.2",
            "bonfie.ffreddy.liveliness.furnace.3",
            "bonfie.ffreddy.liveliness.furnace.4",
            "bonfie.ffreddy.liveliness.furnace.5"
      },
      {
            "bonfie.ffoxy.liveliness.furnace.1",
            "bonfie.ffoxy.liveliness.furnace.2",
            "bonfie.ffoxy.liveliness.furnace.3",
            "bonfie.ffoxy.liveliness.furnace.4",
            "bonfie.ffoxy.liveliness.furnace.5"
      },
      {
            "bonfie.lolbit.liveliness.furnace.1",
            "bonfie.lolbit.liveliness.furnace.2",
            "bonfie.lolbit.liveliness.furnace.3",
            "bonfie.lolbit.liveliness.furnace.4",
            "bonfie.lolbit.liveliness.furnace.5"
      },
      {
            "bonfie.tangle.liveliness.furnace.1",
            "bonfie.tangle.liveliness.furnace.2",
            "bonfie.tangle.liveliness.furnace.3",
            "bonfie.tangle.liveliness.furnace.4",
            "bonfie.tangle.liveliness.furnace.5"
      },
      {
            "bonfie.ankha.liveliness.furnace.1",
            "bonfie.ankha.liveliness.furnace.2",
            "bonfie.ankha.liveliness.furnace.3",
            "bonfie.ankha.liveliness.furnace.4",
            "bonfie.ankha.liveliness.furnace.5"
      },
      {
            "bonfie.vilma.liveliness.furnace.1",
            "bonfie.vilma.liveliness.furnace.2",
            "bonfie.vilma.liveliness.furnace.3",
            "bonfie.vilma.liveliness.furnace.4",
            "bonfie.vilma.liveliness.furnace.5"
      },
      {
            "bonfie.eliza.liveliness.furnace.1",
            "bonfie.eliza.liveliness.furnace.2",
            "bonfie.eliza.liveliness.furnace.3",
            "bonfie.eliza.liveliness.furnace.4",
            "bonfie.eliza.liveliness.furnace.5"
      },
      {
            "bonfie.enni.liveliness.furnace.1",
            "bonfie.enni.liveliness.furnace.2",
            "bonfie.enni.liveliness.furnace.3",
            "bonfie.enni.liveliness.furnace.4",
            "bonfie.enni.liveliness.furnace.5"
      },
      {
            "bonfie.fluttershy.liveliness.furnace.1",
            "bonfie.fluttershy.liveliness.furnace.2",
            "bonfie.fluttershy.liveliness.furnace.3",
            "bonfie.fluttershy.liveliness.furnace.4",
            "bonfie.fluttershy.liveliness.furnace.5"
      },
      {
            "bonfie.rorre.liveliness.furnace.1",
            "bonfie.rorre.liveliness.furnace.2",
            "bonfie.rorre.liveliness.furnace.3",
            "bonfie.rorre.liveliness.furnace.4",
            "bonfie.rorre.liveliness.furnace.5"
      },
      {
            "bonfie.tsira.liveliness.furnace.1",
            "bonfie.tsira.liveliness.furnace.2",
            "bonfie.tsira.liveliness.furnace.3",
            "bonfie.tsira.liveliness.furnace.4",
            "bonfie.tsira.liveliness.furnace.5"
      },
      {
            "bonfie.ari.liveliness.furnace.1",
            "bonfie.ari.liveliness.furnace.2",
            "bonfie.ari.liveliness.furnace.3",
            "bonfie.ari.liveliness.furnace.4",
            "bonfie.ari.liveliness.furnace.5"
      },
      {
            "bonfie.siera.liveliness.furnace.1",
            "bonfie.siera.liveliness.furnace.2",
            "bonfie.siera.liveliness.furnace.3",
            "bonfie.siera.liveliness.furnace.4",
            "bonfie.siera.liveliness.furnace.5"
      },
      {
            "bonfie.femmi.liveliness.furnace.1",
            "bonfie.femmi.liveliness.furnace.2",
            "bonfie.femmi.liveliness.furnace.3",
            "bonfie.femmi.liveliness.furnace.4",
            "bonfie.femmi.liveliness.furnace.5"
      },
      {
            "bonfie.makima.liveliness.furnace.1",
            "bonfie.makima.liveliness.furnace.2",
            "bonfie.makima.liveliness.furnace.3",
            "bonfie.makima.liveliness.furnace.4",
            "bonfie.makima.liveliness.furnace.5"
      },
      {"bonfie.mob.nyx.ambient.furnace"},
      {"bonfie.mob.skelliga.ambient.furnace"},
      {"bonfie.mob.kaboom.ambient.furnace"}
   };
   private static final int CAT_CAMPFIRE = 4;
   private static final int FOOD_SWEET = 3;
   private static final double HOME_FAR_SQ = 1600.0;
   private static final int LISTEN_MOOD_TICKS = 100;
   private static final int SURF_SNOW = 1;
   private static final int CAVE_ENTER_TICKS = 2400;
   private static final int CAT_OFFER = 11;
   private static final int GEAR_TRIDENT = 2;
   private static final String[][] GIFT_RABBIT_DISC_LINES = new String[][]{
      {"bonfie.liveliness.gift_disc.rabbit.1", "bonfie.liveliness.gift_disc.rabbit.2", "bonfie.liveliness.gift_disc.rabbit.3"}
   };
   private static final String[][] DISC_LINES = new String[][]{
      {"bonfie.liveliness_reactions.325", "bonfie.liveliness_reactions.326", "bonfie.liveliness_reactions.327"},
      {"bonfie.liveliness_reactions.328", "bonfie.liveliness_reactions.329", "bonfie.liveliness_reactions.330"},
      {"bonfie.liveliness_reactions.331", "bonfie.liveliness_reactions.332", "bonfie.liveliness_reactions.333"},
      {"bonfie.liveliness_reactions.334", "bonfie.liveliness_reactions.335", "bonfie.liveliness_reactions.336"},
      {"bonfie.liveliness_reactions.608", "bonfie.liveliness_reactions.609", "bonfie.liveliness_reactions.610"},
      {"bonfie.elora.liveliness.disc.1", "bonfie.elora.liveliness.disc.2", "bonfie.elora.liveliness.disc.3"},
      {"bonfie.lucia.liveliness.disc.1", "bonfie.lucia.liveliness.disc.2", "bonfie.lucia.liveliness.disc.3"},
      {"bonfie.rubie.liveliness.disc.1", "bonfie.rubie.liveliness.disc.2", "bonfie.rubie.liveliness.disc.3"},
      {"bonfie.goldie.liveliness.disc.1", "bonfie.goldie.liveliness.disc.2", "bonfie.goldie.liveliness.disc.3"},
      {"bonfie.malo.liveliness.disc.1", "bonfie.malo.liveliness.disc.2", "bonfie.malo.liveliness.disc.3"},
      {"bonfie.renamon.liveliness.disc.1", "bonfie.renamon.liveliness.disc.2", "bonfie.renamon.liveliness.disc.3"},
      {"bonfie.roxy.liveliness.disc.1", "bonfie.roxy.liveliness.disc.2", "bonfie.roxy.liveliness.disc.3"},
      {"bonfie.miko.liveliness.disc.1", "bonfie.miko.liveliness.disc.2", "bonfie.miko.liveliness.disc.3"},
      {"bonfie.nile.liveliness.disc.1", "bonfie.nile.liveliness.disc.2", "bonfie.nile.liveliness.disc.3"},
      {"bonfie.sammy.liveliness.disc.1", "bonfie.sammy.liveliness.disc.2", "bonfie.sammy.liveliness.disc.3"},
      {"bonfie.poppi.liveliness.disc.1", "bonfie.poppi.liveliness.disc.2", "bonfie.poppi.liveliness.disc.3"},
      {"bonfie.celestia.liveliness.disc.1", "bonfie.celestia.liveliness.disc.2", "bonfie.celestia.liveliness.disc.3"},
      {"bonfie.ballora.liveliness.disc.1", "bonfie.ballora.liveliness.disc.2", "bonfie.ballora.liveliness.disc.3"},
      {"bonfie.ffreddy.liveliness.disc.1", "bonfie.ffreddy.liveliness.disc.2", "bonfie.ffreddy.liveliness.disc.3"},
      {"bonfie.ffoxy.liveliness.disc.1", "bonfie.ffoxy.liveliness.disc.2", "bonfie.ffoxy.liveliness.disc.3"},
      {"bonfie.lolbit.liveliness.disc.1", "bonfie.lolbit.liveliness.disc.2", "bonfie.lolbit.liveliness.disc.3"},
      {"bonfie.tangle.liveliness.disc.1", "bonfie.tangle.liveliness.disc.2", "bonfie.tangle.liveliness.disc.3"},
      {"bonfie.ankha.liveliness.disc.1", "bonfie.ankha.liveliness.disc.2", "bonfie.ankha.liveliness.disc.3"},
      {"bonfie.vilma.liveliness.disc.1", "bonfie.vilma.liveliness.disc.2", "bonfie.vilma.liveliness.disc.3"},
      {"bonfie.eliza.liveliness.disc.1", "bonfie.eliza.liveliness.disc.2", "bonfie.eliza.liveliness.disc.3"},
      {"bonfie.enni.liveliness.disc.1", "bonfie.enni.liveliness.disc.2", "bonfie.enni.liveliness.disc.3"},
      {"bonfie.fluttershy.liveliness.disc.1", "bonfie.fluttershy.liveliness.disc.2", "bonfie.fluttershy.liveliness.disc.3"},
      {"bonfie.rorre.liveliness.disc.1", "bonfie.rorre.liveliness.disc.2", "bonfie.rorre.liveliness.disc.3"},
      {"bonfie.tsira.liveliness.disc.1", "bonfie.tsira.liveliness.disc.2", "bonfie.tsira.liveliness.disc.3"},
      {"bonfie.ari.liveliness.disc.1", "bonfie.ari.liveliness.disc.2", "bonfie.ari.liveliness.disc.3"},
      {"bonfie.siera.liveliness.disc.1", "bonfie.siera.liveliness.disc.2", "bonfie.siera.liveliness.disc.3"},
      {"bonfie.femmi.liveliness.disc.1", "bonfie.femmi.liveliness.disc.2", "bonfie.femmi.liveliness.disc.3"},
      {"bonfie.makima.liveliness.disc.1", "bonfie.makima.liveliness.disc.2", "bonfie.makima.liveliness.disc.3"},
      {"bonfie.mob.nyx.ambient.disc"},
      {"bonfie.mob.skelliga.ambient.disc"},
      {"bonfie.mob.kaboom.ambient.disc"}
   };
   private static final int BANNER_R = 6;
   private static final int CAT_COUNT = 20;
   private static final int FOOD_CD = 6000;
   private static final int SURF_POLISHED = 4;
   private static final int SURF_PLANKS = 3;
   private static final int SURF_SOIL = 2;
   private static final int BIOME_CD = 9600;
   private static final int CAT_ARMOR = 10;
   private static final String[][] CAVE_LINES = new String[][]{
      {
            "bonfie.liveliness_reactions.185",
            "bonfie.liveliness_reactions.186",
            "bonfie.liveliness_reactions.187",
            "bonfie.liveliness_reactions.188",
            "bonfie.liveliness_reactions.189",
            "bonfie.liveliness_reactions.190",
            "bonfie.liveliness_reactions.191"
      },
      {
            "bonfie.liveliness_reactions.192",
            "bonfie.liveliness_reactions.193",
            "bonfie.liveliness_reactions.194",
            "bonfie.liveliness_reactions.195",
            "bonfie.liveliness_reactions.196",
            "bonfie.liveliness_reactions.197",
            "bonfie.liveliness_reactions.198"
      },
      {
            "bonfie.liveliness_reactions.199",
            "bonfie.liveliness_reactions.200",
            "bonfie.liveliness_reactions.201",
            "bonfie.liveliness_reactions.202",
            "bonfie.liveliness_reactions.203",
            "bonfie.liveliness_reactions.204",
            "bonfie.liveliness_reactions.205"
      },
      {
            "bonfie.liveliness_reactions.206",
            "bonfie.liveliness_reactions.207",
            "bonfie.liveliness_reactions.208",
            "bonfie.liveliness_reactions.209",
            "bonfie.liveliness_reactions.210",
            "bonfie.liveliness_reactions.211",
            "bonfie.liveliness_reactions.212"
      },
      {
            "bonfie.liveliness_reactions.573",
            "bonfie.liveliness_reactions.574",
            "bonfie.liveliness_reactions.575",
            "bonfie.liveliness_reactions.576",
            "bonfie.liveliness_reactions.577",
            "bonfie.liveliness_reactions.578",
            "bonfie.liveliness_reactions.579"
      },
      {
            "bonfie.elora.liveliness.cave.1",
            "bonfie.elora.liveliness.cave.2",
            "bonfie.elora.liveliness.cave.3",
            "bonfie.elora.liveliness.cave.4",
            "bonfie.elora.liveliness.cave.5",
            "bonfie.elora.liveliness.cave.6",
            "bonfie.elora.liveliness.cave.7"
      },
      {
            "bonfie.lucia.liveliness.cave.1",
            "bonfie.lucia.liveliness.cave.2",
            "bonfie.lucia.liveliness.cave.3",
            "bonfie.lucia.liveliness.cave.4",
            "bonfie.lucia.liveliness.cave.5",
            "bonfie.lucia.liveliness.cave.6",
            "bonfie.lucia.liveliness.cave.7"
      },
      {
            "bonfie.rubie.liveliness.cave.1",
            "bonfie.rubie.liveliness.cave.2",
            "bonfie.rubie.liveliness.cave.3",
            "bonfie.rubie.liveliness.cave.4",
            "bonfie.rubie.liveliness.cave.5",
            "bonfie.rubie.liveliness.cave.6",
            "bonfie.rubie.liveliness.cave.7"
      },
      {
            "bonfie.goldie.liveliness.cave.1",
            "bonfie.goldie.liveliness.cave.2",
            "bonfie.goldie.liveliness.cave.3",
            "bonfie.goldie.liveliness.cave.4",
            "bonfie.goldie.liveliness.cave.5",
            "bonfie.goldie.liveliness.cave.6",
            "bonfie.goldie.liveliness.cave.7"
      },
      {
            "bonfie.malo.liveliness.cave.1",
            "bonfie.malo.liveliness.cave.2",
            "bonfie.malo.liveliness.cave.3",
            "bonfie.malo.liveliness.cave.4",
            "bonfie.malo.liveliness.cave.5",
            "bonfie.malo.liveliness.cave.6",
            "bonfie.malo.liveliness.cave.7"
      },
      {
            "bonfie.renamon.liveliness.cave.1",
            "bonfie.renamon.liveliness.cave.2",
            "bonfie.renamon.liveliness.cave.3",
            "bonfie.renamon.liveliness.cave.4",
            "bonfie.renamon.liveliness.cave.5",
            "bonfie.renamon.liveliness.cave.6",
            "bonfie.renamon.liveliness.cave.7"
      },
      {
            "bonfie.roxy.liveliness.cave.1",
            "bonfie.roxy.liveliness.cave.2",
            "bonfie.roxy.liveliness.cave.3",
            "bonfie.roxy.liveliness.cave.4",
            "bonfie.roxy.liveliness.cave.5",
            "bonfie.roxy.liveliness.cave.6",
            "bonfie.roxy.liveliness.cave.7"
      },
      {
            "bonfie.miko.liveliness.cave.1",
            "bonfie.miko.liveliness.cave.2",
            "bonfie.miko.liveliness.cave.3",
            "bonfie.miko.liveliness.cave.4",
            "bonfie.miko.liveliness.cave.5",
            "bonfie.miko.liveliness.cave.6",
            "bonfie.miko.liveliness.cave.7"
      },
      {
            "bonfie.nile.liveliness.cave.1",
            "bonfie.nile.liveliness.cave.2",
            "bonfie.nile.liveliness.cave.3",
            "bonfie.nile.liveliness.cave.4",
            "bonfie.nile.liveliness.cave.5",
            "bonfie.nile.liveliness.cave.6",
            "bonfie.nile.liveliness.cave.7"
      },
      {
            "bonfie.sammy.liveliness.cave.1",
            "bonfie.sammy.liveliness.cave.2",
            "bonfie.sammy.liveliness.cave.3",
            "bonfie.sammy.liveliness.cave.4",
            "bonfie.sammy.liveliness.cave.5",
            "bonfie.sammy.liveliness.cave.6",
            "bonfie.sammy.liveliness.cave.7"
      },
      {
            "bonfie.poppi.liveliness.cave.1",
            "bonfie.poppi.liveliness.cave.2",
            "bonfie.poppi.liveliness.cave.3",
            "bonfie.poppi.liveliness.cave.4",
            "bonfie.poppi.liveliness.cave.5",
            "bonfie.poppi.liveliness.cave.6",
            "bonfie.poppi.liveliness.cave.7"
      },
      {
            "bonfie.celestia.liveliness.cave.1",
            "bonfie.celestia.liveliness.cave.2",
            "bonfie.celestia.liveliness.cave.3",
            "bonfie.celestia.liveliness.cave.4",
            "bonfie.celestia.liveliness.cave.5",
            "bonfie.celestia.liveliness.cave.6",
            "bonfie.celestia.liveliness.cave.7"
      },
      {
            "bonfie.ballora.liveliness.cave.1",
            "bonfie.ballora.liveliness.cave.2",
            "bonfie.ballora.liveliness.cave.3",
            "bonfie.ballora.liveliness.cave.4",
            "bonfie.ballora.liveliness.cave.5",
            "bonfie.ballora.liveliness.cave.6",
            "bonfie.ballora.liveliness.cave.7"
      },
      {
            "bonfie.ffreddy.liveliness.cave.1",
            "bonfie.ffreddy.liveliness.cave.2",
            "bonfie.ffreddy.liveliness.cave.3",
            "bonfie.ffreddy.liveliness.cave.4",
            "bonfie.ffreddy.liveliness.cave.5",
            "bonfie.ffreddy.liveliness.cave.6",
            "bonfie.ffreddy.liveliness.cave.7"
      },
      {
            "bonfie.ffoxy.liveliness.cave.1",
            "bonfie.ffoxy.liveliness.cave.2",
            "bonfie.ffoxy.liveliness.cave.3",
            "bonfie.ffoxy.liveliness.cave.4",
            "bonfie.ffoxy.liveliness.cave.5",
            "bonfie.ffoxy.liveliness.cave.6",
            "bonfie.ffoxy.liveliness.cave.7"
      },
      {
            "bonfie.lolbit.liveliness.cave.1",
            "bonfie.lolbit.liveliness.cave.2",
            "bonfie.lolbit.liveliness.cave.3",
            "bonfie.lolbit.liveliness.cave.4",
            "bonfie.lolbit.liveliness.cave.5",
            "bonfie.lolbit.liveliness.cave.6",
            "bonfie.lolbit.liveliness.cave.7"
      },
      {
            "bonfie.tangle.liveliness.cave.1",
            "bonfie.tangle.liveliness.cave.2",
            "bonfie.tangle.liveliness.cave.3",
            "bonfie.tangle.liveliness.cave.4",
            "bonfie.tangle.liveliness.cave.5",
            "bonfie.tangle.liveliness.cave.6",
            "bonfie.tangle.liveliness.cave.7"
      },
      {
            "bonfie.ankha.liveliness.cave.1",
            "bonfie.ankha.liveliness.cave.2",
            "bonfie.ankha.liveliness.cave.3",
            "bonfie.ankha.liveliness.cave.4",
            "bonfie.ankha.liveliness.cave.5",
            "bonfie.ankha.liveliness.cave.6",
            "bonfie.ankha.liveliness.cave.7"
      },
      {
            "bonfie.vilma.liveliness.cave.1",
            "bonfie.vilma.liveliness.cave.2",
            "bonfie.vilma.liveliness.cave.3",
            "bonfie.vilma.liveliness.cave.4",
            "bonfie.vilma.liveliness.cave.5",
            "bonfie.vilma.liveliness.cave.6",
            "bonfie.vilma.liveliness.cave.7"
      },
      {
            "bonfie.eliza.liveliness.cave.1",
            "bonfie.eliza.liveliness.cave.2",
            "bonfie.eliza.liveliness.cave.3",
            "bonfie.eliza.liveliness.cave.4",
            "bonfie.eliza.liveliness.cave.5",
            "bonfie.eliza.liveliness.cave.6",
            "bonfie.eliza.liveliness.cave.7"
      },
      {
            "bonfie.enni.liveliness.cave.1",
            "bonfie.enni.liveliness.cave.2",
            "bonfie.enni.liveliness.cave.3",
            "bonfie.enni.liveliness.cave.4",
            "bonfie.enni.liveliness.cave.5",
            "bonfie.enni.liveliness.cave.6",
            "bonfie.enni.liveliness.cave.7"
      },
      {
            "bonfie.fluttershy.liveliness.cave.1",
            "bonfie.fluttershy.liveliness.cave.2",
            "bonfie.fluttershy.liveliness.cave.3",
            "bonfie.fluttershy.liveliness.cave.4",
            "bonfie.fluttershy.liveliness.cave.5",
            "bonfie.fluttershy.liveliness.cave.6",
            "bonfie.fluttershy.liveliness.cave.7"
      },
      {
            "bonfie.rorre.liveliness.cave.1",
            "bonfie.rorre.liveliness.cave.2",
            "bonfie.rorre.liveliness.cave.3",
            "bonfie.rorre.liveliness.cave.4",
            "bonfie.rorre.liveliness.cave.5",
            "bonfie.rorre.liveliness.cave.6",
            "bonfie.rorre.liveliness.cave.7"
      },
      {
            "bonfie.tsira.liveliness.cave.1",
            "bonfie.tsira.liveliness.cave.2",
            "bonfie.tsira.liveliness.cave.3",
            "bonfie.tsira.liveliness.cave.4",
            "bonfie.tsira.liveliness.cave.5",
            "bonfie.tsira.liveliness.cave.6",
            "bonfie.tsira.liveliness.cave.7"
      },
      {
            "bonfie.ari.liveliness.cave.1",
            "bonfie.ari.liveliness.cave.2",
            "bonfie.ari.liveliness.cave.3",
            "bonfie.ari.liveliness.cave.4",
            "bonfie.ari.liveliness.cave.5",
            "bonfie.ari.liveliness.cave.6",
            "bonfie.ari.liveliness.cave.7"
      },
      {
            "bonfie.siera.liveliness.cave.1",
            "bonfie.siera.liveliness.cave.2",
            "bonfie.siera.liveliness.cave.3",
            "bonfie.siera.liveliness.cave.4",
            "bonfie.siera.liveliness.cave.5",
            "bonfie.siera.liveliness.cave.6",
            "bonfie.siera.liveliness.cave.7"
      },
      {
            "bonfie.femmi.liveliness.cave.1",
            "bonfie.femmi.liveliness.cave.2",
            "bonfie.femmi.liveliness.cave.3",
            "bonfie.femmi.liveliness.cave.4",
            "bonfie.femmi.liveliness.cave.5",
            "bonfie.femmi.liveliness.cave.6",
            "bonfie.femmi.liveliness.cave.7"
      },
      {
            "bonfie.makima.liveliness.cave.1",
            "bonfie.makima.liveliness.cave.2",
            "bonfie.makima.liveliness.cave.3",
            "bonfie.makima.liveliness.cave.4",
            "bonfie.makima.liveliness.cave.5",
            "bonfie.makima.liveliness.cave.6",
            "bonfie.makima.liveliness.cave.7"
      },
      {"bonfie.mob.nyx.ambient.cave"},
      {"bonfie.mob.skelliga.ambient.cave"},
      {"bonfie.mob.kaboom.ambient.cave"}
   };
   private static final int CAT_SURFACE = 5;
   private static final String[][] GIFT_HEART_DISC_LINES = new String[][]{
      {"bonfie.liveliness.gift_disc.heart.1", "bonfie.liveliness.gift_disc.heart.2", "bonfie.liveliness.gift_disc.heart.3"}
   };
   private static final String[][] OVERWORLD_LINES = new String[][]{
      {"bonfie.react.overworld.bonfie.1", "bonfie.react.overworld.bonfie.2", "bonfie.react.overworld.bonfie.3"},
      {"bonfie.react.overworld.chiku.1", "bonfie.react.overworld.chiku.2", "bonfie.react.overworld.chiku.3"},
      {"bonfie.react.overworld.fexa.1", "bonfie.react.overworld.fexa.2", "bonfie.react.overworld.fexa.3"},
      {"bonfie.react.overworld.frenni.1", "bonfie.react.overworld.frenni.2", "bonfie.react.overworld.frenni.3"},
      {"bonfie.liveliness_reactions.563", "bonfie.liveliness_reactions.564", "bonfie.liveliness_reactions.565"},
      {"bonfie.elora.liveliness.overworld.1", "bonfie.elora.liveliness.overworld.2", "bonfie.elora.liveliness.overworld.3"},
      {"bonfie.lucia.liveliness.overworld.1", "bonfie.lucia.liveliness.overworld.2", "bonfie.lucia.liveliness.overworld.3"},
      {"bonfie.rubie.liveliness.overworld.1", "bonfie.rubie.liveliness.overworld.2", "bonfie.rubie.liveliness.overworld.3"},
      {"bonfie.goldie.liveliness.overworld.1", "bonfie.goldie.liveliness.overworld.2", "bonfie.goldie.liveliness.overworld.3"},
      {"bonfie.malo.liveliness.overworld.1", "bonfie.malo.liveliness.overworld.2", "bonfie.malo.liveliness.overworld.3"},
      {"bonfie.renamon.liveliness.overworld.1", "bonfie.renamon.liveliness.overworld.2", "bonfie.renamon.liveliness.overworld.3"},
      {"bonfie.roxy.liveliness.overworld.1", "bonfie.roxy.liveliness.overworld.2", "bonfie.roxy.liveliness.overworld.3"},
      {"bonfie.miko.liveliness.overworld.1", "bonfie.miko.liveliness.overworld.2", "bonfie.miko.liveliness.overworld.3"},
      {"bonfie.nile.liveliness.overworld.1", "bonfie.nile.liveliness.overworld.2", "bonfie.nile.liveliness.overworld.3"},
      {"bonfie.sammy.liveliness.overworld.1", "bonfie.sammy.liveliness.overworld.2", "bonfie.sammy.liveliness.overworld.3"},
      {"bonfie.poppi.liveliness.overworld.1", "bonfie.poppi.liveliness.overworld.2", "bonfie.poppi.liveliness.overworld.3"},
      {"bonfie.celestia.liveliness.overworld.1", "bonfie.celestia.liveliness.overworld.2", "bonfie.celestia.liveliness.overworld.3"},
      {"bonfie.ballora.liveliness.overworld.1", "bonfie.ballora.liveliness.overworld.2", "bonfie.ballora.liveliness.overworld.3"},
      {"bonfie.ffreddy.liveliness.overworld.1", "bonfie.ffreddy.liveliness.overworld.2", "bonfie.ffreddy.liveliness.overworld.3"},
      {"bonfie.ffoxy.liveliness.overworld.1", "bonfie.ffoxy.liveliness.overworld.2", "bonfie.ffoxy.liveliness.overworld.3"},
      {"bonfie.lolbit.liveliness.overworld.1", "bonfie.lolbit.liveliness.overworld.2", "bonfie.lolbit.liveliness.overworld.3"},
      {"bonfie.tangle.liveliness.overworld.1", "bonfie.tangle.liveliness.overworld.2", "bonfie.tangle.liveliness.overworld.3"},
      {"bonfie.ankha.liveliness.overworld.1", "bonfie.ankha.liveliness.overworld.2", "bonfie.ankha.liveliness.overworld.3"},
      {"bonfie.vilma.liveliness.overworld.1", "bonfie.vilma.liveliness.overworld.2", "bonfie.vilma.liveliness.overworld.3"},
      {"bonfie.eliza.liveliness.overworld.1", "bonfie.eliza.liveliness.overworld.2", "bonfie.eliza.liveliness.overworld.3"},
      {"bonfie.enni.liveliness.overworld.1", "bonfie.enni.liveliness.overworld.2", "bonfie.enni.liveliness.overworld.3"},
      {"bonfie.fluttershy.liveliness.overworld.1", "bonfie.fluttershy.liveliness.overworld.2", "bonfie.fluttershy.liveliness.overworld.3"},
      {"bonfie.rorre.liveliness.overworld.1", "bonfie.rorre.liveliness.overworld.2", "bonfie.rorre.liveliness.overworld.3"},
      {"bonfie.tsira.liveliness.overworld.1", "bonfie.tsira.liveliness.overworld.2", "bonfie.tsira.liveliness.overworld.3"},
      {"bonfie.ari.liveliness.overworld.1", "bonfie.ari.liveliness.overworld.2", "bonfie.ari.liveliness.overworld.3"},
      {"bonfie.siera.liveliness.overworld.1", "bonfie.siera.liveliness.overworld.2", "bonfie.siera.liveliness.overworld.3"},
      {"bonfie.femmi.liveliness.overworld.1", "bonfie.femmi.liveliness.overworld.2", "bonfie.femmi.liveliness.overworld.3"},
      {"bonfie.makima.liveliness.overworld.1", "bonfie.makima.liveliness.overworld.2", "bonfie.makima.liveliness.overworld.3"},
      {"bonfie.mob.nyx.ambient.overworld"},
      {"bonfie.mob.skelliga.ambient.overworld"},
      {"bonfie.mob.kaboom.ambient.overworld"}
   };
   private static final double HOME_NEAR_SQ = 144.0;
   private static final int CAT_CHEST = 0;
   private static final int CAT_ANVIL = 3;
   private static final String[][] BEACON_LINES = new String[][]{
      {"bonfie.liveliness_reactions.265", "bonfie.liveliness_reactions.266", "bonfie.liveliness_reactions.267"},
      {"bonfie.liveliness_reactions.268", "bonfie.liveliness_reactions.269", "bonfie.liveliness_reactions.270"},
      {"bonfie.liveliness_reactions.271", "bonfie.liveliness_reactions.272", "bonfie.liveliness_reactions.273"},
      {"bonfie.liveliness_reactions.274", "bonfie.liveliness_reactions.275", "bonfie.liveliness_reactions.276"},
      {"bonfie.liveliness_reactions.593", "bonfie.liveliness_reactions.594", "bonfie.liveliness_reactions.595"},
      {"bonfie.elora.liveliness.beacon.1", "bonfie.elora.liveliness.beacon.2", "bonfie.elora.liveliness.beacon.3"},
      {"bonfie.lucia.liveliness.beacon.1", "bonfie.lucia.liveliness.beacon.2", "bonfie.lucia.liveliness.beacon.3"},
      {"bonfie.rubie.liveliness.beacon.1", "bonfie.rubie.liveliness.beacon.2", "bonfie.rubie.liveliness.beacon.3"},
      {"bonfie.goldie.liveliness.beacon.1", "bonfie.goldie.liveliness.beacon.2", "bonfie.goldie.liveliness.beacon.3"},
      {"bonfie.malo.liveliness.beacon.1", "bonfie.malo.liveliness.beacon.2", "bonfie.malo.liveliness.beacon.3"},
      {"bonfie.renamon.liveliness.beacon.1", "bonfie.renamon.liveliness.beacon.2", "bonfie.renamon.liveliness.beacon.3"},
      {"bonfie.roxy.liveliness.beacon.1", "bonfie.roxy.liveliness.beacon.2", "bonfie.roxy.liveliness.beacon.3"},
      {"bonfie.miko.liveliness.beacon.1", "bonfie.miko.liveliness.beacon.2", "bonfie.miko.liveliness.beacon.3"},
      {"bonfie.nile.liveliness.beacon.1", "bonfie.nile.liveliness.beacon.2", "bonfie.nile.liveliness.beacon.3"},
      {"bonfie.sammy.liveliness.beacon.1", "bonfie.sammy.liveliness.beacon.2", "bonfie.sammy.liveliness.beacon.3"},
      {"bonfie.poppi.liveliness.beacon.1", "bonfie.poppi.liveliness.beacon.2", "bonfie.poppi.liveliness.beacon.3"},
      {"bonfie.celestia.liveliness.beacon.1", "bonfie.celestia.liveliness.beacon.2", "bonfie.celestia.liveliness.beacon.3"},
      {"bonfie.ballora.liveliness.beacon.1", "bonfie.ballora.liveliness.beacon.2", "bonfie.ballora.liveliness.beacon.3"},
      {"bonfie.ffreddy.liveliness.beacon.1", "bonfie.ffreddy.liveliness.beacon.2", "bonfie.ffreddy.liveliness.beacon.3"},
      {"bonfie.ffoxy.liveliness.beacon.1", "bonfie.ffoxy.liveliness.beacon.2", "bonfie.ffoxy.liveliness.beacon.3"},
      {"bonfie.lolbit.liveliness.beacon.1", "bonfie.lolbit.liveliness.beacon.2", "bonfie.lolbit.liveliness.beacon.3"},
      {"bonfie.tangle.liveliness.beacon.1", "bonfie.tangle.liveliness.beacon.2", "bonfie.tangle.liveliness.beacon.3"},
      {"bonfie.ankha.liveliness.beacon.1", "bonfie.ankha.liveliness.beacon.2", "bonfie.ankha.liveliness.beacon.3"},
      {"bonfie.vilma.liveliness.beacon.1", "bonfie.vilma.liveliness.beacon.2", "bonfie.vilma.liveliness.beacon.3"},
      {"bonfie.eliza.liveliness.beacon.1", "bonfie.eliza.liveliness.beacon.2", "bonfie.eliza.liveliness.beacon.3"},
      {"bonfie.enni.liveliness.beacon.1", "bonfie.enni.liveliness.beacon.2", "bonfie.enni.liveliness.beacon.3"},
      {"bonfie.fluttershy.liveliness.beacon.1", "bonfie.fluttershy.liveliness.beacon.2", "bonfie.fluttershy.liveliness.beacon.3"},
      {"bonfie.rorre.liveliness.beacon.1", "bonfie.rorre.liveliness.beacon.2", "bonfie.rorre.liveliness.beacon.3"},
      {"bonfie.tsira.liveliness.beacon.1", "bonfie.tsira.liveliness.beacon.2", "bonfie.tsira.liveliness.beacon.3"},
      {"bonfie.ari.liveliness.beacon.1", "bonfie.ari.liveliness.beacon.2", "bonfie.ari.liveliness.beacon.3"},
      {"bonfie.siera.liveliness.beacon.1", "bonfie.siera.liveliness.beacon.2", "bonfie.siera.liveliness.beacon.3"},
      {"bonfie.femmi.liveliness.beacon.1", "bonfie.femmi.liveliness.beacon.2", "bonfie.femmi.liveliness.beacon.3"},
      {"bonfie.makima.liveliness.beacon.1", "bonfie.makima.liveliness.beacon.2", "bonfie.makima.liveliness.beacon.3"},
      {"bonfie.mob.nyx.ambient.beacon"},
      {"bonfie.mob.skelliga.ambient.beacon"},
      {"bonfie.mob.kaboom.ambient.beacon"}
   };
   private static final int CAT_BEACON = 9;
   private static final Map<MinecraftServer, Map<UUID, Long>> OWNER_OFFERS = new WeakHashMap<>();
   private static final int MEMORY_CD = 36000;
   private static final int CAT_MEMORY = 18;
   private static final int BANNER_CD = 12000;
   private static final int CAT_PEACEFUL = 6;
   private static final int CAT_FURNACE = 1;
   private static final int OFFER_IDLE_TICKS = 14400;
   private static final String[][] DISC_FAV_LINES = new String[][]{
      {"bonfie.liveliness_reactions.337", "bonfie.liveliness_reactions.338", "bonfie.liveliness_reactions.339"},
      {"bonfie.liveliness_reactions.340", "bonfie.liveliness_reactions.341", "bonfie.liveliness_reactions.342"},
      {"bonfie.liveliness_reactions.343", "bonfie.liveliness_reactions.344", "bonfie.liveliness_reactions.345"},
      {"bonfie.liveliness_reactions.346", "bonfie.liveliness_reactions.347", "bonfie.liveliness_reactions.348"},
      {"bonfie.liveliness_reactions.611", "bonfie.liveliness_reactions.612", "bonfie.liveliness_reactions.613"},
      {"bonfie.elora.liveliness.disc_fav.1", "bonfie.elora.liveliness.disc_fav.2", "bonfie.elora.liveliness.disc_fav.3"},
      {"bonfie.lucia.liveliness.disc_fav.1", "bonfie.lucia.liveliness.disc_fav.2", "bonfie.lucia.liveliness.disc_fav.3"},
      {"bonfie.rubie.liveliness.disc_fav.1", "bonfie.rubie.liveliness.disc_fav.2", "bonfie.rubie.liveliness.disc_fav.3"},
      {"bonfie.goldie.liveliness.disc_fav.1", "bonfie.goldie.liveliness.disc_fav.2", "bonfie.goldie.liveliness.disc_fav.3"},
      {"bonfie.malo.liveliness.disc_fav.1", "bonfie.malo.liveliness.disc_fav.2", "bonfie.malo.liveliness.disc_fav.3"},
      {"bonfie.renamon.liveliness.disc_fav.1", "bonfie.renamon.liveliness.disc_fav.2", "bonfie.renamon.liveliness.disc_fav.3"},
      {"bonfie.roxy.liveliness.disc_fav.1", "bonfie.roxy.liveliness.disc_fav.2", "bonfie.roxy.liveliness.disc_fav.3"},
      {"bonfie.miko.liveliness.disc_fav.1", "bonfie.miko.liveliness.disc_fav.2", "bonfie.miko.liveliness.disc_fav.3"},
      {"bonfie.nile.liveliness.disc_fav.1", "bonfie.nile.liveliness.disc_fav.2", "bonfie.nile.liveliness.disc_fav.3"},
      {"bonfie.sammy.liveliness.disc_fav.1", "bonfie.sammy.liveliness.disc_fav.2", "bonfie.sammy.liveliness.disc_fav.3"},
      {"bonfie.poppi.liveliness.disc_fav.1", "bonfie.poppi.liveliness.disc_fav.2", "bonfie.poppi.liveliness.disc_fav.3"},
      {"bonfie.celestia.liveliness.disc_fav.1", "bonfie.celestia.liveliness.disc_fav.2", "bonfie.celestia.liveliness.disc_fav.3"},
      {"bonfie.ballora.liveliness.disc_fav.1", "bonfie.ballora.liveliness.disc_fav.2", "bonfie.ballora.liveliness.disc_fav.3"},
      {"bonfie.ffreddy.liveliness.disc_fav.1", "bonfie.ffreddy.liveliness.disc_fav.2", "bonfie.ffreddy.liveliness.disc_fav.3"},
      {"bonfie.ffoxy.liveliness.disc_fav.1", "bonfie.ffoxy.liveliness.disc_fav.2", "bonfie.ffoxy.liveliness.disc_fav.3"},
      {"bonfie.lolbit.liveliness.disc_fav.1", "bonfie.lolbit.liveliness.disc_fav.2", "bonfie.lolbit.liveliness.disc_fav.3"},
      {"bonfie.tangle.liveliness.disc_fav.1", "bonfie.tangle.liveliness.disc_fav.2", "bonfie.tangle.liveliness.disc_fav.3"},
      {"bonfie.ankha.liveliness.disc_fav.1", "bonfie.ankha.liveliness.disc_fav.2", "bonfie.ankha.liveliness.disc_fav.3"},
      {"bonfie.vilma.liveliness.disc_fav.1", "bonfie.vilma.liveliness.disc_fav.2", "bonfie.vilma.liveliness.disc_fav.3"},
      {"bonfie.eliza.liveliness.disc_fav.1", "bonfie.eliza.liveliness.disc_fav.2", "bonfie.eliza.liveliness.disc_fav.3"},
      {"bonfie.enni.liveliness.disc_fav.1", "bonfie.enni.liveliness.disc_fav.2", "bonfie.enni.liveliness.disc_fav.3"},
      {"bonfie.fluttershy.liveliness.disc_fav.1", "bonfie.fluttershy.liveliness.disc_fav.2", "bonfie.fluttershy.liveliness.disc_fav.3"},
      {"bonfie.rorre.liveliness.disc_fav.1", "bonfie.rorre.liveliness.disc_fav.2", "bonfie.rorre.liveliness.disc_fav.3"},
      {"bonfie.tsira.liveliness.disc_fav.1", "bonfie.tsira.liveliness.disc_fav.2", "bonfie.tsira.liveliness.disc_fav.3"},
      {"bonfie.ari.liveliness.disc_fav.1", "bonfie.ari.liveliness.disc_fav.2", "bonfie.ari.liveliness.disc_fav.3"},
      {"bonfie.siera.liveliness.disc_fav.1", "bonfie.siera.liveliness.disc_fav.2", "bonfie.siera.liveliness.disc_fav.3"},
      {"bonfie.femmi.liveliness.disc_fav.1", "bonfie.femmi.liveliness.disc_fav.2", "bonfie.femmi.liveliness.disc_fav.3"},
      {"bonfie.makima.liveliness.disc_fav.1", "bonfie.makima.liveliness.disc_fav.2", "bonfie.makima.liveliness.disc_fav.3"},
      {"bonfie.mob.nyx.ambient.disc_fav"},
      {"bonfie.mob.skelliga.ambient.disc_fav"},
      {"bonfie.mob.kaboom.ambient.disc_fav"}
   };
   private static final int ARMOR_CD = 12000;
   private static final int DISC_CD = 300;
   private static final int CAT_CRAFT = 2;
   private static final String[][] RAID_WIN_LINES = new String[][]{
      {"bonfie.liveliness_reactions.253", "bonfie.liveliness_reactions.254", "bonfie.liveliness_reactions.255"},
      {"bonfie.liveliness_reactions.256", "bonfie.liveliness_reactions.257", "bonfie.liveliness_reactions.258"},
      {"bonfie.liveliness_reactions.259", "bonfie.liveliness_reactions.260", "bonfie.liveliness_reactions.261"},
      {"bonfie.liveliness_reactions.262", "bonfie.liveliness_reactions.263", "bonfie.liveliness_reactions.264"},
      {"bonfie.liveliness_reactions.590", "bonfie.liveliness_reactions.591", "bonfie.liveliness_reactions.592"},
      {"bonfie.elora.liveliness.raid_win.1", "bonfie.elora.liveliness.raid_win.2", "bonfie.elora.liveliness.raid_win.3"},
      {"bonfie.lucia.liveliness.raid_win.1", "bonfie.lucia.liveliness.raid_win.2", "bonfie.lucia.liveliness.raid_win.3"},
      {"bonfie.rubie.liveliness.raid_win.1", "bonfie.rubie.liveliness.raid_win.2", "bonfie.rubie.liveliness.raid_win.3"},
      {"bonfie.goldie.liveliness.raid_win.1", "bonfie.goldie.liveliness.raid_win.2", "bonfie.goldie.liveliness.raid_win.3"},
      {"bonfie.malo.liveliness.raid_win.1", "bonfie.malo.liveliness.raid_win.2", "bonfie.malo.liveliness.raid_win.3"},
      {"bonfie.renamon.liveliness.raid_win.1", "bonfie.renamon.liveliness.raid_win.2", "bonfie.renamon.liveliness.raid_win.3"},
      {"bonfie.roxy.liveliness.raid_win.1", "bonfie.roxy.liveliness.raid_win.2", "bonfie.roxy.liveliness.raid_win.3"},
      {"bonfie.miko.liveliness.raid_win.1", "bonfie.miko.liveliness.raid_win.2", "bonfie.miko.liveliness.raid_win.3"},
      {"bonfie.nile.liveliness.raid_win.1", "bonfie.nile.liveliness.raid_win.2", "bonfie.nile.liveliness.raid_win.3"},
      {"bonfie.sammy.liveliness.raid_win.1", "bonfie.sammy.liveliness.raid_win.2", "bonfie.sammy.liveliness.raid_win.3"},
      {"bonfie.poppi.liveliness.raid_win.1", "bonfie.poppi.liveliness.raid_win.2", "bonfie.poppi.liveliness.raid_win.3"},
      {"bonfie.celestia.liveliness.raid_win.1", "bonfie.celestia.liveliness.raid_win.2", "bonfie.celestia.liveliness.raid_win.3"},
      {"bonfie.ballora.liveliness.raid_win.1", "bonfie.ballora.liveliness.raid_win.2", "bonfie.ballora.liveliness.raid_win.3"},
      {"bonfie.ffreddy.liveliness.raid_win.1", "bonfie.ffreddy.liveliness.raid_win.2", "bonfie.ffreddy.liveliness.raid_win.3"},
      {"bonfie.ffoxy.liveliness.raid_win.1", "bonfie.ffoxy.liveliness.raid_win.2", "bonfie.ffoxy.liveliness.raid_win.3"},
      {"bonfie.lolbit.liveliness.raid_win.1", "bonfie.lolbit.liveliness.raid_win.2", "bonfie.lolbit.liveliness.raid_win.3"},
      {"bonfie.tangle.liveliness.raid_win.1", "bonfie.tangle.liveliness.raid_win.2", "bonfie.tangle.liveliness.raid_win.3"},
      {"bonfie.ankha.liveliness.raid_win.1", "bonfie.ankha.liveliness.raid_win.2", "bonfie.ankha.liveliness.raid_win.3"},
      {"bonfie.vilma.liveliness.raid_win.1", "bonfie.vilma.liveliness.raid_win.2", "bonfie.vilma.liveliness.raid_win.3"},
      {"bonfie.eliza.liveliness.raid_win.1", "bonfie.eliza.liveliness.raid_win.2", "bonfie.eliza.liveliness.raid_win.3"},
      {"bonfie.enni.liveliness.raid_win.1", "bonfie.enni.liveliness.raid_win.2", "bonfie.enni.liveliness.raid_win.3"},
      {"bonfie.fluttershy.liveliness.raid_win.1", "bonfie.fluttershy.liveliness.raid_win.2", "bonfie.fluttershy.liveliness.raid_win.3"},
      {"bonfie.rorre.liveliness.raid_win.1", "bonfie.rorre.liveliness.raid_win.2", "bonfie.rorre.liveliness.raid_win.3"},
      {"bonfie.tsira.liveliness.raid_win.1", "bonfie.tsira.liveliness.raid_win.2", "bonfie.tsira.liveliness.raid_win.3"},
      {"bonfie.ari.liveliness.raid_win.1", "bonfie.ari.liveliness.raid_win.2", "bonfie.ari.liveliness.raid_win.3"},
      {"bonfie.siera.liveliness.raid_win.1", "bonfie.siera.liveliness.raid_win.2", "bonfie.siera.liveliness.raid_win.3"},
      {"bonfie.femmi.liveliness.raid_win.1", "bonfie.femmi.liveliness.raid_win.2", "bonfie.femmi.liveliness.raid_win.3"},
      {"bonfie.makima.liveliness.raid_win.1", "bonfie.makima.liveliness.raid_win.2", "bonfie.makima.liveliness.raid_win.3"},
      {"bonfie.mob.nyx.ambient.raid_win"},
      {"bonfie.mob.skelliga.ambient.raid_win"},
      {"bonfie.mob.kaboom.ambient.raid_win"}
   };
   private static final int ARMOR_NETHERITE = 3;

   private static void checkArmor(GirlEntity girl, class_1657 owner, long now) {
      if (ready(girl.method_5667(), 10, now)) {
         if (girl.method_6051().method_43048(3) == 0) {
            int var4 = bestArmorTier(owner);
            if (var4 > 0) {
               int var5 = var4 <= 2 ? 0 : (var4 == 3 ? 1 : (var4 == 4 ? 2 : 3));
               tryReact(girl, 10, 12000, ARMOR_LINES[var5], now);
            }
         }
      }
   }

   private static void checkPlayerDeaths(GirlEntity girl, class_1657 owner) {
      if (owner instanceof class_3222 var2) {
         int var3 = var2.method_14248().method_15025(class_3468.field_15419.method_14956(class_3468.field_15421));
         int var4 = girl.getPlayerDeathsSeen();
         if (var4 < 0) {
            girl.setPlayerDeathsSeen(var3);
         } else if (var3 > var4) {
            girl.setPlayerDeathsSeen(var3);
            if (!zQ.killedOwner(girl, owner)) {
               girl.remember(MemoryKind.PLAYER_DEATH);
               if (deathVoiceSlot(var2, var3, girl)) {
                  String var5 = "bonfie.react.death." + ci.girlId(girl) + ".";
                  String[] var6 = new String[]{var5 + "1", var5 + "2", var5 + "3"};
                  girl.sayTo(owner, co.pick(girl, "react/death", var6), SpeechPriority.URGENT, "react/death");
               }
            }
         }
      }
   }

   private static void checkCave(GirlEntity girl, class_3218 world, long now) {
      cf var4 = state(girl.method_5667());
      class_2338 var5 = girl.method_24515();
      boolean var6 = var5.method_10264() < 40 && world.method_8314(class_1944.field_9284, var5) == 0;
      if (!var6) {
         var4.caveTicks = 0;
      } else {
         var4.caveTicks += 20;
         if (var4.caveTicks >= 2400) {
            girl.remember(MemoryKind.CAVE);
            tryReact(girl, 7, 3600, CAVE_LINES, now);
         }
      }
   }

   private static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         long var1 = server.method_3780();

         for (class_3222 var4 : server.method_3760().method_14571()) {
            if (var4.method_37908() instanceof class_3218 var5) {
               for (GirlEntity var8 : var5.method_8390(
                  GirlEntity.class, var4.method_5829().method_1014(32.0), g -> g.method_5805() && g.method_6181() && g.method_35057() == var4
               )) {
                  ambientChecks(var8, var5, var1);
               }
            }
         }
      }
   }

   private cg() {
   }

   private static boolean isPolished(class_2680 st) {
      return st.method_27852(class_2246.field_10093)
         || st.method_27852(class_2246.field_10346)
         || st.method_27852(class_2246.field_10289)
         || st.method_27852(class_2246.field_28892)
         || st.method_27852(class_2246.field_23873)
         || st.method_27852(class_2246.field_23151)
         || st.method_27852(class_2246.field_10360)
         || st.method_27852(class_2246.field_9978)
         || st.method_27852(class_2246.field_10467)
         || st.method_27852(class_2246.field_10483)
         || st.method_27852(class_2246.field_10153)
         || st.method_27852(class_2246.field_10322)
         || st.method_27852(class_2246.field_10412)
         || st.method_27852(class_2246.field_10329)
         || st.method_27852(class_2246.field_28894)
         || st.method_27852(class_2246.field_23862)
         || st.method_27852(class_2246.field_10136)
         || st.method_27852(class_2246.field_10601);
   }

   private static int bestArmorTier(class_1657 owner) {
      int var1 = 0;

      for (class_1799 var3 : owner.method_31548().field_7548) {
         if (var3.method_7909() instanceof class_1738 var4) {
            byte var7 = 0;
            class_1741 var6 = var4.method_7686();
            if (var6 == class_1740.field_7897) {
               var7 = 1;
            } else if (var6 == class_1740.field_7895 || var6 == class_1740.field_7887 || var6 == class_1740.field_7890) {
               var7 = 2;
            } else if (var6 == class_1740.field_7892) {
               var7 = 3;
            } else if (var6 == class_1740.field_7889) {
               var7 = 4;
            } else if (var6 == class_1740.field_21977) {
               var7 = 5;
            }

            var1 = Math.max(var1, var7);
         }
      }

      return var1;
   }

   private static void checkRaid(GirlEntity girl, class_3218 world, long now) {
      class_3765 var4 = world.method_19502(girl.method_24515());
      if (var4 != null && var4.method_16524()) {
         cf var5 = state(girl.method_5667());
         int var6 = var4.method_16494();
         if (var6 != var5.trackedRaidId && !var4.method_16832()) {
            var5.trackedRaidId = var6;
            var5.raidResolved = false;
            speakRandom(girl, RAID_START_LINES);
         }

         if (var6 == var5.trackedRaidId && var4.method_20023() && !var5.raidResolved) {
            var5.raidResolved = true;
            var5.trackedRaidId = -1;
            girl.remember(MemoryKind.RAID);
            speakRandom(girl, RAID_WIN_LINES);
         }
      }
   }

   private static int gearGroup(class_1792 it) {
      if (it instanceof class_1810 || it instanceof class_1743 || it instanceof class_1821 || it instanceof class_1794) {
         return 0;
      } else if (it instanceof class_1829) {
         return 1;
      } else if (it instanceof class_1835) {
         return 2;
      } else if (it instanceof class_1753) {
         return 3;
      } else {
         return it instanceof class_1764 ? 4 : -1;
      }
   }

   private static int variantIndex(GirlEntity girl) {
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

   private static void speakRandom(GirlEntity girl, String[][] lines) {
      if (girl.method_35057() instanceof class_1657 var2) {
         String[] var4 = lines[variantIndex(girl)];
         girl.sayTo(var2, var4[girl.method_6051().method_43048(var4.length)]);
      }
   }

   private static boolean tryReact(GirlEntity girl, int category, int cooldown, String[][] lines, long now) {
      return tryReact(girl, category, cooldown, lines, now, H.of(G.SURROUNDINGS));
   }

   private static class_1792 favoriteDisc(CompanionVariant v) {
      if (v == null) {
         return class_1802.field_8344;
      } else {
         return switch (v) {
            case CHIKU -> class_1802.field_8075;
            case FEXA -> class_1802.field_23984;
            case FRENNI -> class_1802.field_8806;
            case MARIE -> class_1802.field_8834;
            case ELORA -> class_1802.field_35358;
            case LUCIA -> class_1802.field_35358;
            case RUBIE -> class_1802.field_8623;
            case GOLDIE -> class_1802.field_8731;
            case MALO -> class_1802.field_8355;
            case RENAMON -> class_1802.field_8502;
            case ROXY -> class_1802.field_8623;
            case MIKO -> class_1802.field_8065;
            case NILE -> class_1802.field_44705;
            case SAMMY -> class_1802.field_8344;
            case POPPI -> class_1802.field_8425;
            case CELESTIA -> class_1802.field_8144;
            case BALLORA -> class_1802.field_8065;
            case FFREDDY -> class_1802.field_8425;
            case FFOXY -> class_1802.field_8534;
            case LOLBIT -> class_1802.field_8623;
            case ANKHA -> class_1802.field_8502;
            case VILMA -> class_1802.field_8144;
            case ELIZA -> class_1802.field_8534;
            case ENNI -> class_1802.field_8731;
            case FLUTTERSHY -> class_1802.field_8075;
            case RORRE -> class_1802.field_35358;
            case TSIRA -> class_1802.field_8806;
            case ARI -> class_1802.field_8065;
            case SIERA -> class_1802.field_8502;
            case FEMMI -> class_1802.field_8534;
            case MAKIMA -> class_1802.field_8144;
            case TANGLE -> class_1802.field_8344;
            case NYX -> class_1802.field_8502;
            case SKELLIGA -> class_1802.field_8065;
            case KABOOM -> class_1802.field_35358;
         };
      }
   }

   private static class_1792 nearbyPlayingDisc(GirlEntity girl, class_3218 world) {
      class_2338 var2 = girl.method_24515();

      for (class_2338 var4 : class_2338.method_10097(var2.method_10069(-8, -3, -8), var2.method_10069(8, 3, 8))) {
         class_2680 var5 = world.method_8320(var4);
         if (var5.method_26204() instanceof class_2387
            && (Boolean)var5.method_11654(class_2387.field_11180)
            && world.method_8321(var4) instanceof class_2619 var6
            && var6.method_44373()) {
            class_1799 var8 = var6.method_5438(0);
            if (!var8.method_7960()) {
               return var8.method_7909();
            }
         }
      }

      return null;
   }

   private static boolean tryReact(GirlEntity girl, int category, int cooldown, String[][] lines, long now, H event) {
      if (girl.method_35057() instanceof class_1657 var7) {
         if (!ready(girl.method_5667(), category, now)) {
            return false;
         } else {
            String[] var11 = lines[variantIndex(girl)];
            String var9 = "liveliness/" + var11[0];
            String var10 = co.pick(girl, var9, var11);
            if (!co.say(girl, var7, var10, SpeechPriority.OBSERVE, var9, event)) {
               return false;
            } else {
               arm(girl.method_5667(), category, now, cooldown);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static void arm(UUID id, int category, long now, int cooldown) {
      state(id).nextAllowed[category] = now + cooldown;
   }

   private static void checkBanner(GirlEntity girl, class_3218 world, long now) {
      if (ready(girl.method_5667(), 17, now)) {
         class_2338 var4 = girl.method_24515();

         for (class_2338 var6 : class_2338.method_10097(var4.method_10069(-6, -3, -6), var4.method_10069(6, 3, 6))) {
            if (world.method_8320(var6).method_26164(class_3481.field_15501)) {
               girl.requestAction("look_around");
               tryReact(girl, 17, 12000, BANNER_LINES, now);
               return;
            }
         }

         arm(girl.method_5667(), 17, now, 600);
      }
   }

   private static void checkBiome(GirlEntity girl, class_3218 world, long now) {
      cf var4 = state(girl.method_5667());
      if (ready(girl.method_5667(), 19, now)) {
         String var5 = world.method_23753(girl.method_24515()).method_40230().map(k -> k.method_29177().method_12832()).orElse(null);
         if (var5 != null) {
            if (var4.lastBiome == null) {
               var4.lastBiome = var5;
            } else if (!var4.lastBiome.equals(var5)) {
               String var6 = var4.lastBiome;
               var4.lastBiome = var5;
               Fo.onNewBiome(girl);
               if (tryReact(girl, 19, 9600, BIOME_LINES, now, H.of(G.BIOME_CHANGE, var6 + " -> " + var5))) {
                  girl.requestAction("look_around");
               }
            }
         }
      }
   }

   private static String itemId(class_1799 stack) {
      return class_7923.field_41178.method_10221(stack.method_7909()).toString();
   }

   private static void checkDimension(GirlEntity girl, class_3218 world, long now) {
      cf var4 = state(girl.method_5667());
      class_5321 var5 = world.method_27983();
      if (var4.lastDimension == null) {
         var4.lastDimension = var5;
      } else if (!var4.lastDimension.equals(var5)) {
         var4.lastDimension = var5;
         Fo.onAdventure(girl);
         String[][] var6;
         if (var5.equals(class_1937.field_25180)) {
            var6 = NETHER_LINES;
            girl.remember(MemoryKind.NETHER);
         } else if (var5.equals(class_1937.field_25181)) {
            var6 = END_LINES;
            girl.remember(MemoryKind.END);
         } else {
            if (!var5.equals(class_1937.field_25179)) {
               return;
            }

            var6 = OVERWORLD_LINES;
         }

         if (tryReact(girl, 16, 0, var6, now, H.of(G.DIMENSION_CHANGE, var5.method_29177().method_12832()))) {
            girl.requestAction("look_around");
         }

         if (girl.method_35057() instanceof class_3222 var7) {
            e.grant(var7, e.WORLD_TRAVEL);
         }
      }
   }

   private static int gearTier(class_1792 it) {
      if (it instanceof class_1831 var1) {
         class_1832 var2 = var1.method_8022();
         if (var2 == class_1834.field_8922) {
            return 1;
         }

         if (var2 == class_1834.field_8927) {
            return 2;
         }

         if (var2 == class_1834.field_8929) {
            return 3;
         }

         if (var2 == class_1834.field_8923) {
            return 4;
         }

         if (var2 == class_1834.field_8930) {
            return 5;
         }

         if (var2 == class_1834.field_22033) {
            return 6;
         }
      }

      return 0;
   }

   private static boolean isBlockedWhileRiding(class_1799 stack) {
      class_1792 var1 = stack.method_7909();
      return var1 instanceof class_1753 || var1 instanceof class_1764 || var1 instanceof class_1835 || var1 == class_1802.field_8634;
   }

   private static cf state(UUID id) {
      return STATE.computeIfAbsent(id, k -> new cf());
   }

   private static void checkGear(GirlEntity girl, class_1657 owner, long now) {
      class_1799 var4 = owner.method_6047();
      if (!var4.method_7960()) {
         int var5 = gearGroup(var4.method_7909());
         if (var5 >= 0) {
            if (HW.topicOf(var4.method_7909()) == null) {
               boolean var6 = var4.method_7942();
               String var7 = var5 + "_" + gearTier(var4.method_7909()) + (var6 ? "e" : "");
               cf var8 = state(girl.method_5667());
               if (!var8.reactedGear.contains(var7)) {
                  String[][] var9 = GEAR_LINES[var6 ? 5 : var5];
                  String[] var10 = var9[variantIndex(girl)];
                  co.say(
                     girl,
                     owner,
                     class_2561.method_43469(var10[girl.method_6051().method_43048(var10.length)], new Object[]{var4.method_7964()}),
                     SpeechPriority.OBSERVE,
                     "liveliness/gear",
                     H.of(G.ITEM_EQUIPPED, itemId(var4))
                  );
                  var8.reactedGear.add(var7);
               }
            }
         }
      }
   }

   private static void checkStare(GirlEntity girl, class_1657 owner, long now) {
      cf var4 = state(girl.method_5667());
      class_243 var5 = owner.method_5828(1.0F);
      class_243 var6 = girl.method_19538().method_1031(0.0, girl.method_17682() * 0.5, 0.0).method_1020(owner.method_33571());
      double var7 = var6.method_1033();
      boolean var9 = var7 > 0.5 && var7 <= 20.0 && var5.method_1026(var6.method_1021(1.0 / var7)) >= 0.966;
      if (!var9) {
         var4.stareTicks = 0;
      } else {
         var4.stareTicks += 20;
         if (var4.stareTicks >= 1200 && tryReact(girl, 15, 3600, STARE_LINES, now)) {
            var4.stareTicks = 0;
         }
      }
   }

   private static boolean isGiftedGuitarDisc(class_1792 disc) {
      return disc == CH.GUITAR_GASMIC_DISC
         || disc == CH.GUITAR_SOULMATE_DISC
         || disc == CH.GUITAR_RABBIT_HOLE_DISC
         || disc == CH.GUITAR_MY_HEART_DISC
         || disc == CH.GUITAR_NEVER_LEAVE_DISC
         || disc == CH.GUITAR_BUNNY_BLAST_DISC;
   }

   private static void checkHome(GirlEntity girl, long now) {
      if (!girl.getHomePos().isEmpty()) {
         cf var3 = state(girl.method_5667());
         class_2338 var4 = girl.getHomePos().get();
         double var5 = girl.method_5649(var4.method_10263() + 0.5, var4.method_10264() + 0.5, var4.method_10260() + 0.5);
         if (var5 > 1600.0) {
            var3.wasFarFromHome = true;
         } else if (var5 < 144.0 && var3.wasFarFromHome && tryReact(girl, 8, 18000, HOME_LINES, now)) {
            var3.wasFarFromHome = false;
         }
      }
   }

   private static int surfaceOf(class_2680 st) {
      if (st.method_26164(class_3481.field_15479) || st.method_27852(class_2246.field_28680)) {
         return 5;
      } else if (isPolished(st)) {
         return 4;
      } else if (st.method_26164(class_3481.field_15471) || st.method_26164(class_3481.field_15468) || st.method_26164(class_3481.field_15475)) {
         return 3;
      } else if (st.method_26164(class_3481.field_29823)
         || st.method_26164(class_3481.field_15467)
         || st.method_27852(class_2246.field_27879)
         || st.method_27852(class_2246.field_10491)) {
         return 1;
      } else if (st.method_26164(class_3481.field_29822)
         || st.method_27852(class_2246.field_10362)
         || st.method_27852(class_2246.field_10460)
         || st.method_27852(class_2246.field_37576)) {
         return 2;
      } else {
         return !st.method_26164(class_3481.field_25806)
               && !st.method_26164(class_3481.field_15465)
               && !st.method_27852(class_2246.field_10445)
               && !st.method_27852(class_2246.field_9989)
            ? -1
            : 0;
      }
   }

   private static void checkOffer(GirlEntity girl, class_1657 owner, class_3218 world, long now) {
      if (girl.getMode() == BonfieMode.FOLLOW) {
         if (girl.method_5968() == null) {
            if (owner instanceof class_3222 var5) {
               if (owner.field_7512 == null || owner.field_7512 == owner.field_7498) {
                  if (girl.mayDisturb(owner)) {
                     if (ready(girl.method_5667(), 11, now)) {
                        Map var6 = OWNER_OFFERS.computeIfAbsent(world.method_8503(), server -> new HashMap<>());
                        if (now >= var6.getOrDefault(owner.method_5667(), 0L)) {
                           if (girl.ticksSinceInteraction() >= 14400) {
                              if (!(girl.method_5858(owner) > 64.0)) {
                                 if (world.method_8314(class_1944.field_9284, girl.method_24515()) != 0) {
                                    sc var7 = rZ.getNode("offer_help");
                                    if (var7 != null) {
                                       girl.method_5988().method_35111(owner);
                                       girl.requestAction("wave");
                                       girl.playTalkSound();
                                       Ev.sendDialogueLine(var5, girl.method_5628(), var7);
                                       girl.markInteraction();
                                       arm(girl.method_5667(), 11, now, 36000);
                                       var6.put(owner.method_5667(), now + 36000L);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean ready(UUID id, int category, long now) {
      return now >= state(id).nextAllowed[category];
   }

   public static void register() {
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!world.field_9236 && hand == class_1268.field_5808 && world.method_8503() != null) {
            class_2680 var4 = world.method_8320(hit.method_17777());
            class_2248 var5 = var4.method_26204();
            byte var6;
            String[][] var7;
            if (var5 instanceof class_2281 || var5 instanceof class_3708 || var5 == class_2246.field_10443) {
               var6 = 0;
               var7 = CHEST_LINES;
            } else if (var5 instanceof class_2363) {
               var6 = 1;
               var7 = FURNACE_LINES;
            } else if (var5 == class_2246.field_9980) {
               var6 = 2;
               var7 = CRAFTING_LINES;
            } else {
               if (!(var5 instanceof class_2199)) {
                  return class_1269.field_5811;
               }

               var6 = 3;
               var7 = ANVIL_LINES;
            }

            GirlEntity var8 = nearestOwnedGirl(player, 24.0);
            if (var8 != null) {
               tryReact(var8, var6, 1200, var7, world.method_8503().method_3780());
            }

            return class_1269.field_5811;
         } else {
            return class_1269.field_5811;
         }
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!world.field_9236 && hand == class_1268.field_5808 && world.method_8503() != null) {
            class_2680 var4 = world.method_8320(hit.method_17777());
            if (!(var4.method_26204() instanceof class_2238)) {
               return class_1269.field_5811;
            } else if (!world.method_22348(hit.method_17777().method_10084())) {
               return class_1269.field_5811;
            } else {
               GirlEntity var5 = nearestOwnedGirl(player, 24.0);
               if (var5 != null) {
                  tryReact(var5, 9, 14400, BEACON_LINES, world.method_8503().method_3780());
               }

               return class_1269.field_5811;
            }
         } else {
            return class_1269.field_5811;
         }
      });
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(player, world, hand, entity, hitResult) -> {
         if (world.field_9236 || world.method_8503() == null) {
            return class_1269.field_5811;
         } else if (entity instanceof class_1309 var5) {
            if (!tr.isPeaceful(entity.method_5864())) {
               return class_1269.field_5811;
            } else {
               GirlEntity var6 = nearestOwnedGirl(player, 24.0);
               if (var6 != null && !var6.hasRider() && var6.method_35057() instanceof class_1657 var7) {
                  long var12 = world.method_8503().method_3780();
                  if (ready(var6.method_5667(), 6, var12)) {
                     CompanionVariant var10 = var6 instanceof xY var11 ? var11.getVariant() : null;
                     String var13 = tr.pick(var5, var10, var6.method_6051());
                     if (var13 != null) {
                        var6.sayTo(var7, var13);
                        arm(var6.method_5667(), 6, var12, 300);
                     }
                  }
               }

               return class_1269.field_5811;
            }
         } else {
            return class_1269.field_5811;
         }
      });
      UseItemCallback.EVENT.register((UseItemCallback)(player, world, hand) -> {
         class_1799 var3 = player.method_5998(hand);
         if (player.method_5854() instanceof GirlEntity && isBlockedWhileRiding(var3)) {
            if (!world.field_9236 && player instanceof class_3222 var4) {
               var4.method_7353(class_2561.method_43471("bonfie.msg.ride_no_weapon").method_27692(class_124.field_1080), true);
            }

            return class_1271.method_22431(var3);
         } else {
            return class_1271.method_22430(var3);
         }
      });
      UseItemCallback.EVENT.register((UseItemCallback)(player, world, hand) -> {
         class_1799 var3 = player.method_5998(hand);
         if (!world.field_9236 && world.method_8503() != null) {
            int var4 = foodCategory(var3);
            if (var4 >= 0 && HW.topicOf(var3.method_7909()) == null) {
               GirlEntity var5 = nearestOwnedGirl(player, 24.0);
               if (var5 != null) {
                  tryReact(var5, 13, 6000, FOOD_LINES[var4], world.method_8503().method_3780(), H.of(G.PLAYER_EATING, itemId(var3)));
               }
            }

            return class_1271.method_22430(var3);
         } else {
            return class_1271.method_22430(var3);
         }
      });
      ServerTickEvents.END_SERVER_TICK.register(cg::tick);
   }

   private static void checkRemembersPlace(GirlEntity girl, class_1657 owner, long now) {
      if (ready(girl.method_5667(), 18, now)) {
         if (ci.hasAnything(girl)) {
            if (ci.tryRecallPlace(girl, owner)) {
               arm(girl.method_5667(), 18, now, 36000);
            }
         }
      }
   }

   private static void checkMusic(GirlEntity girl, class_3218 world, long now) {
      cf var4 = state(girl.method_5667());
      class_1792 var5 = nearbyPlayingDisc(girl, world);
      girl.onJukeboxNearby(var5 != null);
      if (var5 == null) {
         var4.lastDisc = null;
      } else if (var5 != var4.lastDisc) {
         CompanionVariant var6 = girl instanceof xY var7 ? var7.getVariant() : null;
         String[][] var10;
         if (var6 != null || !isGiftedGuitarDisc(var5)) {
            boolean var8 = var5 == favoriteDisc(var6);
            var10 = var8 ? DISC_FAV_LINES : DISC_LINES;
         } else if (var5 == CH.GUITAR_RABBIT_HOLE_DISC) {
            var10 = GIFT_RABBIT_DISC_LINES;
         } else if (var5 == CH.GUITAR_MY_HEART_DISC) {
            var10 = GIFT_HEART_DISC_LINES;
         } else if (var5 == CH.GUITAR_NEVER_LEAVE_DISC) {
            var10 = GIFT_HEART_DISC_LINES;
         } else if (var5 == CH.GUITAR_BUNNY_BLAST_DISC) {
            var10 = GIFT_PASSION_DISC_LINES;
         } else if (var5 == CH.GUITAR_SOULMATE_DISC) {
            var10 = GIFT_SOULMATE_DISC_LINES;
         } else {
            var10 = GIFT_GASMIC_DISC_LINES;
         }

         if (tryReact(girl, 12, 300, var10, now)) {
            var4.lastDisc = var5;
         }
      }

      boolean var9 = !(girl instanceof xY var11 && var11.getVariant() != CompanionVariant.FRENNI);
      boolean var12 = var5 != null || girl.isDancing();
      if (var12 && var9) {
         var4.listenTicks += 20;
         if (var4.listenTicks >= 100) {
            var4.listenTicks -= 100;
            Ed.onPositiveInteraction(girl, 1.0F);
         }
      } else {
         var4.listenTicks = 0;
      }
   }

   private static GirlEntity nearestOwnedGirl(class_1657 player, double range) {
      if (player.method_37908() instanceof class_3218 var3) {
         List var12 = var3.method_8390(
            GirlEntity.class, player.method_5829().method_1014(range), g -> g.method_5805() && g.method_6181() && g.method_35057() == player
         );
         GirlEntity var5 = null;
         double var6 = Double.MAX_VALUE;

         for (GirlEntity var9 : var12) {
            double var10 = var9.method_5858(player);
            if (var10 < var6) {
               var6 = var10;
               var5 = var9;
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   private static boolean deathVoiceSlot(class_3222 owner, int deaths, GirlEntity girl) {
      int[] var3 = DEATH_VOICES.computeIfAbsent(owner.method_5667(), k -> new int[]{-1, 0});
      if (var3[0] != deaths) {
         var3[0] = deaths;
         var3[1] = 0;
      }

      int var4 = var3[1];
      if (var4 < 2 && (var4 != 1 || !girl.method_6051().method_43056())) {
         var3[1] = var4 + 1;
         return true;
      } else {
         var3[1] = 2;
         return false;
      }
   }

   private static int foodCategory(class_1799 stack) {
      class_1792 var1 = stack.method_7909();
      if (var1 == class_1802.field_8463 || var1 == class_1802.field_8367 || var1 == class_1802.field_8071) {
         return 4;
      } else if (var1 == class_1802.field_16998 || var1 == class_1802.field_28659) {
         return 2;
      } else if (var1 != class_1802.field_8423 && var1 != class_1802.field_8741 && var1 != class_1802.field_8497 && var1 != class_1802.field_20417) {
         class_4174 var2 = var1.method_19264();
         if (var2 == null) {
            return -1;
         } else {
            return var2.method_19232() ? 1 : 0;
         }
      } else {
         return 3;
      }
   }

   private static void ambientChecks(GirlEntity girl, class_3218 world, long now) {
      if (girl.method_35057() instanceof class_1657 var4) {
         if (!girl.isPoweredOff()) {
            if (!cd.isQuietPeriod(var4)) {
               boolean var7 = co.readyFor(girl, var4, SpeechPriority.OBSERVE);
               if (var7 && ready(girl.method_5667(), 4, now) && nearLitCampfire(girl, world)) {
                  tryReact(girl, 4, 1200, CAMPFIRE_LINES, now);
               }

               if (ready(girl.method_5667(), 5, now)) {
                  int var6 = surfaceOf(girl.method_25936());
                  if (var6 >= 0) {
                     tryReact(girl, 5, 18000, SURFACE_LINES[var6], now);
                  }
               }

               checkCave(girl, world, now);
               checkHome(girl, now);
               checkRaid(girl, world, now);
               checkArmor(girl, var4, now);
               checkOffer(girl, var4, world, now);
               checkMusic(girl, world, now);
               checkGear(girl, var4, now);
               checkStare(girl, var4, now);
               checkDimension(girl, world, now);
               checkBiome(girl, world, now);
               checkPlayerDeaths(girl, var4);
               Do.check(girl, world, var4, now);
               if (var7) {
                  checkBanner(girl, world, now);
               }

               if (var7) {
                  checkRemembersPlace(girl, var4, now);
               }
            }
         }
      }
   }

   private static boolean nearLitCampfire(GirlEntity girl, class_3218 world) {
      class_2338 var2 = girl.method_24515();

      for (int var3 = -2; var3 <= 2; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -2; var5 <= 2; var5++) {
               class_2680 var6 = world.method_8320(var2.method_10069(var3, var4, var5));
               if (var6.method_26204() instanceof class_3922 && (Boolean)var6.method_11654(class_3922.field_17352)) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}
