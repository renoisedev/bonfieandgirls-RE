package ru.bonfiemod.obf;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.StringConcatFactory;
import java.util.Iterator;
import net.minecraft.class_327;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.eE;
import ru.bonfiemod.obf.eG;
import ru.bonfiemod.obf.eJ;
import ru.bonfiemod.obf.eK;
import ru.bonfiemod.obf.eL;
import ru.bonfiemod.obf.eM;
import ru.bonfiemod.obf.eS;
import ru.bonfiemod.obf.eT;
import ru.bonfiemod.obf.eU;
import ru.bonfiemod.obf.eW;
import ru.bonfiemod.obf.eX;
import ru.bonfiemod.obf.eY;
import ru.bonfiemod.obf.fB;
import ru.bonfiemod.obf.fE;
import ru.bonfiemod.obf.fK;
import ru.bonfiemod.obf.fL;
import ru.bonfiemod.obf.fT;
import ru.bonfiemod.obf.fV;
import ru.bonfiemod.obf.fW;
import ru.bonfiemod.obf.fa;
import ru.bonfiemod.obf.fb;
import ru.bonfiemod.obf.fc;
import ru.bonfiemod.obf.fd;
import ru.bonfiemod.obf.fe;
import ru.bonfiemod.obf.fg;
import ru.bonfiemod.obf.fi;
import ru.bonfiemod.obf.fm;
import ru.bonfiemod.obf.fn;
import ru.bonfiemod.obf.fo;
import ru.bonfiemod.obf.fp;
import ru.bonfiemod.obf.fq;
import ru.bonfiemod.obf.fw;
import ru.bonfiemod.obf.se;
import ru.bonfiemod.obf.sf;
import ru.bonfiemod.obf.sh;
import ru.bonfiemod.obf.si;
import ru.bonfiemod.obf.sj;
import ru.bonfiemod.obf.sl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_342;
import net.minecraft.class_3532;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5481;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;
import ru.bonfiemod.entity.face.FaceEmotion;

@Environment(EnvType.CLIENT)
public final class fh extends class_437 implements fL {
   static final int TOP = 44;
   static final int PANEL_DARK = -267317220;
   double boxY0;
   double boxX0;
   class_342 lengthField;
   long toastUntil;
   class_4185 playButton;
   static final int BONE_ROW = 12;
   long hoverSince;
   int rightW;
   static final int PANEL = -266790873;
   static final int ROW_FACE_DY = 76;
   class_342 nameField;
   static final int ACCENT = -28220;
   static final int KEY = -11686;
   static final int RULER_DY = 40;
   static final int BOTTOM = 90;
   fd drag;
   class_2561 toastText;
   static final int PLAYHEAD = -45173;
   static final int DIM = -4806203;
   final List<fa> sliders;
   final List<fe> inspectorLabels;
   float dragKeyTime;
   static final int SELECTED = -11155201;
   static final int ACTOR_ROW = 16;
   final fm gizmo;
   fn hoverEntry;
   static final int KEY_SEL = -1;
   double dragStartX;
   static final int CAM_KEY = -8519782;
   double lastMouseX;
   int inspectorHeight;
   final Map<class_339, fn> help = new HashMap<>();
   int rightX;
   int rulerX0;
   final eY ed;
   final Map<class_339, Integer> inspectorWidgets;
   int tlY;
   final List<fc> boneRows;
   float dragShift;
   fg menu;
   fb blushSlider;
   final List<class_342> fields;
   int leftW;
   static final int TEXT = -726025;
   static final int ROW_POSE_DY = 64;
   static final int FACE_KEY = -8399105;
   static final List<FaceEmotion> EMOTIONS = new ArrayList<>();
   static final int BORDER = -12569009;
   int rulerX1;
   double lastMouseY;
   static final int ROW_BONE_DY = 52;

   float clampShift(float shift) {
      float var2 = Float.MAX_VALUE;
      float var3 = -Float.MAX_VALUE;

      for (eT var5 : this.ed.selection) {
         var2 = Math.min(var2, var5.t());
         var3 = Math.max(var3, var5.t());
      }

      return var2 > var3 ? 0.0F : class_3532.method_15363(eY.snapTime(shift), -var2, this.ed.anim.length - var3);
   }

   void initTimeline() {
      int var1 = this.tlY + 4;
      int var2 = 6;
      this.button(class_2561.method_43470("|◀"), var2, var1, 20, 18, fp.T_START, b -> {
         this.ed.time = 0.0F;
         this.ed.playing = false;
      });
      var2 += 23;
      this.button(class_2561.method_43470("◆◀"), var2, var1, 22, 18, fp.T_PREV, b -> this.ed.jumpKey(-1));
      var2 += 25;
      this.playButton = this.button(this.playLabel(), var2, var1, 59, 18, fp.T_PLAY, b -> this.ed.togglePlay());
      ((fV)this.playButton).primary();
      var2 += 62;
      this.button(class_2561.method_43470("▶◆"), var2, var1, 22, 18, fp.T_NEXT, b -> this.ed.jumpKey(1));
      var2 += 25;
      this.button(class_2561.method_43470("▶|"), var2, var1, 20, 18, fp.T_END, b -> {
         this.ed.time = this.ed.anim.length;
         this.ed.playing = false;
      });
      var2 += 26;
      this.button(class_2561.method_43470("↶"), var2, var1, 20, 18, fp.UNDO, b -> {
         this.ed.undo();
         this.method_41843();
      });
      this.button(class_2561.method_43470("↷"), var2 + 23, var1, 20, 18, fp.REDO, b -> {
         this.ed.redo();
         this.method_41843();
      });
      this.lengthField = new class_342(this.field_22793, this.field_22789 - 41, var1 + 3, 34, 13, class_2561.method_43471("bonfie.director.length"));
      this.lengthField.method_1880(6);
      this.lengthField.method_1852(fmt(this.ed.anim.length));
      this.lengthField.method_47400(class_7919.method_47407(fp.LENGTH.tip()));
      this.help.put(this.lengthField, fp.LENGTH);
      this.method_37063(this.lengthField);
      sj var3 = this.ed.keyHere();
      String var4 = var3 != null ? var3.ease : this.ed.ease;
      this.button(
         class_2561.method_43469("bonfie.director.btn.ease", new Object[]{fp.easeLabel(var4)}),
         6,
         this.tlY + 25,
         Math.min(200, this.field_22789 - 126),
         13,
         fp.EASE,
         b -> this.cycleEase()
      );
      this.rulerX0 = 66;
      this.rulerX1 = this.field_22789 - 8;
   }

   void initTopBar() {
      int var1 = 4;
      this.button(class_2561.method_43471("bonfie.director.btn.new"), var1, 4, 36, 17, fp.NEW, b -> this.askNew());
      var1 += 39;
      this.button(class_2561.method_43471("bonfie.director.btn.open"), var1, 4, 42, 17, fp.OPEN, b -> this.field_22787.method_1507(new fi(this, this.ed)));
      var1 += 45;
      ((fV)this.button(class_2561.method_43471("bonfie.director.btn.save"), var1, 4, 54, 17, fp.SAVE, b -> this.save())).primary();
      var1 += 59;
      this.nameField = new class_342(this.field_22793, var1, 6, Math.max(28, this.field_22789 - var1 - 71), 13, class_2561.method_43471("bonfie.director.name"));
      this.nameField.method_1880(80);
      this.nameField.method_47404(class_2561.method_43471("bonfie.director.name_hint"));
      this.nameField.method_1852(this.ed.anim.name);
      this.nameField.method_1863(s -> {
         if (!s.equals(this.ed.anim.name)) {
            this.ed.anim.name = s;
            this.ed.dirty = true;
         }
      });
      this.nameField.method_47400(class_7919.method_47407(fp.NAME.tip()));
      this.help.put(this.nameField, fp.NAME);
      this.method_37063(this.nameField);
      this.button(class_2561.method_43470("?"), this.field_22789 - 65, 4, 18, 17, fp.HELP, b -> this.field_22787.method_1507(new fq(this, null, fo.QUICKSTART)));
      this.button(class_2561.method_43471("bonfie.director.btn.exit"), this.field_22789 - 44, 4, 40, 17, fp.EXIT, b -> this.askExit());
   }

   public boolean method_25422() {
      return false;
   }

   public boolean method_25406(double mx, double my, int button) {
      fd var6 = this.drag;
      this.drag = fd.NONE;
      if (var6 == fd.KEYS) {
         if (Math.abs(this.dragShift) > 1.0E-4F) {
            this.ed.moveSelected(this.dragShift);
         }

         this.dragShift = 0.0F;
         this.method_41843();
         return true;
      } else if (var6 != fd.BOX) {
         if (var6 == fd.RULER) {
            this.method_41843();
            return true;
         } else if (var6 == fd.GIZMO) {
            this.gizmo.release();
            this.revealBone();
            this.method_41843();
            return true;
         } else {
            return var6 != fd.ORBIT && var6 != fd.SLIDE ? super.method_25406(mx, my, button) : true;
         }
      } else {
         boolean var7 = method_25442();
         if (Math.abs(mx - this.boxX0) < 3.0 && Math.abs(my - this.boxY0) < 3.0) {
            float var15 = this.xToTime(mx);
            this.ed.setTime(var7 ? var15 : eY.snapTime(var15));
            if (!var7) {
               this.ed.selection.clear();
            }
         } else {
            double var8 = Math.min(this.boxY0, my);
            double var10 = Math.max(this.boxY0, my);
            boolean var12 = var8 < this.tlY + 64 - 2 && var10 >= this.tlY + 52 - 2;
            boolean var13 = var8 < this.tlY + 76 - 2 && var10 >= this.tlY + 64 - 2;
            boolean var14 = var10 >= this.tlY + 76 - 2;
            this.ed.selectRange(this.xToTime(this.boxX0), this.xToTime(mx), var12, var13, var14, var7);
         }

         this.method_41843();
         return true;
      }
   }

   class_2561 snapLabel() {
      return this.ed.snap <= 0.0F
         ? class_2561.method_43471("bonfie.director.btn.snap_off")
         : class_2561.method_43469("bonfie.director.btn.snap", new Object[]{fmt0(this.ed.snap)});
   }

   Float keyNear(eS row, double mx) {
      ArrayList<java.lang.Float> var4 = new ArrayList();
      if (row == eS.BONE) {
         sf var5 = this.ed.actor().track(this.ed.bone, false);
         if (var5 != null) {
            for (sj var7 : var5.channel(this.ed.channel)) {
               var4.add(var7.t);
            }
         }
      } else if (row == eS.POSE) {
         var4.addAll(this.ed.poseKeyTimes());
      } else {
         for (si var14 : this.ed.actor().face) {
            var4.add(var14.t);
         }
      }

      Float var13 = null;
      double var15 = 4.0;

      for (float var9 : var4) {
         if (this.visible(var9)) {
            double var10 = Math.abs(this.timeToX(var9) - mx);
            if (var10 < var15) {
               var15 = var10;
               var13 = var9;
            }
         }
      }

      return var13;
   }

   void initTabs(int y) {
      eW[] var2 = eW.values();
      String[] var3 = new String[]{
         "bonfie.director.tab.bone", "bonfie.director.tab.face", "bonfie.director.tab.camera", "bonfie.director.tab.scene", "bonfie.director.tab.tools"
      };
      fn[] var4 = new fn[]{fp.TAB_BONE, fp.TAB_FACE, fp.TAB_CAMERA, fp.TAB_SCENE, fp.TAB_TOOLS};

      for (int var5 = 0; var5 < var2.length; var5++) {
         eW var6 = var2[var5];
         int var7 = 4 + (this.field_22789 - 6) * var5 / var2.length;
         int var8 = 4 + (this.field_22789 - 6) * (var5 + 1) / var2.length;
         fV var9 = (fV)this.button(class_2561.method_43471(var3[var5]), var7, y, var8 - var7 - 3, 16, var4[var5], ignored -> {
            this.ed.tab = var6;
            this.ed.inspectorScroll = 0;
            this.method_41843();
         });
         var9.selected(this.ed.tab == var6);
         var9.field_22763 = var6 != eW.FACE || !this.ed.isPlayerActor();
      }
   }

   int inspectorTop() {
      return 78;
   }

   int bonesTop() {
      return this.actorsBottom() + 18;
   }

   int visibleActors() {
      return Math.max(1, Math.min(this.ed.anim.actors.size(), (this.tlY - 44 - 82) / 16));
   }

   public static void open(GirlEntity girl) {
      eY var1 = eY.start(girl);
      class_310.method_1551().method_1507(new fh(var1));
   }

   public boolean method_25402(double mx, double my, int button) {
      this.lastMouseX = mx;
      this.lastMouseY = my;
      if (this.menu != null) {
         fg var10 = this.menu;
         this.menu = null;
         if (button == 0) {
            var10.click(mx, my);
         }

         return true;
      } else {
         for (class_342 var7 : this.fields) {
            if (var7.method_25370() && !var7.method_25405(mx, my)) {
               this.applyField(var7);
            }
         }

         if (this.lengthField != null && this.lengthField.method_25370() && !this.lengthField.method_25405(mx, my)) {
            this.applyField(this.lengthField);
            return true;
         } else if (super.method_25402(mx, my, button)) {
            return true;
         } else if (this.inViewport(mx, my)) {
            if (button == 1 || button == 2) {
               this.leaveCameraView();
               this.drag = button == 1 ? fd.ORBIT : fd.SLIDE;
               return true;
            } else if (button == 0 && this.poseToolsVisible() && this.gizmo.press(mx, my)) {
               this.ed.playing = false;
               if (this.gizmo.dragging()) {
                  this.drag = fd.GIZMO;
               } else {
                  this.revealBone();
                  this.method_41843();
               }

               return true;
            } else {
               return false;
            }
         } else if (this.overTimeline(mx, my)) {
            return this.clickTimeline(mx, my, button);
         } else if (button != 0) {
            return false;
         } else if (mx < this.leftW && my >= this.actorsTop() && my < this.actorsBottom() - 3) {
            int var9 = this.ed.actorScroll + (int)((my - this.actorsTop()) / 16.0);
            if (var9 != this.ed.actor) {
               this.ed.selection.clear();
               this.ed.actor = var9;
               this.ed.boneScroll = 0;
               this.ed.inspectorScroll = 0;
               this.method_41843();
            }

            return true;
         } else if (mx < this.leftW && my >= this.bonesTop() && my < this.bonesBottom()) {
            int var8 = this.ed.boneScroll + (int)((my - this.bonesTop()) / 12.0);
            if (var8 >= 0 && var8 < this.boneRows.size() && this.boneRows.get(var8).bone() != null) {
               this.ed.bone = this.boneRows.get(var8).bone();
               this.ed.tab = eW.BONE;
               this.ed.inspectorScroll = 0;
               this.method_41843();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   class_2561 playLabel() {
      return class_2561.method_43471(this.ed.playing ? "bonfie.director.design.pause" : "bonfie.director.design.preview");
   }

   void playForAll() {
      sl var1 = this.ed.anim.deepCopy().sanitize();
      int[] var2 = this.ed.cast.stream().mapToInt(Integer::intValue).toArray();
      this.ed.playing = false;
      eJ.play(var1, var2);
      this.exit();
   }

   static Float parse(String s) {
      try {
         float var1 = Float.parseFloat(s.trim().replace(',', '.'));
         return Float.isFinite(var1) ? var1 : null;
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   int actorsTop() {
      return 84;
   }

   fn regionAt(double mx, double my) {
      if (mx < this.leftW && my >= 44.0 && my < this.actorsBottom()) {
         return fp.ACTORS;
      } else if (mx < this.leftW && my >= this.actorsBottom() && my < this.tlY) {
         return fp.BONES;
      } else if (my >= this.tlY + 40 - 1 && my < this.tlY + 40 + 9 && mx >= this.rulerX0 - 4) {
         return fp.RULER;
      } else if (my >= this.tlY + 52 - 2 && my < this.tlY + 52 + 8) {
         return fp.ROW_BONE;
      } else if (my >= this.tlY + 64 - 2 && my < this.tlY + 64 + 8) {
         return fp.ROW_POSE;
      } else if (my >= this.tlY + 76 - 2 && my < this.tlY + 76 + 8) {
         return fp.ROW_FACE;
      } else {
         return this.inViewport(mx, my) ? fp.VIEWPORT : null;
      }
   }

   boolean inViewport(double mx, double my) {
      return mx > this.leftW && mx < this.rightX - 1 && my > 44.0 && my < this.tlY;
   }

   void cycleEase() {
      List<java.lang.String> var1 = sl.EASINGS;
      String var2 = this.ed.selectedEase();
      sj var3 = this.ed.keyHere();
      String var4 = var2 != null ? var2 : (var3 != null ? var3.ease : this.ed.ease);
      int var5 = var1.indexOf(var4);
      int var6 = method_25442() ? (var5 - 1 + var1.size()) % var1.size() : (var5 + 1) % var1.size();
      if (var2 != null) {
         this.ed.setEaseSelected((String)var1.get(var6));
      } else {
         this.ed.setEaseHere((String)var1.get(var6));
      }

      this.method_41843();
   }

   void paste() {
      if (this.ed.clipIsKeys()) {
         int var1 = this.ed.pasteKeys(this.ed.time);
         this.toast(class_2561.method_43469("bonfie.director.msg.keys_pasted", new Object[]{var1}));
      } else {
         this.ed.pastePose();
      }

      this.method_41843();
   }

   boolean overTimeline(double mx, double my) {
      return my >= this.tlY + 40 - 1 && my < this.tlY + 76 + 10 && mx >= this.rulerX0 - 4 && mx <= this.rulerX1 + 4;
   }

   int note(String key, int y) {
      return this.note(class_2561.method_43471(key), y);
   }

   void initCameraTab() {
      int var1 = this.rightX + 7;
      int var2 = this.rightW - 14;
      int var3 = this.inspectorTop();
      var3 = this.note("bonfie.director.design.camera_note", var3);
      var3 = this.section("bonfie.director.design.camera_keys", var3 + 8);
      ((fV)this.button(class_2561.method_43471("bonfie.director.btn.cam_key"), var1, var3, var2, 20, fp.CAM_KEY, b -> {
         if (this.ed.keyCamera()) {
            this.toast(class_2561.method_43471("bonfie.director.msg.cam_keyed"));
         }

         this.method_41843();
      })).primary();
      var3 += 24;
      this.button(class_2561.method_43471("bonfie.director.btn.cam_del"), var1, var3, var2, 18, fp.CAM_DEL, b -> {
         this.ed.deleteCameraKeyHere();
         this.method_41843();
      }).field_22763 = this.ed.cameraKeyHere();
      var3 += 24;
      ((fV)this.button(
            class_2561.method_43471(this.ed.cameraView ? "bonfie.director.btn.cam_view_on" : "bonfie.director.btn.cam_view_off"),
            var1,
            var3,
            var2,
            18,
            fp.CAM_VIEW,
            b -> {
               this.ed.cameraView = !this.ed.cameraView;
               this.method_41843();
            }
         ))
         .selected(this.ed.cameraView)
         .field_22763 = this.ed.anim.hasCamera();
      var3 += 26;
      this.note(
         this.ed.cameraKeyCount() == 0
            ? class_2561.method_43471("bonfie.director.info.cam_none")
            : class_2561.method_43469("bonfie.director.info.cam", new Object[]{this.ed.cameraKeyCount()}),
         var3
      );
   }

   void duplicate() {
      int var1 = this.ed.duplicateSelected();
      if (var1 > 0) {
         this.toast(class_2561.method_43469("bonfie.director.msg.keys_pasted", new Object[]{var1}));
      }

      this.method_41843();
   }

   void rebuildBoneRows() {
      this.boneRows.clear();
      GirlEntity var1 = this.ed.girl(this.ed.actor);
      Map<eE, java.util.List<java.lang.String>> var2 = this.ed.isPlayerActor() ? eG.playerBones() : (var1 == null ? Map.of() : eG.bonesOf(var1));

      for (Entry<eE, java.util.List<java.lang.String>> var4 : var2.entrySet()) {
         ArrayList<java.lang.String> var5 = new ArrayList();

         for (String var7 : (Iterable<String>)((List)var4.getValue())) {
            if (this.ed.allBones || eG.isKnown(var7) || var4.getKey() == eE.HAIR || this.ed.actor().bones.containsKey(var7)) {
               var5.add(var7);
            }
         }

         if (!var5.isEmpty()) {
            this.boneRows.add(new fc((eE)var4.getKey(), null));

            for (String var9 : var5) {
               this.boneRows.add(new fc(null, var9));
            }
         }
      }
   }

   int inspectorBottom() {
      return this.tlY - (this.inspectorHeight > this.tlY - 5 - this.inspectorTop() ? 18 : 5);
   }

   static {
      for (FaceEmotion var3 : FaceEmotion.values()) {
         if (var3 != FaceEmotion.BLUSH) {
            EMOTIONS.add(var3);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void nudge(int axis, int dir) {
      float var3 = switch (eZ.$SwitchMap$ru$bonfiemod$director$DirectorAnim$Channel[this.ed.channel.ordinal()]) {
         case 1 -> this.ed.snap > 0.0F ? this.ed.snap : 1.0F;
         case 2 -> 0.5F;
         case 3 -> 0.05F;
         default -> throw new IncompatibleClassChangeError();
      };
      if (method_25442()) {
         var3 *= 5.0F;
      }

      this.ed.pushUndo();
      float[] var4 = this.ed.value();
      this.ed.setAxis(axis, this.clampChannel(var4[axis] + dir * var3));
      this.syncValues();
   }

   void cycleEmotion(int dir) {
      si var2 = this.ed.faceNow();
      String var3 = var2 == null ? "NEUTRAL" : var2.emotion;
      int var4 = 0;

      while (var4 < EMOTIONS.size() && !EMOTIONS.get(var4).name().equals(var3)) {
         var4++;
      }

      if (var4 >= EMOTIONS.size()) {
         var4 = 0;
      }

      String var5 = EMOTIONS.get((var4 + dir + EMOTIONS.size()) % EMOTIONS.size()).name();
      this.ed.editFace(k -> k.emotion = var5);
      this.method_41843();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   float snapValue(float v) {
      return switch (eZ.$SwitchMap$ru$bonfiemod$director$DirectorAnim$Channel[this.ed.channel.ordinal()]) {
         case 1 -> this.ed.snap > 0.0F ? Math.round(v / this.ed.snap) * this.ed.snap : Math.round(v * 10.0F) / 10.0F;
         case 2 -> this.ed.snap > 0.0F ? Math.round(v * 2.0F) / 2.0F : Math.round(v * 100.0F) / 100.0F;
         case 3 -> this.ed.snap > 0.0F ? Math.round(v * 20.0F) / 20.0F : Math.round(v * 1000.0F) / 1000.0F;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   void diamond(class_332 ctx, int x, int y, int color) {
      for (int var5 = -2; var5 <= 2; var5++) {
         int var6 = 2 - Math.abs(var5);
         ctx.method_25294(x - var6, y + var5, x + var6 + 1, y + var5 + 1, color);
      }
   }

   void fitSelection() {
      boolean var1 = this.ed.isPlayerActor();
      if (var1 && !eG.isPlayerBone(this.ed.bone)) {
         this.ed.bone = "torso";
      }

      if (!var1 && eG.isPlayerBone(this.ed.bone)) {
         this.ed.bone = "Body";
      }

      if (var1 && this.ed.tab == eW.FACE) {
         this.ed.tab = eW.BONE;
      }

      if (var1 && this.ed.channel == sh.SCALE) {
         this.ed.channel = sh.ROTATION;
      }

      if (eG.isBend(this.ed.bone)) {
         this.ed.channel = sh.ROTATION;
      }
   }

   void askNew() {
      Runnable var1 = () -> {
         sl var1x = new sl();

         for (se var3 : this.ed.anim.actors) {
            se var4 = new se();
            var4.kind = var3.kind;
            var4.type = var3.type;
            var4.rig = var3.rig;
            var4.offset = (double[])var3.offset.clone();
            var4.yaw = var3.yaw;
            var1x.actors.add(var4);
         }

         this.ed.replace(var1x, null);
         this.field_22787.method_1507(new fh(this.ed));
      };
      if (!this.ed.dirty) {
         var1.run();
      } else {
         this.field_22787
            .method_1507(
               new eL(
                  this,
                  class_2561.method_43471("bonfie.director.confirm.new"),
                  List.of(
                     new eK(class_2561.method_43471("bonfie.director.confirm.discard"), var1),
                     new eK(class_2561.method_43471("bonfie.director.confirm.stay"), () -> this.field_22787.method_1507(this))
                  )
               )
            );
      }
   }

   void toast(class_2561 text) {
      this.toastText = text;
      this.toastUntil = class_156.method_658() + 2500L;
   }

   void handleTool(String key, eX t, int x, int y, int w, fn entry) {
      this.tool(key, this.ed.showRings && this.ed.tool == t, x, y, w, entry, () -> this.pickTool(t));
   }

   void leaveCameraView() {
      if (this.ed.cameraView) {
         this.ed.cameraView = false;
         this.method_41843();
      }
   }

   void renderRegionTooltip(class_332 ctx, int mx, int my) {
      fn var4;
      if (this.menu != null) {
         var4 = this.menu.helpAt(mx, my);
      } else {
         for (class_364 var6 : this.method_25396()) {
            if (var6 instanceof class_339 var7 && var7.field_22764 && var6.method_25405(mx, my)) {
               return;
            }
         }

         var4 = this.regionAt(mx, my);
      }

      if (var4 != this.hoverEntry) {
         this.hoverEntry = var4;
         this.hoverSince = class_156.method_658();
      }

      if (var4 != null && var4 != fp.VIEWPORT && this.drag == fd.NONE) {
         if (class_156.method_658() - this.hoverSince >= 600L) {
            ArrayList var8 = new ArrayList();
            var8.add(var4.tip());
            var8.add(class_2561.method_43471("bonfie.director.f1_more").method_27692(class_124.field_1080));
            ctx.method_51434(this.field_22793, var8, mx, my);
         }
      }
   }

   void scrollInspector(int amount) {
      if (amount != 0 && this.method_25399() instanceof class_342 var2 && this.inspectorWidgets.containsKey(var2)) {
         this.applyField(var2);
         var2.method_25365(false);
         this.method_25395(null);
      }

      int var6 = Math.max(1, this.inspectorBottom() - this.inspectorTop());
      this.ed.inspectorScroll = class_3532.method_15340(this.ed.inspectorScroll + amount, 0, Math.max(0, this.inspectorHeight - var6));

      for (Entry<net.minecraft.class_339, java.lang.Integer> var4 : this.inspectorWidgets.entrySet()) {
         class_339 var5 = (class_339)var4.getKey();
         var5.method_46419((Integer)var4.getValue() - this.ed.inspectorScroll);
         var5.field_22764 = var5.method_46427() >= this.inspectorTop() && var5.method_46427() + var5.method_25364() <= this.inspectorBottom();
      }
   }

   void renderViewportHint(class_332 ctx) {
      int var2 = this.leftW + 7;
      int var3 = this.rightX - this.leftW - 14;
      if (var3 > 0) {
         class_2561 var4 = this.gizmo.statusHint();
         int var5 = this.tlY - 29;
         ctx.method_25294(var2 - 3, var5 - 4, this.rightX - 4, this.tlY - 4, -1609494500);
         fW.text(
            ctx,
            (class_2561)(var4 != null ? var4 : class_2561.method_43471("bonfie.director.design.orbit_hint")),
            var2,
            var5,
            var3,
            var4 != null ? -16288 : -1844759
         );
         fW.text(ctx, class_2561.method_43471("bonfie.director.design.select_hint"), var2, var5 + 12, var3, -4806203);
         if (var3 >= 150) {
            ctx.method_25294(var2 - 3, 51, this.rightX - 4, 75, -1609494500);
            fW.text(
               ctx,
               class_2561.method_43471(this.ed.cameraView ? "bonfie.director.design.shot_view" : "bonfie.director.design.live_view"),
               var2 + 2,
               55,
               var3 - 4,
               -28220
            );
            fW.text(ctx, class_2561.method_43471("bonfie.director.design.workflow"), var2 + 2, 66, var3 - 4, -726025);
         }
      }
   }

   class_2561 actorName(int index) {
      GirlEntity var2 = this.ed.girl(index);
      return (class_2561)(this.ed.anim.actors.get(index).isPlayer()
         ? class_2561.method_43471("bonfie.director.you")
         : (var2 == null ? eJ.typeName(this.ed.anim.actors.get(index).type) : var2.method_5476()));
   }

   void deleteKeys() {
      if (!this.ed.selection.isEmpty()) {
         this.ed.deleteSelected();
      } else {
         this.ed.deleteKeyHere();
      }

      this.method_41843();
   }

   void renderActors(class_332 class_3322, int n, int n2) {
        int n3;
        int n4;
        int n5;
        fW.text(class_3322, (class_2561)class_2561.method_43471((String)"bonfie.director.actors"), 7, 51, this.leftW - 35, -28220);
        class_3322.method_51439(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)this.ed.anim.actors.size()) + "/6"))), this.leftW - 27, 51, -4806203, false);
        this.ed.actorScroll = class_3532.method_15340((int)this.ed.actorScroll, (int)0, (int)Math.max(0, this.ed.anim.actors.size() - this.visibleActors()));
        for (n5 = 0; n5 < this.visibleActors(); ++n5) {
            boolean bl;
            n4 = this.ed.actorScroll + n5;
            n3 = this.actorsTop() + n5 * 16;
            boolean bl2 = n4 == this.ed.actor;
            boolean bl3 = bl = n >= 4 && n < this.leftW - 4 && n2 >= n3 && n2 < n3 + 16;
            class_3322.method_25294(4, n3, this.leftW - 4, n3 + 16 - 2, bl2 ? -12242875 : (bl ? -13686469 : -14606802));
            if (bl2) {
                class_3322.method_25294(4, n3 + 1, 6, n3 + 16 - 3, -28220);
            }
            fW.text(class_3322, (class_2561)class_2561.method_43470((String)((Object)(((int)(n4 + 1)) + ". "))).method_10852(this.actorName(n4)), 10, n3 + 3, this.leftW - 21, bl2 ? -726025 : -4806203);
        }
        if (this.ed.anim.actors.size() > this.visibleActors()) {
            n5 = this.visibleActors() * 16;
            n4 = Math.max(6, n5 * this.visibleActors() / this.ed.anim.actors.size());
            n3 = this.actorsTop() + (n5 - n4) * this.ed.actorScroll / Math.max(1, this.ed.anim.actors.size() - this.visibleActors());
            class_3322.method_25294(this.leftW - 3, n3, this.leftW - 1, n3 + n4, -28220);
        }
    }

   public void method_25393() {
      super.method_25393();
      if (this.nameField != null && !this.nameField.method_25370() && !this.nameField.method_1882().equals(this.ed.anim.name)) {
         this.nameField.method_1852(this.ed.anim.name);
      }
   }

   public boolean method_25401(double mx, double my, double amount) {
      if (this.menu != null) {
         return true;
      } else if (mx >= this.rightX && my >= this.inspectorTop() && my < this.tlY) {
         this.scrollInspector(-((int)Math.signum(amount)) * 24);
         return true;
      } else if (mx < this.leftW && my >= this.actorsTop() && my < this.actorsBottom()) {
         this.ed.actorScroll = class_3532.method_15340(
            this.ed.actorScroll - (int)Math.signum(amount), 0, Math.max(0, this.ed.anim.actors.size() - this.visibleActors())
         );
         return true;
      } else if (this.overTimeline(mx, my)) {
         if (method_25441()) {
            this.ed.zoomView(this.xToTime(mx), amount > 0.0 ? 0.8F : 1.25F);
         } else {
            this.ed.panView((float)(-Math.signum(amount) * (this.ed.viewTo() - this.ed.viewFrom()) * 0.15F));
         }

         return true;
      } else if (this.inViewport(mx, my)) {
         this.leaveCameraView();
         this.ed.camera.zoom(amount);
         return true;
      } else if (mx < this.leftW && my >= this.bonesTop() && my < this.bonesBottom()) {
         this.ed.boneScroll = class_3532.method_15340(
            this.ed.boneScroll - (int)Math.signum(amount) * 3, 0, Math.max(0, this.boneRows.size() - this.visibleBoneRows())
         );
         return true;
      } else {
         return super.method_25401(mx, my, amount);
      }
   }

   void keyMark(class_332 ctx, float t, int y, boolean selected, int color) {
      if (this.visible(t)) {
         int var6 = this.timeToX(t);
         if (selected) {
            for (int var7 = -3; var7 <= 3; var7++) {
               int var8 = 3 - Math.abs(var7);
               ctx.method_25294(var6 - var8, y + var7, var6 + var8 + 1, y + var7 + 1, -11155201);
            }
         }

         this.diamond(ctx, var6, y, Math.abs(t - this.ed.time) < 0.026F ? -1 : color);
      }
   }

   void copy() {
      if (!this.ed.selection.isEmpty() && this.ed.copyKeys()) {
         this.toast(class_2561.method_43469("bonfie.director.msg.keys_copied", new Object[]{this.ed.selection.size()}));
      } else {
         this.ed.copyPose();
         this.toast(class_2561.method_43471("bonfie.director.msg.copied"));
      }

      this.method_41843();
   }

   void tool(String key, boolean on, int x, int y, int w, fn entry, Runnable toggle) {
      ((fV)this.button(class_2561.method_43471(key), x, y, w, 18, entry, b -> {
         toggle.run();
         this.method_41843();
      })).selected(on);
   }

   class_4185 button(class_2561 label, int x, int y, int w, int h, fn entry, class_4241 action) {
      fV var8 = new fV(label, x, y, w, h, action);
      if (entry != null) {
         var8.method_47400(
            class_7919.method_47407(
               entry.tip()
                  .method_27661()
                  .method_27693("\n")
                  .method_10852(class_2561.method_43471("bonfie.director.f1_more").method_27692(class_124.field_1080))
            )
         );
         this.help.put(var8, entry);
      }

      this.method_37063(var8);
      return var8;
   }

   fn helpUnder(double mx, double my) {
      if (this.menu != null) {
         fn var5 = this.menu.helpAt(mx, my);
         if (var5 != null) {
            return var5;
         }
      }

      for (class_364 var6 : this.method_25396()) {
         if (var6 instanceof class_339 var7 && var7.field_22764 && var7.method_25405(mx, my) && this.help.containsKey(var7)) {
            return this.help.get(var7);
         }
      }

      return this.regionAt(mx, my);
   }

   void initSceneTab() {
      int var1 = this.rightX + 7;
      int var2 = this.rightW - 14;
      int var3 = this.inspectorTop();
      var3 = this.section("bonfie.director.design.actor_settings", var3);
      boolean var4 = this.ed.actor().clean;
      ((fV)this.button(class_2561.method_43471(var4 ? "bonfie.director.btn.clean_on" : "bonfie.director.btn.clean_off"), var1, var3, var2, 18, fp.CLEAN, b -> {
         this.ed.pushUndo();
         this.ed.actor().clean = !this.ed.actor().clean;
         this.ed.dirty = true;
         this.method_41843();
      })).selected(var4);
      var3 += 22;
      this.button(class_2561.method_43471("bonfie.director.btn.placement"), var1, var3, var2, 18, fp.PLACEMENT, b -> {
         this.ed.recapturePlacement();
         this.toast(class_2561.method_43471("bonfie.director.msg.placed"));
      }).field_22763 = this.ed.anim.actors.size() > 1;
      if (this.ed.isPlayerActor()) {
         var3 += 24;
         int var5 = (var2 - 10) / 6;
         String[] var6 = new String[]{"◀", "▶", "▲", "▼", "⟲", "⟳"};
         double[][] var7 = new double[][]{{-0.1, 0.0, 0.0}, {0.1, 0.0, 0.0}, {0.0, 0.1, 0.0}, {0.0, -0.1, 0.0}, {0.0, 0.0, -15.0}, {0.0, 0.0, 15.0}};

         for (int var8 = 0; var8 < 6; var8++) {
            double[] var9 = var7[var8];
            this.button(
               class_2561.method_43470(var6[var8]),
               var1 + var8 * (var5 + 2),
               var3,
               var5,
               18,
               fp.MOVE_PLAYER,
               b -> this.ed.movePlayer(var9[0], var9[1], (float)var9[2])
            );
         }
      }

      var3 = this.section("bonfie.director.design.playback", var3 + 28);
      ((fV)this.button(
            class_2561.method_43471(this.ed.anim.loop ? "bonfie.director.btn.loop_on" : "bonfie.director.btn.loop_off"), var1, var3, var2, 18, fp.LOOP, b -> {
               this.ed.pushUndo();
               this.ed.anim.loop = !this.ed.anim.loop;
               this.ed.dirty = true;
               this.method_41843();
            }
         ))
         .selected(this.ed.anim.loop);
      var3 += 22;
      ((fV)this.button(class_2561.method_43471("bonfie.director.btn.play_all"), var1, var3, var2, 20, fp.PLAY_ALL, b -> this.playForAll())).primary();
      var3 = this.note("bonfie.director.design.play_all_note", var3 + 26);
      var3 = this.section("bonfie.director.design.scene_file", var3 + 8);
      this.button(class_2561.method_43471("bonfie.director.btn.folder"), var1, var3, var2, 18, fp.FOLDER, b -> this.openFolder());
      var3 += 25;
      var3 = this.note(
         class_2561.method_43469(
            "bonfie.director.info.file",
            new Object[]{this.ed.file == null ? class_2561.method_43471("bonfie.director.info.unsaved") : class_2561.method_43470(this.ed.file)}
         ),
         var3
      );
      this.note(class_2561.method_43469("bonfie.director.info.keys", new Object[]{this.ed.anim.keyCount()}), var3 + 3);
      GirlEntity var18 = this.ed.girl(this.ed.actor);
      if (var18 != null && !this.ed.actor().rig.isEmpty() && !this.ed.actor().rig.equals(var18.girlAssetId())) {
         this.note(
            class_2561.method_43469("bonfie.director.info.rig_mismatch", new Object[]{this.ed.actor().rig}).method_27692(class_124.field_1065), var3 + 17
         );
      }
   }

   int actorsBottom() {
      return this.actorsTop() + this.visibleActors() * 16 + 3;
   }

   void askExit() {
      if (!this.ed.dirty) {
         this.exit();
      } else {
         this.field_22787
            .method_1507(
               new eL(
                  this,
                  class_2561.method_43471("bonfie.director.confirm.exit"),
                  List.of(
                     new eK(class_2561.method_43471("bonfie.director.confirm.save_exit"), () -> {
                        this.save(false);
                        if (!this.ed.dirty) {
                           this.exit();
                        } else {
                           this.field_22787.method_1507(this);
                        }
                     }),
                     new eK(class_2561.method_43471("bonfie.director.confirm.discard_exit"), this::exit),
                     new eK(class_2561.method_43471("bonfie.director.confirm.stay"), () -> this.field_22787.method_1507(this))
                  )
               )
            );
      }
   }

   void applyField(class_342 f) {
      Float var2 = parse(f.method_1882());
      if (f == this.lengthField) {
         if (var2 != null) {
            this.ed.setLength(var2);
         }

         this.method_41843();
      } else {
         int var3 = this.fields.indexOf(f);
         if (var3 >= 0 && var2 != null) {
            this.ed.pushUndo();
            this.ed.setAxis(var3, this.clampChannel(var2));
         }

         this.syncValues();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   float rangeMin() {
      return switch (eZ.$SwitchMap$ru$bonfiemod$director$DirectorAnim$Channel[this.ed.channel.ordinal()]) {
         case 1 -> -180.0F;
         case 2 -> -24.0F;
         case 3 -> 0.0F;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public fh(eY editor) {
      super(class_2561.method_43471("bonfie.director.title"));
      this.sliders = new ArrayList<>();
      this.fields = new ArrayList<>();
      this.inspectorWidgets = new HashMap<>();
      this.inspectorLabels = new ArrayList<>();
      this.drag = fd.NONE;
      this.boneRows = new ArrayList<>();
      this.ed = editor;
      this.gizmo = new fm(editor);
   }

   void save() {
      this.save(true);
   }

   int timeToX(float t) {
      float var2 = this.ed.viewFrom();
      float var3 = this.ed.viewTo() - var2;
      return this.rulerX0 + Math.round((this.rulerX1 - this.rulerX0) * ((t - var2) / var3));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void method_25426() {
      this.help.clear();
      this.sliders.clear();
      this.fields.clear();
      this.blushSlider = null;
      this.inspectorWidgets.clear();
      this.inspectorLabels.clear();
      this.inspectorHeight = 0;
      this.leftW = class_3532.method_15340(this.field_22789 * 22 / 100, 100, 164);
      this.rightW = class_3532.method_15340(this.field_22789 * 30 / 100, 148, 224);
      this.rightX = this.field_22789 - this.rightW;
      this.tlY = this.field_22790 - 90;
      if (this.ed.actor < this.ed.actorScroll) {
         this.ed.actorScroll = this.ed.actor;
      }

      if (this.ed.actor >= this.ed.actorScroll + this.visibleActors()) {
         this.ed.actorScroll = this.ed.actor - this.visibleActors() + 1;
      }

      this.fitSelection();
      this.initTopBar();
      this.initTabs(25);
      this.initLeft();
      ArrayList<? extends net.minecraft.class_364> var1 = new ArrayList(this.method_25396());
      switch (eZ.$SwitchMap$ru$bonfiemod$client$director$DirectorEditor$Tab[this.ed.tab.ordinal()]) {
         case 1:
            this.initBoneTab();
            break;
         case 2:
            this.initFaceTab();
            break;
         case 3:
            this.initCameraTab();
            break;
         case 4:
            this.initSceneTab();
            break;
         case 5:
            this.initToolTab();
      }

      for (class_364 var3 : this.method_25396()) {
         if (!var1.contains(var3) && var3 instanceof class_339 var4) {
            this.inspectorWidgets.put(var4, var4.method_46427());
            this.inspectorHeight = Math.max(this.inspectorHeight, var4.method_46427() + var4.method_25364() - this.inspectorTop() + 6);
         }
      }

      for (fe var6 : this.inspectorLabels) {
         this.inspectorHeight = Math.max(this.inspectorHeight, var6.y() - this.inspectorTop() + 16);
      }

      this.scrollInspector(0);
      this.initTimeline();
      this.rebuildBoneRows();
   }

   void initLeft() {
      byte var1 = 64;
      int var2 = (this.leftW - 12) / 3;
      this.button(
            class_2561.method_43471("bonfie.director.design.add_girl"),
            5,
            var1,
            var2,
            16,
            fp.ADD_GIRL,
            b -> this.field_22787.method_1507(new fE(this, this.ed))
         )
         .field_22763 = this.ed.anim.actors.size() < 6;
      this.button(class_2561.method_43471("bonfie.director.btn.add_player"), 7 + var2, var1, var2, 16, fp.ADD_PLAYER, b -> {
         if (this.ed.addPlayer()) {
            this.method_41843();
         }
      }).field_22763 = this.ed.playerIndex() < 0 && this.ed.anim.actors.size() < 6;
      this.button(class_2561.method_43470("−"), 9 + 2 * var2, var1, var2, 16, fp.REMOVE_ACTOR, b -> {
         this.ed.removeActor(this.ed.actor);
         this.ed.actorScroll = Math.min(this.ed.actorScroll, Math.max(0, this.ed.anim.actors.size() - this.visibleActors()));
         this.method_41843();
      }).field_22763 = this.ed.canRemove(this.ed.actor);
      ((fV)this.button(class_2561.method_43471("bonfie.director.design.all_bones"), this.leftW - 38, this.bonesTop() - 16, 32, 13, fp.ALL_BONES, b -> {
         this.ed.allBones = !this.ed.allBones;
         this.ed.boneScroll = 0;
         this.method_41843();
      })).selected(this.ed.allBones);
   }

   void pickTool(eX t) {
      if (this.ed.tool == t) {
         this.ed.showRings = !this.ed.showRings;
      } else {
         this.ed.tool = t;
         this.ed.showRings = true;
      }
   }

   void revealBone() {
      this.ed.inspectorScroll = 0;
      this.rebuildBoneRows();

      for (int var1 = 0; var1 < this.boneRows.size(); var1++) {
         if (this.ed.bone.equals(this.boneRows.get(var1).bone())) {
            int var2 = this.visibleBoneRows();
            if (var1 < this.ed.boneScroll) {
               this.ed.boneScroll = Math.max(0, var1 - 1);
            } else if (var1 >= this.ed.boneScroll + var2) {
               this.ed.boneScroll = var1 - var2 + 2;
            }

            return;
         }
      }
   }

   void save(boolean ask) {
      boolean var2 = this.ed.file == null;

      try {
         if (this.ed.anim.name.isBlank()) {
            this.ed.anim.name = class_2561.method_43471("bonfie.director.untitled").getString();
            this.nameField.method_1852(this.ed.anim.name);
         }

         sl var3 = this.ed.anim.deepCopy().sanitize();
         this.ed.file = fT.save(var3, this.ed.file);
         this.ed.dirty = false;
         this.toast(class_2561.method_43469("bonfie.director.msg.saved", new Object[]{this.ed.file}));
         this.method_41843();
      } catch (RuntimeException | IOException var4) {
         this.toast(
            class_2561.method_43469("bonfie.director.msg.save_failed", new Object[]{String.valueOf(var4.getMessage())}).method_27692(class_124.field_1061)
         );
         return;
      }

      if (fw.available()) {
         if (fw.isPublicHere(this.ed.anim)) {
            fw.publish(this.ed.file, r -> this.toast(r.message().method_27661().method_27692(r.ok() ? class_124.field_1060 : class_124.field_1061)));
         } else if (var2 && ask) {
            fB.askAfterSave(this, this.ed.file, () -> {});
         }
      }
   }

   void exit() {
      this.ed.close();
      this.field_22787.method_1507(null);
   }

   void syncValues() {
      float[] var1 = this.ed.value();

      for (fa var3 : this.sliders) {
         if (!var3.dragging) {
            var3.sync(var1[var3.axis]);
         }
      }

      for (int var5 = 0; var5 < this.fields.size(); var5++) {
         class_342 var6 = this.fields.get(var5);
         if (!var6.method_25370()) {
            String var4 = fmt(var1[var5]);
            if (!var4.equals(var6.method_1882())) {
               var6.method_1852(var4);
            }
         }
      }
   }

   void step(int ticks) {
      this.ed.playing = false;
      this.ed.setTime(eY.snapTime(this.ed.time + ticks / 20.0F));
      this.method_41843();
   }

   int visibleBoneRows() {
      return Math.max(1, (this.bonesBottom() - this.bonesTop()) / 12);
   }

   void initFaceTab() {
      int var1 = this.rightX + 7;
      int var2 = this.rightW - 14;
      int var3 = this.inspectorTop();
      var3 = this.section("bonfie.director.design.emotion", var3);
      si var4 = this.ed.faceNow();
      String var5 = var4 == null ? "NEUTRAL" : var4.emotion;
      this.button(class_2561.method_43470("◀"), var1, var3, 18, 18, fp.EMOTION, b -> this.cycleEmotion(-1));
      this.button(fp.emotionLabel(var5), var1 + 21, var3, var2 - 42, 18, fp.EMOTION, b -> this.cycleEmotion(1));
      this.button(class_2561.method_43470("▶"), var1 + var2 - 18, var3, 18, 18, fp.EMOTION, b -> this.cycleEmotion(1));
      var3 += 24;
      this.blushSlider = new fb(this, var1, var3, var2, 18, var4 == null ? 0 : var4.blush);
      this.blushSlider.method_47400(class_7919.method_47407(fp.BLUSH.tip()));
      this.help.put(this.blushSlider, fp.BLUSH);
      this.method_37063(this.blushSlider);
      var3 += 24;
      boolean var6 = var4 != null && var4.talk;
      ((fV)this.button(class_2561.method_43471(var6 ? "bonfie.director.btn.talk_on" : "bonfie.director.btn.talk_off"), var1, var3, var2, 18, fp.TALK, b -> {
         this.ed.editFace(k -> k.talk = !k.talk);
         this.method_41843();
      })).selected(var6);
      var3 = this.note("bonfie.director.face_note", var3 + 26);
      var3 += 8;
      this.button(class_2561.method_43471("bonfie.director.btn.face_del"), var1, var3, var2, 18, fp.FACE_DEL, b -> {
         this.ed.pushUndo();
         this.ed.deleteFaceHere();
         this.method_41843();
      });
   }

   boolean visible(float t) {
      return t >= this.ed.viewFrom() - 1.0E-4F && t <= this.ed.viewTo() + 1.0E-4F;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void renderRightHeader(class_332 ctx) {
      Object var2 = switch (eZ.$SwitchMap$ru$bonfiemod$client$director$DirectorEditor$Tab[this.ed.tab.ordinal()]) {
         case 1 -> eG.label(this.ed.bone);
         case 2 -> class_2561.method_43471("bonfie.director.design.face_title");
         case 3 -> class_2561.method_43471("bonfie.director.design.camera_title");
         case 4 -> class_2561.method_43471("bonfie.director.scene_head");
         case 5 -> class_2561.method_43471("bonfie.director.design.tools_title");
         default -> throw new IncompatibleClassChangeError();
      };
      fW.text(ctx, ((class_2561)var2).method_27661().method_27692(class_124.field_1067), this.rightX + 8, 51, this.rightW - 24, -726025);
      Object var3 = this.ed.tab != eW.BONE && this.ed.tab != eW.FACE
         ? class_2561.method_43471("bonfie.director.design.scene_settings")
         : this.actorName(this.ed.actor);
      fW.text(ctx, (class_2561)var3, this.rightX + 8, 64, this.rightW - 22, -4806203);
      if (this.ed.tab == eW.BONE && this.ed.keyHere() != null) {
         this.diamond(ctx, this.field_22789 - 9, 55, -11686);
      }

      ctx.method_25294(this.rightX + 6, this.inspectorTop() - 5, this.field_22789 - 6, this.inspectorTop() - 4, -12569009);
      ctx.method_44379(this.rightX + 1, this.inspectorTop(), this.field_22789 - 1, this.inspectorBottom());

      for (fe var5 : this.inspectorLabels) {
         int var6 = var5.y() - this.ed.inspectorScroll;
         fW.text(ctx, var5.text(), this.rightX + 8, var6, this.rightW - 20, var5.color());
      }

      ctx.method_44380();
      int var7 = this.inspectorBottom() - this.inspectorTop();
      if (this.inspectorHeight > var7 && var7 > 0) {
         int var8 = Math.max(8, var7 * var7 / this.inspectorHeight);
         int var9 = this.inspectorTop() + (var7 - var8) * this.ed.inspectorScroll / Math.max(1, this.inspectorHeight - var7);
         ctx.method_25294(this.field_22789 - 3, this.inspectorTop(), this.field_22789 - 1, this.tlY - 5, -13687237);
         ctx.method_25294(this.field_22789 - 3, var9, this.field_22789 - 1, var9 + var8, -4950111);
         if (this.ed.inspectorScroll < this.inspectorHeight - var7) {
            ctx.method_25294(this.rightX + 1, this.tlY - 14, this.field_22789 - 4, this.tlY - 2, -267317220);
            fW.text(ctx, class_2561.method_43471("bonfie.director.design.scroll"), this.rightX + 8, this.tlY - 11, this.rightW - 17, -4806203);
         }
      }
   }

   static String fmt(float v) {
      if (Math.abs(v - Math.round(v)) < 1.0E-4F) {
         return Integer.toString(Math.round(v));
      } else {
         String var1 = String.format(Locale.ROOT, "%.2f", v);
         if (var1.endsWith("0")) {
            var1 = var1.substring(0, var1.length() - 1);
         }

         return var1;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   float clampChannel(float v) {
      return switch (eZ.$SwitchMap$ru$bonfiemod$director$DirectorAnim$Channel[this.ed.channel.ordinal()]) {
         case 1 -> class_3532.method_15363(v, -1080.0F, 1080.0F);
         case 2 -> class_3532.method_15363(v, -640.0F, 640.0F);
         case 3 -> class_3532.method_15363(v, 0.0F, 8.0F);
         default -> throw new IncompatibleClassChangeError();
      };
   }

   void initBoneTab() {
      int var1 = this.rightX + 7;
      int var2 = this.rightW - 14;
      int var3 = this.inspectorTop();
      int var4 = (var2 - 4) / 3;
      boolean var5 = eG.isBend(this.ed.bone);
      sh[] var6 = new sh[]{sh.ROTATION, sh.POSITION, sh.SCALE};
      String[] var7 = new String[]{"bonfie.director.ch.rot", "bonfie.director.ch.pos", "bonfie.director.ch.scale"};
      fn[] var8 = new fn[]{fp.CH_ROT, fp.CH_POS, fp.CH_SCALE};

      for (int var9 = 0; var9 < 3; var9++) {
         sh var10 = var6[var9];
         fV var11 = (fV)this.button(class_2561.method_43471(var7[var9]), var1 + var9 * (var4 + 2), var3, var4, 18, var8[var9], ignored -> {
            this.ed.channel = var10;
            this.method_41843();
         });
         var11.selected(this.ed.channel == var10);
         var11.field_22763 = var10 == sh.ROTATION || !var5 && (var10 != sh.SCALE || !this.ed.isPlayerActor());
      }

      var3 += 23;

      for (int var22 = 0; var22 < 3; var22++) {
         int var24 = var22;
         int var25 = var1 + var2 - 36;
         this.button(class_2561.method_43470("−"), var1, var3, 14, 18, fp.NUDGE, b -> this.nudge(var24, -1));
         fa var12 = new fa(this, var1 + 16, var3, var2 - 70, 18, var22);
         var12.method_47400(class_7919.method_47407(fp.AXIS.tip()));
         this.help.put(var12, fp.AXIS);
         this.sliders.add(var12);
         this.method_37063(var12);
         this.button(class_2561.method_43470("+"), var25 - 16, var3, 14, 18, fp.NUDGE, b -> this.nudge(var24, 1));
         class_342 var13 = new class_342(this.field_22793, var25, var3 + 2, 36, 14, class_2561.method_43470(new String[]{"X", "Y", "Z"}[var22]));
         var13.method_1880(9);
         var13.method_47400(class_7919.method_47407(fp.AXIS_FIELD.tip()));
         this.help.put(var13, fp.AXIS_FIELD);
         this.fields.add(var13);
         this.method_37063(var13);
         var3 += 22;
      }

      this.syncValues();
      var3 = this.note("bonfie.director.design.autokey", var3 + 2);
      var3 = this.section("bonfie.director.design.bone_keys", var3 + 6);
      int var23 = (var2 - 3) / 2;
      ((fV)this.button(class_2561.method_43471("bonfie.director.btn.key"), var1, var3, var23, 18, fp.KEY_BONE, b -> this.ed.keyBone())).primary();
      this.button(class_2561.method_43471("bonfie.director.btn.del_key"), var1 + var23 + 3, var3, var23, 18, fp.DEL_KEY, b -> this.ed.deleteKeyHere());
      var3 += 22;
      this.button(class_2561.method_43471("bonfie.director.btn.reset"), var1, var3, var2, 18, fp.RESET_BONE, b -> this.ed.resetBone());
      var3 = this.section("bonfie.director.design.whole_pose", var3 + 28);
      this.button(class_2561.method_43471("bonfie.director.btn.key_pose"), var1, var3, var2, 18, fp.KEY_POSE, b -> this.ed.keyPose());
      var3 += 22;
      this.button(class_2561.method_43471("bonfie.director.btn.copy"), var1, var3, var23, 18, fp.COPY_POSE, b -> {
         this.ed.copyPose();
         this.toast(class_2561.method_43471("bonfie.director.msg.copied"));
         this.method_41843();
      });
      this.button(class_2561.method_43471("bonfie.director.btn.paste"), var1 + var23 + 3, var3, var23, 18, fp.PASTE_POSE, b -> this.ed.pastePose()).field_22763 = this.ed
         .hasClipboard();
      var3 += 22;
      this.button(class_2561.method_43471("bonfie.director.btn.mirror"), var1, var3, var23, 18, fp.MIRROR, b -> this.ed.mirrorPose(false));
      this.button(class_2561.method_43471("bonfie.director.btn.mirror_rl"), var1 + var23 + 3, var3, var23, 18, fp.MIRROR_RL, b -> this.ed.mirrorPose(true));
      var3 += 22;
      this.button(
            class_2561.method_43471("bonfie.director.btn.preset"), var1, var3, var2, 18, fp.PRESET, b -> this.field_22787.method_1507(new fK(this, this.ed))
         )
         .field_22763 = !this.ed.isPlayerActor();
   }

   int section(String key, int y) {
      this.inspectorLabels.add(new fe(class_2561.method_43471(key).method_30937(), y + 2, -28220));
      return y + 16;
   }

   boolean poseToolsVisible() {
      return this.ed.tab == eW.BONE || this.ed.tab == eW.TOOLS;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean isHitSelected(eS row, float t) {
      return switch (eZ.$SwitchMap$ru$bonfiemod$client$director$DirectorEditor$Row[row.ordinal()]) {
         case 1 -> this.ed.isSelected(this.ed.bone, this.ed.channel, t);
         case 2 -> this.ed.isPoseTimeSelected(t);
         case 3 -> this.ed.isFaceSelected(t);
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.ed.frame();
      Object var5 = this.ed.isPlayerActor() ? eM.place(this.ed) : this.ed.girl(this.ed.actor);
      if (var5 == null) {
         var5 = this.ed.girl(0);
      }

      this.ed.updateView(this.field_22787, (class_1297)var5);
      this.syncValues();
      this.playButton.method_25355(this.playLabel());
      boolean var6 = false;

      for (class_364 var8 : this.method_25396()) {
         if (var8 instanceof class_339 var9 && var9.field_22764 && var8.method_25405(mouseX, mouseY)) {
            var6 = true;
         }
      }

      if (this.poseToolsVisible() && this.inViewport(mouseX, mouseY) && !var6 && this.drag == fd.NONE) {
         this.gizmo.hover(mouseX, mouseY);
      } else if (this.drag == fd.NONE) {
         this.gizmo.hover(-1000.0, -1000.0);
      }

      if (this.poseToolsVisible()) {
         this.gizmo.render(ctx, this.field_22793, mouseX, mouseY, this.leftW + 1, 44, this.rightX - 1, this.tlY);
      }

      ctx.method_25294(0, 0, this.field_22789, 44, -267317220);
      ctx.method_25294(0, 44, this.leftW, this.tlY, -266790873);
      ctx.method_25294(this.rightX, 44, this.field_22789, this.tlY, -266790873);
      ctx.method_25294(0, this.tlY, this.field_22789, this.field_22790, -267317220);
      ctx.method_25294(0, 43, this.field_22789, 44, -12569009);
      ctx.method_25294(4, 22, this.field_22789 - 4, 23, -12569009);
      ctx.method_25294(0, this.tlY, this.field_22789, this.tlY + 1, -12569009);
      ctx.method_25294(this.leftW, 44, this.leftW + 1, this.tlY, -12569009);
      ctx.method_25294(this.rightX - 1, 44, this.rightX, this.tlY, -12569009);
      ctx.method_25294(
         this.nameField.method_46426() + this.nameField.method_25368() + 2,
         11,
         this.nameField.method_46426() + this.nameField.method_25368() + 5,
         14,
         this.ed.dirty ? -11686 : -8519782
      );
      this.renderActors(ctx, mouseX, mouseY);
      this.renderBones(ctx, mouseX, mouseY);
      this.renderRightHeader(ctx);
      this.renderTimeline(ctx, mouseX, mouseY);
      this.renderViewportHint(ctx);
      super.method_25394(ctx, mouseX, mouseY, delta);
      if (this.menu != null) {
         this.menu.render(ctx, mouseX, mouseY);
      }

      this.renderRegionTooltip(ctx, mouseX, mouseY);
      if (this.toastText != null && class_156.method_658() < this.toastUntil) {
         int var10 = this.field_22793.method_27525(this.toastText);
         int var11 = (this.leftW + this.rightX) / 2;
         ctx.method_25294(var11 - var10 / 2 - 4, 50, var11 + var10 / 2 + 4, 64, -535818216);
         ctx.method_27534(this.field_22793, this.toastText, var11, 53, -726025);
      }
   }

   static String fmtSpeed(float s) {
      return fmt0(s);
   }

   void renderBones(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.bonesTop();
      ctx.method_25294(5, var4 - 22, this.leftW - 5, var4 - 21, -12569009);
      fW.text(ctx, class_2561.method_43471("bonfie.director.bones"), 7, var4 - 13, this.leftW - 48, -28220);
      int var5 = this.visibleBoneRows();
      this.ed.boneScroll = class_3532.method_15340(this.ed.boneScroll, 0, Math.max(0, this.boneRows.size() - var5));
      ctx.method_44379(1, var4, this.leftW - 1, this.bonesBottom());
      int var6 = var4;

      for (int var7 = this.ed.boneScroll; var7 < this.boneRows.size() && var7 < this.ed.boneScroll + var5 + 1; var7++) {
         fc var8 = this.boneRows.get(var7);
         if (var8.group() != null) {
            ctx.method_25294(5, var6, this.leftW - 5, var6 + 12, -14607059);
            fW.text(ctx, var8.group().label(), 8, var6 + 2, this.leftW - 17, -4806203);
         } else {
            boolean var9 = var8.bone().equals(this.ed.bone);
            boolean var10 = mouseX >= 2 && mouseX < this.leftW - 2 && mouseY >= var6 && mouseY < var6 + 12;
            if (var9) {
               ctx.method_25294(4, var6, this.leftW - 4, var6 + 12, -12242875);
               ctx.method_25294(4, var6, 6, var6 + 12, -28220);
            } else if (var10) {
               ctx.method_25294(4, var6, this.leftW - 4, var6 + 12, -13686469);
            }

            if (this.ed.actor().bones.containsKey(var8.bone())) {
               this.diamond(ctx, this.leftW - 10, var6 + 6, -11686);
            }

            fW.text(ctx, eG.label(var8.bone()), 11, var6 + 2, this.leftW - 27, var9 ? -726025 : -4806203);
         }

         var6 += 12;
      }

      ctx.method_44380();
      if (this.boneRows.size() > var5) {
         int var11 = Math.max(8, (this.bonesBottom() - var4) * var5 / this.boneRows.size());
         int var12 = var4 + (this.bonesBottom() - var4 - var11) * this.ed.boneScroll / Math.max(1, this.boneRows.size() - var5);
         ctx.method_25294(this.leftW - 3, var12, this.leftW - 1, var12 + var11, -6461812);
      }
   }

   public boolean method_25404(int key, int scan, int mods) {
      if (key == 290) {
         double var9 = this.field_22787.field_1729.method_1603() * this.field_22789 / this.field_22787.method_22683().method_4480();
         double var12 = this.field_22787.field_1729.method_1604() * this.field_22790 / this.field_22787.method_22683().method_4507();
         fn var8 = this.helpUnder(var9, var12);
         this.field_22787.method_1507(new fq(this, var8, var8 == null ? fo.OVERVIEW : var8.topic()));
         return true;
      } else {
         class_342 var4 = this.method_25399() instanceof class_342 var5 ? var5 : null;
         if (var4 != null) {
            if (key == 257 || key == 335) {
               this.applyField(var4);
               var4.method_25365(false);
               this.method_25395(null);
               return true;
            } else if (key == 256) {
               var4.method_25365(false);
               this.method_25395(null);
               return true;
            } else {
               return super.method_25404(key, scan, mods);
            }
         } else {
            boolean var10 = method_25441();
            if (this.menu != null && key == 256) {
               this.menu = null;
               return true;
            } else {
               this.menu = null;
               if (!method_25443() || this.ed.selection.isEmpty() || key != 263 && key != 262) {
                  switch (key) {
                     case 32:
                        this.ed.togglePlay();
                        this.method_41843();
                        return true;
                     case 75:
                        if (method_25442()) {
                           this.ed.keyPose();
                        } else {
                           this.ed.keyBone();
                        }

                        this.method_41843();
                        return true;
                     case 77:
                        this.ed.mirrorPose(method_25442());
                        this.method_41843();
                        return true;
                     case 256:
                        if (!this.ed.selection.isEmpty()) {
                           this.ed.selection.clear();
                           return true;
                        }

                        this.askExit();
                        return true;
                     case 259:
                     case 261:
                        this.deleteKeys();
                        return true;
                     case 262:
                        this.step(method_25442() ? 10 : 1);
                        return true;
                     case 263:
                        this.step(method_25442() ? -10 : -1);
                        return true;
                     case 264:
                        this.ed.jumpKey(1);
                        this.method_41843();
                        return true;
                     case 265:
                        this.ed.jumpKey(-1);
                        this.method_41843();
                        return true;
                     case 268:
                        this.ed.time = 0.0F;
                        this.ed.playing = false;
                        this.method_41843();
                        return true;
                     case 269:
                        this.ed.time = this.ed.anim.length;
                        this.ed.playing = false;
                        this.method_41843();
                        return true;
                     default:
                        if (!var10) {
                           switch (key) {
                              case 66:
                                 this.ed.showSkeleton = !this.ed.showSkeleton;
                                 this.method_41843();
                                 return true;
                              case 67:
                              case 68:
                              case 69:
                              case 70:
                              case 71:
                              case 72:
                              case 74:
                              case 75:
                              case 76:
                              case 77:
                              case 78:
                              case 80:
                              case 81:
                              case 84:
                              case 85:
                              case 87:
                              default:
                                 break;
                              case 73:
                                 this.ed.showIk = !this.ed.showIk;
                                 this.method_41843();
                                 return true;
                              case 79:
                                 this.ed.showOnion = !this.ed.showOnion;
                                 this.method_41843();
                                 return true;
                              case 82:
                                 this.pickTool(eX.ROTATE);
                                 this.method_41843();
                                 return true;
                              case 83:
                                 this.pickTool(eX.SCALE);
                                 this.method_41843();
                                 return true;
                              case 86:
                                 this.pickTool(eX.MOVE);
                                 this.method_41843();
                                 return true;
                              case 88:
                                 this.ed.worldSpace = !this.ed.worldSpace;
                                 this.method_41843();
                                 return true;
                           }
                        }

                        if (var10) {
                           switch (key) {
                              case 48:
                                 this.ed.resetView();
                                 return true;
                              case 65:
                                 this.ed.selectAll();
                                 this.method_41843();
                                 return true;
                              case 67:
                                 this.copy();
                                 return true;
                              case 68:
                                 this.duplicate();
                                 return true;
                              case 83:
                                 this.save();
                                 return true;
                              case 86:
                                 this.paste();
                                 return true;
                              case 89:
                                 this.ed.redo();
                                 this.method_41843();
                                 return true;
                              case 90:
                                 if (method_25442()) {
                                    this.ed.redo();
                                 } else {
                                    this.ed.undo();
                                 }

                                 this.method_41843();
                                 return true;
                           }
                        }

                        return super.method_25404(key, scan, mods);
                  }
               } else {
                  int var11 = (method_25442() ? 10 : 1) * (key == 263 ? -1 : 1);
                  this.ed.moveSelected(var11 / 20.0F);
                  this.method_41843();
                  return true;
               }
            }
         }
      }
   }

   int note(class_2561 text, int y) {
      for (class_5481 var4 : this.field_22793.method_1728(text, this.rightW - 18)) {
         this.inspectorLabels.add(new fe(var4, y, -4806203));
         y += 11;
      }

      return y;
   }

   boolean clickTimeline(double mx, double my, int button) {
      if (button == 1) {
         eS var10 = this.rowAt(my);
         if (var10 == null) {
            return false;
         } else {
            Float var11 = this.keyNear(var10, mx);
            if (var11 != null && !this.isHitSelected(var10, var11)) {
               this.ed.select(var10, var11, eU.REPLACE);
            }

            this.ed.playing = false;
            this.menu = new fg(this, (int)mx, (int)my);
            return true;
         }
      } else if (button != 0) {
         return false;
      } else {
         float var6 = this.xToTime(mx);
         eS var7 = this.rowAt(my);
         this.ed.playing = false;
         if (var7 == null) {
            this.drag = fd.RULER;
            this.ed.setTime(method_25442() ? var6 : eY.snapTime(var6));
            return true;
         } else {
            Float var8 = this.keyNear(var7, mx);
            if (var8 != null) {
               eU var9 = method_25441() ? eU.TOGGLE : (method_25442() ? eU.ADD : eU.REPLACE);
               if (var9 != eU.REPLACE || !this.isHitSelected(var7, var8)) {
                  this.ed.select(var7, var8, var9);
               }

               this.ed.time = var8;
               if (this.isHitSelected(var7, var8)) {
                  this.drag = fd.KEYS;
                  this.dragStartX = mx;
                  this.dragShift = 0.0F;
                  this.dragKeyTime = var8;
               }

               return true;
            } else {
               this.drag = fd.BOX;
               this.boxX0 = mx;
               this.boxY0 = my;
               return true;
            }
         }
      }
   }

   public boolean method_25421() {
      return false;
   }

   void initToolTab() {
      int var1 = this.rightX + 7;
      int var2 = this.rightW - 14;
      int var3 = this.inspectorTop();
      var3 = this.section("bonfie.director.design.transform", var3);
      if (!this.ed.isPlayerActor()) {
         this.handleTool("bonfie.director.tool.rotate", eX.ROTATE, var1, var3, var2, fp.TOOL_RINGS);
         var3 += 22;
         this.handleTool("bonfie.director.tool.move", eX.MOVE, var1, var3, var2, fp.TOOL_MOVE);
         var3 += 22;
         this.handleTool("bonfie.director.tool.scale", eX.SCALE, var1, var3, var2, fp.TOOL_SCALE);
         var3 += 22;
         this.button(
            class_2561.method_43471(this.ed.worldSpace ? "bonfie.director.tool.space_world" : "bonfie.director.tool.space_local"),
            var1,
            var3,
            var2,
            18,
            fp.TOOL_SPACE,
            b -> {
               this.ed.worldSpace = !this.ed.worldSpace;
               this.method_41843();
            }
         );
         var3 += 22;
         this.tool("bonfie.director.tool.volume", this.ed.keepVolume, var1, var3, var2, fp.TOOL_VOLUME, () -> this.ed.keepVolume = !this.ed.keepVolume);
         var3 += 22;
      } else {
         var3 = this.note("bonfie.director.design.player_tools", var3);
      }

      var3 = this.section("bonfie.director.design.overlays", var3 + 6);
      this.tool("bonfie.director.tool.ik", this.ed.showIk, var1, var3, var2, fp.TOOL_IK, () -> this.ed.showIk = !this.ed.showIk);
      var3 += 22;
      this.tool("bonfie.director.tool.skeleton", this.ed.showSkeleton, var1, var3, var2, fp.TOOL_SKELETON, () -> this.ed.showSkeleton = !this.ed.showSkeleton);
      var3 += 22;
      this.tool("bonfie.director.tool.onion", this.ed.showOnion, var1, var3, var2, fp.TOOL_ONION, () -> this.ed.showOnion = !this.ed.showOnion);
      var3 = this.section("bonfie.director.design.precision", var3 + 28);
      this.button(this.snapLabel(), var1, var3, var2, 18, fp.SNAP, b -> {
         float[] var2x = new float[]{0.0F, 1.0F, 5.0F, 15.0F};
         int var3x = 0;

         while (var3x < var2x.length && Math.abs(var2x[var3x] - this.ed.snap) > 0.001F) {
            var3x++;
         }

         this.ed.snap = var2x[(var3x + 1) % var2x.length];
         b.method_25355(this.snapLabel());
      });
      var3 += 22;
      this.button(class_2561.method_43469("bonfie.director.btn.speed", new Object[]{fmtSpeed(this.ed.speed)}), var1, var3, var2, 18, fp.SPEED, b -> {
         float[] var2x = new float[]{0.25F, 0.5F, 1.0F, 2.0F};
         int var3x = 0;

         while (var3x < var2x.length && Math.abs(var2x[var3x] - this.ed.speed) > 0.001F) {
            var3x++;
         }

         this.ed.speed = var2x[(var3x + 1) % var2x.length];
         b.method_25355(class_2561.method_43469("bonfie.director.btn.speed", new Object[]{fmtSpeed(this.ed.speed)}));
      });
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   float rangeMax() {
      return switch (eZ.$SwitchMap$ru$bonfiemod$director$DirectorAnim$Channel[this.ed.channel.ordinal()]) {
         case 1 -> 180.0F;
         case 2 -> 24.0F;
         case 3 -> 3.0F;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   eS rowAt(double my) {
      if (my < this.tlY + 52 - 2) {
         return null;
      } else if (my < this.tlY + 64 - 2) {
         return eS.BONE;
      } else {
         return my < this.tlY + 76 - 2 ? eS.POSE : eS.FACE;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean method_25403(double mx, double my, int button, double dx, double dy) {
      switch (eZ.$SwitchMap$ru$bonfiemod$client$director$DirectorEditorScreen$Drag[this.drag.ordinal()]) {
         case 1:
            this.ed.camera.orbit(mx - this.lastMouseX, my - this.lastMouseY);
            break;
         case 2:
            this.ed.camera.slide(mx - this.lastMouseX, my - this.lastMouseY);
            break;
         case 3:
            this.gizmo.drag(mx, my);
            break;
         case 4:
            float var11 = this.xToTime(mx);
            this.ed.setTime(method_25442() ? var11 : eY.snapTime(var11));
            break;
         case 5:
            float var10 = this.ed.viewTo() - this.ed.viewFrom();
            this.dragShift = this.clampShift((float)((mx - this.dragStartX) / (this.rulerX1 - this.rulerX0) * var10));
            this.ed.time = this.dragKeyTime + this.dragShift;
         case 6:
            break;
         default:
            return super.method_25403(mx, my, button, dx, dy);
      }

      this.lastMouseX = mx;
      this.lastMouseY = my;
      return true;
   }

   void openFolder() {
      try {
         class_156.method_668().method_672(fT.ensureFolder().toFile());
      } catch (IOException var2) {
         this.toast(class_2561.method_43471("bonfie.director.msg.folder_failed").method_27692(class_124.field_1061));
      }
   }

   float xToTime(double x) {
      float var3 = this.ed.viewFrom();
      float var4 = this.ed.viewTo() - var3;
      float var5 = (float)(var3 + (x - this.rulerX0) / (this.rulerX1 - this.rulerX0) * var4);
      return class_3532.method_15363(var5, 0.0F, this.ed.anim.length);
   }

   void renderTimeline(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.tlY + 40;
      fW.text(ctx, class_2561.method_43471("bonfie.director.design.seconds"), 6, var4 + 1, 53, -4806203);
      ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.director.row.bone"), 4, this.tlY + 52, -4806203, false);
      ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.director.row.pose"), 4, this.tlY + 64, -4806203, false);
      ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.director.row.face"), 4, this.tlY + 76, -4806203, false);
      ctx.method_51439(
         this.field_22793,
         class_2561.method_43471("bonfie.director.length_label"),
         this.lengthField.method_46426() - 34,
         this.lengthField.method_46427() + 2,
         -4806203,
         false
      );
      fW.text(
         ctx,
         class_2561.method_43469("bonfie.director.design.time", new Object[]{fmt(this.ed.time), fmt(this.ed.anim.length)}),
         this.field_22789 - 111,
         this.tlY + 28,
         103,
         -726025
      );
      ctx.method_25294(this.rulerX0, var4, this.rulerX1 + 1, var4 + 9, 1610612736);
      float var5 = this.ed.viewFrom();
      float var6 = this.ed.viewTo();
      float var7 = var6 - var5;
      float var8 = var7 <= 1.0F ? 0.05F : (var7 <= 2.0F ? 0.25F : (var7 <= 6.0F ? 0.5F : (var7 <= 20.0F ? 1.0F : (var7 <= 60.0F ? 5.0F : 10.0F))));
      int var9 = var8 < 0.1F ? 5 : 4;
      long var10 = (long)Math.ceil(var5 / var8 - 1.0E-4);

      for (long var12 = var10; (float)var12 * var8 <= var6 + 1.0E-4F; var12++) {
         float var14 = (float)var12 * var8;
         int var15 = this.timeToX(var14);
         boolean var16 = var8 >= 1.0F || var12 % var9 == 0L;
         ctx.method_25294(var15, var4 + (var16 ? 0 : 5), var15 + 1, var4 + 9, var16 ? -5200712 : -9806224);
         if (var16 && var15 + 2 + 20 < this.rulerX1) {
            ctx.method_51439(this.field_22793, class_2561.method_43470(fmt0(var14)), var15 + 2, var4 + 1, -7700592, false);
         }
      }

      if (var7 < this.ed.anim.length - 0.001F) {
         int var21 = this.rulerX0 + Math.round((this.rulerX1 - this.rulerX0) * (var5 / this.ed.anim.length));
         int var13 = this.rulerX0 + Math.round((this.rulerX1 - this.rulerX0) * (var6 / this.ed.anim.length));
         ctx.method_25294(var21, var4 - 2, Math.max(var21 + 2, var13), var4 - 1, -28220);
      }

      int var22 = this.tlY + 52 + 3;
      int var23 = this.tlY + 64 + 3;
      int var24 = this.tlY + 76 + 3;

      for (int var18 : new int[]{var22, var23, var24}) {
         ctx.method_25294(this.rulerX0, var18 - 4, this.rulerX1 + 1, var18 + 5, 805306368);
      }

      ctx.method_44379(this.rulerX0 - 3, var4 - 2, this.rulerX1 + 4, this.tlY + 76 + 10);
      float var26 = this.drag == fd.KEYS ? this.dragShift : 0.0F;
      sf var28 = this.ed.actor().track(this.ed.bone, false);
      if (var28 != null) {
         for (sj var35 : var28.channel(this.ed.channel)) {
            boolean var19 = this.ed.isSelected(this.ed.bone, this.ed.channel, var35.t);
            this.keyMark(ctx, var35.t + (var19 ? var26 : 0.0F), var22, var19, -11686);
         }
      }

      for (float var36 : this.ed.poseKeyTimes()) {
         boolean var40 = this.ed.isPoseTimeSelected(var36);
         this.keyMark(ctx, var36 + (var40 ? var26 : 0.0F), var23, var40, -2056112);
      }

      for (si var37 : this.ed.actor().face) {
         boolean var41 = this.ed.isFaceSelected(var37.t);
         this.keyMark(ctx, var37.t + (var41 ? var26 : 0.0F), var24, var41, -8399105);
      }

      for (float var38 : this.ed.cameraKeyTimes()) {
         if (this.visible(var38)) {
            int var42 = this.timeToX(var38);
            ctx.method_25294(var42 - 1, var4 + 6, var42 + 2, var4 + 9, Math.abs(var38 - this.ed.time) < 0.026F ? -1 : -8519782);
         }
      }

      if (this.visible(this.ed.time)) {
         int var33 = this.timeToX(this.ed.time);
         ctx.method_25294(var33, var4 - 1, var33 + 1, this.tlY + 76 + 9, -45173);
      }

      ctx.method_44380();
      if (this.drag == fd.BOX) {
         int var34 = (int)Math.min(this.boxX0, this.lastMouseX);
         int var39 = (int)Math.max(this.boxX0, this.lastMouseX);
         int var43 = (int)Math.min(this.boxY0, this.lastMouseY);
         int var20 = (int)Math.max(this.boxY0, this.lastMouseY);
         ctx.method_25294(var34, var43, var39, var20, 810928383);
         ctx.method_49601(var34, var43, Math.max(1, var39 - var34), Math.max(1, var20 - var43), -11155201);
      }
   }

   static String fmt0(float v) {
      return Math.abs(v - Math.round(v)) < 1.0E-4F ? Integer.toString(Math.round(v)) : String.format(Locale.ROOT, "%.2f", v).replaceAll("0+$", "");
   }

   int bonesBottom() {
      return this.tlY - 2;
   }

    static /* synthetic */ class_327 access$300(fh fh2) {
        return fh2.field_22793;
    }

    static /* synthetic */ class_327 access$100(fh fh2) {
        return fh2.field_22793;
    }

    static /* synthetic */ class_327 access$000(fh fh2) {
        return fh2.field_22793;
    }

    static /* synthetic */ class_327 access$400(fh fh2) {
        return fh2.field_22793;
    }

    static /* synthetic */ void access$500(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ void access$900(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ class_327 access$200(fh fh2) {
        return fh2.field_22793;
    }

    static /* synthetic */ void access$600(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ void access$700(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ void access$800(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ void access$1000(fh fh2) {
        fh2.method_41843();
    }

    static /* synthetic */ void access$1100(fh fh2) {
        fh2.method_41843();
    }

}
