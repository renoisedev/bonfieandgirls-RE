package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_4185.class_4241;
import ru.bonfiemod.config.ChatVerbosity;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.entity.software.GirlSoftware;

public class ju extends iX {
   private final jt category;
   private final List<Runnable> rowsToDraw = new ArrayList<>();
   private boolean collecting;

   @Override
   protected void sliderRow(class_1799 icon, double value, DoubleFunction<class_2561> label, DoubleConsumer change) {
      if (this.collecting) {
         if (this.category == jt.SOUND) {
            this.rowsToDraw.add(() -> super.sliderRow(icon, value, label, change));
         }
      } else {
         super.sliderRow(icon, value, label, change);
      }
   }

   @Override
   protected int trackedSignature() {
      return Objects.hash(
         this.heartsOn(),
         this.eyesGlow(),
         this.hatHidden(),
         this.looksAtPlayer(),
         this.earLowered(),
         this.foldedEars(),
         this.currentStyle(),
         this.currentVariant(),
         this.legendaryGirl() != null
      );
   }

   private static jt categoryFor(String key) {
      if (key.startsWith("bonfie.software.") || key.equals("bonfie.settings_screen.13")) {
         return jt.SYSTEM;
      } else if (key.contains("menu_music") || key.contains("menu_playlist") || key.contains("menu_volume") || key.equals("bonfie.ui.row_sound")) {
         return jt.SOUND;
      } else if (key.contains("row_hud") || key.contains("row_tutorials")) {
         return jt.INTERFACE;
      } else {
         return !key.contains("row_style")
               && !key.contains("row_ear")
               && !key.contains("row_hearts")
               && !key.contains("row_silk")
               && !key.contains("row_eye_glow")
               && !key.contains("row_festive_hat")
               && !key.contains("touch_settings")
               && !key.equals("bonfie.settings_screen.11")
            ? jt.BEHAVIOR
            : jt.APPEARANCE;
      }
   }

   private void rootCategories() {
      boolean var1 = this.field_22787 != null && this.field_22787.field_1724 != null && this.field_22787.field_1724.method_5687(2);
      super.beginPanel(var1 ? 10 : 9, 250);

      for (jt var5 : jt.values()) {
         class_1799 var6 = new class_1799(switch (var5) {
            case BEHAVIOR -> class_1802.field_27070;
            case SOUND -> class_1802.field_8643;
            case APPEARANCE -> class_1802.field_8577;
            case INTERFACE -> class_1802.field_8141;
            case SYSTEM -> class_1802.field_8857;
         });
         super.row(
            class_2561.method_43471(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.settings.category.">(
                  var5.name().toLowerCase(Locale.ROOT)
               )
            ),
            var6,
            b -> this.field_22787.method_1507(new ju(this.entityId, var5))
         );
      }

      super.row(class_2561.method_43471("bonfie.ui.ai_tab_title"), new class_1799(class_1802.field_27063), b -> gI.request(this.entityId));
      super.row(
         class_2561.method_43471("bonfie.performance.title"), new class_1799(class_1802.field_8619), b -> this.field_22787.method_1507(new iY(this.entityId))
      );
      super.row(
         class_2561.method_43471("bonfie.legendary.settings"), new class_1799(CH.LEGENDARY_UPGRADE), b -> this.field_22787.method_1507(new ij(this.entityId))
      );
      if (var1) {
         super.row(
            class_2561.method_43471("bonfie.settings_screen.12"),
            new class_1799(class_1802.field_8866),
            b -> this.field_22787.method_1507(new gy(this.entityId))
         );
      }

      super.row(
         class_2561.method_43471("bonfie.settings_screen.14"), new class_1799(class_1802.field_8107), b -> this.field_22787.method_1507(new ir(this.entityId))
      );
   }

   private int currentVariant() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 ? var2.getStyleVariant() : 0;
   }

   private ju(int entityId, jt category) {
      super(
         "bonfie.settings_screen.1",
         categoryx == null
            ? speakerName(entityId)
            : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.settings.category.">(
               categoryx.name().toLowerCase(Locale.ROOT)
            ),
         "bonfie.settings_screen.2",
         entityId
      );
      this.category = categoryx;
   }

   private boolean looksAtPlayer() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 && var2.isAlwaysLookingAtOwner();
   }

   private boolean eyesGlow() {
      return this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         && var1.hasGlowingEyes();
   }

   public static ju appearance(int entityId) {
      return new ju(entityId, jt.APPEARANCE);
   }

   private String girlId() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 ? var2.girlAssetId() : null;
   }

   @Override
   protected void beginPanel(int count, int width) {
      if (!this.collecting) {
         super.beginPanel(count, width);
      }
   }

   private void sendSetting(byte key, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(key);
      var3.writeByte(value);
      ClientPlayNetworking.send(Ev.SET_SETTING, var3);
   }

   @Override
   protected void row(class_2561 label, class_1799 icon, class_4241 action) {
      if (!this.collecting) {
         super.row(label, icon, action);
      } else {
         String var4 = key(label);
         if (!var4.equals("bonfie.ui.ai_tab_title") && !var4.equals("bonfie.settings_screen.12")) {
            if (var4.equals("bonfie.settings_screen.14")) {
               this.rowsToDraw.add(() -> super.row(label, icon, b -> this.field_22787.method_1507(new ju(this.entityId))));
            } else if (categoryFor(var4) == this.category) {
               this.rowsToDraw.add(() -> super.row(label, icon, action));
            }
         }
      }
   }

   public static ju system(int entityId) {
      return new ju(entityId, jt.SYSTEM);
   }

   private int foldedEars() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1.getFoldedEars()
         : 0;
   }

   private boolean earLowered() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 && var2.isEarLowered();
   }

   private GirlEntity legendaryGirl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
            && var1.isLegendary()
         ? var1
         : null;
   }

   private static String key(class_2561 text) {
      return text.method_10851() instanceof class_2588 var1 ? var1.method_11022() : "";
   }

   protected void method_25426() {
      if (this.category == null) {
         this.rootCategories();
      } else {
         this.rowsToDraw.clear();
         this.collecting = true;
         boolean var1 = companionVariant(this.entityId) == CompanionVariant.FRENNI;
         boolean var2 = companionVariant(this.entityId) == CompanionVariant.RUBIE
            || companionVariant(this.entityId) == CompanionVariant.BALLORA
            || this.field_22787 != null
               && this.field_22787.field_1687 != null
               && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var3
               && var3.getStyle().hasOwnEyes();
         boolean var26 = companionVariant(this.entityId) == null;
         GirlStyle var27 = this.currentStyle();
         boolean var5 = var26 && var27.hasAppearance() || var1 && !var27.isCustom();
         boolean var6 = GirlStyle.hasChoice(this.girlId());
         boolean var7 = this.field_22787 != null && this.field_22787.field_1724 != null && this.field_22787.field_1724.method_5687(2);
         boolean var8 = this.field_22787 != null
            && this.field_22787.field_1724 != null
            && (this.field_22787.method_1542() || this.field_22787.field_1724.method_5687(2));
         boolean var9 = cI.isMenuMusic();
         GirlSoftware var10 = dd.getSoftware();
         int var11 = 16
            - (var2 ? 1 : 0)
            + (var1 ? 1 : 0)
            + (var5 ? 1 : 0)
            + (var6 ? 1 : 0)
            + (var7 ? 1 : 0)
            + (var8 ? 1 : 0)
            + (var9 ? 2 : 0)
            + ("bonfie".equals(this.girlId()) ? 1 : 0)
            + (var10 != GirlSoftware.BASE ? 1 : 0);
         this.beginPanel(var11, 240);
         boolean var12 = dd.isSilent();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_sound", new Object[]{class_2561.method_43471(var12 ? "bonfie.settings_screen.3" : "bonfie.settings_screen.4")}
            ),
            new class_1799(class_1802.field_8643),
            b -> this.sendSetting((byte)0, var12 ? 1 : 0)
         );
         int var13 = dd.getRadiusIdx();
         int var14 = (var13 + 1) % GirlEntity.DETECT_RADII.length;
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_sight",
               new Object[]{GirlEntity.DETECT_RADII[Math.floorMod(var13, GirlEntity.DETECT_RADII.length)], GirlEntity.DETECT_RADII[var14]}
            ),
            new class_1799(class_1802.field_27070),
            b -> this.sendSetting((byte)2, var14)
         );
         boolean var15 = this.looksAtPlayer();
         this.row(
            class_2561.method_43469("bonfie.ui.row_gaze", new Object[]{class_2561.method_43471(var15 ? "bonfie.ui.gaze.player" : "bonfie.ui.gaze.world")}),
            new class_1799(class_1802.field_8634),
            b -> this.sendSetting((byte)17, var15 ? 0 : 1)
         );
         boolean var16 = dd.isChat();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_chat", new Object[]{class_2561.method_43471(var16 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8407),
            b -> this.sendSetting((byte)3, var16 ? 0 : 1)
         );
         boolean var17 = cH.hasFreeWill(this.entityId);
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_free_will", new Object[]{class_2561.method_43471(var17 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8153),
            b -> this.sendSetting((byte)11, var17 ? 0 : 1)
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_invuln", new Object[]{class_2561.method_43471(dd.isInvulnerable() ? "bonfie.menu_screen.9" : "bonfie.menu_screen.10")}
            ),
            new class_1799(class_1802.field_8255),
            b -> this.sendEmpty(Ev.TOGGLE_INVULN)
         );
         boolean var18 = cI.isHudBars();
         this.row(
            class_2561.method_43469("bonfie.ui.row_hud", new Object[]{class_2561.method_43471(var18 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}),
            new class_1799(class_1802.field_8141),
            b -> {
               cI.setHudBars(!var18);
               this.rebuild();
            }
         );
         boolean var19 = cI.isTutorials();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_tutorials", new Object[]{class_2561.method_43471(var19 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8674),
            b -> this.field_22787.method_1507(new ii(this.entityId, this))
         );
         this.row("bonfie.ui.row_touch_settings", new class_1799(class_1802.field_42696), b -> this.field_22787.method_1507(new ks(this.entityId)));
         if (var8) {
            ChatVerbosity var20 = cH.getChatVerbosity();
            this.row(
               class_2561.method_43469("bonfie.ui.row_verbosity", new Object[]{var20.getDisplayName(), var20.next().getDisplayName()}),
               new class_1799(class_1802.field_16315),
               b -> this.sendSetting((byte)9, var20.next().ordinal())
            );
         }

         boolean var28 = cI.isMenuMusic();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_menu_music", new Object[]{class_2561.method_43471(var28 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8565),
            b -> {
               cI.setMenuMusic(!var28);
               if (var28) {
                  pc.stop();
               }

               this.rebuild();
            }
         );
         if (var28) {
            int var21 = cI.getMenuMusicTrack();

            this.row(class_2561.method_43469("bonfie.ui.row_menu_playlist", new Object[]{class_2561.method_43471(switch (var21) {
               case 1 -> "bonfie.ui.menu_playlist.1";
               case 2 -> "bonfie.ui.menu_playlist.2";
               case 3 -> "bonfie.ui.menu_playlist.3";
               default -> "bonfie.ui.menu_playlist.0";
            })}), new class_1799(class_1802.field_8144), b -> {
               cI.setMenuMusicTrack((var21 + 1) % 4);
               this.rebuild();
            });
            this.sliderRow(
               new class_1799(class_1802.field_8643),
               cI.getMenuMusicVolume() / 100.0,
               v -> class_2561.method_43469("bonfie.ui.row_menu_volume", new Object[]{percent(v)}),
               v -> cI.setMenuMusicVolume(percent(v))
            );
         }

         if (!var2) {
            boolean var29 = this.heartsOn();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_hearts", new Object[]{class_2561.method_43471(var29 ? "bonfie.settings_screen.9" : "bonfie.settings_screen.10")}
               ),
               new class_1799(class_1802.field_8725),
               b -> this.sendSetting((byte)13, var29 ? 0 : 1)
            );
         }

         boolean var30 = this.eyesGlow();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_eye_glow", new Object[]{class_2561.method_43471(var30 ? "bonfie.settings_screen.9" : "bonfie.settings_screen.10")}
            ),
            new class_1799(class_1802.field_28410),
            b -> this.sendSetting((byte)24, var30 ? 0 : 1)
         );
         boolean var22 = !this.hatHidden();
         this.row(
            class_2561.method_43469(
               "bonfie.ui.row_festive_hat", new Object[]{class_2561.method_43471(var22 ? "bonfie.settings_screen.9" : "bonfie.settings_screen.10")}
            ),
            new class_1799(CH.BIRTHDAY_HAT_RED),
            b -> this.sendSetting((byte)25, var22 ? 0 : 1)
         );
         if (var1) {
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_silk", new Object[]{class_2561.method_43471(dd.isSilk() ? "bonfie.settings_screen.9" : "bonfie.settings_screen.10")}
               ),
               new class_1799(class_1802.field_8276),
               b -> this.sendSetting((byte)4, dd.isSilk() ? 0 : 1)
            );
         }

         if (var6) {
            this.row(
               class_2561.method_43469("bonfie.ui.row_style", new Object[]{var27.getDisplayName()}),
               new class_1799(class_1802.field_8577),
               b -> this.field_22787.method_1507(new jM(this.entityId))
            );
         }

         if ("bonfie".equals(this.girlId())) {
            boolean var23 = this.earLowered();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_ear",
                  new Object[]{
                     class_2561.method_43471(var23 ? "bonfie.ui.ear.lowered" : "bonfie.ui.ear.raised"),
                     class_2561.method_43471(var23 ? "bonfie.ui.ear.raise" : "bonfie.ui.ear.lower")
                  }
               ),
               new class_1799(class_1802.field_8073),
               b -> this.sendSetting((byte)22, var23 ? 0 : 1)
            );
         }

         if ("poppi".equals(this.girlId())) {
            int var31 = this.foldedEars();

            for (int var24 = 0; var24 < 2; var24++) {
               int var25 = 1 << var24;
               this.row(
                  class_2561.method_43469(
                     var24 == 0 ? "bonfie.ui.row_ear_poppi_left" : "bonfie.ui.row_ear_poppi_right",
                     new Object[]{
                        class_2561.method_43471((var31 & var25) != 0 ? "bonfie.ui.ear.lowered" : "bonfie.ui.ear.raised"),
                        class_2561.method_43471((var31 & var25) != 0 ? "bonfie.ui.ear.raise" : "bonfie.ui.ear.lower")
                     }
                  ),
                  new class_1799(class_1802.field_8073),
                  b -> this.sendSetting((byte)22, var31 ^ var25)
               );
            }

            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_ear_poppi_both", new Object[]{class_2561.method_43471(var31 == 3 ? "bonfie.ui.ear.raise" : "bonfie.ui.ear.lower")}
               ),
               new class_1799(class_1802.field_8245),
               b -> this.sendSetting((byte)22, var31 == 3 ? 0 : 3)
            );
         }

         if (var5) {
            this.row("bonfie.settings_screen.11", new class_1799(class_1802.field_8330), b -> this.field_22787.method_1507(new gV(this.entityId)));
         }

         this.row("bonfie.ui.ai_tab_title", new class_1799(class_1802.field_27063), b -> gI.request(this.entityId));
         if (var7) {
            this.row("bonfie.settings_screen.12", new class_1799(class_1802.field_8866), b -> this.field_22787.method_1507(new gy(this.entityId)));
         }

         this.firmwareRow(
            class_2561.method_43471("bonfie.software.row"),
            class_2561.method_43471(var10 == GirlSoftware.BASE ? "bonfie.software.status.factory" : "bonfie.software.status.updated"),
            var10.display()
         );
         if (var10 != GirlSoftware.BASE) {
            this.row(
               class_2561.method_43471("bonfie.software.reset_row").method_27692(class_124.field_1061),
               new class_1799(class_1802.field_8530),
               b -> this.field_22787.method_1507(new jB(this.entityId, this))
            );
         }

         this.row("bonfie.settings_screen.13", new class_1799(class_1802.field_8868), b -> this.field_22787.method_1507(new hH(this.entityId, this)));
         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
         this.collecting = false;
         super.beginPanel(this.rowsToDraw.size(), 240);
         this.rowsToDraw.forEach(Runnable::run);
      }
   }

   @Override
   protected void firmwareRow(class_2561 label, class_2561 status, String version) {
      if (this.collecting) {
         if (this.category == jt.SYSTEM) {
            this.rowsToDraw.add(() -> super.firmwareRow(label, status, version));
         }
      } else {
         super.firmwareRow(label, status, version);
      }
   }

   private boolean hatHidden() {
      return this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         && var1.isFestiveHatHidden();
   }

   private boolean heartsOn() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 && var2.hasGlowingHearts();
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507((class_437)(this.category == null ? new ir(this.entityId) : new ju(this.entityId)));
      }
   }

   public ju(int entityId) {
      this(entityId, null);
   }

   private GirlStyle currentStyle() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 ? var2.getStyle() : GirlStyle.DEFAULT;
   }
}
