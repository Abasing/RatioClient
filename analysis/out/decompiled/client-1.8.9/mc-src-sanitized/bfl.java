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
      if (snowman != a.b || snowman != a.c) {
         a.b = snowman;
         a.c = snowman;
         GL11.glAlphaFunc(snowman, snowman);
      }
   }

   public static void e() {
      b.b();
   }

   public static void f() {
      b.a();
   }

   public static void a(int var0) {
      c[snowman].b();
   }

   public static void b(int var0) {
      c[snowman].a();
   }

   public static void g() {
      d.a.b();
   }

   public static void h() {
      d.a.a();
   }

   public static void a(int var0, int var1) {
      if (snowman != d.b || snowman != d.c) {
         d.b = snowman;
         d.c = snowman;
         GL11.glColorMaterial(snowman, snowman);
      }
   }

   public static void i() {
      f.a.a();
   }

   public static void j() {
      f.a.b();
   }

   public static void c(int var0) {
      if (snowman != f.c) {
         f.c = snowman;
         GL11.glDepthFunc(snowman);
      }
   }

   public static void a(boolean var0) {
      if (snowman != f.b) {
         f.b = snowman;
         GL11.glDepthMask(snowman);
      }
   }

   public static void k() {
      e.a.a();
   }

   public static void l() {
      e.a.b();
   }

   public static void b(int var0, int var1) {
      if (snowman != e.b || snowman != e.c) {
         e.b = snowman;
         e.c = snowman;
         GL11.glBlendFunc(snowman, snowman);
      }
   }

   public static void a(int var0, int var1, int var2, int var3) {
      if (snowman != e.b || snowman != e.c || snowman != e.d || snowman != e.e) {
         e.b = snowman;
         e.c = snowman;
         e.d = snowman;
         e.e = snowman;
         bqs.c(snowman, snowman, snowman, snowman);
      }
   }

   public static void m() {
      g.a.b();
   }

   public static void n() {
      g.a.a();
   }

   public static void d(int var0) {
      if (snowman != g.b) {
         g.b = snowman;
         GL11.glFogi(2917, snowman);
      }
   }

   public static void a(float var0) {
      if (snowman != g.c) {
         g.c = snowman;
         GL11.glFogf(2914, snowman);
      }
   }

   public static void b(float var0) {
      if (snowman != g.d) {
         g.d = snowman;
         GL11.glFogf(2915, snowman);
      }
   }

   public static void c(float var0) {
      if (snowman != g.e) {
         g.e = snowman;
         GL11.glFogf(2916, snowman);
      }
   }

   public static void o() {
      h.a.b();
   }

   public static void p() {
      h.a.a();
   }

   public static void e(int var0) {
      if (snowman != h.b) {
         h.b = snowman;
         GL11.glCullFace(snowman);
      }
   }

   public static void q() {
      i.a.b();
   }

   public static void r() {
      i.a.a();
   }

   public static void a(float var0, float var1) {
      if (snowman != i.c || snowman != i.d) {
         i.c = snowman;
         i.d = snowman;
         GL11.glPolygonOffset(snowman, snowman);
      }
   }

   public static void u() {
      j.a.b();
   }

   public static void v() {
      j.a.a();
   }

   public static void f(int var0) {
      if (snowman != j.b) {
         j.b = snowman;
         GL11.glLogicOp(snowman);
      }
   }

   public static void a(bfl.o var0) {
      c(snowman).a.b();
   }

   public static void b(bfl.o var0) {
      c(snowman).a.a();
   }

   public static void a(bfl.o var0, int var1) {
      bfl.p snowman = c(snowman);
      if (snowman != snowman.c) {
         snowman.c = snowman;
         GL11.glTexGeni(snowman.b, 9472, snowman);
      }
   }

   public static void a(bfl.o var0, int var1, FloatBuffer var2) {
      GL11.glTexGen(c(snowman).b, snowman, snowman);
   }

   private static bfl.p c(bfl.o var0) {
      switch (snowman) {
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
      if (o != snowman - bqs.q) {
         o = snowman - bqs.q;
         bqs.k(snowman);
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
      GL11.glDeleteTextures(snowman);

      for (bfl.r snowman : p) {
         if (snowman.b == snowman) {
            snowman.b = -1;
         }
      }
   }

   public static void i(int var0) {
      if (snowman != p[o].b) {
         p[o].b = snowman;
         GL11.glBindTexture(3553, snowman);
      }
   }

   public static void z() {
      n.b();
   }

   public static void A() {
      n.a();
   }

   public static void j(int var0) {
      if (snowman != q) {
         q = snowman;
         GL11.glShadeModel(snowman);
      }
   }

   public static void B() {
      r.b();
   }

   public static void C() {
      r.a();
   }

   public static void b(int var0, int var1, int var2, int var3) {
      GL11.glViewport(snowman, snowman, snowman, snowman);
   }

   public static void a(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (snowman != s.a || snowman != s.b || snowman != s.c || snowman != s.d) {
         s.a = snowman;
         s.b = snowman;
         s.c = snowman;
         s.d = snowman;
         GL11.glColorMask(snowman, snowman, snowman, snowman);
      }
   }

   public static void a(double var0) {
      if (snowman != l.a) {
         l.a = snowman;
         GL11.glClearDepth(snowman);
      }
   }

   public static void a(float var0, float var1, float var2, float var3) {
      if (snowman != l.b.a || snowman != l.b.b || snowman != l.b.c || snowman != l.b.d) {
         l.b.a = snowman;
         l.b.b = snowman;
         l.b.c = snowman;
         l.b.d = snowman;
         GL11.glClearColor(snowman, snowman, snowman, snowman);
      }
   }

   public static void m(int var0) {
      GL11.glClear(snowman);
   }

   public static void n(int var0) {
      GL11.glMatrixMode(snowman);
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
      GL11.glGetFloat(snowman, snowman);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10) {
      GL11.glOrtho(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public static void b(float var0, float var1, float var2, float var3) {
      GL11.glRotatef(snowman, snowman, snowman, snowman);
   }

   public static void a(float var0, float var1, float var2) {
      GL11.glScalef(snowman, snowman, snowman);
   }

   public static void a(double var0, double var2, double var4) {
      GL11.glScaled(snowman, snowman, snowman);
   }

   public static void b(float var0, float var1, float var2) {
      GL11.glTranslatef(snowman, snowman, snowman);
   }

   public static void b(double var0, double var2, double var4) {
      GL11.glTranslated(snowman, snowman, snowman);
   }

   public static void a(FloatBuffer var0) {
      GL11.glMultMatrix(snowman);
   }

   public static void c(float var0, float var1, float var2, float var3) {
      if (snowman != t.a || snowman != t.b || snowman != t.c || snowman != t.d) {
         t.a = snowman;
         t.b = snowman;
         t.c = snowman;
         t.d = snowman;
         GL11.glColor4f(snowman, snowman, snowman, snowman);
      }
   }

   public static void c(float var0, float var1, float var2) {
      c(snowman, snowman, snowman, 1.0F);
   }

   public static void G() {
      t.a = t.b = t.c = t.d = -1.0F;
   }

   public static void o(int var0) {
      GL11.glCallList(snowman);
   }

   static {
      for (int snowman = 0; snowman < 8; snowman++) {
         c[snowman] = new bfl.c(16384 + snowman);
      }

      for (int snowman = 0; snowman < 8; snowman++) {
         p[snowman] = new bfl.r();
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
         this.a = snowman;
      }

      public void a() {
         this.a(false);
      }

      public void b() {
         this.a(true);
      }

      public void a(boolean var1) {
         if (snowman != this.b) {
            this.b = snowman;
            if (snowman) {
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
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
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
         this.b = snowman;
         this.a = new bfl.c(snowman);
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
