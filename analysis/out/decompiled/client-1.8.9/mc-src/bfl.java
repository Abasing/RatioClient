import java.nio.FloatBuffer;
import org.lwjgl.opengl.GL11;

public class bfl {
   private static bfl.a a = new bfl.a();
   private static bfl.c b = new bfl.c(2896);
   private static bfl.c[] c = new bfl.c[8];
   private static bfl.h d = new bfl.h();
   private static bfl.b e = new bfl.b();
   private static bfl.j f = new bfl.j();
   private static bfl.k g = new bfl.k();
   private static bfl.i h = new bfl.i();
   private static bfl.l i = new bfl.l();
   private static bfl.f j = new bfl.f();
   private static bfl.q k = new bfl.q();
   private static bfl.d l = new bfl.d();
   private static bfl.n m = new bfl.n();
   private static bfl.c n = new bfl.c(2977);
   private static int o = 0;
   private static bfl.r[] p = new bfl.r[8];
   private static int q = 7425;
   private static bfl.c r = new bfl.c(32826);
   private static bfl.g s = new bfl.g();
   private static bfl.e t = new bfl.e();

   public static void a() {
      GL11.glPushAttrib(8256);
   }

   public static void b() {
      GL11.glPopAttrib();
   }

   public static void c() {
      a.a.a();
   }

   public static void d() {
      a.a.b();
   }

   public static void a(int var0, float var1) {
      if (☃ != a.b || ☃ != a.c) {
         a.b = ☃;
         a.c = ☃;
         GL11.glAlphaFunc(☃, ☃);
      }
   }

   public static void e() {
      b.b();
   }

   public static void f() {
      b.a();
   }

   public static void a(int var0) {
      c[☃].b();
   }

   public static void b(int var0) {
      c[☃].a();
   }

   public static void g() {
      d.a.b();
   }

   public static void h() {
      d.a.a();
   }

   public static void a(int var0, int var1) {
      if (☃ != d.b || ☃ != d.c) {
         d.b = ☃;
         d.c = ☃;
         GL11.glColorMaterial(☃, ☃);
      }
   }

   public static void i() {
      f.a.a();
   }

   public static void j() {
      f.a.b();
   }

   public static void c(int var0) {
      if (☃ != f.c) {
         f.c = ☃;
         GL11.glDepthFunc(☃);
      }
   }

   public static void a(boolean var0) {
      if (☃ != f.b) {
         f.b = ☃;
         GL11.glDepthMask(☃);
      }
   }

   public static void k() {
      e.a.a();
   }

   public static void l() {
      e.a.b();
   }

   public static void b(int var0, int var1) {
      if (☃ != e.b || ☃ != e.c) {
         e.b = ☃;
         e.c = ☃;
         GL11.glBlendFunc(☃, ☃);
      }
   }

   public static void a(int var0, int var1, int var2, int var3) {
      if (☃ != e.b || ☃ != e.c || ☃ != e.d || ☃ != e.e) {
         e.b = ☃;
         e.c = ☃;
         e.d = ☃;
         e.e = ☃;
         bqs.c(☃, ☃, ☃, ☃);
      }
   }

   public static void m() {
      g.a.b();
   }

   public static void n() {
      g.a.a();
   }

   public static void d(int var0) {
      if (☃ != g.b) {
         g.b = ☃;
         GL11.glFogi(2917, ☃);
      }
   }

   public static void a(float var0) {
      if (☃ != g.c) {
         g.c = ☃;
         GL11.glFogf(2914, ☃);
      }
   }

   public static void b(float var0) {
      if (☃ != g.d) {
         g.d = ☃;
         GL11.glFogf(2915, ☃);
      }
   }

   public static void c(float var0) {
      if (☃ != g.e) {
         g.e = ☃;
         GL11.glFogf(2916, ☃);
      }
   }

   public static void o() {
      h.a.b();
   }

   public static void p() {
      h.a.a();
   }

   public static void e(int var0) {
      if (☃ != h.b) {
         h.b = ☃;
         GL11.glCullFace(☃);
      }
   }

   public static void q() {
      i.a.b();
   }

   public static void r() {
      i.a.a();
   }

   public static void a(float var0, float var1) {
      if (☃ != i.c || ☃ != i.d) {
         i.c = ☃;
         i.d = ☃;
         GL11.glPolygonOffset(☃, ☃);
      }
   }

   public static void u() {
      j.a.b();
   }

   public static void v() {
      j.a.a();
   }

   public static void f(int var0) {
      if (☃ != j.b) {
         j.b = ☃;
         GL11.glLogicOp(☃);
      }
   }

   public static void a(bfl.o var0) {
      c(☃).a.b();
   }

   public static void b(bfl.o var0) {
      c(☃).a.a();
   }

   public static void a(bfl.o var0, int var1) {
      bfl.p ☃ = c(☃);
      if (☃ != ☃.c) {
         ☃.c = ☃;
         GL11.glTexGeni(☃.b, 9472, ☃);
      }
   }

   public static void a(bfl.o var0, int var1, FloatBuffer var2) {
      GL11.glTexGen(c(☃).b, ☃, ☃);
   }

   private static bfl.p c(bfl.o var0) {
      switch (☃) {
         case a:
            return k.a;
         case b:
            return k.b;
         case c:
            return k.c;
         case d:
            return k.d;
         default:
            return k.a;
      }
   }

   public static void g(int var0) {
      if (o != ☃ - bqs.q) {
         o = ☃ - bqs.q;
         bqs.k(☃);
      }
   }

   public static void w() {
      p[o].a.b();
   }

   public static void x() {
      p[o].a.a();
   }

   public static int y() {
      return GL11.glGenTextures();
   }

   public static void h(int var0) {
      GL11.glDeleteTextures(☃);

      for (bfl.r ☃ : p) {
         if (☃.b == ☃) {
            ☃.b = -1;
         }
      }
   }

   public static void i(int var0) {
      if (☃ != p[o].b) {
         p[o].b = ☃;
         GL11.glBindTexture(3553, ☃);
      }
   }

   public static void z() {
      n.b();
   }

   public static void A() {
      n.a();
   }

   public static void j(int var0) {
      if (☃ != q) {
         q = ☃;
         GL11.glShadeModel(☃);
      }
   }

   public static void B() {
      r.b();
   }

   public static void C() {
      r.a();
   }

   public static void b(int var0, int var1, int var2, int var3) {
      GL11.glViewport(☃, ☃, ☃, ☃);
   }

   public static void a(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (☃ != s.a || ☃ != s.b || ☃ != s.c || ☃ != s.d) {
         s.a = ☃;
         s.b = ☃;
         s.c = ☃;
         s.d = ☃;
         GL11.glColorMask(☃, ☃, ☃, ☃);
      }
   }

   public static void a(double var0) {
      if (☃ != l.a) {
         l.a = ☃;
         GL11.glClearDepth(☃);
      }
   }

   public static void a(float var0, float var1, float var2, float var3) {
      if (☃ != l.b.a || ☃ != l.b.b || ☃ != l.b.c || ☃ != l.b.d) {
         l.b.a = ☃;
         l.b.b = ☃;
         l.b.c = ☃;
         l.b.d = ☃;
         GL11.glClearColor(☃, ☃, ☃, ☃);
      }
   }

   public static void m(int var0) {
      GL11.glClear(☃);
   }

   public static void n(int var0) {
      GL11.glMatrixMode(☃);
   }

   public static void D() {
      GL11.glLoadIdentity();
   }

   public static void E() {
      GL11.glPushMatrix();
   }

   public static void F() {
      GL11.glPopMatrix();
   }

   public static void a(int var0, FloatBuffer var1) {
      GL11.glGetFloat(☃, ☃);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10) {
      GL11.glOrtho(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public static void b(float var0, float var1, float var2, float var3) {
      GL11.glRotatef(☃, ☃, ☃, ☃);
   }

   public static void a(float var0, float var1, float var2) {
      GL11.glScalef(☃, ☃, ☃);
   }

   public static void a(double var0, double var2, double var4) {
      GL11.glScaled(☃, ☃, ☃);
   }

   public static void b(float var0, float var1, float var2) {
      GL11.glTranslatef(☃, ☃, ☃);
   }

   public static void b(double var0, double var2, double var4) {
      GL11.glTranslated(☃, ☃, ☃);
   }

   public static void a(FloatBuffer var0) {
      GL11.glMultMatrix(☃);
   }

   public static void c(float var0, float var1, float var2, float var3) {
      if (☃ != t.a || ☃ != t.b || ☃ != t.c || ☃ != t.d) {
         t.a = ☃;
         t.b = ☃;
         t.c = ☃;
         t.d = ☃;
         GL11.glColor4f(☃, ☃, ☃, ☃);
      }
   }

   public static void c(float var0, float var1, float var2) {
      c(☃, ☃, ☃, 1.0F);
   }

   public static void G() {
      t.a = t.b = t.c = t.d = -1.0F;
   }

   public static void o(int var0) {
      GL11.glCallList(☃);
   }

   static {
      for (int ☃ = 0; ☃ < 8; ☃++) {
         c[☃] = new bfl.c(16384 + ☃);
      }

      for (int ☃ = 0; ☃ < 8; ☃++) {
         p[☃] = new bfl.r();
      }
   }

   static class a {
      public bfl.c a = new bfl.c(3008);
      public int b = 519;
      public float c = -1.0F;

      private a() {
      }
   }

   static class b {
      public bfl.c a = new bfl.c(3042);
      public int b = 1;
      public int c = 0;
      public int d = 1;
      public int e = 0;

      private b() {
      }
   }

   static class c {
      private final int a;
      private boolean b = false;

      public c(int var1) {
         this.a = ☃;
      }

      public void a() {
         this.a(false);
      }

      public void b() {
         this.a(true);
      }

      public void a(boolean var1) {
         if (☃ != this.b) {
            this.b = ☃;
            if (☃) {
               GL11.glEnable(this.a);
            } else {
               GL11.glDisable(this.a);
            }
         }
      }
   }

   static class d {
      public double a = 1.0;
      public bfl.e b = new bfl.e(0.0F, 0.0F, 0.0F, 0.0F);
      public int c = 0;

      private d() {
      }
   }

   static class e {
      public float a = 1.0F;
      public float b = 1.0F;
      public float c = 1.0F;
      public float d = 1.0F;

      public e() {
      }

      public e(float var1, float var2, float var3, float var4) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }
   }

   static class f {
      public bfl.c a = new bfl.c(3058);
      public int b = 5379;

      private f() {
      }
   }

   static class g {
      public boolean a = true;
      public boolean b = true;
      public boolean c = true;
      public boolean d = true;

      private g() {
      }
   }

   static class h {
      public bfl.c a = new bfl.c(2903);
      public int b = 1032;
      public int c = 5634;

      private h() {
      }
   }

   static class i {
      public bfl.c a = new bfl.c(2884);
      public int b = 1029;

      private i() {
      }
   }

   static class j {
      public bfl.c a = new bfl.c(2929);
      public boolean b = true;
      public int c = 513;

      private j() {
      }
   }

   static class k {
      public bfl.c a = new bfl.c(2912);
      public int b = 2048;
      public float c = 1.0F;
      public float d = 0.0F;
      public float e = 1.0F;

      private k() {
      }
   }

   static class l {
      public bfl.c a = new bfl.c(32823);
      public bfl.c b = new bfl.c(10754);
      public float c = 0.0F;
      public float d = 0.0F;

      private l() {
      }
   }

   static class m {
      public int a = 519;
      public int b = 0;
      public int c = -1;

      private m() {
      }
   }

   static class n {
      public bfl.m a = new bfl.m();
      public int b = -1;
      public int c = 7680;
      public int d = 7680;
      public int e = 7680;

      private n() {
      }
   }

   public static enum o {
      a,
      b,
      c,
      d;
   }

   static class p {
      public bfl.c a;
      public int b;
      public int c = -1;

      public p(int var1, int var2) {
         this.b = ☃;
         this.a = new bfl.c(☃);
      }
   }

   static class q {
      public bfl.p a = new bfl.p(8192, 3168);
      public bfl.p b = new bfl.p(8193, 3169);
      public bfl.p c = new bfl.p(8194, 3170);
      public bfl.p d = new bfl.p(8195, 3171);

      private q() {
      }
   }

   static class r {
      public bfl.c a = new bfl.c(3553);
      public int b = 0;

      private r() {
      }
   }
}
