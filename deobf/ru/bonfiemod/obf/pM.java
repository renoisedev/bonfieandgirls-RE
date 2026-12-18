package ru.bonfiemod.obf;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_277;
import org.lwjgl.opengl.GL11;
import ru.bonfiemod.client.mixin.GlBlendStateAccessor;

final class pM implements AutoCloseable {
   final boolean blend;
   final int drawFbo;
   final int dstAlpha;
   final int srcAlpha;
   final int[] viewport;
   final boolean depthMask;
   final int readFbo;
   final int srcRgb;
   final class_277 shaderBlend = GlBlendStateAccessor.bonfie$getActiveBlendState();
   final boolean cull;
   final int dstRgb;
   final boolean depth = GL11.glIsEnabled(2929);

   @Override
   public void close() {
      this.restoreTarget();
      if (this.depth) {
         RenderSystem.enableDepthTest();
      } else {
         RenderSystem.disableDepthTest();
      }

      if (this.blend) {
         RenderSystem.enableBlend();
      } else {
         RenderSystem.disableBlend();
      }

      if (this.cull) {
         RenderSystem.enableCull();
      } else {
         RenderSystem.disableCull();
      }

      RenderSystem.depthMask(this.depthMask);
      RenderSystem.blendFuncSeparate(this.srcRgb, this.dstRgb, this.srcAlpha, this.dstAlpha);
      GlBlendStateAccessor.bonfie$setActiveBlendState(this.shaderBlend);
   }

   void restoreTarget() {
      GlStateManager._glBindFramebuffer(36009, this.drawFbo);
      GlStateManager._glBindFramebuffer(36008, this.readFbo);
      RenderSystem.viewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
   }

   pM() {
      this.blend = GL11.glIsEnabled(3042);
      this.cull = GL11.glIsEnabled(2884);
      this.depthMask = GL11.glGetBoolean(2930);
      this.srcRgb = GL11.glGetInteger(32969);
      this.dstRgb = GL11.glGetInteger(32968);
      this.srcAlpha = GL11.glGetInteger(32971);
      this.dstAlpha = GL11.glGetInteger(32970);
      this.drawFbo = GL11.glGetInteger(36006);
      this.readFbo = GL11.glGetInteger(36010);
      this.viewport = new int[4];
      GL11.glGetIntegerv(2978, this.viewport);
   }
}
