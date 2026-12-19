import com.google.common.collect.Lists;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bct {
   public float a = 64.0F;
   public float b = 32.0F;
   private int r;
   private int s;
   public float c;
   public float d;
   public float e;
   public float f;
   public float g;
   public float h;
   private boolean t;
   private int u;
   public boolean i;
   public boolean j = true;
   public boolean k;
   public List<bcr> l = Lists.newArrayList();
   public List<bct> m;
   public final String n;
   private bbo v;
   public float o;
   public float p;
   public float q;

   public bct(bbo var1, String var2) {
      this.v = snowman;
      snowman.s.add(this);
      this.n = snowman;
      this.b(snowman.t, snowman.u);
   }

   public bct(bbo var1) {
      this(snowman, null);
   }

   public bct(bbo var1, int var2, int var3) {
      this(snowman);
      this.a(snowman, snowman);
   }

   public void a(bct var1) {
      if (this.m == null) {
         this.m = Lists.newArrayList();
      }

      this.m.add(snowman);
   }

   public bct a(int var1, int var2) {
      this.r = snowman;
      this.s = snowman;
      return this;
   }

   public bct a(String var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      snowman = this.n + "." + snowman;
      bcu snowman = this.v.a(snowman);
      this.a(snowman.a, snowman.b);
      this.l.add(new bcr(this, this.r, this.s, snowman, snowman, snowman, snowman, snowman, snowman, 0.0F).a(snowman));
      return this;
   }

   public bct a(float var1, float var2, float var3, int var4, int var5, int var6) {
      this.l.add(new bcr(this, this.r, this.s, snowman, snowman, snowman, snowman, snowman, snowman, 0.0F));
      return this;
   }

   public bct a(float var1, float var2, float var3, int var4, int var5, int var6, boolean var7) {
      this.l.add(new bcr(this, this.r, this.s, snowman, snowman, snowman, snowman, snowman, snowman, 0.0F, snowman));
      return this;
   }

   public void a(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.l.add(new bcr(this, this.r, this.s, snowman, snowman, snowman, snowman, snowman, snowman, snowman));
   }

   public void a(float var1, float var2, float var3) {
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   public void a(float var1) {
      if (!this.k) {
         if (this.j) {
            if (!this.t) {
               this.d(snowman);
            }

            bfl.b(this.o, this.p, this.q);
            if (this.f != 0.0F || this.g != 0.0F || this.h != 0.0F) {
               bfl.E();
               bfl.b(this.c * snowman, this.d * snowman, this.e * snowman);
               if (this.h != 0.0F) {
                  bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
               }

               if (this.g != 0.0F) {
                  bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
               }

               if (this.f != 0.0F) {
                  bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
               }

               bfl.o(this.u);
               if (this.m != null) {
                  for (int snowman = 0; snowman < this.m.size(); snowman++) {
                     this.m.get(snowman).a(snowman);
                  }
               }

               bfl.F();
            } else if (this.c == 0.0F && this.d == 0.0F && this.e == 0.0F) {
               bfl.o(this.u);
               if (this.m != null) {
                  for (int snowman = 0; snowman < this.m.size(); snowman++) {
                     this.m.get(snowman).a(snowman);
                  }
               }
            } else {
               bfl.b(this.c * snowman, this.d * snowman, this.e * snowman);
               bfl.o(this.u);
               if (this.m != null) {
                  for (int snowman = 0; snowman < this.m.size(); snowman++) {
                     this.m.get(snowman).a(snowman);
                  }
               }

               bfl.b(-this.c * snowman, -this.d * snowman, -this.e * snowman);
            }

            bfl.b(-this.o, -this.p, -this.q);
         }
      }
   }

   public void b(float var1) {
      if (!this.k) {
         if (this.j) {
            if (!this.t) {
               this.d(snowman);
            }

            bfl.E();
            bfl.b(this.c * snowman, this.d * snowman, this.e * snowman);
            if (this.g != 0.0F) {
               bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.f != 0.0F) {
               bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (this.h != 0.0F) {
               bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            bfl.o(this.u);
            bfl.F();
         }
      }
   }

   public void c(float var1) {
      if (!this.k) {
         if (this.j) {
            if (!this.t) {
               this.d(snowman);
            }

            if (this.f != 0.0F || this.g != 0.0F || this.h != 0.0F) {
               bfl.b(this.c * snowman, this.d * snowman, this.e * snowman);
               if (this.h != 0.0F) {
                  bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
               }

               if (this.g != 0.0F) {
                  bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
               }

               if (this.f != 0.0F) {
                  bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
               }
            } else if (this.c != 0.0F || this.d != 0.0F || this.e != 0.0F) {
               bfl.b(this.c * snowman, this.d * snowman, this.e * snowman);
            }
         }
      }
   }

   private void d(float var1) {
      this.u = avd.a(1);
      GL11.glNewList(this.u, 4864);
      bfd snowman = bfx.a().c();

      for (int snowmanx = 0; snowmanx < this.l.size(); snowmanx++) {
         this.l.get(snowmanx).a(snowman, snowman);
      }

      GL11.glEndList();
      this.t = true;
   }

   public bct b(int var1, int var2) {
      this.a = snowman;
      this.b = snowman;
      return this;
   }
}
