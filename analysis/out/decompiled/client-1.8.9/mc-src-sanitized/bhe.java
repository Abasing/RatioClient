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
      Calendar snowman = Calendar.getInstance();
      if (snowman.get(2) + 1 == 12 && snowman.get(5) >= 24 && snowman.get(5) <= 26) {
         this.k = true;
      }
   }

   public void a(aky var1, double var2, double var4, double var6, float var8, int var9) {
      bfl.j();
      bfl.c(515);
      bfl.a(true);
      int snowman;
      if (!snowman.t()) {
         snowman = 0;
      } else {
         afh snowmanx = snowman.w();
         snowman = snowman.u();
         if (snowmanx instanceof afs && snowman == 0) {
            ((afs)snowmanx).e(snowman.z(), snowman.v(), snowman.z().p(snowman.v()));
            snowman = snowman.u();
         }

         snowman.m();
      }

      if (snowman.f == null && snowman.h == null) {
         baz snowmanx;
         if (snowman.g == null && snowman.i == null) {
            snowmanx = this.i;
            if (snowman >= 0) {
               this.a(a[snowman]);
               bfl.n(5890);
               bfl.E();
               bfl.a(4.0F, 4.0F, 1.0F);
               bfl.b(0.0625F, 0.0625F, 0.0625F);
               bfl.n(5888);
            } else if (this.k) {
               this.a(g);
            } else if (snowman.n() == 1) {
               this.a(f);
            } else {
               this.a(h);
            }
         } else {
            snowmanx = this.j;
            if (snowman >= 0) {
               this.a(a[snowman]);
               bfl.n(5890);
               bfl.E();
               bfl.a(8.0F, 4.0F, 1.0F);
               bfl.b(0.0625F, 0.0625F, 0.0625F);
               bfl.n(5888);
            } else if (this.k) {
               this.a(d);
            } else if (snowman.n() == 1) {
               this.a(c);
            } else {
               this.a(e);
            }
         }

         bfl.E();
         bfl.B();
         if (snowman < 0) {
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }

         bfl.b((float)snowman, (float)snowman + 1.0F, (float)snowman + 1.0F);
         bfl.a(1.0F, -1.0F, -1.0F);
         bfl.b(0.5F, 0.5F, 0.5F);
         int snowmanxx = 0;
         if (snowman == 2) {
            snowmanxx = 180;
         }

         if (snowman == 3) {
            snowmanxx = 0;
         }

         if (snowman == 4) {
            snowmanxx = 90;
         }

         if (snowman == 5) {
            snowmanxx = -90;
         }

         if (snowman == 2 && snowman.g != null) {
            bfl.b(1.0F, 0.0F, 0.0F);
         }

         if (snowman == 5 && snowman.i != null) {
            bfl.b(0.0F, 0.0F, -1.0F);
         }

         bfl.b((float)snowmanxx, 0.0F, 1.0F, 0.0F);
         bfl.b(-0.5F, -0.5F, -0.5F);
         float snowmanxxx = snowman.k + (snowman.j - snowman.k) * snowman;
         if (snowman.f != null) {
            float snowmanxxxx = snowman.f.k + (snowman.f.j - snowman.f.k) * snowman;
            if (snowmanxxxx > snowmanxxx) {
               snowmanxxx = snowmanxxxx;
            }
         }

         if (snowman.h != null) {
            float snowmanxxxx = snowman.h.k + (snowman.h.j - snowman.h.k) * snowman;
            if (snowmanxxxx > snowmanxxx) {
               snowmanxxx = snowmanxxxx;
            }
         }

         snowmanxxx = 1.0F - snowmanxxx;
         snowmanxxx = 1.0F - snowmanxxx * snowmanxxx * snowmanxxx;
         snowmanx.a.f = -(snowmanxxx * (float) Math.PI / 2.0F);
         snowmanx.a();
         bfl.C();
         bfl.F();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (snowman >= 0) {
            bfl.n(5890);
            bfl.F();
            bfl.n(5888);
         }
      }
   }
}
