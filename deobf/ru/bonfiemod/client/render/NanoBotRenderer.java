package ru.bonfiemod.client.render;

import net.minecraft.class_2960;
import net.minecraft.class_5601;
import net.minecraft.class_927;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.obf.tW;

public class NanoBotRenderer extends class_927<tW, NanoBotModel> {
   public static final class_5601 LAYER = new class_5601(new class_2960("bonfie", "nano_bot"), "main");
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/nano_bot.png");

   public NanoBotRenderer(class_5618 context) {
      super(context, new NanoBotModel(context.method_32167(LAYER)), 0.25F);
   }

   public class_2960 getTexture(tW entity) {
      return TEXTURE;
   }
}
