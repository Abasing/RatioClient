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
      this.b = ☃;
   }

   public void a() {
      this.j();
      if (this.b.k_()) {
         afh ☃ = this.b.o.p(new cj(this.b.s, this.b.aR().b, this.b.u)).c();
         if (☃ == afi.au) {
            this.h = "ladder";
         } else if (☃ == afi.bn) {
            this.h = "vines";
         }
      } else if (this.b.V()) {
         this.h = "water";
      }
   }

   public void a(ow var1, float var2, float var3) {
      this.g();
      this.a();
      ou ☃ = new ou(☃, this.b.W, ☃, ☃, this.h, this.b.O);
      this.a.add(☃);
      this.c = this.b.W;
      this.g = true;
      if (☃.f() && !this.f && this.b.ai()) {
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
         ou ☃ = this.i();
         ou ☃x = this.a.get(this.a.size() - 1);
         eu ☃xx = ☃x.h();
         pk ☃xxx = ☃x.a().j();
         eu ☃xxxx;
         if (☃ != null && ☃x.a() == ow.i) {
            eu ☃xxxxx = ☃.h();
            if (☃.a() == ow.i || ☃.a() == ow.j) {
               ☃xxxx = new fb("death.fell.accident." + this.a(☃), this.b.f_());
            } else if (☃xxxxx != null && (☃xx == null || !☃xxxxx.equals(☃xx))) {
               pk ☃xxxxxx = ☃.a().j();
               zx ☃xxxxxxx = ☃xxxxxx instanceof pr ? ((pr)☃xxxxxx).bA() : null;
               if (☃xxxxxxx != null && ☃xxxxxxx.s()) {
                  ☃xxxx = new fb("death.fell.assist.item", this.b.f_(), ☃xxxxx, ☃xxxxxxx.C());
               } else {
                  ☃xxxx = new fb("death.fell.assist", this.b.f_(), ☃xxxxx);
               }
            } else if (☃xx != null) {
               zx ☃xxxxxx = ☃xxx instanceof pr ? ((pr)☃xxx).bA() : null;
               if (☃xxxxxx != null && ☃xxxxxx.s()) {
                  ☃xxxx = new fb("death.fell.finish.item", this.b.f_(), ☃xx, ☃xxxxxx.C());
               } else {
                  ☃xxxx = new fb("death.fell.finish", this.b.f_(), ☃xx);
               }
            } else {
               ☃xxxx = new fb("death.fell.killer", this.b.f_());
            }
         } else {
            ☃xxxx = ☃x.a().b(this.b);
         }

         return ☃xxxx;
      }
   }

   public pr c() {
      pr ☃ = null;
      wn ☃x = null;
      float ☃xx = 0.0F;
      float ☃xxx = 0.0F;

      for (ou ☃xxxx : this.a) {
         if (☃xxxx.a().j() instanceof wn && (☃x == null || ☃xxxx.c() > ☃xxx)) {
            ☃xxx = ☃xxxx.c();
            ☃x = (wn)☃xxxx.a().j();
         }

         if (☃xxxx.a().j() instanceof pr && (☃ == null || ☃xxxx.c() > ☃xx)) {
            ☃xx = ☃xxxx.c();
            ☃ = (pr)☃xxxx.a().j();
         }
      }

      return (pr)(☃x != null && ☃xxx >= ☃xx / 3.0F ? ☃x : ☃);
   }

   private ou i() {
      ou ☃ = null;
      ou ☃x = null;
      int ☃xx = 0;
      float ☃xxx = 0.0F;

      for (int ☃xxxx = 0; ☃xxxx < this.a.size(); ☃xxxx++) {
         ou ☃xxxxx = this.a.get(☃xxxx);
         ou ☃xxxxxx = ☃xxxx > 0 ? this.a.get(☃xxxx - 1) : null;
         if ((☃xxxxx.a() == ow.i || ☃xxxxx.a() == ow.j) && ☃xxxxx.i() > 0.0F && (☃ == null || ☃xxxxx.i() > ☃xxx)) {
            if (☃xxxx > 0) {
               ☃ = ☃xxxxxx;
            } else {
               ☃ = ☃xxxxx;
            }

            ☃xxx = ☃xxxxx.i();
         }

         if (☃xxxxx.g() != null && (☃x == null || ☃xxxxx.c() > ☃xx)) {
            ☃x = ☃xxxxx;
         }
      }

      if (☃xxx > 5.0F && ☃ != null) {
         return ☃;
      } else {
         return ☃xx > 5 && ☃x != null ? ☃x : null;
      }
   }

   private String a(ou var1) {
      return ☃.g() == null ? "generic" : ☃.g();
   }

   public int f() {
      return this.f ? this.b.W - this.d : this.e - this.d;
   }

   private void j() {
      this.h = null;
   }

   public void g() {
      int ☃ = this.f ? 300 : 100;
      if (this.g && (!this.b.ai() || this.b.W - this.c > ☃)) {
         boolean ☃x = this.f;
         this.g = false;
         this.f = false;
         this.e = this.b.W;
         if (☃x) {
            this.b.j();
         }

         this.a.clear();
      }
   }

   public pr h() {
      return this.b;
   }
}
