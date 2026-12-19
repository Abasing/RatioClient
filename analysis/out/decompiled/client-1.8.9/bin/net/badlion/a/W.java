package net.badlion.a;

import net.optifine.shaders.ShadersRender;
import org.lwjgl.opengl.GL11;

public class W {
   public static void cX() {
      if (Config.isShaders()) {
         ShadersRender.setupArrayPointersVbo();
      } else {
         GL11.glVertexPointer(3, 5126, 28, 0L);
         GL11.glColorPointer(4, 5121, 28, 12L);
         GL11.glTexCoordPointer(2, 5126, 28, 16L);
         bqs.l(bqs.r);
         GL11.glTexCoordPointer(2, 5122, 28, 24L);
         bqs.l(bqs.q);
      }
   }
}
