import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class avd {
   public static synchronized int a(int var0) {
      int ☃ = GL11.glGenLists(☃);
      if (☃ == 0) {
         int ☃x = GL11.glGetError();
         String ☃xx = "No error code reported";
         if (☃x != 0) {
            ☃xx = GLU.gluErrorString(☃x);
         }

         throw new IllegalStateException("glGenLists returned an ID of 0 for a count of " + ☃ + ", GL error (" + ☃x + "): " + ☃xx);
      } else {
         return ☃;
      }
   }

   public static synchronized void a(int var0, int var1) {
      GL11.glDeleteLists(☃, ☃);
   }

   public static synchronized void b(int var0) {
      GL11.glDeleteLists(☃, 1);
   }

   public static synchronized ByteBuffer c(int var0) {
      return ByteBuffer.allocateDirect(☃).order(ByteOrder.nativeOrder());
   }

   public static IntBuffer f(int var0) {
      return c(☃ << 2).asIntBuffer();
   }

   public static FloatBuffer h(int var0) {
      return c(☃ << 2).asFloatBuffer();
   }
}
