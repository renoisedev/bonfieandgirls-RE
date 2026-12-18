package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public enum eE {
   HEAD,
   RIGHT_ARM,
   LEFT_LEG,
   OTHER,
   BODY,
   LEFT_ARM,
   HAIR,
   RIGHT_LEG;
   // $VF: synthetic field
   private static final eE[] $VALUES = $values();

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public class_2561 label() {
      return class_2561.method_43471(switch (eD.$SwitchMap$ru$bonfiemod$client$director$DirectorBones$Group[this.ordinal()]) {
         case 1 -> "bonfie.director.group.body";
         case 2 -> "bonfie.director.group.head";
         case 3 -> "bonfie.director.group.hair";
         case 4 -> "bonfie.director.group.right_arm";
         case 5 -> "bonfie.director.group.left_arm";
         case 6 -> "bonfie.director.group.right_leg";
         case 7 -> "bonfie.director.group.left_leg";
         case 8 -> "bonfie.director.group.other";
         default -> throw new IncompatibleClassChangeError();
      });
   }
}
