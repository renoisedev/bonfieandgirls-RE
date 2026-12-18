package ru.bonfiemod.novel;

import java.util.Locale;

public enum NovelPose {
   NONE(0, ""),
   NEUTRAL(1, "animation.novel.neutral"),
   CUTE(2, "animation.novel.cute"),
   FLIRT(3, "animation.novel.flirt"),
   SAD(4, "animation.novel.sad"),
   ANGRY(5, "animation.novel.angry"),
   SHY(6, "animation.novel.shy"),
   PASSIONATE(7, "animation.novel.passionate"),
   SURPRISED(8, "animation.novel.surprised"),
   HAPPY(9, "animation.novel.happy"),
   THOUGHTFUL(10, "animation.novel.thoughtful"),
   CRYING(11, "animation.novel.crying");

   private final int id;
   private final String animation;

   private NovelPose(int var3, String var4) {
      this.id = var3;
      this.animation = var4;
   }

   public byte id() {
      return (byte)this.id;
   }

   public String animation() {
      return this.animation;
   }

   public static NovelPose byId(int id) {
      for (NovelPose var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return NONE;
   }

   public static NovelPose fromModel(String value) {
      if (value == null) {
         return NEUTRAL;
      } else {
         String var1 = value.trim().toLowerCase(Locale.ROOT);

         return switch (var1) {
            case "cute" -> CUTE;
            case "flirt" -> FLIRT;
            case "sad" -> SAD;
            case "angry" -> ANGRY;
            case "shy" -> SHY;
            case "passionate" -> PASSIONATE;
            case "surprised" -> SURPRISED;
            case "happy" -> HAPPY;
            case "thoughtful" -> THOUGHTFUL;
            case "crying" -> CRYING;
            default -> NEUTRAL;
         };
      }
   }
}
