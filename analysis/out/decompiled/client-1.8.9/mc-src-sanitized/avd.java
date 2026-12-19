import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class avd {
   public static synchronized int a(int var0) {
      int snowman = GL11.glGenLists(snowman);
      if (snowman == 0) {
         int snowmanx = GL11.glGetError();
         String snowmanxx = "No error code reported";
         if (snowmanx != 0) {
            snowmanxx = GLU.gluErrorString(snowmanx);
         }

         throw new IllegalStateException("glGenLists returned an ID of 0 for a count of " + snowman + ", GL error (" + snowmanx + "): " + snowmanxx);
      } else {
         return snowman;
      }
   }

   public static synchronized void a(int var0, int var1) {
      GL11.glDeleteLists(snowman, snowman);
   }

   public static synchronized void b(int var0) {
      GL11.glDeleteLists(snowman, 1);
   }

   public static synchronized ByteBuffer c(int var0) {
      return ByteBuffer.allocateDirect(snowman).order(ByteOrder.nativeOrder());
   }

   public static IntBuffer f(int var0) {
      return c(snowman << 2).asIntBuffer();
   }

   public static FloatBuffer h(int var0) {
      return c(snowman << 2).asFloatBuffer();
   }
}
