package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public enum fo {
   TIMELINE("bonfie.director.topic.timeline", "bonfie.director.topic.timeline.body"),
   CHANNELS("bonfie.director.topic.channels", "bonfie.director.topic.channels.body"),
   SCENE("bonfie.director.topic.scene", "bonfie.director.topic.scene.body"),
   FILES("bonfie.director.topic.files", "bonfie.director.topic.files.body"),
   OVERVIEW("bonfie.director.topic.overview", "bonfie.director.topic.overview.body"),
   PLAYBACK("bonfie.director.topic.playback", "bonfie.director.topic.playback.body"),
   TOOLS("bonfie.director.topic.tools", "bonfie.director.topic.tools.body"),
   KEYS("bonfie.director.topic.keys", "bonfie.director.topic.keys.body"),
   SELECTION("bonfie.director.topic.selection", "bonfie.director.topic.selection.body"),
   ACTORS("bonfie.director.topic.actors", "bonfie.director.topic.actors.body"),
   EASING("bonfie.director.topic.easing", "bonfie.director.topic.easing.body"),
   POSE("bonfie.director.topic.pose", "bonfie.director.topic.pose.body"),
   LIBRARY("bonfie.director.topic.library", "bonfie.director.topic.library.body"),
   HOTKEYS("bonfie.director.topic.hotkeys", "bonfie.director.topic.hotkeys.body"),
   TIPS("bonfie.director.topic.tips", "bonfie.director.topic.tips.body"),
   SHOT("bonfie.director.topic.shot", "bonfie.director.topic.shot.body"),
   PLAYER("bonfie.director.topic.player", "bonfie.director.topic.player.body"),
   LOOPS("bonfie.director.topic.loops", "bonfie.director.topic.loops.body"),
   QUICKSTART("bonfie.director.topic.quickstart", "bonfie.director.topic.quickstart.body"),
   FACE("bonfie.director.topic.face", "bonfie.director.topic.face.body"),
   BONES("bonfie.director.topic.bones", "bonfie.director.topic.bones.body"),
   CAMERA("bonfie.director.topic.camera", "bonfie.director.topic.camera.body");

   // $VF: synthetic field
   private static final fo[] $VALUES = $values();
   public final String bodyKey;
   public final String titleKey;

   public class_2561 title() {
      return class_2561.method_43471(this.titleKey);
   }

   public class_2561 body() {
      return class_2561.method_43471(this.bodyKey);
   }

   private fo(String var3, String var4) {
      this.titleKey = var3;
      this.bodyKey = var4;
   }
}
