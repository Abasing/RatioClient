package mc;
import net.badlion.a.db;
import net.badlion.a.ml;

public class avi implements nu {
   private String a = "";
   private ave b;
   private String c = "";
   private long d = ave.J();
   private boolean e;
   private avr f;
   private bfw g;

   public avi(ave var1) {
      this.b = var1;
      this.f = new avr(var1);
      this.g = new bfw(var1.d, var1.e, false);
      this.g.a(9728);
   }

   public void b(String var1) {
      this.e = false;
      this.d(var1);
   }

   public void a(String var1) {
      this.e = true;
      this.d(var1);
   }

   private void d(String var1) {
      this.c = var1;
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         bfl.m(256);
         bfl.n(5889);
         bfl.D();
         if (bqs.i()) {
            int var2 = this.f.e();
            bfl.a(0.0, this.f.a() * var2, this.f.b() * var2, 0.0, 100.0, 300.0);
         } else {
            avr var3 = new avr(this.b);
            bfl.a(0.0, var3.c(), var3.d(), 0.0, 100.0, 300.0);
         }

         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -200.0F);
      }
   }

   public void c(String var1) {
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         this.d = 0L;
         this.a = var1;
         this.a(-1);
         this.d = 0L;
      }
   }

   public void a(int var1) {
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         long var2 = ave.J();
         if (var2 - this.d >= 100L) {
            this.d = var2;
            if (this.a.isEmpty() && this.c.isEmpty() && !ave.A().E()) {
               return;
            }

            this.b.getLoadingScreenManager().a(null, this.c, ml.SINGLEPLAYER_JOIN);
            this.b.b().a(false);
            bfl.l();
            bfl.d();
            bfl.p();
            db.getInstance().fI().render();
            this.b.b().e();
            this.b.b().c(this.b.d, this.b.e);
            bfl.d();
            bfl.a(516, 0.1F);
            this.b.h();

            try {
               Thread.yield();
            } catch (Exception var5) {
            }
         }
      }
   }

   public void a() {
   }
}
