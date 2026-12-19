import org.apache.commons.lang3.StringUtils;

public abstract class st extends rd {
   protected final py e;
   protected boolean f;
   private boolean a;
   private int b;
   private int c;
   private int d;

   public st(py var1, boolean var2) {
      this(snowman, snowman, false);
   }

   public st(py var1, boolean var2, boolean var3) {
      this.e = snowman;
      this.f = snowman;
      this.a = snowman;
   }

   @Override
   public boolean b() {
      pr snowman = this.e.u();
      if (snowman == null) {
         return false;
      } else if (!snowman.ai()) {
         return false;
      } else {
         auq snowmanx = this.e.bO();
         auq snowmanxx = snowman.bO();
         if (snowmanx != null && snowmanxx == snowmanx) {
            return false;
         } else {
            double snowmanxxx = this.f();
            if (this.e.h(snowman) > snowmanxxx * snowmanxxx) {
               return false;
            } else {
               if (this.f) {
                  if (this.e.t().a(snowman)) {
                     this.d = 0;
                  } else if (++this.d > 60) {
                     return false;
                  }
               }

               return !(snowman instanceof wn) || !((wn)snowman).bA.a;
            }
         }
      }
   }

   protected double f() {
      qc snowman = this.e.a(vy.b);
      return snowman == null ? 16.0 : snowman.e();
   }

   @Override
   public void c() {
      this.b = 0;
      this.c = 0;
      this.d = 0;
   }

   @Override
   public void d() {
      this.e.d(null);
   }

   public static boolean a(ps var0, pr var1, boolean var2, boolean var3) {
      if (snowman == null) {
         return false;
      } else if (snowman == snowman) {
         return false;
      } else if (!snowman.ai()) {
         return false;
      } else if (!snowman.a((Class<? extends pr>)snowman.getClass())) {
         return false;
      } else {
         auq snowman = snowman.bO();
         auq snowmanx = snowman.bO();
         if (snowman != null && snowmanx == snowman) {
            return false;
         } else {
            if (snowman instanceof px && StringUtils.isNotEmpty(((px)snowman).b())) {
               if (snowman instanceof px && ((px)snowman).b().equals(((px)snowman).b())) {
                  return false;
               }

               if (snowman == ((px)snowman).m_()) {
                  return false;
               }
            } else if (snowman instanceof wn && !snowman && ((wn)snowman).bA.a) {
               return false;
            }

            return !snowman || snowman.t().a(snowman);
         }
      }
   }

   protected boolean a(pr var1, boolean var2) {
      if (!a(this.e, snowman, snowman, this.f)) {
         return false;
      } else if (!this.e.e(new cj(snowman))) {
         return false;
      } else {
         if (this.a) {
            if (--this.c <= 0) {
               this.b = 0;
            }

            if (this.b == 0) {
               this.b = this.a(snowman) ? 1 : 2;
            }

            if (this.b == 2) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean a(pr var1) {
      this.c = 10 + this.e.bc().nextInt(5);
      asx snowman = this.e.s().a(snowman);
      if (snowman == null) {
         return false;
      } else {
         asv snowmanx = snowman.c();
         if (snowmanx == null) {
            return false;
         } else {
            int snowmanxx = snowmanx.a - ns.c(snowman.s);
            int snowmanxxx = snowmanx.c - ns.c(snowman.u);
            return snowmanxx * snowmanxx + snowmanxxx * snowmanxxx <= 2.25;
         }
      }
   }
}
