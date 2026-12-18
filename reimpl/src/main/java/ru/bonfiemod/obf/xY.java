/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1282
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_4738
 *  net.minecraft.class_1299
 *  net.minecraft.class_1309
 *  net.minecraft.class_1321
 *  net.minecraft.class_1322
 *  net.minecraft.class_1322$class_1323
 *  net.minecraft.class_1324
 *  net.minecraft.class_1352
 *  net.minecraft.class_1429
 *  net.minecraft.class_1657
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_2487
 *  net.minecraft.class_2499
 *  net.minecraft.class_2520
 *  net.minecraft.class_2940
 *  net.minecraft.class_2941
 *  net.minecraft.class_2943
 *  net.minecraft.class_2945
 *  net.minecraft.class_3222
 *  net.minecraft.class_3489
 *  net.minecraft.class_5134
 *  net.minecraft.class_5251
 *  org.joml.Vector3f
 */
package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1352;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2940;
import net.minecraft.class_2941;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3222;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_5251;
import org.joml.Vector3f;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.SpecialGift;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.Ct;
import ru.bonfiemod.obf.Ed;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.Fo;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.tA;
import ru.bonfiemod.obf.tG;
import ru.bonfiemod.obf.th;
import ru.bonfiemod.obf.uH;
import ru.bonfiemod.obf.uM;
import ru.bonfiemod.obf.uP;
import ru.bonfiemod.obf.wa;
import ru.bonfiemod.obf.ws;
import ru.bonfiemod.obf.xC;
import ru.bonfiemod.obf.xE;
import ru.bonfiemod.obf.xH;
import ru.bonfiemod.obf.xI;
import ru.bonfiemod.obf.xL;
import ru.bonfiemod.obf.xM;
import ru.bonfiemod.obf.xN;
import ru.bonfiemod.obf.xO;
import ru.bonfiemod.obf.xQ;
import ru.bonfiemod.obf.xW;
import ru.bonfiemod.obf.yB;
import ru.bonfiemod.obf.yD;
import ru.bonfiemod.obf.yE;
import ru.bonfiemod.obf.yG;
import ru.bonfiemod.obf.yH;
import ru.bonfiemod.obf.yI;
import ru.bonfiemod.obf.yP;
import ru.bonfiemod.obf.yQ;
import ru.bonfiemod.obf.yR;
import ru.bonfiemod.obf.yS;
import ru.bonfiemod.obf.yT;
import ru.bonfiemod.obf.yX;
import ru.bonfiemod.obf.yZ;
import ru.bonfiemod.obf.yd;
import ru.bonfiemod.obf.yf;
import ru.bonfiemod.obf.yi;
import ru.bonfiemod.obf.yk;
import ru.bonfiemod.obf.yn;
import ru.bonfiemod.obf.yr;
import ru.bonfiemod.obf.yt;
import ru.bonfiemod.obf.zG;
import ru.bonfiemod.obf.zH;
import ru.bonfiemod.obf.zJ;
import ru.bonfiemod.obf.zM;
import ru.bonfiemod.obf.zO;
import ru.bonfiemod.obf.zQ;
import ru.bonfiemod.obf.zR;
import ru.bonfiemod.obf.zW;
import ru.bonfiemod.obf.zh;
import ru.bonfiemod.obf.zk;
import ru.bonfiemod.obf.zl;
import ru.bonfiemod.obf.zm;
import ru.bonfiemod.obf.zp;
import ru.bonfiemod.obf.zr;
import ru.bonfiemod.obf.zs;
import ru.bonfiemod.obf.zt;
import ru.bonfiemod.obf.zu;
import ru.bonfiemod.obf.zy;
import ru.bonfiemod.profile.PlayerAction;
import ru.bonfiemod.sound.BonfieSong;

public class xY
extends GirlEntity {
    static final class_2940<Boolean> NYX_BREATHING;
    public static final int FFOXY_PINK = 16740264;
    final xH ariSieraState = new xH();
    boolean hasGrindstone = false;
    static final class_2940<Boolean> LOOP_DANCE;
    public static final double MARIE_PALM_LIFT = 0.154;
    final xO favor;
    static final String[] PATROL_FRENNI;
    public static final int FLUTTERSHY_COLOR = 16230608;
    static final String[] RIDE_FIRE_CHIKU;
    final class_2499 poppiRemote;
    public static final int ANKHA_COLOR = 15909198;
    static final String[] PATROL_MARIE;
    static final String[] RIDE_FEXA;
    boolean hasNetheriteChest = false;
    boolean silkTouch = false;
    static final class_2940<Long> NYX_FLIGHT_STARTED;
    public static final int CELESTIA_PURPLE = 10705919;
    static final class_2940<Long> NYX_BREATH_EMIT_AT;
    static final String[] RIDE_FIRE_MARIE;
    public static final int ELIZA_COLOR = 15221071;
    boolean hasBell = false;
    boolean hasDiamondSword = false;
    static final String[] PATROL_FEXA;
    static final String[] RIDE_CHIKU;
    static final String[] RIDE_FIRE_FEXA;
    static final String[] PATROL_CHIKU;
    public static final int LOLBIT_ORANGE = 16747050;
    public static final int BALLORA_BLUE = 9417983;
    public static final float POPPI_MODEL_SCALE = 0.805f;
    static final String[] RIDE_FRENNI;
    static final UUID DMG_BONUS_ID;
    static final class_2940<Vector3f> NYX_CAMERA_FROM;
    public static final int RORRE_COLOR = 10213365;
    long giftTick;
    static final class_2940<Boolean> FACE_OPEN;
    final zu sisterScale;
    final CompanionVariant variant;
    int herdPulse = 20;
    class_2338 birthHouse;
    public static final int TSIRA_COLOR = 7061322;
    public static final int TANGLE_PINK = 15769800;
    public static final float CELESTIA_MODEL_SCALE = 0.8925f;
    boolean hasSmoker = false;
    boolean hasDiamondChest = false;
    public static final int ENNI_COLOR = 11577544;
    public static final int VILMA_COLOR = 9413466;
    final FD nyxFlight;
    static final class_2940<Vector3f> NYX_BREATH_AIM;
    public static final int FFREDDY_WHITE = 15981047;
    static final UUID HP_BONUS_ID;
    boolean hasEnchantTable = false;
    static final int RING_HINT_COOLDOWN = 600;
    static final class_2940<Byte> NYX_FLIGHT_STATE;
    int ringHintReadyTick = 0;
    static final String[] RIDE_MARIE;
    boolean hasEnderChest = false;
    public static final float SAMMY_MODEL_SCALE = 0.8925f;
    static final class_2940<Vector3f> NYX_MOUTH_FROM;
    static final String[] RIDE_FIRE_FRENNI;
    static final class_2940<Integer> FAVOR_STATE;
    static final class_2940<String> FACE_PIN;
    boolean hasBrewingStand = false;
    boolean hasNetheriteSword = false;
    static final Map<String, String[]> HELP_RESTYLE;
    final yP mobGirlsState = new yP();

    @Override
    public String[] jealousLines() {
        return this.variant == CompanionVariant.GOLDIE ? yB.jealous() : null;
    }

    @Override
    public double riderGripLift() {
        return switch (this.variant) {
            case MARIE -> 0.154;            case FEMMI -> {                if (this.isCarryingInArms()) {
                    yield 0.274278;
                }
                yield 0.053095;
            }
            case NYX -> {                if (this.isCarryingInArms()) {
                    yield 0.44983287637;
                }
                yield 0.0;
            }
            case SKELLIGA -> {                if (this.isCarryingInArms()) {
                    yield 0.44523498394;
                }
                yield 0.11881944373;
            }
            case KABOOM -> {                if (this.isCarryingInArms()) {
                    yield 0.44983287637;
                }
                yield 0.12621517628;
            }
            case MAKIMA -> {                if (this.isCarryingInArms()) {
                    yield -0.0131533;
                }
                yield -0.00846344;
            }
            case SAMMY -> {                if (this.isCarryingInArms()) {
                    yield 0.4574692;
                }
                yield 0.134;
            }
            case POPPI -> {                if (this.isCarryingInArms()) {
                    yield 0.294146;
                }
                yield 0.104;
            }
            case CELESTIA -> {                if (this.isCarryingInArms()) {
                    yield 0.4574692;
                }
                yield 0.134;
            }
            default -> 0.0;
        };
    }

    @Override
    protected class_1792 dismantleEgg() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> CH.CHIKU_SPAWN_EGG;            case FEXA -> CH.FEXA_SPAWN_EGG;            case FRENNI -> CH.FRENNI_SPAWN_EGG;            case MARIE -> CH.MARIE_SPAWN_EGG;            case ELORA -> CH.ELORA_SPAWN_EGG;            case LUCIA -> CH.LUCIA_SPAWN_EGG;            case MALO -> CH.MALO_SPAWN_EGG;            case RENAMON -> CH.RENAMON_SPAWN_EGG;            case ROXY -> CH.ROXY_SPAWN_EGG;            case MIKO -> CH.MIKO_SPAWN_EGG;            case NILE -> CH.NILE_SPAWN_EGG;            case SAMMY -> CH.SAMMY_SPAWN_EGG;            case POPPI -> CH.POPPI_SPAWN_EGG;            case CELESTIA -> CH.CELESTIA_SPAWN_EGG;            case BALLORA -> CH.BALLORA_SPAWN_EGG;            case FFREDDY -> CH.FFREDDY_SPAWN_EGG;            case FFOXY -> CH.FFOXY_SPAWN_EGG;            case LOLBIT -> CH.LOLBIT_SPAWN_EGG;            case ANKHA -> CH.ANKHA_SPAWN_EGG;            case VILMA -> CH.VILMA_SPAWN_EGG;            case ELIZA -> CH.ELIZA_SPAWN_EGG;            case ENNI -> CH.ENNI_SPAWN_EGG;            case FLUTTERSHY -> CH.FLUTTERSHY_SPAWN_EGG;            case RORRE -> CH.RORRE_SPAWN_EGG;            case TSIRA -> CH.TSIRA_SPAWN_EGG;            case ARI -> CH.ARI_SPAWN_EGG;            case SIERA -> CH.SIERA_SPAWN_EGG;            case MAKIMA -> CH.MAKIMA_SPAWN_EGG;            case FEMMI -> CH.FEMMI_SPAWN_EGG;            case NYX -> CH.NYX_SPAWN_EGG;            case SKELLIGA -> CH.SKELLIGA_SPAWN_EGG;            case KABOOM -> CH.KABOOM_SPAWN_EGG;            case TANGLE -> CH.TANGLE_SPAWN_EGG;            case RUBIE -> CH.RUBIE_SPAWN_EGG;            case GOLDIE -> CH.GOLDIE_SPAWN_EGG;        };
    }

    @Override
    public boolean supportsSpontaneousChatter() {
        return true;
    }

    @Override
    public String[] tongueLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[3];
                stringArray2[0] = "bonfie.request.tongue.chiku.1";
                stringArray2[1] = "bonfie.request.tongue.chiku.2";
                stringArray = stringArray2;
                stringArray2[2] = "bonfie.request.tongue.chiku.3";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[3];
                stringArray3[0] = "bonfie.request.tongue.fexa.1";
                stringArray3[1] = "bonfie.request.tongue.fexa.2";
                stringArray = stringArray3;
                stringArray3[2] = "bonfie.request.tongue.fexa.3";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[3];
                stringArray4[0] = "bonfie.request.tongue.frenni.1";
                stringArray4[1] = "bonfie.request.tongue.frenni.2";
                stringArray = stringArray4;
                stringArray4[2] = "bonfie.request.tongue.frenni.3";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[3];
                stringArray5[0] = "bonfie.request.tongue.marie.1";
                stringArray5[1] = "bonfie.request.tongue.marie.2";
                stringArray = stringArray5;
                stringArray5[2] = "bonfie.request.tongue.marie.3";
                break;
            }
            case ELORA: {
                String[] stringArray6 = new String[3];
                stringArray6[0] = "bonfie.request.tongue.elora.1";
                stringArray6[1] = "bonfie.request.tongue.elora.2";
                stringArray = stringArray6;
                stringArray6[2] = "bonfie.request.tongue.elora.3";
                break;
            }
            case LUCIA: {
                String[] stringArray7 = new String[3];
                stringArray7[0] = "bonfie.request.tongue.lucia.1";
                stringArray7[1] = "bonfie.request.tongue.lucia.2";
                stringArray = stringArray7;
                stringArray7[2] = "bonfie.request.tongue.lucia.3";
                break;
            }
            case MALO: {
                String[] stringArray8 = new String[3];
                stringArray8[0] = "bonfie.request.tongue.malo.1";
                stringArray8[1] = "bonfie.request.tongue.malo.2";
                stringArray = stringArray8;
                stringArray8[2] = "bonfie.request.tongue.malo.3";
                break;
            }
            case RENAMON: {
                String[] stringArray9 = new String[3];
                stringArray9[0] = "bonfie.request.tongue.renamon.1";
                stringArray9[1] = "bonfie.request.tongue.renamon.2";
                stringArray = stringArray9;
                stringArray9[2] = "bonfie.request.tongue.renamon.3";
                break;
            }
            case ROXY: {
                String[] stringArray10 = new String[3];
                stringArray10[0] = "bonfie.request.tongue.roxy.1";
                stringArray10[1] = "bonfie.request.tongue.roxy.2";
                stringArray = stringArray10;
                stringArray10[2] = "bonfie.request.tongue.roxy.3";
                break;
            }
            case MIKO: {
                String[] stringArray11 = new String[3];
                stringArray11[0] = "bonfie.request.tongue.miko.1";
                stringArray11[1] = "bonfie.request.tongue.miko.2";
                stringArray = stringArray11;
                stringArray11[2] = "bonfie.request.tongue.miko.3";
                break;
            }
            case NILE: {
                String[] stringArray12 = new String[3];
                stringArray12[0] = "bonfie.request.tongue.nile.1";
                stringArray12[1] = "bonfie.request.tongue.nile.2";
                stringArray = stringArray12;
                stringArray12[2] = "bonfie.request.tongue.nile.3";
                break;
            }
            case CELESTIA: {
                String[] stringArray13 = new String[3];
                stringArray13[0] = "bonfie.request.tongue.celestia.1";
                stringArray13[1] = "bonfie.request.tongue.celestia.2";
                stringArray = stringArray13;
                stringArray13[2] = "bonfie.request.tongue.celestia.3";
                break;
            }
            case BALLORA: {
                String[] stringArray14 = new String[3];
                stringArray14[0] = "bonfie.request.tongue.ballora.1";
                stringArray14[1] = "bonfie.request.tongue.ballora.2";
                stringArray = stringArray14;
                stringArray14[2] = "bonfie.request.tongue.ballora.3";
                break;
            }
            case FFREDDY: {
                String[] stringArray15 = new String[3];
                stringArray15[0] = "bonfie.request.tongue.ffreddy.1";
                stringArray15[1] = "bonfie.request.tongue.ffreddy.2";
                stringArray = stringArray15;
                stringArray15[2] = "bonfie.request.tongue.ffreddy.3";
                break;
            }
            case FFOXY: {
                String[] stringArray16 = new String[3];
                stringArray16[0] = "bonfie.request.tongue.ffoxy.1";
                stringArray16[1] = "bonfie.request.tongue.ffoxy.2";
                stringArray = stringArray16;
                stringArray16[2] = "bonfie.request.tongue.ffoxy.3";
                break;
            }
            case LOLBIT: {
                String[] stringArray17 = new String[3];
                stringArray17[0] = "bonfie.request.tongue.lolbit.1";
                stringArray17[1] = "bonfie.request.tongue.lolbit.2";
                stringArray = stringArray17;
                stringArray17[2] = "bonfie.request.tongue.lolbit.3";
                break;
            }
            case ANKHA: {
                String[] stringArray18 = new String[3];
                stringArray18[0] = "bonfie.request.tongue.ankha.1";
                stringArray18[1] = "bonfie.request.tongue.ankha.2";
                stringArray = stringArray18;
                stringArray18[2] = "bonfie.request.tongue.ankha.3";
                break;
            }
            case VILMA: {
                String[] stringArray19 = new String[3];
                stringArray19[0] = "bonfie.request.tongue.vilma.1";
                stringArray19[1] = "bonfie.request.tongue.vilma.2";
                stringArray = stringArray19;
                stringArray19[2] = "bonfie.request.tongue.vilma.3";
                break;
            }
            case ELIZA: {
                String[] stringArray20 = new String[3];
                stringArray20[0] = "bonfie.request.tongue.eliza.1";
                stringArray20[1] = "bonfie.request.tongue.eliza.2";
                stringArray = stringArray20;
                stringArray20[2] = "bonfie.request.tongue.eliza.3";
                break;
            }
            case ENNI: {
                String[] stringArray21 = new String[3];
                stringArray21[0] = "bonfie.request.tongue.enni.1";
                stringArray21[1] = "bonfie.request.tongue.enni.2";
                stringArray = stringArray21;
                stringArray21[2] = "bonfie.request.tongue.enni.3";
                break;
            }
            case FLUTTERSHY: {
                String[] stringArray22 = new String[3];
                stringArray22[0] = "bonfie.request.tongue.fluttershy.1";
                stringArray22[1] = "bonfie.request.tongue.fluttershy.2";
                stringArray = stringArray22;
                stringArray22[2] = "bonfie.request.tongue.fluttershy.3";
                break;
            }
            case RORRE: {
                String[] stringArray23 = new String[3];
                stringArray23[0] = "bonfie.request.tongue.rorre.1";
                stringArray23[1] = "bonfie.request.tongue.rorre.2";
                stringArray = stringArray23;
                stringArray23[2] = "bonfie.request.tongue.rorre.3";
                break;
            }
            case TSIRA: {
                String[] stringArray24 = new String[3];
                stringArray24[0] = "bonfie.request.tongue.tsira.1";
                stringArray24[1] = "bonfie.request.tongue.tsira.2";
                stringArray = stringArray24;
                stringArray24[2] = "bonfie.request.tongue.tsira.3";
                break;
            }
            case ARI: {
                String[] stringArray25 = new String[3];
                stringArray25[0] = "bonfie.request.tongue.ari.1";
                stringArray25[1] = "bonfie.request.tongue.ari.2";
                stringArray = stringArray25;
                stringArray25[2] = "bonfie.request.tongue.ari.3";
                break;
            }
            case SIERA: {
                String[] stringArray26 = new String[3];
                stringArray26[0] = "bonfie.request.tongue.siera.1";
                stringArray26[1] = "bonfie.request.tongue.siera.2";
                stringArray = stringArray26;
                stringArray26[2] = "bonfie.request.tongue.siera.3";
                break;
            }
            case MAKIMA: {
                String[] stringArray27 = new String[3];
                stringArray27[0] = "bonfie.request.tongue.makima.1";
                stringArray27[1] = "bonfie.request.tongue.makima.2";
                stringArray = stringArray27;
                stringArray27[2] = "bonfie.request.tongue.makima.3";
                break;
            }
            case FEMMI: {
                String[] stringArray28 = new String[3];
                stringArray28[0] = "bonfie.request.tongue.femmi.1";
                stringArray28[1] = "bonfie.request.tongue.femmi.2";
                stringArray = stringArray28;
                stringArray28[2] = "bonfie.request.tongue.femmi.3";
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                String[] stringArray29 = new String[1];
                stringArray = stringArray29;
                stringArray29[0] = "bonfie." + ((String)this.variant.getId()) + ".module.tongue";
                break;
            }
            case TANGLE: {
                String[] stringArray30 = new String[3];
                stringArray30[0] = "bonfie.request.tongue.tangle.1";
                stringArray30[1] = "bonfie.request.tongue.tangle.2";
                stringArray = stringArray30;
                stringArray30[2] = "bonfie.request.tongue.tangle.3";
                break;
            }
            case SAMMY: {
                String[] stringArray31 = new String[3];
                stringArray31[0] = "bonfie.request.tongue.sammy.1";
                stringArray31[1] = "bonfie.request.tongue.sammy.2";
                stringArray = stringArray31;
                stringArray31[2] = "bonfie.request.tongue.sammy.3";
                break;
            }
            case POPPI: {
                String[] stringArray32 = new String[3];
                stringArray32[0] = "bonfie.request.tongue.poppi.1";
                stringArray32[1] = "bonfie.request.tongue.poppi.2";
                stringArray = stringArray32;
                stringArray32[2] = "bonfie.request.tongue.poppi.3";
                break;
            }
            case RUBIE: {
                String[] stringArray33 = new String[3];
                stringArray33[0] = "bonfie.request.tongue.rubie.1";
                stringArray33[1] = "bonfie.request.tongue.rubie.2";
                stringArray = stringArray33;
                stringArray33[2] = "bonfie.request.tongue.rubie.3";
                break;
            }
            case GOLDIE: {
                String[] stringArray34 = new String[3];
                stringArray34[0] = "bonfie.request.tongue.goldie.1";
                stringArray34[1] = "bonfie.request.tongue.goldie.2";
                stringArray = stringArray34;
                stringArray34[2] = "bonfie.request.tongue.goldie.3";
            }
        }
        return stringArray;
    }

    public boolean hasGrindstone() {
        return this.hasGrindstone;
    }

    @Override
    public String[] moduleLinePool(Ct ct) {
        String[] stringArray;
        if (ct == Ct.SNIPER) {
            return this.sniperModuleLinePool();
        }
        block0 : switch (ct) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case LOOT: {
                switch (this.variant) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case CHIKU: {
                        String[] stringArray2 = new String[1];
                        stringArray = stringArray2;
                        stringArray2[0] = "bonfie.module.loot.chiku.1";
                        break block0;
                    }
                    case FEXA: {
                        String[] stringArray3 = new String[1];
                        stringArray = stringArray3;
                        stringArray3[0] = "bonfie.module.loot.fexa.1";
                        break block0;
                    }
                    case FRENNI: {
                        String[] stringArray4 = new String[1];
                        stringArray = stringArray4;
                        stringArray4[0] = "bonfie.module.loot.frenni.1";
                        break block0;
                    }
                    case MARIE: {
                        String[] stringArray5 = new String[1];
                        stringArray = stringArray5;
                        stringArray5[0] = "bonfie.module.loot.marie.1";
                        break block0;
                    }
                    case ELORA: {
                        String[] stringArray6 = new String[1];
                        stringArray = stringArray6;
                        stringArray6[0] = "bonfie.module.loot.elora.1";
                        break block0;
                    }
                    case LUCIA: {
                        String[] stringArray7 = new String[1];
                        stringArray = stringArray7;
                        stringArray7[0] = "bonfie.module.loot.lucia.1";
                        break block0;
                    }
                    case MALO: {
                        String[] stringArray8 = new String[1];
                        stringArray = stringArray8;
                        stringArray8[0] = "bonfie.module.loot.malo.1";
                        break block0;
                    }
                    case RENAMON: {
                        String[] stringArray9 = new String[1];
                        stringArray = stringArray9;
                        stringArray9[0] = "bonfie.module.loot.renamon.1";
                        break block0;
                    }
                    case ROXY: {
                        String[] stringArray10 = new String[1];
                        stringArray = stringArray10;
                        stringArray10[0] = "bonfie.module.loot.roxy.1";
                        break block0;
                    }
                    case MIKO: {
                        String[] stringArray11 = new String[1];
                        stringArray = stringArray11;
                        stringArray11[0] = "bonfie.module.loot.miko.1";
                        break block0;
                    }
                    case NILE: {
                        String[] stringArray12 = new String[1];
                        stringArray = stringArray12;
                        stringArray12[0] = "bonfie.module.loot.nile.1";
                        break block0;
                    }
                    case CELESTIA: {
                        String[] stringArray13 = new String[1];
                        stringArray = stringArray13;
                        stringArray13[0] = "bonfie.module.loot.celestia.1";
                        break block0;
                    }
                    case BALLORA: {
                        String[] stringArray14 = new String[1];
                        stringArray = stringArray14;
                        stringArray14[0] = "bonfie.module.loot.ballora.1";
                        break block0;
                    }
                    case FFREDDY: {
                        String[] stringArray15 = new String[1];
                        stringArray = stringArray15;
                        stringArray15[0] = "bonfie.module.loot.ffreddy.1";
                        break block0;
                    }
                    case FFOXY: {
                        String[] stringArray16 = new String[1];
                        stringArray = stringArray16;
                        stringArray16[0] = "bonfie.module.loot.ffoxy.1";
                        break block0;
                    }
                    case LOLBIT: {
                        String[] stringArray17 = new String[1];
                        stringArray = stringArray17;
                        stringArray17[0] = "bonfie.module.loot.lolbit.1";
                        break block0;
                    }
                    case ANKHA: {
                        String[] stringArray18 = new String[1];
                        stringArray = stringArray18;
                        stringArray18[0] = "bonfie.module.loot.ankha.1";
                        break block0;
                    }
                    case VILMA: {
                        String[] stringArray19 = new String[1];
                        stringArray = stringArray19;
                        stringArray19[0] = "bonfie.module.loot.vilma.1";
                        break block0;
                    }
                    case ELIZA: {
                        String[] stringArray20 = new String[1];
                        stringArray = stringArray20;
                        stringArray20[0] = "bonfie.module.loot.eliza.1";
                        break block0;
                    }
                    case ENNI: {
                        String[] stringArray21 = new String[1];
                        stringArray = stringArray21;
                        stringArray21[0] = "bonfie.module.loot.enni.1";
                        break block0;
                    }
                    case FLUTTERSHY: {
                        String[] stringArray22 = new String[1];
                        stringArray = stringArray22;
                        stringArray22[0] = "bonfie.module.loot.fluttershy.1";
                        break block0;
                    }
                    case RORRE: {
                        String[] stringArray23 = new String[1];
                        stringArray = stringArray23;
                        stringArray23[0] = "bonfie.module.loot.rorre.1";
                        break block0;
                    }
                    case TSIRA: {
                        String[] stringArray24 = new String[1];
                        stringArray = stringArray24;
                        stringArray24[0] = "bonfie.module.loot.tsira.1";
                        break block0;
                    }
                    case ARI: {
                        String[] stringArray25 = new String[1];
                        stringArray = stringArray25;
                        stringArray25[0] = "bonfie.module.loot.ari.1";
                        break block0;
                    }
                    case SIERA: {
                        String[] stringArray26 = new String[1];
                        stringArray = stringArray26;
                        stringArray26[0] = "bonfie.module.loot.siera.1";
                        break block0;
                    }
                    case MAKIMA: {
                        String[] stringArray27 = new String[1];
                        stringArray = stringArray27;
                        stringArray27[0] = "bonfie.module.loot.makima.1";
                        break block0;
                    }
                    case FEMMI: {
                        String[] stringArray28 = new String[1];
                        stringArray = stringArray28;
                        stringArray28[0] = "bonfie.module.loot.femmi.1";
                        break block0;
                    }
                    case NYX: 
                    case SKELLIGA: 
                    case KABOOM: {
                        String[] stringArray29 = new String[1];
                        stringArray = stringArray29;
                        stringArray29[0] = "bonfie." + ((String)this.variant.getId()) + ".module.loot";
                        break block0;
                    }
                    case TANGLE: {
                        String[] stringArray30 = new String[1];
                        stringArray = stringArray30;
                        stringArray30[0] = "bonfie.module.loot.tangle.1";
                        break block0;
                    }
                    case SAMMY: {
                        String[] stringArray31 = new String[1];
                        stringArray = stringArray31;
                        stringArray31[0] = "bonfie.module.loot.sammy.1";
                        break block0;
                    }
                    case POPPI: {
                        String[] stringArray32 = new String[1];
                        stringArray = stringArray32;
                        stringArray32[0] = "bonfie.module.loot.poppi.1";
                        break block0;
                    }
                    case RUBIE: {
                        String[] stringArray33 = new String[1];
                        stringArray = stringArray33;
                        stringArray33[0] = "bonfie.module.loot.rubie.1";
                        break block0;
                    }
                    case GOLDIE: 
                }
                String[] stringArray34 = new String[1];
                stringArray = stringArray34;
                stringArray34[0] = "bonfie.module.loot.goldie.1";
                break;
            }
            case FLAMETHROWER: {
                switch (this.variant) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case CHIKU: {
                        String[] stringArray35 = new String[1];
                        stringArray = stringArray35;
                        stringArray35[0] = "bonfie.module.flamethrower.chiku.1";
                        break block0;
                    }
                    case FEXA: {
                        String[] stringArray36 = new String[1];
                        stringArray = stringArray36;
                        stringArray36[0] = "bonfie.module.flamethrower.fexa.1";
                        break block0;
                    }
                    case FRENNI: {
                        String[] stringArray37 = new String[1];
                        stringArray = stringArray37;
                        stringArray37[0] = "bonfie.module.flamethrower.frenni.1";
                        break block0;
                    }
                    case MARIE: {
                        String[] stringArray38 = new String[1];
                        stringArray = stringArray38;
                        stringArray38[0] = "bonfie.module.flamethrower.marie.1";
                        break block0;
                    }
                    case ELORA: {
                        String[] stringArray39 = new String[1];
                        stringArray = stringArray39;
                        stringArray39[0] = "bonfie.module.flamethrower.elora.1";
                        break block0;
                    }
                    case LUCIA: {
                        String[] stringArray40 = new String[1];
                        stringArray = stringArray40;
                        stringArray40[0] = "bonfie.module.flamethrower.lucia.1";
                        break block0;
                    }
                    case MALO: {
                        String[] stringArray41 = new String[1];
                        stringArray = stringArray41;
                        stringArray41[0] = "bonfie.module.flamethrower.malo.1";
                        break block0;
                    }
                    case RENAMON: {
                        String[] stringArray42 = new String[1];
                        stringArray = stringArray42;
                        stringArray42[0] = "bonfie.module.flamethrower.renamon.1";
                        break block0;
                    }
                    case ROXY: {
                        String[] stringArray43 = new String[1];
                        stringArray = stringArray43;
                        stringArray43[0] = "bonfie.module.flamethrower.roxy.1";
                        break block0;
                    }
                    case MIKO: {
                        String[] stringArray44 = new String[1];
                        stringArray = stringArray44;
                        stringArray44[0] = "bonfie.module.flamethrower.miko.1";
                        break block0;
                    }
                    case NILE: {
                        String[] stringArray45 = new String[1];
                        stringArray = stringArray45;
                        stringArray45[0] = "bonfie.module.flamethrower.nile.1";
                        break block0;
                    }
                    case CELESTIA: {
                        String[] stringArray46 = new String[1];
                        stringArray = stringArray46;
                        stringArray46[0] = "bonfie.module.flamethrower.celestia.1";
                        break block0;
                    }
                    case BALLORA: {
                        String[] stringArray47 = new String[1];
                        stringArray = stringArray47;
                        stringArray47[0] = "bonfie.module.flamethrower.ballora.1";
                        break block0;
                    }
                    case FFREDDY: {
                        String[] stringArray48 = new String[1];
                        stringArray = stringArray48;
                        stringArray48[0] = "bonfie.module.flamethrower.ffreddy.1";
                        break block0;
                    }
                    case FFOXY: {
                        String[] stringArray49 = new String[1];
                        stringArray = stringArray49;
                        stringArray49[0] = "bonfie.module.flamethrower.ffoxy.1";
                        break block0;
                    }
                    case LOLBIT: {
                        String[] stringArray50 = new String[1];
                        stringArray = stringArray50;
                        stringArray50[0] = "bonfie.module.flamethrower.lolbit.1";
                        break block0;
                    }
                    case ANKHA: {
                        String[] stringArray51 = new String[1];
                        stringArray = stringArray51;
                        stringArray51[0] = "bonfie.module.flamethrower.ankha.1";
                        break block0;
                    }
                    case VILMA: {
                        String[] stringArray52 = new String[1];
                        stringArray = stringArray52;
                        stringArray52[0] = "bonfie.module.flamethrower.vilma.1";
                        break block0;
                    }
                    case ELIZA: {
                        String[] stringArray53 = new String[1];
                        stringArray = stringArray53;
                        stringArray53[0] = "bonfie.module.flamethrower.eliza.1";
                        break block0;
                    }
                    case ENNI: {
                        String[] stringArray54 = new String[1];
                        stringArray = stringArray54;
                        stringArray54[0] = "bonfie.module.flamethrower.enni.1";
                        break block0;
                    }
                    case FLUTTERSHY: {
                        String[] stringArray55 = new String[1];
                        stringArray = stringArray55;
                        stringArray55[0] = "bonfie.module.flamethrower.fluttershy.1";
                        break block0;
                    }
                    case RORRE: {
                        String[] stringArray56 = new String[1];
                        stringArray = stringArray56;
                        stringArray56[0] = "bonfie.module.flamethrower.rorre.1";
                        break block0;
                    }
                    case TSIRA: {
                        String[] stringArray57 = new String[1];
                        stringArray = stringArray57;
                        stringArray57[0] = "bonfie.module.flamethrower.tsira.1";
                        break block0;
                    }
                    case ARI: {
                        String[] stringArray58 = new String[1];
                        stringArray = stringArray58;
                        stringArray58[0] = "bonfie.module.flamethrower.ari.1";
                        break block0;
                    }
                    case SIERA: {
                        String[] stringArray59 = new String[1];
                        stringArray = stringArray59;
                        stringArray59[0] = "bonfie.module.flamethrower.siera.1";
                        break block0;
                    }
                    case MAKIMA: {
                        String[] stringArray60 = new String[1];
                        stringArray = stringArray60;
                        stringArray60[0] = "bonfie.module.flamethrower.makima.1";
                        break block0;
                    }
                    case FEMMI: {
                        String[] stringArray61 = new String[1];
                        stringArray = stringArray61;
                        stringArray61[0] = "bonfie.module.flamethrower.femmi.1";
                        break block0;
                    }
                    case NYX: 
                    case SKELLIGA: 
                    case KABOOM: {
                        String[] stringArray62 = new String[1];
                        stringArray = stringArray62;
                        stringArray62[0] = "bonfie." + ((String)this.variant.getId()) + ".module.flamethrower";
                        break block0;
                    }
                    case TANGLE: {
                        String[] stringArray63 = new String[1];
                        stringArray = stringArray63;
                        stringArray63[0] = "bonfie.module.flamethrower.tangle.1";
                        break block0;
                    }
                    case SAMMY: {
                        String[] stringArray64 = new String[1];
                        stringArray = stringArray64;
                        stringArray64[0] = "bonfie.module.flamethrower.sammy.1";
                        break block0;
                    }
                    case POPPI: {
                        String[] stringArray65 = new String[1];
                        stringArray = stringArray65;
                        stringArray65[0] = "bonfie.module.flamethrower.poppi.1";
                        break block0;
                    }
                    case RUBIE: {
                        String[] stringArray66 = new String[1];
                        stringArray = stringArray66;
                        stringArray66[0] = "bonfie.module.flamethrower.rubie.1";
                        break block0;
                    }
                    case GOLDIE: 
                }
                String[] stringArray67 = new String[1];
                stringArray = stringArray67;
                stringArray67[0] = "bonfie.module.flamethrower.goldie.1";
                break;
            }
            case FAST_ROCKETS: {
                switch (this.variant) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case CHIKU: {
                        String[] stringArray68 = new String[1];
                        stringArray = stringArray68;
                        stringArray68[0] = "bonfie.module.fast_rockets.chiku.1";
                        break block0;
                    }
                    case FEXA: {
                        String[] stringArray69 = new String[1];
                        stringArray = stringArray69;
                        stringArray69[0] = "bonfie.module.fast_rockets.fexa.1";
                        break block0;
                    }
                    case FRENNI: {
                        String[] stringArray70 = new String[1];
                        stringArray = stringArray70;
                        stringArray70[0] = "bonfie.module.fast_rockets.frenni.1";
                        break block0;
                    }
                    case MARIE: {
                        String[] stringArray71 = new String[1];
                        stringArray = stringArray71;
                        stringArray71[0] = "bonfie.module.fast_rockets.marie.1";
                        break block0;
                    }
                    case ELORA: {
                        String[] stringArray72 = new String[1];
                        stringArray = stringArray72;
                        stringArray72[0] = "bonfie.module.fast_rockets.elora.1";
                        break block0;
                    }
                    case LUCIA: {
                        String[] stringArray73 = new String[1];
                        stringArray = stringArray73;
                        stringArray73[0] = "bonfie.module.fast_rockets.lucia.1";
                        break block0;
                    }
                    case MALO: {
                        String[] stringArray74 = new String[1];
                        stringArray = stringArray74;
                        stringArray74[0] = "bonfie.module.fast_rockets.malo.1";
                        break block0;
                    }
                    case RENAMON: {
                        String[] stringArray75 = new String[1];
                        stringArray = stringArray75;
                        stringArray75[0] = "bonfie.module.fast_rockets.renamon.1";
                        break block0;
                    }
                    case ROXY: {
                        String[] stringArray76 = new String[1];
                        stringArray = stringArray76;
                        stringArray76[0] = "bonfie.module.fast_rockets.roxy.1";
                        break block0;
                    }
                    case MIKO: {
                        String[] stringArray77 = new String[1];
                        stringArray = stringArray77;
                        stringArray77[0] = "bonfie.module.fast_rockets.miko.1";
                        break block0;
                    }
                    case NILE: {
                        String[] stringArray78 = new String[1];
                        stringArray = stringArray78;
                        stringArray78[0] = "bonfie.module.fast_rockets.nile.1";
                        break block0;
                    }
                    case CELESTIA: {
                        String[] stringArray79 = new String[1];
                        stringArray = stringArray79;
                        stringArray79[0] = "bonfie.module.fast_rockets.celestia.1";
                        break block0;
                    }
                    case BALLORA: {
                        String[] stringArray80 = new String[1];
                        stringArray = stringArray80;
                        stringArray80[0] = "bonfie.module.fast_rockets.ballora.1";
                        break block0;
                    }
                    case FFREDDY: {
                        String[] stringArray81 = new String[1];
                        stringArray = stringArray81;
                        stringArray81[0] = "bonfie.module.fast_rockets.ffreddy.1";
                        break block0;
                    }
                    case FFOXY: {
                        String[] stringArray82 = new String[1];
                        stringArray = stringArray82;
                        stringArray82[0] = "bonfie.module.fast_rockets.ffoxy.1";
                        break block0;
                    }
                    case LOLBIT: {
                        String[] stringArray83 = new String[1];
                        stringArray = stringArray83;
                        stringArray83[0] = "bonfie.module.fast_rockets.lolbit.1";
                        break block0;
                    }
                    case ANKHA: {
                        String[] stringArray84 = new String[1];
                        stringArray = stringArray84;
                        stringArray84[0] = "bonfie.module.fast_rockets.ankha.1";
                        break block0;
                    }
                    case VILMA: {
                        String[] stringArray85 = new String[1];
                        stringArray = stringArray85;
                        stringArray85[0] = "bonfie.module.fast_rockets.vilma.1";
                        break block0;
                    }
                    case ELIZA: {
                        String[] stringArray86 = new String[1];
                        stringArray = stringArray86;
                        stringArray86[0] = "bonfie.module.fast_rockets.eliza.1";
                        break block0;
                    }
                    case ENNI: {
                        String[] stringArray87 = new String[1];
                        stringArray = stringArray87;
                        stringArray87[0] = "bonfie.module.fast_rockets.enni.1";
                        break block0;
                    }
                    case FLUTTERSHY: {
                        String[] stringArray88 = new String[1];
                        stringArray = stringArray88;
                        stringArray88[0] = "bonfie.module.fast_rockets.fluttershy.1";
                        break block0;
                    }
                    case RORRE: {
                        String[] stringArray89 = new String[1];
                        stringArray = stringArray89;
                        stringArray89[0] = "bonfie.module.fast_rockets.rorre.1";
                        break block0;
                    }
                    case TSIRA: {
                        String[] stringArray90 = new String[1];
                        stringArray = stringArray90;
                        stringArray90[0] = "bonfie.module.fast_rockets.tsira.1";
                        break block0;
                    }
                    case ARI: {
                        String[] stringArray91 = new String[1];
                        stringArray = stringArray91;
                        stringArray91[0] = "bonfie.module.fast_rockets.ari.1";
                        break block0;
                    }
                    case SIERA: {
                        String[] stringArray92 = new String[1];
                        stringArray = stringArray92;
                        stringArray92[0] = "bonfie.module.fast_rockets.siera.1";
                        break block0;
                    }
                    case MAKIMA: {
                        String[] stringArray93 = new String[1];
                        stringArray = stringArray93;
                        stringArray93[0] = "bonfie.module.fast_rockets.makima.1";
                        break block0;
                    }
                    case FEMMI: {
                        String[] stringArray94 = new String[1];
                        stringArray = stringArray94;
                        stringArray94[0] = "bonfie.module.fast_rockets.femmi.1";
                        break block0;
                    }
                    case NYX: 
                    case SKELLIGA: 
                    case KABOOM: {
                        String[] stringArray95 = new String[1];
                        stringArray = stringArray95;
                        stringArray95[0] = "bonfie." + ((String)this.variant.getId()) + ".module.fast_rockets";
                        break block0;
                    }
                    case TANGLE: {
                        String[] stringArray96 = new String[1];
                        stringArray = stringArray96;
                        stringArray96[0] = "bonfie.module.fast_rockets.tangle.1";
                        break block0;
                    }
                    case SAMMY: {
                        String[] stringArray97 = new String[1];
                        stringArray = stringArray97;
                        stringArray97[0] = "bonfie.module.fast_rockets.sammy.1";
                        break block0;
                    }
                    case POPPI: {
                        String[] stringArray98 = new String[1];
                        stringArray = stringArray98;
                        stringArray98[0] = "bonfie.module.fast_rockets.poppi.1";
                        break block0;
                    }
                    case RUBIE: {
                        String[] stringArray99 = new String[1];
                        stringArray = stringArray99;
                        stringArray99[0] = "bonfie.module.fast_rockets.rubie.1";
                        break block0;
                    }
                    case GOLDIE: 
                }
                String[] stringArray100 = new String[1];
                stringArray = stringArray100;
                stringArray100[0] = "bonfie.module.fast_rockets.goldie.1";
                break;
            }
            case FORCE_SHIELD: {
                switch (this.variant) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case CHIKU: {
                        String[] stringArray101 = new String[1];
                        stringArray = stringArray101;
                        stringArray101[0] = "bonfie.module.force_shield.chiku.1";
                        break block0;
                    }
                    case FEXA: {
                        String[] stringArray102 = new String[1];
                        stringArray = stringArray102;
                        stringArray102[0] = "bonfie.module.force_shield.fexa.1";
                        break block0;
                    }
                    case FRENNI: {
                        String[] stringArray103 = new String[1];
                        stringArray = stringArray103;
                        stringArray103[0] = "bonfie.module.force_shield.frenni.1";
                        break block0;
                    }
                    case MARIE: {
                        String[] stringArray104 = new String[1];
                        stringArray = stringArray104;
                        stringArray104[0] = "bonfie.module.force_shield.marie.1";
                        break block0;
                    }
                    case ELORA: {
                        String[] stringArray105 = new String[1];
                        stringArray = stringArray105;
                        stringArray105[0] = "bonfie.module.force_shield.elora.1";
                        break block0;
                    }
                    case LUCIA: {
                        String[] stringArray106 = new String[1];
                        stringArray = stringArray106;
                        stringArray106[0] = "bonfie.module.force_shield.lucia.1";
                        break block0;
                    }
                    case MALO: {
                        String[] stringArray107 = new String[1];
                        stringArray = stringArray107;
                        stringArray107[0] = "bonfie.module.force_shield.malo.1";
                        break block0;
                    }
                    case RENAMON: {
                        String[] stringArray108 = new String[1];
                        stringArray = stringArray108;
                        stringArray108[0] = "bonfie.module.force_shield.renamon.1";
                        break block0;
                    }
                    case ROXY: {
                        String[] stringArray109 = new String[1];
                        stringArray = stringArray109;
                        stringArray109[0] = "bonfie.module.force_shield.roxy.1";
                        break block0;
                    }
                    case MIKO: {
                        String[] stringArray110 = new String[1];
                        stringArray = stringArray110;
                        stringArray110[0] = "bonfie.module.force_shield.miko.1";
                        break block0;
                    }
                    case NILE: {
                        String[] stringArray111 = new String[1];
                        stringArray = stringArray111;
                        stringArray111[0] = "bonfie.module.force_shield.nile.1";
                        break block0;
                    }
                    case CELESTIA: {
                        String[] stringArray112 = new String[1];
                        stringArray = stringArray112;
                        stringArray112[0] = "bonfie.module.force_shield.celestia.1";
                        break block0;
                    }
                    case BALLORA: {
                        String[] stringArray113 = new String[1];
                        stringArray = stringArray113;
                        stringArray113[0] = "bonfie.module.force_shield.ballora.1";
                        break block0;
                    }
                    case FFREDDY: {
                        String[] stringArray114 = new String[1];
                        stringArray = stringArray114;
                        stringArray114[0] = "bonfie.module.force_shield.ffreddy.1";
                        break block0;
                    }
                    case FFOXY: {
                        String[] stringArray115 = new String[1];
                        stringArray = stringArray115;
                        stringArray115[0] = "bonfie.module.force_shield.ffoxy.1";
                        break block0;
                    }
                    case LOLBIT: {
                        String[] stringArray116 = new String[1];
                        stringArray = stringArray116;
                        stringArray116[0] = "bonfie.module.force_shield.lolbit.1";
                        break block0;
                    }
                    case ANKHA: {
                        String[] stringArray117 = new String[1];
                        stringArray = stringArray117;
                        stringArray117[0] = "bonfie.module.force_shield.ankha.1";
                        break block0;
                    }
                    case VILMA: {
                        String[] stringArray118 = new String[1];
                        stringArray = stringArray118;
                        stringArray118[0] = "bonfie.module.force_shield.vilma.1";
                        break block0;
                    }
                    case ELIZA: {
                        String[] stringArray119 = new String[1];
                        stringArray = stringArray119;
                        stringArray119[0] = "bonfie.module.force_shield.eliza.1";
                        break block0;
                    }
                    case ENNI: {
                        String[] stringArray120 = new String[1];
                        stringArray = stringArray120;
                        stringArray120[0] = "bonfie.module.force_shield.enni.1";
                        break block0;
                    }
                    case FLUTTERSHY: {
                        String[] stringArray121 = new String[1];
                        stringArray = stringArray121;
                        stringArray121[0] = "bonfie.module.force_shield.fluttershy.1";
                        break block0;
                    }
                    case RORRE: {
                        String[] stringArray122 = new String[1];
                        stringArray = stringArray122;
                        stringArray122[0] = "bonfie.module.force_shield.rorre.1";
                        break block0;
                    }
                    case TSIRA: {
                        String[] stringArray123 = new String[1];
                        stringArray = stringArray123;
                        stringArray123[0] = "bonfie.module.force_shield.tsira.1";
                        break block0;
                    }
                    case ARI: {
                        String[] stringArray124 = new String[1];
                        stringArray = stringArray124;
                        stringArray124[0] = "bonfie.module.force_shield.ari.1";
                        break block0;
                    }
                    case SIERA: {
                        String[] stringArray125 = new String[1];
                        stringArray = stringArray125;
                        stringArray125[0] = "bonfie.module.force_shield.siera.1";
                        break block0;
                    }
                    case MAKIMA: {
                        String[] stringArray126 = new String[1];
                        stringArray = stringArray126;
                        stringArray126[0] = "bonfie.module.force_shield.makima.1";
                        break block0;
                    }
                    case FEMMI: {
                        String[] stringArray127 = new String[1];
                        stringArray = stringArray127;
                        stringArray127[0] = "bonfie.module.force_shield.femmi.1";
                        break block0;
                    }
                    case NYX: 
                    case SKELLIGA: 
                    case KABOOM: {
                        String[] stringArray128 = new String[1];
                        stringArray = stringArray128;
                        stringArray128[0] = "bonfie." + ((String)this.variant.getId()) + ".module.force_shield";
                        break block0;
                    }
                    case TANGLE: {
                        String[] stringArray129 = new String[1];
                        stringArray = stringArray129;
                        stringArray129[0] = "bonfie.module.force_shield.tangle.1";
                        break block0;
                    }
                    case SAMMY: {
                        String[] stringArray130 = new String[1];
                        stringArray = stringArray130;
                        stringArray130[0] = "bonfie.module.force_shield.sammy.1";
                        break block0;
                    }
                    case POPPI: {
                        String[] stringArray131 = new String[1];
                        stringArray = stringArray131;
                        stringArray131[0] = "bonfie.module.force_shield.poppi.1";
                        break block0;
                    }
                    case RUBIE: {
                        String[] stringArray132 = new String[1];
                        stringArray = stringArray132;
                        stringArray132[0] = "bonfie.module.force_shield.rubie.1";
                        break block0;
                    }
                    case GOLDIE: 
                }
                String[] stringArray133 = new String[1];
                stringArray = stringArray133;
                stringArray133[0] = "bonfie.module.force_shield.goldie.1";
                break;
            }
            case UNIVERSAL: {
                switch (this.variant) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case CHIKU: {
                        String[] stringArray134 = new String[1];
                        stringArray = stringArray134;
                        stringArray134[0] = "bonfie.module.universal.chiku.1";
                        break block0;
                    }
                    case FEXA: {
                        String[] stringArray135 = new String[1];
                        stringArray = stringArray135;
                        stringArray135[0] = "bonfie.module.universal.fexa.1";
                        break block0;
                    }
                    case FRENNI: {
                        String[] stringArray136 = new String[1];
                        stringArray = stringArray136;
                        stringArray136[0] = "bonfie.module.universal.frenni.1";
                        break block0;
                    }
                    case MARIE: {
                        String[] stringArray137 = new String[1];
                        stringArray = stringArray137;
                        stringArray137[0] = "bonfie.module.universal.marie.1";
                        break block0;
                    }
                    case ELORA: {
                        String[] stringArray138 = new String[1];
                        stringArray = stringArray138;
                        stringArray138[0] = "bonfie.module.universal.elora.1";
                        break block0;
                    }
                    case LUCIA: {
                        String[] stringArray139 = new String[1];
                        stringArray = stringArray139;
                        stringArray139[0] = "bonfie.module.universal.lucia.1";
                        break block0;
                    }
                    case MALO: {
                        String[] stringArray140 = new String[1];
                        stringArray = stringArray140;
                        stringArray140[0] = "bonfie.module.universal.malo.1";
                        break block0;
                    }
                    case RENAMON: {
                        String[] stringArray141 = new String[1];
                        stringArray = stringArray141;
                        stringArray141[0] = "bonfie.module.universal.renamon.1";
                        break block0;
                    }
                    case ROXY: {
                        String[] stringArray142 = new String[1];
                        stringArray = stringArray142;
                        stringArray142[0] = "bonfie.module.universal.roxy.1";
                        break block0;
                    }
                    case MIKO: {
                        String[] stringArray143 = new String[1];
                        stringArray = stringArray143;
                        stringArray143[0] = "bonfie.module.universal.miko.1";
                        break block0;
                    }
                    case NILE: {
                        String[] stringArray144 = new String[1];
                        stringArray = stringArray144;
                        stringArray144[0] = "bonfie.module.universal.nile.1";
                        break block0;
                    }
                    case CELESTIA: {
                        String[] stringArray145 = new String[1];
                        stringArray = stringArray145;
                        stringArray145[0] = "bonfie.module.universal.celestia.1";
                        break block0;
                    }
                    case BALLORA: {
                        String[] stringArray146 = new String[1];
                        stringArray = stringArray146;
                        stringArray146[0] = "bonfie.module.universal.ballora.1";
                        break block0;
                    }
                    case FFREDDY: {
                        String[] stringArray147 = new String[1];
                        stringArray = stringArray147;
                        stringArray147[0] = "bonfie.module.universal.ffreddy.1";
                        break block0;
                    }
                    case FFOXY: {
                        String[] stringArray148 = new String[1];
                        stringArray = stringArray148;
                        stringArray148[0] = "bonfie.module.universal.ffoxy.1";
                        break block0;
                    }
                    case LOLBIT: {
                        String[] stringArray149 = new String[1];
                        stringArray = stringArray149;
                        stringArray149[0] = "bonfie.module.universal.lolbit.1";
                        break block0;
                    }
                    case ANKHA: {
                        String[] stringArray150 = new String[1];
                        stringArray = stringArray150;
                        stringArray150[0] = "bonfie.module.universal.ankha.1";
                        break block0;
                    }
                    case VILMA: {
                        String[] stringArray151 = new String[1];
                        stringArray = stringArray151;
                        stringArray151[0] = "bonfie.module.universal.vilma.1";
                        break block0;
                    }
                    case ELIZA: {
                        String[] stringArray152 = new String[1];
                        stringArray = stringArray152;
                        stringArray152[0] = "bonfie.module.universal.eliza.1";
                        break block0;
                    }
                    case ENNI: {
                        String[] stringArray153 = new String[1];
                        stringArray = stringArray153;
                        stringArray153[0] = "bonfie.module.universal.enni.1";
                        break block0;
                    }
                    case FLUTTERSHY: {
                        String[] stringArray154 = new String[1];
                        stringArray = stringArray154;
                        stringArray154[0] = "bonfie.module.universal.fluttershy.1";
                        break block0;
                    }
                    case RORRE: {
                        String[] stringArray155 = new String[1];
                        stringArray = stringArray155;
                        stringArray155[0] = "bonfie.module.universal.rorre.1";
                        break block0;
                    }
                    case TSIRA: {
                        String[] stringArray156 = new String[1];
                        stringArray = stringArray156;
                        stringArray156[0] = "bonfie.module.universal.tsira.1";
                        break block0;
                    }
                    case ARI: {
                        String[] stringArray157 = new String[1];
                        stringArray = stringArray157;
                        stringArray157[0] = "bonfie.module.universal.ari.1";
                        break block0;
                    }
                    case SIERA: {
                        String[] stringArray158 = new String[1];
                        stringArray = stringArray158;
                        stringArray158[0] = "bonfie.module.universal.siera.1";
                        break block0;
                    }
                    case MAKIMA: {
                        String[] stringArray159 = new String[1];
                        stringArray = stringArray159;
                        stringArray159[0] = "bonfie.module.universal.makima.1";
                        break block0;
                    }
                    case FEMMI: {
                        String[] stringArray160 = new String[1];
                        stringArray = stringArray160;
                        stringArray160[0] = "bonfie.module.universal.femmi.1";
                        break block0;
                    }
                    case NYX: 
                    case SKELLIGA: 
                    case KABOOM: {
                        String[] stringArray161 = new String[1];
                        stringArray = stringArray161;
                        stringArray161[0] = "bonfie." + ((String)this.variant.getId()) + ".module.universal";
                        break block0;
                    }
                    case TANGLE: {
                        String[] stringArray162 = new String[1];
                        stringArray = stringArray162;
                        stringArray162[0] = "bonfie.module.universal.tangle.1";
                        break block0;
                    }
                    case SAMMY: {
                        String[] stringArray163 = new String[1];
                        stringArray = stringArray163;
                        stringArray163[0] = "bonfie.module.universal.sammy.1";
                        break block0;
                    }
                    case POPPI: {
                        String[] stringArray164 = new String[1];
                        stringArray = stringArray164;
                        stringArray164[0] = "bonfie.module.universal.poppi.1";
                        break block0;
                    }
                    case RUBIE: {
                        String[] stringArray165 = new String[1];
                        stringArray = stringArray165;
                        stringArray165[0] = "bonfie.module.universal.rubie.1";
                        break block0;
                    }
                    case GOLDIE: 
                }
                String[] stringArray166 = new String[1];
                stringArray = stringArray166;
                stringArray166[0] = "bonfie.module.universal.goldie.1";
                break;
            }
            case SNIPER: {
                stringArray = this.sniperModuleLinePool();
            }
        }
        return stringArray;
    }

    @Override
    public boolean hasOwnEyes() {
        return this.variant.hasOwnEyes() || this.getStyle().hasOwnEyes();
    }

   public String[] personalGestures() {
      if (this.variant.isMobGirl()) {
         return yR.idle(this.variant.getId());
      } else {
         String[] var1 = tA.personal(this.girlAssetId());
         if (this.variant == CompanionVariant.VILMA) {
            var1 = Arrays.stream(var1).filter(a -> !zQ.SCENE_CLIPS.contains(a)).toArray(String[]::new);
         }

         String var2 = this.getStyle() == GirlStyle.FFREDDY_BONBON ? "ffreddy_bonbon" : (this.getStyle() == GirlStyle.FFREDDY_BONNET ? "ffreddy_bonnet" : null);
         if (var2 != null) {
            String[] var3 = tA.personal(var2);
            String[] var4 = Arrays.copyOf(var1, var1.length + var3.length);
            System.arraycopy(var3, 0, var4, var1.length, var3.length);
            var1 = var4;
         }

         if (var1.length > 0 && this.variant != CompanionVariant.CHIKU && this.variant != CompanionVariant.FEXA && this.variant != CompanionVariant.FRENNI) {
            return var1;
         } else {
            String[] var5 = switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
               case 1, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 25, 26, 27, 28, 29, 30, 31, 32, 33 -> new String[]{
                  "fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"
               };
               case 2, 3, 4 -> yR.idle(this.variant.getId());
               case 5, 6 -> yT.idle(this.variant.getId());
               case 19 -> new String[]{"frenni_slow_nod", "frenni_hug_self", "frenni_sway", "frenni_wave_slow", "frenni_sleepy", "hand_flex"};
               case 20 -> new String[]{"fexa_ear_flick", "fexa_prowl", "fexa_salute", "fexa_swagger", "fexa_pounce", "hand_flex"};
               case 21 -> new String[]{"hand_flex", "chiku_taste", "chiku_flap", "chiku_spin", "chiku_peck"};
               case 22 -> new String[]{"fix_hair", "fix_dress", "stretch", "warm_hands", "nod_smile", "hand_flex"};
               case 23 -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case 24 -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case 34 -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case 35 -> new String[]{"head_tilt_left", "head_tilt_right", "hand_flex", "fix_hair"};
               default -> throw new IncompatibleClassChangeError();
            };
            if (var1.length == 0) {
               return var5;
            } else {
               String[] var6 = Arrays.copyOf(var5, var5.length + var1.length);
               System.arraycopy(var1, 0, var6, var5.length, var1.length);
               return var6;
            }
         }
      }
   }

    @Override
    public String[] missileLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[5];
                stringArray2[0] = "bonfie.companion_girl_entity.282";
                stringArray2[1] = "bonfie.companion_girl_entity.283";
                stringArray2[2] = "bonfie.companion_girl_entity.284";
                stringArray2[3] = "bonfie.companion_girl_entity.285";
                stringArray = stringArray2;
                stringArray2[4] = "bonfie.companion_girl_entity.286";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[5];
                stringArray3[0] = "bonfie.companion_girl_entity.287";
                stringArray3[1] = "bonfie.companion_girl_entity.288";
                stringArray3[2] = "bonfie.companion_girl_entity.289";
                stringArray3[3] = "bonfie.companion_girl_entity.290";
                stringArray = stringArray3;
                stringArray3[4] = "bonfie.companion_girl_entity.291";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[5];
                stringArray4[0] = "bonfie.companion_girl_entity.292";
                stringArray4[1] = "bonfie.companion_girl_entity.293";
                stringArray4[2] = "bonfie.companion_girl_entity.294";
                stringArray4[3] = "bonfie.companion_girl_entity.295";
                stringArray = stringArray4;
                stringArray4[4] = "bonfie.companion_girl_entity.296";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[5];
                stringArray5[0] = "bonfie.companion_girl_entity.474";
                stringArray5[1] = "bonfie.companion_girl_entity.475";
                stringArray5[2] = "bonfie.companion_girl_entity.476";
                stringArray5[3] = "bonfie.companion_girl_entity.477";
                stringArray = stringArray5;
                stringArray5[4] = "bonfie.companion_girl_entity.478";
                break;
            }
            case ELORA: {
                stringArray = yf.missile();
                break;
            }
            case LUCIA: {
                stringArray = yE.missile();
                break;
            }
            case MALO: {
                stringArray = yH.missile();
                break;
            }
            case RENAMON: {
                stringArray = zh.missile();
                break;
            }
            case ROXY: {
                stringArray = zl.missile();
                break;
            }
            case MIKO: {
                stringArray = yI.missile();
                break;
            }
            case NILE: {
                stringArray = yX.missile();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.missile();
                break;
            }
            case BALLORA: {
                stringArray = xM.missile();
                break;
            }
            case FFREDDY: {
                stringArray = yr.missile();
                break;
            }
            case FFOXY: {
                stringArray = yn.missile();
                break;
            }
            case LOLBIT: {
                stringArray = yD.missile();
                break;
            }
            case ANKHA: {
                stringArray = xC.missile();
                break;
            }
            case VILMA: {
                stringArray = zR.missile();
                break;
            }
            case ELIZA: {
                stringArray = yd.missile();
                break;
            }
            case ENNI: {
                stringArray = yi.missile();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.missile();
                break;
            }
            case RORRE: {
                stringArray = zk.missile();
                break;
            }
            case TSIRA: {
                stringArray = zO.missile();
                break;
            }
            case ARI: {
                stringArray = xE.missile();
                break;
            }
            case SIERA: {
                stringArray = zp.missile();
                break;
            }
            case MAKIMA: {
                stringArray = yG.missile();
                break;
            }
            case FEMMI: {
                stringArray = yk.missile();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.missile(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.missile();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.missile();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.missile();
                break;
            }
            case RUBIE: {
                stringArray = zm.missile();
                break;
            }
            case GOLDIE: {
                stringArray = yB.missile();
            }
        }
        return stringArray;
    }

    @Override
    public boolean buffBoosted() {
        return this.variant == CompanionVariant.FRENNI && this.hasBrewingStand;
    }

    @Override
    protected void showHurtFace(class_1282 class_12822) {
        if (this.variant == CompanionVariant.KABOOM) {
            this.triggerSurpriseFace(32);
        } else {
            super.showHurtFace(class_12822);
        }
    }

    @Override
    public boolean fireRiderBullet(class_1657 class_16572) {
        if (this.variant == CompanionVariant.NYX) {
            if (!(class_16572 instanceof class_3222)) {
                return false;
            }
            class_3222 class_32222 = (class_3222)class_16572;
            boolean bl = yZ.active(this);
            yZ.held(this, class_32222, true);
            return !bl && yZ.active(this);
        }
        return super.fireRiderBullet(class_16572);
    }

    @Override
    public String sleepInviteLine() {
        return "bonfie.sleep.invite." + ((String)this.variant.name().toLowerCase(Locale.ROOT)) + "." + ((int)(1 + this.method_6051().method_43048(6)));
    }

    @Override
    public boolean hasGlowingHearts() {
        return this.variant != CompanionVariant.RUBIE && this.variant != CompanionVariant.BALLORA && !this.getStyle().hasOwnEyes() && super.hasGlowingHearts();
    }

    public void setNyxBreathAim(class_243 class_2432) {
        if (!this.method_37908().field_9236) {
            this.field_6011.method_12778(NYX_BREATH_AIM, new Vector3f((float)class_2432.field_1352, (float)class_2432.field_1351, (float)class_2432.field_1350));
        }
    }

    @Override
    public boolean method_5643(class_1282 class_12822, float f) {
        class_1297 class_12972;
        class_1297 class_12973;
        if (this.variant == CompanionVariant.CELESTIA && !this.method_37908().field_9236 && xN.dodgeProjectile(this, class_12822)) {
            return false;
        }
        if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && zr.dodges(this, class_12822, f)) {
            return false;
        }
        if (this.variant == CompanionVariant.VILMA && !this.method_37908().field_9236 && !this.method_5679(class_12822) && (class_12973 = class_12822.method_5529()) instanceof class_3222) {
            class_3222 class_32222 = (class_3222)class_12973;
            zQ.onStruck(this, class_32222);
        }
        boolean bl = super.method_5643(class_12822, f);
        if (this.variant == CompanionVariant.TANGLE && !this.method_37908().field_9236 && (class_12972 = class_12822.method_5529()) instanceof class_1657) {
            class_12973 = (class_1657)class_12972;
            if (!this.method_5679(class_12822)) {
                zJ.onOffended(this, (class_1657)class_12973);
            }
        }
        if (bl && this.variant.hasSisterKit() && !this.method_37908().field_9236) {
            zr.afterHurt(this, class_12822);
        }
        if (bl && this.variant.isMobGirl() && !this.method_37908().field_9236) {
            yQ.onDamaged(this, class_12822, f);
        }
        return bl;
    }

    @Override
    protected void method_5693() {
        super.method_5693();
        this.field_6011.method_12784(NYX_FLIGHT_STATE, (byte)0);
        this.field_6011.method_12784(NYX_FLIGHT_STARTED, 0L);
        this.field_6011.method_12784(NYX_CAMERA_FROM, new Vector3f());
        this.field_6011.method_12784(NYX_MOUTH_FROM, new Vector3f());
        this.field_6011.method_12784(NYX_BREATHING, false);
        this.field_6011.method_12784(NYX_BREATH_EMIT_AT, 0L);
        this.field_6011.method_12784(NYX_BREATH_AIM, new Vector3f());
        this.field_6011.method_12784(FAVOR_STATE, 1000);
        this.field_6011.method_12784(LOOP_DANCE, false);
        this.field_6011.method_12784(FACE_OPEN, false);
        this.field_6011.method_12784(FACE_PIN, "");
    }

    public class_2499 poppiRemote() {
        return this.poppiRemote;
    }

    @Override
    public float getVoicePitch() {
        return this.variant.getVoicePitch();
    }

    @Override
    public boolean supportsShoulderRide() {
        return this.variant != CompanionVariant.RUBIE;
    }

    @Override
    public String[] ownTouchLines(DirectTouchPart directTouchPart, boolean bl) {
        if (this.variant == CompanionVariant.SAMMY) {
            return xW.SAMMY.touch(directTouchPart, bl);
        }
        if (this.variant == CompanionVariant.POPPI) {
            return xW.POPPI.touch(directTouchPart, bl);
        }
        if (this.variant == CompanionVariant.CELESTIA) {
            return xQ.touch(directTouchPart, bl);
        }
        if (bl || this.variant != CompanionVariant.GOLDIE) {
            return null;
        }
        return switch (directTouchPart) {
            case LEFT_EYE, RIGHT_EYE -> yB.touchEye();            default -> null;
        };
    }

    @Override
    public boolean silkTouchEnabled() {
        return this.variant == CompanionVariant.FRENNI && this.silkTouch;
    }

    @Override
    public double seatedHipDrop() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> 0.272;            case GOLDIE -> 0.272;            case FEXA -> 0.318;            case FRENNI -> 0.23;            case MARIE -> 0.476;            case ELORA -> 0.318;            case LUCIA -> 0.318;            case MALO -> 0.318;            case RENAMON -> 0.476;            case ROXY -> 0.318;            case MIKO -> 0.451;            case VILMA -> 0.466;            case NILE -> 0.318;            case SAMMY -> 0.485683;            case POPPI -> 0.448737;            case CELESTIA -> 0.485683;            case FFOXY, LOLBIT, TANGLE -> 0.318;            case FFREDDY -> 0.23;            case BALLORA -> 0.476;            case ANKHA -> 0.318;            case ELIZA, FLUTTERSHY, RORRE -> 0.476;            case TSIRA -> 0.451;            case ARI -> {                if (this.getStyle() == GirlStyle.ARI_FULL_NUDE) {
                    yield 0.357779;
                }
                yield 0.376529;
            }
            case SIERA -> 0.506235;            case FEMMI -> 0.3736617;            case NYX -> 0.42449883;            case SKELLIGA -> 0.39029799192;            case KABOOM -> 0.40673938586;            case MAKIMA -> 0.328088965;            case ENNI -> 0.493;            case RUBIE -> 0.051;        };
    }

   public String contactLine(String action) {
      String[] var2 = switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
         case 1 -> xQ.contact(action);
         case 2, 3, 4 -> yS.contact(this.variant.getId(), action);
         case 5 -> yk.contact(action);
         case 6 -> yG.contact(action);
         case 7 -> xM.contact(action);
         case 8 -> yr.contact(action);
         case 9 -> yn.contact(action);
         case 10 -> yD.contact(action);
         case 11 -> zM.contact(action);
         case 12 -> xC.contact(action);
         case 13 -> zR.contact(action);
         case 14 -> zO.contact(action);
         case 15 -> yd.contact(action);
         case 16 -> yi.contact(action);
         case 17 -> yt.contact(action);
         case 18 -> zk.contact(action);
         case 19 -> {
            switch (action) {
               case "hug":
               case "her_hug":
                  yield new String[]{"bonfie.companion_girl_entity.345", "bonfie.companion_girl_entity.346", "bonfie.companion_girl_entity.347"};
               case "pet":
                  yield new String[]{"bonfie.companion_girl_entity.348", "bonfie.companion_girl_entity.349", "bonfie.companion_girl_entity.350"};
               case "handshake":
                  yield new String[]{"bonfie.companion_girl_entity.351", "bonfie.companion_girl_entity.352", "bonfie.companion_girl_entity.353"};
               case "kiss":
                  yield new String[]{"bonfie.companion_girl_entity.354", "bonfie.companion_girl_entity.355", "bonfie.companion_girl_entity.356"};
               case "touch_chest":
                  yield new String[]{"bonfie.companion_girl_entity.357", "bonfie.companion_girl_entity.358", "bonfie.companion_girl_entity.359"};
               case "scratch_ear":
                  yield new String[]{"bonfie.companion_girl_entity.360", "bonfie.companion_girl_entity.361", "bonfie.companion_girl_entity.362"};
               case "rub_belly":
                  yield new String[]{"bonfie.companion_girl_entity.363", "bonfie.companion_girl_entity.364", "bonfie.companion_girl_entity.365"};
               case "spank":
                  yield new String[]{"bonfie.companion_girl_entity.366", "bonfie.companion_girl_entity.367", "bonfie.companion_girl_entity.368"};
               default:
                  yield null;
            }
         }
         case 20 -> {
            switch (action) {
               case "hug":
               case "her_hug":
                  yield new String[]{"bonfie.companion_girl_entity.321", "bonfie.companion_girl_entity.322", "bonfie.companion_girl_entity.323"};
               case "pet":
                  yield new String[]{"bonfie.companion_girl_entity.324", "bonfie.companion_girl_entity.325", "bonfie.companion_girl_entity.326"};
               case "handshake":
                  yield new String[]{"bonfie.companion_girl_entity.327", "bonfie.companion_girl_entity.328", "bonfie.companion_girl_entity.329"};
               case "kiss":
                  yield new String[]{"bonfie.companion_girl_entity.330", "bonfie.companion_girl_entity.331", "bonfie.companion_girl_entity.332"};
               case "touch_chest":
                  yield new String[]{"bonfie.companion_girl_entity.333", "bonfie.companion_girl_entity.334", "bonfie.companion_girl_entity.335"};
               case "scratch_ear":
                  yield new String[]{"bonfie.companion_girl_entity.336", "bonfie.companion_girl_entity.337", "bonfie.companion_girl_entity.338"};
               case "rub_belly":
                  yield new String[]{"bonfie.companion_girl_entity.339", "bonfie.companion_girl_entity.340", "bonfie.companion_girl_entity.341"};
               case "spank":
                  yield new String[]{"bonfie.companion_girl_entity.342", "bonfie.companion_girl_entity.343", "bonfie.companion_girl_entity.344"};
               default:
                  yield null;
            }
         }
         case 21 -> {
            switch (action) {
               case "hug":
               case "her_hug":
                  yield new String[]{"bonfie.companion_girl_entity.297", "bonfie.companion_girl_entity.298", "bonfie.companion_girl_entity.299"};
               case "pet":
                  yield new String[]{"bonfie.companion_girl_entity.300", "bonfie.companion_girl_entity.301", "bonfie.companion_girl_entity.302"};
               case "handshake":
                  yield new String[]{"bonfie.companion_girl_entity.303", "bonfie.companion_girl_entity.304", "bonfie.companion_girl_entity.305"};
               case "kiss":
                  yield new String[]{"bonfie.companion_girl_entity.306", "bonfie.companion_girl_entity.307", "bonfie.companion_girl_entity.308"};
               case "touch_chest":
                  yield new String[]{"bonfie.companion_girl_entity.309", "bonfie.companion_girl_entity.310", "bonfie.companion_girl_entity.311"};
               case "scratch_ear":
                  yield new String[]{"bonfie.companion_girl_entity.312", "bonfie.companion_girl_entity.313", "bonfie.companion_girl_entity.314"};
               case "rub_belly":
                  yield new String[]{"bonfie.companion_girl_entity.315", "bonfie.companion_girl_entity.316", "bonfie.companion_girl_entity.317"};
               case "spank":
                  yield new String[]{"bonfie.companion_girl_entity.318", "bonfie.companion_girl_entity.319", "bonfie.companion_girl_entity.320"};
               default:
                  yield null;
            }
         }
         case 22 -> {
            switch (action) {
               case "hug":
               case "her_hug":
                  yield new String[]{"bonfie.companion_girl_entity.479", "bonfie.companion_girl_entity.480", "bonfie.companion_girl_entity.481"};
               case "pet":
                  yield new String[]{"bonfie.companion_girl_entity.482", "bonfie.companion_girl_entity.483", "bonfie.companion_girl_entity.484"};
               case "handshake":
                  yield new String[]{"bonfie.companion_girl_entity.485", "bonfie.companion_girl_entity.486", "bonfie.companion_girl_entity.487"};
               case "kiss":
                  yield new String[]{"bonfie.companion_girl_entity.488", "bonfie.companion_girl_entity.489", "bonfie.companion_girl_entity.490"};
               case "touch_chest":
                  yield new String[]{"bonfie.companion_girl_entity.491", "bonfie.companion_girl_entity.492", "bonfie.companion_girl_entity.493"};
               case "scratch_ear":
                  yield new String[]{"bonfie.companion_girl_entity.494", "bonfie.companion_girl_entity.495", "bonfie.companion_girl_entity.496"};
               case "rub_belly":
                  yield new String[]{"bonfie.companion_girl_entity.497", "bonfie.companion_girl_entity.498", "bonfie.companion_girl_entity.499"};
               case "spank":
                  yield new String[]{"bonfie.companion_girl_entity.500", "bonfie.companion_girl_entity.501", "bonfie.companion_girl_entity.502"};
               default:
                  yield null;
            }
         }
         case 23 -> yf.contact(action);
         case 24 -> yE.contact(action);
         case 25 -> yH.contact(action);
         case 26 -> zh.contact(action);
         case 27 -> zl.contact(action);
         case 28 -> yI.contact(action);
         case 29 -> yX.contact(action);
         case 30 -> xW.SAMMY.contact(action);
         case 31 -> xW.POPPI.contact(action);
         case 32 -> xE.contact(action);
         case 33 -> zp.contact(action);
         case 34 -> zm.contact(action);
         case 35 -> yB.contact(action);
         default -> throw new IncompatibleClassChangeError();
      };
      if (var2 == null && "scratch_tail".equals(action)) {
         var2 = switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
            case 2, 3, 4 -> yS.tailContact(this.variant.getId());
            case 5 -> yk.tailContact();
            case 6 -> yG.tailContact();
            default -> null;
            case 8 -> yr.tailContact();
            case 9 -> yn.tailContact();
            case 10 -> yD.tailContact();
            case 11 -> zM.tailContact();
            case 12 -> xC.tailContact();
            case 13 -> zR.tailContact();
            case 14 -> zO.tailContact();
            case 15 -> yd.tailContact();
            case 16 -> yi.tailContact();
            case 17 -> yt.tailContact();
            case 18 -> zk.tailContact();
            case 19 -> new String[]{"bonfie.contact.tail.frenni.1", "bonfie.contact.tail.frenni.2", "bonfie.contact.tail.frenni.3"};
            case 20 -> new String[]{"bonfie.contact.tail.fexa.1", "bonfie.contact.tail.fexa.2", "bonfie.contact.tail.fexa.3"};
            case 23 -> yf.tailContact();
            case 24 -> yE.tailContact();
            case 25 -> yH.tailContact();
            case 26 -> zh.tailContact();
            case 27 -> zl.tailContact();
            case 28 -> yI.tailContact();
            case 29 -> yX.tailContact();
            case 30 -> xW.SAMMY.tailContact();
            case 31 -> xW.POPPI.tailContact();
            case 32 -> xE.tailContact();
            case 33 -> zp.tailContact();
            case 35 -> yB.tailContact();
         };
      }

      if (var2 == null && "pat_me".equals(action)) {
         var2 = switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
            case 1 -> xQ.contact(action);
            case 2, 3, 4 -> yS.contact(this.variant.getId(), action);
            case 5 -> yk.contact(action);
            case 6 -> yG.contact(action);
            case 7 -> xM.contact(action);
            case 8 -> yr.contact(action);
            case 9 -> yn.contact(action);
            case 10 -> yD.contact(action);
            case 11 -> zM.contact(action);
            case 12 -> xC.contact(action);
            case 13 -> zR.contact(action);
            case 14 -> zO.contact(action);
            case 15 -> yd.contact(action);
            case 16 -> yi.contact(action);
            case 17 -> yt.contact(action);
            case 18 -> zk.contact(action);
            case 19 -> new String[]{"bonfie.contact.pat_me.frenni.1", "bonfie.contact.pat_me.frenni.2", "bonfie.contact.pat_me.frenni.3"};
            case 20 -> new String[]{"bonfie.contact.pat_me.fexa.1", "bonfie.contact.pat_me.fexa.2", "bonfie.contact.pat_me.fexa.3"};
            case 21 -> new String[]{"bonfie.contact.pat_me.chiku.1", "bonfie.contact.pat_me.chiku.2", "bonfie.contact.pat_me.chiku.3"};
            case 22 -> new String[]{"bonfie.contact.pat_me.marie.1", "bonfie.contact.pat_me.marie.2", "bonfie.contact.pat_me.marie.3"};
            case 23 -> yf.contact(action);
            case 24 -> yE.contact(action);
            case 25 -> yH.contact(action);
            case 26 -> zh.contact(action);
            case 27 -> zl.contact(action);
            case 28 -> yI.contact(action);
            case 29 -> yX.contact(action);
            case 30 -> xW.SAMMY.contact(action);
            case 31 -> xW.POPPI.contact(action);
            case 32 -> xE.contact(action);
            case 33 -> zp.contact(action);
            case 34 -> zm.contact(action);
            case 35 -> yB.contact(action);
            default -> throw new IncompatibleClassChangeError();
         };
      }

      return var2 == null ? null : this.pickFrom(var2);
   }

    @Override
    public boolean fishingTreasureMode() {
        return this.variant == CompanionVariant.FEXA;
    }

    public boolean hasEnderChest() {
        return this.hasEnderChest;
    }

    @Override
    public String girlAssetId() {
        return this.variant.getId();
    }

    static {
        FAVOR_STATE = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13327);
        NYX_FLIGHT_STATE = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13319);
        NYX_FLIGHT_STARTED = class_2945.method_12791(xY.class, (class_2941)class_2943.field_39965);
        NYX_CAMERA_FROM = class_2945.method_12791(xY.class, (class_2941)class_2943.field_42237);
        NYX_MOUTH_FROM = class_2945.method_12791(xY.class, (class_2941)class_2943.field_42237);
        NYX_BREATHING = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13323);
        NYX_BREATH_EMIT_AT = class_2945.method_12791(xY.class, (class_2941)class_2943.field_39965);
        NYX_BREATH_AIM = class_2945.method_12791(xY.class, (class_2941)class_2943.field_42237);
        LOOP_DANCE = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13323);
        FACE_OPEN = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13323);
        FACE_PIN = class_2945.method_12791(xY.class, (class_2941)class_2943.field_13326);
        HELP_RESTYLE = xY.buildHelpRestyle();
        HP_BONUS_ID = UUID.fromString("5f1f7c1e-9b1a-4c5e-8f2d-4a4b1c9e0d01");
        DMG_BONUS_ID = UUID.fromString("5f1f7c1e-9b1a-4c5e-8f2d-4a4b1c9e0d02");
        RIDE_CHIKU = new String[]{"bonfie.ride.talk.chiku.1", "bonfie.ride.talk.chiku.2", "bonfie.ride.talk.chiku.3", "bonfie.ride.talk.chiku.4", "bonfie.ride.talk.chiku.5", "bonfie.ride.talk.chiku.6", "bonfie.ride.talk.chiku.7", "bonfie.ride.talk.chiku.8", "bonfie.ride.talk.chiku.9", "bonfie.ride.talk.chiku.10", "bonfie.ride.talk.chiku.11", "bonfie.ride.talk.chiku.12", "bonfie.ride.talk.chiku.13", "bonfie.ride.talk.chiku.14"};
        RIDE_FEXA = new String[]{"bonfie.ride.talk.fexa.1", "bonfie.ride.talk.fexa.2", "bonfie.ride.talk.fexa.3", "bonfie.ride.talk.fexa.4", "bonfie.ride.talk.fexa.5", "bonfie.ride.talk.fexa.6", "bonfie.ride.talk.fexa.7", "bonfie.ride.talk.fexa.8", "bonfie.ride.talk.fexa.9", "bonfie.ride.talk.fexa.10", "bonfie.ride.talk.fexa.11", "bonfie.ride.talk.fexa.12", "bonfie.ride.talk.fexa.13", "bonfie.ride.talk.fexa.14"};
        RIDE_FRENNI = new String[]{"bonfie.ride.talk.frenni.1", "bonfie.ride.talk.frenni.2", "bonfie.ride.talk.frenni.3", "bonfie.ride.talk.frenni.4", "bonfie.ride.talk.frenni.5", "bonfie.ride.talk.frenni.6", "bonfie.ride.talk.frenni.7", "bonfie.ride.talk.frenni.8", "bonfie.ride.talk.frenni.9", "bonfie.ride.talk.frenni.10", "bonfie.ride.talk.frenni.11", "bonfie.ride.talk.frenni.12", "bonfie.ride.talk.frenni.13", "bonfie.ride.talk.frenni.14"};
        RIDE_FIRE_CHIKU = new String[]{"bonfie.ride.fire.chiku.1", "bonfie.ride.fire.chiku.2", "bonfie.ride.fire.chiku.3", "bonfie.ride.fire.chiku.4"};
        RIDE_FIRE_FEXA = new String[]{"bonfie.ride.fire.fexa.1", "bonfie.ride.fire.fexa.2", "bonfie.ride.fire.fexa.3", "bonfie.ride.fire.fexa.4"};
        RIDE_FIRE_FRENNI = new String[]{"bonfie.ride.fire.frenni.1", "bonfie.ride.fire.frenni.2", "bonfie.ride.fire.frenni.3", "bonfie.ride.fire.frenni.4"};
        PATROL_CHIKU = new String[]{"bonfie.aa.patrol.chiku.1", "bonfie.aa.patrol.chiku.2", "bonfie.aa.patrol.chiku.3", "bonfie.aa.patrol.chiku.4", "bonfie.aa.patrol.chiku.5", "bonfie.aa.patrol.chiku.6", "bonfie.aa.patrol.chiku.7", "bonfie.aa.patrol.chiku.8", "bonfie.aa.patrol.chiku.9", "bonfie.aa.patrol.chiku.10", "bonfie.aa.patrol.chiku.11", "bonfie.aa.patrol.chiku.12", "bonfie.aa.patrol.chiku.13", "bonfie.aa.patrol.chiku.14", "bonfie.aa.patrol.chiku.15"};
        PATROL_FEXA = new String[]{"bonfie.aa.patrol.fexa.1", "bonfie.aa.patrol.fexa.2", "bonfie.aa.patrol.fexa.3", "bonfie.aa.patrol.fexa.4", "bonfie.aa.patrol.fexa.5", "bonfie.aa.patrol.fexa.6", "bonfie.aa.patrol.fexa.7", "bonfie.aa.patrol.fexa.8", "bonfie.aa.patrol.fexa.9", "bonfie.aa.patrol.fexa.10", "bonfie.aa.patrol.fexa.11", "bonfie.aa.patrol.fexa.12", "bonfie.aa.patrol.fexa.13", "bonfie.aa.patrol.fexa.14", "bonfie.aa.patrol.fexa.15"};
        RIDE_MARIE = new String[]{"bonfie.ride.talk.marie.1", "bonfie.ride.talk.marie.2", "bonfie.ride.talk.marie.3", "bonfie.ride.talk.marie.4", "bonfie.ride.talk.marie.5", "bonfie.ride.talk.marie.6", "bonfie.ride.talk.marie.7", "bonfie.ride.talk.marie.8", "bonfie.ride.talk.marie.9", "bonfie.ride.talk.marie.10", "bonfie.ride.talk.marie.11", "bonfie.ride.talk.marie.12", "bonfie.ride.talk.marie.13", "bonfie.ride.talk.marie.14"};
        RIDE_FIRE_MARIE = new String[]{"bonfie.ride.fire.marie.1", "bonfie.ride.fire.marie.2", "bonfie.ride.fire.marie.3", "bonfie.ride.fire.marie.4"};
        PATROL_MARIE = new String[]{"bonfie.aa.patrol.marie.1", "bonfie.aa.patrol.marie.2", "bonfie.aa.patrol.marie.3", "bonfie.aa.patrol.marie.4", "bonfie.aa.patrol.marie.5", "bonfie.aa.patrol.marie.6", "bonfie.aa.patrol.marie.7", "bonfie.aa.patrol.marie.8", "bonfie.aa.patrol.marie.9", "bonfie.aa.patrol.marie.10", "bonfie.aa.patrol.marie.11", "bonfie.aa.patrol.marie.12", "bonfie.aa.patrol.marie.13", "bonfie.aa.patrol.marie.14", "bonfie.aa.patrol.marie.15"};
        PATROL_FRENNI = new String[]{"bonfie.aa.patrol.frenni.1", "bonfie.aa.patrol.frenni.2", "bonfie.aa.patrol.frenni.3", "bonfie.aa.patrol.frenni.4", "bonfie.aa.patrol.frenni.5", "bonfie.aa.patrol.frenni.6", "bonfie.aa.patrol.frenni.7", "bonfie.aa.patrol.frenni.8", "bonfie.aa.patrol.frenni.9", "bonfie.aa.patrol.frenni.10", "bonfie.aa.patrol.frenni.11", "bonfie.aa.patrol.frenni.12", "bonfie.aa.patrol.frenni.13", "bonfie.aa.patrol.frenni.14", "bonfie.aa.patrol.frenni.15"};
    }

    public xH ariSieraState() {
        return this.ariSieraState;
    }

    public float favorValueSynced() {
        return (float)((Integer)this.field_6011.method_12789(FAVOR_STATE) % 1000) / 10.0f;
    }

    public void setNyxBreathState(boolean bl, long l, class_243 class_2432) {
        if (this.method_37908().field_9236) {
            return;
        }
        this.field_6011.method_12778(NYX_BREATHING, bl);
        this.field_6011.method_12778(NYX_BREATH_EMIT_AT, l);
        this.setNyxBreathAim(class_2432);
    }

    @Override
    public boolean enchantBoosted() {
        return this.variant == CompanionVariant.FEXA && this.hasEnchantTable;
    }

    @Override
    public boolean allowsJealousy() {
        return this.variant != CompanionVariant.KABOOM;
    }

    @Override
    public String[] rideRainLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[3];
                stringArray2[0] = "bonfie.ride.rain.chiku.1";
                stringArray2[1] = "bonfie.ride.rain.chiku.2";
                stringArray = stringArray2;
                stringArray2[2] = "bonfie.ride.rain.chiku.3";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[3];
                stringArray3[0] = "bonfie.ride.rain.fexa.1";
                stringArray3[1] = "bonfie.ride.rain.fexa.2";
                stringArray = stringArray3;
                stringArray3[2] = "bonfie.ride.rain.fexa.3";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[3];
                stringArray4[0] = "bonfie.ride.rain.frenni.1";
                stringArray4[1] = "bonfie.ride.rain.frenni.2";
                stringArray = stringArray4;
                stringArray4[2] = "bonfie.ride.rain.frenni.3";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[3];
                stringArray5[0] = "bonfie.ride.rain.marie.1";
                stringArray5[1] = "bonfie.ride.rain.marie.2";
                stringArray = stringArray5;
                stringArray5[2] = "bonfie.ride.rain.marie.3";
                break;
            }
            case ELORA: {
                stringArray = yf.rideRain();
                break;
            }
            case LUCIA: {
                stringArray = yE.rideRain();
                break;
            }
            case MALO: {
                stringArray = yH.rideRain();
                break;
            }
            case RENAMON: {
                stringArray = zh.rideRain();
                break;
            }
            case ROXY: {
                stringArray = zl.rideRain();
                break;
            }
            case MIKO: {
                stringArray = yI.rideRain();
                break;
            }
            case NILE: {
                stringArray = yX.rideRain();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.rideRain();
                break;
            }
            case BALLORA: {
                stringArray = xM.rideRain();
                break;
            }
            case FFREDDY: {
                stringArray = yr.rideRain();
                break;
            }
            case FFOXY: {
                stringArray = yn.rideRain();
                break;
            }
            case LOLBIT: {
                stringArray = yD.rideRain();
                break;
            }
            case ANKHA: {
                stringArray = xC.rideRain();
                break;
            }
            case VILMA: {
                stringArray = zR.rideRain();
                break;
            }
            case ELIZA: {
                stringArray = yd.rideRain();
                break;
            }
            case ENNI: {
                stringArray = yi.rideRain();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.rideRain();
                break;
            }
            case RORRE: {
                stringArray = zk.rideRain();
                break;
            }
            case TSIRA: {
                stringArray = zO.rideRain();
                break;
            }
            case ARI: {
                stringArray = xE.rideRain();
                break;
            }
            case SIERA: {
                stringArray = zp.rideRain();
                break;
            }
            case MAKIMA: {
                stringArray = yG.rideRain();
                break;
            }
            case FEMMI: {
                stringArray = yk.rideRain();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.rideRain(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.rideRain();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.rideRain();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.rideRain();
                break;
            }
            case RUBIE: {
                stringArray = zm.rideRain();
                break;
            }
            case GOLDIE: {
                stringArray = yB.rideRain();
            }
        }
        return stringArray;
    }

    void setPinnedFaceAct(String string) {
        if (!((String)this.field_6011.method_12789(FACE_PIN)).equals(string)) {
            this.field_6011.method_12778(FACE_PIN, string);
        }
    }

    @Override
    public class_1792 getTamingItem() {
        return this.variant.getTamingItem();
    }

    public FD nyxFlight() {
        return this.nyxFlight;
    }

    @Override
    protected void onGiftAccepted(class_1657 class_16572, class_1799 class_17992) {
        if (this.variant.hasSisterKit()) {
            this.giftTick = this.method_37908().method_8510();
            zr.onAnyGift(this, class_16572, class_17992);
            return;
        }
        if (this.variant != CompanionVariant.CELESTIA) {
            return;
        }
        this.giftTick = this.method_37908().method_8510();
        this.favor.onGift(this, class_16572, class_17992);
    }

    @Override
    protected String beaconGiftLine() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> "bonfie.companion_girl_entity.195";            case FEXA -> "bonfie.companion_girl_entity.196";            case FRENNI -> "bonfie.companion_girl_entity.197";            case MARIE -> "bonfie.companion_girl_entity.445";            case ELORA -> yf.beaconGift();            case LUCIA -> yE.beaconGift();            case MALO -> yH.beaconGift();            case RENAMON -> zh.beaconGift();            case ROXY -> zl.beaconGift();            case MIKO -> yI.beaconGift();            case NILE -> yX.beaconGift();            case CELESTIA -> xQ.beaconGift();            case BALLORA -> xM.beaconGift();            case FFREDDY -> yr.beaconGift();            case FFOXY -> yn.beaconGift();            case LOLBIT -> yD.beaconGift();            case ANKHA -> xC.beaconGift();            case VILMA -> zR.beaconGift();            case ELIZA -> yd.beaconGift();            case ENNI -> yi.beaconGift();            case FLUTTERSHY -> yt.beaconGift();            case RORRE -> zk.beaconGift();            case TSIRA -> zO.beaconGift();            case ARI -> xE.beaconGift();            case SIERA -> zp.beaconGift();            case MAKIMA -> yG.beaconGift();            case FEMMI -> yk.beaconGift();            case NYX, SKELLIGA, KABOOM -> yS.beaconGift(this.variant.getId());            case TANGLE -> zM.beaconGift();            case SAMMY -> xW.SAMMY.beaconGift();            case POPPI -> xW.POPPI.beaconGift();            case RUBIE -> zm.beaconGift();            case GOLDIE -> yB.beaconGift();        };
    }

    @Override
    public String rigId() {
        return switch (this.variant) {
            case CELESTIA, NYX, SKELLIGA, KABOOM -> "sammy";            case FEMMI -> "bonfie_overhaul";            case MAKIMA -> "bonfie";            case BALLORA -> "marie";            case FFREDDY -> "frenni";            case FFOXY, LOLBIT, TANGLE, ANKHA -> "fexa";            case VILMA, TSIRA -> "bonfie";            case ELIZA, ENNI, FLUTTERSHY, RORRE -> "marie";            default -> this.variant.getId();
        };
    }

    @Override
    public String sleepRefuseLine() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[2];
                stringArray2[0] = "bonfie.companion_girl_entity.378";
                stringArray = stringArray2;
                stringArray2[1] = "bonfie.companion_girl_entity.379";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[2];
                stringArray3[0] = "bonfie.companion_girl_entity.380";
                stringArray = stringArray3;
                stringArray3[1] = "bonfie.companion_girl_entity.381";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[2];
                stringArray4[0] = "bonfie.companion_girl_entity.382";
                stringArray = stringArray4;
                stringArray4[1] = "bonfie.companion_girl_entity.383";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[2];
                stringArray5[0] = "bonfie.companion_girl_entity.506";
                stringArray = stringArray5;
                stringArray5[1] = "bonfie.companion_girl_entity.507";
                break;
            }
            case ELORA: {
                stringArray = yf.sleepRefuse();
                break;
            }
            case LUCIA: {
                stringArray = yE.sleepRefuse();
                break;
            }
            case MALO: {
                stringArray = yH.sleepRefuse();
                break;
            }
            case RENAMON: {
                stringArray = zh.sleepRefuse();
                break;
            }
            case ROXY: {
                stringArray = zl.sleepRefuse();
                break;
            }
            case MIKO: {
                stringArray = yI.sleepRefuse();
                break;
            }
            case NILE: {
                stringArray = yX.sleepRefuse();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.sleepRefuse();
                break;
            }
            case BALLORA: {
                stringArray = xM.sleepRefuse();
                break;
            }
            case FFREDDY: {
                stringArray = yr.sleepRefuse();
                break;
            }
            case FFOXY: {
                stringArray = yn.sleepRefuse();
                break;
            }
            case LOLBIT: {
                stringArray = yD.sleepRefuse();
                break;
            }
            case ANKHA: {
                stringArray = xC.sleepRefuse();
                break;
            }
            case VILMA: {
                stringArray = zR.sleepRefuse();
                break;
            }
            case ELIZA: {
                stringArray = yd.sleepRefuse();
                break;
            }
            case ENNI: {
                stringArray = yi.sleepRefuse();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.sleepRefuse();
                break;
            }
            case RORRE: {
                stringArray = zk.sleepRefuse();
                break;
            }
            case TSIRA: {
                stringArray = zO.sleepRefuse();
                break;
            }
            case ARI: {
                stringArray = xE.sleepRefuse();
                break;
            }
            case SIERA: {
                stringArray = zp.sleepRefuse();
                break;
            }
            case MAKIMA: {
                stringArray = yG.sleepRefuse();
                break;
            }
            case FEMMI: {
                stringArray = yk.sleepRefuse();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.sleepRefuse(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.sleepRefuse();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.sleepRefuse();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.sleepRefuse();
                break;
            }
            case RUBIE: {
                stringArray = zm.sleepRefuse();
                break;
            }
            case GOLDIE: {
                stringArray = yB.sleepRefuse();
            }
        }
        return this.pickFrom(stringArray);
    }

    public boolean method_21749() {
        return this.variant == CompanionVariant.BALLORA || super.method_21749();
    }

    public byte nyxFlightState() {
        return (Byte)this.field_6011.method_12789(NYX_FLIGHT_STATE);
    }

    @Override
    public String rideMountKey() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> "bonfie.ride.mount.chiku";            case FEXA -> "bonfie.ride.mount.fexa";            case FRENNI -> "bonfie.ride.mount.frenni";            case MARIE -> "bonfie.ride.mount.marie";            case ELORA -> yf.rideMount();            case LUCIA -> yE.rideMount();            case MALO -> yH.rideMount();            case RENAMON -> zh.rideMount();            case ROXY -> zl.rideMount();            case MIKO -> yI.rideMount();            case NILE -> yX.rideMount();            case CELESTIA -> xQ.rideMount();            case BALLORA -> xM.rideMount();            case FFREDDY -> yr.rideMount();            case FFOXY -> yn.rideMount();            case LOLBIT -> yD.rideMount();            case ANKHA -> xC.rideMount();            case VILMA -> zR.rideMount();            case ELIZA -> yd.rideMount();            case ENNI -> yi.rideMount();            case FLUTTERSHY -> yt.rideMount();            case RORRE -> zk.rideMount();            case TSIRA -> zO.rideMount();            case ARI -> xE.rideMount();            case SIERA -> zp.rideMount();            case MAKIMA -> yG.rideMount();            case FEMMI -> yk.rideMount();            case NYX, SKELLIGA, KABOOM -> yS.rideMount(this.variant.getId());            case TANGLE -> zM.rideMount();            case SAMMY -> xW.SAMMY.rideMount();            case POPPI -> xW.POPPI.rideMount();            case RUBIE -> zm.rideMount();            case GOLDIE -> yB.rideMount();        };
    }

    public boolean isNyxBreathEmitting() {
        return this.isNyxBreathing() && this.method_37908().method_8510() >= (Long)this.field_6011.method_12789(NYX_BREATH_EMIT_AT);
    }

    @Override
    protected boolean blocksUnforcedAction(String string) {
        return this.isLoopDancing() && !string.startsWith("ballora_") || this.isNyxBreathing() && !string.startsWith("nyx_breath");
    }

    @Override
    public boolean spawnsNaturally() {
        return this.variant == CompanionVariant.RUBIE;
    }

    public int favorTierSynced() {
        return Math.max(1, Math.min(5, (Integer)this.field_6011.method_12789(FAVOR_STATE) / 1000));
    }

    @Override
    protected String firstGreetingNodeId() {
        return ((String)this.variant.getId()) + "_greet_first";
    }

    @Override
    protected boolean peekVariantGift(class_1657 class_16572, class_1799 class_17992) {
        tG tG2 = tG.forGift(this, class_17992);
        if (tG2 != null && !this.isStormScared()) {
            return true;
        }
        boolean bl = class_16572.method_5715();
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case FRENNI -> {                if (class_17992.method_31574(class_1802.field_8466) && !this.hasEnderChest || class_17992.method_31574(class_1802.field_8740) && !this.hasBrewingStand || class_17992.method_31574(class_1802.field_8613) || class_17992.method_31574(class_1802.field_28659)) {
                    yield true;
                }
                yield false;
            }
            case FEXA -> {                if (class_17992.method_31574(class_1802.field_8657) && !this.hasEnchantTable || class_17992.method_31574(class_1802.field_8058) && !this.hasDiamondChest && bl || class_17992.method_31574(class_1802.field_22028) && !this.hasNetheriteChest && bl || class_17992.method_31574(class_1802.field_8802) && !this.hasDiamondSword && bl || class_17992.method_31574(class_1802.field_22022) && !this.hasNetheriteSword && bl || class_17992.method_31574(class_1802.field_8207) || class_17992.method_31574(class_1802.field_8323)) {
                    yield true;
                }
                yield false;
            }
            case CHIKU -> {                if (class_17992.method_31574(class_1802.field_16309) && !this.hasSmoker || class_17992.method_31574(class_1802.field_16315) && !this.hasBell || class_17992.method_31574(class_1802.field_8103)) {
                    yield true;
                }
                yield false;
            }
            case MARIE -> {                if (class_17992.method_31574(class_1802.field_8782) && !this.hasAnvil() || class_17992.method_31574(class_1802.field_16311) && !this.hasGrindstone || class_17992.method_31574(class_1802.field_22020) || class_17992.method_31574(class_1802.field_8463)) {
                    yield true;
                }
                yield false;
            }
            case ELORA -> {                if (class_17992.method_31574(class_1802.field_27069) || class_17992.method_31574(class_1802.field_42696) || class_17992.method_31574(class_1802.field_28410)) {
                    yield true;
                }
                yield false;
            }
            case LUCIA -> {                if (class_17992.method_31574(class_1802.field_8606) || class_17992.method_31574(class_1802.field_8511) || class_17992.method_31574(class_1802.field_8145)) {
                    yield true;
                }
                yield false;
            }
            case MALO -> {                if (class_17992.method_31574(class_1802.field_38746) || class_17992.method_31574(class_1802.field_8398) || class_17992.method_31574(class_1802.field_27024)) {
                    yield true;
                }
                yield false;
            }
            case RENAMON -> {                if (class_17992.method_31574(class_1802.field_20417) || class_17992.method_31574(class_1802.field_42688) || class_17992.method_31574(class_1802.field_8153)) {
                    yield true;
                }
                yield false;
            }
            case ROXY -> {                if (class_17992.method_31574(class_1802.field_27063) || class_17992.method_31574(class_1802.field_8643) || class_17992.method_31574(class_1802.field_8479)) {
                    yield true;
                }
                yield false;
            }
            case MIKO -> {                if (class_17992.method_31574(class_1802.field_8529) || class_17992.method_31574(class_1802.field_42694) || class_17992.method_31574(class_1802.field_16998)) {
                    yield true;
                }
                yield false;
            }
            case NILE -> {                if (class_17992.method_31574(class_1802.field_8494) || class_17992.method_31574(class_1802.field_8846) || class_17992.method_31574(class_1802.field_8759)) {
                    yield true;
                }
                yield false;
            }
            case SAMMY -> {                if (class_17992.method_31574(class_1802.field_8407) || class_17992.method_31574(class_1802.field_19045) || class_17992.method_31574(class_1802.field_27024)) {
                    yield true;
                }
                yield false;
            }
            case POPPI -> {                if (class_17992.method_31574(class_1802.field_8793) || class_17992.method_31574(class_1802.field_8777) || class_17992.method_31574(class_1802.field_20414)) {
                    yield true;
                }
                yield false;
            }
            case CELESTIA -> {                if (class_17992.method_31574(class_1802.field_8477) || class_17992.method_31574(class_1802.field_8687) || class_17992.method_31574(class_1802.field_8397) || xO.offered(class_16572, class_17992)) {
                    yield true;
                }
                yield false;
            }
            case BALLORA -> {                if (class_17992.method_31574(class_1802.field_27063) || class_17992.method_31573(class_3489.field_15541) || class_17992.method_31574(class_1802.field_17499)) {
                    yield true;
                }
                yield false;
            }
            case FFREDDY -> {                if (class_17992.method_31574(class_1802.field_17534) || class_17992.method_31574(class_1802.field_8073) || class_17992.method_31574(class_1802.field_8639)) {
                    yield true;
                }
                yield false;
            }
            case FFOXY -> {                if (class_17992.method_31574(class_1802.field_16998) || class_17992.method_31574(class_1802.field_28410) || class_17992.method_31574(class_1802.field_19059)) {
                    yield true;
                }
                yield false;
            }
            case LOLBIT -> {                if (class_17992.method_31574(class_1802.field_8687) || class_17992.method_31574(class_1802.field_27022) || class_17992.method_31574(class_1802.field_8537)) {
                    yield true;
                }
                yield false;
            }
            case ANKHA -> {                if (class_17992.method_31574(class_1802.field_8494) || class_17992.method_31574(class_1802.field_8687) || class_17992.method_31574(class_1802.field_17531)) {
                    yield true;
                }
                yield false;
            }
            case VILMA -> {                if (class_17992.method_31574(class_1802.field_8144) || class_17992.method_31574(class_1802.field_8245) || class_17992.method_31574(class_1802.field_8705)) {
                    yield true;
                }
                yield false;
            }
            case ELIZA -> {                if (class_17992.method_31574(class_1802.field_8543) || class_17992.method_31574(class_1802.field_8264) || class_17992.method_31574(class_1802.field_17534)) {
                    yield true;
                }
                yield false;
            }
            case ENNI -> {                if (class_17992.method_31574(class_1802.field_23983) || class_17992.method_31574(class_1802.field_8693) || class_17992.method_31574(class_1802.field_8330)) {
                    yield true;
                }
                yield false;
            }
            case FLUTTERSHY -> {                if (class_17992.method_31574(class_1802.field_8179) || class_17992.method_31574(class_1802.field_8317) || class_17992.method_31574(class_1802.field_8491)) {
                    yield true;
                }
                yield false;
            }
            case RORRE -> {                if (class_17992.method_31574(class_1802.field_27063) || class_17992.method_31574(class_1802.field_8725) || class_17992.method_31574(class_1802.field_8529)) {
                    yield true;
                }
                yield false;
            }
            case TSIRA -> {                if (class_17992.method_31574(class_1802.field_8354) || class_17992.method_31574(class_1802.field_28659) || class_17992.method_31574(class_1802.field_8777)) {
                    yield true;
                }
                yield false;
            }
            case ARI -> {                if (class_17992.method_31574(class_1802.field_27063) || class_17992.method_31574(class_1802.field_8107) || class_17992.method_31574(class_1802.field_8557)) {
                    yield true;
                }
                yield false;
            }
            case SIERA -> {                if (class_17992.method_31574(class_1802.field_8773) || class_17992.method_31574(class_1802.field_8176) || class_17992.method_31574(class_1802.field_8745)) {
                    yield true;
                }
                yield false;
            }
            case MAKIMA -> {                if (class_17992.method_31574(class_1802.field_8529) || class_17992.method_31574(class_1802.field_8176) || class_17992.method_31574(class_1802.field_17502)) {
                    yield true;
                }
                yield false;
            }
            case FEMMI -> {                if (class_17992.method_31574(class_1802.field_39057) || class_17992.method_31574(class_1802.field_8861) || class_17992.method_31574(class_1802.field_8687)) {
                    yield true;
                }
                yield false;
            }
            case NYX -> {                if (class_17992.method_31574(class_1802.field_8613) || class_17992.method_31574(class_1802.field_8634) || class_17992.method_31574(class_1802.field_27063)) {
                    yield true;
                }
                yield false;
            }
            case SKELLIGA -> {                if (class_17992.method_31574(class_1802.field_8287) || class_17992.method_31574(class_1802.field_38746) || class_17992.method_31574(class_1802.field_37525)) {
                    yield true;
                }
                yield false;
            }
            case KABOOM -> {                if (class_17992.method_31574(class_1802.field_8054) || class_17992.method_31574(class_1802.field_8814) || class_17992.method_31574(class_1802.field_8639)) {
                    yield true;
                }
                yield false;
            }
            case TANGLE -> {                if (class_17992.method_31574(class_1802.field_8276) || class_17992.method_31574(class_1802.field_19050) || class_17992.method_31574(class_1802.field_8719)) {
                    yield true;
                }
                yield false;
            }
            case RUBIE -> {                if (class_17992.method_31574(class_1802.field_8071) || class_17992.method_31574(class_1802.field_8229) || class_17992.method_31574(class_1802.field_8074)) {
                    yield true;
                }
                yield false;
            }
            case GOLDIE -> class_17992.method_31574(class_1802.field_8601) || class_17992.method_31574(class_1802.field_16539) || class_17992.method_31574(class_1802.field_8695);        };
    }

    @Override
    public boolean refuseCharge(class_1657 class_16572) {
        if (!this.hasEndlessCharge()) {
            return false;
        }
        if (!this.method_37908().field_9236) {
            zQ.refuseCharge(this, class_16572);
        }
        return true;
    }

    @Override
    public class_5251 chatTextColor() {
        return switch (this.variant) {
            case CELESTIA -> class_5251.method_27717((int)10705919);            case BALLORA -> class_5251.method_27717((int)9417983);            case FFREDDY -> class_5251.method_27717((int)15981047);            case FFOXY -> class_5251.method_27717((int)16740264);            case LOLBIT -> class_5251.method_27717((int)16747050);            case ANKHA -> class_5251.method_27717((int)15909198);            case VILMA -> class_5251.method_27717((int)9413466);            case ELIZA -> class_5251.method_27717((int)15221071);            case ENNI -> class_5251.method_27717((int)11577544);            case FLUTTERSHY -> class_5251.method_27717((int)16230608);            case RORRE -> class_5251.method_27717((int)10213365);            case TSIRA -> class_5251.method_27717((int)7061322);            case TANGLE -> class_5251.method_27717((int)15769800);            default -> super.chatTextColor();
        };
    }

    void setFaceHeldOpen(boolean bl) {
        if ((Boolean)this.field_6011.method_12789(FACE_OPEN) != bl) {
            this.field_6011.method_12778(FACE_OPEN, bl);
        }
    }

    @Override
    public void method_5652(class_2487 class_24872) {
        super.method_5652(class_24872);
        if (this.variant.isMobGirl()) {
            this.mobGirlsState.write(class_24872);
        }
        if (this.variant == CompanionVariant.NYX) {
            this.nyxFlight.write(class_24872);
        }
        if (this.variant == CompanionVariant.ARI || this.variant == CompanionVariant.SIERA) {
            this.ariSieraState.write(class_24872);
        }
        if (this.isFaceHeldOpen()) {
            class_24872.method_10556("BonfieFaceOpen", true);
        }
        if (!this.pinnedFaceAct().isEmpty()) {
            class_24872.method_10582("BonfieFacePin", this.pinnedFaceAct());
        }
        if (this.variant == CompanionVariant.CELESTIA && xN.gathering(this)) {
            class_24872.method_10556("BonfieFrozen", false);
        }
        if (this.variant == CompanionVariant.CELESTIA) {
            this.favor.write(class_24872);
        }
        if (this.variant.hasSisterKit()) {
            this.sisterScale.write(class_24872);
            if (zr.holdsInPlace(this)) {
                class_24872.method_10556("BonfieFrozen", false);
            }
        }
        if (this.birthHouse != null) {
            class_24872.method_10539("GirlBirthHouse", new int[]{this.birthHouse.method_10263(), this.birthHouse.method_10264(), this.birthHouse.method_10260()});
        }
        class_24872.method_10556("GirlEnderChest", this.hasEnderChest);
        class_24872.method_10556("GirlEnchantTable", this.hasEnchantTable);
        class_24872.method_10556("GirlSmoker", this.hasSmoker);
        class_24872.method_10556("GirlSilkTouch", this.silkTouch);
        class_24872.method_10556("GirlDiamondChest", this.hasDiamondChest);
        class_24872.method_10556("GirlNetheriteChest", this.hasNetheriteChest);
        class_24872.method_10556("GirlDiamondSword", this.hasDiamondSword);
        class_24872.method_10556("GirlNetheriteSword", this.hasNetheriteSword);
        class_24872.method_10556("GirlBrewingStand", this.hasBrewingStand);
        class_24872.method_10556("GirlBell", this.hasBell);
        class_24872.method_10556("GirlGrindstone", this.hasGrindstone);
        if (!this.poppiRemote.isEmpty()) {
            class_24872.method_10566("PoppiRemote", (class_2520)this.poppiRemote.method_10612());
        }
    }

    @Override
    public String sleepSettleLine() {
        return "bonfie.sleep.settle." + ((String)this.variant.name().toLowerCase(Locale.ROOT)) + "." + ((int)(1 + this.method_6051().method_43048(6)));
    }

    @Override
    public void method_5773() {
        super.method_5773();
        if (this.method_37908().field_9236) {
            return;
        }
        if (!this.isPoweredOff()) {
            this.tickFrenniHerd();
        }
        if (this.variant == CompanionVariant.NYX) {
            this.nyxFlight.tick();
        }
        if (this.variant == CompanionVariant.BALLORA) {
            xL.danceTick(this);
        }
        if (this.variant.hasSisterKit() && this.field_6012 % 10 == 0) {
            this.field_6011.method_12778(FAVOR_STATE, (this.sisterScale.tier() * 1000 + Math.min(999, Math.round(this.sisterScale.value() * 10.0f))));
            if (!this.isDlcDormant()) {
                zr.selfTick(this);
            }
        }
        if (this.variant == CompanionVariant.CELESTIA && this.field_6012 % 10 == 0) {
            if (this.field_6012 % 20 == 0) {
                xN.syncStature(this);
            }
            if (!this.isDlcDormant()) {
                xN.waterTick(this);
            }
            xN.gatherWatch(this);
            this.field_6011.method_12778(FAVOR_STATE, (this.favor.tier() * 1000 + Math.min(999, Math.round(this.favor.value() * 10.0f))));
        }
    }

   protected boolean tryVariantGift(class_1657 player, class_1799 stack) {
      tG var3 = tG.forGift(this, stack);
      if (var3 != null && !this.isStormScared()) {
         this.offerSnack(player, stack, var3);
         return true;
      } else if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && zr.onItemClick(this, player, stack)) {
         return true;
      } else {
         if (this.variant.isMobGirl()) {
            String var4 = switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
               case 2 -> stack.method_31574(class_1802.field_8613)
                  ? "breath"
                  : (stack.method_31574(class_1802.field_8634) ? "pearl" : (stack.method_31574(class_1802.field_27063) ? "amethyst" : null));
               case 3 -> stack.method_31574(class_1802.field_8287)
                  ? "experience"
                  : (stack.method_31574(class_1802.field_38746) ? "echo" : (stack.method_31574(class_1802.field_37525) ? "sculk" : null));
               case 4 -> stack.method_31574(class_1802.field_8054)
                  ? "powder"
                  : (stack.method_31574(class_1802.field_8814) ? "fire_charge" : (stack.method_31574(class_1802.field_8639) ? "firework" : null));
               default -> null;
            };
            if (var4 != null) {
               boolean var5 = "experience".equals(var4) || "powder".equals(var4);
               this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yS.gift(this.variant.getId(), var4));
               if (var5) {
                  this.method_6025(12.0F);
               }

               return true;
            }
         }

         switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
            case 1:
               if (stack.method_31574(class_1802.field_8477)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, xQ.gift("diamond"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8687)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, xQ.gift("emerald"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8397)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 10.0F, xQ.gift("nugget"));
                  return true;
               }

               if (xO.offered(player, stack)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 12.0F, xO.pick(this, xQ.shinyGift(this.favor.tier())));
                  return true;
               }
            case 2:
            case 3:
            case 4:
            default:
               break;
            case 5:
               if (stack.method_31574(class_1802.field_39057)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yk.gift("goat_horn"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8861)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yk.gift("wheat"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8687)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yk.gift("emerald"));
                  return true;
               }
               break;
            case 6:
               if (stack.method_31574(class_1802.field_8529)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yG.gift("book"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8176)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yG.gift("cooked_beef"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_17502)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yG.gift("red_tulip"));
                  return true;
               }
               break;
            case 7:
               if (stack.method_31574(class_1802.field_27063)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, xM.gift("chime"));
                  zr.onGift(this, player, "chime");
                  return true;
               }

               if (stack.method_31573(class_3489.field_15541)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, xM.gift("record"));
                  zr.onGift(this, player, "record");
                  return true;
               }

               if (stack.method_31574(class_1802.field_17499)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, xM.gift("orchid"));
                  zr.onGift(this, player, "orchid");
                  return true;
               }
               break;
            case 8:
               if (stack.method_31574(class_1802.field_17534)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yr.gift("cake"));
                  zr.onGift(this, player, "cake");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8073)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 15.0F, yr.gift("paw"));
                  zr.onGift(this, player, "paw");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8639)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, yr.gift("firework"));
                  zr.onGift(this, player, "firework");
                  return true;
               }
               break;
            case 9:
               if (stack.method_31574(class_1802.field_16998)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yn.gift("berries"));
                  zr.onGift(this, player, "berries");
                  return true;
               }

               if (stack.method_31574(class_1802.field_28410)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yn.gift("glow"));
                  zr.onGift(this, player, "glow");
                  return true;
               }

               if (stack.method_31574(class_1802.field_19059)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yn.gift("curtain"));
                  zr.onGift(this, player, "curtain");
                  return true;
               }
               break;
            case 10:
               if (stack.method_31574(class_1802.field_8687)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yD.gift("emerald"));
                  zr.onGift(this, player, "emerald");
                  return true;
               }

               if (stack.method_31574(class_1802.field_27022)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yD.gift("copper"));
                  zr.onGift(this, player, "copper");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8537)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yD.gift("observer"));
                  zr.onGift(this, player, "observer");
                  return true;
               }
               break;
            case 11:
               if (stack.method_31574(class_1802.field_19050)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zM.gift("wool"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8276)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zM.gift("thread"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8719)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zM.gift("ribbon"));
                  return true;
               }
               break;
            case 12:
               if (stack.method_31574(class_1802.field_8494)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, xC.gift("gold_block"));
                  zr.onGift(this, player, "gold_block");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8687)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, xC.gift("emerald"));
                  zr.onGift(this, player, "emerald");
                  return true;
               }

               if (stack.method_31574(class_1802.field_17531)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, xC.gift("sugar_cane"));
                  zr.onGift(this, player, "sugar_cane");
                  return true;
               }
               break;
            case 13:
               if (stack.method_31574(class_1802.field_8144)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zR.gift("disc13"));
                  zr.onGift(this, player, "disc13");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8245)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zR.gift("rabbit_hide"));
                  zr.onGift(this, player, "rabbit_hide");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8705)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zR.gift("water_bucket"));
                  zr.onGift(this, player, "water_bucket");
                  return true;
               }
               break;
            case 14:
               if (stack.method_31574(class_1802.field_8354)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zO.gift("magma"));
                  zr.onGift(this, player, "magma");
                  return true;
               }

               if (stack.method_31574(class_1802.field_28659)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zO.gift("glow_berries"));
                  zr.onGift(this, player, "glow_berries");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8777)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zO.gift("slime"));
                  zr.onGift(this, player, "slime");
                  return true;
               }
               break;
            case 15:
               if (stack.method_31574(class_1802.field_8543)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yd.gift("snowball"));
                  zr.onGift(this, player, "snowball");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8264)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yd.gift("red_dye"));
                  zr.onGift(this, player, "red_dye");
                  return true;
               }

               if (stack.method_31574(class_1802.field_17534)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yd.gift("cake"));
                  zr.onGift(this, player, "cake");
                  return true;
               }
               break;
            case 16:
               if (stack.method_31574(class_1802.field_23983)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yi.gift("chain"));
                  zr.onGift(this, player, "chain");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8693)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yi.gift("jack_o_lantern"));
                  zr.onGift(this, player, "jack_o_lantern");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8330)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yi.gift("pink_dye"));
                  zr.onGift(this, player, "pink_dye");
                  return true;
               }
               break;
            case 17:
               if (stack.method_31574(class_1802.field_8179)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yt.gift("carrot"));
                  zr.onGift(this, player, "carrot");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8317)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yt.gift("wheat_seeds"));
                  zr.onGift(this, player, "wheat_seeds");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8491)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yt.gift("dandelion"));
                  zr.onGift(this, player, "dandelion");
                  return true;
               }
               break;
            case 18:
               if (stack.method_31574(class_1802.field_27063)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zk.gift("amethyst"));
                  zr.onGift(this, player, "amethyst");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8725)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zk.gift("redstone"));
                  zr.onGift(this, player, "redstone");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8529)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zk.gift("book"));
                  zr.onGift(this, player, "book");
                  return true;
               }
               break;
            case 19:
               if (stack.method_31574(class_1802.field_8466) && !this.hasEnderChest) {
                  this.hasEnderChest = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 20.0F, "bonfie.companion_girl_entity.181");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8740) && !this.hasBrewingStand) {
                  this.hasBrewingStand = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 18.0F, "bonfie.companion_girl_entity.182");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8613)) {
                  this.acceptVariantGift(player, stack, true, "gift_love", SpecialGift.PRECIOUS, 18.0F, "bonfie.companion_girl_entity.183");
                  return true;
               }

               if (stack.method_31574(class_1802.field_28659)) {
                  this.acceptVariantGift(player, stack, true, "eat", SpecialGift.TRINKET, 16.0F, "bonfie.companion_girl_entity.184");
                  return true;
               }
               break;
            case 20:
               if (stack.method_31574(class_1802.field_8657) && !this.hasEnchantTable) {
                  this.hasEnchantTable = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 20.0F, "bonfie.companion_girl_entity.185");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8058) && !this.hasDiamondChest && player.method_5715()) {
                  this.hasDiamondChest = true;
                  this.applyFexaGiftBonuses();
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 20.0F, "bonfie.companion_girl_entity.186");
                  return true;
               }

               if (stack.method_31574(class_1802.field_22028) && !this.hasNetheriteChest && player.method_5715()) {
                  this.hasNetheriteChest = true;
                  this.applyFexaGiftBonuses();
                  this.acceptVariantGift(player, stack, true, "gift_love", SpecialGift.LEGENDARY, 25.0F, "bonfie.companion_girl_entity.187");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8802) && !this.hasDiamondSword && player.method_5715()) {
                  this.hasDiamondSword = true;
                  this.applyFexaGiftBonuses();
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 18.0F, "bonfie.companion_girl_entity.188");
                  return true;
               }

               if (stack.method_31574(class_1802.field_22022) && !this.hasNetheriteSword && player.method_5715()) {
                  this.hasNetheriteSword = true;
                  this.applyFexaGiftBonuses();
                  this.acceptVariantGift(player, stack, true, "gift_love", SpecialGift.LEGENDARY, 22.0F, "bonfie.companion_girl_entity.189");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8207)) {
                  this.acceptVariantGift(player, stack, true, "gift_love", SpecialGift.LEGENDARY, 25.0F, "bonfie.companion_girl_entity.190");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8323)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, "bonfie.companion_girl_entity.191");
                  return true;
               }
               break;
            case 21:
               if (stack.method_31574(class_1802.field_16315) && !this.hasBell) {
                  this.hasBell = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.USEFUL, 18.0F, "bonfie.companion_girl_entity.192");
                  return true;
               }

               if (stack.method_31574(class_1802.field_16309) && !this.hasSmoker) {
                  this.hasSmoker = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.USEFUL, 20.0F, "bonfie.companion_girl_entity.193");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8103)) {
                  if (!player.method_31549().field_7477) {
                     player.method_31548().method_7398(new class_1799(class_1802.field_8550));
                  }

                  this.acceptVariantGift(player, stack, true, "eat", SpecialGift.TRINKET, 16.0F, "bonfie.companion_girl_entity.194");
                  return true;
               }
               break;
            case 22:
               if (stack.method_31574(class_1802.field_8782) && !this.hasAnvil()) {
                  this.setHasAnvil(true);
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 20.0F, "bonfie.companion_girl_entity.441");
                  return true;
               }

               if (stack.method_31574(class_1802.field_16311) && !this.hasGrindstone) {
                  this.hasGrindstone = true;
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.USEFUL, 18.0F, "bonfie.companion_girl_entity.442");
                  return true;
               }

               if (stack.method_31574(class_1802.field_22020)) {
                  this.acceptVariantGift(player, stack, true, "gift_love", SpecialGift.PRECIOUS, 18.0F, "bonfie.companion_girl_entity.443");
                  return true;
               }

               if (stack.method_31574(class_1802.field_8463)) {
                  this.acceptVariantGift(player, stack, false, "nod_smile", SpecialGift.TRINKET, 14.0F, "bonfie.companion_girl_entity.444");
                  return true;
               }
               break;
            case 23:
               if (stack.method_31574(class_1802.field_27069)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yf.gift("amethyst"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_42696)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yf.gift("petals"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_28410)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yf.gift("ink"));
                  return true;
               }
               break;
            case 24:
               if (stack.method_31574(class_1802.field_8606)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yE.gift("bone"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8145)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yE.gift("flint"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8511)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yE.gift("rotten_flesh"));
                  return true;
               }
               break;
            case 25:
               if (stack.method_31574(class_1802.field_38746)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yH.gift("echo_shard"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8398)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yH.gift("skull"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_27024)) {
                  this.acceptVariantGift(player, stack, true, "nod_smile", SpecialGift.TRINKET, 14.0F, yH.gift("candle"));
                  return true;
               }
               break;
            case 26:
               if (stack.method_31574(class_1802.field_20417)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zh.gift("honey"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_42688)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zh.gift("cherry"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8153)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zh.gift("feather"));
                  return true;
               }
               break;
            case 27:
               if (stack.method_31574(class_1802.field_27063)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zl.gift("amethyst"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8643)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 15.0F, zl.gift("note"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8479)) {
                  this.acceptVariantGift(player, stack, true, "nod_smile", SpecialGift.TRINKET, 14.0F, zl.gift("sugar"));
                  return true;
               }
               break;
            case 28:
               if (stack.method_31574(class_1802.field_8529)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yI.gift("book"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_42694)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yI.gift("sakura"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_16998)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yI.gift("berries"));
                  return true;
               }
               break;
            case 29:
               if (stack.method_31574(class_1802.field_8494)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yX.gift("gold"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8846)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yX.gift("fish"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8759)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, yX.gift("lapis"));
                  return true;
               }
               break;
            case 30:
               String var7 = stack.method_31574(class_1802.field_8407)
                  ? "paper"
                  : (stack.method_31574(class_1802.field_19045) ? "fabric" : (stack.method_31574(class_1802.field_27024) ? "light" : null));
               if (var7 != null) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, xW.SAMMY.gift(var7));
                  return true;
               }
               break;
            case 31:
               String var6 = stack.method_31574(class_1802.field_8793)
                  ? "pulse"
                  : (stack.method_31574(class_1802.field_8777) ? "spring" : (stack.method_31574(class_1802.field_20414) ? "patch" : null));
               if (var6 != null) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 15.0F, xW.POPPI.gift(var6));
                  return true;
               }
               break;
            case 32:
               if (stack.method_31574(class_1802.field_27063)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 14.0F, xE.gift("amethyst"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8107)) {
                  this.acceptVariantGift(player, stack, true, "nod_smile", SpecialGift.TRINKET, 10.0F, xE.gift("arrow"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8557)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 18.0F, xE.gift("clock"));
                  return true;
               }
               break;
            case 33:
               if (stack.method_31574(class_1802.field_8773)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 18.0F, zp.gift("iron"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8176)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 12.0F, zp.gift("beef"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8745)) {
                  this.acceptVariantGift(player, stack, true, "nod_smile", SpecialGift.TRINKET, 14.0F, zp.gift("leather"));
                  return true;
               }
               break;
            case 34:
               if (stack.method_31574(class_1802.field_8071)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, zm.gift("golden_carrot"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8229)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, zm.gift("bread"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8074)) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 14.0F, zm.gift("flower_pot"));
                  return true;
               }
               break;
            case 35:
               if (stack.method_31574(class_1802.field_8601)) {
                  this.acceptVariantGift(player, stack, true, "gift_wow", SpecialGift.PRECIOUS, 19.0F, yB.gift("glowstone_dust"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_16539)) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, yB.gift("lantern"));
                  return true;
               }

               if (stack.method_31574(class_1802.field_8695)) {
                  this.acceptVariantGift(player, stack, true, "nod_smile", SpecialGift.TRINKET, 14.0F, yB.gift("gold_ingot"));
                  return true;
               }
         }

         return false;
      }
   }

    @Override
    public String[] adminHintLines() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[7];
                stringArray2[0] = "bonfie.companion_girl_entity.118";
                stringArray2[1] = "bonfie.companion_girl_entity.119";
                stringArray2[2] = "bonfie.companion_girl_entity.120";
                stringArray2[3] = "bonfie.companion_girl_entity.121";
                stringArray2[4] = "bonfie.companion_girl_entity.122";
                stringArray2[5] = "bonfie.companion_girl_entity.123";
                stringArray = stringArray2;
                stringArray2[6] = "bonfie.companion_girl_entity.124";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[8];
                stringArray3[0] = "bonfie.companion_girl_entity.125";
                stringArray3[1] = "bonfie.companion_girl_entity.126";
                stringArray3[2] = "bonfie.companion_girl_entity.127";
                stringArray3[3] = "bonfie.companion_girl_entity.128";
                stringArray3[4] = "bonfie.companion_girl_entity.129";
                stringArray3[5] = "bonfie.companion_girl_entity.130";
                stringArray3[6] = "bonfie.companion_girl_entity.131";
                stringArray = stringArray3;
                stringArray3[7] = "bonfie.companion_girl_entity.132";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[8];
                stringArray4[0] = "bonfie.companion_girl_entity.133";
                stringArray4[1] = "bonfie.companion_girl_entity.134";
                stringArray4[2] = "bonfie.companion_girl_entity.135";
                stringArray4[3] = "bonfie.companion_girl_entity.136";
                stringArray4[4] = "bonfie.companion_girl_entity.137";
                stringArray4[5] = "bonfie.companion_girl_entity.138";
                stringArray4[6] = "bonfie.companion_girl_entity.139";
                stringArray = stringArray4;
                stringArray4[7] = "bonfie.companion_girl_entity.140";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[8];
                stringArray5[0] = "bonfie.companion_girl_entity.423";
                stringArray5[1] = "bonfie.companion_girl_entity.424";
                stringArray5[2] = "bonfie.companion_girl_entity.425";
                stringArray5[3] = "bonfie.companion_girl_entity.426";
                stringArray5[4] = "bonfie.companion_girl_entity.427";
                stringArray5[5] = "bonfie.companion_girl_entity.428";
                stringArray5[6] = "bonfie.companion_girl_entity.429";
                stringArray = stringArray5;
                stringArray5[7] = "bonfie.companion_girl_entity.430";
                break;
            }
            case ELORA: {
                stringArray = yf.adminHints();
                break;
            }
            case LUCIA: {
                stringArray = yE.adminHints();
                break;
            }
            case MALO: {
                stringArray = yH.adminHints();
                break;
            }
            case RENAMON: {
                stringArray = zh.adminHints();
                break;
            }
            case ROXY: {
                stringArray = zl.adminHints();
                break;
            }
            case MIKO: {
                stringArray = yI.adminHints();
                break;
            }
            case NILE: {
                stringArray = yX.adminHints();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.adminHints();
                break;
            }
            case BALLORA: {
                stringArray = xM.adminHints();
                break;
            }
            case FFREDDY: {
                stringArray = yr.adminHints();
                break;
            }
            case FFOXY: {
                stringArray = yn.adminHints();
                break;
            }
            case LOLBIT: {
                stringArray = yD.adminHints();
                break;
            }
            case ANKHA: {
                stringArray = xC.adminHints();
                break;
            }
            case VILMA: {
                stringArray = zR.adminHints();
                break;
            }
            case ELIZA: {
                stringArray = yd.adminHints();
                break;
            }
            case ENNI: {
                stringArray = yi.adminHints();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.adminHints();
                break;
            }
            case RORRE: {
                stringArray = zk.adminHints();
                break;
            }
            case TSIRA: {
                stringArray = zO.adminHints();
                break;
            }
            case ARI: {
                stringArray = xE.adminHints();
                break;
            }
            case SIERA: {
                stringArray = zp.adminHints();
                break;
            }
            case MAKIMA: {
                stringArray = yG.adminHints();
                break;
            }
            case FEMMI: {
                stringArray = yk.adminHints();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.adminHints(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.adminHints();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.adminHints();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.adminHints();
                break;
            }
            case RUBIE: {
                stringArray = zm.adminHints();
                break;
            }
            case GOLDIE: {
                stringArray = yB.adminHints();
            }
        }
        return stringArray;
    }

    static Map<String, String[]> buildHelpRestyle() {
        HashMap<String, String[]> hashMap = new HashMap<String, String[]>();
        hashMap.put("bonfie.companion_girl_entity.141", new String[]{"bonfie.companion_girl_entity.142", "bonfie.companion_girl_entity.143", "bonfie.companion_girl_entity.144", "bonfie.companion_girl_entity.431"});
        hashMap.put("bonfie.companion_girl_entity.145", new String[]{"bonfie.companion_girl_entity.146", "bonfie.companion_girl_entity.147", "bonfie.companion_girl_entity.148", "bonfie.companion_girl_entity.432"});
        hashMap.put("bonfie.companion_girl_entity.149", new String[]{"bonfie.companion_girl_entity.150", "bonfie.companion_girl_entity.151", "bonfie.companion_girl_entity.152", "bonfie.companion_girl_entity.433"});
        hashMap.put("bonfie.companion_girl_entity.153", new String[]{"bonfie.companion_girl_entity.154", "bonfie.companion_girl_entity.155", "bonfie.companion_girl_entity.156", "bonfie.companion_girl_entity.434"});
        hashMap.put("bonfie.companion_girl_entity.157", new String[]{"bonfie.companion_girl_entity.158", "bonfie.companion_girl_entity.159", "bonfie.companion_girl_entity.160", "bonfie.companion_girl_entity.435"});
        hashMap.put("bonfie.companion_girl_entity.161", new String[]{"bonfie.companion_girl_entity.162", "bonfie.companion_girl_entity.163", "bonfie.companion_girl_entity.164", "bonfie.companion_girl_entity.436"});
        hashMap.put("bonfie.companion_girl_entity.165", new String[]{"bonfie.companion_girl_entity.166", "bonfie.companion_girl_entity.167", "bonfie.companion_girl_entity.168", "bonfie.companion_girl_entity.437"});
        hashMap.put("bonfie.companion_girl_entity.169", new String[]{"bonfie.companion_girl_entity.170", "bonfie.companion_girl_entity.171", "bonfie.companion_girl_entity.172", "bonfie.companion_girl_entity.438"});
        hashMap.put("bonfie.companion_girl_entity.173", new String[]{"bonfie.companion_girl_entity.174", "bonfie.companion_girl_entity.175", "bonfie.companion_girl_entity.176", "bonfie.companion_girl_entity.439"});
        hashMap.put("bonfie.companion_girl_entity.177", new String[]{"bonfie.companion_girl_entity.178", "bonfie.companion_girl_entity.179", "bonfie.companion_girl_entity.180", "bonfie.companion_girl_entity.440"});
        return hashMap;
    }

    @Override
    public float getEyelidCloseScale() {
        return this.variant.getEyelidCloseScale();
    }

    public double nyxBreathAnimationTick(double d) {
        return Math.max(0.0, (double)this.method_37908().method_8510() + d - (double)((Long)this.field_6011.method_12789(NYX_BREATH_EMIT_AT)).longValue() + 12.0);
    }

    @Override
    public boolean canDanceToJukebox() {
        return !this.isLoopDancing() && super.canDanceToJukebox();
    }

    public boolean hasEnchantTable() {
        return this.hasEnchantTable;
    }

    @Override
    public boolean cookBatchBoosted() {
        return this.variant == CompanionVariant.CHIKU && this.hasBell;
    }

    public String pinnedFaceAct() {
        return (String)this.field_6011.method_12789(FACE_PIN);
    }

    public boolean isNyxBreathing() {
        return (Boolean)this.field_6011.method_12789(NYX_BREATHING);
    }

    void offerSnack(class_1657 class_16572, class_1799 class_17992, tG tG2) {
        if (this.snack.onCooldown()) {
            this.sayTo(class_16572, tG2.waitLine);
            return;
        }
        this.snack.markCooldown();
        if (!class_16572.method_31549().field_7477) {
            class_17992.method_7934(1);
        }
        Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.TRINKET), 15.0f);
        Fo.recordFor(this, class_16572, PlayerAction.GIFT);
        this.method_5783(Hn.GIFT, 1.0f, 1.1f);
        if (this.snack.start(class_16572, tG2)) {
            return;
        }
        this.requestAction("eat");
        this.triggerFlirtFace(80);
        this.sayTo(class_16572, this.snack.endLine(tG2));
    }

    public boolean isLoopDancing() {
        return (Boolean)this.field_6011.method_12789(LOOP_DANCE);
    }

    @Override
    public boolean cookQualityBoosted() {
        return this.variant == CompanionVariant.CHIKU && this.hasSmoker;
    }

    @Override
    public boolean hasEyelids() {
        return this.variant.hasEyelids();
    }

    public boolean isFaceHeldOpen() {
        return (Boolean)this.field_6011.method_12789(FACE_OPEN);
    }

    void setLoopDancing(boolean bl) {
        if ((Boolean)this.field_6011.method_12789(LOOP_DANCE) != bl) {
            this.field_6011.method_12778(LOOP_DANCE, bl);
        }
    }

    void tickFrenniHerd() {
        if (this.variant != CompanionVariant.FRENNI) {
            return;
        }
        if (--this.herdPulse > 0) {
            return;
        }
        this.herdPulse = 20;
        if (this.isHeldStill() || this.method_24345() || this.isLyingInBed()) {
            return;
        }
        if (this.getMode() != BonfieMode.CARETAKER || !this.getCareTask().includes(BonfieCareTask.BREED)) {
            return;
        }
        class_238 class_2382 = this.method_5829().method_1009(10.0, 4.0, 10.0);
        for (class_1429 class_14293 : this.method_37908().method_8390(class_1429.class, class_2382, class_14292 -> class_14292.method_5805() && !class_14292.method_5934() && !class_14292.method_5765() && uH.isFarmAnimal(class_14292))) {
            if (!(class_14293.method_5858((class_1297)this) > 9.0) || !class_14293.method_5942().method_6357()) continue;
            class_14293.method_5942().method_6335((class_1297)this, 1.0);
        }
    }

    public boolean testSnack(class_1657 class_16572) {
        return this.snack.start(class_16572, this.snack.nextTestKind());
    }

    public CompanionVariant getVariant() {
        return this.variant;
    }

    @Override
    protected String[] sleepWalkPool() {
        String string = this.variant.name().toLowerCase(Locale.ROOT);
        String[] stringArray = new String[6];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = "bonfie.sleep.walk." + ((String)string) + "." + ((int)(i + 1));
        }
        return stringArray;
    }

    @Override
    public String[] aaPatrolLinePool() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> PATROL_CHIKU;            case FEXA -> PATROL_FEXA;            case FRENNI -> PATROL_FRENNI;            case MARIE -> PATROL_MARIE;            case ELORA -> yf.patrol();            case LUCIA -> yE.patrol();            case MALO -> yH.patrol();            case RENAMON -> zh.patrol();            case ROXY -> zl.patrol();            case MIKO -> yI.patrol();            case NILE -> yX.patrol();            case CELESTIA -> xQ.patrol();            case BALLORA -> xM.patrol();            case FFREDDY -> yr.patrol();            case FFOXY -> yn.patrol();            case LOLBIT -> yD.patrol();            case ANKHA -> xC.patrol();            case VILMA -> zR.patrol();            case ELIZA -> yd.patrol();            case ENNI -> yi.patrol();            case FLUTTERSHY -> yt.patrol();            case RORRE -> zk.patrol();            case TSIRA -> zO.patrol();            case ARI -> xE.patrol();            case SIERA -> zp.patrol();            case MAKIMA -> yG.patrol();            case FEMMI -> yk.patrol();            case NYX, SKELLIGA, KABOOM -> yS.patrol(this.variant.getId());            case TANGLE -> zM.patrol();            case SAMMY -> xW.SAMMY.patrol();            case POPPI -> xW.POPPI.patrol();            case RUBIE -> zm.patrol();            case GOLDIE -> yB.patrol();        };
    }

    @Override
    public BonfieSong[] songs() {
        BonfieSong[] bonfieSongArray;
        if (this.variant == CompanionVariant.FRENNI) {
            BonfieSong[] bonfieSongArray2 = new BonfieSong[3];
            bonfieSongArray2[0] = BonfieSong.SONG_4;
            bonfieSongArray2[1] = BonfieSong.SONG_5;
            bonfieSongArray = bonfieSongArray2;
            bonfieSongArray2[2] = BonfieSong.SONG_24;
        } else {
            BonfieSong[] bonfieSongArray3 = new BonfieSong[1];
            bonfieSongArray = bonfieSongArray3;
            bonfieSongArray3[0] = BonfieSong.SONG_24;
        }
        return bonfieSongArray;
    }

    @Override
    public String[] sniperModuleLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[3];
                stringArray2[0] = "bonfie.module.sniper.chiku.1";
                stringArray2[1] = "bonfie.module.sniper.chiku.2";
                stringArray = stringArray2;
                stringArray2[2] = "bonfie.module.sniper.chiku.3";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[3];
                stringArray3[0] = "bonfie.module.sniper.fexa.1";
                stringArray3[1] = "bonfie.module.sniper.fexa.2";
                stringArray = stringArray3;
                stringArray3[2] = "bonfie.module.sniper.fexa.3";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[3];
                stringArray4[0] = "bonfie.module.sniper.frenni.1";
                stringArray4[1] = "bonfie.module.sniper.frenni.2";
                stringArray = stringArray4;
                stringArray4[2] = "bonfie.module.sniper.frenni.3";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[3];
                stringArray5[0] = "bonfie.module.sniper.marie.1";
                stringArray5[1] = "bonfie.module.sniper.marie.2";
                stringArray = stringArray5;
                stringArray5[2] = "bonfie.module.sniper.marie.3";
                break;
            }
            case ELORA: {
                String[] stringArray6 = new String[3];
                stringArray6[0] = "bonfie.module.sniper.elora.1";
                stringArray6[1] = "bonfie.module.sniper.elora.2";
                stringArray = stringArray6;
                stringArray6[2] = "bonfie.module.sniper.elora.3";
                break;
            }
            case LUCIA: {
                String[] stringArray7 = new String[3];
                stringArray7[0] = "bonfie.module.sniper.lucia.1";
                stringArray7[1] = "bonfie.module.sniper.lucia.2";
                stringArray = stringArray7;
                stringArray7[2] = "bonfie.module.sniper.lucia.3";
                break;
            }
            case MALO: {
                String[] stringArray8 = new String[3];
                stringArray8[0] = "bonfie.module.sniper.malo.1";
                stringArray8[1] = "bonfie.module.sniper.malo.2";
                stringArray = stringArray8;
                stringArray8[2] = "bonfie.module.sniper.malo.3";
                break;
            }
            case RENAMON: {
                String[] stringArray9 = new String[3];
                stringArray9[0] = "bonfie.module.sniper.renamon.1";
                stringArray9[1] = "bonfie.module.sniper.renamon.2";
                stringArray = stringArray9;
                stringArray9[2] = "bonfie.module.sniper.renamon.3";
                break;
            }
            case ROXY: {
                String[] stringArray10 = new String[3];
                stringArray10[0] = "bonfie.module.sniper.roxy.1";
                stringArray10[1] = "bonfie.module.sniper.roxy.2";
                stringArray = stringArray10;
                stringArray10[2] = "bonfie.module.sniper.roxy.3";
                break;
            }
            case MIKO: {
                String[] stringArray11 = new String[3];
                stringArray11[0] = "bonfie.module.sniper.miko.1";
                stringArray11[1] = "bonfie.module.sniper.miko.2";
                stringArray = stringArray11;
                stringArray11[2] = "bonfie.module.sniper.miko.3";
                break;
            }
            case NILE: {
                String[] stringArray12 = new String[3];
                stringArray12[0] = "bonfie.module.sniper.nile.1";
                stringArray12[1] = "bonfie.module.sniper.nile.2";
                stringArray = stringArray12;
                stringArray12[2] = "bonfie.module.sniper.nile.3";
                break;
            }
            case CELESTIA: {
                String[] stringArray13 = new String[3];
                stringArray13[0] = "bonfie.module.sniper.celestia.1";
                stringArray13[1] = "bonfie.module.sniper.celestia.2";
                stringArray = stringArray13;
                stringArray13[2] = "bonfie.module.sniper.celestia.3";
                break;
            }
            case BALLORA: {
                String[] stringArray14 = new String[3];
                stringArray14[0] = "bonfie.module.sniper.ballora.1";
                stringArray14[1] = "bonfie.module.sniper.ballora.2";
                stringArray = stringArray14;
                stringArray14[2] = "bonfie.module.sniper.ballora.3";
                break;
            }
            case FFREDDY: {
                String[] stringArray15 = new String[3];
                stringArray15[0] = "bonfie.module.sniper.ffreddy.1";
                stringArray15[1] = "bonfie.module.sniper.ffreddy.2";
                stringArray = stringArray15;
                stringArray15[2] = "bonfie.module.sniper.ffreddy.3";
                break;
            }
            case FFOXY: {
                String[] stringArray16 = new String[3];
                stringArray16[0] = "bonfie.module.sniper.ffoxy.1";
                stringArray16[1] = "bonfie.module.sniper.ffoxy.2";
                stringArray = stringArray16;
                stringArray16[2] = "bonfie.module.sniper.ffoxy.3";
                break;
            }
            case LOLBIT: {
                String[] stringArray17 = new String[3];
                stringArray17[0] = "bonfie.module.sniper.lolbit.1";
                stringArray17[1] = "bonfie.module.sniper.lolbit.2";
                stringArray = stringArray17;
                stringArray17[2] = "bonfie.module.sniper.lolbit.3";
                break;
            }
            case ANKHA: {
                String[] stringArray18 = new String[3];
                stringArray18[0] = "bonfie.module.sniper.ankha.1";
                stringArray18[1] = "bonfie.module.sniper.ankha.2";
                stringArray = stringArray18;
                stringArray18[2] = "bonfie.module.sniper.ankha.3";
                break;
            }
            case VILMA: {
                String[] stringArray19 = new String[3];
                stringArray19[0] = "bonfie.module.sniper.vilma.1";
                stringArray19[1] = "bonfie.module.sniper.vilma.2";
                stringArray = stringArray19;
                stringArray19[2] = "bonfie.module.sniper.vilma.3";
                break;
            }
            case ELIZA: {
                String[] stringArray20 = new String[3];
                stringArray20[0] = "bonfie.module.sniper.eliza.1";
                stringArray20[1] = "bonfie.module.sniper.eliza.2";
                stringArray = stringArray20;
                stringArray20[2] = "bonfie.module.sniper.eliza.3";
                break;
            }
            case ENNI: {
                String[] stringArray21 = new String[3];
                stringArray21[0] = "bonfie.module.sniper.enni.1";
                stringArray21[1] = "bonfie.module.sniper.enni.2";
                stringArray = stringArray21;
                stringArray21[2] = "bonfie.module.sniper.enni.3";
                break;
            }
            case FLUTTERSHY: {
                String[] stringArray22 = new String[3];
                stringArray22[0] = "bonfie.module.sniper.fluttershy.1";
                stringArray22[1] = "bonfie.module.sniper.fluttershy.2";
                stringArray = stringArray22;
                stringArray22[2] = "bonfie.module.sniper.fluttershy.3";
                break;
            }
            case RORRE: {
                String[] stringArray23 = new String[3];
                stringArray23[0] = "bonfie.module.sniper.rorre.1";
                stringArray23[1] = "bonfie.module.sniper.rorre.2";
                stringArray = stringArray23;
                stringArray23[2] = "bonfie.module.sniper.rorre.3";
                break;
            }
            case TSIRA: {
                String[] stringArray24 = new String[3];
                stringArray24[0] = "bonfie.module.sniper.tsira.1";
                stringArray24[1] = "bonfie.module.sniper.tsira.2";
                stringArray = stringArray24;
                stringArray24[2] = "bonfie.module.sniper.tsira.3";
                break;
            }
            case ARI: {
                String[] stringArray25 = new String[3];
                stringArray25[0] = "bonfie.module.sniper.ari.1";
                stringArray25[1] = "bonfie.module.sniper.ari.2";
                stringArray = stringArray25;
                stringArray25[2] = "bonfie.module.sniper.ari.3";
                break;
            }
            case SIERA: {
                String[] stringArray26 = new String[3];
                stringArray26[0] = "bonfie.module.sniper.siera.1";
                stringArray26[1] = "bonfie.module.sniper.siera.2";
                stringArray = stringArray26;
                stringArray26[2] = "bonfie.module.sniper.siera.3";
                break;
            }
            case MAKIMA: {
                String[] stringArray27 = new String[3];
                stringArray27[0] = "bonfie.module.sniper.makima.1";
                stringArray27[1] = "bonfie.module.sniper.makima.2";
                stringArray = stringArray27;
                stringArray27[2] = "bonfie.module.sniper.makima.3";
                break;
            }
            case FEMMI: {
                String[] stringArray28 = new String[3];
                stringArray28[0] = "bonfie.module.sniper.femmi.1";
                stringArray28[1] = "bonfie.module.sniper.femmi.2";
                stringArray = stringArray28;
                stringArray28[2] = "bonfie.module.sniper.femmi.3";
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                String[] stringArray29 = new String[1];
                stringArray = stringArray29;
                stringArray29[0] = "bonfie." + ((String)this.variant.getId()) + ".module.sniper";
                break;
            }
            case TANGLE: {
                String[] stringArray30 = new String[3];
                stringArray30[0] = "bonfie.module.sniper.tangle.1";
                stringArray30[1] = "bonfie.module.sniper.tangle.2";
                stringArray = stringArray30;
                stringArray30[2] = "bonfie.module.sniper.tangle.3";
                break;
            }
            case SAMMY: {
                String[] stringArray31 = new String[3];
                stringArray31[0] = "bonfie.module.sniper.sammy.1";
                stringArray31[1] = "bonfie.module.sniper.sammy.2";
                stringArray = stringArray31;
                stringArray31[2] = "bonfie.module.sniper.sammy.3";
                break;
            }
            case POPPI: {
                String[] stringArray32 = new String[3];
                stringArray32[0] = "bonfie.module.sniper.poppi.1";
                stringArray32[1] = "bonfie.module.sniper.poppi.2";
                stringArray = stringArray32;
                stringArray32[2] = "bonfie.module.sniper.poppi.3";
                break;
            }
            case GOLDIE: {
                String[] stringArray33 = new String[3];
                stringArray33[0] = "bonfie.module.sniper.goldie.1";
                stringArray33[1] = "bonfie.module.sniper.goldie.2";
                stringArray = stringArray33;
                stringArray33[2] = "bonfie.module.sniper.goldie.3";
                break;
            }
            case RUBIE: {
                String[] stringArray34 = new String[3];
                stringArray34[0] = "bonfie.module.sniper.rubie.1";
                stringArray34[1] = "bonfie.module.sniper.rubie.2";
                stringArray = stringArray34;
                stringArray34[2] = "bonfie.module.sniper.rubie.3";
            }
        }
        return stringArray;
    }

    @Override
    public void method_6091(class_243 class_2432) {
        if (this.variant == CompanionVariant.NYX && this.nyxFlight.travel(class_2432)) {
            return;
        }
        super.method_6091(class_2432);
    }

    public zu sisterScale() {
        return this.sisterScale;
    }

    @Override
    public double method_5621() {
        return this.variant == CompanionVariant.NYX && !this.isCarryingInArms() ? 1.25383076 : super.method_5621();
    }

    @Override
    public void onCareReceived() {
        class_1657 class_16572;
        if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && this.giftTick != this.method_37908().method_8510()) {
            zr.onCare(this);
            return;
        }
        if (this.variant != CompanionVariant.CELESTIA || this.method_37908().field_9236) {
            return;
        }
        if (this.giftTick == this.method_37908().method_8510()) {
            return;
        }
        class_1309 class_13092 = this.method_35057();
        class_1657 class_16573 = class_13092 instanceof class_1657 ? (class_16572 = (class_1657)class_13092) : null;
        this.favor.onCare(this, class_16573);
    }

    @Override
    public boolean isBeyondRepair() {
        return this.variant == CompanionVariant.VILMA;
    }

    @Override
    public double lyingLift() {
        double d = switch (this.variant) {
            case FEXA -> 0.18875;            case FFOXY, LOLBIT, TANGLE, ANKHA, ELORA, LUCIA, MALO, ROXY -> 0.07125;            case BALLORA, MARIE, RENAMON -> 0.031875;            case ELIZA -> 0.05125;            case ENNI -> 0.029375;            case FLUTTERSHY, RORRE -> -0.04625;            case RUBIE -> 0.07875;            case ARI -> (this.getStyle() == GirlStyle.ARI_FULL_NUDE ? -0.0612368 : (this.getStyle() == GirlStyle.ARI_NUDE ? -0.3612368 : -0.2317372)) / 16.0;            case SIERA -> -0.10348889375;            case MAKIMA -> -0.048520304;            case FEMMI -> 0.0052092754;            case NYX -> 0.00571366725;            case SKELLIGA -> {                if (this.getStyle() == GirlStyle.SKELLIGA_NUDE_HANDS || this.getStyle() == GirlStyle.SKELLIGA_NUDE_NO_HANDS) {
                    yield 0.02327312637;
                }
                yield 0.02207462302;
            }
            case KABOOM -> -0.01482363117;            default -> 0.0;
            case CELESTIA, SAMMY -> 0.034375;            case POPPI -> -0.096875;        };
        return d + (switch (this.getStyle().getId()) {
            case "starbucks" -> {
                if (this.variant == CompanionVariant.CHIKU) {
                    yield 0.020625;
                }
                yield 0.0;
            }
            case "marine" -> {
                if (this.variant == CompanionVariant.FEXA) {
                    yield 0.008125;
                }
                yield 0.0;
            }
            case "dushka_v2" -> {
                if (this.variant == CompanionVariant.MIKO) {
                    yield 0.048125;
                }
                yield 0.0;
            }
            default -> 0.0;
        });
    }

    @Override
    public float modelScale() {
        return this.variant == CompanionVariant.SAMMY ? 0.8925f : (this.variant == CompanionVariant.POPPI ? 0.805f : (this.variant == CompanionVariant.CELESTIA || this.variant == CompanionVariant.NYX || this.variant == CompanionVariant.SKELLIGA || this.variant == CompanionVariant.KABOOM ? 0.8925f : 1.0f));
    }

    public class_2338 getBirthHouse() {
        return this.birthHouse;
    }

    public class_243 nyxFlightCameraFrom() {
        Vector3f vector3f = (Vector3f)this.field_6011.method_12789(NYX_CAMERA_FROM);
        return new class_243((double)vector3f.x(), (double)vector3f.y(), (double)vector3f.z());
    }

    @Override
    protected String[] giftLinePool(th th2) {
        String[] stringArray;
        block0 : switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                switch (th2) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case FLOWER: {
                        String[] stringArray2 = new String[4];
                        stringArray2[0] = "bonfie.companion_girl_entity.198";
                        stringArray2[1] = "bonfie.companion_girl_entity.199";
                        stringArray2[2] = "bonfie.companion_girl_entity.200";
                        stringArray = stringArray2;
                        stringArray2[3] = "bonfie.companion_girl_entity.201";
                        break block0;
                    }
                    case EMERALD: {
                        String[] stringArray3 = new String[3];
                        stringArray3[0] = "bonfie.companion_girl_entity.202";
                        stringArray3[1] = "bonfie.companion_girl_entity.203";
                        stringArray = stringArray3;
                        stringArray3[2] = "bonfie.companion_girl_entity.204";
                        break block0;
                    }
                    case DIAMOND: {
                        String[] stringArray4 = new String[3];
                        stringArray4[0] = "bonfie.companion_girl_entity.205";
                        stringArray4[1] = "bonfie.companion_girl_entity.206";
                        stringArray = stringArray4;
                        stringArray4[2] = "bonfie.companion_girl_entity.207";
                        break block0;
                    }
                    case NETHERITE: 
                }
                String[] stringArray5 = new String[3];
                stringArray5[0] = "bonfie.companion_girl_entity.208";
                stringArray5[1] = "bonfie.companion_girl_entity.209";
                stringArray = stringArray5;
                stringArray5[2] = "bonfie.companion_girl_entity.210";
                break;
            }
            case FEXA: {
                switch (th2) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case FLOWER: {
                        String[] stringArray6 = new String[4];
                        stringArray6[0] = "bonfie.companion_girl_entity.211";
                        stringArray6[1] = "bonfie.companion_girl_entity.212";
                        stringArray6[2] = "bonfie.companion_girl_entity.213";
                        stringArray = stringArray6;
                        stringArray6[3] = "bonfie.companion_girl_entity.214";
                        break block0;
                    }
                    case EMERALD: {
                        String[] stringArray7 = new String[3];
                        stringArray7[0] = "bonfie.companion_girl_entity.215";
                        stringArray7[1] = "bonfie.companion_girl_entity.216";
                        stringArray = stringArray7;
                        stringArray7[2] = "bonfie.companion_girl_entity.217";
                        break block0;
                    }
                    case DIAMOND: {
                        String[] stringArray8 = new String[3];
                        stringArray8[0] = "bonfie.companion_girl_entity.218";
                        stringArray8[1] = "bonfie.companion_girl_entity.219";
                        stringArray = stringArray8;
                        stringArray8[2] = "bonfie.companion_girl_entity.220";
                        break block0;
                    }
                    case NETHERITE: 
                }
                String[] stringArray9 = new String[3];
                stringArray9[0] = "bonfie.companion_girl_entity.221";
                stringArray9[1] = "bonfie.companion_girl_entity.222";
                stringArray = stringArray9;
                stringArray9[2] = "bonfie.companion_girl_entity.223";
                break;
            }
            case FRENNI: {
                switch (th2) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case FLOWER: {
                        String[] stringArray10 = new String[4];
                        stringArray10[0] = "bonfie.companion_girl_entity.224";
                        stringArray10[1] = "bonfie.companion_girl_entity.225";
                        stringArray10[2] = "bonfie.companion_girl_entity.226";
                        stringArray = stringArray10;
                        stringArray10[3] = "bonfie.companion_girl_entity.227";
                        break block0;
                    }
                    case EMERALD: {
                        String[] stringArray11 = new String[3];
                        stringArray11[0] = "bonfie.companion_girl_entity.228";
                        stringArray11[1] = "bonfie.companion_girl_entity.229";
                        stringArray = stringArray11;
                        stringArray11[2] = "bonfie.companion_girl_entity.230";
                        break block0;
                    }
                    case DIAMOND: {
                        String[] stringArray12 = new String[3];
                        stringArray12[0] = "bonfie.companion_girl_entity.231";
                        stringArray12[1] = "bonfie.companion_girl_entity.232";
                        stringArray = stringArray12;
                        stringArray12[2] = "bonfie.companion_girl_entity.233";
                        break block0;
                    }
                    case NETHERITE: 
                }
                String[] stringArray13 = new String[3];
                stringArray13[0] = "bonfie.companion_girl_entity.234";
                stringArray13[1] = "bonfie.companion_girl_entity.235";
                stringArray = stringArray13;
                stringArray13[2] = "bonfie.companion_girl_entity.236";
                break;
            }
            case MARIE: {
                switch (th2) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case FLOWER: {
                        String[] stringArray14 = new String[4];
                        stringArray14[0] = "bonfie.companion_girl_entity.446";
                        stringArray14[1] = "bonfie.companion_girl_entity.447";
                        stringArray14[2] = "bonfie.companion_girl_entity.448";
                        stringArray = stringArray14;
                        stringArray14[3] = "bonfie.companion_girl_entity.449";
                        break block0;
                    }
                    case EMERALD: {
                        String[] stringArray15 = new String[3];
                        stringArray15[0] = "bonfie.companion_girl_entity.450";
                        stringArray15[1] = "bonfie.companion_girl_entity.451";
                        stringArray = stringArray15;
                        stringArray15[2] = "bonfie.companion_girl_entity.452";
                        break block0;
                    }
                    case DIAMOND: {
                        String[] stringArray16 = new String[3];
                        stringArray16[0] = "bonfie.companion_girl_entity.453";
                        stringArray16[1] = "bonfie.companion_girl_entity.454";
                        stringArray = stringArray16;
                        stringArray16[2] = "bonfie.companion_girl_entity.455";
                        break block0;
                    }
                    case NETHERITE: 
                }
                String[] stringArray17 = new String[3];
                stringArray17[0] = "bonfie.companion_girl_entity.456";
                stringArray17[1] = "bonfie.companion_girl_entity.457";
                stringArray = stringArray17;
                stringArray17[2] = "bonfie.companion_girl_entity.458";
                break;
            }
            case ELORA: {
                stringArray = yf.gifts(th2);
                break;
            }
            case LUCIA: {
                stringArray = yE.gifts(th2);
                break;
            }
            case MALO: {
                stringArray = yH.gifts(th2);
                break;
            }
            case RENAMON: {
                stringArray = zh.gifts(th2);
                break;
            }
            case ROXY: {
                stringArray = zl.gifts(th2);
                break;
            }
            case MIKO: {
                stringArray = yI.gifts(th2);
                break;
            }
            case NILE: {
                stringArray = yX.gifts(th2);
                break;
            }
            case CELESTIA: {
                stringArray = xQ.gifts(th2);
                break;
            }
            case BALLORA: {
                stringArray = xM.gifts(th2);
                break;
            }
            case FFREDDY: {
                stringArray = yr.gifts(th2);
                break;
            }
            case FFOXY: {
                stringArray = yn.gifts(th2);
                break;
            }
            case LOLBIT: {
                stringArray = yD.gifts(th2);
                break;
            }
            case ANKHA: {
                stringArray = xC.gifts(th2);
                break;
            }
            case VILMA: {
                stringArray = zR.gifts(th2);
                break;
            }
            case ELIZA: {
                stringArray = yd.gifts(th2);
                break;
            }
            case ENNI: {
                stringArray = yi.gifts(th2);
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.gifts(th2);
                break;
            }
            case RORRE: {
                stringArray = zk.gifts(th2);
                break;
            }
            case TSIRA: {
                stringArray = zO.gifts(th2);
                break;
            }
            case ARI: {
                stringArray = xE.gifts(th2);
                break;
            }
            case SIERA: {
                stringArray = zp.gifts(th2);
                break;
            }
            case MAKIMA: {
                stringArray = yG.gifts(th2);
                break;
            }
            case FEMMI: {
                stringArray = yk.gifts(th2);
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.gifts(this.variant.getId(), th2);
                break;
            }
            case TANGLE: {
                stringArray = zM.gifts(th2);
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.gifts(th2);
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.gifts(th2);
                break;
            }
            case RUBIE: {
                stringArray = zm.gifts(th2);
                break;
            }
            case GOLDIE: {
                stringArray = yB.gifts(th2);
            }
        }
        return stringArray;
    }

    public float method_6017() {
        return super.method_6017() * this.variant.getVoicePitch();
    }

    @Override
    public zW pupilReach() {
        return this.variant.pupilReach();
    }

    @Override
    public String[] aaLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[4];
                stringArray2[0] = "bonfie.aa.chiku.1";
                stringArray2[1] = "bonfie.aa.chiku.2";
                stringArray2[2] = "bonfie.aa.chiku.3";
                stringArray = stringArray2;
                stringArray2[3] = "bonfie.aa.chiku.4";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[4];
                stringArray3[0] = "bonfie.aa.fexa.1";
                stringArray3[1] = "bonfie.aa.fexa.2";
                stringArray3[2] = "bonfie.aa.fexa.3";
                stringArray = stringArray3;
                stringArray3[3] = "bonfie.aa.fexa.4";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[4];
                stringArray4[0] = "bonfie.aa.frenni.1";
                stringArray4[1] = "bonfie.aa.frenni.2";
                stringArray4[2] = "bonfie.aa.frenni.3";
                stringArray = stringArray4;
                stringArray4[3] = "bonfie.aa.frenni.4";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[4];
                stringArray5[0] = "bonfie.aa.marie.1";
                stringArray5[1] = "bonfie.aa.marie.2";
                stringArray5[2] = "bonfie.aa.marie.3";
                stringArray = stringArray5;
                stringArray5[3] = "bonfie.aa.marie.4";
                break;
            }
            case ELORA: {
                stringArray = yf.aa();
                break;
            }
            case LUCIA: {
                stringArray = yE.aa();
                break;
            }
            case MALO: {
                stringArray = yH.aa();
                break;
            }
            case RENAMON: {
                stringArray = zh.aa();
                break;
            }
            case ROXY: {
                stringArray = zl.aa();
                break;
            }
            case MIKO: {
                stringArray = yI.aa();
                break;
            }
            case NILE: {
                stringArray = yX.aa();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.aa();
                break;
            }
            case BALLORA: {
                stringArray = xM.aa();
                break;
            }
            case FFREDDY: {
                stringArray = yr.aa();
                break;
            }
            case FFOXY: {
                stringArray = yn.aa();
                break;
            }
            case LOLBIT: {
                stringArray = yD.aa();
                break;
            }
            case ANKHA: {
                stringArray = xC.aa();
                break;
            }
            case VILMA: {
                stringArray = zR.aa();
                break;
            }
            case ELIZA: {
                stringArray = yd.aa();
                break;
            }
            case ENNI: {
                stringArray = yi.aa();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.aa();
                break;
            }
            case RORRE: {
                stringArray = zk.aa();
                break;
            }
            case TSIRA: {
                stringArray = zO.aa();
                break;
            }
            case ARI: {
                stringArray = xE.aa();
                break;
            }
            case SIERA: {
                stringArray = zp.aa();
                break;
            }
            case MAKIMA: {
                stringArray = yG.aa();
                break;
            }
            case FEMMI: {
                stringArray = yk.aa();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.aa(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.aa();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.aa();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.aa();
                break;
            }
            case RUBIE: {
                stringArray = zm.aa();
                break;
            }
            case GOLDIE: {
                stringArray = yB.aa();
            }
        }
        return stringArray;
    }

    public yP mobGirlsState() {
        return this.mobGirlsState;
    }

    @Override
    public float getEyelidLowerCloseY() {
        return this.variant.getEyelidLowerCloseY();
    }

    public xY(class_1299<? extends class_1321> class_12992, class_1937 class_19372, CompanionVariant companionVariant) {
        super(class_12992, class_19372);
        this.nyxFlight = new FD(this);
        this.favor = new xO();
        this.sisterScale = new zu();
        this.giftTick = Long.MIN_VALUE;
        this.poppiRemote = new class_2499();
        this.variant = companionVariant;
        this.method_18382();
        this.setGlowingHearts(companionVariant == CompanionVariant.MARIE);
    }

    @Override
    protected String[] petLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[5];
                stringArray2[0] = "bonfie.companion_girl_entity.237";
                stringArray2[1] = "bonfie.companion_girl_entity.238";
                stringArray2[2] = "bonfie.companion_girl_entity.239";
                stringArray2[3] = "bonfie.companion_girl_entity.240";
                stringArray = stringArray2;
                stringArray2[4] = "bonfie.companion_girl_entity.241";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[5];
                stringArray3[0] = "bonfie.companion_girl_entity.242";
                stringArray3[1] = "bonfie.companion_girl_entity.243";
                stringArray3[2] = "bonfie.companion_girl_entity.244";
                stringArray3[3] = "bonfie.companion_girl_entity.245";
                stringArray = stringArray3;
                stringArray3[4] = "bonfie.companion_girl_entity.246";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[5];
                stringArray4[0] = "bonfie.companion_girl_entity.247";
                stringArray4[1] = "bonfie.companion_girl_entity.248";
                stringArray4[2] = "bonfie.companion_girl_entity.249";
                stringArray4[3] = "bonfie.companion_girl_entity.250";
                stringArray = stringArray4;
                stringArray4[4] = "bonfie.companion_girl_entity.251";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[5];
                stringArray5[0] = "bonfie.companion_girl_entity.459";
                stringArray5[1] = "bonfie.companion_girl_entity.460";
                stringArray5[2] = "bonfie.companion_girl_entity.461";
                stringArray5[3] = "bonfie.companion_girl_entity.462";
                stringArray = stringArray5;
                stringArray5[4] = "bonfie.companion_girl_entity.463";
                break;
            }
            case ELORA: {
                stringArray = yf.pet();
                break;
            }
            case LUCIA: {
                stringArray = yE.pet();
                break;
            }
            case MALO: {
                stringArray = yH.pet();
                break;
            }
            case RENAMON: {
                stringArray = zh.pet();
                break;
            }
            case ROXY: {
                stringArray = zl.pet();
                break;
            }
            case MIKO: {
                stringArray = yI.pet();
                break;
            }
            case NILE: {
                stringArray = yX.pet();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.petByFavor(this.favor.tier());
                break;
            }
            case BALLORA: {
                stringArray = xM.pet();
                break;
            }
            case FFREDDY: {
                stringArray = yr.pet();
                break;
            }
            case FFOXY: {
                stringArray = yn.pet();
                break;
            }
            case LOLBIT: {
                stringArray = yD.pet();
                break;
            }
            case ANKHA: {
                stringArray = xC.pet();
                break;
            }
            case VILMA: {
                stringArray = zR.pet();
                break;
            }
            case ELIZA: {
                stringArray = yd.pet();
                break;
            }
            case ENNI: {
                stringArray = yi.pet();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.pet();
                break;
            }
            case RORRE: {
                stringArray = zk.pet();
                break;
            }
            case TSIRA: {
                stringArray = zO.pet();
                break;
            }
            case ARI: {
                stringArray = xE.pet();
                break;
            }
            case SIERA: {
                stringArray = zp.pet();
                break;
            }
            case MAKIMA: {
                stringArray = yG.pet();
                break;
            }
            case FEMMI: {
                stringArray = yk.pet();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.pet(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.pet();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.pet();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.pet();
                break;
            }
            case RUBIE: {
                stringArray = zm.pet();
                break;
            }
            case GOLDIE: {
                stringArray = yB.pet();
            }
        }
        return stringArray;
    }

    @Override
    public String[] chatterPool(String string) {
        String[] stringArray;
        block0 : switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                switch (string) {
                    case "miss": {
                        String[] stringArray2 = new String[4];
                        stringArray2[0] = "bonfie.companion_girl_entity.4";
                        stringArray2[1] = "bonfie.companion_girl_entity.5";
                        stringArray2[2] = "bonfie.companion_girl_entity.6";
                        stringArray = stringArray2;
                        stringArray2[3] = "bonfie.companion_girl_entity.7";
                        break block0;
                    }
                    case "return": {
                        String[] stringArray3 = new String[3];
                        stringArray3[0] = "bonfie.companion_girl_entity.8";
                        stringArray3[1] = "bonfie.companion_girl_entity.9";
                        stringArray = stringArray3;
                        stringArray3[2] = "bonfie.companion_girl_entity.10";
                        break block0;
                    }
                    case "idle": {
                        String[] stringArray4 = new String[3];
                        stringArray4[0] = "bonfie.companion_girl_entity.11";
                        stringArray4[1] = "bonfie.companion_girl_entity.12";
                        stringArray = stringArray4;
                        stringArray4[2] = "bonfie.companion_girl_entity.13";
                        break block0;
                    }
                    case "rain": {
                        String[] stringArray5 = new String[3];
                        stringArray5[0] = "bonfie.companion_girl_entity.14";
                        stringArray5[1] = "bonfie.companion_girl_entity.15";
                        stringArray = stringArray5;
                        stringArray5[2] = "bonfie.companion_girl_entity.16";
                        break block0;
                    }
                    case "thunder": {
                        String[] stringArray6 = new String[2];
                        stringArray6[0] = "bonfie.companion_girl_entity.17";
                        stringArray = stringArray6;
                        stringArray6[1] = "bonfie.companion_girl_entity.18";
                        break block0;
                    }
                    case "night": {
                        String[] stringArray7 = new String[3];
                        stringArray7[0] = "bonfie.companion_girl_entity.19";
                        stringArray7[1] = "bonfie.companion_girl_entity.20";
                        stringArray = stringArray7;
                        stringArray7[2] = "bonfie.companion_girl_entity.21";
                        break block0;
                    }
                    case "morning": {
                        String[] stringArray8 = new String[2];
                        stringArray8[0] = "bonfie.companion_girl_entity.22";
                        stringArray = stringArray8;
                        stringArray8[1] = "bonfie.companion_girl_entity.23";
                        break block0;
                    }
                    case "low_mood": {
                        String[] stringArray9 = new String[2];
                        stringArray9[0] = "bonfie.companion_girl_entity.24";
                        stringArray = stringArray9;
                        stringArray9[1] = "bonfie.companion_girl_entity.25";
                        break block0;
                    }
                    case "happy": {
                        String[] stringArray10 = new String[2];
                        stringArray10[0] = "bonfie.companion_girl_entity.26";
                        stringArray = stringArray10;
                        stringArray10[1] = "bonfie.companion_girl_entity.27";
                        break block0;
                    }
                    case "guard": {
                        String[] stringArray11 = new String[2];
                        stringArray11[0] = "bonfie.companion_girl_entity.28";
                        stringArray = stringArray11;
                        stringArray11[1] = "bonfie.companion_girl_entity.29";
                        break block0;
                    }
                    case "caretaker": {
                        String[] stringArray12 = new String[2];
                        stringArray12[0] = "bonfie.companion_girl_entity.30";
                        stringArray = stringArray12;
                        stringArray12[1] = "bonfie.companion_girl_entity.31";
                        break block0;
                    }
                    case "wander": {
                        String[] stringArray13 = new String[2];
                        stringArray13[0] = "bonfie.companion_girl_entity.32";
                        stringArray = stringArray13;
                        stringArray13[1] = "bonfie.companion_girl_entity.33";
                        break block0;
                    }
                    case "gather": {
                        String[] stringArray14 = new String[2];
                        stringArray14[0] = "bonfie.companion_girl_entity.34";
                        stringArray = stringArray14;
                        stringArray14[1] = "bonfie.companion_girl_entity.35";
                        break block0;
                    }
                    case "follow": {
                        String[] stringArray15 = new String[32];
                        stringArray15[0] = "bonfie.companion_girl_entity.36";
                        stringArray15[1] = "bonfie.companion_girl_entity.37";
                        stringArray15[2] = "bonfie.follow.chiku.1";
                        stringArray15[3] = "bonfie.follow.chiku.2";
                        stringArray15[4] = "bonfie.follow.chiku.3";
                        stringArray15[5] = "bonfie.follow.chiku.4";
                        stringArray15[6] = "bonfie.follow.chiku.5";
                        stringArray15[7] = "bonfie.follow.chiku.6";
                        stringArray15[8] = "bonfie.follow.chiku.7";
                        stringArray15[9] = "bonfie.follow.chiku.8";
                        stringArray15[10] = "bonfie.follow.chiku.9";
                        stringArray15[11] = "bonfie.follow.chiku.10";
                        stringArray15[12] = "bonfie.follow.chiku.11";
                        stringArray15[13] = "bonfie.follow.chiku.12";
                        stringArray15[14] = "bonfie.follow.chiku.13";
                        stringArray15[15] = "bonfie.follow.chiku.14";
                        stringArray15[16] = "bonfie.follow.chiku.15";
                        stringArray15[17] = "bonfie.follow.chiku.16";
                        stringArray15[18] = "bonfie.follow.chiku.17";
                        stringArray15[19] = "bonfie.follow.chiku.18";
                        stringArray15[20] = "bonfie.follow.chiku.19";
                        stringArray15[21] = "bonfie.follow.chiku.20";
                        stringArray15[22] = "bonfie.follow.chiku.21";
                        stringArray15[23] = "bonfie.follow.chiku.22";
                        stringArray15[24] = "bonfie.follow.chiku.23";
                        stringArray15[25] = "bonfie.follow.chiku.24";
                        stringArray15[26] = "bonfie.follow.chiku.25";
                        stringArray15[27] = "bonfie.follow.chiku.26";
                        stringArray15[28] = "bonfie.follow.chiku.27";
                        stringArray15[29] = "bonfie.follow.chiku.28";
                        stringArray15[30] = "bonfie.follow.chiku.29";
                        stringArray = stringArray15;
                        stringArray15[31] = "bonfie.follow.chiku.30";
                        break block0;
                    }
                    case "heal_concern": {
                        String[] stringArray16 = new String[2];
                        stringArray16[0] = "bonfie.companion_girl_entity.38";
                        stringArray = stringArray16;
                        stringArray16[1] = "bonfie.companion_girl_entity.39";
                        break block0;
                    }
                    case "mob": {
                        String[] stringArray17 = new String[2];
                        stringArray17[0] = "bonfie.companion_girl_entity.40";
                        stringArray = stringArray17;
                        stringArray17[1] = "bonfie.companion_girl_entity.41";
                        break block0;
                    }
                }
                stringArray = null;
                break;
            }
            case FEXA: {
                switch (string) {
                    case "miss": {
                        String[] stringArray18 = new String[4];
                        stringArray18[0] = "bonfie.companion_girl_entity.42";
                        stringArray18[1] = "bonfie.companion_girl_entity.43";
                        stringArray18[2] = "bonfie.companion_girl_entity.44";
                        stringArray = stringArray18;
                        stringArray18[3] = "bonfie.companion_girl_entity.45";
                        break block0;
                    }
                    case "return": {
                        String[] stringArray19 = new String[3];
                        stringArray19[0] = "bonfie.companion_girl_entity.46";
                        stringArray19[1] = "bonfie.companion_girl_entity.47";
                        stringArray = stringArray19;
                        stringArray19[2] = "bonfie.companion_girl_entity.48";
                        break block0;
                    }
                    case "idle": {
                        String[] stringArray20 = new String[3];
                        stringArray20[0] = "bonfie.companion_girl_entity.49";
                        stringArray20[1] = "bonfie.companion_girl_entity.50";
                        stringArray = stringArray20;
                        stringArray20[2] = "bonfie.companion_girl_entity.51";
                        break block0;
                    }
                    case "rain": {
                        String[] stringArray21 = new String[3];
                        stringArray21[0] = "bonfie.companion_girl_entity.52";
                        stringArray21[1] = "bonfie.companion_girl_entity.53";
                        stringArray = stringArray21;
                        stringArray21[2] = "bonfie.companion_girl_entity.54";
                        break block0;
                    }
                    case "thunder": {
                        String[] stringArray22 = new String[2];
                        stringArray22[0] = "bonfie.companion_girl_entity.55";
                        stringArray = stringArray22;
                        stringArray22[1] = "bonfie.companion_girl_entity.56";
                        break block0;
                    }
                    case "night": {
                        String[] stringArray23 = new String[3];
                        stringArray23[0] = "bonfie.companion_girl_entity.57";
                        stringArray23[1] = "bonfie.companion_girl_entity.58";
                        stringArray = stringArray23;
                        stringArray23[2] = "bonfie.companion_girl_entity.59";
                        break block0;
                    }
                    case "morning": {
                        String[] stringArray24 = new String[2];
                        stringArray24[0] = "bonfie.companion_girl_entity.60";
                        stringArray = stringArray24;
                        stringArray24[1] = "bonfie.companion_girl_entity.61";
                        break block0;
                    }
                    case "low_mood": {
                        String[] stringArray25 = new String[2];
                        stringArray25[0] = "bonfie.companion_girl_entity.62";
                        stringArray = stringArray25;
                        stringArray25[1] = "bonfie.companion_girl_entity.63";
                        break block0;
                    }
                    case "happy": {
                        String[] stringArray26 = new String[2];
                        stringArray26[0] = "bonfie.companion_girl_entity.64";
                        stringArray = stringArray26;
                        stringArray26[1] = "bonfie.companion_girl_entity.65";
                        break block0;
                    }
                    case "guard": {
                        String[] stringArray27 = new String[2];
                        stringArray27[0] = "bonfie.companion_girl_entity.66";
                        stringArray = stringArray27;
                        stringArray27[1] = "bonfie.companion_girl_entity.67";
                        break block0;
                    }
                    case "caretaker": {
                        String[] stringArray28 = new String[2];
                        stringArray28[0] = "bonfie.companion_girl_entity.68";
                        stringArray = stringArray28;
                        stringArray28[1] = "bonfie.companion_girl_entity.69";
                        break block0;
                    }
                    case "wander": {
                        String[] stringArray29 = new String[2];
                        stringArray29[0] = "bonfie.companion_girl_entity.70";
                        stringArray = stringArray29;
                        stringArray29[1] = "bonfie.companion_girl_entity.71";
                        break block0;
                    }
                    case "gather": {
                        String[] stringArray30 = new String[2];
                        stringArray30[0] = "bonfie.companion_girl_entity.72";
                        stringArray = stringArray30;
                        stringArray30[1] = "bonfie.companion_girl_entity.73";
                        break block0;
                    }
                    case "follow": {
                        String[] stringArray31 = new String[32];
                        stringArray31[0] = "bonfie.companion_girl_entity.74";
                        stringArray31[1] = "bonfie.companion_girl_entity.75";
                        stringArray31[2] = "bonfie.follow.fexa.1";
                        stringArray31[3] = "bonfie.follow.fexa.2";
                        stringArray31[4] = "bonfie.follow.fexa.3";
                        stringArray31[5] = "bonfie.follow.fexa.4";
                        stringArray31[6] = "bonfie.follow.fexa.5";
                        stringArray31[7] = "bonfie.follow.fexa.6";
                        stringArray31[8] = "bonfie.follow.fexa.7";
                        stringArray31[9] = "bonfie.follow.fexa.8";
                        stringArray31[10] = "bonfie.follow.fexa.9";
                        stringArray31[11] = "bonfie.follow.fexa.10";
                        stringArray31[12] = "bonfie.follow.fexa.11";
                        stringArray31[13] = "bonfie.follow.fexa.12";
                        stringArray31[14] = "bonfie.follow.fexa.13";
                        stringArray31[15] = "bonfie.follow.fexa.14";
                        stringArray31[16] = "bonfie.follow.fexa.15";
                        stringArray31[17] = "bonfie.follow.fexa.16";
                        stringArray31[18] = "bonfie.follow.fexa.17";
                        stringArray31[19] = "bonfie.follow.fexa.18";
                        stringArray31[20] = "bonfie.follow.fexa.19";
                        stringArray31[21] = "bonfie.follow.fexa.20";
                        stringArray31[22] = "bonfie.follow.fexa.21";
                        stringArray31[23] = "bonfie.follow.fexa.22";
                        stringArray31[24] = "bonfie.follow.fexa.23";
                        stringArray31[25] = "bonfie.follow.fexa.24";
                        stringArray31[26] = "bonfie.follow.fexa.25";
                        stringArray31[27] = "bonfie.follow.fexa.26";
                        stringArray31[28] = "bonfie.follow.fexa.27";
                        stringArray31[29] = "bonfie.follow.fexa.28";
                        stringArray31[30] = "bonfie.follow.fexa.29";
                        stringArray = stringArray31;
                        stringArray31[31] = "bonfie.follow.fexa.30";
                        break block0;
                    }
                    case "heal_concern": {
                        String[] stringArray32 = new String[2];
                        stringArray32[0] = "bonfie.companion_girl_entity.76";
                        stringArray = stringArray32;
                        stringArray32[1] = "bonfie.companion_girl_entity.77";
                        break block0;
                    }
                    case "mob": {
                        String[] stringArray33 = new String[2];
                        stringArray33[0] = "bonfie.companion_girl_entity.78";
                        stringArray = stringArray33;
                        stringArray33[1] = "bonfie.companion_girl_entity.79";
                        break block0;
                    }
                }
                stringArray = null;
                break;
            }
            case FRENNI: {
                switch (string) {
                    case "miss": {
                        String[] stringArray34 = new String[4];
                        stringArray34[0] = "bonfie.companion_girl_entity.80";
                        stringArray34[1] = "bonfie.companion_girl_entity.81";
                        stringArray34[2] = "bonfie.companion_girl_entity.82";
                        stringArray = stringArray34;
                        stringArray34[3] = "bonfie.companion_girl_entity.83";
                        break block0;
                    }
                    case "return": {
                        String[] stringArray35 = new String[3];
                        stringArray35[0] = "bonfie.companion_girl_entity.84";
                        stringArray35[1] = "bonfie.companion_girl_entity.85";
                        stringArray = stringArray35;
                        stringArray35[2] = "bonfie.companion_girl_entity.86";
                        break block0;
                    }
                    case "idle": {
                        String[] stringArray36 = new String[3];
                        stringArray36[0] = "bonfie.companion_girl_entity.87";
                        stringArray36[1] = "bonfie.companion_girl_entity.88";
                        stringArray = stringArray36;
                        stringArray36[2] = "bonfie.companion_girl_entity.89";
                        break block0;
                    }
                    case "rain": {
                        String[] stringArray37 = new String[3];
                        stringArray37[0] = "bonfie.companion_girl_entity.90";
                        stringArray37[1] = "bonfie.companion_girl_entity.91";
                        stringArray = stringArray37;
                        stringArray37[2] = "bonfie.companion_girl_entity.92";
                        break block0;
                    }
                    case "thunder": {
                        String[] stringArray38 = new String[2];
                        stringArray38[0] = "bonfie.companion_girl_entity.93";
                        stringArray = stringArray38;
                        stringArray38[1] = "bonfie.companion_girl_entity.94";
                        break block0;
                    }
                    case "night": {
                        String[] stringArray39 = new String[3];
                        stringArray39[0] = "bonfie.companion_girl_entity.95";
                        stringArray39[1] = "bonfie.companion_girl_entity.96";
                        stringArray = stringArray39;
                        stringArray39[2] = "bonfie.companion_girl_entity.97";
                        break block0;
                    }
                    case "morning": {
                        String[] stringArray40 = new String[2];
                        stringArray40[0] = "bonfie.companion_girl_entity.98";
                        stringArray = stringArray40;
                        stringArray40[1] = "bonfie.companion_girl_entity.99";
                        break block0;
                    }
                    case "low_mood": {
                        String[] stringArray41 = new String[2];
                        stringArray41[0] = "bonfie.companion_girl_entity.100";
                        stringArray = stringArray41;
                        stringArray41[1] = "bonfie.companion_girl_entity.101";
                        break block0;
                    }
                    case "happy": {
                        String[] stringArray42 = new String[2];
                        stringArray42[0] = "bonfie.companion_girl_entity.102";
                        stringArray = stringArray42;
                        stringArray42[1] = "bonfie.companion_girl_entity.103";
                        break block0;
                    }
                    case "guard": {
                        String[] stringArray43 = new String[2];
                        stringArray43[0] = "bonfie.companion_girl_entity.104";
                        stringArray = stringArray43;
                        stringArray43[1] = "bonfie.companion_girl_entity.105";
                        break block0;
                    }
                    case "caretaker": {
                        String[] stringArray44 = new String[2];
                        stringArray44[0] = "bonfie.companion_girl_entity.106";
                        stringArray = stringArray44;
                        stringArray44[1] = "bonfie.companion_girl_entity.107";
                        break block0;
                    }
                    case "wander": {
                        String[] stringArray45 = new String[2];
                        stringArray45[0] = "bonfie.companion_girl_entity.108";
                        stringArray = stringArray45;
                        stringArray45[1] = "bonfie.companion_girl_entity.109";
                        break block0;
                    }
                    case "gather": {
                        String[] stringArray46 = new String[2];
                        stringArray46[0] = "bonfie.companion_girl_entity.110";
                        stringArray = stringArray46;
                        stringArray46[1] = "bonfie.companion_girl_entity.111";
                        break block0;
                    }
                    case "follow": {
                        String[] stringArray47 = new String[32];
                        stringArray47[0] = "bonfie.companion_girl_entity.112";
                        stringArray47[1] = "bonfie.companion_girl_entity.113";
                        stringArray47[2] = "bonfie.follow.frenni.1";
                        stringArray47[3] = "bonfie.follow.frenni.2";
                        stringArray47[4] = "bonfie.follow.frenni.3";
                        stringArray47[5] = "bonfie.follow.frenni.4";
                        stringArray47[6] = "bonfie.follow.frenni.5";
                        stringArray47[7] = "bonfie.follow.frenni.6";
                        stringArray47[8] = "bonfie.follow.frenni.7";
                        stringArray47[9] = "bonfie.follow.frenni.8";
                        stringArray47[10] = "bonfie.follow.frenni.9";
                        stringArray47[11] = "bonfie.follow.frenni.10";
                        stringArray47[12] = "bonfie.follow.frenni.11";
                        stringArray47[13] = "bonfie.follow.frenni.12";
                        stringArray47[14] = "bonfie.follow.frenni.13";
                        stringArray47[15] = "bonfie.follow.frenni.14";
                        stringArray47[16] = "bonfie.follow.frenni.15";
                        stringArray47[17] = "bonfie.follow.frenni.16";
                        stringArray47[18] = "bonfie.follow.frenni.17";
                        stringArray47[19] = "bonfie.follow.frenni.18";
                        stringArray47[20] = "bonfie.follow.frenni.19";
                        stringArray47[21] = "bonfie.follow.frenni.20";
                        stringArray47[22] = "bonfie.follow.frenni.21";
                        stringArray47[23] = "bonfie.follow.frenni.22";
                        stringArray47[24] = "bonfie.follow.frenni.23";
                        stringArray47[25] = "bonfie.follow.frenni.24";
                        stringArray47[26] = "bonfie.follow.frenni.25";
                        stringArray47[27] = "bonfie.follow.frenni.26";
                        stringArray47[28] = "bonfie.follow.frenni.27";
                        stringArray47[29] = "bonfie.follow.frenni.28";
                        stringArray47[30] = "bonfie.follow.frenni.29";
                        stringArray = stringArray47;
                        stringArray47[31] = "bonfie.follow.frenni.30";
                        break block0;
                    }
                    case "heal_concern": {
                        String[] stringArray48 = new String[2];
                        stringArray48[0] = "bonfie.companion_girl_entity.114";
                        stringArray = stringArray48;
                        stringArray48[1] = "bonfie.companion_girl_entity.115";
                        break block0;
                    }
                    case "mob": {
                        String[] stringArray49 = new String[2];
                        stringArray49[0] = "bonfie.companion_girl_entity.116";
                        stringArray = stringArray49;
                        stringArray49[1] = "bonfie.companion_girl_entity.117";
                        break block0;
                    }
                }
                stringArray = null;
                break;
            }
            case MARIE: {
                switch (string) {
                    case "miss": {
                        String[] stringArray50 = new String[4];
                        stringArray50[0] = "bonfie.companion_girl_entity.385";
                        stringArray50[1] = "bonfie.companion_girl_entity.386";
                        stringArray50[2] = "bonfie.companion_girl_entity.387";
                        stringArray = stringArray50;
                        stringArray50[3] = "bonfie.companion_girl_entity.388";
                        break block0;
                    }
                    case "return": {
                        String[] stringArray51 = new String[3];
                        stringArray51[0] = "bonfie.companion_girl_entity.389";
                        stringArray51[1] = "bonfie.companion_girl_entity.390";
                        stringArray = stringArray51;
                        stringArray51[2] = "bonfie.companion_girl_entity.391";
                        break block0;
                    }
                    case "idle": {
                        String[] stringArray52 = new String[3];
                        stringArray52[0] = "bonfie.companion_girl_entity.392";
                        stringArray52[1] = "bonfie.companion_girl_entity.393";
                        stringArray = stringArray52;
                        stringArray52[2] = "bonfie.companion_girl_entity.394";
                        break block0;
                    }
                    case "rain": {
                        String[] stringArray53 = new String[3];
                        stringArray53[0] = "bonfie.companion_girl_entity.395";
                        stringArray53[1] = "bonfie.companion_girl_entity.396";
                        stringArray = stringArray53;
                        stringArray53[2] = "bonfie.companion_girl_entity.397";
                        break block0;
                    }
                    case "thunder": {
                        String[] stringArray54 = new String[2];
                        stringArray54[0] = "bonfie.companion_girl_entity.398";
                        stringArray = stringArray54;
                        stringArray54[1] = "bonfie.companion_girl_entity.399";
                        break block0;
                    }
                    case "night": {
                        String[] stringArray55 = new String[3];
                        stringArray55[0] = "bonfie.companion_girl_entity.400";
                        stringArray55[1] = "bonfie.companion_girl_entity.401";
                        stringArray = stringArray55;
                        stringArray55[2] = "bonfie.companion_girl_entity.402";
                        break block0;
                    }
                    case "morning": {
                        String[] stringArray56 = new String[2];
                        stringArray56[0] = "bonfie.companion_girl_entity.403";
                        stringArray = stringArray56;
                        stringArray56[1] = "bonfie.companion_girl_entity.404";
                        break block0;
                    }
                    case "low_mood": {
                        String[] stringArray57 = new String[2];
                        stringArray57[0] = "bonfie.companion_girl_entity.405";
                        stringArray = stringArray57;
                        stringArray57[1] = "bonfie.companion_girl_entity.406";
                        break block0;
                    }
                    case "happy": {
                        String[] stringArray58 = new String[2];
                        stringArray58[0] = "bonfie.companion_girl_entity.407";
                        stringArray = stringArray58;
                        stringArray58[1] = "bonfie.companion_girl_entity.408";
                        break block0;
                    }
                    case "guard": {
                        String[] stringArray59 = new String[2];
                        stringArray59[0] = "bonfie.companion_girl_entity.409";
                        stringArray = stringArray59;
                        stringArray59[1] = "bonfie.companion_girl_entity.410";
                        break block0;
                    }
                    case "caretaker": {
                        String[] stringArray60 = new String[2];
                        stringArray60[0] = "bonfie.companion_girl_entity.411";
                        stringArray = stringArray60;
                        stringArray60[1] = "bonfie.companion_girl_entity.412";
                        break block0;
                    }
                    case "wander": {
                        String[] stringArray61 = new String[2];
                        stringArray61[0] = "bonfie.companion_girl_entity.413";
                        stringArray = stringArray61;
                        stringArray61[1] = "bonfie.companion_girl_entity.414";
                        break block0;
                    }
                    case "gather": {
                        String[] stringArray62 = new String[2];
                        stringArray62[0] = "bonfie.companion_girl_entity.415";
                        stringArray = stringArray62;
                        stringArray62[1] = "bonfie.companion_girl_entity.416";
                        break block0;
                    }
                    case "follow": {
                        String[] stringArray63 = new String[32];
                        stringArray63[0] = "bonfie.companion_girl_entity.417";
                        stringArray63[1] = "bonfie.companion_girl_entity.418";
                        stringArray63[2] = "bonfie.follow.marie.1";
                        stringArray63[3] = "bonfie.follow.marie.2";
                        stringArray63[4] = "bonfie.follow.marie.3";
                        stringArray63[5] = "bonfie.follow.marie.4";
                        stringArray63[6] = "bonfie.follow.marie.5";
                        stringArray63[7] = "bonfie.follow.marie.6";
                        stringArray63[8] = "bonfie.follow.marie.7";
                        stringArray63[9] = "bonfie.follow.marie.8";
                        stringArray63[10] = "bonfie.follow.marie.9";
                        stringArray63[11] = "bonfie.follow.marie.10";
                        stringArray63[12] = "bonfie.follow.marie.11";
                        stringArray63[13] = "bonfie.follow.marie.12";
                        stringArray63[14] = "bonfie.follow.marie.13";
                        stringArray63[15] = "bonfie.follow.marie.14";
                        stringArray63[16] = "bonfie.follow.marie.15";
                        stringArray63[17] = "bonfie.follow.marie.16";
                        stringArray63[18] = "bonfie.follow.marie.17";
                        stringArray63[19] = "bonfie.follow.marie.18";
                        stringArray63[20] = "bonfie.follow.marie.19";
                        stringArray63[21] = "bonfie.follow.marie.20";
                        stringArray63[22] = "bonfie.follow.marie.21";
                        stringArray63[23] = "bonfie.follow.marie.22";
                        stringArray63[24] = "bonfie.follow.marie.23";
                        stringArray63[25] = "bonfie.follow.marie.24";
                        stringArray63[26] = "bonfie.follow.marie.25";
                        stringArray63[27] = "bonfie.follow.marie.26";
                        stringArray63[28] = "bonfie.follow.marie.27";
                        stringArray63[29] = "bonfie.follow.marie.28";
                        stringArray63[30] = "bonfie.follow.marie.29";
                        stringArray = stringArray63;
                        stringArray63[31] = "bonfie.follow.marie.30";
                        break block0;
                    }
                    case "heal_concern": {
                        String[] stringArray64 = new String[2];
                        stringArray64[0] = "bonfie.companion_girl_entity.419";
                        stringArray = stringArray64;
                        stringArray64[1] = "bonfie.companion_girl_entity.420";
                        break block0;
                    }
                    case "mob": {
                        String[] stringArray65 = new String[2];
                        stringArray65[0] = "bonfie.companion_girl_entity.421";
                        stringArray = stringArray65;
                        stringArray65[1] = "bonfie.companion_girl_entity.422";
                        break block0;
                    }
                }
                stringArray = null;
                break;
            }
            case ELORA: {
                stringArray = yf.chatter(string);
                break;
            }
            case LUCIA: {
                stringArray = yE.chatter(string);
                break;
            }
            case MALO: {
                stringArray = yH.chatter(string);
                break;
            }
            case RENAMON: {
                stringArray = zh.chatter(string);
                break;
            }
            case ROXY: {
                stringArray = zl.chatter(string);
                break;
            }
            case MIKO: {
                stringArray = yI.chatter(string);
                break;
            }
            case NILE: {
                stringArray = yX.chatter(string);
                break;
            }
            case CELESTIA: {
                if ("idle".equals(string)) {
                    stringArray = xQ.idleByFavor(this.favor.tier());
                    break;
                }
                stringArray = xQ.chatter(string);
                break;
            }
            case BALLORA: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(xM.chatter(string), xM.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = xM.chatter(string);
                break;
            }
            case FFREDDY: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yr.chatter(string), yr.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yr.chatter(string);
                break;
            }
            case FFOXY: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yn.chatter(string), yn.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yn.chatter(string);
                break;
            }
            case LOLBIT: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yD.chatter(string), yD.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yD.chatter(string);
                break;
            }
            case ANKHA: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(xC.chatter(string), xC.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = xC.chatter(string);
                break;
            }
            case VILMA: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(zR.chatter(string), zR.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = zR.chatter(string);
                break;
            }
            case ELIZA: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yd.chatter(string), yd.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yd.chatter(string);
                break;
            }
            case ENNI: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yi.chatter(string), yi.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yi.chatter(string);
                break;
            }
            case FLUTTERSHY: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(yt.chatter(string), yt.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = yt.chatter(string);
                break;
            }
            case RORRE: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(zk.chatter(string), zk.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = zk.chatter(string);
                break;
            }
            case ARI: {
                stringArray = xE.chatter(string);
                break;
            }
            case SIERA: {
                stringArray = zp.chatter(string);
                break;
            }
            case MAKIMA: {
                stringArray = yG.chatter(string);
                break;
            }
            case FEMMI: {
                stringArray = yk.chatter(string);
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.chatter(this.variant.getId(), string);
                break;
            }
            case TSIRA: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(zO.chatter(string), zO.idleByTier(this.sisterScale.tier()));
                    break;
                }
                stringArray = zO.chatter(string);
                break;
            }
            case TANGLE: {
                if ("idle".equals(string)) {
                    stringArray = xY.concat(zM.chatter(string), xY.concat(zM.buttonIdle(), zM.mannerFidget()));
                    break;
                }
                stringArray = zM.chatter(string);
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.chatter(string);
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.chatter(string);
                break;
            }
            case RUBIE: {
                stringArray = zm.chatter(string);
                break;
            }
            case GOLDIE: {
                stringArray = yB.chatter(string);
            }
        }
        return stringArray;
    }

    public void rememberBirthHouse() {
        if (this.birthHouse == null && this.variant == CompanionVariant.RUBIE) {
            this.birthHouse = this.method_24515();
        }
    }

    @Override
    protected String dismantleChatLine() {
        return this.variant == CompanionVariant.VILMA ? zR.disassemble() : null;
    }

    @Override
    public double shoulderDrop() {
        return switch (this.variant) {
            case RUBIE -> 0.447;            case SIERA -> -0.196;            case FEMMI -> -0.187425;            case MAKIMA -> 0.04687512;            default -> 0.0;
        };
    }

    @Override
    public boolean hasEndlessCharge() {
        return this.variant != null && this.variant.hasEndlessCharge();
    }

    @Override
    public boolean hasBrowBones() {
        return this.variant == CompanionVariant.FRENNI || this.variant == CompanionVariant.ARI || this.variant == CompanionVariant.MAKIMA || this.variant == CompanionVariant.FEMMI || this.variant.isMobGirl();
    }

    @Override
    public String wakeHugLine() {
        return "bonfie.sleep.wakehug." + ((String)this.variant.name().toLowerCase(Locale.ROOT)) + "." + ((int)(1 + this.method_6051().method_43048(3)));
    }

    public void setNyxFlightState(int n) {
        if (this.method_37908().field_9236) {
            return;
        }
        byte by = (byte)Math.max(0, Math.min(10, n));
        if (FD.animationPhase(by) != FD.animationPhase(this.nyxFlightState())) {
            class_243 class_2432 = FD.cameraOffset(this, this.method_37908().method_8510());
            this.field_6011.method_12778(NYX_CAMERA_FROM, new Vector3f((float)class_2432.field_1352, (float)class_2432.field_1351, (float)class_2432.field_1350));
            class_243 class_2433 = FD.mouthOffset(this, this.method_37908().method_8510());
            this.field_6011.method_12778(NYX_MOUTH_FROM, new Vector3f((float)class_2433.field_1352, (float)class_2433.field_1351, (float)class_2433.field_1350));
            this.field_6011.method_12778(NYX_FLIGHT_STARTED, this.method_37908().method_8510());
        }
        this.field_6011.method_12778(NYX_FLIGHT_STATE, by);
    }

    @Override
    public String[] rideFireLinePool() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> RIDE_FIRE_CHIKU;            case FEXA -> RIDE_FIRE_FEXA;            case FRENNI -> RIDE_FIRE_FRENNI;            case MARIE -> RIDE_FIRE_MARIE;            case ELORA -> yf.rideFire();            case LUCIA -> yE.rideFire();            case MALO -> yH.rideFire();            case RENAMON -> zh.rideFire();            case ROXY -> zl.rideFire();            case MIKO -> yI.rideFire();            case NILE -> yX.rideFire();            case CELESTIA -> xQ.rideFire();            case BALLORA -> xM.rideFire();            case FFREDDY -> yr.rideFire();            case FFOXY -> yn.rideFire();            case LOLBIT -> yD.rideFire();            case ANKHA -> xC.rideFire();            case VILMA -> zR.rideFire();            case ELIZA -> yd.rideFire();            case ENNI -> yi.rideFire();            case FLUTTERSHY -> yt.rideFire();            case RORRE -> zk.rideFire();            case TSIRA -> zO.rideFire();            case ARI -> xE.rideFire();            case SIERA -> zp.rideFire();            case MAKIMA -> yG.rideFire();            case FEMMI -> yk.rideFire();            case NYX, SKELLIGA, KABOOM -> yS.rideFire(this.variant.getId());            case TANGLE -> zM.rideFire();            case SAMMY -> xW.SAMMY.rideFire();            case POPPI -> xW.POPPI.rideFire();            case RUBIE -> zm.rideFire();            case GOLDIE -> yB.rideFire();        };
    }

    @Override
    protected void method_5865(class_1297 class_12972, class_1297.class_4738 class_47382) {
        if (this.variant == CompanionVariant.NYX && !this.isCarryingInArms() && this.method_5626(class_12972)) {
            FD.placePassenger(this, class_12972, class_47382);
        } else {
            super.method_5865(class_12972, class_47382);
        }
    }

    public boolean hasSmoker() {
        return this.hasSmoker;
    }

    @Override
    public void method_5749(class_2487 class_24872) {
        int[] nArray;
        super.method_5749(class_24872);
        if (this.variant.isMobGirl()) {
            this.mobGirlsState.read(class_24872);
        }
        if (this.variant == CompanionVariant.NYX) {
            this.nyxFlight.read(class_24872);
        }
        xI.syncSieraHealth(this);
        if (this.variant == CompanionVariant.ARI || this.variant == CompanionVariant.SIERA) {
            this.ariSieraState.read(class_24872);
        }
        this.setFaceHeldOpen(class_24872.method_10577("BonfieFaceOpen") && zs.has(this));
        String string = class_24872.method_10558("BonfieFacePin");
        this.setPinnedFaceAct(zs.has(this) && zt.lengthTicks(this.girlAssetId(), string) > 0 ? string : "");
        if (this.variant == CompanionVariant.CELESTIA) {
            this.favor.read(class_24872);
        }
        if (this.variant.hasSisterKit()) {
            this.sisterScale.read(class_24872);
        }
        this.birthHouse = (nArray = class_24872.method_10561("GirlBirthHouse")).length == 3 ? new class_2338(nArray[0], nArray[1], nArray[2]) : null;
        this.hasEnderChest = class_24872.method_10577("GirlEnderChest");
        this.hasEnchantTable = class_24872.method_10577("GirlEnchantTable");
        this.hasSmoker = class_24872.method_10577("GirlSmoker");
        this.silkTouch = class_24872.method_10577("GirlSilkTouch");
        this.hasDiamondChest = class_24872.method_10577("GirlDiamondChest");
        this.hasNetheriteChest = class_24872.method_10577("GirlNetheriteChest");
        this.hasDiamondSword = class_24872.method_10577("GirlDiamondSword");
        this.hasNetheriteSword = class_24872.method_10577("GirlNetheriteSword");
        this.hasBrewingStand = class_24872.method_10577("GirlBrewingStand");
        this.hasBell = class_24872.method_10577("GirlBell");
        this.hasGrindstone = class_24872.method_10577("GirlGrindstone");
        this.poppiRemote.clear();
        this.poppiRemote.addAll((Collection)class_24872.method_10554("PoppiRemote", 10));
        this.applyFexaGiftBonuses();
    }

    @Override
    public String taskRefuseLine() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[3];
                stringArray2[0] = "bonfie.companion_girl_entity.369";
                stringArray2[1] = "bonfie.companion_girl_entity.370";
                stringArray = stringArray2;
                stringArray2[2] = "bonfie.companion_girl_entity.371";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[3];
                stringArray3[0] = "bonfie.companion_girl_entity.372";
                stringArray3[1] = "bonfie.companion_girl_entity.373";
                stringArray = stringArray3;
                stringArray3[2] = "bonfie.companion_girl_entity.374";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[3];
                stringArray4[0] = "bonfie.companion_girl_entity.375";
                stringArray4[1] = "bonfie.companion_girl_entity.376";
                stringArray = stringArray4;
                stringArray4[2] = "bonfie.companion_girl_entity.377";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[3];
                stringArray5[0] = "bonfie.companion_girl_entity.503";
                stringArray5[1] = "bonfie.companion_girl_entity.504";
                stringArray = stringArray5;
                stringArray5[2] = "bonfie.companion_girl_entity.505";
                break;
            }
            case ELORA: {
                stringArray = yf.taskRefuse();
                break;
            }
            case LUCIA: {
                stringArray = yE.taskRefuse();
                break;
            }
            case MALO: {
                stringArray = yH.taskRefuse();
                break;
            }
            case RENAMON: {
                stringArray = zh.taskRefuse();
                break;
            }
            case ROXY: {
                stringArray = zl.taskRefuse();
                break;
            }
            case MIKO: {
                stringArray = yI.taskRefuse();
                break;
            }
            case NILE: {
                stringArray = yX.taskRefuse();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.taskRefuse();
                break;
            }
            case BALLORA: {
                stringArray = xM.taskRefuse();
                break;
            }
            case FFREDDY: {
                stringArray = yr.taskRefuse();
                break;
            }
            case FFOXY: {
                stringArray = yn.taskRefuse();
                break;
            }
            case LOLBIT: {
                stringArray = yD.taskRefuse();
                break;
            }
            case ANKHA: {
                stringArray = xC.taskRefuse();
                break;
            }
            case VILMA: {
                stringArray = zR.taskRefuse();
                break;
            }
            case ELIZA: {
                stringArray = yd.taskRefuse();
                break;
            }
            case ENNI: {
                stringArray = yi.taskRefuse();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.taskRefuse();
                break;
            }
            case RORRE: {
                stringArray = zk.taskRefuse();
                break;
            }
            case TSIRA: {
                stringArray = zO.taskRefuse();
                break;
            }
            case ARI: {
                stringArray = xE.taskRefuse();
                break;
            }
            case SIERA: {
                stringArray = zp.taskRefuse();
                break;
            }
            case MAKIMA: {
                stringArray = yG.taskRefuse();
                break;
            }
            case FEMMI: {
                stringArray = yk.taskRefuse();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.taskRefuse(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.taskRefuse();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.taskRefuse();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.taskRefuse();
                break;
            }
            case RUBIE: {
                stringArray = zm.taskRefuse();
                break;
            }
            case GOLDIE: {
                stringArray = yB.taskRefuse();
            }
        }
        return this.pickFrom(stringArray);
    }

    @Override
    protected String[] reactorLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[5];
                stringArray2[0] = "bonfie.companion_girl_entity.267";
                stringArray2[1] = "bonfie.companion_girl_entity.268";
                stringArray2[2] = "bonfie.companion_girl_entity.269";
                stringArray2[3] = "bonfie.companion_girl_entity.270";
                stringArray = stringArray2;
                stringArray2[4] = "bonfie.companion_girl_entity.271";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[5];
                stringArray3[0] = "bonfie.companion_girl_entity.272";
                stringArray3[1] = "bonfie.companion_girl_entity.273";
                stringArray3[2] = "bonfie.companion_girl_entity.274";
                stringArray3[3] = "bonfie.companion_girl_entity.275";
                stringArray = stringArray3;
                stringArray3[4] = "bonfie.companion_girl_entity.276";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[5];
                stringArray4[0] = "bonfie.companion_girl_entity.277";
                stringArray4[1] = "bonfie.companion_girl_entity.278";
                stringArray4[2] = "bonfie.companion_girl_entity.279";
                stringArray4[3] = "bonfie.companion_girl_entity.280";
                stringArray = stringArray4;
                stringArray4[4] = "bonfie.companion_girl_entity.281";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[5];
                stringArray5[0] = "bonfie.companion_girl_entity.469";
                stringArray5[1] = "bonfie.companion_girl_entity.470";
                stringArray5[2] = "bonfie.companion_girl_entity.471";
                stringArray5[3] = "bonfie.companion_girl_entity.472";
                stringArray = stringArray5;
                stringArray5[4] = "bonfie.companion_girl_entity.473";
                break;
            }
            case ELORA: {
                stringArray = yf.reactor();
                break;
            }
            case LUCIA: {
                stringArray = yE.reactor();
                break;
            }
            case MALO: {
                stringArray = yH.reactor();
                break;
            }
            case RENAMON: {
                stringArray = zh.reactor();
                break;
            }
            case ROXY: {
                stringArray = zl.reactor();
                break;
            }
            case MIKO: {
                stringArray = yI.reactor();
                break;
            }
            case NILE: {
                stringArray = yX.reactor();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.reactor();
                break;
            }
            case BALLORA: {
                stringArray = xM.reactor();
                break;
            }
            case FFREDDY: {
                stringArray = yr.reactor();
                break;
            }
            case FFOXY: {
                stringArray = yn.reactor();
                break;
            }
            case LOLBIT: {
                stringArray = yD.reactor();
                break;
            }
            case ANKHA: {
                stringArray = xC.reactor();
                break;
            }
            case VILMA: {
                stringArray = zR.reactor();
                break;
            }
            case ELIZA: {
                stringArray = yd.reactor();
                break;
            }
            case ENNI: {
                stringArray = yi.reactor();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.reactor();
                break;
            }
            case RORRE: {
                stringArray = zk.reactor();
                break;
            }
            case TSIRA: {
                stringArray = zO.reactor();
                break;
            }
            case ARI: {
                stringArray = xE.reactor();
                break;
            }
            case SIERA: {
                stringArray = zp.reactor();
                break;
            }
            case MAKIMA: {
                stringArray = yG.reactor();
                break;
            }
            case FEMMI: {
                stringArray = yk.reactor();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.reactor(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.reactor();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.reactor();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.reactor();
                break;
            }
            case RUBIE: {
                stringArray = zm.reactor();
                break;
            }
            case GOLDIE: {
                stringArray = yB.reactor();
            }
        }
        return stringArray;
    }

    @Override
    public class_124 chatColor() {
        return this.variant.getChatColor();
    }

    @Override
    public int meleeCooldownTicks() {
        return this.variant == CompanionVariant.SKELLIGA ? super.meleeCooldownTicks() * 2 : (this.variant == CompanionVariant.VILMA ? 28 : super.meleeCooldownTicks());
    }

    @Override
    public int cookIntervalTicks() {
        return this.variant == CompanionVariant.CHIKU && this.hasSmoker ? 200 : super.cookIntervalTicks();
    }

    public void setSilkTouch(boolean bl) {
        this.silkTouch = bl;
    }

    @Override
    public boolean hasEyePatch() {
        return this.variant.hasEyePatch();
    }

    @Override
    protected class_1269 interactUntamed(class_1657 class_16572, class_1268 class_12682, class_1799 class_17992, boolean bl) {
        if (this.variant != CompanionVariant.RUBIE) {
            return super.interactUntamed(class_16572, class_12682, class_17992, bl);
        }
        if (bl) {
            return class_1269.field_5812;
        }
        if (class_17992.method_31574(CH.DEVOTION_RING)) {
            if (!class_16572.method_31549().field_7477) {
                class_17992.method_7934(1);
            }
            if (class_16572 instanceof class_3222) {
                class_3222 class_32222 = (class_3222)class_16572;
                this.sayTo((class_1657)class_32222, zm.ringAccept());
            }
            this.activateForOwner(class_16572);
            return class_1269.field_5812;
        }
        if (this.field_6012 >= this.ringHintReadyTick && class_16572 instanceof class_3222) {
            class_3222 class_32223 = (class_3222)class_16572;
            this.ringHintReadyTick = this.field_6012 + 600;
            this.method_5988().method_6226((class_1297)class_16572, 30.0f, 30.0f);
            this.requestAction("head_tilt_left");
            String[] stringArray = zm.ringAsk();
            this.sayTo((class_1657)class_32223, stringArray[this.method_6051().method_43048(stringArray.length)]);
        }
        return class_1269.field_5812;
    }

    public xO celestiaFavor() {
        return this.favor;
    }

    @Override
    protected void method_5959() {
        super.method_5959();
        this.field_6201.method_6277(3, (class_1352)new uP(this));
        this.field_6201.method_6277(0, (class_1352)new wa(this));
        this.field_6201.method_6277(0, (class_1352)new ws(this));
        this.field_6201.method_6277(2, (class_1352)new uM(this));
        this.field_6201.method_6277(2, (class_1352)new zG(this));
    }

    @Override
    public void dismantle(class_3222 class_32222) {
        if (this.variant == CompanionVariant.VILMA && !class_32222.method_7337()) {
            zy.start(this, class_32222);
            return;
        }
        super.dismantle(class_32222);
    }

    public class_243 nyxBreathAim() {
        Vector3f vector3f = (Vector3f)this.field_6011.method_12789(NYX_BREATH_AIM);
        return new class_243((double)vector3f.x(), (double)vector3f.y(), (double)vector3f.z());
    }

    @Override
    public boolean acceptsSpecialGifts() {
        return false;
    }

    @Override
    protected String[] armorLinePool() {
        String[] stringArray;
        switch (this.variant) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case CHIKU: {
                String[] stringArray2 = new String[5];
                stringArray2[0] = "bonfie.companion_girl_entity.252";
                stringArray2[1] = "bonfie.companion_girl_entity.253";
                stringArray2[2] = "bonfie.companion_girl_entity.254";
                stringArray2[3] = "bonfie.companion_girl_entity.255";
                stringArray = stringArray2;
                stringArray2[4] = "bonfie.companion_girl_entity.256";
                break;
            }
            case FEXA: {
                String[] stringArray3 = new String[5];
                stringArray3[0] = "bonfie.companion_girl_entity.257";
                stringArray3[1] = "bonfie.companion_girl_entity.258";
                stringArray3[2] = "bonfie.companion_girl_entity.259";
                stringArray3[3] = "bonfie.companion_girl_entity.260";
                stringArray = stringArray3;
                stringArray3[4] = "bonfie.companion_girl_entity.261";
                break;
            }
            case FRENNI: {
                String[] stringArray4 = new String[5];
                stringArray4[0] = "bonfie.companion_girl_entity.262";
                stringArray4[1] = "bonfie.companion_girl_entity.263";
                stringArray4[2] = "bonfie.companion_girl_entity.264";
                stringArray4[3] = "bonfie.companion_girl_entity.265";
                stringArray = stringArray4;
                stringArray4[4] = "bonfie.companion_girl_entity.266";
                break;
            }
            case MARIE: {
                String[] stringArray5 = new String[5];
                stringArray5[0] = "bonfie.companion_girl_entity.464";
                stringArray5[1] = "bonfie.companion_girl_entity.465";
                stringArray5[2] = "bonfie.companion_girl_entity.466";
                stringArray5[3] = "bonfie.companion_girl_entity.467";
                stringArray = stringArray5;
                stringArray5[4] = "bonfie.companion_girl_entity.468";
                break;
            }
            case ELORA: {
                stringArray = yf.armor();
                break;
            }
            case LUCIA: {
                stringArray = yE.armor();
                break;
            }
            case MALO: {
                stringArray = yH.armor();
                break;
            }
            case RENAMON: {
                stringArray = zh.armor();
                break;
            }
            case ROXY: {
                stringArray = zl.armor();
                break;
            }
            case MIKO: {
                stringArray = yI.armor();
                break;
            }
            case NILE: {
                stringArray = yX.armor();
                break;
            }
            case CELESTIA: {
                stringArray = xQ.armor();
                break;
            }
            case BALLORA: {
                stringArray = xM.armor();
                break;
            }
            case FFREDDY: {
                stringArray = yr.armor();
                break;
            }
            case FFOXY: {
                stringArray = yn.armor();
                break;
            }
            case LOLBIT: {
                stringArray = yD.armor();
                break;
            }
            case ANKHA: {
                stringArray = xC.armor();
                break;
            }
            case VILMA: {
                stringArray = zR.armor();
                break;
            }
            case ELIZA: {
                stringArray = yd.armor();
                break;
            }
            case ENNI: {
                stringArray = yi.armor();
                break;
            }
            case FLUTTERSHY: {
                stringArray = yt.armor();
                break;
            }
            case RORRE: {
                stringArray = zk.armor();
                break;
            }
            case TSIRA: {
                stringArray = zO.armor();
                break;
            }
            case ARI: {
                stringArray = xE.armor();
                break;
            }
            case SIERA: {
                stringArray = zp.armor();
                break;
            }
            case MAKIMA: {
                stringArray = yG.armor();
                break;
            }
            case FEMMI: {
                stringArray = yk.armor();
                break;
            }
            case NYX: 
            case SKELLIGA: 
            case KABOOM: {
                stringArray = yS.armor(this.variant.getId());
                break;
            }
            case TANGLE: {
                stringArray = zM.armor();
                break;
            }
            case SAMMY: {
                stringArray = xW.SAMMY.armor();
                break;
            }
            case POPPI: {
                stringArray = xW.POPPI.armor();
                break;
            }
            case RUBIE: {
                stringArray = zm.armor();
                break;
            }
            case GOLDIE: {
                stringArray = yB.armor();
            }
        }
        return stringArray;
    }

    public long nyxFlightStarted() {
        return (Long)this.field_6011.method_12789(NYX_FLIGHT_STARTED);
    }

    public class_243 nyxFlightMouthFrom() {
        Vector3f vector3f = (Vector3f)this.field_6011.method_12789(NYX_MOUTH_FROM);
        return new class_243((double)vector3f.x(), (double)vector3f.y(), (double)vector3f.z());
    }

    @Override
    public String restyleHelpLine(String string) {
        String[] stringArray = HELP_RESTYLE.get(string);
        if (stringArray == null) {
            return string;
        }
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> stringArray[0];            case FEXA -> stringArray[1];            case FRENNI -> stringArray[2];            case MARIE -> stringArray[3];            case ELORA -> yf.restyle(string);            case LUCIA -> yE.restyle(string);            case MALO -> yH.restyle(string);            case RENAMON -> zh.restyle(string);            case ROXY -> zl.restyle(string);            case MIKO -> yI.restyle(string);            case NILE -> yX.restyle(string);            case CELESTIA -> xQ.restyle(string);            case BALLORA -> xM.restyle(string);            case FFREDDY -> yr.restyle(string);            case FFOXY -> yn.restyle(string);            case LOLBIT -> yD.restyle(string);            case ANKHA -> xC.restyle(string);            case VILMA -> zR.restyle(string);            case ELIZA -> yd.restyle(string);            case ENNI -> yi.restyle(string);            case FLUTTERSHY -> yt.restyle(string);            case RORRE -> zk.restyle(string);            case TSIRA -> zO.restyle(string);            case ARI -> xE.restyle(string);            case SIERA -> zp.restyle(string);            case MAKIMA -> yG.restyle(string);            case FEMMI -> yk.restyle(string);            case NYX, SKELLIGA, KABOOM -> yS.restyle(this.variant.getId(), string);            case TANGLE -> zM.restyle(string);            case SAMMY -> xW.SAMMY.restyle(string);            case POPPI -> xW.POPPI.restyle(string);            case RUBIE -> zm.restyle(string);            case GOLDIE -> yB.restyle(string);        };
    }

    @Override
    public boolean method_6121(class_1297 class_12972) {
        boolean bl = super.method_6121(class_12972);
        if (bl && this.variant.hasSisterKit() && !this.method_37908().field_9236) {
            zr.onAttack(this, class_12972);
        }
        if (bl && this.variant == CompanionVariant.TANGLE && !this.method_37908().field_9236) {
            zH.onAttack(this, class_12972);
        }
        if (bl && this.variant.isMobGirl() && !this.method_37908().field_9236) {
            yQ.onMeleeHit(this, class_12972);
        }
        return bl;
    }

    @Override
    public boolean hasLampEyes() {
        return this.variant.hasLampEyes();
    }

    @Override
    public String girlNameKey() {
        return this.variant.getNameKey();
    }

    @Override
    public String punchOverride() {
        return this.variant == CompanionVariant.VILMA && !this.method_37908().field_9236 ? zQ.axeSwing(this) : null;
    }

    @Override
    public float getEyelidCloseY() {
        return this.variant.getEyelidCloseY();
    }

    @Override
    public String rideInviteKey() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> "bonfie.ride.invite.chiku";            case FEXA -> "bonfie.ride.invite.fexa";            case FRENNI -> "bonfie.ride.invite.frenni";            case MARIE -> "bonfie.ride.invite.marie";            case ELORA -> yf.rideInvite();            case LUCIA -> yE.rideInvite();            case MALO -> yH.rideInvite();            case RENAMON -> zh.rideInvite();            case ROXY -> zl.rideInvite();            case MIKO -> yI.rideInvite();            case NILE -> yX.rideInvite();            case CELESTIA -> xQ.rideInvite();            case BALLORA -> xM.rideInvite();            case FFREDDY -> yr.rideInvite();            case FFOXY -> yn.rideInvite();            case LOLBIT -> yD.rideInvite();            case ANKHA -> xC.rideInvite();            case VILMA -> zR.rideInvite();            case ELIZA -> yd.rideInvite();            case ENNI -> yi.rideInvite();            case FLUTTERSHY -> yt.rideInvite();            case RORRE -> zk.rideInvite();            case TSIRA -> zO.rideInvite();            case ARI -> xE.rideInvite();            case SIERA -> zp.rideInvite();            case MAKIMA -> yG.rideInvite();            case FEMMI -> yk.rideInvite();            case NYX, SKELLIGA, KABOOM -> yS.rideInvite(this.variant.getId());            case TANGLE -> zM.rideInvite();            case SAMMY -> xW.SAMMY.rideInvite();            case POPPI -> xW.POPPI.rideInvite();            case RUBIE -> zm.rideInvite();            case GOLDIE -> yB.rideInvite();        };
    }

    @Override
    public boolean refuseRepair(class_1657 class_16572) {
        if (!this.isBeyondRepair()) {
            return false;
        }
        if (!this.method_37908().field_9236) {
            zQ.refuseRepair(this, class_16572);
        }
        return true;
    }

    @Override
    public String[] rideLinePool() {
        return switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case CHIKU -> RIDE_CHIKU;            case FEXA -> RIDE_FEXA;            case FRENNI -> RIDE_FRENNI;            case MARIE -> RIDE_MARIE;            case ELORA -> yf.ride();            case LUCIA -> yE.ride();            case MALO -> yH.ride();            case RENAMON -> zh.ride();            case ROXY -> zl.ride();            case MIKO -> yI.ride();            case NILE -> yX.ride();            case CELESTIA -> xQ.ride();            case BALLORA -> xM.ride();            case FFREDDY -> yr.ride();            case FFOXY -> yn.ride();            case LOLBIT -> yD.ride();            case ANKHA -> xC.ride();            case VILMA -> zR.ride();            case ELIZA -> yd.ride();            case ENNI -> yi.ride();            case FLUTTERSHY -> yt.ride();            case RORRE -> zk.ride();            case TSIRA -> zO.ride();            case ARI -> xE.ride();            case SIERA -> zp.ride();            case MAKIMA -> yG.ride();            case FEMMI -> yk.ride();            case NYX, SKELLIGA, KABOOM -> yS.ride(this.variant.getId());            case TANGLE -> zM.ride();            case SAMMY -> xW.SAMMY.ride();            case POPPI -> xW.POPPI.ride();            case RUBIE -> zm.ride();            case GOLDIE -> yB.ride();        };
    }

    @Override
    public boolean huntCookedFood() {
        return this.variant == CompanionVariant.CHIKU;
    }

    static String[] concat(String[] stringArray, String[] stringArray2) {
        if (stringArray == null) {
            return stringArray2;
        }
        if (stringArray2 == null) {
            return stringArray;
        }
        String[] stringArray3 = Arrays.copyOf(stringArray, stringArray.length + stringArray2.length);
        System.arraycopy(stringArray2, 0, stringArray3, stringArray.length, stringArray2.length);
        return stringArray3;
    }

    void applyFexaGiftBonuses() {
        class_1324 class_13242;
        if (this.variant != CompanionVariant.FEXA) {
            return;
        }
        double d = (this.hasDiamondChest ? 15.0 : 0.0) + (this.hasNetheriteChest ? 25.0 : 0.0);
        double d2 = (this.hasDiamondSword ? 3 : 0) + (this.hasNetheriteSword ? 5 : 0);
        class_1324 class_13243 = this.method_5996(class_5134.field_23716);
        if (class_13243 != null) {
            class_13243.method_6200(HP_BONUS_ID);
            if (d > 0.0) {
                class_13243.method_26837(new class_1322(HP_BONUS_ID, "fexa_chestplate_gift", d, class_1322.class_1323.field_6328));
            }
            if (this.method_6032() > this.method_6063()) {
                this.method_6033(this.method_6063());
            }
        }
        if ((class_13242 = this.method_5996(class_5134.field_23721)) != null) {
            class_13242.method_6200(DMG_BONUS_ID);
            if (d2 > 0.0) {
                class_13242.method_26837(new class_1322(DMG_BONUS_ID, "fexa_sword_gift", d2, class_1322.class_1323.field_6328));
            }
        }
    }

    @Override
    protected boolean isFavoriteFactoryGift(class_1799 class_17992) {
        return class_17992.method_31574(switch (this.variant) {
            default -> throw new IncompatibleClassChangeError();
            case FRENNI -> class_1802.field_8613;            case FEXA -> class_1802.field_8207;            case CHIKU -> class_1802.field_8103;            case MARIE -> class_1802.field_22020;            case ELORA -> class_1802.field_27069;            case LUCIA -> class_1802.field_8606;            case MALO -> class_1802.field_38746;            case RENAMON -> class_1802.field_20417;            case ROXY -> class_1802.field_8643;            case MIKO -> class_1802.field_8529;            case NILE -> class_1802.field_8494;            case SAMMY -> class_1802.field_8407;            case POPPI -> class_1802.field_8793;            case CELESTIA -> class_1802.field_8477;            case BALLORA -> class_1802.field_27063;            case FFREDDY -> class_1802.field_17534;            case FFOXY -> class_1802.field_28410;            case LOLBIT -> class_1802.field_8537;            case ANKHA -> class_1802.field_8494;            case VILMA -> class_1802.field_8144;            case ELIZA -> class_1802.field_17534;            case ENNI -> class_1802.field_8693;            case FLUTTERSHY -> class_1802.field_8179;            case RORRE -> class_1802.field_27063;            case TSIRA -> class_1802.field_8354;            case ARI -> class_1802.field_8479;            case SIERA -> class_1802.field_8176;            case MAKIMA -> class_1802.field_8529;            case FEMMI -> class_1802.field_39057;            case NYX -> class_1802.field_8634;            case SKELLIGA -> class_1802.field_8287;            case KABOOM -> class_1802.field_8054;            case TANGLE -> class_1802.field_8276;            case RUBIE -> class_1802.field_8071;            case GOLDIE -> class_1802.field_8601;        });
    }
}
