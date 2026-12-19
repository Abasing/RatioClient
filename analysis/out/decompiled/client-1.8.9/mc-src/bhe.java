import java.util.Calendar;

public class bhe extends bhd<aky> {
   private static final jy c = new jy("textures/entity/chest/trapped_double.png");
   private static final jy d = new jy("textures/entity/chest/christmas_double.png");
   private static final jy e = new jy("textures/entity/chest/normal_double.png");
   private static final jy f = new jy("textures/entity/chest/trapped.png");
   private static final jy g = new jy("textures/entity/chest/christmas.png");
   private static final jy h = new jy("textures/entity/chest/normal.png");
   private baz i = new baz();
   private baz j = new bbk();
   private boolean k;

   public bhe() {
      Calendar ☃ = Calendar.getInstance();
      if (☃.get(2) + 1 == 12 && ☃.get(5) >= 24 && ☃.get(5) <= 26) {
         this.k = true;
      }
   }

   public void a(aky var1, double var2, double var4, double var6, float var8, int var9) {
      bfl.j();
      bfl.c(515);
      bfl.a(true);
      int ☃;
      if (!☃.t()) {
         ☃ = 0;
      } else {
         afh ☃x = ☃.w();
         ☃ = ☃.u();
         if (☃x instanceof afs && ☃ == 0) {
            ((afs)☃x).e(☃.z(), ☃.v(), ☃.z().p(☃.v()));
            ☃ = ☃.u();
         }

         ☃.m();
      }

      if (☃.f == null && ☃.h == null) {
         baz ☃x;
         if (☃.g == null && ☃.i == null) {
            ☃x = this.i;
            if (☃ >= 0) {
               this.a(a[☃]);
               bfl.n(5890);
               bfl.E();
               bfl.a(4.0F, 4.0F, 1.0F);
               bfl.b(0.0625F, 0.0625F, 0.0625F);
               bfl.n(5888);
            } else if (this.k) {
               this.a(g);
            } else if (☃.n() == 1) {
               this.a(f);
            } else {
               this.a(h);
            }
         } else {
            ☃x = this.j;
            if (☃ >= 0) {
               this.a(a[☃]);
               bfl.n(5890);
               bfl.E();
               bfl.a(8.0F, 4.0F, 1.0F);
               bfl.b(0.0625F, 0.0625F, 0.0625F);
               bfl.n(5888);
            } else if (this.k) {
               this.a(d);
            } else if (☃.n() == 1) {
               this.a(c);
            } else {
               this.a(e);
            }
         }

         bfl.E();
         bfl.B();
         if (☃ < 0) {
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }

         bfl.b((float)☃, (float)☃ + 1.0F, (float)☃ + 1.0F);
         bfl.a(1.0F, -1.0F, -1.0F);
         bfl.b(0.5F, 0.5F, 0.5F);
         int ☃xx = 0;
         if (☃ == 2) {
            ☃xx = 180;
         }

         if (☃ == 3) {
            ☃xx = 0;
         }

         if (☃ == 4) {
            ☃xx = 90;
         }

         if (☃ == 5) {
            ☃xx = -90;
         }

         if (☃ == 2 && ☃.g != null) {
            bfl.b(1.0F, 0.0F, 0.0F);
         }

         if (☃ == 5 && ☃.i != null) {
            bfl.b(0.0F, 0.0F, -1.0F);
         }

         bfl.b((float)☃xx, 0.0F, 1.0F, 0.0F);
         bfl.b(-0.5F, -0.5F, -0.5F);
         float ☃xxx = ☃.k + (☃.j - ☃.k) * ☃;
         if (☃.f != null) {
            float ☃xxxx = ☃.f.k + (☃.f.j - ☃.f.k) * ☃;
            if (☃xxxx > ☃xxx) {
               ☃xxx = ☃xxxx;
            }
         }

         if (☃.h != null) {
            float ☃xxxx = ☃.h.k + (☃.h.j - ☃.h.k) * ☃;
            if (☃xxxx > ☃xxx) {
               ☃xxx = ☃xxxx;
            }
         }

         ☃xxx = 1.0F - ☃xxx;
         ☃xxx = 1.0F - ☃xxx * ☃xxx * ☃xxx;
         ☃x.a.f = -(☃xxx * (float) Math.PI / 2.0F);
         ☃x.a();
         bfl.C();
         bfl.F();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (☃ >= 0) {
            bfl.n(5890);
            bfl.F();
            bfl.n(5888);
         }
      }
   }
}
