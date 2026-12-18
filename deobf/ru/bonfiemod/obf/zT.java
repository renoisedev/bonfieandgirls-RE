package ru.bonfiemod.obf;

import net.minecraft.class_3532;
import ru.bonfiemod.entity.face.FaceEmotion;

public final class zT {
   public static final float MAX_STRENGTH = 2.0F;
   public static final float BASE_STRENGTH = 0.88F;

   public static float damageMultiplier(float health, int durability, float hurt) {
      if (!(health <= 0.0F) && durability > 0) {
         float var3 = Math.min(class_3532.method_15363(health, 0.0F, 1.0F), class_3532.method_15363(durability / 100.0F, 0.0F, 1.0F));
         return (0.16F + 0.84F * var3) * (1.0F - 0.84F * class_3532.method_15363(hurt / 10.0F, 0.0F, 1.0F));
      } else {
         return 0.0F;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float strength(FaceEmotion emotion, int power, int blush, float health, int durability, float hurt) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lru/bonfiemod/entity/face/FaceEmotion; with value 4
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:356)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1014)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:154)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:891)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:91)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1326)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getstatic ru/bonfiemod/entity/face/FaceEmotion.SLEEP Lru/bonfiemod/entity/face/FaceEmotion;
      // 04: if_acmpeq 12
      // 07: fload 3
      // 08: fconst_0
      // 09: fcmpg
      // 0a: ifle 12
      // 0d: iload 4
      // 0f: ifgt 14
      // 12: fconst_0
      // 13: freturn
      // 14: getstatic ru/bonfiemod/obf/zS.$SwitchMap$ru$bonfiemod$entity$face$FaceEmotion [I
      // 17: aload 0
      // 18: invokevirtual ru/bonfiemod/entity/face/FaceEmotion.ordinal ()I
      // 1b: iaload
      // 1c: tableswitch 84 1 17 92 96 101 106 106 111 111 116 116 121 121 121 126 131 135 140 145
      // 70: new java/lang/IncompatibleClassChangeError
      // 73: dup
      // 74: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 77: athrow
      // 78: fconst_0
      // 79: goto af
      // 7c: ldc 0.2
      // 7e: goto af
      // 81: ldc 0.28
      // 83: goto af
      // 86: ldc 0.45
      // 88: goto af
      // 8b: ldc 0.7
      // 8d: goto af
      // 90: ldc 0.8
      // 92: goto af
      // 95: ldc 0.9
      // 97: goto af
      // 9a: ldc 1.05
      // 9c: goto af
      // 9f: fconst_0
      // a0: goto af
      // a3: ldc 0.3
      // a5: goto af
      // a8: ldc 0.55
      // aa: goto af
      // ad: ldc 0.85
      // af: fstore 6
      // b1: ldc 0.88
      // b3: fload 6
      // b5: iload 1
      // b6: i2f
      // b7: ldc 100.0
      // b9: fdiv
      // ba: ldc 0.55
      // bc: ldc 1.0
      // be: invokestatic net/minecraft/class_3532.method_15363 (FFF)F
      // c1: fmul
      // c2: fadd
      // c3: iload 2
      // c4: i2f
      // c5: ldc 100.0
      // c7: fdiv
      // c8: fconst_0
      // c9: ldc 1.0
      // cb: invokestatic net/minecraft/class_3532.method_15363 (FFF)F
      // ce: ldc 0.22
      // d0: fmul
      // d1: fadd
      // d2: fstore 7
      // d4: fload 7
      // d6: fconst_0
      // d7: ldc 2.0
      // d9: invokestatic net/minecraft/class_3532.method_15363 (FFF)F
      // dc: fload 3
      // dd: iload 4
      // df: fload 5
      // e1: invokestatic ru/bonfiemod/obf/zT.damageMultiplier (FIF)F
      // e4: fmul
      // e5: freturn
   }

   public static boolean enabled(GirlEntity girl) {
      return girl.hasGlowingEyes() && girl.method_5805() && !girl.isAwaitingBoot() && !girl.isLyingInBed() && girl.getFaceEmotion() != FaceEmotion.SLEEP;
   }

   private zT() {
   }
}
