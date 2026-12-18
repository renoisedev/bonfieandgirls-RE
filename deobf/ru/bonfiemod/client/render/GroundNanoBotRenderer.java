package ru.bonfiemod.client.render;

import net.minecraft.class_2960;
import net.minecraft.class_5601;
import net.minecraft.class_927;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.obf.tJ;

public final class GroundNanoBotRenderer extends class_927<tJ, GroundNanoBotModel> {
   public static final class_5601 LAYER = new class_5601(new class_2960("bonfie", "ground_nano_bot"), "main");
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/ground_nano_bot.png");

   public GroundNanoBotRenderer(class_5618 context) {
      super(context, new GroundNanoBotModel(context.method_32167(LAYER)), 0.28F);
   }

   public class_2960 getTexture(tJ entity) {
      return TEXTURE;
   }
}
