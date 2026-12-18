package ru.bonfiemod.obf;

import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4683;
import net.minecraft.class_4668.class_5942;

final class pQ extends class_1921 {
   static final class_1921 LAYER = class_1921.method_24049(
      "bonfie_startup_surface",
      class_290.field_1580,
      class_5596.field_27382,
      2048,
      false,
      false,
      class_4688.method_23598()
         .method_34578(new class_5942(() -> pR.surfaceShader))
         .method_34577(new class_4683(pR.TEXTURE, false, false))
         .method_23615(field_21364)
         .method_23603(field_21345)
         .method_23604(field_21348)
         .method_23616(field_21349)
         .method_23617(false)
   );

   pQ() {
      super("bonfie_startup_surface", class_290.field_1580, class_5596.field_27382, 2048, false, false, () -> {}, () -> {});
   }}
