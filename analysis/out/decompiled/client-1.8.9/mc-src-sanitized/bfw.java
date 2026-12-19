import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;

public class bfw {
   public int a;
   public int b;
   public int c;
   public int d;
   public boolean e;
   public int f;
   public int g;
   public int h;
   public float[] i;
   public int j;

   public bfw(int var1, int var2, boolean var3) {
      this.e = snowman;
      this.f = -1;
      this.g = -1;
      this.h = -1;
      this.i = new float[4];
      this.i[0] = 1.0F;
      this.i[1] = 1.0F;
      this.i[2] = 1.0F;
      this.i[3] = 0.0F;
      this.a(snowman, snowman);
   }

   public void a(int var1, int var2) {
      if (!bqs.i()) {
         this.c = snowman;
         this.d = snowman;
      } else {
         bfl.j();
         if (this.f >= 0) {
            this.a();
         }

         this.b(snowman, snowman);
         this.b();
         bqs.h(bqs.c, 0);
      }
   }

   public void a() {
      if (bqs.i()) {
         this.d();
         this.e();
         if (this.h > -1) {
            bqs.h(this.h);
            this.h = -1;
         }

         if (this.g > -1) {
            bml.a(this.g);
            this.g = -1;
         }

         if (this.f > -1) {
            bqs.h(bqs.c, 0);
            bqs.i(this.f);
            this.f = -1;
         }
      }
   }

   public void b(int var1, int var2) {
      this.c = snowman;
      this.d = snowman;
      this.a = snowman;
      this.b = snowman;
      if (!bqs.i()) {
         this.f();
      } else {
         this.f = bqs.g();
         this.g = bml.a();
         if (this.e) {
            this.h = bqs.h();
         }

         this.a(9728);
         bfl.i(this.g);
         GL11.glTexImage2D(3553, 0, 32856, this.a, this.b, 0, 6408, 5121, (ByteBuffer)null);
         bqs.h(bqs.c, this.f);
         bqs.a(bqs.c, bqs.e, 3553, this.g, 0);
         if (this.e) {
            bqs.i(bqs.d, this.h);
            bqs.a(bqs.d, 33190, this.a, this.b);
            bqs.b(bqs.c, bqs.f, bqs.d, this.h);
         }

         this.f();
         this.d();
      }
   }

   public void a(int var1) {
      if (bqs.i()) {
         this.j = snowman;
         bfl.i(this.g);
         GL11.glTexParameterf(3553, 10241, snowman);
         GL11.glTexParameterf(3553, 10240, snowman);
         GL11.glTexParameterf(3553, 10242, 10496.0F);
         GL11.glTexParameterf(3553, 10243, 10496.0F);
         bfl.i(0);
      }
   }

   public void b() {
      int snowman = bqs.j(bqs.c);
      if (snowman != bqs.g) {
         if (snowman == bqs.h) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
         } else if (snowman == bqs.i) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
         } else if (snowman == bqs.j) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
         } else if (snowman == bqs.k) {
            throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
         } else {
            throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + snowman);
         }
      }
   }

   public void c() {
      if (bqs.i()) {
         bfl.i(this.g);
      }
   }

   public void d() {
      if (bqs.i()) {
         bfl.i(0);
      }
   }

   public void a(boolean var1) {
      if (bqs.i()) {
         bqs.h(bqs.c, this.f);
         if (snowman) {
            bfl.b(0, 0, this.c, this.d);
         }
      }
   }

   public void e() {
      if (bqs.i()) {
         bqs.h(bqs.c, 0);
      }
   }

   public void a(float var1, float var2, float var3, float var4) {
      this.i[0] = snowman;
      this.i[1] = snowman;
      this.i[2] = snowman;
      this.i[3] = snowman;
   }

   public void c(int var1, int var2) {
      this.a(snowman, snowman, true);
   }

   public void a(int var1, int var2, boolean var3) {
      if (bqs.i()) {
         bfl.a(true, true, true, false);
         bfl.i();
         bfl.a(false);
         bfl.n(5889);
         bfl.D();
         bfl.a(0.0, snowman, snowman, 0.0, 1000.0, 3000.0);
         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -2000.0F);
         bfl.b(0, 0, snowman, snowman);
         bfl.w();
         bfl.f();
         bfl.c();
         if (snowman) {
            bfl.k();
            bfl.g();
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.c();
         float snowman = snowman;
         float snowmanx = snowman;
         float snowmanxx = (float)this.c / this.a;
         float snowmanxxx = (float)this.d / this.b;
         bfx snowmanxxxx = bfx.a();
         bfd snowmanxxxxx = snowmanxxxx.c();
         snowmanxxxxx.a(7, bms.i);
         snowmanxxxxx.b(0.0, (double)snowmanx, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
         snowmanxxxxx.b((double)snowman, (double)snowmanx, 0.0).a((double)snowmanxx, 0.0).b(255, 255, 255, 255).d();
         snowmanxxxxx.b((double)snowman, 0.0, 0.0).a((double)snowmanxx, (double)snowmanxxx).b(255, 255, 255, 255).d();
         snowmanxxxxx.b(0.0, 0.0, 0.0).a(0.0, (double)snowmanxxx).b(255, 255, 255, 255).d();
         snowmanxxxx.b();
         this.d();
         bfl.a(true);
         bfl.a(true, true, true, true);
      }
   }

   public void f() {
      this.a(true);
      bfl.a(this.i[0], this.i[1], this.i[2], this.i[3]);
      int snowman = 16384;
      if (this.e) {
         bfl.a(1.0);
         snowman |= 256;
      }

      bfl.m(snowman);
      this.e();
   }
}
