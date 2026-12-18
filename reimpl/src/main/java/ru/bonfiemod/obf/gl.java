package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

// $VF: synthetic class
class gl {
   static final int[] $SwitchMap$ru$bonfiemod$world$BodyFactory;
   static final int[] $SwitchMap$ru$bonfiemod$client$gui$BodyFactoryScreen$Tab;
   static {
      $SwitchMap$ru$bonfiemod$world$BodyFactory = new int[BodyFactory.values().length];
      try {
         $SwitchMap$ru$bonfiemod$world$BodyFactory[BodyFactory.IRON.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$ru$bonfiemod$world$BodyFactory[BodyFactory.GOLD.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$ru$bonfiemod$world$BodyFactory[BodyFactory.DIAMOND.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$ru$bonfiemod$world$BodyFactory[BodyFactory.COAL.ordinal()] = 4;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$world$BodyFactory[BodyFactory.CRYPTO.ordinal()] = 5;
      } catch (NoSuchFieldError var4) {
      }

      $SwitchMap$ru$bonfiemod$client$gui$BodyFactoryScreen$Tab = new int[gn.values().length];

      try {
         $SwitchMap$ru$bonfiemod$client$gui$BodyFactoryScreen$Tab[gn.PRODUCTION.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$client$gui$BodyFactoryScreen$Tab[gn.SERVICE.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$client$gui$BodyFactoryScreen$Tab[gn.STORAGE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
