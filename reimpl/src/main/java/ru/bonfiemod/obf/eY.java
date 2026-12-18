package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class eY {
   final Deque<eV> redo;
   long lastNano;
   public boolean dirty;
   static final double PLAYER_GAP = 1.2;
   public String ease;
   public int actorScroll;
   public float time;
   final Deque<eV> undo;
   public float viewFrom;
   public final List<eT> selection;
   public boolean cameraView;
   public float snap;
   public String bone;
   public boolean keepVolume;
   public boolean allBones;
   Map<String, Map<sh, float[]>> clipboard;
   int holdTimer;
   public sl anim = new sl();
   static eY current;
   List<eO> faceClip;
   public eW tab;
   boolean clipIsKeys;
   static final int UNDO_LIMIT = 120;
   public float speed;
   public float viewTo;
   public final eH camera;
   public int boneScroll;
   public boolean worldSpace;
   public final List<Integer> cast = new ArrayList<>();
   public String file;
   public int inspectorScroll;
   public int actor = 0;
   List<eP> keyClip;
   public boolean showIk;
   public eX tool;
   public boolean showSkeleton;
   public boolean playing;
   public static final String FACE = "#face";
   public boolean showOnion;
   public boolean showRings;
   public sh channel;
   boolean hudWasHidden;

   public void tick() {
      if (++this.holdTimer >= 20) {
         this.holdTimer = 0;
         this.holdAll();
      }
   }

   static se actorFor(GirlEntity girl, double[] anchor) {
      se var2 = new se();
      var2.kind = "girl";
      var2.type = eJ.typeId(girl);
      var2.rig = girl.girlAssetId();
      if (anchor != null) {
         placeRelative(var2, anchor, girl.method_23317(), girl.method_23318(), girl.method_23321(), girl.method_36454());
      }

      return var2;
   }

   public Set<Float> poseKeyTimes() {
      LinkedHashSet<java.lang.Float> var1 = new LinkedHashSet();

      for (sf var3 : this.actor().bones.values()) {
         for (sh var7 : sh.values()) {
            for (sj var9 : var3.channel(var7)) {
               var1.add(var9.t);
            }
         }
      }

      return var1;
   }

   public int pasteKeys(float at) {
      if (this.keyClip == null) {
         return 0;
      } else {
         this.pushUndo();
         this.selection.clear();
         se var2 = this.actor();
         int var3 = 0;

         for (eP var5 : this.keyClip) {
            float var6 = snapTime(at + var5.dt());
            if (!(var6 > this.anim.length + 1.0E-4F) && eG.isPlayerBone(var5.bone()) == var2.isPlayer()) {
               setKey(var2, var5.bone(), var5.channel(), var6, var5.v(), var5.ease());
               sj var7 = find(var2.track(var5.bone(), true).channel(var5.channel()), var6);
               if (var7 != null) {
                  var7.ease = var5.ease();
               }

               this.selection.add(new eT(var5.bone(), var5.channel(), var6));
               var3++;
            }
         }

         if (!var2.isPlayer()) {
            for (eO var9 : this.faceClip) {
               float var10 = snapTime(at + var9.dt());
               if (!(var10 > this.anim.length + 1.0E-4F)) {
                  var2.face.removeIf(k -> Math.abs(k.t - var10) < 0.026F);
                  si var11 = var9.key().copy();
                  var11.t = var10;
                  var2.face.add(var11);
                  this.selection.add(new eT("#face", null, var10));
                  var3++;
               }
            }

            var2.face.sort((x, y) -> Float.compare(x.t, y.t));
         }

         this.dirty = true;
         return var3;
      }
   }

   public boolean isFaceSelected(float t) {
      for (eT var3 : this.selection) {
         if (var3.isFace() && Math.abs(var3.t() - t) < 0.026F) {
            return true;
         }
      }

      return false;
   }

   public boolean isPoseTimeSelected(float t) {
      for (eT var3 : this.selection) {
         if (!var3.isFace() && Math.abs(var3.t() - t) < 0.026F) {
            return true;
         }
      }

      return false;
   }

   public boolean hasClipboard() {
      return this.clipboard != null;
   }

   public se actor() {
      return this.anim.actors.get(this.actor);
   }

   public void close() {
      int[] var1 = this.girlIds();
      fI.clear();
      fR.clear();
      eM.clear();
      eJ.release(var1);
      class_310 var2 = class_310.method_1551();
      this.camera.release(var2);
      var2.field_1690.field_1842 = this.hudWasHidden;
      if (current == this) {
         current = null;
      }
   }

   public boolean addPlayer() {
      if (this.playerIndex() < 0 && this.anim.actors.size() < 6) {
         double[] var1 = this.anchor();
         if (var1 == null) {
            return false;
         } else {
            GirlEntity var2 = this.girl(this.actor);
            if (var2 == null) {
               var2 = this.girl(0);
            }

            if (var2 == null) {
               return false;
            } else {
               this.pushUndo();
               se var3 = new se();
               var3.kind = "player";
               double[] var4 = sm.toWorld(var2.method_23317(), var2.method_23321(), var2.method_36454(), 0.0, 1.2);
               placeRelative(var3, var1, var4[0], var2.method_23318(), var4[1], var2.method_36454() + 180.0F);
               this.anim.actors.add(var3);
               this.cast.add(-1);
               this.actor = this.anim.actors.size() - 1;
               this.selection.clear();
               this.bone = "torso";
               this.bindAll();
               this.dirty = true;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public float viewTo() {
      float var1 = this.viewTo <= 0.0F ? this.anim.length : Math.min(this.viewTo, this.anim.length);
      return var1 - this.viewFrom() < 0.25F ? Math.min(this.anim.length, this.viewFrom() + 0.25F) : var1;
   }

   public void updateView(class_310 mc, class_1297 focus) {
      double[] var3 = this.cameraView ? this.cameraPose() : null;
      if (var3 != null) {
         this.camera.shot(mc, focus, var3);
      } else {
         this.camera.update(mc, focus);
      }
   }

   public sj keyHere() {
      sf var1 = this.actor().track(this.bone, false);
      return var1 == null ? null : find(var1.channel(this.channel), this.time);
   }

   public double[] anchor() {
      for (int var1 = 0; var1 < this.anim.actors.size(); var1++) {
         GirlEntity var2 = this.girl(var1);
         if (var2 != null) {
            if (var1 == 0) {
               return new double[]{var2.method_23317(), var2.method_23318(), var2.method_23321(), var2.method_36454()};
            }

            se var3 = this.anim.actors.get(var1);
            float var4 = sl.wrapDegrees(var2.method_36454() - var3.yaw);
            double[] var5 = sm.toWorld(0.0, 0.0, var4, var3.offset[0], var3.offset[2]);
            return new double[]{var2.method_23317() - var5[0], var2.method_23318() - var3.offset[1], var2.method_23321() - var5[1], var4};
         }
      }

      return null;
   }

   public boolean canRedo() {
      return !this.redo.isEmpty();
   }

   public void setEaseHere(String e) {
      this.ease = e;
      sj var2 = this.keyHere();
      if (var2 != null) {
         this.pushUndo();
         var2.ease = e;
         this.dirty = true;
      }
   }

   public void selectAll() {
      this.selectRange(0.0F, this.anim.length, false, true, true, false);
   }

   static se actorFor(GirlEntity girl, class_1297 anchor) {
      return actorFor(girl, anchor == girl ? null : new double[]{anchor.method_23317(), anchor.method_23318(), anchor.method_23321(), anchor.method_36454()});
   }

   public float[] value() {
      return this.value(this.bone, this.channel);
   }

   public boolean canUndo() {
      return !this.undo.isEmpty();
   }

   public float[] value(String boneName, sh c) {
      float[] var3 = new float[3];
      sf var4 = this.actor().track(boneName, false);
      if (var4 == null || !sm.sample(var4.channel(c), this.time, var3)) {
         float var5 = c.neutral();
         var3[0] = var3[1] = var3[2] = var5;
      }

      return var3;
   }

   public void recapturePlacement() {
      double[] var1 = this.anchor();
      if (var1 != null) {
         this.pushUndo();
         int var2 = this.playerIndex();
         double[] var3 = var2 >= 0 ? this.worldOf(var2, var1) : null;
         if (var2 == 0) {
            for (int var4 = 1; var4 < this.anim.actors.size(); var4++) {
               GirlEntity var5 = this.girl(var4);
               if (var5 != null) {
                  placeRelative(this.anim.actors.get(var4), var3, var5.method_23317(), var5.method_23318(), var5.method_23321(), var5.method_36454());
               }
            }
         } else {
            for (int var6 = 1; var6 < this.anim.actors.size(); var6++) {
               GirlEntity var7 = this.girl(var6);
               if (var7 != null) {
                  placeRelative(this.anim.actors.get(var6), var1, var7.method_23317(), var7.method_23318(), var7.method_23321(), var7.method_36454());
               }
            }

            if (var3 != null) {
               placeRelative(this.anim.actors.get(var2), var1, var3[0], var3[1], var3[2], (float)var3[3]);
            }
         }

         this.dirty = true;
      }
   }

   public void deleteKeyHere() {
      sf var1 = this.actor().track(this.bone, false);
      if (var1 != null) {
         sj var2 = find(var1.channel(this.channel), this.time);
         if (var2 != null) {
            this.pushUndo();
            var1.channel(this.channel).remove(var2);
            if (var1.isEmpty()) {
               this.actor().bones.remove(this.bone);
            }

            this.dirty = true;
         }
      }
   }

   void retime(UnaryOperator<Float> map) {
      List<eQ> var2 = this.resolve();
      List<eR> var3 = this.resolveFace();
      if (!var2.isEmpty() || !var3.isEmpty()) {
         this.pushUndo();
         this.selection.clear();
         Set<java.lang.Object> var4 = Collections.newSetFromMap(new IdentityHashMap());
         java.util.List<java.util.List<sj>> var5 = new ArrayList<>();

         for (eQ var7 : var2) {
            var7.key().t = map.apply(var7.key().t);
            var4.add(var7.key());
            var5.add(var7.list());
            this.selection.add(new eT(var7.sel().bone(), var7.sel().channel(), var7.key().t));
         }

         for (eR var12 : var3) {
            var12.key().t = map.apply(var12.key().t);
            var4.add(var12.key());
            this.selection.add(new eT("#face", null, var12.key().t));
         }

         for (List<sj> var13 : var5) {
            var13.sort((x, y) -> Float.compare(x.t, y.t));

            for (int var8 = var13.size() - 1; var8 > 0; var8--) {
               if (!(Math.abs(((sj)var13.get(var8)).t - ((sj)var13.get(var8 - 1)).t) >= 0.026F)) {
                  var13.remove(var4.contains(var13.get(var8 - 1)) && !var4.contains(var13.get(var8)) ? var8 : var8 - 1);
               }
            }
         }

         List<si> var11 = this.actor().face;
         var11.sort((x, y) -> Float.compare(x.t, y.t));

         for (int var14 = var11.size() - 1; var14 > 0; var14--) {
            if (!(Math.abs(((si)var11.get(var14)).t - ((si)var11.get(var14 - 1)).t) >= 0.026F)) {
               var11.remove(var4.contains(var11.get(var14 - 1)) && !var4.contains(var11.get(var14)) ? var14 : var14 - 1);
            }
         }

         this.dirty = true;
      }
   }

   public void redo() {
      if (!this.redo.isEmpty()) {
         this.undo.push(this.step());
         this.restore(this.redo.pop());
      }
   }

   public List<Float> cameraKeyTimes() {
      ArrayList<java.lang.Float> var1 = new ArrayList();
      if (this.anim.camera != null) {
         for (sj var3 : this.anim.camera.position) {
            var1.add(var3.t);
         }
      }

      return var1;
   }

   public void resetBone() {
      if (this.actor().bones.containsKey(this.bone)) {
         this.pushUndo();
         this.actor().bones.remove(this.bone);
         this.dirty = true;
      }
   }

   public void frame() {
      long var1 = System.nanoTime();
      if (this.playing) {
         float var3 = (float)(var1 - this.lastNano) / 1.0E9F * this.speed;
         this.time += var3;
         if (this.time >= this.anim.length) {
            if (this.anim.loop) {
               this.time = this.time % this.anim.length;
            } else {
               this.time = this.anim.length;
               this.playing = false;
            }
         }

         this.followPlayhead();
      }

      this.lastNano = var1;
   }

   public boolean addGirl(GirlEntity girl) {
      if (!this.cast.contains(girl.method_5628()) && this.anim.actors.size() < 6) {
         double[] var2 = this.anchor();
         if (var2 == null) {
            return false;
         } else {
            this.pushUndo();
            this.anim.actors.add(actorFor(girl, var2));
            this.cast.add(girl.method_5628());
            this.actor = this.anim.actors.size() - 1;
            this.selection.clear();
            this.bindAll();
            this.holdAll();
            return true;
         }
      } else {
         return false;
      }
   }

   void setCameraKey(List<sj> keys, float[] v) {
      sj var3 = find(keys, this.time);
      if (var3 != null) {
         var3.v = v;
      } else {
         int var4 = 0;

         while (var4 < keys.size() && ((sj)keys.get(var4)).t < this.time) {
            var4++;
         }

         keys.add(var4, new sj(this.time, v[0], v[1], v[2], this.ease));
      }
   }

   public boolean keyCamera() {
      double[] var1 = this.anchor();
      double[] var2 = this.camera.shown();
      if (var1 != null && var2 != null) {
         this.pushUndo();
         float[][] var3 = sm.cameraKey(var1, var2[0], var2[1], var2[2], (float)var2[3], (float)var2[4]);
         if (this.anim.camera == null) {
            this.anim.camera = new sg();
         }

         sj var4 = neighbour(this.anim.camera.rotation, this.time);
         if (var4 != null) {
            var3[1][1] = var4.v[1] + sl.wrapDegrees(var3[1][1] - var4.v[1]);
         }

         this.setCameraKey(this.anim.camera.position, var3[0]);
         this.setCameraKey(this.anim.camera.rotation, var3[1]);
         this.dirty = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean isPlayerActor() {
      return this.actor().isPlayer();
   }

   public void resetView() {
      this.viewFrom = 0.0F;
      this.viewTo = -1.0F;
   }

   public static eY current() {
      return current;
   }

   public void editFace(Consumer<si> change) {
      this.pushUndo();
      List<si> var2 = this.actor().face;
      si var3 = null;

      for (si var5 : var2) {
         if (Math.abs(var5.t - this.time) < 0.026F) {
            var3 = var5;
         }
      }

      if (var3 == null) {
         si var6 = this.faceNow();
         var3 = var6 == null ? new si() : var6.copy();
         var3.t = this.time;
         var2.add(var3);
         var2.sort((x, y) -> Float.compare(x.t, y.t));
      }

      change.accept(var3);
      this.dirty = true;
   }

   public void replace(sl a, String fileName) {
      this.pushUndo();
      ArrayList<java.lang.Integer> var3 = new ArrayList();

      for (int var5 : this.cast) {
         if (var5 >= 0 && byId(var5) != null) {
            var3.add(var5);
         }
      }

      ArrayList var9 = new ArrayList();
      int var10 = 0;
      Iterator var6 = a.actors.iterator();

      while (var6.hasNext()) {
         se var7 = (se)var6.next();
         if (var7.isPlayer()) {
            var9.add(-1);
         } else if (var10 < var3.size()) {
            var9.add((Integer)var3.get(var10++));
         } else {
            var6.remove();
         }
      }

      if (var10 == 0 && !var3.isEmpty()) {
         GirlEntity var11 = byId((Integer)var3.get(0));
         a.actors.add(0, actorFor(var11, (double[])null));
         var9.add(0, (Integer)var3.get(var10++));
         if (a.actors.size() > 1) {
            a.actors.get(1).offset = new double[]{0.0, 0.0, 1.2};
            a.actors.get(1).yaw = 180.0F;
         }
      }

      ArrayList<Integer> var12 = new ArrayList<>(this.cast);
      this.cast.clear();
      this.cast.addAll(var9);
      this.anim = a;
      double[] var13 = this.anchor();

      while (var10 < var3.size() && var13 != null && a.actors.size() < 6) {
         int var8 = (Integer)var3.get(var10++);
         a.actors.add(actorFor(byId(var8), var13));
         this.cast.add(var8);
      }

      eJ.release(var12.stream().filter(id -> id >= 0 && !this.cast.contains(id)).mapToInt(Integer::intValue).toArray());
      this.file = fileName;
      this.actor = 0;
      this.time = 0.0F;
      this.playing = false;
      this.selection.clear();
      this.viewFrom = 0.0F;
      this.viewTo = -1.0F;
      this.bindAll();
      this.dirty = false;
   }

   public int duplicateSelected() {
      return !this.copyKeys() ? 0 : this.pasteKeys(this.selectedSpan()[1] + 0.05F);
   }

   public void mirrorPose(boolean oneSide) {
      Map<java.lang.String, java.util.Map<sh, float[]>> var2 = this.snapshot();
      this.pushUndo();
      HashMap<java.lang.String, java.util.Map<sh, float[]>> var3 = new HashMap();

      for (Entry var5 : var2.entrySet()) {
         String var6 = (String)var5.getKey();
         String var7 = eG.mirrorOf(var6);
         if (!oneSide || var7 != null && eG.isRight(var6)) {
            String var8 = var7 == null ? var6 : var7;
            HashMap var9 = new HashMap();

            for (Entry<sh, float[]> var11 : (Iterable<Entry<sh, float[]>>)(((Map)var5.getValue()).entrySet())) {
               var9.put((sh)var11.getKey(), eG.mirrorValue((sh)var11.getKey(), (float[])var11.getValue()));
            }

            var3.put(var8, var9);
         }
      }

      if (!oneSide) {
         for (String var14 : var2.keySet()) {
            if (!var3.containsKey(var14)) {
               HashMap var16 = new HashMap();

               for (sh var20 : (Iterable<sh>)(((Map)var2.get(var14)).keySet())) {
                  float var21 = var20.neutral();
                  var16.put(var20, new float[]{var21, var21, var21});
               }

               var3.put(var14, var16);
            }
         }
      }

      for (Entry var15 : var3.entrySet()) {
         for (Entry var19 : (Iterable<Entry>)(((Map)var15.getValue()).entrySet())) {
            setKey(this.actor(), (String)var15.getKey(), (sh)var19.getKey(), this.time, (float[])var19.getValue(), this.ease);
         }
      }

      this.dirty = true;
   }

   static double round(double v) {
      return Math.round(v * 1000.0) / 1000.0;
   }

   public void panView(float dt) {
      if (!(this.viewTo <= 0.0F)) {
         float var2 = this.viewTo() - this.viewFrom();
         float var3 = Math.max(0.0F, Math.min(this.anim.length - var2, this.viewFrom() + dt));
         this.viewFrom = var3;
         this.viewTo = var3 + var2;
      }
   }

   List<eR> resolveFace() {
      ArrayList<eR> var1 = new ArrayList();

      for (eT var3 : this.selection) {
         if (var3.isFace()) {
            for (si var5 : this.actor().face) {
               if (Math.abs(var5.t - var3.t()) < 0.026F) {
                  var1.add(new eR(var5, var3));
                  break;
               }
            }
         }
      }

      return var1;
   }

   public void keyPose() {
      this.pushUndo();
      se var1 = this.actor();

      for (Entry<java.lang.String, sf> var3 : new ArrayList<>(var1.bones.entrySet())) {
         for (sh var7 : sh.values()) {
            if (!((sf)var3.getValue()).channel(var7).isEmpty()) {
               setKey(var1, (String)var3.getKey(), var7, this.time, this.value((String)var3.getKey(), var7), this.ease);
            }
         }
      }

      this.dirty = true;
   }

   public void pastePose() {
      if (this.clipboard != null) {
         this.pushUndo();

         for (Entry<java.lang.String, java.util.Map<sh, float[]>> var2 : this.clipboard.entrySet()) {
            for (Entry<sh, float[]> var4 : (Iterable<Entry<sh, float[]>>)(((Map)var2.getValue()).entrySet())) {
               setKey(this.actor(), (String)var2.getKey(), (sh)var4.getKey(), this.time, (float[])var4.getValue(), this.ease);
            }
         }

         this.dirty = true;
      }
   }

   public void deleteCameraKeyHere() {
      if (this.cameraKeyHere()) {
         this.pushUndo();
         this.anim.camera.position.remove(find(this.anim.camera.position, this.time));
         sj var1 = find(this.anim.camera.rotation, this.time);
         if (var1 != null) {
            this.anim.camera.rotation.remove(var1);
         }

         if (this.anim.camera.isEmpty()) {
            this.anim.camera = null;
         }

         this.dirty = true;
      }
   }

   List<eQ> resolve() {
      ArrayList<eQ> var1 = new ArrayList();

      for (eT var3 : this.selection) {
         if (!var3.isFace()) {
            sf var4 = this.actor().track(var3.bone(), false);
            if (var4 != null) {
               List<sj> var5 = var4.channel(var3.channel());
               sj var6 = find(var5, var3.t());
               if (var6 != null) {
                  var1.add(new eQ(var5, var6, var3));
               }
            }
         }
      }

      return var1;
   }

   List<eT> hitsAt(eS row, float t) {
      ArrayList<eT> var3 = new ArrayList();
      se var4 = this.actor();
      switch (row) {
         case BONE:
            sf var13 = var4.track(this.bone, false);
            sj var15 = var13 == null ? null : find(var13.channel(this.channel), t);
            if (var15 != null) {
               var3.add(new eT(this.bone, this.channel, var15.t));
            }
            break;
         case POSE:
            for (Entry var14 : var4.bones.entrySet()) {
               for (sh var10 : sh.values()) {
                  sj var11 = find(((sf)var14.getValue()).channel(var10), t);
                  if (var11 != null) {
                     var3.add(new eT((String)var14.getKey(), var10, var11.t));
                  }
               }
            }
            break;
         case FACE:
            for (si var6 : var4.face) {
               if (Math.abs(var6.t - t) < 0.026F) {
                  var3.add(new eT("#face", null, var6.t));
               }
            }
      }

      return var3;
   }

   Map<String, Map<sh, float[]>> snapshot() {
      HashMap<java.lang.String, java.util.Map<sh, float[]>> var1 = new HashMap();

      for (Entry<java.lang.String, sf> var3 : this.actor().bones.entrySet()) {
         HashMap<sh, float[]> var4 = new HashMap();

         for (sh var8 : sh.values()) {
            if (!((sf)var3.getValue()).channel(var8).isEmpty()) {
               var4.put(var8, this.value((String)var3.getKey(), var8));
            }
         }

         if (!var4.isEmpty()) {
            var1.put((String)var3.getKey(), var4);
         }
      }

      return var1;
   }

   public void scaleSelected(float f) {
      if (this.selectedMoments() >= 2) {
         float var2 = this.selectedSpan()[0];
         this.retime(t -> Math.min(this.anim.length, snapTime(var2 + (t - var2) * f)));
      }
   }

   public void zoomView(float at, float f) {
      float var3 = this.viewFrom();
      float var4 = this.viewTo();
      float var5 = Math.max(0.25F, Math.min(this.anim.length, (var4 - var3) * f));
      float var6 = var4 > var3 ? (at - var3) / (var4 - var3) : 0.5F;
      float var7 = Math.max(0.0F, Math.min(this.anim.length - var5, at - var6 * var5));
      this.viewFrom = var7;
      this.viewTo = var5 >= this.anim.length - 1.0E-4F ? -1.0F : var7 + var5;
   }

   public eY() {
      this.bone = "Body";
      this.channel = sh.ROTATION;
      this.time = 0.0F;
      this.playing = false;
      this.speed = 1.0F;
      this.snap = 5.0F;
      this.allBones = false;
      this.ease = "easeinoutsine";
      this.dirty = false;
      this.tab = eW.BONE;
      this.boneScroll = 0;
      this.actorScroll = 0;
      this.inspectorScroll = 0;
      this.showRings = true;
      this.showIk = false;
      this.showSkeleton = true;
      this.showOnion = false;
      this.tool = eX.ROTATE;
      this.worldSpace = false;
      this.keepVolume = false;
      this.camera = new eH();
      this.undo = new ArrayDeque<>();
      this.redo = new ArrayDeque<>();
      this.selection = new ArrayList<>();
      this.viewFrom = 0.0F;
      this.viewTo = -1.0F;
      this.cameraView = false;
   }

   void holdAll() {
      eJ.hold(this.girlIds());
   }

   public int[] girlIds() {
      return this.cast.stream().filter(id -> id >= 0).mapToInt(Integer::intValue).toArray();
   }

   public void fitLength() {
      float var1 = 0.0F;

      for (se var3 : this.anim.actors) {
         for (sf var5 : var3.bones.values()) {
            for (sh var9 : sh.values()) {
               for (sj var11 : var5.channel(var9)) {
                  var1 = Math.max(var1, var11.t);
               }
            }
         }

         for (si var15 : var3.face) {
            var1 = Math.max(var1, var15.t);
         }
      }

      for (float var13 : this.cameraKeyTimes()) {
         var1 = Math.max(var1, var13);
      }

      this.setLength(Math.max(0.1F, var1));
   }

   public float viewFrom() {
      return Math.max(0.0F, Math.min(this.viewFrom, this.anim.length));
   }

   public void togglePlay() {
      if (!this.playing && this.time >= this.anim.length - 0.001F) {
         this.time = 0.0F;
      }

      this.playing = !this.playing;
      this.lastNano = System.nanoTime();
   }

   public void deleteSelected() {
      List<eQ> var1 = this.resolve();
      List<eR> var2 = this.resolveFace();
      if (!var1.isEmpty() || !var2.isEmpty()) {
         this.pushUndo();

         for (eQ var4 : var1) {
            var4.list().remove(var4.key());
         }

         for (eR var6 : var2) {
            this.actor().face.remove(var6.key());
         }

         this.actor().bones.values().removeIf(sf::isEmpty);
         this.selection.clear();
         this.dirty = true;
      }
   }

   public void setTime(float t) {
      this.time = Math.max(0.0F, Math.min(this.anim.length, t));
   }

   static sj neighbour(List<sj> keys, float t) {
      sj var2 = null;
      float var3 = Float.MAX_VALUE;

      for (sj var5 : keys) {
         float var6 = Math.abs(var5.t - t);
         if (!(var6 < 0.026F) && !(var6 >= var3)) {
            var3 = var6;
            var2 = var5;
         }
      }

      return var2;
   }

   public void undo() {
      if (!this.undo.isEmpty()) {
         this.redo.push(this.step());
         this.restore(this.undo.pop());
      }
   }

   public void bindAll() {
      fI.clear();

      for (int var1 = 0; var1 < this.cast.size(); var1++) {
         int var3 = this.cast.get(var1) < 0 ? -4242 : this.cast.get(var1);
         fI.bind(var3, new fH(this.anim, var1, () -> this.time, -2));
      }
   }

   public boolean cameraKeyHere() {
      return this.anim.camera != null && find(this.anim.camera.position, this.time) != null;
   }

   static GirlEntity byId(int id) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && id >= 0) {
         return var1.field_1687.method_8469(id) instanceof GirlEntity var3 ? var3 : null;
      } else {
         return null;
      }
   }

   public double[] worldOf(int i, double[] anchor) {
      se var3 = this.anim.actors.get(i);
      if (i == 0) {
         return (double[])anchor.clone();
      } else {
         double[] var4 = sm.toWorld(anchor[0], anchor[2], (float)anchor[3], var3.offset[0], var3.offset[2]);
         return new double[]{var4[0], anchor[1] + var3.offset[1], var4[1], anchor[3] + var3.yaw};
      }
   }

   public void pushUndo() {
      this.undo.push(this.step());

      while (this.undo.size() > 120) {
         this.undo.removeLast();
      }

      this.redo.clear();
   }

   public void reverseSelected() {
      if (this.selectedMoments() >= 2) {
         float[] var1 = this.selectedSpan();
         this.retime(t -> snapTime(var1[0] + var1[1] - t));
      }
   }

   public boolean clipIsKeys() {
      return this.clipIsKeys && this.keyClip != null;
   }

   static void placeRelative(se a, double[] anchor, double x, double y, double z, float yaw) {
      double[] var9 = sm.toLocal(anchor[0], anchor[2], (float)anchor[3], x, z);
      a.offset = new double[]{round(var9[0]), round(y - anchor[1]), round(var9[1])};
      a.yaw = sl.wrapDegrees(yaw - (float)anchor[3]);
   }

   eV step() {
      return new eV(this.anim.toJson(), List.copyOf(this.cast));
   }

   public boolean copyKeys() {
      List<eQ> var1 = this.resolve();
      List<eR> var2 = this.resolveFace();
      if (var1.isEmpty() && var2.isEmpty()) {
         return false;
      } else {
         float var3 = this.selectedSpan()[0];
         this.keyClip = new ArrayList<>();
         this.faceClip = new ArrayList<>();

         for (eQ var5 : var1) {
            this.keyClip.add(new eP(var5.sel().bone(), var5.sel().channel(), var5.key().t - var3, (float[])var5.key().v.clone(), var5.key().ease));
         }

         for (eR var7 : var2) {
            this.faceClip.add(new eO(var7.key().t - var3, var7.key().copy()));
         }

         this.clipIsKeys = true;
         return true;
      }
   }

   public void removeActor(int i) {
      if (this.canRemove(i)) {
         this.pushUndo();
         if (i == 0) {
            double[] var2 = this.anchor();
            if (var2 != null) {
               double[] var3 = this.worldOf(1, var2);

               for (int var4 = 2; var4 < this.anim.actors.size(); var4++) {
                  double[] var5 = this.worldOf(var4, var2);
                  placeRelative(this.anim.actors.get(var4), var3, var5[0], var5[1], var5[2], (float)var5[3]);
               }
            }

            this.anim.actors.get(1).offset = new double[]{0.0, 0.0, 0.0};
            this.anim.actors.get(1).yaw = 0.0F;
         }

         int var6 = this.cast.remove(i);
         this.anim.actors.remove(i);
         if (var6 >= 0) {
            eJ.release(new int[]{var6});
         }

         if (this.actor >= this.anim.actors.size()) {
            this.actor = this.anim.actors.size() - 1;
         }

         this.selection.clear();
         this.bindAll();
      }
   }

   public void moveSelected(float dt) {
      if (!this.selection.isEmpty()) {
         float[] var2 = this.selectedSpan();
         float var3 = Math.max(-var2[0], Math.min(this.anim.length - var2[1], snapTime(dt)));
         if (!(Math.abs(var3) < 1.0E-4F)) {
            this.retime(t -> snapTime(t + var3));
         }
      }
   }

   public static sj find(List<sj> keys, float t) {
      for (sj var3 : keys) {
         if (Math.abs(var3.t - t) < 0.026F) {
            return var3;
         }
      }

      return null;
   }

   public static eY start(GirlEntity first) {
      if (current != null) {
         current.close();
      }

      eY var1 = new eY();
      var1.anim.name = "";
      var1.anim.actors.add(actorFor(first, first));
      var1.cast.add(first.method_5628());
      current = var1;
      class_310 var2 = class_310.method_1551();
      var1.hudWasHidden = var2.field_1690.field_1842;
      var2.field_1690.field_1842 = true;
      var1.camera.frontOf(first);
      var1.bindAll();
      var1.holdAll();
      return var1;
   }

   public static void setKey(se a, String boneName, sh c, float t, float[] v, String ease) {
      List<sj> var6 = a.track(boneName, true).channel(c);
      sj var7 = find(var6, t);
      if (var7 != null) {
         var7.v = new float[]{v[0], v[1], v[2]};
      } else {
         sj var8 = new sj(t, v[0], v[1], v[2], ease);
         int var9 = 0;

         while (var9 < var6.size() && ((sj)var6.get(var9)).t < t) {
            var9++;
         }

         var6.add(var9, var8);
      }
   }

   public void keyBone() {
      this.pushUndo();
      setKey(this.actor(), this.bone, this.channel, this.time, this.value(), this.ease);
      this.dirty = true;
   }

   public void setEaseSelected(String e) {
      this.ease = e;
      List<eQ> var2 = this.resolve();
      if (!var2.isEmpty()) {
         this.pushUndo();

         for (eQ var4 : var2) {
            var4.key().ease = e;
         }

         this.dirty = true;
      }
   }

   public void movePlayer(double right, double forward, float turn) {
      int var6 = this.playerIndex();
      double[] var7 = this.anchor();
      if (var6 >= 0 && var7 != null) {
         this.pushUndo();
         double[] var8 = this.worldOf(var6, var7);
         double[] var9 = sm.toWorld(var8[0], var8[2], (float)var8[3], right, forward);
         double[] var10 = new double[]{var9[0], var8[1], var9[1], var8[3] + turn};
         if (var6 > 0) {
            placeRelative(this.anim.actors.get(var6), var7, var10[0], var10[1], var10[2], (float)var10[3]);
         } else {
            for (int var11 = 1; var11 < this.anim.actors.size(); var11++) {
               double[] var12 = this.worldOf(var11, var7);
               placeRelative(this.anim.actors.get(var11), var10, var12[0], var12[1], var12[2], (float)var12[3]);
            }
         }

         this.dirty = true;
      }
   }

   public boolean applyPreset(Map<String, sf> bones, float seconds) {
      if (!this.isPlayerActor() && !bones.isEmpty()) {
         this.pushUndo();
         se var3 = this.actor();
         var3.bones.clear();
         var3.bones.putAll(bones);
         float var4 = (float)Math.ceil(Math.max(seconds, 0.1F) * 20.0F) / 20.0F;
         if (var4 > this.anim.length) {
            this.anim.length = Math.min(600.0F, var4);
         }

         this.selection.clear();
         this.time = 0.0F;
         this.dirty = true;
         return true;
      } else {
         return false;
      }
   }

   public void setLength(float len) {
      len = Math.max(0.1F, Math.min(600.0F, snapTime(len)));
      if (!(Math.abs(len - this.anim.length) < 1.0E-4F)) {
         this.pushUndo();
         this.anim.length = len;

         for (se var3 : this.anim.actors) {
            for (sf var5 : var3.bones.values()) {
               for (sh var9 : sh.values()) {
                  clampKeys(var5.channel(var9), len);
               }
            }

            for (si var12 : var3.face) {
               if (var12.t > len) {
                  var12.t = len;
               }
            }
         }

         if (this.anim.camera != null) {
            clampKeys(this.anim.camera.position, len);
            clampKeys(this.anim.camera.rotation, len);
         }

         if (this.time > len) {
            this.time = len;
         }

         this.dirty = true;
      }
   }

   public int cameraKeyCount() {
      return this.anim.camera == null ? 0 : this.anim.camera.position.size();
   }

   public void deleteFaceHere() {
      List<si> var1 = this.actor().face;
      if (var1.removeIf(k -> Math.abs(k.t - this.time) < 0.026F)) {
         this.dirty = true;
      }
   }

   public int playerIndex() {
      for (int var1 = 0; var1 < this.anim.actors.size(); var1++) {
         if (this.anim.actors.get(var1).isPlayer()) {
            return var1;
         }
      }

      return -1;
   }

   public void select(eS row, float t, eU mode) {
      List<eT> var4 = this.hitsAt(row, t);
      if (mode == eU.REPLACE) {
         this.selection.clear();
      }

      if (mode == eU.TOGGLE && !var4.isEmpty() && this.selection.containsAll(var4)) {
         this.selection.removeAll(var4);
      } else {
         for (eT var6 : var4) {
            if (!this.selection.contains(var6)) {
               this.selection.add(var6);
            }
         }
      }
   }

   void restore(eV s) {
      sl var2 = sl.fromJson(s.json());
      eJ.release(this.cast.stream().filter(id -> id >= 0 && !s.cast().contains(id)).mapToInt(Integer::intValue).toArray());
      this.cast.clear();
      this.cast.addAll(s.cast());
      this.anim = var2;
      this.selection.clear();
      this.holdAll();
      if (this.actor >= this.anim.actors.size()) {
         this.actor = this.anim.actors.size() - 1;
      }

      if (this.time > this.anim.length) {
         this.time = this.anim.length;
      }

      this.bindAll();
      this.dirty = true;
   }

   public static float snapTime(float t) {
      return Math.round(t * 20.0F) / 20.0F;
   }

   public si faceNow() {
      return sm.face(this.actor().face, this.time);
   }

   public boolean isSelected(String boneName, sh c, float t) {
      for (eT var5 : this.selection) {
         if (var5.bone().equals(boneName) && var5.channel() == c && Math.abs(var5.t() - t) < 0.026F) {
            return true;
         }
      }

      return false;
   }

   public String selectedEase() {
      List<eQ> var1 = this.resolve();
      return var1.isEmpty() ? null : ((eQ)var1.get(0)).key().ease;
   }

   public boolean canRemove(int i) {
      return this.anim.actors.size() > 1 && i >= 0 && i < this.anim.actors.size() ? i > 0 || this.anim.actors.get(0).isPlayer() : false;
   }

   public void copyPose() {
      this.clipboard = this.snapshot();
      this.clipIsKeys = false;
   }

   public void jumpKey(int dir) {
      float var2 = dir > 0 ? Float.MAX_VALUE : -Float.MAX_VALUE;
      boolean var3 = false;

      for (float var5 : this.poseKeyTimes()) {
         if (dir > 0 && var5 > this.time + 0.026F && var5 < var2) {
            var2 = var5;
            var3 = true;
         }

         if (dir < 0 && var5 < this.time - 0.026F && var5 > var2) {
            var2 = var5;
            var3 = true;
         }
      }

      for (si var8 : this.actor().face) {
         if (dir > 0 && var8.t > this.time + 0.026F && var8.t < var2) {
            var2 = var8.t;
            var3 = true;
         }

         if (dir < 0 && var8.t < this.time - 0.026F && var8.t > var2) {
            var2 = var8.t;
            var3 = true;
         }
      }

      if (this.tab == eW.CAMERA) {
         for (float var9 : this.cameraKeyTimes()) {
            if (dir > 0 && var9 > this.time + 0.026F && var9 < var2) {
               var2 = var9;
               var3 = true;
            }

            if (dir < 0 && var9 < this.time - 0.026F && var9 > var2) {
               var2 = var9;
               var3 = true;
            }
         }
      }

      if (var3) {
         this.time = var2;
      } else {
         this.time = dir > 0 ? this.anim.length : 0.0F;
      }

      this.playing = false;
   }

   public double[] cameraPose() {
      return sm.cameraAt(this.anim, this.anchor(), this.time);
   }

   public int selectedMoments() {
      ArrayList<java.lang.Float> var1 = new ArrayList();

      label23:
      for (eT var3 : this.selection) {
         for (float var5 : var1) {
            if (Math.abs(var5 - var3.t()) < 0.026F) {
               continue label23;
            }
         }

         var1.add(var3.t());
      }

      return var1.size();
   }

   public void followPlayhead() {
      if (!(this.viewTo <= 0.0F)) {
         float var1 = this.viewFrom();
         float var2 = this.viewTo();
         if (this.time < var1 || this.time > var2) {
            this.panView(this.time - var1 - (var2 - var1) * 0.1F);
         }
      }
   }

   static void clampKeys(List<sj> keys, float len) {
      for (sj var3 : keys) {
         if (var3.t > len) {
            var3.t = len;
         }
      }

      for (int var4 = keys.size() - 1; var4 > 0; var4--) {
         if (Math.abs(((sj)keys.get(var4)).t - ((sj)keys.get(var4 - 1)).t) < 1.0E-4F) {
            keys.remove(var4 - 1);
         }
      }
   }

   public boolean hasKeyClip() {
      return this.keyClip != null;
   }

   float[] selectedSpan() {
      float var1 = Float.MAX_VALUE;
      float var2 = -Float.MAX_VALUE;

      for (eT var4 : this.selection) {
         var1 = Math.min(var1, var4.t());
         var2 = Math.max(var2, var4.t());
      }

      return new float[]{var1, var2};
   }

   public void selectRange(float from, float to, boolean bones, boolean pose, boolean face, boolean add) {
      if (!add) {
         this.selection.clear();
      }

      float var7 = Math.min(from, to) - 0.026F;
      float var8 = Math.max(from, to) + 0.026F;
      se var9 = this.actor();

      for (Entry var11 : var9.bones.entrySet()) {
         for (sh var15 : sh.values()) {
            if (pose || bones && ((String)var11.getKey()).equals(this.bone) && var15 == this.channel) {
               for (sj var17 : ((sf)var11.getValue()).channel(var15)) {
                  eT var18 = new eT((String)var11.getKey(), var15, var17.t);
                  if (var17.t >= var7 && var17.t <= var8 && !this.selection.contains(var18)) {
                     this.selection.add(var18);
                  }
               }
            }
         }
      }

      if (face) {
         for (si var20 : var9.face) {
            eT var21 = new eT("#face", null, var20.t);
            if (var20.t >= var7 && var20.t <= var8 && !this.selection.contains(var21)) {
               this.selection.add(var21);
            }
         }
      }
   }

   public GirlEntity girl(int i) {
      class_310 var2 = class_310.method_1551();
      return var2.field_1687 != null && i >= 0 && i < this.cast.size() ? byId(this.cast.get(i)) : null;
   }

   public void setAxis(int axis, float v) {
      float[] var3 = this.value();
      var3[axis] = v;
      setKey(this.actor(), this.bone, this.channel, this.time, var3, this.ease);
      this.dirty = true;
   }
}
