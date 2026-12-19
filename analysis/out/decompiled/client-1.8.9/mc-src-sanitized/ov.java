import com.google.common.collect.Lists;
import java.util.List;

public class ov {
   private final List<ou> a = Lists.newArrayList();
   private final pr b;
   private int c;
   private int d;
   private int e;
   private boolean f;
   private boolean g;
   private String h;

   public ov(pr var1) {
      this.b = snowman;
   }

   public void a() {
      this.j();
      if (this.b.k_()) {
         afh snowman = this.b.o.p(new cj(this.b.s, this.b.aR().b, this.b.u)).c();
         if (snowman == afi.au) {
            this.h = "ladder";
         } else if (snowman == afi.bn) {
            this.h = "vines";
         }
      } else if (this.b.V()) {
         this.h = "water";
      }
   }

   public void a(ow var1, float var2, float var3) {
      this.g();
      this.a();
      ou snowman = new ou(snowman, this.b.W, snowman, snowman, this.h, this.b.O);
      this.a.add(snowman);
      this.c = this.b.W;
      this.g = true;
      if (snowman.f() && !this.f && this.b.ai()) {
         this.f = true;
         this.d = this.b.W;
         this.e = this.d;
         this.b.h_();
      }
   }

   public eu b() {
      if (this.a.size() == 0) {
         return new fb("death.attack.generic", this.b.f_());
      } else {
         ou snowman = this.i();
         ou snowmanx = this.a.get(this.a.size() - 1);
         eu snowmanxx = snowmanx.h();
         pk snowmanxxx = snowmanx.a().j();
         eu snowmanxxxx;
         if (snowman != null && snowmanx.a() == ow.i) {
            eu snowmanxxxxx = snowman.h();
            if (snowman.a() == ow.i || snowman.a() == ow.j) {
               snowmanxxxx = new fb("death.fell.accident." + this.a(snowman), this.b.f_());
            } else if (snowmanxxxxx != null && (snowmanxx == null || !snowmanxxxxx.equals(snowmanxx))) {
               pk snowmanxxxxxx = snowman.a().j();
               zx snowmanxxxxxxx = snowmanxxxxxx instanceof pr ? ((pr)snowmanxxxxxx).bA() : null;
               if (snowmanxxxxxxx != null && snowmanxxxxxxx.s()) {
                  snowmanxxxx = new fb("death.fell.assist.item", this.b.f_(), snowmanxxxxx, snowmanxxxxxxx.C());
               } else {
                  snowmanxxxx = new fb("death.fell.assist", this.b.f_(), snowmanxxxxx);
               }
            } else if (snowmanxx != null) {
               zx snowmanxxxxxx = snowmanxxx instanceof pr ? ((pr)snowmanxxx).bA() : null;
               if (snowmanxxxxxx != null && snowmanxxxxxx.s()) {
                  snowmanxxxx = new fb("death.fell.finish.item", this.b.f_(), snowmanxx, snowmanxxxxxx.C());
               } else {
                  snowmanxxxx = new fb("death.fell.finish", this.b.f_(), snowmanxx);
               }
            } else {
               snowmanxxxx = new fb("death.fell.killer", this.b.f_());
            }
         } else {
            snowmanxxxx = snowmanx.a().b(this.b);
         }

         return snowmanxxxx;
      }
   }

   public pr c() {
      pr snowman = null;
      wn snowmanx = null;
      float snowmanxx = 0.0F;
      float snowmanxxx = 0.0F;

      for (ou snowmanxxxx : this.a) {
         if (snowmanxxxx.a().j() instanceof wn && (snowmanx == null || snowmanxxxx.c() > snowmanxxx)) {
            snowmanxxx = snowmanxxxx.c();
            snowmanx = (wn)snowmanxxxx.a().j();
         }

         if (snowmanxxxx.a().j() instanceof pr && (snowman == null || snowmanxxxx.c() > snowmanxx)) {
            snowmanxx = snowmanxxxx.c();
            snowman = (pr)snowmanxxxx.a().j();
         }
      }

      return (pr)(snowmanx != null && snowmanxxx >= snowmanxx / 3.0F ? snowmanx : snowman);
   }

   private ou i() {
      ou snowman = null;
      ou snowmanx = null;
      int snowmanxx = 0;
      float snowmanxxx = 0.0F;

      for (int snowmanxxxx = 0; snowmanxxxx < this.a.size(); snowmanxxxx++) {
         ou snowmanxxxxx = this.a.get(snowmanxxxx);
         ou snowmanxxxxxx = snowmanxxxx > 0 ? this.a.get(snowmanxxxx - 1) : null;
         if ((snowmanxxxxx.a() == ow.i || snowmanxxxxx.a() == ow.j) && snowmanxxxxx.i() > 0.0F && (snowman == null || snowmanxxxxx.i() > snowmanxxx)) {
            if (snowmanxxxx > 0) {
               snowman = snowmanxxxxxx;
            } else {
               snowman = snowmanxxxxx;
            }

            snowmanxxx = snowmanxxxxx.i();
         }

         if (snowmanxxxxx.g() != null && (snowmanx == null || snowmanxxxxx.c() > snowmanxx)) {
            snowmanx = snowmanxxxxx;
         }
      }

      if (snowmanxxx > 5.0F && snowman != null) {
         return snowman;
      } else {
         return snowmanxx > 5 && snowmanx != null ? snowmanx : null;
      }
   }

   private String a(ou var1) {
      return snowman.g() == null ? "generic" : snowman.g();
   }

   public int f() {
      return this.f ? this.b.W - this.d : this.e - this.d;
   }

   private void j() {
      this.h = null;
   }

   public void g() {
      int snowman = this.f ? 300 : 100;
      if (this.g && (!this.b.ai() || this.b.W - this.c > snowman)) {
         boolean snowmanx = this.f;
         this.g = false;
         this.f = false;
         this.e = this.b.W;
         if (snowmanx) {
            this.b.j();
         }

         this.a.clear();
      }
   }

   public pr h() {
      return this.b;
   }
}
