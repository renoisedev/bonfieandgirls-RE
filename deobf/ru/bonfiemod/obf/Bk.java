package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2604;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import ru.bonfiemod.entity.companion.GirlStyle;
import ru.bonfiemod.guitar.GuitarSong;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class Bk extends class_1297 implements GeoEntity {
   private static final class_2940<Integer> STYLE_VARIANT = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final String[] LANE_NAMES = new String[]{"left", "down", "up", "right"};
   private static final class_2940<Integer> COMBO_KIND = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Boolean> PLAYER_PART = class_2945.method_12791(Bk.class, class_2943.field_13323);
   private static final class_2940<Byte> OUTFIT = class_2945.method_12791(Bk.class, class_2943.field_13319);
   private static final class_2940<Long> COMBO_START_TICK = class_2945.method_12791(Bk.class, class_2943.field_39965);
   private static final class_2940<Integer> COMBO_DURATION_MS = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Byte> MAKEUP = class_2945.method_12791(Bk.class, class_2943.field_13319);
   private static final class_2940<Long> SONG_START_TICK = class_2945.method_12791(Bk.class, class_2943.field_39965);
   private static final class_2940<Integer> SONG = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Integer> OWNER_ID = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Integer> STYLE = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Boolean> GUITAR_PART = class_2945.method_12791(Bk.class, class_2943.field_13323);
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private static final class_2940<Integer> GIRL_NOTE_LANE = class_2945.method_12791(Bk.class, class_2943.field_13327);
   private static final class_2940<Boolean> EAR_LOWERED = class_2945.method_12791(Bk.class, class_2943.field_13323);
   private static final class_2940<Long> GIRL_NOTE_TICK = class_2945.method_12791(Bk.class, class_2943.field_39965);
   private static final class_2940<Byte> HAIR = class_2945.method_12791(Bk.class, class_2943.field_13319);

   public long girlNoteTick() {
      return (Long)this.field_6011.method_12789(GIRL_NOTE_TICK);
   }

   public void playNote(int lane, boolean girl, GuitarSong song) {
      if (!this.method_37908().field_9236 && song.rebuiltChoreography() && (girl || song.expansionSong())) {
         this.field_6011.method_12778(GIRL_NOTE_LANE, lane & 3);
         this.field_6011.method_12778(GIRL_NOTE_TICK, this.method_37908().method_8510());
      }

      String var4 = song == GuitarSong.BUNNY_BLAST && !girl ? "soul_" : song.animationPrefix();
      this.triggerAnim(
         !song.rebuiltChoreography() && (girl || song != GuitarSong.BUNNY_BLAST) ? "notes" : "phrases",
         var4 + (girl ? "girl_" : "player_") + LANE_NAMES[lane & 3]
      );
   }

   public void playCombo(GuitarSong song, int kind, int durationMs) {
      if (!this.method_37908().field_9236 && song.rebuiltChoreography()) {
         this.field_6011.method_12778(COMBO_KIND, Math.floorMod(kind, song.comboCount()));
         this.field_6011.method_12778(COMBO_START_TICK, this.method_37908().method_8510());
         this.field_6011.method_12778(COMBO_DURATION_MS, durationMs);
      }

      this.triggerAnim(song.rebuiltChoreography() ? "phrases" : "notes", song.comboTriggerName(kind));
   }

   public boolean isEarLowered() {
      return (Boolean)this.field_6011.method_12789(EAR_LOWERED);
   }

   public byte makeupColor() {
      return (Byte)this.field_6011.method_12789(MAKEUP);
   }

   public float girlNoteTimeMs(float partialTick) {
      return ((float)(this.method_37908().method_8510() - (Long)this.field_6011.method_12789(GIRL_NOTE_TICK)) + partialTick) * 50.0F;
   }

   public boolean isGuitarPart() {
      return (Boolean)this.field_6011.method_12789(GUITAR_PART);
   }

   public double getTick(Object entity) {
      class_1937 var2 = this.method_37908();
      return var2 == null ? this.field_6012 : var2.method_8510();
   }

   public boolean method_5863() {
      return false;
   }

   public int getStyleVariant() {
      return this.getStyle().clampVariant((Integer)this.field_6011.method_12789(STYLE_VARIANT));
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public boolean method_5810() {
      return false;
   }

   public byte outfitColor() {
      return (Byte)this.field_6011.method_12789(OUTFIT);
   }

   public Bk(class_1299<? extends Bk> type, class_1937 world) {
      super(type, world);
      this.field_5960 = true;
      this.method_5875(true);
   }

   public GuitarSong song() {
      return GuitarSong.byOrdinal((Integer)this.field_6011.method_12789(SONG));
   }

   public boolean method_5679(class_1282 source) {
      return true;
   }

   public String girlModelPath() {
      String var1 = this.guitarAsset();
      return var1 != null
         ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/guitar/",".geo.json">(var1)
         : "geo/bonfie_fnf_girl.geo.json";
   }

   public byte hairColor() {
      return (Byte)this.field_6011.method_12789(HAIR);
   }

   public boolean comboActive(float partialTick) {
      return this.comboKind() >= 0
         && this.comboTimeMs(partialTick) >= 0.0F
         && this.comboTimeMs(partialTick) < ((Integer)this.field_6011.method_12789(COMBO_DURATION_MS)).intValue();
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(
         new AnimationController[]{
            new AnimationController(this, "pose", 4, state -> state.setAndContinue(RawAnimation.begin().thenLoop(this.song().idleAnimation())))
         }
      );
      AnimationController var2 = new AnimationController(this, "notes", 0, state -> PlayState.STOP);

      for (String var6 : new String[]{"girl_", "player_"}) {
         for (String var10 : LANE_NAMES) {
            registerClip(var2, var6 + var10);
         }
      }

      for (String var25 : LANE_NAMES) {
         registerClip(var2, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","passion_girl_">(var25));
      }

      for (int var17 = 0; var17 < 3; var17++) {
         registerClip(var2, GuitarSong.BUNNY_BLAST.comboTriggerName(var17));
      }

      controllers.add(new AnimationController[]{var2});
      AnimationController var18 = new AnimationController(this, "phrases", 1, state -> PlayState.STOP);

      for (GuitarSong var28 : GuitarSong.values()) {
         if (var28.rebuiltChoreography()) {
            for (String var11 : new String[]{"girl_", "player_"}) {
               for (String var15 : LANE_NAMES) {
                  registerClip(var18, var28.animationPrefix() + var11 + var15);
               }
            }
         }
      }

      for (GuitarSong var29 : GuitarSong.values()) {
         if (var29.rebuiltChoreography()) {
            for (int var31 = 0; var31 < var29.comboCount(); var31++) {
               registerClip(var18, var29.comboTriggerName(var31));
            }
         }
      }

      controllers.add(new AnimationController[]{var18});
   }

   public void method_5773() {
      this.field_6012++;
      this.field_5953 = false;
   }

   public int comboKind() {
      return (Integer)this.field_6011.method_12789(COMBO_KIND);
   }

   public boolean method_31746() {
      return false;
   }

   public void setOwnerId(int id) {
      this.field_6011.method_12778(OWNER_ID, id);
   }

   public void setGuitarPart(boolean guitarPart) {
      this.field_6011.method_12778(GUITAR_PART, guitarPart);
   }

   private String guitarAsset() {
      GirlStyle var1 = this.getStyle();
      if (var1.isBonfieOverhaul(this.girlAssetId())) {
         return var1.textureName(this.girlAssetId(), this.getStyleVariant());
      } else if (var1 == GirlStyle.BONFIE_ORIGINAL) {
         return null;
      } else {
         return !var1.isCustom() && !"roxy".equals(this.girlAssetId()) ? null : var1.textureName(this.girlAssetId(), this.getStyleVariant());
      }
   }

   public void playNote(int lane, boolean girl, boolean alt) {
      this.playNote(lane, girl, alt ? GuitarSong.SOULMATE : GuitarSong.GASMIC);
   }

   public class_2596<class_2602> method_18002() {
      return new class_2604(this);
   }

   public void playNote(int lane, boolean girl) {
      this.playNote(lane, girl, false);
   }

   public boolean isPlayerPart() {
      return (Boolean)this.field_6011.method_12789(PLAYER_PART);
   }

   public int noteLane() {
      return (Integer)this.field_6011.method_12789(GIRL_NOTE_LANE);
   }

   public String girlNoteName() {
      int var1 = (Integer)this.field_6011.method_12789(GIRL_NOTE_LANE);
      return var1 < 0 ? null : this.song().animationPrefix() + LANE_NAMES[var1];
   }

   public void setSong(GuitarSong song) {
      this.field_6011.method_12778(SONG, song.ordinal());
   }

   public String girlAssetId() {
      return this.song().performerId();
   }

   private static void registerClip(AnimationController<Bk> controller, String name) {
      controller.triggerableAnim(
         name, RawAnimation.begin().thenPlay(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.guitar.">(name))
      );
   }

   protected void method_5749(class_2487 nbt) {
   }

   protected void method_5693() {
      this.field_6011.method_12784(OWNER_ID, -1);
      this.field_6011.method_12784(PLAYER_PART, false);
      this.field_6011.method_12784(GUITAR_PART, false);
      this.field_6011.method_12784(SONG, GuitarSong.GASMIC.ordinal());
      this.field_6011.method_12784(SONG_START_TICK, 0L);
      this.field_6011.method_12784(STYLE, GirlStyle.DEFAULT.ordinal());
      this.field_6011.method_12784(STYLE_VARIANT, 0);
      this.field_6011.method_12784(EAR_LOWERED, false);
      this.field_6011.method_12784(OUTFIT, (byte)0);
      this.field_6011.method_12784(MAKEUP, (byte)0);
      this.field_6011.method_12784(HAIR, (byte)0);
      this.field_6011.method_12784(COMBO_KIND, -1);
      this.field_6011.method_12784(COMBO_START_TICK, 0L);
      this.field_6011.method_12784(COMBO_DURATION_MS, 0);
      this.field_6011.method_12784(GIRL_NOTE_LANE, -1);
      this.field_6011.method_12784(GIRL_NOTE_TICK, -1L);
   }

   public boolean overhaulRig() {
      return this.getStyle().isBonfieOverhaul(this.girlAssetId());
   }

   public int ownerId() {
      return (Integer)this.field_6011.method_12789(OWNER_ID);
   }

   public float comboTimeMs(float partialTick) {
      return ((float)(this.method_37908().method_8510() - (Long)this.field_6011.method_12789(COMBO_START_TICK)) + partialTick) * 50.0F;
   }

   public void playCombo(GuitarSong song, int kind) {
      int var3 = 0;

      for (int var4 = 0; var4 < song.comboKinds().length; var4++) {
         if (song.comboKinds()[var4] == Math.floorMod(kind, song.comboCount())) {
            var3 = song.comboDurations()[var4];
         }
      }

      this.playCombo(song, kind, var3);
   }

   public void setPlayerPart(boolean playerPart) {
      this.field_6011.method_12778(PLAYER_PART, playerPart);
   }

   public GirlStyle getStyle() {
      return GirlStyle.byIndex((Integer)this.field_6011.method_12789(STYLE), this.girlAssetId());
   }

   protected void method_5652(class_2487 nbt) {
   }

   public String girlTexturePath() {
      String var1 = this.guitarAsset();
      return var1 != null
         ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/guitar/",".png">(var1)
         : "textures/entity/bonfie_guitar.png";
   }

   public void copyAppearanceFrom(GirlEntity girl) {
      GirlStyle var2 = girl.getStyle();
      this.field_6011.method_12778(STYLE, var2.ordinal());
      this.field_6011.method_12778(STYLE_VARIANT, var2.clampVariant(girl.getStyleVariant()));
      this.field_6011.method_12778(EAR_LOWERED, girl.isEarLowered());
      this.field_6011.method_12778(OUTFIT, girl.getOutfitColor());
      this.field_6011.method_12778(MAKEUP, girl.getMakeupColor());
      this.field_6011.method_12778(HAIR, girl.getHairColor());
   }

   public int songTimeMs() {
      class_1937 var1 = this.method_37908();
      return var1 == null ? this.field_6012 * 50 : (int)((var1.method_8510() - (Long)this.field_6011.method_12789(SONG_START_TICK)) * 50L);
   }

   public void setSongStartTick(long tick) {
      this.field_6011.method_12778(SONG_START_TICK, tick);
   }
}
