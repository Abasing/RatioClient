import com.google.common.collect.Lists;
import java.util.List;

public class alu extends akw implements km {
   private alz a;
   private cq f;
   private boolean g;
   private boolean h;
   private float i;
   private float j;
   private List<pk> k = Lists.newArrayList();

   public alu() {
   }

   public alu(alz var1, cq var2, boolean var3, boolean var4) {
      this.a = ☃;
      this.f = ☃;
      this.g = ☃;
      this.h = ☃;
   }

   public alz b() {
      return this.a;
   }

   @Override
   public int u() {
      return 0;
   }

   public boolean d() {
      return this.g;
   }

   public cq e() {
      return this.f;
   }

   public boolean g() {
      return this.h;
   }

   public float a(float var1) {
      if (☃ > 1.0F) {
         ☃ = 1.0F;
      }

      return this.j + (this.i - this.j) * ☃;
   }

   public float b(float var1) {
      return this.g ? (this.a(☃) - 1.0F) * this.f.g() : (1.0F - this.a(☃)) * this.f.g();
   }

   public float c(float var1) {
      return this.g ? (this.a(☃) - 1.0F) * this.f.h() : (1.0F - this.a(☃)) * this.f.h();
   }

   public float d(float var1) {
      return this.g ? (this.a(☃) - 1.0F) * this.f.i() : (1.0F - this.a(☃)) * this.f.i();
   }

   private void a(float var1, float var2) {
      if (this.g) {
         ☃ = 1.0F - ☃;
      } else {
         ☃--;
      }

      aug ☃ = afi.M.a(this.b, this.c, this.a, ☃, this.f);
      if (☃ != null) {
         List<pk> ☃x = this.b.b(null, ☃);
         if (!☃x.isEmpty()) {
            this.k.addAll(☃x);

            for (pk ☃xx : this.k) {
               if (this.a.c() == afi.cE && this.g) {
                  switch (this.f.k()) {
                     case a:
                        ☃xx.v = this.f.g();
                        break;
                     case b:
                        ☃xx.w = this.f.h();
                        break;
                     case c:
                        ☃xx.x = this.f.i();
                  }
               } else {
                  ☃xx.d(☃ * this.f.g(), ☃ * this.f.h(), ☃ * this.f.i());
               }
            }

            this.k.clear();
         }
      }
   }

   public void h() {
      if (this.j < 1.0F && this.b != null) {
         this.j = this.i = 1.0F;
         this.b.t(this.c);
         this.y();
         if (this.b.p(this.c).c() == afi.M) {
            this.b.a(this.c, this.a, 3);
            this.b.d(this.c, this.a.c());
         }
      }
   }

   @Override
   public void c() {
      this.j = this.i;
      if (this.j >= 1.0F) {
         this.a(1.0F, 0.25F);
         this.b.t(this.c);
         this.y();
         if (this.b.p(this.c).c() == afi.M) {
            this.b.a(this.c, this.a, 3);
            this.b.d(this.c, this.a.c());
         }
      } else {
         this.i += 0.5F;
         if (this.i >= 1.0F) {
            this.i = 1.0F;
         }

         if (this.g) {
            this.a(this.i, this.i - this.j + 0.0625F);
         }
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a = afh.c(☃.f("blockId")).a(☃.f("blockData"));
      this.f = cq.a(☃.f("facing"));
      this.j = this.i = ☃.h("progress");
      this.g = ☃.n("extending");
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("blockId", afh.a(this.a.c()));
      ☃.a("blockData", this.a.c().c(this.a));
      ☃.a("facing", this.f.a());
      ☃.a("progress", this.j);
      ☃.a("extending", this.g);
   }
}
