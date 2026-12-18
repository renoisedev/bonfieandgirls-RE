package ru.bonfiemod.obf;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;

public abstract class iX extends class_437 {
   static final iV GOLDIE_PALETTE = new iV(-1525469, -7706096, -871625976, -870902771, -10400, -3122, -4218294, -1, 1427246856, -1439027700, "§e◆ %s ◆");
   static final iV FLUTTERSHY_PALETTE = new iV(
      -546608, -4885606, -535097065, -583917525, -339995, -68359, -3628876, -66820, 1431976269, -1432197238, "§d❀ %s ❀"
   );
   private final lw damageEffects;
   private int rowIndex;
   static final iV TANGLE_PALETTE = new iV(-2614422, -7722402, -535491565, -584838370, -18214, -2822, -1920824, -1283, 1430526516, -1433522334, "§f◉ %s ◉");
   static final iV MALO_PALETTE = new iV(-493560, -7716348, -871757302, -870836200, -493560, -726820, -5203320, -1, 1427376644, -1438638064, "§f▣ %s ▣");
   static final iV RUBIE_PALETTE = new iV(-5235666, -9170658, -870708723, -869855212, -1547730, -7986, -3563378, -4124, 1428491794, -1438181857, "§4❣ %s ❣");
   static final iV MAKIMA_PALETTE = new iV(-3908795, -8307664, -870771947, -869588958, -2117776, -4644, -2836822, -1806, 1430070308, -1435617232, "§c◎ %s ◎");
   protected static final int PAD = 8;
   static final iV POPPI_PALETTE = new iV(-1620135, -7259319, -535752166, -584968671, -18770, -5407, -2711380, -2835, 1429674021, -1436079553, "§c◆ %s ◆");
   static final iV ENNI_PALETTE = new iV(-5199672, -11778970, -536147441, -585821412, -2895904, -658184, -5988176, -263428, 1428562483, -1438368421, "§7⚙ %s ⚙");
   protected int headerH;
   protected final int entityId;
   static final iV LUCIA_PALETTE = new iV(
      -9528524, -12098017, -871097842, -870373356, -7356593, -1645874, -4800618, -855838, 1427973650, -1439283681, "§a☘ %s ☘"
   );
   static final iV FFREDDY_PALETTE = new iV(-796169, -5223782, -535556841, -584837590, -18714, -2821, -2574634, -1281, 1430268485, -1433781122, "§d★ %s ★");
   private float motionY;
   static final iV VILMA_PALETTE = new iV(
      -7363750, -11906512, -536146937, -585886195, -4076380, -920597, -7037319, -394506, 1428498712, -1438496469, "§2↺ %s ↺"
   );
   private final long openedAt;
   private int columnRows;
   private float motionX;
   private static final int SCREEN_MARGIN = 4;
   protected int panelTop;
   private final class_2561 heading;
   static final iV FRENNI_PALETTE = new iV(-2519509, -6922212, -870181111, -869261300, -2519509, -9048, -3559802, -1056568, 1428823564, -1437451754, "§6✦ %s ✦");
   private int columnW;
   static final iV ANKHA_PALETTE = new iV(-11702, -13739352, -536474343, -586409681, -533347, -133143, -3822221, -66570, 1427582292, -1440132713, "§e☀ %s ☀");
   private int lastTracked;
   static final iV CELESTIA_PALETTE = new iV(
      -3974158, -9818474, -536016622, -585494236, -1919233, -528897, -4217132, -1793, 1428559928, -1437717394, "§5♛ %s ♛"
   );
   private static final int ROW_H_MIN = 9;
   static final iV ARI_PALETTE = new iV(-11042929, -13347997, -536080104, -585751762, -4859419, -985094, -5980214, -328194, 1429226578, -1438226054, "§b☾ %s ☾");
   static final iV FEXA_PALETTE = new iV(-2079429, -6410456, -870314739, -869265135, -2079429, -18258, -3695981, -993069, 1428951568, -1437065189, "§c⚓ %s ⚓");
   protected static final int ROW_GAP = 3;
   private boolean trackedKnown;
   static final iV SIERA_PALETTE = new iV(
      -9416536, -11979922, -535819240, -585034193, -2638603, -462081, -4545075, -132609, 1430596705, -1436005740, "§5◆ %s ◆"
   );
   private int rowH = 23;
   static final iV BONFIE_PALETTE = new iV(
      -1548902, -4896421, -870443996, -869655757, -1548902, -15648, -4217143, -1452570, 1428429358, -1437979054, "§d❤ %s ❤"
   );
   private int focusHeartbeat;
   static final iV FFOXY_PALETTE = new iV(-36952, -6410398, -535688688, -584969700, -20274, -3850, -2250563, -1797, 1430263848, -1433785771, "§d✧ %s ✧");
   static final iV SAMMY_PALETTE = new iV(-1460388, -8764115, -535556077, -584443623, -667510, -4400, -2772326, -1299, 1429939227, -1435480006, "§6✦ %s ✦");
   static final iV RENAMON_PALETTE = new iV(-8894328, -10995608, -871233002, -870443996, -472984, -2856, -3100528, -1, 1428164648, -1438635952, "§9✦ %s ✦");
   static final iV ELIZA_PALETTE = new iV(-2547654, -7463380, -535493626, -584644596, -878946, -202519, -4166284, -133642, 1430720278, -1434510553, "§c✪ %s ✪");
   static final iV ELORA_PALETTE = new iV(
      -2564638, -7695718, -870901475, -869848013, -2564638, -657673, -3880240, -1512466, 1428433457, -1437969571, "§7✧ %s ✧"
   );
   static final iV TSIRA_PALETTE = new iV(
      -9715894, -13669830, -536408312, -586343152, -5383269, -1181719, -8213391, -525323, 1427584285, -1440063692, "§a☘ %s ☘"
   );
   protected int panelW;
   private static final float MIN_UI_SCALE = 0.55F;
   private final class_2561 subtitle;
   static final iV CHIKU_PALETTE = new iV(-674241, -5670368, -869983476, -869063153, -674241, -5968, -3161964, -660270, 1429086990, -1436925158, "§e✿ %s ✿");
   protected int panelH;
   static final iV MARIE_PALETTE = new iV(
      -4832961, -8771031, -870901734, -870111958, -4832961, -1513236, -5197128, -723722, 1428164883, -1438769117, "§f❦ %s ❦"
   );
   static final iV LOLBIT_PALETTE = new iV(-30166, -7454962, -535819246, -585099486, -16246, -3612, -2509412, -1550, 1430266896, -1434830318, "§6▣ %s ▣");
   static final iV KABOOM_PALETTE = new iV(
      -6564003, -11765710, -871294706, -870240231, -947385, -984616, -4733029, -459541, 1428764442, -1437373906, "§a✹ %s ✹"
   );
   private int rowGap = 3;
   protected float uiScale;
   static final iV FEMMI_PALETTE = new iV(-4613270, -8822462, -870836977, -869719529, -2044763, -2849, -2965605, -1554, 1429613596, -1436331721, "§6⛰ %s ⛰");
   static final iV BALLORA_PALETTE = new iV(
      -7359233, -12628066, -536146404, -585753549, -3681281, -1117441, -5655078, -460033, 1428171344, -1438691426, "§9♪ %s ♪"
   );
   static final iV ROXY_PALETTE = new iV(-4415003, -10878818, -871364584, -870576088, -14887936, -594177, -4677416, -1, 1427638824, -1439035296, "§5★ %s ★");
   static final iV NILE_PALETTE = new iV(-10859910, -867792, -871495146, -870706136, -14638928, -2856, -3622768, -1, 1427376672, -1439028656, "§3☥ %s ☥");
   static final iV MIKO_PALETTE = new iV(-877910, -6286316, -870840304, -869789672, -14887936, -3852, -2053960, -1, 1428687380, -1436544992, "§d✿ %s ✿");
   static final iV SKELLIGA_PALETTE = new iV(
      -11088951, -14129555, -871950308, -871355600, -3484227, -1903119, -6635589, -984330, 1427189044, -1440392350, "§3⌁ %s ⌁"
   );
   private iV palette;
   private int rowY;
   protected int panelLeft;
   static final iV NYX_PALETTE = new iV(-3371829, -9088908, -871362795, -870245849, -1525796, -594699, -4084027, -461574, 1428758065, -1436991395, "§d⋈ %s ⋈");
   protected static final int ROW_H = 23;
   static final iV RORRE_PALETTE = new iV(-6563851, -9810000, -535885030, -585296335, -3610119, -787715, -6637369, -328194, 1429546840, -1436596322, "§b◇ %s ◇");

   public boolean method_25402(double mouseX, double mouseY, int button) {
      return super.method_25402(this.viewX(mouseX), this.viewY(mouseY), button);
   }

   public static iV paletteForGirl(GirlEntity girl) {
      return girl instanceof xY var1 ? paletteFor(var1.getVariant()) : BONFIE_PALETTE;
   }

   protected static boolean beyondRepair(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isBeyondRepair();
   }

   public void method_16014(double mouseX, double mouseY) {
      super.method_16014(this.viewX(mouseX), this.viewY(mouseY));
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      return super.method_25406(this.viewX(mouseX), this.viewY(mouseY), button);
   }

   public boolean method_25421() {
      return false;
   }

   protected void renderHeading(class_332 context) {
      iV var2 = this.pal();
      class_2561 var3 = this.heading;
      if (this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var4
         && var4.isLegendary()) {
         lr.crown(context, this.panelLeft + 8 + 2, this.panelTop + 12, 9);
         if (this.heading.getString().equals(var4.girlDisplayName().getString())) {
            var3 = lr.name(var4, this.heading);
         }
      } else {
         kN.glyph(context, kL.DIAMOND, this.panelLeft + 8 + 2, this.panelTop + 11, 9, var2.accent());
      }

      kN.text(context, this.field_22793, var3, this.panelLeft + 8 + 18, this.panelTop + 11, this.panelW - 16 - 24, var2.title());
      if (this.subtitle != null) {
         kN.text(context, this.field_22793, this.subtitle, this.panelLeft + 8 + 18, this.panelTop + 25, this.panelW - 16 - 24, var2.subtitle());
      }

      context.method_25294(
         this.panelLeft + 8, this.panelTop + this.headerH - 5, this.panelLeft + this.panelW - 8, this.panelTop + this.headerH - 4, kN.alpha(var2.accent(), 55)
      );
   }

   protected void layoutPanel(int rows, int requestedWidth, int header, int cols, int preferredRowH) {
      this.headerH = header;
      this.columnRows = Math.max(1, (rows + cols - 1) / cols);
      this.rowGap = 3;
      this.rowH = preferredRowH;
      int var7 = this.headerH + this.columnRows * (this.rowH + this.rowGap) + 8;
      this.uiScale = this.fitScale(requestedWidth + 8, var7 + 8);
      int var8 = this.viewWidth();
      int var9 = this.viewHeight();
      this.panelW = Math.min(requestedWidth, var8 - 8);
      int var10 = var9 - 8 - this.headerH - 8;
      if (var10 / this.columnRows < this.rowH + this.rowGap) {
         this.rowGap = 2;
         this.rowH = Math.max(9, Math.min(preferredRowH, var10 / this.columnRows - this.rowGap));
      }

      this.panelH = this.headerH + this.columnRows * (this.rowH + this.rowGap) + 8;
      this.panelLeft = this.alignPanelToLeft() ? Math.min(8, Math.max(0, var8 - this.panelW)) : (var8 - this.panelW) / 2;
      this.panelTop = Math.max(4, (var9 - this.panelH) / 2 - 4);
      this.columnW = (this.panelW - 16 - (cols - 1) * 6) / cols;
      this.rowIndex = 0;
      this.rowY = this.panelTop + this.headerH;
   }

   protected static int energy(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getEnergy() : 0;
   }

   protected static int durability(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getDurability() : 0;
   }

   protected void renderScaled(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = this.pal();
      drawPanel(context, this.panelLeft, this.panelTop, this.panelW, this.panelH, var5);
      CompanionVariant var6 = companionVariant(this.entityId);
      if (var6 == CompanionVariant.SAMMY || var6 == CompanionVariant.POPPI) {
         lz var7 = lA.forEntity(this.entityId);
         int var8 = this.panelLeft + this.panelW - 26;
         lA.drawMotif(context, var8, this.panelTop + 10, 10, var5.accent(), var7.motif());

         for (int var9 = this.panelTop + 40; var9 < this.panelTop + this.panelH - 12; var9 += 14) {
            int var10 = var6 == CompanionVariant.SAMMY ? 6 : 3 + var9 / 14 % 4;
            context.method_25294(this.panelLeft + 3, var9, this.panelLeft + 3 + var10, var9 + 1, lA.alpha(var5.accent(), 88));
            context.method_25294(this.panelLeft + this.panelW - 3 - var10, var9, this.panelLeft + this.panelW - 3, var9 + 1, lA.alpha(var5.accent(), 88));
         }
      }

      if (birthdayActive(this.entityId)) {
         int var11 = this.panelTop + 2;
         context.method_25294(this.panelLeft + 10, var11, this.panelLeft + 16, var11 + 3, var5.accent());
         context.method_25294(this.panelLeft + 30, var11 + 5, this.panelLeft + 34, var11 + 9, var5.title());
         context.method_25294(this.panelLeft + this.panelW - 16, var11, this.panelLeft + this.panelW - 10, var11 + 3, var5.accent());
         context.method_25294(this.panelLeft + this.panelW - 34, var11 + 5, this.panelLeft + this.panelW - 30, var11 + 9, var5.title());
      }

      this.renderHeading(context);
      super.method_25394(context, mouseX, mouseY, delta);
   }

   public void rebuild() {
      this.method_41843();
   }

   protected int[] reserveRow() {
      int[] var1 = new int[]{this.rowX(), this.rowY, this.columnW, this.rowH};
      this.advanceRow();
      return var1;
   }

   protected boolean isBonfie() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 && !(var2 instanceof xY);
   }

   protected static boolean isGoldie(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof xY var2 && var2.getVariant() == CompanionVariant.GOLDIE;
   }

   protected int trackedSignature() {
      return 0;
   }

   protected void firmwareRow(class_2561 label, class_2561 status, String version) {
      this.method_37063(new iT(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, label, status, version, this.pal()));
      this.advanceRow();
   }

   protected boolean alignPanelToLeft() {
      return false;
   }

   protected double viewY(double mouseY) {
      return mouseY / this.uiScale - this.motionY;
   }

   protected void scissor(class_332 ctx, int x1, int y1, int x2, int y2) {
      ctx.method_44379(
         Math.round((x1 + this.motionX) * this.uiScale),
         Math.round((y1 + this.motionY) * this.uiScale),
         Math.round((x2 + this.motionX) * this.uiScale),
         Math.round((y2 + this.motionY) * this.uiScale)
      );
   }

   protected void sendByte(class_2960 channel, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(value);
      ClientPlayNetworking.send(channel, var3);
   }

   private int rowX() {
      return this.panelLeft + 8 + this.rowIndex / this.columnRows * (this.columnW + 6);
   }

   protected void tile(class_2561 label, class_2561 hint, class_1799 icon, class_4241 action) {
      this.tile(label, hint, icon, action, false);
   }

   protected static String speakerName(int entityId) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var4) {
         GirlStyle var5 = var4.getStyle();
         return var5.renamesGirl() ? var5.getNameKey() : var4.girlNameKey();
      } else {
         CompanionVariant var2 = companionVariant(entityIdx);
         return var2 == null ? "entity.bonfie.bonfie" : var2.getNameKey();
      }
   }

   protected static boolean rangedWeapon(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.hasRangedWeapon();
   }

   protected static boolean birthdayActive(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isBirthdayActive();
   }

   protected void automaticAbilitiesRow() {
      int[] var1 = this.reserveRow();
      boolean var2 = cR.known(this.entityId);
      String var3 = !var2 ? "bonfie.abilities.loading" : (cR.automatic(this.entityId) ? "bonfie.abilities.automatic_on" : "bonfie.abilities.automatic_off");
      iU var4 = new iU(
         this.field_22793,
         var1[0],
         var1[1],
         var1[2],
         var1[3],
         class_2561.method_43471(var3),
         button -> cR.automatic(this.entityId, !cR.automatic(this.entityId)),
         new class_1799(class_1802.field_8857),
         this.pal(),
         !var2
      );
      var4.field_22763 = var2;
      var4.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.abilities.automatic_hint")));
      this.method_37063(var4);
   }

   public int entityId() {
      return this.entityId;
   }

   protected static boolean sniperInstalled(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.hasSniperModule();
   }

   protected static int storedXp(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getStoredXp() : 0;
   }

   protected double viewX(double mouseX) {
      return mouseX / this.uiScale - this.motionX;
   }

   protected static int shownDurability(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.displayedDurability() : 0;
   }

   protected float fitScale(int wantW, int wantH) {
      float var3 = (float)this.field_22789 / Math.max(1, wantW);
      float var4 = (float)this.field_22790 / Math.max(1, wantH);
      return Math.max(0.55F, Math.min(1.0F, Math.min(var3, var4)));
   }

   protected void infoRow(class_2561 label, class_1799 icon) {
      iU var3 = new iU(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, label, b -> {}, icon, this.pal(), true);
      var3.field_22763 = false;
      this.method_37063(var3);
      this.advanceRow();
   }

   protected static byte hairColor(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getHairColor() : 0;
   }

   protected void sendEmpty(class_2960 channel) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      ClientPlayNetworking.send(channel, var2);
   }

   public static CompanionVariant companionVariant(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof xY var2 ? var2.getVariant() : null;
   }

   protected static boolean aaMode(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isAaMode();
   }

   protected iX(String titleKey, String headingKey, String subtitleKey, int entityId) {
      this(class_2561.method_43471(titleKey), class_2561.method_43471(headingKey), subtitleKey == null ? null : class_2561.method_43471(subtitleKey), entityIdx);
   }

   protected static int percent(double value) {
      return (int)Math.round(value * 100.0);
   }

   protected static boolean missileView(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isAaMissileView();
   }

   protected iX(class_2561 title, class_2561 heading, class_2561 subtitle, int entityId) {
      super(title);
      this.openedAt = class_156.method_658();
      this.damageEffects = new lw();
      this.uiScale = 1.0F;
      this.focusHeartbeat = 0;
      this.heading = headingx;
      this.subtitle = subtitlex;
      this.entityId = entityIdx;
   }

   protected static boolean closeFollow(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isCloseFollow();
   }

   protected void sendString(class_2960 channel, String value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10814(value);
      ClientPlayNetworking.send(channel, var3);
   }

   protected static boolean sniperMode(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isSniperMode();
   }

   protected static int protection(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getProtection() : 0;
   }

   protected void beginPanel(int rows, int width) {
      this.beginPanel(rows, width, 0);
   }

   protected int viewHeight() {
      return Math.round(this.field_22790 / this.uiScale);
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      return super.method_25401(this.viewX(mouseX), this.viewY(mouseY), amount);
   }

   private void advanceRow() {
      this.rowIndex++;
      this.rowY = this.panelTop + this.headerH + this.rowIndex % this.columnRows * (this.rowH + this.rowGap);
   }

   protected static byte makeupColor(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getMakeupColor() : 0;
   }

   protected int viewWidth() {
      return Math.round(this.field_22789 / this.uiScale);
   }

   protected void tile(class_2561 label, class_2561 hint, class_1799 icon, class_4241 action, boolean locked) {
      iU var6 = new iU(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, label, action, icon, this.pal());
      var6.hint = (class_2561)(locked ? class_2561.method_43471("bonfie.ui.integrity.locked_hint") : hint);
      var6.locked = locked;
      var6.field_22763 = !locked;
      if (locked) {
         var6.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.ui.integrity.locked")));
      }

      this.method_37063(var6);
      this.advanceRow();
   }

   protected static boolean lootPickup(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.isLootPickup();
   }

   protected void row(String labelKey, class_1799 icon, class_4241 action) {
      this.row(class_2561.method_43471(labelKey), icon, action);
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      return super.method_25403(this.viewX(mouseX), this.viewY(mouseY), button, dx / this.uiScale, dy / this.uiScale);
   }

   protected void drawBorder(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }

   static void drawPanel(class_332 ctx, int x, int y, int w, int h, iV p) {
      kN.panel(ctx, x, y, w, h, p);
   }

   public static iV paletteFor(CompanionVariant variant) {
      if (variant == null) {
         return BONFIE_PALETTE;
      } else {
         return switch (variant) {
            case CHIKU -> CHIKU_PALETTE;
            case FEXA -> FEXA_PALETTE;
            case FRENNI -> FRENNI_PALETTE;
            case MARIE -> MARIE_PALETTE;
            case ELORA -> ELORA_PALETTE;
            case LUCIA -> LUCIA_PALETTE;
            case RUBIE -> RUBIE_PALETTE;
            case GOLDIE -> GOLDIE_PALETTE;
            case MALO -> MALO_PALETTE;
            case RENAMON -> RENAMON_PALETTE;
            case ROXY -> ROXY_PALETTE;
            case MIKO -> MIKO_PALETTE;
            case NILE -> NILE_PALETTE;
            case SAMMY -> SAMMY_PALETTE;
            case POPPI -> POPPI_PALETTE;
            case CELESTIA -> CELESTIA_PALETTE;
            case NYX -> NYX_PALETTE;
            case SKELLIGA -> SKELLIGA_PALETTE;
            case KABOOM -> KABOOM_PALETTE;
            case BALLORA -> BALLORA_PALETTE;
            case FFREDDY -> FFREDDY_PALETTE;
            case FFOXY -> FFOXY_PALETTE;
            case LOLBIT -> LOLBIT_PALETTE;
            case ANKHA -> ANKHA_PALETTE;
            case VILMA -> VILMA_PALETTE;
            case ELIZA -> ELIZA_PALETTE;
            case ENNI -> ENNI_PALETTE;
            case FLUTTERSHY -> FLUTTERSHY_PALETTE;
            case RORRE -> RORRE_PALETTE;
            case TSIRA -> TSIRA_PALETTE;
            case ARI -> ARI_PALETTE;
            case SIERA -> SIERA_PALETTE;
            case FEMMI -> FEMMI_PALETTE;
            case MAKIMA -> MAKIMA_PALETTE;
            case TANGLE -> TANGLE_PALETTE;
         };
      }
   }

   protected static int shownEnergy(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.displayedEnergy() : 0;
   }

   protected static boolean frostWalk(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.hasFrostWalk();
   }

   protected static boolean escortSlowFall(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.hasEscortSlowFall();
   }

   protected static byte outfitColor(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 ? var2.getOutfitColor() : 0;
   }

   protected iV pal() {
      if (this.palette == null) {
         this.palette = paletteFor(companionVariant(this.entityId));
      }

      return this.palette;
   }

   protected void hintRow(String labelKey, String hintKey, class_1799 icon, class_4241 action) {
      iU var5 = new iU(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, class_2561.method_43471(labelKey), action, icon, this.pal());
      var5.method_47400(class_7919.method_47407(class_2561.method_43471(hintKey)));
      this.method_37063(var5);
      this.advanceRow();
   }

   protected static boolean endlessCharge(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityIdx) instanceof GirlEntity var2 && var2.hasEndlessCharge();
   }

   public void method_25393() {
      super.method_25393();
      if (this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         && var1.isPoweredOff()) {
         this.field_22787.method_1507(new kb(this.entityId));
      } else {
         if (--this.focusHeartbeat <= 0) {
            this.focusHeartbeat = 20;
            this.sendEmpty(Ev.MENU_FOCUS);
         }

         int var3 = this.trackedSignature();
         if (!this.trackedKnown) {
            this.trackedKnown = true;
            this.lastTracked = var3;
         } else if (var3 != this.lastTracked) {
            this.lastTracked = var3;
            this.rebuild();
         }
      }
   }

   protected static class_2561 speakerText(int entityId) {
      return class_2561.method_43471(speakerName(entityIdx));
   }

   protected void sliderRow(class_1799 icon, double value, DoubleFunction<class_2561> label, DoubleConsumer onChange) {
      this.method_37063(new iW(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, icon, this.pal(), value, label, onChange));
      this.advanceRow();
   }

   protected void row(class_2561 label, class_1799 icon, class_4241 action) {
      this.method_37063(new iU(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, label, action, icon, this.pal()));
      this.advanceRow();
   }

   protected void lockedRow(class_2561 label, class_1799 icon) {
      iU var3 = new iU(this.field_22793, this.rowX(), this.rowY, this.columnW, this.rowH, label, b -> {}, icon, this.pal());
      var3.field_22763 = false;
      var3.locked = true;
      var3.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.ui.integrity.locked")));
      this.method_37063(var3);
      this.advanceRow();
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      this.damageEffects.update(this.entityId < 0 ? 100 : shownDurability(this.entityId));
      float var5 = lv.entrance(this.openedAt);
      this.motionX = this.damageEffects.offsetX();
      this.motionY = (1.0F - var5) * 6.0F + this.damageEffects.offsetY();
      context.method_51448().method_22903();

      try {
         context.method_51448().method_22905(this.uiScale, this.uiScale, 1.0F);
         context.method_51448().method_46416(this.motionX, this.motionY, 0.0F);
         this.renderScaled(context, (int)Math.round(this.viewX(mouseX)), (int)Math.round(this.viewY(mouseY)), delta);
         this.damageEffects.render(context, this.panelLeft, this.panelTop, this.panelW, this.panelH);
      } finally {
         context.method_51448().method_22909();
      }
   }

   protected void beginPanel(int rows, int width, int extraHeader) {
      int var4 = (this.subtitle == null ? 32 : 43) + extraHeader;
      if (this.alignPanelToLeft()) {
         int var6 = Math.min(width, Math.max(110, this.field_22789 / 3 - 16));
         this.layoutPanel(rows, var6, var4, 1, 23);
      } else {
         int var5 = rows <= 12 && rows * 17 + var4 + 8 <= this.field_22790 - 8 ? 1 : 2;
         this.layoutPanel(rows, var5 == 2 ? Math.max(460, width * 2) : Math.max(280, width + 32), var4, var5, 23);
      }
   }
}
