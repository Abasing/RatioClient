import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.ARBMultitexture;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.EXTBlendFuncSeparate;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

public class bqs {
   public static boolean a;
   public static boolean b;
   public static int c;
   public static int d;
   public static int e;
   public static int f;
   public static int g;
   public static int h;
   public static int i;
   public static int j;
   public static int k;
   private static int T;
   public static boolean l;
   private static boolean U;
   private static boolean V;
   public static int m;
   public static int n;
   public static int o;
   public static int p;
   private static boolean W;
   public static int q;
   public static int r;
   public static int s;
   private static boolean X;
   public static int t;
   public static int u;
   public static int v;
   public static int w;
   public static int x;
   public static int y;
   public static int z;
   public static int A;
   public static int B;
   public static int C;
   public static int D;
   public static int E;
   public static int F;
   public static int G;
   public static int H;
   public static int I;
   public static int J;
   public static int K;
   public static int L;
   private static boolean Y;
   public static boolean M;
   public static boolean N;
   public static boolean O;
   private static String Z = "";
   private static String aa;
   public static boolean P;
   public static boolean Q;
   private static boolean ab;
   public static int R;
   public static int S;

   public static void a() {
      ContextCapabilities snowman = GLContext.getCapabilities();
      W = snowman.GL_ARB_multitexture && !snowman.OpenGL13;
      X = snowman.GL_ARB_texture_env_combine && !snowman.OpenGL13;
      if (W) {
         Z = Z + "Using ARB_multitexture.\n";
         q = 33984;
         r = 33985;
         s = 33986;
      } else {
         Z = Z + "Using GL 1.3 multitexturing.\n";
         q = 33984;
         r = 33985;
         s = 33986;
      }

      if (X) {
         Z = Z + "Using ARB_texture_env_combine.\n";
         t = 34160;
         u = 34165;
         v = 34167;
         w = 34166;
         x = 34168;
         y = 34161;
         z = 34176;
         A = 34177;
         B = 34178;
         C = 34192;
         D = 34193;
         E = 34194;
         F = 34162;
         G = 34184;
         H = 34185;
         I = 34186;
         J = 34200;
         K = 34201;
         L = 34202;
      } else {
         Z = Z + "Using GL 1.3 texture combiners.\n";
         t = 34160;
         u = 34165;
         v = 34167;
         w = 34166;
         x = 34168;
         y = 34161;
         z = 34176;
         A = 34177;
         B = 34178;
         C = 34192;
         D = 34193;
         E = 34194;
         F = 34162;
         G = 34184;
         H = 34185;
         I = 34186;
         J = 34200;
         K = 34201;
         L = 34202;
      }

      M = snowman.GL_EXT_blend_func_separate && !snowman.OpenGL14;
      Y = snowman.OpenGL14 || snowman.GL_EXT_blend_func_separate;
      l = Y && (snowman.GL_ARB_framebuffer_object || snowman.GL_EXT_framebuffer_object || snowman.OpenGL30);
      if (l) {
         Z = Z + "Using framebuffer objects because ";
         if (snowman.OpenGL30) {
            Z = Z + "OpenGL 3.0 is supported and separate blending is supported.\n";
            T = 0;
            c = 36160;
            d = 36161;
            e = 36064;
            f = 36096;
            g = 36053;
            h = 36054;
            i = 36055;
            j = 36059;
            k = 36060;
         } else if (snowman.GL_ARB_framebuffer_object) {
            Z = Z + "ARB_framebuffer_object is supported and separate blending is supported.\n";
            T = 1;
            c = 36160;
            d = 36161;
            e = 36064;
            f = 36096;
            g = 36053;
            i = 36055;
            h = 36054;
            j = 36059;
            k = 36060;
         } else if (snowman.GL_EXT_framebuffer_object) {
            Z = Z + "EXT_framebuffer_object is supported.\n";
            T = 2;
            c = 36160;
            d = 36161;
            e = 36064;
            f = 36096;
            g = 36053;
            i = 36055;
            h = 36054;
            j = 36059;
            k = 36060;
         }
      } else {
         Z = Z + "Not using framebuffer objects because ";
         Z = Z + "OpenGL 1.4 is " + (snowman.OpenGL14 ? "" : "not ") + "supported, ";
         Z = Z + "EXT_blend_func_separate is " + (snowman.GL_EXT_blend_func_separate ? "" : "not ") + "supported, ";
         Z = Z + "OpenGL 3.0 is " + (snowman.OpenGL30 ? "" : "not ") + "supported, ";
         Z = Z + "ARB_framebuffer_object is " + (snowman.GL_ARB_framebuffer_object ? "" : "not ") + "supported, and ";
         Z = Z + "EXT_framebuffer_object is " + (snowman.GL_EXT_framebuffer_object ? "" : "not ") + "supported.\n";
      }

      N = snowman.OpenGL21;
      U = N || snowman.GL_ARB_vertex_shader && snowman.GL_ARB_fragment_shader && snowman.GL_ARB_shader_objects;
      Z = Z + "Shaders are " + (U ? "" : "not ") + "available because ";
      if (U) {
         if (snowman.OpenGL21) {
            Z = Z + "OpenGL 2.1 is supported.\n";
            V = false;
            m = 35714;
            n = 35713;
            o = 35633;
            p = 35632;
         } else {
            Z = Z + "ARB_shader_objects, ARB_vertex_shader, and ARB_fragment_shader are supported.\n";
            V = true;
            m = 35714;
            n = 35713;
            o = 35633;
            p = 35632;
         }
      } else {
         Z = Z + "OpenGL 2.1 is " + (snowman.OpenGL21 ? "" : "not ") + "supported, ";
         Z = Z + "ARB_shader_objects is " + (snowman.GL_ARB_shader_objects ? "" : "not ") + "supported, ";
         Z = Z + "ARB_vertex_shader is " + (snowman.GL_ARB_vertex_shader ? "" : "not ") + "supported, and ";
         Z = Z + "ARB_fragment_shader is " + (snowman.GL_ARB_fragment_shader ? "" : "not ") + "supported.\n";
      }

      O = l && U;
      String snowmanx = GL11.glGetString(7936).toLowerCase();
      a = snowmanx.contains("nvidia");
      ab = !snowman.OpenGL15 && snowman.GL_ARB_vertex_buffer_object;
      P = snowman.OpenGL15 || ab;
      Z = Z + "VBOs are " + (P ? "" : "not ") + "available because ";
      if (P) {
         if (ab) {
            Z = Z + "ARB_vertex_buffer_object is supported.\n";
            S = 35044;
            R = 34962;
         } else {
            Z = Z + "OpenGL 1.5 is supported.\n";
            S = 35044;
            R = 34962;
         }
      }

      b = snowmanx.contains("ati");
      if (b) {
         if (P) {
            Q = true;
         } else {
            avh.a.f.a(16.0F);
         }
      }

      try {
         Processor[] snowmanxx = new SystemInfo().getHardware().getProcessors();
         aa = String.format("%dx %s", snowmanxx.length, snowmanxx[0]).replaceAll("\\s+", " ");
      } catch (Throwable var3) {
      }
   }

   public static boolean b() {
      return O;
   }

   public static String c() {
      return Z;
   }

   public static int a(int var0, int var1) {
      return V ? ARBShaderObjects.glGetObjectParameteriARB(snowman, snowman) : GL20.glGetProgrami(snowman, snowman);
   }

   public static void b(int var0, int var1) {
      if (V) {
         ARBShaderObjects.glAttachObjectARB(snowman, snowman);
      } else {
         GL20.glAttachShader(snowman, snowman);
      }
   }

   public static void a(int var0) {
      if (V) {
         ARBShaderObjects.glDeleteObjectARB(snowman);
      } else {
         GL20.glDeleteShader(snowman);
      }
   }

   public static int b(int var0) {
      return V ? ARBShaderObjects.glCreateShaderObjectARB(snowman) : GL20.glCreateShader(snowman);
   }

   public static void a(int var0, ByteBuffer var1) {
      if (V) {
         ARBShaderObjects.glShaderSourceARB(snowman, snowman);
      } else {
         GL20.glShaderSource(snowman, snowman);
      }
   }

   public static void c(int var0) {
      if (V) {
         ARBShaderObjects.glCompileShaderARB(snowman);
      } else {
         GL20.glCompileShader(snowman);
      }
   }

   public static int c(int var0, int var1) {
      return V ? ARBShaderObjects.glGetObjectParameteriARB(snowman, snowman) : GL20.glGetShaderi(snowman, snowman);
   }

   public static String d(int var0, int var1) {
      return V ? ARBShaderObjects.glGetInfoLogARB(snowman, snowman) : GL20.glGetShaderInfoLog(snowman, snowman);
   }

   public static String e(int var0, int var1) {
      return V ? ARBShaderObjects.glGetInfoLogARB(snowman, snowman) : GL20.glGetProgramInfoLog(snowman, snowman);
   }

   public static void d(int var0) {
      if (V) {
         ARBShaderObjects.glUseProgramObjectARB(snowman);
      } else {
         GL20.glUseProgram(snowman);
      }
   }

   public static int d() {
      return V ? ARBShaderObjects.glCreateProgramObjectARB() : GL20.glCreateProgram();
   }

   public static void e(int var0) {
      if (V) {
         ARBShaderObjects.glDeleteObjectARB(snowman);
      } else {
         GL20.glDeleteProgram(snowman);
      }
   }

   public static void f(int var0) {
      if (V) {
         ARBShaderObjects.glLinkProgramARB(snowman);
      } else {
         GL20.glLinkProgram(snowman);
      }
   }

   public static int a(int var0, CharSequence var1) {
      return V ? ARBShaderObjects.glGetUniformLocationARB(snowman, snowman) : GL20.glGetUniformLocation(snowman, snowman);
   }

   public static void a(int var0, IntBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform1ARB(snowman, snowman);
      } else {
         GL20.glUniform1(snowman, snowman);
      }
   }

   public static void f(int var0, int var1) {
      if (V) {
         ARBShaderObjects.glUniform1iARB(snowman, snowman);
      } else {
         GL20.glUniform1i(snowman, snowman);
      }
   }

   public static void a(int var0, FloatBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform1ARB(snowman, snowman);
      } else {
         GL20.glUniform1(snowman, snowman);
      }
   }

   public static void b(int var0, IntBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform2ARB(snowman, snowman);
      } else {
         GL20.glUniform2(snowman, snowman);
      }
   }

   public static void b(int var0, FloatBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform2ARB(snowman, snowman);
      } else {
         GL20.glUniform2(snowman, snowman);
      }
   }

   public static void c(int var0, IntBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform3ARB(snowman, snowman);
      } else {
         GL20.glUniform3(snowman, snowman);
      }
   }

   public static void c(int var0, FloatBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform3ARB(snowman, snowman);
      } else {
         GL20.glUniform3(snowman, snowman);
      }
   }

   public static void d(int var0, IntBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform4ARB(snowman, snowman);
      } else {
         GL20.glUniform4(snowman, snowman);
      }
   }

   public static void d(int var0, FloatBuffer var1) {
      if (V) {
         ARBShaderObjects.glUniform4ARB(snowman, snowman);
      } else {
         GL20.glUniform4(snowman, snowman);
      }
   }

   public static void a(int var0, boolean var1, FloatBuffer var2) {
      if (V) {
         ARBShaderObjects.glUniformMatrix2ARB(snowman, snowman, snowman);
      } else {
         GL20.glUniformMatrix2(snowman, snowman, snowman);
      }
   }

   public static void b(int var0, boolean var1, FloatBuffer var2) {
      if (V) {
         ARBShaderObjects.glUniformMatrix3ARB(snowman, snowman, snowman);
      } else {
         GL20.glUniformMatrix3(snowman, snowman, snowman);
      }
   }

   public static void c(int var0, boolean var1, FloatBuffer var2) {
      if (V) {
         ARBShaderObjects.glUniformMatrix4ARB(snowman, snowman, snowman);
      } else {
         GL20.glUniformMatrix4(snowman, snowman, snowman);
      }
   }

   public static int b(int var0, CharSequence var1) {
      return V ? ARBVertexShader.glGetAttribLocationARB(snowman, snowman) : GL20.glGetAttribLocation(snowman, snowman);
   }

   public static int e() {
      return ab ? ARBVertexBufferObject.glGenBuffersARB() : GL15.glGenBuffers();
   }

   public static void g(int var0, int var1) {
      if (ab) {
         ARBVertexBufferObject.glBindBufferARB(snowman, snowman);
      } else {
         GL15.glBindBuffer(snowman, snowman);
      }
   }

   public static void a(int var0, ByteBuffer var1, int var2) {
      if (ab) {
         ARBVertexBufferObject.glBufferDataARB(snowman, snowman, snowman);
      } else {
         GL15.glBufferData(snowman, snowman, snowman);
      }
   }

   public static void g(int var0) {
      if (ab) {
         ARBVertexBufferObject.glDeleteBuffersARB(snowman);
      } else {
         GL15.glDeleteBuffers(snowman);
      }
   }

   public static boolean f() {
      return P && ave.A().t.u;
   }

   public static void h(int var0, int var1) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glBindFramebuffer(snowman, snowman);
               break;
            case 1:
               ARBFramebufferObject.glBindFramebuffer(snowman, snowman);
               break;
            case 2:
               EXTFramebufferObject.glBindFramebufferEXT(snowman, snowman);
         }
      }
   }

   public static void i(int var0, int var1) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glBindRenderbuffer(snowman, snowman);
               break;
            case 1:
               ARBFramebufferObject.glBindRenderbuffer(snowman, snowman);
               break;
            case 2:
               EXTFramebufferObject.glBindRenderbufferEXT(snowman, snowman);
         }
      }
   }

   public static void h(int var0) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glDeleteRenderbuffers(snowman);
               break;
            case 1:
               ARBFramebufferObject.glDeleteRenderbuffers(snowman);
               break;
            case 2:
               EXTFramebufferObject.glDeleteRenderbuffersEXT(snowman);
         }
      }
   }

   public static void i(int var0) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glDeleteFramebuffers(snowman);
               break;
            case 1:
               ARBFramebufferObject.glDeleteFramebuffers(snowman);
               break;
            case 2:
               EXTFramebufferObject.glDeleteFramebuffersEXT(snowman);
         }
      }
   }

   public static int g() {
      if (!l) {
         return -1;
      } else {
         switch (T) {
            case 0:
               return GL30.glGenFramebuffers();
            case 1:
               return ARBFramebufferObject.glGenFramebuffers();
            case 2:
               return EXTFramebufferObject.glGenFramebuffersEXT();
            default:
               return -1;
         }
      }
   }

   public static int h() {
      if (!l) {
         return -1;
      } else {
         switch (T) {
            case 0:
               return GL30.glGenRenderbuffers();
            case 1:
               return ARBFramebufferObject.glGenRenderbuffers();
            case 2:
               return EXTFramebufferObject.glGenRenderbuffersEXT();
            default:
               return -1;
         }
      }
   }

   public static void a(int var0, int var1, int var2, int var3) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glRenderbufferStorage(snowman, snowman, snowman, snowman);
               break;
            case 1:
               ARBFramebufferObject.glRenderbufferStorage(snowman, snowman, snowman, snowman);
               break;
            case 2:
               EXTFramebufferObject.glRenderbufferStorageEXT(snowman, snowman, snowman, snowman);
         }
      }
   }

   public static void b(int var0, int var1, int var2, int var3) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glFramebufferRenderbuffer(snowman, snowman, snowman, snowman);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferRenderbuffer(snowman, snowman, snowman, snowman);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferRenderbufferEXT(snowman, snowman, snowman, snowman);
         }
      }
   }

   public static int j(int var0) {
      if (!l) {
         return -1;
      } else {
         switch (T) {
            case 0:
               return GL30.glCheckFramebufferStatus(snowman);
            case 1:
               return ARBFramebufferObject.glCheckFramebufferStatus(snowman);
            case 2:
               return EXTFramebufferObject.glCheckFramebufferStatusEXT(snowman);
            default:
               return -1;
         }
      }
   }

   public static void a(int var0, int var1, int var2, int var3, int var4) {
      if (l) {
         switch (T) {
            case 0:
               GL30.glFramebufferTexture2D(snowman, snowman, snowman, snowman, snowman);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferTexture2D(snowman, snowman, snowman, snowman, snowman);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferTexture2DEXT(snowman, snowman, snowman, snowman, snowman);
         }
      }
   }

   public static void k(int var0) {
      if (W) {
         ARBMultitexture.glActiveTextureARB(snowman);
      } else {
         GL13.glActiveTexture(snowman);
      }
   }

   public static void l(int var0) {
      if (W) {
         ARBMultitexture.glClientActiveTextureARB(snowman);
      } else {
         GL13.glClientActiveTexture(snowman);
      }
   }

   public static void a(int var0, float var1, float var2) {
      if (W) {
         ARBMultitexture.glMultiTexCoord2fARB(snowman, snowman, snowman);
      } else {
         GL13.glMultiTexCoord2f(snowman, snowman, snowman);
      }
   }

   public static void c(int var0, int var1, int var2, int var3) {
      if (Y) {
         if (M) {
            EXTBlendFuncSeparate.glBlendFuncSeparateEXT(snowman, snowman, snowman, snowman);
         } else {
            GL14.glBlendFuncSeparate(snowman, snowman, snowman, snowman);
         }
      } else {
         GL11.glBlendFunc(snowman, snowman);
      }
   }

   public static boolean i() {
      return l && ave.A().t.f;
   }

   public static String j() {
      return aa == null ? "<unknown>" : aa;
   }
}
