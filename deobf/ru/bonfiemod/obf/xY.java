package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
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
import net.minecraft.class_1321;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3222;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_5251;
import net.minecraft.class_1297.class_4738;
import net.minecraft.class_1322.class_1323;
import org.joml.Vector3f;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.SpecialGift;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import ru.bonfiemod.profile.PlayerAction;
import ru.bonfiemod.sound.BonfieSong;

public class xY extends GirlEntity {
   private static final class_2940<Boolean> NYX_BREATHING = class_2945.method_12791(xY.class, class_2943.field_13323);
   public static final int FFOXY_PINK = 16740264;
   private final xH ariSieraState = new xH();
   private boolean hasGrindstone;
   private static final class_2940<Boolean> LOOP_DANCE = class_2945.method_12791(xY.class, class_2943.field_13323);
   public static final double MARIE_PALM_LIFT = 0.154;
   private final xO favor;
   private static final String[] PATROL_FRENNI = new String[]{
      "bonfie.aa.patrol.frenni.1",
      "bonfie.aa.patrol.frenni.2",
      "bonfie.aa.patrol.frenni.3",
      "bonfie.aa.patrol.frenni.4",
      "bonfie.aa.patrol.frenni.5",
      "bonfie.aa.patrol.frenni.6",
      "bonfie.aa.patrol.frenni.7",
      "bonfie.aa.patrol.frenni.8",
      "bonfie.aa.patrol.frenni.9",
      "bonfie.aa.patrol.frenni.10",
      "bonfie.aa.patrol.frenni.11",
      "bonfie.aa.patrol.frenni.12",
      "bonfie.aa.patrol.frenni.13",
      "bonfie.aa.patrol.frenni.14",
      "bonfie.aa.patrol.frenni.15"
   };
   public static final int FLUTTERSHY_COLOR = 16230608;
   private static final String[] RIDE_FIRE_CHIKU = new String[]{
      "bonfie.ride.fire.chiku.1", "bonfie.ride.fire.chiku.2", "bonfie.ride.fire.chiku.3", "bonfie.ride.fire.chiku.4"
   };
   private final class_2499 poppiRemote;
   public static final int ANKHA_COLOR = 15909198;
   private static final String[] PATROL_MARIE = new String[]{
      "bonfie.aa.patrol.marie.1",
      "bonfie.aa.patrol.marie.2",
      "bonfie.aa.patrol.marie.3",
      "bonfie.aa.patrol.marie.4",
      "bonfie.aa.patrol.marie.5",
      "bonfie.aa.patrol.marie.6",
      "bonfie.aa.patrol.marie.7",
      "bonfie.aa.patrol.marie.8",
      "bonfie.aa.patrol.marie.9",
      "bonfie.aa.patrol.marie.10",
      "bonfie.aa.patrol.marie.11",
      "bonfie.aa.patrol.marie.12",
      "bonfie.aa.patrol.marie.13",
      "bonfie.aa.patrol.marie.14",
      "bonfie.aa.patrol.marie.15"
   };
   private static final String[] RIDE_FEXA = new String[]{
      "bonfie.ride.talk.fexa.1",
      "bonfie.ride.talk.fexa.2",
      "bonfie.ride.talk.fexa.3",
      "bonfie.ride.talk.fexa.4",
      "bonfie.ride.talk.fexa.5",
      "bonfie.ride.talk.fexa.6",
      "bonfie.ride.talk.fexa.7",
      "bonfie.ride.talk.fexa.8",
      "bonfie.ride.talk.fexa.9",
      "bonfie.ride.talk.fexa.10",
      "bonfie.ride.talk.fexa.11",
      "bonfie.ride.talk.fexa.12",
      "bonfie.ride.talk.fexa.13",
      "bonfie.ride.talk.fexa.14"
   };
   private boolean hasNetheriteChest;
   private boolean silkTouch;
   private static final class_2940<Long> NYX_FLIGHT_STARTED = class_2945.method_12791(xY.class, class_2943.field_39965);
   public static final int CELESTIA_PURPLE = 10705919;
   private static final class_2940<Long> NYX_BREATH_EMIT_AT = class_2945.method_12791(xY.class, class_2943.field_39965);
   private static final String[] RIDE_FIRE_MARIE = new String[]{
      "bonfie.ride.fire.marie.1", "bonfie.ride.fire.marie.2", "bonfie.ride.fire.marie.3", "bonfie.ride.fire.marie.4"
   };
   public static final int ELIZA_COLOR = 15221071;
   private boolean hasBell;
   private boolean hasDiamondSword;
   private static final String[] PATROL_FEXA = new String[]{
      "bonfie.aa.patrol.fexa.1",
      "bonfie.aa.patrol.fexa.2",
      "bonfie.aa.patrol.fexa.3",
      "bonfie.aa.patrol.fexa.4",
      "bonfie.aa.patrol.fexa.5",
      "bonfie.aa.patrol.fexa.6",
      "bonfie.aa.patrol.fexa.7",
      "bonfie.aa.patrol.fexa.8",
      "bonfie.aa.patrol.fexa.9",
      "bonfie.aa.patrol.fexa.10",
      "bonfie.aa.patrol.fexa.11",
      "bonfie.aa.patrol.fexa.12",
      "bonfie.aa.patrol.fexa.13",
      "bonfie.aa.patrol.fexa.14",
      "bonfie.aa.patrol.fexa.15"
   };
   private static final String[] RIDE_CHIKU = new String[]{
      "bonfie.ride.talk.chiku.1",
      "bonfie.ride.talk.chiku.2",
      "bonfie.ride.talk.chiku.3",
      "bonfie.ride.talk.chiku.4",
      "bonfie.ride.talk.chiku.5",
      "bonfie.ride.talk.chiku.6",
      "bonfie.ride.talk.chiku.7",
      "bonfie.ride.talk.chiku.8",
      "bonfie.ride.talk.chiku.9",
      "bonfie.ride.talk.chiku.10",
      "bonfie.ride.talk.chiku.11",
      "bonfie.ride.talk.chiku.12",
      "bonfie.ride.talk.chiku.13",
      "bonfie.ride.talk.chiku.14"
   };
   private static final String[] RIDE_FIRE_FEXA = new String[]{
      "bonfie.ride.fire.fexa.1", "bonfie.ride.fire.fexa.2", "bonfie.ride.fire.fexa.3", "bonfie.ride.fire.fexa.4"
   };
   private static final String[] PATROL_CHIKU = new String[]{
      "bonfie.aa.patrol.chiku.1",
      "bonfie.aa.patrol.chiku.2",
      "bonfie.aa.patrol.chiku.3",
      "bonfie.aa.patrol.chiku.4",
      "bonfie.aa.patrol.chiku.5",
      "bonfie.aa.patrol.chiku.6",
      "bonfie.aa.patrol.chiku.7",
      "bonfie.aa.patrol.chiku.8",
      "bonfie.aa.patrol.chiku.9",
      "bonfie.aa.patrol.chiku.10",
      "bonfie.aa.patrol.chiku.11",
      "bonfie.aa.patrol.chiku.12",
      "bonfie.aa.patrol.chiku.13",
      "bonfie.aa.patrol.chiku.14",
      "bonfie.aa.patrol.chiku.15"
   };
   public static final int LOLBIT_ORANGE = 16747050;
   public static final int BALLORA_BLUE = 9417983;
   public static final float POPPI_MODEL_SCALE = 0.805F;
   private static final String[] RIDE_FRENNI = new String[]{
      "bonfie.ride.talk.frenni.1",
      "bonfie.ride.talk.frenni.2",
      "bonfie.ride.talk.frenni.3",
      "bonfie.ride.talk.frenni.4",
      "bonfie.ride.talk.frenni.5",
      "bonfie.ride.talk.frenni.6",
      "bonfie.ride.talk.frenni.7",
      "bonfie.ride.talk.frenni.8",
      "bonfie.ride.talk.frenni.9",
      "bonfie.ride.talk.frenni.10",
      "bonfie.ride.talk.frenni.11",
      "bonfie.ride.talk.frenni.12",
      "bonfie.ride.talk.frenni.13",
      "bonfie.ride.talk.frenni.14"
   };
   private static final UUID DMG_BONUS_ID = UUID.fromString("5f1f7c1e-9b1a-4c5e-8f2d-4a4b1c9e0d02");
   private static final class_2940<Vector3f> NYX_CAMERA_FROM = class_2945.method_12791(xY.class, class_2943.field_42237);
   public static final int RORRE_COLOR = 10213365;
   private long giftTick;
   private static final class_2940<Boolean> FACE_OPEN = class_2945.method_12791(xY.class, class_2943.field_13323);
   private final zu sisterScale;
   private final CompanionVariant variant;
   private int herdPulse;
   private class_2338 birthHouse;
   public static final int TSIRA_COLOR = 7061322;
   public static final int TANGLE_PINK = 15769800;
   public static final float CELESTIA_MODEL_SCALE = 0.8925F;
   private boolean hasSmoker;
   private boolean hasDiamondChest;
   public static final int ENNI_COLOR = 11577544;
   public static final int VILMA_COLOR = 9413466;
   private final FD nyxFlight;
   private static final class_2940<Vector3f> NYX_BREATH_AIM = class_2945.method_12791(xY.class, class_2943.field_42237);
   public static final int FFREDDY_WHITE = 15981047;
   private static final UUID HP_BONUS_ID = UUID.fromString("5f1f7c1e-9b1a-4c5e-8f2d-4a4b1c9e0d01");
   private boolean hasEnchantTable;
   private static final int RING_HINT_COOLDOWN = 600;
   private static final class_2940<Byte> NYX_FLIGHT_STATE = class_2945.method_12791(xY.class, class_2943.field_13319);
   private int ringHintReadyTick;
   private static final String[] RIDE_MARIE = new String[]{
      "bonfie.ride.talk.marie.1",
      "bonfie.ride.talk.marie.2",
      "bonfie.ride.talk.marie.3",
      "bonfie.ride.talk.marie.4",
      "bonfie.ride.talk.marie.5",
      "bonfie.ride.talk.marie.6",
      "bonfie.ride.talk.marie.7",
      "bonfie.ride.talk.marie.8",
      "bonfie.ride.talk.marie.9",
      "bonfie.ride.talk.marie.10",
      "bonfie.ride.talk.marie.11",
      "bonfie.ride.talk.marie.12",
      "bonfie.ride.talk.marie.13",
      "bonfie.ride.talk.marie.14"
   };
   private boolean hasEnderChest;
   public static final float SAMMY_MODEL_SCALE = 0.8925F;
   private static final class_2940<Vector3f> NYX_MOUTH_FROM = class_2945.method_12791(xY.class, class_2943.field_42237);
   private static final String[] RIDE_FIRE_FRENNI = new String[]{
      "bonfie.ride.fire.frenni.1", "bonfie.ride.fire.frenni.2", "bonfie.ride.fire.frenni.3", "bonfie.ride.fire.frenni.4"
   };
   private static final class_2940<Integer> FAVOR_STATE = class_2945.method_12791(xY.class, class_2943.field_13327);
   private static final class_2940<String> FACE_PIN = class_2945.method_12791(xY.class, class_2943.field_13326);
   private boolean hasBrewingStand;
   private boolean hasNetheriteSword;
   private static final Map<String, String[]> HELP_RESTYLE = buildHelpRestyle();
   private final yP mobGirlsState = new yP();

   @Override
   public String[] jealousLines() {
      return this.variant == CompanionVariant.GOLDIE ? yB.jealous() : null;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public double riderGripLift() {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1326)
      //
      // Bytecode:
      // 000: getstatic ru/bonfiemod/obf/xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant [I
      // 003: aload 0
      // 004: getfield ru/bonfiemod/obf/xY.variant Lru/bonfiemod/entity/companion/CompanionVariant;
      // 007: invokevirtual ru/bonfiemod/entity/companion/CompanionVariant.ordinal ()I
      // 00a: iaload
      // 00b: tableswitch 293 1 31 274 162 179 198 143 217 293 293 293 293 293 293 293 293 293 293 293 293 293 293 293 137 293 293 293 293 293 293 293 236 255
      // 094: ldc2_w 0.154
      // 097: goto 131
      // 09a: aload 0
      // 09b: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 09e: ifeq 0a7
      // 0a1: ldc2_w 0.274278
      // 0a4: goto 131
      // 0a7: ldc2_w 0.053095
      // 0aa: goto 131
      // 0ad: aload 0
      // 0ae: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 0b1: ifeq 0ba
      // 0b4: ldc2_w 0.44983287637
      // 0b7: goto 131
      // 0ba: dconst_0
      // 0bb: goto 131
      // 0be: aload 0
      // 0bf: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 0c2: ifeq 0cb
      // 0c5: ldc2_w 0.44523498394
      // 0c8: goto 131
      // 0cb: ldc2_w 0.11881944373
      // 0ce: goto 131
      // 0d1: aload 0
      // 0d2: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 0d5: ifeq 0de
      // 0d8: ldc2_w 0.44983287637
      // 0db: goto 131
      // 0de: ldc2_w 0.12621517628
      // 0e1: goto 131
      // 0e4: aload 0
      // 0e5: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 0e8: ifeq 0f1
      // 0eb: ldc2_w -0.0131533
      // 0ee: goto 131
      // 0f1: ldc2_w -0.00846344
      // 0f4: goto 131
      // 0f7: aload 0
      // 0f8: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 0fb: ifeq 104
      // 0fe: ldc2_w 0.4574692
      // 101: goto 131
      // 104: ldc2_w 0.134
      // 107: goto 131
      // 10a: aload 0
      // 10b: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 10e: ifeq 117
      // 111: ldc2_w 0.294146
      // 114: goto 131
      // 117: ldc2_w 0.104
      // 11a: goto 131
      // 11d: aload 0
      // 11e: invokevirtual ru/bonfiemod/obf/xY.isCarryingInArms ()Z
      // 121: ifeq 12a
      // 124: ldc2_w 0.4574692
      // 127: goto 131
      // 12a: ldc2_w 0.134
      // 12d: goto 131
      // 130: dconst_0
      // 131: dreturn
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected class_1792 dismantleEgg() {
      return switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
         case 1 -> CH.CELESTIA_SPAWN_EGG;
         case 2 -> CH.NYX_SPAWN_EGG;
         case 3 -> CH.SKELLIGA_SPAWN_EGG;
         case 4 -> CH.KABOOM_SPAWN_EGG;
         case 5 -> CH.FEMMI_SPAWN_EGG;
         case 6 -> CH.MAKIMA_SPAWN_EGG;
         case 7 -> CH.BALLORA_SPAWN_EGG;
         case 8 -> CH.FFREDDY_SPAWN_EGG;
         case 9 -> CH.FFOXY_SPAWN_EGG;
         case 10 -> CH.LOLBIT_SPAWN_EGG;
         case 11 -> CH.TANGLE_SPAWN_EGG;
         case 12 -> CH.ANKHA_SPAWN_EGG;
         case 13 -> CH.VILMA_SPAWN_EGG;
         case 14 -> CH.TSIRA_SPAWN_EGG;
         case 15 -> CH.ELIZA_SPAWN_EGG;
         case 16 -> CH.ENNI_SPAWN_EGG;
         case 17 -> CH.FLUTTERSHY_SPAWN_EGG;
         case 18 -> CH.RORRE_SPAWN_EGG;
         case 19 -> CH.FRENNI_SPAWN_EGG;
         case 20 -> CH.FEXA_SPAWN_EGG;
         case 21 -> CH.CHIKU_SPAWN_EGG;
         case 22 -> CH.MARIE_SPAWN_EGG;
         case 23 -> CH.ELORA_SPAWN_EGG;
         case 24 -> CH.LUCIA_SPAWN_EGG;
         case 25 -> CH.MALO_SPAWN_EGG;
         case 26 -> CH.RENAMON_SPAWN_EGG;
         case 27 -> CH.ROXY_SPAWN_EGG;
         case 28 -> CH.MIKO_SPAWN_EGG;
         case 29 -> CH.NILE_SPAWN_EGG;
         case 30 -> CH.SAMMY_SPAWN_EGG;
         case 31 -> CH.POPPI_SPAWN_EGG;
         case 32 -> CH.ARI_SPAWN_EGG;
         case 33 -> CH.SIERA_SPAWN_EGG;
         case 34 -> CH.RUBIE_SPAWN_EGG;
         case 35 -> CH.GOLDIE_SPAWN_EGG;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   @Override
   public boolean supportsSpontaneousChatter() {
      return true;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String[] tongueLinePool() {
      return switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
         case 1 -> new String[]{"bonfie.request.tongue.celestia.1", "bonfie.request.tongue.celestia.2", "bonfie.request.tongue.celestia.3"};
         case 2, 3, 4 -> new String[]{
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.tongue">(this.variant.getId())
         };
         case 5 -> new String[]{"bonfie.request.tongue.femmi.1", "bonfie.request.tongue.femmi.2", "bonfie.request.tongue.femmi.3"};
         case 6 -> new String[]{"bonfie.request.tongue.makima.1", "bonfie.request.tongue.makima.2", "bonfie.request.tongue.makima.3"};
         case 7 -> new String[]{"bonfie.request.tongue.ballora.1", "bonfie.request.tongue.ballora.2", "bonfie.request.tongue.ballora.3"};
         case 8 -> new String[]{"bonfie.request.tongue.ffreddy.1", "bonfie.request.tongue.ffreddy.2", "bonfie.request.tongue.ffreddy.3"};
         case 9 -> new String[]{"bonfie.request.tongue.ffoxy.1", "bonfie.request.tongue.ffoxy.2", "bonfie.request.tongue.ffoxy.3"};
         case 10 -> new String[]{"bonfie.request.tongue.lolbit.1", "bonfie.request.tongue.lolbit.2", "bonfie.request.tongue.lolbit.3"};
         case 11 -> new String[]{"bonfie.request.tongue.tangle.1", "bonfie.request.tongue.tangle.2", "bonfie.request.tongue.tangle.3"};
         case 12 -> new String[]{"bonfie.request.tongue.ankha.1", "bonfie.request.tongue.ankha.2", "bonfie.request.tongue.ankha.3"};
         case 13 -> new String[]{"bonfie.request.tongue.vilma.1", "bonfie.request.tongue.vilma.2", "bonfie.request.tongue.vilma.3"};
         case 14 -> new String[]{"bonfie.request.tongue.tsira.1", "bonfie.request.tongue.tsira.2", "bonfie.request.tongue.tsira.3"};
         case 15 -> new String[]{"bonfie.request.tongue.eliza.1", "bonfie.request.tongue.eliza.2", "bonfie.request.tongue.eliza.3"};
         case 16 -> new String[]{"bonfie.request.tongue.enni.1", "bonfie.request.tongue.enni.2", "bonfie.request.tongue.enni.3"};
         case 17 -> new String[]{"bonfie.request.tongue.fluttershy.1", "bonfie.request.tongue.fluttershy.2", "bonfie.request.tongue.fluttershy.3"};
         case 18 -> new String[]{"bonfie.request.tongue.rorre.1", "bonfie.request.tongue.rorre.2", "bonfie.request.tongue.rorre.3"};
         case 19 -> new String[]{"bonfie.request.tongue.frenni.1", "bonfie.request.tongue.frenni.2", "bonfie.request.tongue.frenni.3"};
         case 20 -> new String[]{"bonfie.request.tongue.fexa.1", "bonfie.request.tongue.fexa.2", "bonfie.request.tongue.fexa.3"};
         case 21 -> new String[]{"bonfie.request.tongue.chiku.1", "bonfie.request.tongue.chiku.2", "bonfie.request.tongue.chiku.3"};
         case 22 -> new String[]{"bonfie.request.tongue.marie.1", "bonfie.request.tongue.marie.2", "bonfie.request.tongue.marie.3"};
         case 23 -> new String[]{"bonfie.request.tongue.elora.1", "bonfie.request.tongue.elora.2", "bonfie.request.tongue.elora.3"};
         case 24 -> new String[]{"bonfie.request.tongue.lucia.1", "bonfie.request.tongue.lucia.2", "bonfie.request.tongue.lucia.3"};
         case 25 -> new String[]{"bonfie.request.tongue.malo.1", "bonfie.request.tongue.malo.2", "bonfie.request.tongue.malo.3"};
         case 26 -> new String[]{"bonfie.request.tongue.renamon.1", "bonfie.request.tongue.renamon.2", "bonfie.request.tongue.renamon.3"};
         case 27 -> new String[]{"bonfie.request.tongue.roxy.1", "bonfie.request.tongue.roxy.2", "bonfie.request.tongue.roxy.3"};
         case 28 -> new String[]{"bonfie.request.tongue.miko.1", "bonfie.request.tongue.miko.2", "bonfie.request.tongue.miko.3"};
         case 29 -> new String[]{"bonfie.request.tongue.nile.1", "bonfie.request.tongue.nile.2", "bonfie.request.tongue.nile.3"};
         case 30 -> new String[]{"bonfie.request.tongue.sammy.1", "bonfie.request.tongue.sammy.2", "bonfie.request.tongue.sammy.3"};
         case 31 -> new String[]{"bonfie.request.tongue.poppi.1", "bonfie.request.tongue.poppi.2", "bonfie.request.tongue.poppi.3"};
         case 32 -> new String[]{"bonfie.request.tongue.ari.1", "bonfie.request.tongue.ari.2", "bonfie.request.tongue.ari.3"};
         case 33 -> new String[]{"bonfie.request.tongue.siera.1", "bonfie.request.tongue.siera.2", "bonfie.request.tongue.siera.3"};
         case 34 -> new String[]{"bonfie.request.tongue.rubie.1", "bonfie.request.tongue.rubie.2", "bonfie.request.tongue.rubie.3"};
         case 35 -> new String[]{"bonfie.request.tongue.goldie.1", "bonfie.request.tongue.goldie.2", "bonfie.request.tongue.goldie.3"};
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public boolean hasGrindstone() {
      return this.hasGrindstone;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String[] moduleLinePool(Ct kind) {
      if (kind == Ct.SNIPER) {
         return this.sniperModuleLinePool();
      } else {
         return switch (xX.$SwitchMap$ru$bonfiemod$item$GirlModuleItem$Kind[kind.ordinal()]) {
            case 1 -> {
               switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
                  case 1:
                     yield new String[]{"bonfie.module.loot.celestia.1"};
                  case 2:
                  case 3:
                  case 4:
                     yield new String[]{
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.loot">(
                           this.variant.getId()
                        )
                     };
                  case 5:
                     yield new String[]{"bonfie.module.loot.femmi.1"};
                  case 6:
                     yield new String[]{"bonfie.module.loot.makima.1"};
                  case 7:
                     yield new String[]{"bonfie.module.loot.ballora.1"};
                  case 8:
                     yield new String[]{"bonfie.module.loot.ffreddy.1"};
                  case 9:
                     yield new String[]{"bonfie.module.loot.ffoxy.1"};
                  case 10:
                     yield new String[]{"bonfie.module.loot.lolbit.1"};
                  case 11:
                     yield new String[]{"bonfie.module.loot.tangle.1"};
                  case 12:
                     yield new String[]{"bonfie.module.loot.ankha.1"};
                  case 13:
                     yield new String[]{"bonfie.module.loot.vilma.1"};
                  case 14:
                     yield new String[]{"bonfie.module.loot.tsira.1"};
                  case 15:
                     yield new String[]{"bonfie.module.loot.eliza.1"};
                  case 16:
                     yield new String[]{"bonfie.module.loot.enni.1"};
                  case 17:
                     yield new String[]{"bonfie.module.loot.fluttershy.1"};
                  case 18:
                     yield new String[]{"bonfie.module.loot.rorre.1"};
                  case 19:
                     yield new String[]{"bonfie.module.loot.frenni.1"};
                  case 20:
                     yield new String[]{"bonfie.module.loot.fexa.1"};
                  case 21:
                     yield new String[]{"bonfie.module.loot.chiku.1"};
                  case 22:
                     yield new String[]{"bonfie.module.loot.marie.1"};
                  case 23:
                     yield new String[]{"bonfie.module.loot.elora.1"};
                  case 24:
                     yield new String[]{"bonfie.module.loot.lucia.1"};
                  case 25:
                     yield new String[]{"bonfie.module.loot.malo.1"};
                  case 26:
                     yield new String[]{"bonfie.module.loot.renamon.1"};
                  case 27:
                     yield new String[]{"bonfie.module.loot.roxy.1"};
                  case 28:
                     yield new String[]{"bonfie.module.loot.miko.1"};
                  case 29:
                     yield new String[]{"bonfie.module.loot.nile.1"};
                  case 30:
                     yield new String[]{"bonfie.module.loot.sammy.1"};
                  case 31:
                     yield new String[]{"bonfie.module.loot.poppi.1"};
                  case 32:
                     yield new String[]{"bonfie.module.loot.ari.1"};
                  case 33:
                     yield new String[]{"bonfie.module.loot.siera.1"};
                  case 34:
                     yield new String[]{"bonfie.module.loot.rubie.1"};
                  case 35:
                     yield new String[]{"bonfie.module.loot.goldie.1"};
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case 2 -> {
               switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
                  case 1:
                     yield new String[]{"bonfie.module.flamethrower.celestia.1"};
                  case 2:
                  case 3:
                  case 4:
                     yield new String[]{
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.flamethrower">(
                           this.variant.getId()
                        )
                     };
                  case 5:
                     yield new String[]{"bonfie.module.flamethrower.femmi.1"};
                  case 6:
                     yield new String[]{"bonfie.module.flamethrower.makima.1"};
                  case 7:
                     yield new String[]{"bonfie.module.flamethrower.ballora.1"};
                  case 8:
                     yield new String[]{"bonfie.module.flamethrower.ffreddy.1"};
                  case 9:
                     yield new String[]{"bonfie.module.flamethrower.ffoxy.1"};
                  case 10:
                     yield new String[]{"bonfie.module.flamethrower.lolbit.1"};
                  case 11:
                     yield new String[]{"bonfie.module.flamethrower.tangle.1"};
                  case 12:
                     yield new String[]{"bonfie.module.flamethrower.ankha.1"};
                  case 13:
                     yield new String[]{"bonfie.module.flamethrower.vilma.1"};
                  case 14:
                     yield new String[]{"bonfie.module.flamethrower.tsira.1"};
                  case 15:
                     yield new String[]{"bonfie.module.flamethrower.eliza.1"};
                  case 16:
                     yield new String[]{"bonfie.module.flamethrower.enni.1"};
                  case 17:
                     yield new String[]{"bonfie.module.flamethrower.fluttershy.1"};
                  case 18:
                     yield new String[]{"bonfie.module.flamethrower.rorre.1"};
                  case 19:
                     yield new String[]{"bonfie.module.flamethrower.frenni.1"};
                  case 20:
                     yield new String[]{"bonfie.module.flamethrower.fexa.1"};
                  case 21:
                     yield new String[]{"bonfie.module.flamethrower.chiku.1"};
                  case 22:
                     yield new String[]{"bonfie.module.flamethrower.marie.1"};
                  case 23:
                     yield new String[]{"bonfie.module.flamethrower.elora.1"};
                  case 24:
                     yield new String[]{"bonfie.module.flamethrower.lucia.1"};
                  case 25:
                     yield new String[]{"bonfie.module.flamethrower.malo.1"};
                  case 26:
                     yield new String[]{"bonfie.module.flamethrower.renamon.1"};
                  case 27:
                     yield new String[]{"bonfie.module.flamethrower.roxy.1"};
                  case 28:
                     yield new String[]{"bonfie.module.flamethrower.miko.1"};
                  case 29:
                     yield new String[]{"bonfie.module.flamethrower.nile.1"};
                  case 30:
                     yield new String[]{"bonfie.module.flamethrower.sammy.1"};
                  case 31:
                     yield new String[]{"bonfie.module.flamethrower.poppi.1"};
                  case 32:
                     yield new String[]{"bonfie.module.flamethrower.ari.1"};
                  case 33:
                     yield new String[]{"bonfie.module.flamethrower.siera.1"};
                  case 34:
                     yield new String[]{"bonfie.module.flamethrower.rubie.1"};
                  case 35:
                     yield new String[]{"bonfie.module.flamethrower.goldie.1"};
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case 3 -> {
               switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
                  case 1:
                     yield new String[]{"bonfie.module.fast_rockets.celestia.1"};
                  case 2:
                  case 3:
                  case 4:
                     yield new String[]{
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.fast_rockets">(
                           this.variant.getId()
                        )
                     };
                  case 5:
                     yield new String[]{"bonfie.module.fast_rockets.femmi.1"};
                  case 6:
                     yield new String[]{"bonfie.module.fast_rockets.makima.1"};
                  case 7:
                     yield new String[]{"bonfie.module.fast_rockets.ballora.1"};
                  case 8:
                     yield new String[]{"bonfie.module.fast_rockets.ffreddy.1"};
                  case 9:
                     yield new String[]{"bonfie.module.fast_rockets.ffoxy.1"};
                  case 10:
                     yield new String[]{"bonfie.module.fast_rockets.lolbit.1"};
                  case 11:
                     yield new String[]{"bonfie.module.fast_rockets.tangle.1"};
                  case 12:
                     yield new String[]{"bonfie.module.fast_rockets.ankha.1"};
                  case 13:
                     yield new String[]{"bonfie.module.fast_rockets.vilma.1"};
                  case 14:
                     yield new String[]{"bonfie.module.fast_rockets.tsira.1"};
                  case 15:
                     yield new String[]{"bonfie.module.fast_rockets.eliza.1"};
                  case 16:
                     yield new String[]{"bonfie.module.fast_rockets.enni.1"};
                  case 17:
                     yield new String[]{"bonfie.module.fast_rockets.fluttershy.1"};
                  case 18:
                     yield new String[]{"bonfie.module.fast_rockets.rorre.1"};
                  case 19:
                     yield new String[]{"bonfie.module.fast_rockets.frenni.1"};
                  case 20:
                     yield new String[]{"bonfie.module.fast_rockets.fexa.1"};
                  case 21:
                     yield new String[]{"bonfie.module.fast_rockets.chiku.1"};
                  case 22:
                     yield new String[]{"bonfie.module.fast_rockets.marie.1"};
                  case 23:
                     yield new String[]{"bonfie.module.fast_rockets.elora.1"};
                  case 24:
                     yield new String[]{"bonfie.module.fast_rockets.lucia.1"};
                  case 25:
                     yield new String[]{"bonfie.module.fast_rockets.malo.1"};
                  case 26:
                     yield new String[]{"bonfie.module.fast_rockets.renamon.1"};
                  case 27:
                     yield new String[]{"bonfie.module.fast_rockets.roxy.1"};
                  case 28:
                     yield new String[]{"bonfie.module.fast_rockets.miko.1"};
                  case 29:
                     yield new String[]{"bonfie.module.fast_rockets.nile.1"};
                  case 30:
                     yield new String[]{"bonfie.module.fast_rockets.sammy.1"};
                  case 31:
                     yield new String[]{"bonfie.module.fast_rockets.poppi.1"};
                  case 32:
                     yield new String[]{"bonfie.module.fast_rockets.ari.1"};
                  case 33:
                     yield new String[]{"bonfie.module.fast_rockets.siera.1"};
                  case 34:
                     yield new String[]{"bonfie.module.fast_rockets.rubie.1"};
                  case 35:
                     yield new String[]{"bonfie.module.fast_rockets.goldie.1"};
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case 4 -> {
               switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
                  case 1:
                     yield new String[]{"bonfie.module.force_shield.celestia.1"};
                  case 2:
                  case 3:
                  case 4:
                     yield new String[]{
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.force_shield">(
                           this.variant.getId()
                        )
                     };
                  case 5:
                     yield new String[]{"bonfie.module.force_shield.femmi.1"};
                  case 6:
                     yield new String[]{"bonfie.module.force_shield.makima.1"};
                  case 7:
                     yield new String[]{"bonfie.module.force_shield.ballora.1"};
                  case 8:
                     yield new String[]{"bonfie.module.force_shield.ffreddy.1"};
                  case 9:
                     yield new String[]{"bonfie.module.force_shield.ffoxy.1"};
                  case 10:
                     yield new String[]{"bonfie.module.force_shield.lolbit.1"};
                  case 11:
                     yield new String[]{"bonfie.module.force_shield.tangle.1"};
                  case 12:
                     yield new String[]{"bonfie.module.force_shield.ankha.1"};
                  case 13:
                     yield new String[]{"bonfie.module.force_shield.vilma.1"};
                  case 14:
                     yield new String[]{"bonfie.module.force_shield.tsira.1"};
                  case 15:
                     yield new String[]{"bonfie.module.force_shield.eliza.1"};
                  case 16:
                     yield new String[]{"bonfie.module.force_shield.enni.1"};
                  case 17:
                     yield new String[]{"bonfie.module.force_shield.fluttershy.1"};
                  case 18:
                     yield new String[]{"bonfie.module.force_shield.rorre.1"};
                  case 19:
                     yield new String[]{"bonfie.module.force_shield.frenni.1"};
                  case 20:
                     yield new String[]{"bonfie.module.force_shield.fexa.1"};
                  case 21:
                     yield new String[]{"bonfie.module.force_shield.chiku.1"};
                  case 22:
                     yield new String[]{"bonfie.module.force_shield.marie.1"};
                  case 23:
                     yield new String[]{"bonfie.module.force_shield.elora.1"};
                  case 24:
                     yield new String[]{"bonfie.module.force_shield.lucia.1"};
                  case 25:
                     yield new String[]{"bonfie.module.force_shield.malo.1"};
                  case 26:
                     yield new String[]{"bonfie.module.force_shield.renamon.1"};
                  case 27:
                     yield new String[]{"bonfie.module.force_shield.roxy.1"};
                  case 28:
                     yield new String[]{"bonfie.module.force_shield.miko.1"};
                  case 29:
                     yield new String[]{"bonfie.module.force_shield.nile.1"};
                  case 30:
                     yield new String[]{"bonfie.module.force_shield.sammy.1"};
                  case 31:
                     yield new String[]{"bonfie.module.force_shield.poppi.1"};
                  case 32:
                     yield new String[]{"bonfie.module.force_shield.ari.1"};
                  case 33:
                     yield new String[]{"bonfie.module.force_shield.siera.1"};
                  case 34:
                     yield new String[]{"bonfie.module.force_shield.rubie.1"};
                  case 35:
                     yield new String[]{"bonfie.module.force_shield.goldie.1"};
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case 5 -> {
               switch (xX.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[this.variant.ordinal()]) {
                  case 1:
                     yield new String[]{"bonfie.module.universal.celestia.1"};
                  case 2:
                  case 3:
                  case 4:
                     yield new String[]{
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.universal">(
                           this.variant.getId()
                        )
                     };
                  case 5:
                     yield new String[]{"bonfie.module.universal.femmi.1"};
                  case 6:
                     yield new String[]{"bonfie.module.universal.makima.1"};
                  case 7:
                     yield new String[]{"bonfie.module.universal.ballora.1"};
                  case 8:
                     yield new String[]{"bonfie.module.universal.ffreddy.1"};
                  case 9:
                     yield new String[]{"bonfie.module.universal.ffoxy.1"};
                  case 10:
                     yield new String[]{"bonfie.module.universal.lolbit.1"};
                  case 11:
                     yield new String[]{"bonfie.module.universal.tangle.1"};
                  case 12:
                     yield new String[]{"bonfie.module.universal.ankha.1"};
                  case 13:
                     yield new String[]{"bonfie.module.universal.vilma.1"};
                  case 14:
                     yield new String[]{"bonfie.module.universal.tsira.1"};
                  case 15:
                     yield new String[]{"bonfie.module.universal.eliza.1"};
                  case 16:
                     yield new String[]{"bonfie.module.universal.enni.1"};
                  case 17:
                     yield new String[]{"bonfie.module.universal.fluttershy.1"};
                  case 18:
                     yield new String[]{"bonfie.module.universal.rorre.1"};
                  case 19:
                     yield new String[]{"bonfie.module.universal.frenni.1"};
                  case 20:
                     yield new String[]{"bonfie.module.universal.fexa.1"};
                  case 21:
                     yield new String[]{"bonfie.module.universal.chiku.1"};
                  case 22:
                     yield new String[]{"bonfie.module.universal.marie.1"};
                  case 23:
                     yield new String[]{"bonfie.module.universal.elora.1"};
                  case 24:
                     yield new String[]{"bonfie.module.universal.lucia.1"};
                  case 25:
                     yield new String[]{"bonfie.module.universal.malo.1"};
                  case 26:
                     yield new String[]{"bonfie.module.universal.renamon.1"};
                  case 27:
                     yield new String[]{"bonfie.module.universal.roxy.1"};
                  case 28:
                     yield new String[]{"bonfie.module.universal.miko.1"};
                  case 29:
                     yield new String[]{"bonfie.module.universal.nile.1"};
                  case 30:
                     yield new String[]{"bonfie.module.universal.sammy.1"};
                  case 31:
                     yield new String[]{"bonfie.module.universal.poppi.1"};
                  case 32:
                     yield new String[]{"bonfie.module.universal.ari.1"};
                  case 33:
                     yield new String[]{"bonfie.module.universal.siera.1"};
                  case 34:
                     yield new String[]{"bonfie.module.universal.rubie.1"};
                  case 35:
                     yield new String[]{"bonfie.module.universal.goldie.1"};
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case 6 -> this.sniperModuleLinePool();
            default -> throw new IncompatibleClassChangeError();
         };
      }
   }

   @Override
   public boolean hasOwnEyes() {
      return this.variant.hasOwnEyes() || this.getStyle().hasOwnEyes();
   }

   @Override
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
            String[] var5 = switch (this.variant) {
               case CELESTIA, BALLORA, FFREDDY, FFOXY, LOLBIT, TANGLE, ANKHA, VILMA, TSIRA, ELIZA, ENNI, FLUTTERSHY, RORRE, MALO, RENAMON, ROXY, MIKO, NILE, SAMMY, POPPI, ARI, SIERA -> new String[]{
                  "fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"
               };
               case NYX, SKELLIGA, KABOOM -> yR.idle(this.variant.getId());
               case FEMMI, MAKIMA -> yT.idle(this.variant.getId());
               case FRENNI -> new String[]{"frenni_slow_nod", "frenni_hug_self", "frenni_sway", "frenni_wave_slow", "frenni_sleepy", "hand_flex"};
               case FEXA -> new String[]{"fexa_ear_flick", "fexa_prowl", "fexa_salute", "fexa_swagger", "fexa_pounce", "hand_flex"};
               case CHIKU -> new String[]{"hand_flex", "chiku_taste", "chiku_flap", "chiku_spin", "chiku_peck"};
               case MARIE -> new String[]{"fix_hair", "fix_dress", "stretch", "warm_hands", "nod_smile", "hand_flex"};
               case ELORA -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case LUCIA -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case RUBIE -> new String[]{"fix_hair", "fix_dress", "head_tilt_left", "head_tilt_right", "stretch", "hand_flex"};
               case GOLDIE -> new String[]{"head_tilt_left", "head_tilt_right", "hand_flex", "fix_hair"};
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
      return switch (this.variant) {
         case CELESTIA -> xQ.missile();
         case NYX, SKELLIGA, KABOOM -> yS.missile(this.variant.getId());
         case FEMMI -> yk.missile();
         case MAKIMA -> yG.missile();
         case BALLORA -> xM.missile();
         case FFREDDY -> yr.missile();
         case FFOXY -> yn.missile();
         case LOLBIT -> yD.missile();
         case TANGLE -> zM.missile();
         case ANKHA -> xC.missile();
         case VILMA -> zR.missile();
         case TSIRA -> zO.missile();
         case ELIZA -> yd.missile();
         case ENNI -> yi.missile();
         case FLUTTERSHY -> yt.missile();
         case RORRE -> zk.missile();
         case FRENNI -> new String[]{
            "bonfie.companion_girl_entity.292",
            "bonfie.companion_girl_entity.293",
            "bonfie.companion_girl_entity.294",
            "bonfie.companion_girl_entity.295",
            "bonfie.companion_girl_entity.296"
         };
         case FEXA -> new String[]{
            "bonfie.companion_girl_entity.287",
            "bonfie.companion_girl_entity.288",
            "bonfie.companion_girl_entity.289",
            "bonfie.companion_girl_entity.290",
            "bonfie.companion_girl_entity.291"
         };
         case CHIKU -> new String[]{
            "bonfie.companion_girl_entity.282",
            "bonfie.companion_girl_entity.283",
            "bonfie.companion_girl_entity.284",
            "bonfie.companion_girl_entity.285",
            "bonfie.companion_girl_entity.286"
         };
         case MARIE -> new String[]{
            "bonfie.companion_girl_entity.474",
            "bonfie.companion_girl_entity.475",
            "bonfie.companion_girl_entity.476",
            "bonfie.companion_girl_entity.477",
            "bonfie.companion_girl_entity.478"
         };
         case ELORA -> yf.missile();
         case LUCIA -> yE.missile();
         case MALO -> yH.missile();
         case RENAMON -> zh.missile();
         case ROXY -> zl.missile();
         case MIKO -> yI.missile();
         case NILE -> yX.missile();
         case SAMMY -> xW.SAMMY.missile();
         case POPPI -> xW.POPPI.missile();
         case ARI -> xE.missile();
         case SIERA -> zp.missile();
         case RUBIE -> zm.missile();
         case GOLDIE -> yB.missile();
      };
   }

   @Override
   public boolean buffBoosted() {
      return this.variant == CompanionVariant.FRENNI && this.hasBrewingStand;
   }

   @Override
   protected void showHurtFace(class_1282 source) {
      if (this.variant == CompanionVariant.KABOOM) {
         this.triggerSurpriseFace(32);
      } else {
         super.showHurtFace(source);
      }
   }

   @Override
   public boolean fireRiderBullet(class_1657 rider) {
      if (this.variant == CompanionVariant.NYX) {
         if (!(rider instanceof class_3222 var2)) {
            return false;
         } else {
            boolean var3 = yZ.active(this);
            yZ.held(this, var2, true);
            return !var3 && yZ.active(this);
         }
      } else {
         return super.fireRiderBullet(rider);
      }
   }

   @Override
   public String sleepInviteLine() {
      return this.variant.name().toLowerCase(Locale.ROOT) + (1 + this.method_6051().method_43048(6));
   }

   @Override
   public boolean hasGlowingHearts() {
      return this.variant != CompanionVariant.RUBIE && this.variant != CompanionVariant.BALLORA && !this.getStyle().hasOwnEyes() && super.hasGlowingHearts();
   }

   public void setNyxBreathAim(class_243 aim) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(NYX_BREATH_AIM, new Vector3f((float)aim.field_1352, (float)aim.field_1351, (float)aim.field_1350));
      }
   }

   @Override
   public boolean method_5643(class_1282 source, float amount) {
      if (this.variant == CompanionVariant.CELESTIA && !this.method_37908().field_9236 && xN.dodgeProjectile(this, source)) {
         return false;
      } else if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && zr.dodges(this, source, amount)) {
         return false;
      } else {
         if (this.variant == CompanionVariant.VILMA
            && !this.method_37908().field_9236
            && !this.method_5679(source)
            && source.method_5529() instanceof class_3222 var3) {
            zQ.onStruck(this, var3);
         }

         boolean var6 = super.method_5643(source, amount);
         if (this.variant == CompanionVariant.TANGLE
            && !this.method_37908().field_9236
            && source.method_5529() instanceof class_1657 var7
            && !this.method_5679(source)) {
            zJ.onOffended(this, var7);
         }

         if (var6 && this.variant.hasSisterKit() && !this.method_37908().field_9236) {
            zr.afterHurt(this, source);
         }

         if (var6 && this.variant.isMobGirl() && !this.method_37908().field_9236) {
            yQ.onDamaged(this, source, amount);
         }

         return var6;
      }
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
   public String[] ownTouchLines(DirectTouchPart part, boolean squeezed) {
      if (this.variant == CompanionVariant.SAMMY) {
         return xW.SAMMY.touch(part, squeezed);
      } else if (this.variant == CompanionVariant.POPPI) {
         return xW.POPPI.touch(part, squeezed);
      } else if (this.variant == CompanionVariant.CELESTIA) {
         return xQ.touch(part, squeezed);
      } else if (!squeezed && this.variant == CompanionVariant.GOLDIE) {
         return switch (part) {
            case LEFT_EYE, RIGHT_EYE -> yB.touchEye();
            default -> null;
         };
      } else {
         return null;
      }
   }

   @Override
   public boolean silkTouchEnabled() {
      return this.variant == CompanionVariant.FRENNI && this.silkTouch;
   }

   @Override
   public double seatedHipDrop() {
      return switch (this.variant) {
         case CELESTIA -> 0.485683;
         case NYX -> 0.42449883;
         case SKELLIGA -> 0.39029799192;
         case KABOOM -> 0.40673938586;
         case FEMMI -> 0.3736617;
         case MAKIMA -> 0.328088965;
         case BALLORA -> 0.476;
         case FFREDDY -> 0.23;
         case FFOXY, LOLBIT, TANGLE -> 0.318;
         case ANKHA -> 0.318;
         case VILMA -> 0.466;
         case TSIRA -> 0.451;
         case ELIZA, FLUTTERSHY, RORRE -> 0.476;
         case ENNI -> 0.493;
         case FRENNI -> 0.23;
         case FEXA -> 0.318;
         case CHIKU -> 0.272;
         case MARIE -> 0.476;
         case ELORA -> 0.318;
         case LUCIA -> 0.318;
         case MALO -> 0.318;
         case RENAMON -> 0.476;
         case ROXY -> 0.318;
         case MIKO -> 0.451;
         case NILE -> 0.318;
         case SAMMY -> 0.485683;
         case POPPI -> 0.448737;
         case ARI -> this.getStyle() == GirlStyle.ARI_FULL_NUDE ? 0.357779 : 0.376529;
         case SIERA -> 0.506235;
         case RUBIE -> 0.051;
         case GOLDIE -> 0.272;
      };
   }

   @Override
   public String contactLine(String action) {
      String[] var2 = switch (this.variant) {
         case CELESTIA -> xQ.contact(action);
         case NYX, SKELLIGA, KABOOM -> yS.contact(this.variant.getId(), action);
         case FEMMI -> yk.contact(action);
         case MAKIMA -> yG.contact(action);
         case BALLORA -> xM.contact(action);
         case FFREDDY -> yr.contact(action);
         case FFOXY -> yn.contact(action);
         case LOLBIT -> yD.contact(action);
         case TANGLE -> zM.contact(action);
         case ANKHA -> xC.contact(action);
         case VILMA -> zR.contact(action);
         case TSIRA -> zO.contact(action);
         case ELIZA -> yd.contact(action);
         case ENNI -> yi.contact(action);
         case FLUTTERSHY -> yt.contact(action);
         case RORRE -> zk.contact(action);
         case FRENNI -> {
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
         case FEXA -> {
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
         case CHIKU -> {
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
         case MARIE -> {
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
         case ELORA -> yf.contact(action);
         case LUCIA -> yE.contact(action);
         case MALO -> yH.contact(action);
         case RENAMON -> zh.contact(action);
         case ROXY -> zl.contact(action);
         case MIKO -> yI.contact(action);
         case NILE -> yX.contact(action);
         case SAMMY -> xW.SAMMY.contact(action);
         case POPPI -> xW.POPPI.contact(action);
         case ARI -> xE.contact(action);
         case SIERA -> zp.contact(action);
         case RUBIE -> zm.contact(action);
         case GOLDIE -> yB.contact(action);
      };
      if (var2 == null && "scratch_tail".equals(action)) {
         var2 = switch (this.variant) {
            case NYX, SKELLIGA, KABOOM -> yS.tailContact(this.variant.getId());
            case FEMMI -> yk.tailContact();
            case MAKIMA -> yG.tailContact();
            default -> null;
            case FFREDDY -> yr.tailContact();
            case FFOXY -> yn.tailContact();
            case LOLBIT -> yD.tailContact();
            case TANGLE -> zM.tailContact();
            case ANKHA -> xC.tailContact();
            case VILMA -> zR.tailContact();
            case TSIRA -> zO.tailContact();
            case ELIZA -> yd.tailContact();
            case ENNI -> yi.tailContact();
            case FLUTTERSHY -> yt.tailContact();
            case RORRE -> zk.tailContact();
            case FRENNI -> new String[]{"bonfie.contact.tail.frenni.1", "bonfie.contact.tail.frenni.2", "bonfie.contact.tail.frenni.3"};
            case FEXA -> new String[]{"bonfie.contact.tail.fexa.1", "bonfie.contact.tail.fexa.2", "bonfie.contact.tail.fexa.3"};
            case ELORA -> yf.tailContact();
            case LUCIA -> yE.tailContact();
            case MALO -> yH.tailContact();
            case RENAMON -> zh.tailContact();
            case ROXY -> zl.tailContact();
            case MIKO -> yI.tailContact();
            case NILE -> yX.tailContact();
            case SAMMY -> xW.SAMMY.tailContact();
            case POPPI -> xW.POPPI.tailContact();
            case ARI -> xE.tailContact();
            case SIERA -> zp.tailContact();
            case GOLDIE -> yB.tailContact();
         };
      }

      if (var2 == null && "pat_me".equals(action)) {
         var2 = switch (this.variant) {
            case CELESTIA -> xQ.contact(action);
            case NYX, SKELLIGA, KABOOM -> yS.contact(this.variant.getId(), action);
            case FEMMI -> yk.contact(action);
            case MAKIMA -> yG.contact(action);
            case BALLORA -> xM.contact(action);
            case FFREDDY -> yr.contact(action);
            case FFOXY -> yn.contact(action);
            case LOLBIT -> yD.contact(action);
            case TANGLE -> zM.contact(action);
            case ANKHA -> xC.contact(action);
            case VILMA -> zR.contact(action);
            case TSIRA -> zO.contact(action);
            case ELIZA -> yd.contact(action);
            case ENNI -> yi.contact(action);
            case FLUTTERSHY -> yt.contact(action);
            case RORRE -> zk.contact(action);
            case FRENNI -> new String[]{"bonfie.contact.pat_me.frenni.1", "bonfie.contact.pat_me.frenni.2", "bonfie.contact.pat_me.frenni.3"};
            case FEXA -> new String[]{"bonfie.contact.pat_me.fexa.1", "bonfie.contact.pat_me.fexa.2", "bonfie.contact.pat_me.fexa.3"};
            case CHIKU -> new String[]{"bonfie.contact.pat_me.chiku.1", "bonfie.contact.pat_me.chiku.2", "bonfie.contact.pat_me.chiku.3"};
            case MARIE -> new String[]{"bonfie.contact.pat_me.marie.1", "bonfie.contact.pat_me.marie.2", "bonfie.contact.pat_me.marie.3"};
            case ELORA -> yf.contact(action);
            case LUCIA -> yE.contact(action);
            case MALO -> yH.contact(action);
            case RENAMON -> zh.contact(action);
            case ROXY -> zl.contact(action);
            case MIKO -> yI.contact(action);
            case NILE -> yX.contact(action);
            case SAMMY -> xW.SAMMY.contact(action);
            case POPPI -> xW.POPPI.contact(action);
            case ARI -> xE.contact(action);
            case SIERA -> zp.contact(action);
            case RUBIE -> zm.contact(action);
            case GOLDIE -> yB.contact(action);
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

   public xH ariSieraState() {
      return this.ariSieraState;
   }

   public float favorValueSynced() {
      return (Integer)this.field_6011.method_12789(FAVOR_STATE) % 1000 / 10.0F;
   }

   public void setNyxBreathState(boolean breathing, long emitAt, class_243 aim) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(NYX_BREATHING, breathing);
         this.field_6011.method_12778(NYX_BREATH_EMIT_AT, emitAt);
         this.setNyxBreathAim(aim);
      }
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
      return switch (this.variant) {
         case CELESTIA -> xQ.rideRain();
         case NYX, SKELLIGA, KABOOM -> yS.rideRain(this.variant.getId());
         case FEMMI -> yk.rideRain();
         case MAKIMA -> yG.rideRain();
         case BALLORA -> xM.rideRain();
         case FFREDDY -> yr.rideRain();
         case FFOXY -> yn.rideRain();
         case LOLBIT -> yD.rideRain();
         case TANGLE -> zM.rideRain();
         case ANKHA -> xC.rideRain();
         case VILMA -> zR.rideRain();
         case TSIRA -> zO.rideRain();
         case ELIZA -> yd.rideRain();
         case ENNI -> yi.rideRain();
         case FLUTTERSHY -> yt.rideRain();
         case RORRE -> zk.rideRain();
         case FRENNI -> new String[]{"bonfie.ride.rain.frenni.1", "bonfie.ride.rain.frenni.2", "bonfie.ride.rain.frenni.3"};
         case FEXA -> new String[]{"bonfie.ride.rain.fexa.1", "bonfie.ride.rain.fexa.2", "bonfie.ride.rain.fexa.3"};
         case CHIKU -> new String[]{"bonfie.ride.rain.chiku.1", "bonfie.ride.rain.chiku.2", "bonfie.ride.rain.chiku.3"};
         case MARIE -> new String[]{"bonfie.ride.rain.marie.1", "bonfie.ride.rain.marie.2", "bonfie.ride.rain.marie.3"};
         case ELORA -> yf.rideRain();
         case LUCIA -> yE.rideRain();
         case MALO -> yH.rideRain();
         case RENAMON -> zh.rideRain();
         case ROXY -> zl.rideRain();
         case MIKO -> yI.rideRain();
         case NILE -> yX.rideRain();
         case SAMMY -> xW.SAMMY.rideRain();
         case POPPI -> xW.POPPI.rideRain();
         case ARI -> xE.rideRain();
         case SIERA -> zp.rideRain();
         case RUBIE -> zm.rideRain();
         case GOLDIE -> yB.rideRain();
      };
   }

   void setPinnedFaceAct(String act) {
      if (!((String)this.field_6011.method_12789(FACE_PIN)).equals(act)) {
         this.field_6011.method_12778(FACE_PIN, act);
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
   protected void onGiftAccepted(class_1657 player, class_1799 stack) {
      if (this.variant.hasSisterKit()) {
         this.giftTick = this.method_37908().method_8510();
         zr.onAnyGift(this, player, stack);
      } else if (this.variant == CompanionVariant.CELESTIA) {
         this.giftTick = this.method_37908().method_8510();
         this.favor.onGift(this, player, stack);
      }
   }

   @Override
   protected String beaconGiftLine() {
      return switch (this.variant) {
         case CELESTIA -> xQ.beaconGift();
         case NYX, SKELLIGA, KABOOM -> yS.beaconGift(this.variant.getId());
         case FEMMI -> yk.beaconGift();
         case MAKIMA -> yG.beaconGift();
         case BALLORA -> xM.beaconGift();
         case FFREDDY -> yr.beaconGift();
         case FFOXY -> yn.beaconGift();
         case LOLBIT -> yD.beaconGift();
         case TANGLE -> zM.beaconGift();
         case ANKHA -> xC.beaconGift();
         case VILMA -> zR.beaconGift();
         case TSIRA -> zO.beaconGift();
         case ELIZA -> yd.beaconGift();
         case ENNI -> yi.beaconGift();
         case FLUTTERSHY -> yt.beaconGift();
         case RORRE -> zk.beaconGift();
         case FRENNI -> "bonfie.companion_girl_entity.197";
         case FEXA -> "bonfie.companion_girl_entity.196";
         case CHIKU -> "bonfie.companion_girl_entity.195";
         case MARIE -> "bonfie.companion_girl_entity.445";
         case ELORA -> yf.beaconGift();
         case LUCIA -> yE.beaconGift();
         case MALO -> yH.beaconGift();
         case RENAMON -> zh.beaconGift();
         case ROXY -> zl.beaconGift();
         case MIKO -> yI.beaconGift();
         case NILE -> yX.beaconGift();
         case SAMMY -> xW.SAMMY.beaconGift();
         case POPPI -> xW.POPPI.beaconGift();
         case ARI -> xE.beaconGift();
         case SIERA -> zp.beaconGift();
         case RUBIE -> zm.beaconGift();
         case GOLDIE -> yB.beaconGift();
      };
   }

   @Override
   public String rigId() {
      return switch (this.variant) {
         case CELESTIA, NYX, SKELLIGA, KABOOM -> "sammy";
         case FEMMI -> "bonfie_overhaul";
         case MAKIMA -> "bonfie";
         case BALLORA -> "marie";
         case FFREDDY -> "frenni";
         case FFOXY, LOLBIT, TANGLE, ANKHA -> "fexa";
         case VILMA, TSIRA -> "bonfie";
         case ELIZA, ENNI, FLUTTERSHY, RORRE -> "marie";
         default -> this.variant.getId();
      };
   }

   @Override
   public String sleepRefuseLine() {
      return this.pickFrom(switch (this.variant) {
         case CELESTIA -> xQ.sleepRefuse();
         case NYX, SKELLIGA, KABOOM -> yS.sleepRefuse(this.variant.getId());
         case FEMMI -> yk.sleepRefuse();
         case MAKIMA -> yG.sleepRefuse();
         case BALLORA -> xM.sleepRefuse();
         case FFREDDY -> yr.sleepRefuse();
         case FFOXY -> yn.sleepRefuse();
         case LOLBIT -> yD.sleepRefuse();
         case TANGLE -> zM.sleepRefuse();
         case ANKHA -> xC.sleepRefuse();
         case VILMA -> zR.sleepRefuse();
         case TSIRA -> zO.sleepRefuse();
         case ELIZA -> yd.sleepRefuse();
         case ENNI -> yi.sleepRefuse();
         case FLUTTERSHY -> yt.sleepRefuse();
         case RORRE -> zk.sleepRefuse();
         case FRENNI -> new String[]{"bonfie.companion_girl_entity.382", "bonfie.companion_girl_entity.383"};
         case FEXA -> new String[]{"bonfie.companion_girl_entity.380", "bonfie.companion_girl_entity.381"};
         case CHIKU -> new String[]{"bonfie.companion_girl_entity.378", "bonfie.companion_girl_entity.379"};
         case MARIE -> new String[]{"bonfie.companion_girl_entity.506", "bonfie.companion_girl_entity.507"};
         case ELORA -> yf.sleepRefuse();
         case LUCIA -> yE.sleepRefuse();
         case MALO -> yH.sleepRefuse();
         case RENAMON -> zh.sleepRefuse();
         case ROXY -> zl.sleepRefuse();
         case MIKO -> yI.sleepRefuse();
         case NILE -> yX.sleepRefuse();
         case SAMMY -> xW.SAMMY.sleepRefuse();
         case POPPI -> xW.POPPI.sleepRefuse();
         case ARI -> xE.sleepRefuse();
         case SIERA -> zp.sleepRefuse();
         case RUBIE -> zm.sleepRefuse();
         case GOLDIE -> yB.sleepRefuse();
      });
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
         case CELESTIA -> xQ.rideMount();
         case NYX, SKELLIGA, KABOOM -> yS.rideMount(this.variant.getId());
         case FEMMI -> yk.rideMount();
         case MAKIMA -> yG.rideMount();
         case BALLORA -> xM.rideMount();
         case FFREDDY -> yr.rideMount();
         case FFOXY -> yn.rideMount();
         case LOLBIT -> yD.rideMount();
         case TANGLE -> zM.rideMount();
         case ANKHA -> xC.rideMount();
         case VILMA -> zR.rideMount();
         case TSIRA -> zO.rideMount();
         case ELIZA -> yd.rideMount();
         case ENNI -> yi.rideMount();
         case FLUTTERSHY -> yt.rideMount();
         case RORRE -> zk.rideMount();
         case FRENNI -> "bonfie.ride.mount.frenni";
         case FEXA -> "bonfie.ride.mount.fexa";
         case CHIKU -> "bonfie.ride.mount.chiku";
         case MARIE -> "bonfie.ride.mount.marie";
         case ELORA -> yf.rideMount();
         case LUCIA -> yE.rideMount();
         case MALO -> yH.rideMount();
         case RENAMON -> zh.rideMount();
         case ROXY -> zl.rideMount();
         case MIKO -> yI.rideMount();
         case NILE -> yX.rideMount();
         case SAMMY -> xW.SAMMY.rideMount();
         case POPPI -> xW.POPPI.rideMount();
         case ARI -> xE.rideMount();
         case SIERA -> zp.rideMount();
         case RUBIE -> zm.rideMount();
         case GOLDIE -> yB.rideMount();
      };
   }

   public boolean isNyxBreathEmitting() {
      return this.isNyxBreathing() && this.method_37908().method_8510() >= (Long)this.field_6011.method_12789(NYX_BREATH_EMIT_AT);
   }

   @Override
   protected boolean blocksUnforcedAction(String anim) {
      return this.isLoopDancing() && !anim.startsWith("ballora_") || this.isNyxBreathing() && !anim.startsWith("nyx_breath");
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
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_greet_first">(this.variant.getId());
   }

   @Override
   protected boolean peekVariantGift(class_1657 player, class_1799 stack) {
      tG var3 = tG.forGift(this, stack);
      if (var3 != null && !this.isStormScared()) {
         return true;
      } else {
         boolean var4 = player.method_5715();

         return switch (this.variant) {
            case CELESTIA -> stack.method_31574(class_1802.field_8477)
               || stack.method_31574(class_1802.field_8687)
               || stack.method_31574(class_1802.field_8397)
               || xO.offered(player, stack);
            case NYX -> stack.method_31574(class_1802.field_8613) || stack.method_31574(class_1802.field_8634) || stack.method_31574(class_1802.field_27063);
            case SKELLIGA -> stack.method_31574(class_1802.field_8287)
               || stack.method_31574(class_1802.field_38746)
               || stack.method_31574(class_1802.field_37525);
            case KABOOM -> stack.method_31574(class_1802.field_8054) || stack.method_31574(class_1802.field_8814) || stack.method_31574(class_1802.field_8639);
            case FEMMI -> stack.method_31574(class_1802.field_39057) || stack.method_31574(class_1802.field_8861) || stack.method_31574(class_1802.field_8687);
            case MAKIMA -> stack.method_31574(class_1802.field_8529) || stack.method_31574(class_1802.field_8176) || stack.method_31574(class_1802.field_17502);
            case BALLORA -> stack.method_31574(class_1802.field_27063)
               || stack.method_31573(class_3489.field_15541)
               || stack.method_31574(class_1802.field_17499);
            case FFREDDY -> stack.method_31574(class_1802.field_17534)
               || stack.method_31574(class_1802.field_8073)
               || stack.method_31574(class_1802.field_8639);
            case FFOXY -> stack.method_31574(class_1802.field_16998)
               || stack.method_31574(class_1802.field_28410)
               || stack.method_31574(class_1802.field_19059);
            case LOLBIT -> stack.method_31574(class_1802.field_8687) || stack.method_31574(class_1802.field_27022) || stack.method_31574(class_1802.field_8537);
            case TANGLE -> stack.method_31574(class_1802.field_8276) || stack.method_31574(class_1802.field_19050) || stack.method_31574(class_1802.field_8719);
            case ANKHA -> stack.method_31574(class_1802.field_8494) || stack.method_31574(class_1802.field_8687) || stack.method_31574(class_1802.field_17531);
            case VILMA -> stack.method_31574(class_1802.field_8144) || stack.method_31574(class_1802.field_8245) || stack.method_31574(class_1802.field_8705);
            case TSIRA -> stack.method_31574(class_1802.field_8354) || stack.method_31574(class_1802.field_28659) || stack.method_31574(class_1802.field_8777);
            case ELIZA -> stack.method_31574(class_1802.field_8543) || stack.method_31574(class_1802.field_8264) || stack.method_31574(class_1802.field_17534);
            case ENNI -> stack.method_31574(class_1802.field_23983) || stack.method_31574(class_1802.field_8693) || stack.method_31574(class_1802.field_8330);
            case FLUTTERSHY -> stack.method_31574(class_1802.field_8179)
               || stack.method_31574(class_1802.field_8317)
               || stack.method_31574(class_1802.field_8491);
            case RORRE -> stack.method_31574(class_1802.field_27063) || stack.method_31574(class_1802.field_8725) || stack.method_31574(class_1802.field_8529);
            case FRENNI -> stack.method_31574(class_1802.field_8466) && !this.hasEnderChest
               || stack.method_31574(class_1802.field_8740) && !this.hasBrewingStand
               || stack.method_31574(class_1802.field_8613)
               || stack.method_31574(class_1802.field_28659);
            case FEXA -> stack.method_31574(class_1802.field_8657) && !this.hasEnchantTable
               || stack.method_31574(class_1802.field_8058) && !this.hasDiamondChest && var4
               || stack.method_31574(class_1802.field_22028) && !this.hasNetheriteChest && var4
               || stack.method_31574(class_1802.field_8802) && !this.hasDiamondSword && var4
               || stack.method_31574(class_1802.field_22022) && !this.hasNetheriteSword && var4
               || stack.method_31574(class_1802.field_8207)
               || stack.method_31574(class_1802.field_8323);
            case CHIKU -> stack.method_31574(class_1802.field_16309) && !this.hasSmoker
               || stack.method_31574(class_1802.field_16315) && !this.hasBell
               || stack.method_31574(class_1802.field_8103);
            case MARIE -> stack.method_31574(class_1802.field_8782) && !this.hasAnvil()
               || stack.method_31574(class_1802.field_16311) && !this.hasGrindstone
               || stack.method_31574(class_1802.field_22020)
               || stack.method_31574(class_1802.field_8463);
            case ELORA -> stack.method_31574(class_1802.field_27069)
               || stack.method_31574(class_1802.field_42696)
               || stack.method_31574(class_1802.field_28410);
            case LUCIA -> stack.method_31574(class_1802.field_8606) || stack.method_31574(class_1802.field_8511) || stack.method_31574(class_1802.field_8145);
            case MALO -> stack.method_31574(class_1802.field_38746) || stack.method_31574(class_1802.field_8398) || stack.method_31574(class_1802.field_27024);
            case RENAMON -> stack.method_31574(class_1802.field_20417)
               || stack.method_31574(class_1802.field_42688)
               || stack.method_31574(class_1802.field_8153);
            case ROXY -> stack.method_31574(class_1802.field_27063) || stack.method_31574(class_1802.field_8643) || stack.method_31574(class_1802.field_8479);
            case MIKO -> stack.method_31574(class_1802.field_8529) || stack.method_31574(class_1802.field_42694) || stack.method_31574(class_1802.field_16998);
            case NILE -> stack.method_31574(class_1802.field_8494) || stack.method_31574(class_1802.field_8846) || stack.method_31574(class_1802.field_8759);
            case SAMMY -> stack.method_31574(class_1802.field_8407) || stack.method_31574(class_1802.field_19045) || stack.method_31574(class_1802.field_27024);
            case POPPI -> stack.method_31574(class_1802.field_8793) || stack.method_31574(class_1802.field_8777) || stack.method_31574(class_1802.field_20414);
            case ARI -> stack.method_31574(class_1802.field_27063) || stack.method_31574(class_1802.field_8107) || stack.method_31574(class_1802.field_8557);
            case SIERA -> stack.method_31574(class_1802.field_8773) || stack.method_31574(class_1802.field_8176) || stack.method_31574(class_1802.field_8745);
            case RUBIE -> stack.method_31574(class_1802.field_8071) || stack.method_31574(class_1802.field_8229) || stack.method_31574(class_1802.field_8074);
            case GOLDIE -> stack.method_31574(class_1802.field_8601) || stack.method_31574(class_1802.field_16539) || stack.method_31574(class_1802.field_8695);
         };
      }
   }

   @Override
   public boolean refuseCharge(class_1657 player) {
      if (!this.hasEndlessCharge()) {
         return false;
      } else {
         if (!this.method_37908().field_9236) {
            zQ.refuseCharge(this, player);
         }

         return true;
      }
   }

   @Override
   public class_5251 chatTextColor() {
      return switch (this.variant) {
         case CELESTIA -> class_5251.method_27717(10705919);
         default -> super.chatTextColor();
         case BALLORA -> class_5251.method_27717(9417983);
         case FFREDDY -> class_5251.method_27717(15981047);
         case FFOXY -> class_5251.method_27717(16740264);
         case LOLBIT -> class_5251.method_27717(16747050);
         case TANGLE -> class_5251.method_27717(15769800);
         case ANKHA -> class_5251.method_27717(15909198);
         case VILMA -> class_5251.method_27717(9413466);
         case TSIRA -> class_5251.method_27717(7061322);
         case ELIZA -> class_5251.method_27717(15221071);
         case ENNI -> class_5251.method_27717(11577544);
         case FLUTTERSHY -> class_5251.method_27717(16230608);
         case RORRE -> class_5251.method_27717(10213365);
      };
   }

   void setFaceHeldOpen(boolean open) {
      if ((Boolean)this.field_6011.method_12789(FACE_OPEN) != open) {
         this.field_6011.method_12778(FACE_OPEN, open);
      }
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.variant.isMobGirl()) {
         this.mobGirlsState.write(nbt);
      }

      if (this.variant == CompanionVariant.NYX) {
         this.nyxFlight.write(nbt);
      }

      if (this.variant == CompanionVariant.ARI || this.variant == CompanionVariant.SIERA) {
         this.ariSieraState.write(nbt);
      }

      if (this.isFaceHeldOpen()) {
         nbt.method_10556("BonfieFaceOpen", true);
      }

      if (!this.pinnedFaceAct().isEmpty()) {
         nbt.method_10582("BonfieFacePin", this.pinnedFaceAct());
      }

      if (this.variant == CompanionVariant.CELESTIA && xN.gathering(this)) {
         nbt.method_10556("BonfieFrozen", false);
      }

      if (this.variant == CompanionVariant.CELESTIA) {
         this.favor.write(nbt);
      }

      if (this.variant.hasSisterKit()) {
         this.sisterScale.write(nbt);
         if (zr.holdsInPlace(this)) {
            nbt.method_10556("BonfieFrozen", false);
         }
      }

      if (this.birthHouse != null) {
         nbt.method_10539("GirlBirthHouse", new int[]{this.birthHouse.method_10263(), this.birthHouse.method_10264(), this.birthHouse.method_10260()});
      }

      nbt.method_10556("GirlEnderChest", this.hasEnderChest);
      nbt.method_10556("GirlEnchantTable", this.hasEnchantTable);
      nbt.method_10556("GirlSmoker", this.hasSmoker);
      nbt.method_10556("GirlSilkTouch", this.silkTouch);
      nbt.method_10556("GirlDiamondChest", this.hasDiamondChest);
      nbt.method_10556("GirlNetheriteChest", this.hasNetheriteChest);
      nbt.method_10556("GirlDiamondSword", this.hasDiamondSword);
      nbt.method_10556("GirlNetheriteSword", this.hasNetheriteSword);
      nbt.method_10556("GirlBrewingStand", this.hasBrewingStand);
      nbt.method_10556("GirlBell", this.hasBell);
      nbt.method_10556("GirlGrindstone", this.hasGrindstone);
      if (!this.poppiRemote.isEmpty()) {
         nbt.method_10566("PoppiRemote", this.poppiRemote.method_10612());
      }
   }

   @Override
   public String sleepSettleLine() {
      return this.variant.name().toLowerCase(Locale.ROOT) + (1 + this.method_6051().method_43048(6));
   }

   @Override
   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236) {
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
            this.field_6011.method_12778(FAVOR_STATE, this.sisterScale.tier() * 1000 + Math.min(999, Math.round(this.sisterScale.value() * 10.0F)));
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
            this.field_6011.method_12778(FAVOR_STATE, this.favor.tier() * 1000 + Math.min(999, Math.round(this.favor.value() * 10.0F)));
         }
      }
   }

   @Override
   protected boolean tryVariantGift(class_1657 player, class_1799 stack) {
      tG var3 = tG.forGift(this, stack);
      if (var3 != null && !this.isStormScared()) {
         this.offerSnack(player, stack, var3);
         return true;
      } else if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && zr.onItemClick(this, player, stack)) {
         return true;
      } else {
         if (this.variant.isMobGirl()) {
            String var4 = switch (this.variant) {
               case NYX -> stack.method_31574(class_1802.field_8613)
                  ? "breath"
                  : (stack.method_31574(class_1802.field_8634) ? "pearl" : (stack.method_31574(class_1802.field_27063) ? "amethyst" : null));
               case SKELLIGA -> stack.method_31574(class_1802.field_8287)
                  ? "experience"
                  : (stack.method_31574(class_1802.field_38746) ? "echo" : (stack.method_31574(class_1802.field_37525) ? "sculk" : null));
               case KABOOM -> stack.method_31574(class_1802.field_8054)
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

         switch (this.variant) {
            case CELESTIA:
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
            case NYX:
            case SKELLIGA:
            case KABOOM:
            default:
               break;
            case FEMMI:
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
            case MAKIMA:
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
            case BALLORA:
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
            case FFREDDY:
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
            case FFOXY:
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
            case LOLBIT:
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
            case TANGLE:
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
            case ANKHA:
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
            case VILMA:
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
            case TSIRA:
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
            case ELIZA:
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
            case ENNI:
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
            case FLUTTERSHY:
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
            case RORRE:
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
            case FRENNI:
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
            case FEXA:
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
            case CHIKU:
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
            case MARIE:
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
            case ELORA:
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
            case LUCIA:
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
            case MALO:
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
            case RENAMON:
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
            case ROXY:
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
            case MIKO:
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
            case NILE:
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
            case SAMMY:
               String var7 = stack.method_31574(class_1802.field_8407)
                  ? "paper"
                  : (stack.method_31574(class_1802.field_19045) ? "fabric" : (stack.method_31574(class_1802.field_27024) ? "light" : null));
               if (var7 != null) {
                  this.acceptVariantGift(player, stack, true, "gift_soft", SpecialGift.TRINKET, 15.0F, xW.SAMMY.gift(var7));
                  return true;
               }
               break;
            case POPPI:
               String var6 = stack.method_31574(class_1802.field_8793)
                  ? "pulse"
                  : (stack.method_31574(class_1802.field_8777) ? "spring" : (stack.method_31574(class_1802.field_20414) ? "patch" : null));
               if (var6 != null) {
                  this.acceptVariantGift(player, stack, true, "laugh", SpecialGift.TRINKET, 15.0F, xW.POPPI.gift(var6));
                  return true;
               }
               break;
            case ARI:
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
            case SIERA:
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
            case RUBIE:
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
            case GOLDIE:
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
      return switch (this.variant) {
         case CELESTIA -> xQ.adminHints();
         case NYX, SKELLIGA, KABOOM -> yS.adminHints(this.variant.getId());
         case FEMMI -> yk.adminHints();
         case MAKIMA -> yG.adminHints();
         case BALLORA -> xM.adminHints();
         case FFREDDY -> yr.adminHints();
         case FFOXY -> yn.adminHints();
         case LOLBIT -> yD.adminHints();
         case TANGLE -> zM.adminHints();
         case ANKHA -> xC.adminHints();
         case VILMA -> zR.adminHints();
         case TSIRA -> zO.adminHints();
         case ELIZA -> yd.adminHints();
         case ENNI -> yi.adminHints();
         case FLUTTERSHY -> yt.adminHints();
         case RORRE -> zk.adminHints();
         case FRENNI -> new String[]{
            "bonfie.companion_girl_entity.133",
            "bonfie.companion_girl_entity.134",
            "bonfie.companion_girl_entity.135",
            "bonfie.companion_girl_entity.136",
            "bonfie.companion_girl_entity.137",
            "bonfie.companion_girl_entity.138",
            "bonfie.companion_girl_entity.139",
            "bonfie.companion_girl_entity.140"
         };
         case FEXA -> new String[]{
            "bonfie.companion_girl_entity.125",
            "bonfie.companion_girl_entity.126",
            "bonfie.companion_girl_entity.127",
            "bonfie.companion_girl_entity.128",
            "bonfie.companion_girl_entity.129",
            "bonfie.companion_girl_entity.130",
            "bonfie.companion_girl_entity.131",
            "bonfie.companion_girl_entity.132"
         };
         case CHIKU -> new String[]{
            "bonfie.companion_girl_entity.118",
            "bonfie.companion_girl_entity.119",
            "bonfie.companion_girl_entity.120",
            "bonfie.companion_girl_entity.121",
            "bonfie.companion_girl_entity.122",
            "bonfie.companion_girl_entity.123",
            "bonfie.companion_girl_entity.124"
         };
         case MARIE -> new String[]{
            "bonfie.companion_girl_entity.423",
            "bonfie.companion_girl_entity.424",
            "bonfie.companion_girl_entity.425",
            "bonfie.companion_girl_entity.426",
            "bonfie.companion_girl_entity.427",
            "bonfie.companion_girl_entity.428",
            "bonfie.companion_girl_entity.429",
            "bonfie.companion_girl_entity.430"
         };
         case ELORA -> yf.adminHints();
         case LUCIA -> yE.adminHints();
         case MALO -> yH.adminHints();
         case RENAMON -> zh.adminHints();
         case ROXY -> zl.adminHints();
         case MIKO -> yI.adminHints();
         case NILE -> yX.adminHints();
         case SAMMY -> xW.SAMMY.adminHints();
         case POPPI -> xW.POPPI.adminHints();
         case ARI -> xE.adminHints();
         case SIERA -> zp.adminHints();
         case RUBIE -> zm.adminHints();
         case GOLDIE -> yB.adminHints();
      };
   }

   private static Map<String, String[]> buildHelpRestyle() {
      HashMap var0 = new HashMap();
      var0.put(
         "bonfie.companion_girl_entity.141",
         new String[]{
            "bonfie.companion_girl_entity.142", "bonfie.companion_girl_entity.143", "bonfie.companion_girl_entity.144", "bonfie.companion_girl_entity.431"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.145",
         new String[]{
            "bonfie.companion_girl_entity.146", "bonfie.companion_girl_entity.147", "bonfie.companion_girl_entity.148", "bonfie.companion_girl_entity.432"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.149",
         new String[]{
            "bonfie.companion_girl_entity.150", "bonfie.companion_girl_entity.151", "bonfie.companion_girl_entity.152", "bonfie.companion_girl_entity.433"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.153",
         new String[]{
            "bonfie.companion_girl_entity.154", "bonfie.companion_girl_entity.155", "bonfie.companion_girl_entity.156", "bonfie.companion_girl_entity.434"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.157",
         new String[]{
            "bonfie.companion_girl_entity.158", "bonfie.companion_girl_entity.159", "bonfie.companion_girl_entity.160", "bonfie.companion_girl_entity.435"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.161",
         new String[]{
            "bonfie.companion_girl_entity.162", "bonfie.companion_girl_entity.163", "bonfie.companion_girl_entity.164", "bonfie.companion_girl_entity.436"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.165",
         new String[]{
            "bonfie.companion_girl_entity.166", "bonfie.companion_girl_entity.167", "bonfie.companion_girl_entity.168", "bonfie.companion_girl_entity.437"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.169",
         new String[]{
            "bonfie.companion_girl_entity.170", "bonfie.companion_girl_entity.171", "bonfie.companion_girl_entity.172", "bonfie.companion_girl_entity.438"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.173",
         new String[]{
            "bonfie.companion_girl_entity.174", "bonfie.companion_girl_entity.175", "bonfie.companion_girl_entity.176", "bonfie.companion_girl_entity.439"
         }
      );
      var0.put(
         "bonfie.companion_girl_entity.177",
         new String[]{
            "bonfie.companion_girl_entity.178", "bonfie.companion_girl_entity.179", "bonfie.companion_girl_entity.180", "bonfie.companion_girl_entity.440"
         }
      );
      return var0;
   }

   @Override
   public float getEyelidCloseScale() {
      return this.variant.getEyelidCloseScale();
   }

   public double nyxBreathAnimationTick(double partialTick) {
      return Math.max(0.0, this.method_37908().method_8510() + partialTick - ((Long)this.field_6011.method_12789(NYX_BREATH_EMIT_AT)).longValue() + 12.0);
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

   private void offerSnack(class_1657 player, class_1799 stack, tG kind) {
      if (this.snack.onCooldown()) {
         this.sayTo(player, kind.waitLine);
      } else {
         this.snack.markCooldown();
         if (!player.method_31549().field_7477) {
            stack.method_7934(1);
         }

         Ed.onAffectionateInteraction(this, this.specialGiftAffection(SpecialGift.TRINKET), 15.0F);
         Fo.recordFor(this, player, PlayerAction.GIFT);
         this.method_5783(Hn.GIFT, 1.0F, 1.1F);
         if (!this.snack.start(player, kind)) {
            this.requestAction("eat");
            this.triggerFlirtFace(80);
            this.sayTo(player, this.snack.endLine(kind));
         }
      }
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

   void setLoopDancing(boolean on) {
      if ((Boolean)this.field_6011.method_12789(LOOP_DANCE) != on) {
         this.field_6011.method_12778(LOOP_DANCE, on);
      }
   }

   private void tickFrenniHerd() {
      if (this.variant == CompanionVariant.FRENNI) {
         if (--this.herdPulse <= 0) {
            this.herdPulse = 20;
            if (!this.isHeldStill() && !this.method_24345() && !this.isLyingInBed()) {
               if (this.getMode() == BonfieMode.CARETAKER && this.getCareTask().includes(BonfieCareTask.BREED)) {
                  class_238 var1 = this.method_5829().method_1009(10.0, 4.0, 10.0);

                  for (class_1429 var3 : this.method_37908()
                     .method_8390(class_1429.class, var1, e -> e.method_5805() && !e.method_5934() && !e.method_5765() && uH.isFarmAnimal(e))) {
                     if (var3.method_5858(this) > 9.0 && var3.method_5942().method_6357()) {
                        var3.method_5942().method_6335(this, 1.0);
                     }
                  }
               }
            }
         }
      }
   }

   public boolean testSnack(class_1657 player) {
      return this.snack.start(player, this.snack.nextTestKind());
   }

   public CompanionVariant getVariant() {
      return this.variant;
   }

   @Override
   protected String[] sleepWalkPool() {
      String var1 = this.variant.name().toLowerCase(Locale.ROOT);
      String[] var2 = new String[6];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var1 + (var3 + 1);
      }

      return var2;
   }

   @Override
   public String[] aaPatrolLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.patrol();
         case NYX, SKELLIGA, KABOOM -> yS.patrol(this.variant.getId());
         case FEMMI -> yk.patrol();
         case MAKIMA -> yG.patrol();
         case BALLORA -> xM.patrol();
         case FFREDDY -> yr.patrol();
         case FFOXY -> yn.patrol();
         case LOLBIT -> yD.patrol();
         case TANGLE -> zM.patrol();
         case ANKHA -> xC.patrol();
         case VILMA -> zR.patrol();
         case TSIRA -> zO.patrol();
         case ELIZA -> yd.patrol();
         case ENNI -> yi.patrol();
         case FLUTTERSHY -> yt.patrol();
         case RORRE -> zk.patrol();
         case FRENNI -> PATROL_FRENNI;
         case FEXA -> PATROL_FEXA;
         case CHIKU -> PATROL_CHIKU;
         case MARIE -> PATROL_MARIE;
         case ELORA -> yf.patrol();
         case LUCIA -> yE.patrol();
         case MALO -> yH.patrol();
         case RENAMON -> zh.patrol();
         case ROXY -> zl.patrol();
         case MIKO -> yI.patrol();
         case NILE -> yX.patrol();
         case SAMMY -> xW.SAMMY.patrol();
         case POPPI -> xW.POPPI.patrol();
         case ARI -> xE.patrol();
         case SIERA -> zp.patrol();
         case RUBIE -> zm.patrol();
         case GOLDIE -> yB.patrol();
      };
   }

   @Override
   public BonfieSong[] songs() {
      return this.variant == CompanionVariant.FRENNI
         ? new BonfieSong[]{BonfieSong.SONG_4, BonfieSong.SONG_5, BonfieSong.SONG_24}
         : new BonfieSong[]{BonfieSong.SONG_24};
   }

   @Override
   public String[] sniperModuleLinePool() {
      return switch (this.variant) {
         case CELESTIA -> new String[]{"bonfie.module.sniper.celestia.1", "bonfie.module.sniper.celestia.2", "bonfie.module.sniper.celestia.3"};
         case NYX, SKELLIGA, KABOOM -> new String[]{
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".module.sniper">(this.variant.getId())
         };
         case FEMMI -> new String[]{"bonfie.module.sniper.femmi.1", "bonfie.module.sniper.femmi.2", "bonfie.module.sniper.femmi.3"};
         case MAKIMA -> new String[]{"bonfie.module.sniper.makima.1", "bonfie.module.sniper.makima.2", "bonfie.module.sniper.makima.3"};
         case BALLORA -> new String[]{"bonfie.module.sniper.ballora.1", "bonfie.module.sniper.ballora.2", "bonfie.module.sniper.ballora.3"};
         case FFREDDY -> new String[]{"bonfie.module.sniper.ffreddy.1", "bonfie.module.sniper.ffreddy.2", "bonfie.module.sniper.ffreddy.3"};
         case FFOXY -> new String[]{"bonfie.module.sniper.ffoxy.1", "bonfie.module.sniper.ffoxy.2", "bonfie.module.sniper.ffoxy.3"};
         case LOLBIT -> new String[]{"bonfie.module.sniper.lolbit.1", "bonfie.module.sniper.lolbit.2", "bonfie.module.sniper.lolbit.3"};
         case TANGLE -> new String[]{"bonfie.module.sniper.tangle.1", "bonfie.module.sniper.tangle.2", "bonfie.module.sniper.tangle.3"};
         case ANKHA -> new String[]{"bonfie.module.sniper.ankha.1", "bonfie.module.sniper.ankha.2", "bonfie.module.sniper.ankha.3"};
         case VILMA -> new String[]{"bonfie.module.sniper.vilma.1", "bonfie.module.sniper.vilma.2", "bonfie.module.sniper.vilma.3"};
         case TSIRA -> new String[]{"bonfie.module.sniper.tsira.1", "bonfie.module.sniper.tsira.2", "bonfie.module.sniper.tsira.3"};
         case ELIZA -> new String[]{"bonfie.module.sniper.eliza.1", "bonfie.module.sniper.eliza.2", "bonfie.module.sniper.eliza.3"};
         case ENNI -> new String[]{"bonfie.module.sniper.enni.1", "bonfie.module.sniper.enni.2", "bonfie.module.sniper.enni.3"};
         case FLUTTERSHY -> new String[]{"bonfie.module.sniper.fluttershy.1", "bonfie.module.sniper.fluttershy.2", "bonfie.module.sniper.fluttershy.3"};
         case RORRE -> new String[]{"bonfie.module.sniper.rorre.1", "bonfie.module.sniper.rorre.2", "bonfie.module.sniper.rorre.3"};
         case FRENNI -> new String[]{"bonfie.module.sniper.frenni.1", "bonfie.module.sniper.frenni.2", "bonfie.module.sniper.frenni.3"};
         case FEXA -> new String[]{"bonfie.module.sniper.fexa.1", "bonfie.module.sniper.fexa.2", "bonfie.module.sniper.fexa.3"};
         case CHIKU -> new String[]{"bonfie.module.sniper.chiku.1", "bonfie.module.sniper.chiku.2", "bonfie.module.sniper.chiku.3"};
         case MARIE -> new String[]{"bonfie.module.sniper.marie.1", "bonfie.module.sniper.marie.2", "bonfie.module.sniper.marie.3"};
         case ELORA -> new String[]{"bonfie.module.sniper.elora.1", "bonfie.module.sniper.elora.2", "bonfie.module.sniper.elora.3"};
         case LUCIA -> new String[]{"bonfie.module.sniper.lucia.1", "bonfie.module.sniper.lucia.2", "bonfie.module.sniper.lucia.3"};
         case MALO -> new String[]{"bonfie.module.sniper.malo.1", "bonfie.module.sniper.malo.2", "bonfie.module.sniper.malo.3"};
         case RENAMON -> new String[]{"bonfie.module.sniper.renamon.1", "bonfie.module.sniper.renamon.2", "bonfie.module.sniper.renamon.3"};
         case ROXY -> new String[]{"bonfie.module.sniper.roxy.1", "bonfie.module.sniper.roxy.2", "bonfie.module.sniper.roxy.3"};
         case MIKO -> new String[]{"bonfie.module.sniper.miko.1", "bonfie.module.sniper.miko.2", "bonfie.module.sniper.miko.3"};
         case NILE -> new String[]{"bonfie.module.sniper.nile.1", "bonfie.module.sniper.nile.2", "bonfie.module.sniper.nile.3"};
         case SAMMY -> new String[]{"bonfie.module.sniper.sammy.1", "bonfie.module.sniper.sammy.2", "bonfie.module.sniper.sammy.3"};
         case POPPI -> new String[]{"bonfie.module.sniper.poppi.1", "bonfie.module.sniper.poppi.2", "bonfie.module.sniper.poppi.3"};
         case ARI -> new String[]{"bonfie.module.sniper.ari.1", "bonfie.module.sniper.ari.2", "bonfie.module.sniper.ari.3"};
         case SIERA -> new String[]{"bonfie.module.sniper.siera.1", "bonfie.module.sniper.siera.2", "bonfie.module.sniper.siera.3"};
         case RUBIE -> new String[]{"bonfie.module.sniper.rubie.1", "bonfie.module.sniper.rubie.2", "bonfie.module.sniper.rubie.3"};
         case GOLDIE -> new String[]{"bonfie.module.sniper.goldie.1", "bonfie.module.sniper.goldie.2", "bonfie.module.sniper.goldie.3"};
      };
   }

   @Override
   public void method_6091(class_243 input) {
      if (this.variant != CompanionVariant.NYX || !this.nyxFlight.travel(input)) {
         super.method_6091(input);
      }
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
      if (this.variant.hasSisterKit() && !this.method_37908().field_9236 && this.giftTick != this.method_37908().method_8510()) {
         zr.onCare(this);
      } else if (this.variant == CompanionVariant.CELESTIA && !this.method_37908().field_9236) {
         if (this.giftTick != this.method_37908().method_8510()) {
            class_1657 var1 = this.method_35057() instanceof class_1657 var2 ? var2 : null;
            this.favor.onCare(this, var1);
         }
      }
   }

   @Override
   public boolean isBeyondRepair() {
      return this.variant == CompanionVariant.VILMA;
   }

   @Override
   public double lyingLift() {
      double var1 = switch (this.variant) {
         case CELESTIA, SAMMY -> 0.034375;
         case NYX -> 0.00571366725;
         case SKELLIGA -> this.getStyle() != GirlStyle.SKELLIGA_NUDE_HANDS && this.getStyle() != GirlStyle.SKELLIGA_NUDE_NO_HANDS
            ? 0.02207462302
            : 0.02327312637;
         case KABOOM -> -0.01482363117;
         case FEMMI -> 0.0052092754;
         case MAKIMA -> -0.048520304;
         case BALLORA, MARIE, RENAMON -> 0.031875;
         default -> 0.0;
         case FFOXY, LOLBIT, TANGLE, ANKHA, ELORA, LUCIA, MALO, ROXY -> 0.07125;
         case ELIZA -> 0.05125;
         case ENNI -> 0.029375;
         case FLUTTERSHY, RORRE -> -0.04625;
         case FEXA -> 0.18875;
         case POPPI -> -0.096875;
         case ARI -> (this.getStyle() == GirlStyle.ARI_FULL_NUDE ? -0.0612368 : (this.getStyle() == GirlStyle.ARI_NUDE ? -0.3612368 : -0.2317372)) / 16.0;
         case SIERA -> -0.10348889375;
         case RUBIE -> 0.07875;
      };
      String var3 = this.getStyle().getId();

      return var1 + switch (var3) {
         case "starbucks" -> this.variant == CompanionVariant.CHIKU ? 0.020625 : 0.0;
         case "marine" -> this.variant == CompanionVariant.FEXA ? 0.008125 : 0.0;
         case "dushka_v2" -> this.variant == CompanionVariant.MIKO ? 0.048125 : 0.0;
         default -> 0.0;
      };
   }

   @Override
   public float modelScale() {
      return this.variant == CompanionVariant.SAMMY
         ? 0.8925F
         : (
            this.variant == CompanionVariant.POPPI
               ? 0.805F
               : (
                  this.variant != CompanionVariant.CELESTIA
                        && this.variant != CompanionVariant.NYX
                        && this.variant != CompanionVariant.SKELLIGA
                        && this.variant != CompanionVariant.KABOOM
                     ? 1.0F
                     : 0.8925F
               )
         );
   }

   public class_2338 getBirthHouse() {
      return this.birthHouse;
   }

   public class_243 nyxFlightCameraFrom() {
      Vector3f var1 = (Vector3f)this.field_6011.method_12789(NYX_CAMERA_FROM);
      return new class_243(var1.x(), var1.y(), var1.z());
   }

   @Override
   protected String[] giftLinePool(th tier) {
      return switch (this.variant) {
         case CELESTIA -> xQ.gifts(tier);
         case NYX, SKELLIGA, KABOOM -> yS.gifts(this.variant.getId(), tier);
         case FEMMI -> yk.gifts(tier);
         case MAKIMA -> yG.gifts(tier);
         case BALLORA -> xM.gifts(tier);
         case FFREDDY -> yr.gifts(tier);
         case FFOXY -> yn.gifts(tier);
         case LOLBIT -> yD.gifts(tier);
         case TANGLE -> zM.gifts(tier);
         case ANKHA -> xC.gifts(tier);
         case VILMA -> zR.gifts(tier);
         case TSIRA -> zO.gifts(tier);
         case ELIZA -> yd.gifts(tier);
         case ENNI -> yi.gifts(tier);
         case FLUTTERSHY -> yt.gifts(tier);
         case RORRE -> zk.gifts(tier);
         case FRENNI -> {
            switch (tier) {
               case FLOWER:
                  yield new String[]{
                     "bonfie.companion_girl_entity.224",
                     "bonfie.companion_girl_entity.225",
                     "bonfie.companion_girl_entity.226",
                     "bonfie.companion_girl_entity.227"
                  };
               case EMERALD:
                  yield new String[]{"bonfie.companion_girl_entity.228", "bonfie.companion_girl_entity.229", "bonfie.companion_girl_entity.230"};
               case DIAMOND:
                  yield new String[]{"bonfie.companion_girl_entity.231", "bonfie.companion_girl_entity.232", "bonfie.companion_girl_entity.233"};
               case NETHERITE:
                  yield new String[]{"bonfie.companion_girl_entity.234", "bonfie.companion_girl_entity.235", "bonfie.companion_girl_entity.236"};
               default:
                  throw new IncompatibleClassChangeError();
            }
         }
         case FEXA -> {
            switch (tier) {
               case FLOWER:
                  yield new String[]{
                     "bonfie.companion_girl_entity.211",
                     "bonfie.companion_girl_entity.212",
                     "bonfie.companion_girl_entity.213",
                     "bonfie.companion_girl_entity.214"
                  };
               case EMERALD:
                  yield new String[]{"bonfie.companion_girl_entity.215", "bonfie.companion_girl_entity.216", "bonfie.companion_girl_entity.217"};
               case DIAMOND:
                  yield new String[]{"bonfie.companion_girl_entity.218", "bonfie.companion_girl_entity.219", "bonfie.companion_girl_entity.220"};
               case NETHERITE:
                  yield new String[]{"bonfie.companion_girl_entity.221", "bonfie.companion_girl_entity.222", "bonfie.companion_girl_entity.223"};
               default:
                  throw new IncompatibleClassChangeError();
            }
         }
         case CHIKU -> {
            switch (tier) {
               case FLOWER:
                  yield new String[]{
                     "bonfie.companion_girl_entity.198",
                     "bonfie.companion_girl_entity.199",
                     "bonfie.companion_girl_entity.200",
                     "bonfie.companion_girl_entity.201"
                  };
               case EMERALD:
                  yield new String[]{"bonfie.companion_girl_entity.202", "bonfie.companion_girl_entity.203", "bonfie.companion_girl_entity.204"};
               case DIAMOND:
                  yield new String[]{"bonfie.companion_girl_entity.205", "bonfie.companion_girl_entity.206", "bonfie.companion_girl_entity.207"};
               case NETHERITE:
                  yield new String[]{"bonfie.companion_girl_entity.208", "bonfie.companion_girl_entity.209", "bonfie.companion_girl_entity.210"};
               default:
                  throw new IncompatibleClassChangeError();
            }
         }
         case MARIE -> {
            switch (tier) {
               case FLOWER:
                  yield new String[]{
                     "bonfie.companion_girl_entity.446",
                     "bonfie.companion_girl_entity.447",
                     "bonfie.companion_girl_entity.448",
                     "bonfie.companion_girl_entity.449"
                  };
               case EMERALD:
                  yield new String[]{"bonfie.companion_girl_entity.450", "bonfie.companion_girl_entity.451", "bonfie.companion_girl_entity.452"};
               case DIAMOND:
                  yield new String[]{"bonfie.companion_girl_entity.453", "bonfie.companion_girl_entity.454", "bonfie.companion_girl_entity.455"};
               case NETHERITE:
                  yield new String[]{"bonfie.companion_girl_entity.456", "bonfie.companion_girl_entity.457", "bonfie.companion_girl_entity.458"};
               default:
                  throw new IncompatibleClassChangeError();
            }
         }
         case ELORA -> yf.gifts(tier);
         case LUCIA -> yE.gifts(tier);
         case MALO -> yH.gifts(tier);
         case RENAMON -> zh.gifts(tier);
         case ROXY -> zl.gifts(tier);
         case MIKO -> yI.gifts(tier);
         case NILE -> yX.gifts(tier);
         case SAMMY -> xW.SAMMY.gifts(tier);
         case POPPI -> xW.POPPI.gifts(tier);
         case ARI -> xE.gifts(tier);
         case SIERA -> zp.gifts(tier);
         case RUBIE -> zm.gifts(tier);
         case GOLDIE -> yB.gifts(tier);
      };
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
      return switch (this.variant) {
         case CELESTIA -> xQ.aa();
         case NYX, SKELLIGA, KABOOM -> yS.aa(this.variant.getId());
         case FEMMI -> yk.aa();
         case MAKIMA -> yG.aa();
         case BALLORA -> xM.aa();
         case FFREDDY -> yr.aa();
         case FFOXY -> yn.aa();
         case LOLBIT -> yD.aa();
         case TANGLE -> zM.aa();
         case ANKHA -> xC.aa();
         case VILMA -> zR.aa();
         case TSIRA -> zO.aa();
         case ELIZA -> yd.aa();
         case ENNI -> yi.aa();
         case FLUTTERSHY -> yt.aa();
         case RORRE -> zk.aa();
         case FRENNI -> new String[]{"bonfie.aa.frenni.1", "bonfie.aa.frenni.2", "bonfie.aa.frenni.3", "bonfie.aa.frenni.4"};
         case FEXA -> new String[]{"bonfie.aa.fexa.1", "bonfie.aa.fexa.2", "bonfie.aa.fexa.3", "bonfie.aa.fexa.4"};
         case CHIKU -> new String[]{"bonfie.aa.chiku.1", "bonfie.aa.chiku.2", "bonfie.aa.chiku.3", "bonfie.aa.chiku.4"};
         case MARIE -> new String[]{"bonfie.aa.marie.1", "bonfie.aa.marie.2", "bonfie.aa.marie.3", "bonfie.aa.marie.4"};
         case ELORA -> yf.aa();
         case LUCIA -> yE.aa();
         case MALO -> yH.aa();
         case RENAMON -> zh.aa();
         case ROXY -> zl.aa();
         case MIKO -> yI.aa();
         case NILE -> yX.aa();
         case SAMMY -> xW.SAMMY.aa();
         case POPPI -> xW.POPPI.aa();
         case ARI -> xE.aa();
         case SIERA -> zp.aa();
         case RUBIE -> zm.aa();
         case GOLDIE -> yB.aa();
      };
   }

   public yP mobGirlsState() {
      return this.mobGirlsState;
   }

   @Override
   public float getEyelidLowerCloseY() {
      return this.variant.getEyelidLowerCloseY();
   }

   public xY(class_1299<? extends class_1321> entityType, class_1937 world, CompanionVariant variant) {
      super(entityType, world);
      this.nyxFlight = new FD(this);
      this.herdPulse = 20;
      this.hasEnderChest = false;
      this.hasEnchantTable = false;
      this.hasSmoker = false;
      this.silkTouch = false;
      this.hasDiamondChest = false;
      this.hasNetheriteChest = false;
      this.hasDiamondSword = false;
      this.hasNetheriteSword = false;
      this.hasBrewingStand = false;
      this.hasBell = false;
      this.hasGrindstone = false;
      this.ringHintReadyTick = 0;
      this.favor = new xO();
      this.sisterScale = new zu();
      this.giftTick = Long.MIN_VALUE;
      this.poppiRemote = new class_2499();
      this.variant = variantx;
      this.method_18382();
      this.setGlowingHearts(variantx == CompanionVariant.MARIE);
   }

   @Override
   protected String[] petLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.petByFavor(this.favor.tier());
         case NYX, SKELLIGA, KABOOM -> yS.pet(this.variant.getId());
         case FEMMI -> yk.pet();
         case MAKIMA -> yG.pet();
         case BALLORA -> xM.pet();
         case FFREDDY -> yr.pet();
         case FFOXY -> yn.pet();
         case LOLBIT -> yD.pet();
         case TANGLE -> zM.pet();
         case ANKHA -> xC.pet();
         case VILMA -> zR.pet();
         case TSIRA -> zO.pet();
         case ELIZA -> yd.pet();
         case ENNI -> yi.pet();
         case FLUTTERSHY -> yt.pet();
         case RORRE -> zk.pet();
         case FRENNI -> new String[]{
            "bonfie.companion_girl_entity.247",
            "bonfie.companion_girl_entity.248",
            "bonfie.companion_girl_entity.249",
            "bonfie.companion_girl_entity.250",
            "bonfie.companion_girl_entity.251"
         };
         case FEXA -> new String[]{
            "bonfie.companion_girl_entity.242",
            "bonfie.companion_girl_entity.243",
            "bonfie.companion_girl_entity.244",
            "bonfie.companion_girl_entity.245",
            "bonfie.companion_girl_entity.246"
         };
         case CHIKU -> new String[]{
            "bonfie.companion_girl_entity.237",
            "bonfie.companion_girl_entity.238",
            "bonfie.companion_girl_entity.239",
            "bonfie.companion_girl_entity.240",
            "bonfie.companion_girl_entity.241"
         };
         case MARIE -> new String[]{
            "bonfie.companion_girl_entity.459",
            "bonfie.companion_girl_entity.460",
            "bonfie.companion_girl_entity.461",
            "bonfie.companion_girl_entity.462",
            "bonfie.companion_girl_entity.463"
         };
         case ELORA -> yf.pet();
         case LUCIA -> yE.pet();
         case MALO -> yH.pet();
         case RENAMON -> zh.pet();
         case ROXY -> zl.pet();
         case MIKO -> yI.pet();
         case NILE -> yX.pet();
         case SAMMY -> xW.SAMMY.pet();
         case POPPI -> xW.POPPI.pet();
         case ARI -> xE.pet();
         case SIERA -> zp.pet();
         case RUBIE -> zm.pet();
         case GOLDIE -> yB.pet();
      };
   }

   @Override
   public String[] chatterPool(String kind) {
      return switch (this.variant) {
         case CELESTIA -> "idle".equals(kind) ? xQ.idleByFavor(this.favor.tier()) : xQ.chatter(kind);
         case NYX, SKELLIGA, KABOOM -> yS.chatter(this.variant.getId(), kind);
         case FEMMI -> yk.chatter(kind);
         case MAKIMA -> yG.chatter(kind);
         case BALLORA -> "idle".equals(kind) ? concat(xM.chatter(kind), xM.idleByTier(this.sisterScale.tier())) : xM.chatter(kind);
         case FFREDDY -> "idle".equals(kind) ? concat(yr.chatter(kind), yr.idleByTier(this.sisterScale.tier())) : yr.chatter(kind);
         case FFOXY -> "idle".equals(kind) ? concat(yn.chatter(kind), yn.idleByTier(this.sisterScale.tier())) : yn.chatter(kind);
         case LOLBIT -> "idle".equals(kind) ? concat(yD.chatter(kind), yD.idleByTier(this.sisterScale.tier())) : yD.chatter(kind);
         case TANGLE -> "idle".equals(kind) ? concat(zM.chatter(kind), concat(zM.buttonIdle(), zM.mannerFidget())) : zM.chatter(kind);
         case ANKHA -> "idle".equals(kind) ? concat(xC.chatter(kind), xC.idleByTier(this.sisterScale.tier())) : xC.chatter(kind);
         case VILMA -> "idle".equals(kind) ? concat(zR.chatter(kind), zR.idleByTier(this.sisterScale.tier())) : zR.chatter(kind);
         case TSIRA -> "idle".equals(kind) ? concat(zO.chatter(kind), zO.idleByTier(this.sisterScale.tier())) : zO.chatter(kind);
         case ELIZA -> "idle".equals(kind) ? concat(yd.chatter(kind), yd.idleByTier(this.sisterScale.tier())) : yd.chatter(kind);
         case ENNI -> "idle".equals(kind) ? concat(yi.chatter(kind), yi.idleByTier(this.sisterScale.tier())) : yi.chatter(kind);
         case FLUTTERSHY -> "idle".equals(kind) ? concat(yt.chatter(kind), yt.idleByTier(this.sisterScale.tier())) : yt.chatter(kind);
         case RORRE -> "idle".equals(kind) ? concat(zk.chatter(kind), zk.idleByTier(this.sisterScale.tier())) : zk.chatter(kind);
         case FRENNI -> {
            switch (kind) {
               case "miss":
                  yield new String[]{
                     "bonfie.companion_girl_entity.80", "bonfie.companion_girl_entity.81", "bonfie.companion_girl_entity.82", "bonfie.companion_girl_entity.83"
                  };
               case "return":
                  yield new String[]{"bonfie.companion_girl_entity.84", "bonfie.companion_girl_entity.85", "bonfie.companion_girl_entity.86"};
               case "idle":
                  yield new String[]{"bonfie.companion_girl_entity.87", "bonfie.companion_girl_entity.88", "bonfie.companion_girl_entity.89"};
               case "rain":
                  yield new String[]{"bonfie.companion_girl_entity.90", "bonfie.companion_girl_entity.91", "bonfie.companion_girl_entity.92"};
               case "thunder":
                  yield new String[]{"bonfie.companion_girl_entity.93", "bonfie.companion_girl_entity.94"};
               case "night":
                  yield new String[]{"bonfie.companion_girl_entity.95", "bonfie.companion_girl_entity.96", "bonfie.companion_girl_entity.97"};
               case "morning":
                  yield new String[]{"bonfie.companion_girl_entity.98", "bonfie.companion_girl_entity.99"};
               case "low_mood":
                  yield new String[]{"bonfie.companion_girl_entity.100", "bonfie.companion_girl_entity.101"};
               case "happy":
                  yield new String[]{"bonfie.companion_girl_entity.102", "bonfie.companion_girl_entity.103"};
               case "guard":
                  yield new String[]{"bonfie.companion_girl_entity.104", "bonfie.companion_girl_entity.105"};
               case "caretaker":
                  yield new String[]{"bonfie.companion_girl_entity.106", "bonfie.companion_girl_entity.107"};
               case "wander":
                  yield new String[]{"bonfie.companion_girl_entity.108", "bonfie.companion_girl_entity.109"};
               case "gather":
                  yield new String[]{"bonfie.companion_girl_entity.110", "bonfie.companion_girl_entity.111"};
               case "follow":
                  yield new String[]{
                     "bonfie.companion_girl_entity.112",
                     "bonfie.companion_girl_entity.113",
                     "bonfie.follow.frenni.1",
                     "bonfie.follow.frenni.2",
                     "bonfie.follow.frenni.3",
                     "bonfie.follow.frenni.4",
                     "bonfie.follow.frenni.5",
                     "bonfie.follow.frenni.6",
                     "bonfie.follow.frenni.7",
                     "bonfie.follow.frenni.8",
                     "bonfie.follow.frenni.9",
                     "bonfie.follow.frenni.10",
                     "bonfie.follow.frenni.11",
                     "bonfie.follow.frenni.12",
                     "bonfie.follow.frenni.13",
                     "bonfie.follow.frenni.14",
                     "bonfie.follow.frenni.15",
                     "bonfie.follow.frenni.16",
                     "bonfie.follow.frenni.17",
                     "bonfie.follow.frenni.18",
                     "bonfie.follow.frenni.19",
                     "bonfie.follow.frenni.20",
                     "bonfie.follow.frenni.21",
                     "bonfie.follow.frenni.22",
                     "bonfie.follow.frenni.23",
                     "bonfie.follow.frenni.24",
                     "bonfie.follow.frenni.25",
                     "bonfie.follow.frenni.26",
                     "bonfie.follow.frenni.27",
                     "bonfie.follow.frenni.28",
                     "bonfie.follow.frenni.29",
                     "bonfie.follow.frenni.30"
                  };
               case "heal_concern":
                  yield new String[]{"bonfie.companion_girl_entity.114", "bonfie.companion_girl_entity.115"};
               case "mob":
                  yield new String[]{"bonfie.companion_girl_entity.116", "bonfie.companion_girl_entity.117"};
               default:
                  yield null;
            }
         }
         case FEXA -> {
            switch (kind) {
               case "miss":
                  yield new String[]{
                     "bonfie.companion_girl_entity.42", "bonfie.companion_girl_entity.43", "bonfie.companion_girl_entity.44", "bonfie.companion_girl_entity.45"
                  };
               case "return":
                  yield new String[]{"bonfie.companion_girl_entity.46", "bonfie.companion_girl_entity.47", "bonfie.companion_girl_entity.48"};
               case "idle":
                  yield new String[]{"bonfie.companion_girl_entity.49", "bonfie.companion_girl_entity.50", "bonfie.companion_girl_entity.51"};
               case "rain":
                  yield new String[]{"bonfie.companion_girl_entity.52", "bonfie.companion_girl_entity.53", "bonfie.companion_girl_entity.54"};
               case "thunder":
                  yield new String[]{"bonfie.companion_girl_entity.55", "bonfie.companion_girl_entity.56"};
               case "night":
                  yield new String[]{"bonfie.companion_girl_entity.57", "bonfie.companion_girl_entity.58", "bonfie.companion_girl_entity.59"};
               case "morning":
                  yield new String[]{"bonfie.companion_girl_entity.60", "bonfie.companion_girl_entity.61"};
               case "low_mood":
                  yield new String[]{"bonfie.companion_girl_entity.62", "bonfie.companion_girl_entity.63"};
               case "happy":
                  yield new String[]{"bonfie.companion_girl_entity.64", "bonfie.companion_girl_entity.65"};
               case "guard":
                  yield new String[]{"bonfie.companion_girl_entity.66", "bonfie.companion_girl_entity.67"};
               case "caretaker":
                  yield new String[]{"bonfie.companion_girl_entity.68", "bonfie.companion_girl_entity.69"};
               case "wander":
                  yield new String[]{"bonfie.companion_girl_entity.70", "bonfie.companion_girl_entity.71"};
               case "gather":
                  yield new String[]{"bonfie.companion_girl_entity.72", "bonfie.companion_girl_entity.73"};
               case "follow":
                  yield new String[]{
                     "bonfie.companion_girl_entity.74",
                     "bonfie.companion_girl_entity.75",
                     "bonfie.follow.fexa.1",
                     "bonfie.follow.fexa.2",
                     "bonfie.follow.fexa.3",
                     "bonfie.follow.fexa.4",
                     "bonfie.follow.fexa.5",
                     "bonfie.follow.fexa.6",
                     "bonfie.follow.fexa.7",
                     "bonfie.follow.fexa.8",
                     "bonfie.follow.fexa.9",
                     "bonfie.follow.fexa.10",
                     "bonfie.follow.fexa.11",
                     "bonfie.follow.fexa.12",
                     "bonfie.follow.fexa.13",
                     "bonfie.follow.fexa.14",
                     "bonfie.follow.fexa.15",
                     "bonfie.follow.fexa.16",
                     "bonfie.follow.fexa.17",
                     "bonfie.follow.fexa.18",
                     "bonfie.follow.fexa.19",
                     "bonfie.follow.fexa.20",
                     "bonfie.follow.fexa.21",
                     "bonfie.follow.fexa.22",
                     "bonfie.follow.fexa.23",
                     "bonfie.follow.fexa.24",
                     "bonfie.follow.fexa.25",
                     "bonfie.follow.fexa.26",
                     "bonfie.follow.fexa.27",
                     "bonfie.follow.fexa.28",
                     "bonfie.follow.fexa.29",
                     "bonfie.follow.fexa.30"
                  };
               case "heal_concern":
                  yield new String[]{"bonfie.companion_girl_entity.76", "bonfie.companion_girl_entity.77"};
               case "mob":
                  yield new String[]{"bonfie.companion_girl_entity.78", "bonfie.companion_girl_entity.79"};
               default:
                  yield null;
            }
         }
         case CHIKU -> {
            switch (kind) {
               case "miss":
                  yield new String[]{
                     "bonfie.companion_girl_entity.4", "bonfie.companion_girl_entity.5", "bonfie.companion_girl_entity.6", "bonfie.companion_girl_entity.7"
                  };
               case "return":
                  yield new String[]{"bonfie.companion_girl_entity.8", "bonfie.companion_girl_entity.9", "bonfie.companion_girl_entity.10"};
               case "idle":
                  yield new String[]{"bonfie.companion_girl_entity.11", "bonfie.companion_girl_entity.12", "bonfie.companion_girl_entity.13"};
               case "rain":
                  yield new String[]{"bonfie.companion_girl_entity.14", "bonfie.companion_girl_entity.15", "bonfie.companion_girl_entity.16"};
               case "thunder":
                  yield new String[]{"bonfie.companion_girl_entity.17", "bonfie.companion_girl_entity.18"};
               case "night":
                  yield new String[]{"bonfie.companion_girl_entity.19", "bonfie.companion_girl_entity.20", "bonfie.companion_girl_entity.21"};
               case "morning":
                  yield new String[]{"bonfie.companion_girl_entity.22", "bonfie.companion_girl_entity.23"};
               case "low_mood":
                  yield new String[]{"bonfie.companion_girl_entity.24", "bonfie.companion_girl_entity.25"};
               case "happy":
                  yield new String[]{"bonfie.companion_girl_entity.26", "bonfie.companion_girl_entity.27"};
               case "guard":
                  yield new String[]{"bonfie.companion_girl_entity.28", "bonfie.companion_girl_entity.29"};
               case "caretaker":
                  yield new String[]{"bonfie.companion_girl_entity.30", "bonfie.companion_girl_entity.31"};
               case "wander":
                  yield new String[]{"bonfie.companion_girl_entity.32", "bonfie.companion_girl_entity.33"};
               case "gather":
                  yield new String[]{"bonfie.companion_girl_entity.34", "bonfie.companion_girl_entity.35"};
               case "follow":
                  yield new String[]{
                     "bonfie.companion_girl_entity.36",
                     "bonfie.companion_girl_entity.37",
                     "bonfie.follow.chiku.1",
                     "bonfie.follow.chiku.2",
                     "bonfie.follow.chiku.3",
                     "bonfie.follow.chiku.4",
                     "bonfie.follow.chiku.5",
                     "bonfie.follow.chiku.6",
                     "bonfie.follow.chiku.7",
                     "bonfie.follow.chiku.8",
                     "bonfie.follow.chiku.9",
                     "bonfie.follow.chiku.10",
                     "bonfie.follow.chiku.11",
                     "bonfie.follow.chiku.12",
                     "bonfie.follow.chiku.13",
                     "bonfie.follow.chiku.14",
                     "bonfie.follow.chiku.15",
                     "bonfie.follow.chiku.16",
                     "bonfie.follow.chiku.17",
                     "bonfie.follow.chiku.18",
                     "bonfie.follow.chiku.19",
                     "bonfie.follow.chiku.20",
                     "bonfie.follow.chiku.21",
                     "bonfie.follow.chiku.22",
                     "bonfie.follow.chiku.23",
                     "bonfie.follow.chiku.24",
                     "bonfie.follow.chiku.25",
                     "bonfie.follow.chiku.26",
                     "bonfie.follow.chiku.27",
                     "bonfie.follow.chiku.28",
                     "bonfie.follow.chiku.29",
                     "bonfie.follow.chiku.30"
                  };
               case "heal_concern":
                  yield new String[]{"bonfie.companion_girl_entity.38", "bonfie.companion_girl_entity.39"};
               case "mob":
                  yield new String[]{"bonfie.companion_girl_entity.40", "bonfie.companion_girl_entity.41"};
               default:
                  yield null;
            }
         }
         case MARIE -> {
            switch (kind) {
               case "miss":
                  yield new String[]{
                     "bonfie.companion_girl_entity.385",
                     "bonfie.companion_girl_entity.386",
                     "bonfie.companion_girl_entity.387",
                     "bonfie.companion_girl_entity.388"
                  };
               case "return":
                  yield new String[]{"bonfie.companion_girl_entity.389", "bonfie.companion_girl_entity.390", "bonfie.companion_girl_entity.391"};
               case "idle":
                  yield new String[]{"bonfie.companion_girl_entity.392", "bonfie.companion_girl_entity.393", "bonfie.companion_girl_entity.394"};
               case "rain":
                  yield new String[]{"bonfie.companion_girl_entity.395", "bonfie.companion_girl_entity.396", "bonfie.companion_girl_entity.397"};
               case "thunder":
                  yield new String[]{"bonfie.companion_girl_entity.398", "bonfie.companion_girl_entity.399"};
               case "night":
                  yield new String[]{"bonfie.companion_girl_entity.400", "bonfie.companion_girl_entity.401", "bonfie.companion_girl_entity.402"};
               case "morning":
                  yield new String[]{"bonfie.companion_girl_entity.403", "bonfie.companion_girl_entity.404"};
               case "low_mood":
                  yield new String[]{"bonfie.companion_girl_entity.405", "bonfie.companion_girl_entity.406"};
               case "happy":
                  yield new String[]{"bonfie.companion_girl_entity.407", "bonfie.companion_girl_entity.408"};
               case "guard":
                  yield new String[]{"bonfie.companion_girl_entity.409", "bonfie.companion_girl_entity.410"};
               case "caretaker":
                  yield new String[]{"bonfie.companion_girl_entity.411", "bonfie.companion_girl_entity.412"};
               case "wander":
                  yield new String[]{"bonfie.companion_girl_entity.413", "bonfie.companion_girl_entity.414"};
               case "gather":
                  yield new String[]{"bonfie.companion_girl_entity.415", "bonfie.companion_girl_entity.416"};
               case "follow":
                  yield new String[]{
                     "bonfie.companion_girl_entity.417",
                     "bonfie.companion_girl_entity.418",
                     "bonfie.follow.marie.1",
                     "bonfie.follow.marie.2",
                     "bonfie.follow.marie.3",
                     "bonfie.follow.marie.4",
                     "bonfie.follow.marie.5",
                     "bonfie.follow.marie.6",
                     "bonfie.follow.marie.7",
                     "bonfie.follow.marie.8",
                     "bonfie.follow.marie.9",
                     "bonfie.follow.marie.10",
                     "bonfie.follow.marie.11",
                     "bonfie.follow.marie.12",
                     "bonfie.follow.marie.13",
                     "bonfie.follow.marie.14",
                     "bonfie.follow.marie.15",
                     "bonfie.follow.marie.16",
                     "bonfie.follow.marie.17",
                     "bonfie.follow.marie.18",
                     "bonfie.follow.marie.19",
                     "bonfie.follow.marie.20",
                     "bonfie.follow.marie.21",
                     "bonfie.follow.marie.22",
                     "bonfie.follow.marie.23",
                     "bonfie.follow.marie.24",
                     "bonfie.follow.marie.25",
                     "bonfie.follow.marie.26",
                     "bonfie.follow.marie.27",
                     "bonfie.follow.marie.28",
                     "bonfie.follow.marie.29",
                     "bonfie.follow.marie.30"
                  };
               case "heal_concern":
                  yield new String[]{"bonfie.companion_girl_entity.419", "bonfie.companion_girl_entity.420"};
               case "mob":
                  yield new String[]{"bonfie.companion_girl_entity.421", "bonfie.companion_girl_entity.422"};
               default:
                  yield null;
            }
         }
         case ELORA -> yf.chatter(kind);
         case LUCIA -> yE.chatter(kind);
         case MALO -> yH.chatter(kind);
         case RENAMON -> zh.chatter(kind);
         case ROXY -> zl.chatter(kind);
         case MIKO -> yI.chatter(kind);
         case NILE -> yX.chatter(kind);
         case SAMMY -> xW.SAMMY.chatter(kind);
         case POPPI -> xW.POPPI.chatter(kind);
         case ARI -> xE.chatter(kind);
         case SIERA -> zp.chatter(kind);
         case RUBIE -> zm.chatter(kind);
         case GOLDIE -> yB.chatter(kind);
      };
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
         case FEMMI -> -0.187425;
         case MAKIMA -> 0.04687512;
         case SIERA -> -0.196;
         case RUBIE -> 0.447;
         default -> 0.0;
      };
   }

   @Override
   public boolean hasEndlessCharge() {
      return this.variant != null && this.variant.hasEndlessCharge();
   }

   @Override
   public boolean hasBrowBones() {
      return this.variant == CompanionVariant.FRENNI
         || this.variant == CompanionVariant.ARI
         || this.variant == CompanionVariant.MAKIMA
         || this.variant == CompanionVariant.FEMMI
         || this.variant.isMobGirl();
   }

   @Override
   public String wakeHugLine() {
      return this.variant.name().toLowerCase(Locale.ROOT) + (1 + this.method_6051().method_43048(3));
   }

   public void setNyxFlightState(int phase) {
      if (!this.method_37908().field_9236) {
         byte var2 = (byte)Math.max(0, Math.min(10, phase));
         if (FD.animationPhase(var2) != FD.animationPhase(this.nyxFlightState())) {
            class_243 var3 = FD.cameraOffset(this, this.method_37908().method_8510());
            this.field_6011.method_12778(NYX_CAMERA_FROM, new Vector3f((float)var3.field_1352, (float)var3.field_1351, (float)var3.field_1350));
            class_243 var4 = FD.mouthOffset(this, this.method_37908().method_8510());
            this.field_6011.method_12778(NYX_MOUTH_FROM, new Vector3f((float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350));
            this.field_6011.method_12778(NYX_FLIGHT_STARTED, this.method_37908().method_8510());
         }

         this.field_6011.method_12778(NYX_FLIGHT_STATE, var2);
      }
   }

   @Override
   public String[] rideFireLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.rideFire();
         case NYX, SKELLIGA, KABOOM -> yS.rideFire(this.variant.getId());
         case FEMMI -> yk.rideFire();
         case MAKIMA -> yG.rideFire();
         case BALLORA -> xM.rideFire();
         case FFREDDY -> yr.rideFire();
         case FFOXY -> yn.rideFire();
         case LOLBIT -> yD.rideFire();
         case TANGLE -> zM.rideFire();
         case ANKHA -> xC.rideFire();
         case VILMA -> zR.rideFire();
         case TSIRA -> zO.rideFire();
         case ELIZA -> yd.rideFire();
         case ENNI -> yi.rideFire();
         case FLUTTERSHY -> yt.rideFire();
         case RORRE -> zk.rideFire();
         case FRENNI -> RIDE_FIRE_FRENNI;
         case FEXA -> RIDE_FIRE_FEXA;
         case CHIKU -> RIDE_FIRE_CHIKU;
         case MARIE -> RIDE_FIRE_MARIE;
         case ELORA -> yf.rideFire();
         case LUCIA -> yE.rideFire();
         case MALO -> yH.rideFire();
         case RENAMON -> zh.rideFire();
         case ROXY -> zl.rideFire();
         case MIKO -> yI.rideFire();
         case NILE -> yX.rideFire();
         case SAMMY -> xW.SAMMY.rideFire();
         case POPPI -> xW.POPPI.rideFire();
         case ARI -> xE.rideFire();
         case SIERA -> zp.rideFire();
         case RUBIE -> zm.rideFire();
         case GOLDIE -> yB.rideFire();
      };
   }

   @Override
   protected void method_5865(class_1297 passenger, class_4738 updater) {
      if (this.variant == CompanionVariant.NYX && !this.isCarryingInArms() && this.method_5626(passenger)) {
         FD.placePassenger(this, passenger, updater);
      } else {
         super.method_5865(passenger, updater);
      }
   }

   public boolean hasSmoker() {
      return this.hasSmoker;
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (this.variant.isMobGirl()) {
         this.mobGirlsState.read(nbt);
      }

      if (this.variant == CompanionVariant.NYX) {
         this.nyxFlight.read(nbt);
      }

      xI.syncSieraHealth(this);
      if (this.variant == CompanionVariant.ARI || this.variant == CompanionVariant.SIERA) {
         this.ariSieraState.read(nbt);
      }

      this.setFaceHeldOpen(nbt.method_10577("BonfieFaceOpen") && zs.has(this));
      String var2 = nbt.method_10558("BonfieFacePin");
      this.setPinnedFaceAct(zs.has(this) && zt.lengthTicks(this.girlAssetId(), var2) > 0 ? var2 : "");
      if (this.variant == CompanionVariant.CELESTIA) {
         this.favor.read(nbt);
      }

      if (this.variant.hasSisterKit()) {
         this.sisterScale.read(nbt);
      }

      int[] var3 = nbt.method_10561("GirlBirthHouse");
      this.birthHouse = var3.length == 3 ? new class_2338(var3[0], var3[1], var3[2]) : null;
      this.hasEnderChest = nbt.method_10577("GirlEnderChest");
      this.hasEnchantTable = nbt.method_10577("GirlEnchantTable");
      this.hasSmoker = nbt.method_10577("GirlSmoker");
      this.silkTouch = nbt.method_10577("GirlSilkTouch");
      this.hasDiamondChest = nbt.method_10577("GirlDiamondChest");
      this.hasNetheriteChest = nbt.method_10577("GirlNetheriteChest");
      this.hasDiamondSword = nbt.method_10577("GirlDiamondSword");
      this.hasNetheriteSword = nbt.method_10577("GirlNetheriteSword");
      this.hasBrewingStand = nbt.method_10577("GirlBrewingStand");
      this.hasBell = nbt.method_10577("GirlBell");
      this.hasGrindstone = nbt.method_10577("GirlGrindstone");
      this.poppiRemote.clear();
      this.poppiRemote.addAll(nbt.method_10554("PoppiRemote", 10));
      this.applyFexaGiftBonuses();
   }

   @Override
   public String taskRefuseLine() {
      return this.pickFrom(switch (this.variant) {
         case CELESTIA -> xQ.taskRefuse();
         case NYX, SKELLIGA, KABOOM -> yS.taskRefuse(this.variant.getId());
         case FEMMI -> yk.taskRefuse();
         case MAKIMA -> yG.taskRefuse();
         case BALLORA -> xM.taskRefuse();
         case FFREDDY -> yr.taskRefuse();
         case FFOXY -> yn.taskRefuse();
         case LOLBIT -> yD.taskRefuse();
         case TANGLE -> zM.taskRefuse();
         case ANKHA -> xC.taskRefuse();
         case VILMA -> zR.taskRefuse();
         case TSIRA -> zO.taskRefuse();
         case ELIZA -> yd.taskRefuse();
         case ENNI -> yi.taskRefuse();
         case FLUTTERSHY -> yt.taskRefuse();
         case RORRE -> zk.taskRefuse();
         case FRENNI -> new String[]{"bonfie.companion_girl_entity.375", "bonfie.companion_girl_entity.376", "bonfie.companion_girl_entity.377"};
         case FEXA -> new String[]{"bonfie.companion_girl_entity.372", "bonfie.companion_girl_entity.373", "bonfie.companion_girl_entity.374"};
         case CHIKU -> new String[]{"bonfie.companion_girl_entity.369", "bonfie.companion_girl_entity.370", "bonfie.companion_girl_entity.371"};
         case MARIE -> new String[]{"bonfie.companion_girl_entity.503", "bonfie.companion_girl_entity.504", "bonfie.companion_girl_entity.505"};
         case ELORA -> yf.taskRefuse();
         case LUCIA -> yE.taskRefuse();
         case MALO -> yH.taskRefuse();
         case RENAMON -> zh.taskRefuse();
         case ROXY -> zl.taskRefuse();
         case MIKO -> yI.taskRefuse();
         case NILE -> yX.taskRefuse();
         case SAMMY -> xW.SAMMY.taskRefuse();
         case POPPI -> xW.POPPI.taskRefuse();
         case ARI -> xE.taskRefuse();
         case SIERA -> zp.taskRefuse();
         case RUBIE -> zm.taskRefuse();
         case GOLDIE -> yB.taskRefuse();
      });
   }

   @Override
   protected String[] reactorLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.reactor();
         case NYX, SKELLIGA, KABOOM -> yS.reactor(this.variant.getId());
         case FEMMI -> yk.reactor();
         case MAKIMA -> yG.reactor();
         case BALLORA -> xM.reactor();
         case FFREDDY -> yr.reactor();
         case FFOXY -> yn.reactor();
         case LOLBIT -> yD.reactor();
         case TANGLE -> zM.reactor();
         case ANKHA -> xC.reactor();
         case VILMA -> zR.reactor();
         case TSIRA -> zO.reactor();
         case ELIZA -> yd.reactor();
         case ENNI -> yi.reactor();
         case FLUTTERSHY -> yt.reactor();
         case RORRE -> zk.reactor();
         case FRENNI -> new String[]{
            "bonfie.companion_girl_entity.277",
            "bonfie.companion_girl_entity.278",
            "bonfie.companion_girl_entity.279",
            "bonfie.companion_girl_entity.280",
            "bonfie.companion_girl_entity.281"
         };
         case FEXA -> new String[]{
            "bonfie.companion_girl_entity.272",
            "bonfie.companion_girl_entity.273",
            "bonfie.companion_girl_entity.274",
            "bonfie.companion_girl_entity.275",
            "bonfie.companion_girl_entity.276"
         };
         case CHIKU -> new String[]{
            "bonfie.companion_girl_entity.267",
            "bonfie.companion_girl_entity.268",
            "bonfie.companion_girl_entity.269",
            "bonfie.companion_girl_entity.270",
            "bonfie.companion_girl_entity.271"
         };
         case MARIE -> new String[]{
            "bonfie.companion_girl_entity.469",
            "bonfie.companion_girl_entity.470",
            "bonfie.companion_girl_entity.471",
            "bonfie.companion_girl_entity.472",
            "bonfie.companion_girl_entity.473"
         };
         case ELORA -> yf.reactor();
         case LUCIA -> yE.reactor();
         case MALO -> yH.reactor();
         case RENAMON -> zh.reactor();
         case ROXY -> zl.reactor();
         case MIKO -> yI.reactor();
         case NILE -> yX.reactor();
         case SAMMY -> xW.SAMMY.reactor();
         case POPPI -> xW.POPPI.reactor();
         case ARI -> xE.reactor();
         case SIERA -> zp.reactor();
         case RUBIE -> zm.reactor();
         case GOLDIE -> yB.reactor();
      };
   }

   @Override
   public class_124 chatColor() {
      return this.variant.getChatColor();
   }

   @Override
   public int meleeCooldownTicks() {
      return this.variant == CompanionVariant.SKELLIGA
         ? super.meleeCooldownTicks() * 2
         : (this.variant == CompanionVariant.VILMA ? 28 : super.meleeCooldownTicks());
   }

   @Override
   public int cookIntervalTicks() {
      return this.variant == CompanionVariant.CHIKU && this.hasSmoker ? 200 : super.cookIntervalTicks();
   }

   public void setSilkTouch(boolean value) {
      this.silkTouch = value;
   }

   @Override
   public boolean hasEyePatch() {
      return this.variant.hasEyePatch();
   }

   @Override
   protected class_1269 interactUntamed(class_1657 player, class_1268 hand, class_1799 stack, boolean client) {
      if (this.variant != CompanionVariant.RUBIE) {
         return super.interactUntamed(player, hand, stack, client);
      } else if (client) {
         return class_1269.field_5812;
      } else if (stack.method_31574(CH.DEVOTION_RING)) {
         if (!player.method_31549().field_7477) {
            stack.method_7934(1);
         }

         if (player instanceof class_3222 var7) {
            this.sayTo(var7, zm.ringAccept());
         }

         this.activateForOwner(player);
         return class_1269.field_5812;
      } else {
         if (this.field_6012 >= this.ringHintReadyTick && player instanceof class_3222 var5) {
            this.ringHintReadyTick = this.field_6012 + 600;
            this.method_5988().method_6226(player, 30.0F, 30.0F);
            this.requestAction("head_tilt_left");
            String[] var6 = zm.ringAsk();
            this.sayTo(var5, var6[this.method_6051().method_43048(var6.length)]);
         }

         return class_1269.field_5812;
      }
   }

   public xO celestiaFavor() {
      return this.favor;
   }

   @Override
   protected void method_5959() {
      super.method_5959();
      this.field_6201.method_6277(3, new uP(this));
      this.field_6201.method_6277(0, new wa(this));
      this.field_6201.method_6277(0, new ws(this));
      this.field_6201.method_6277(2, new uM(this));
      this.field_6201.method_6277(2, new zG(this));
   }

   @Override
   public void dismantle(class_3222 player) {
      if (this.variant == CompanionVariant.VILMA && !player.method_7337()) {
         zy.start(this, player);
      } else {
         super.dismantle(player);
      }
   }

   public class_243 nyxBreathAim() {
      Vector3f var1 = (Vector3f)this.field_6011.method_12789(NYX_BREATH_AIM);
      return new class_243(var1.x(), var1.y(), var1.z());
   }

   @Override
   public boolean acceptsSpecialGifts() {
      return false;
   }

   @Override
   protected String[] armorLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.armor();
         case NYX, SKELLIGA, KABOOM -> yS.armor(this.variant.getId());
         case FEMMI -> yk.armor();
         case MAKIMA -> yG.armor();
         case BALLORA -> xM.armor();
         case FFREDDY -> yr.armor();
         case FFOXY -> yn.armor();
         case LOLBIT -> yD.armor();
         case TANGLE -> zM.armor();
         case ANKHA -> xC.armor();
         case VILMA -> zR.armor();
         case TSIRA -> zO.armor();
         case ELIZA -> yd.armor();
         case ENNI -> yi.armor();
         case FLUTTERSHY -> yt.armor();
         case RORRE -> zk.armor();
         case FRENNI -> new String[]{
            "bonfie.companion_girl_entity.262",
            "bonfie.companion_girl_entity.263",
            "bonfie.companion_girl_entity.264",
            "bonfie.companion_girl_entity.265",
            "bonfie.companion_girl_entity.266"
         };
         case FEXA -> new String[]{
            "bonfie.companion_girl_entity.257",
            "bonfie.companion_girl_entity.258",
            "bonfie.companion_girl_entity.259",
            "bonfie.companion_girl_entity.260",
            "bonfie.companion_girl_entity.261"
         };
         case CHIKU -> new String[]{
            "bonfie.companion_girl_entity.252",
            "bonfie.companion_girl_entity.253",
            "bonfie.companion_girl_entity.254",
            "bonfie.companion_girl_entity.255",
            "bonfie.companion_girl_entity.256"
         };
         case MARIE -> new String[]{
            "bonfie.companion_girl_entity.464",
            "bonfie.companion_girl_entity.465",
            "bonfie.companion_girl_entity.466",
            "bonfie.companion_girl_entity.467",
            "bonfie.companion_girl_entity.468"
         };
         case ELORA -> yf.armor();
         case LUCIA -> yE.armor();
         case MALO -> yH.armor();
         case RENAMON -> zh.armor();
         case ROXY -> zl.armor();
         case MIKO -> yI.armor();
         case NILE -> yX.armor();
         case SAMMY -> xW.SAMMY.armor();
         case POPPI -> xW.POPPI.armor();
         case ARI -> xE.armor();
         case SIERA -> zp.armor();
         case RUBIE -> zm.armor();
         case GOLDIE -> yB.armor();
      };
   }

   public long nyxFlightStarted() {
      return (Long)this.field_6011.method_12789(NYX_FLIGHT_STARTED);
   }

   public class_243 nyxFlightMouthFrom() {
      Vector3f var1 = (Vector3f)this.field_6011.method_12789(NYX_MOUTH_FROM);
      return new class_243(var1.x(), var1.y(), var1.z());
   }

   @Override
   public String restyleHelpLine(String line) {
      String[] var2 = HELP_RESTYLE.get(line);
      if (var2 == null) {
         return line;
      } else {
         return switch (this.variant) {
            case CELESTIA -> xQ.restyle(line);
            case NYX, SKELLIGA, KABOOM -> yS.restyle(this.variant.getId(), line);
            case FEMMI -> yk.restyle(line);
            case MAKIMA -> yG.restyle(line);
            case BALLORA -> xM.restyle(line);
            case FFREDDY -> yr.restyle(line);
            case FFOXY -> yn.restyle(line);
            case LOLBIT -> yD.restyle(line);
            case TANGLE -> zM.restyle(line);
            case ANKHA -> xC.restyle(line);
            case VILMA -> zR.restyle(line);
            case TSIRA -> zO.restyle(line);
            case ELIZA -> yd.restyle(line);
            case ENNI -> yi.restyle(line);
            case FLUTTERSHY -> yt.restyle(line);
            case RORRE -> zk.restyle(line);
            case FRENNI -> var2[2];
            case FEXA -> var2[1];
            case CHIKU -> var2[0];
            case MARIE -> var2[3];
            case ELORA -> yf.restyle(line);
            case LUCIA -> yE.restyle(line);
            case MALO -> yH.restyle(line);
            case RENAMON -> zh.restyle(line);
            case ROXY -> zl.restyle(line);
            case MIKO -> yI.restyle(line);
            case NILE -> yX.restyle(line);
            case SAMMY -> xW.SAMMY.restyle(line);
            case POPPI -> xW.POPPI.restyle(line);
            case ARI -> xE.restyle(line);
            case SIERA -> zp.restyle(line);
            case RUBIE -> zm.restyle(line);
            case GOLDIE -> yB.restyle(line);
         };
      }
   }

   @Override
   public boolean method_6121(class_1297 target) {
      boolean var2 = super.method_6121(target);
      if (var2 && this.variant.hasSisterKit() && !this.method_37908().field_9236) {
         zr.onAttack(this, target);
      }

      if (var2 && this.variant == CompanionVariant.TANGLE && !this.method_37908().field_9236) {
         zH.onAttack(this, target);
      }

      if (var2 && this.variant.isMobGirl() && !this.method_37908().field_9236) {
         yQ.onMeleeHit(this, target);
      }

      return var2;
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
         case CELESTIA -> xQ.rideInvite();
         case NYX, SKELLIGA, KABOOM -> yS.rideInvite(this.variant.getId());
         case FEMMI -> yk.rideInvite();
         case MAKIMA -> yG.rideInvite();
         case BALLORA -> xM.rideInvite();
         case FFREDDY -> yr.rideInvite();
         case FFOXY -> yn.rideInvite();
         case LOLBIT -> yD.rideInvite();
         case TANGLE -> zM.rideInvite();
         case ANKHA -> xC.rideInvite();
         case VILMA -> zR.rideInvite();
         case TSIRA -> zO.rideInvite();
         case ELIZA -> yd.rideInvite();
         case ENNI -> yi.rideInvite();
         case FLUTTERSHY -> yt.rideInvite();
         case RORRE -> zk.rideInvite();
         case FRENNI -> "bonfie.ride.invite.frenni";
         case FEXA -> "bonfie.ride.invite.fexa";
         case CHIKU -> "bonfie.ride.invite.chiku";
         case MARIE -> "bonfie.ride.invite.marie";
         case ELORA -> yf.rideInvite();
         case LUCIA -> yE.rideInvite();
         case MALO -> yH.rideInvite();
         case RENAMON -> zh.rideInvite();
         case ROXY -> zl.rideInvite();
         case MIKO -> yI.rideInvite();
         case NILE -> yX.rideInvite();
         case SAMMY -> xW.SAMMY.rideInvite();
         case POPPI -> xW.POPPI.rideInvite();
         case ARI -> xE.rideInvite();
         case SIERA -> zp.rideInvite();
         case RUBIE -> zm.rideInvite();
         case GOLDIE -> yB.rideInvite();
      };
   }

   @Override
   public boolean refuseRepair(class_1657 player) {
      if (!this.isBeyondRepair()) {
         return false;
      } else {
         if (!this.method_37908().field_9236) {
            zQ.refuseRepair(this, player);
         }

         return true;
      }
   }

   @Override
   public String[] rideLinePool() {
      return switch (this.variant) {
         case CELESTIA -> xQ.ride();
         case NYX, SKELLIGA, KABOOM -> yS.ride(this.variant.getId());
         case FEMMI -> yk.ride();
         case MAKIMA -> yG.ride();
         case BALLORA -> xM.ride();
         case FFREDDY -> yr.ride();
         case FFOXY -> yn.ride();
         case LOLBIT -> yD.ride();
         case TANGLE -> zM.ride();
         case ANKHA -> xC.ride();
         case VILMA -> zR.ride();
         case TSIRA -> zO.ride();
         case ELIZA -> yd.ride();
         case ENNI -> yi.ride();
         case FLUTTERSHY -> yt.ride();
         case RORRE -> zk.ride();
         case FRENNI -> RIDE_FRENNI;
         case FEXA -> RIDE_FEXA;
         case CHIKU -> RIDE_CHIKU;
         case MARIE -> RIDE_MARIE;
         case ELORA -> yf.ride();
         case LUCIA -> yE.ride();
         case MALO -> yH.ride();
         case RENAMON -> zh.ride();
         case ROXY -> zl.ride();
         case MIKO -> yI.ride();
         case NILE -> yX.ride();
         case SAMMY -> xW.SAMMY.ride();
         case POPPI -> xW.POPPI.ride();
         case ARI -> xE.ride();
         case SIERA -> zp.ride();
         case RUBIE -> zm.ride();
         case GOLDIE -> yB.ride();
      };
   }

   @Override
   public boolean huntCookedFood() {
      return this.variant == CompanionVariant.CHIKU;
   }

   private static String[] concat(String[] a, String[] b) {
      if (a == null) {
         return b;
      } else if (b == null) {
         return a;
      } else {
         String[] var2 = Arrays.copyOf(a, a.length + b.length);
         System.arraycopy(b, 0, var2, a.length, b.length);
         return var2;
      }
   }

   private void applyFexaGiftBonuses() {
      if (this.variant == CompanionVariant.FEXA) {
         double var1 = (this.hasDiamondChest ? 15.0 : 0.0) + (this.hasNetheriteChest ? 25.0 : 0.0);
         double var3 = (this.hasDiamondSword ? 3 : 0) + (this.hasNetheriteSword ? 5 : 0);
         class_1324 var5 = this.method_5996(class_5134.field_23716);
         if (var5 != null) {
            var5.method_6200(HP_BONUS_ID);
            if (var1 > 0.0) {
               var5.method_26837(new class_1322(HP_BONUS_ID, "fexa_chestplate_gift", var1, class_1323.field_6328));
            }

            if (this.method_6032() > this.method_6063()) {
               this.method_6033(this.method_6063());
            }
         }

         class_1324 var6 = this.method_5996(class_5134.field_23721);
         if (var6 != null) {
            var6.method_6200(DMG_BONUS_ID);
            if (var3 > 0.0) {
               var6.method_26837(new class_1322(DMG_BONUS_ID, "fexa_sword_gift", var3, class_1323.field_6328));
            }
         }
      }
   }

   @Override
   protected boolean isFavoriteFactoryGift(class_1799 stack) {
      return stack.method_31574(switch (this.variant) {
         case CELESTIA -> class_1802.field_8477;
         case NYX -> class_1802.field_8634;
         case SKELLIGA -> class_1802.field_8287;
         case KABOOM -> class_1802.field_8054;
         case FEMMI -> class_1802.field_39057;
         case MAKIMA -> class_1802.field_8529;
         case BALLORA -> class_1802.field_27063;
         case FFREDDY -> class_1802.field_17534;
         case FFOXY -> class_1802.field_28410;
         case LOLBIT -> class_1802.field_8537;
         case TANGLE -> class_1802.field_8276;
         case ANKHA -> class_1802.field_8494;
         case VILMA -> class_1802.field_8144;
         case TSIRA -> class_1802.field_8354;
         case ELIZA -> class_1802.field_17534;
         case ENNI -> class_1802.field_8693;
         case FLUTTERSHY -> class_1802.field_8179;
         case RORRE -> class_1802.field_27063;
         case FRENNI -> class_1802.field_8613;
         case FEXA -> class_1802.field_8207;
         case CHIKU -> class_1802.field_8103;
         case MARIE -> class_1802.field_22020;
         case ELORA -> class_1802.field_27069;
         case LUCIA -> class_1802.field_8606;
         case MALO -> class_1802.field_38746;
         case RENAMON -> class_1802.field_20417;
         case ROXY -> class_1802.field_8643;
         case MIKO -> class_1802.field_8529;
         case NILE -> class_1802.field_8494;
         case SAMMY -> class_1802.field_8407;
         case POPPI -> class_1802.field_8793;
         case ARI -> class_1802.field_8479;
         case SIERA -> class_1802.field_8176;
         case RUBIE -> class_1802.field_8071;
         case GOLDIE -> class_1802.field_8601;
      });
   }
}
