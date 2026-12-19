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
      this.a = snowman;
      this.f = snowman;
      this.g = snowman;
      this.h = snowman;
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
      if (snowman > 1.0F) {
         snowman = 1.0F;
      }

      return this.j + (this.i - this.j) * snowman;
   }

   public float b(float var1) {
      return this.g ? (this.a(snowman) - 1.0F) * this.f.g() : (1.0F - this.a(snowman)) * this.f.g();
   }

   public float c(float var1) {
      return this.g ? (this.a(snowman) - 1.0F) * this.f.h() : (1.0F - this.a(snowman)) * this.f.h();
   }

   public float d(float var1) {
      return this.g ? (this.a(snowman) - 1.0F) * this.f.i() : (1.0F - this.a(snowman)) * this.f.i();
   }

   private void a(float var1, float var2) {
      if (this.g) {
         snowman = 1.0F - snowman;
      } else {
         snowman--;
      }

      aug snowman = afi.M.a(this.b, this.c, this.a, snowman, this.f);
      if (snowman != null) {
         List<pk> snowmanx = this.b.b(null, snowman);
         if (!snowmanx.isEmpty()) {
            this.k.addAll(snowmanx);

            for (pk snowmanxx : this.k) {
               if (this.a.c() == afi.cE && this.g) {
                  switch (this.f.k()) {
                     case a:
                        snowmanxx.v = this.f.g();
                        break;
                     case b:
                        snowmanxx.w = this.f.h();
                        break;
                     case c:
                        snowmanxx.x = this.f.i();
                  }
               } else {
                  snowmanxx.d(snowman * this.f.g(), snowman * this.f.h(), snowman * this.f.i());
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
      super.a(snowman);
      this.a = afh.c(snowman.f("blockId")).a(snowman.f("blockData"));
      this.f = cq.a(snowman.f("facing"));
      this.j = this.i = snowman.h("progress");
      this.g = snowman.n("extending");
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("blockId", afh.a(this.a.c()));
      snowman.a("blockData", this.a.c().c(this.a));
      snowman.a("facing", this.f.a());
      snowman.a("progress", this.j);
      snowman.a("extending", this.g);
   }
}
