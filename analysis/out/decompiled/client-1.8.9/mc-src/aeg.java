import java.util.Random;

public class aeg extends ady {
   private int aG;
   protected static final aoj aD = new aoj(false, true);
   protected static final aoj aE = new aoj(false, false);
   protected static final apn aF = new apn(false);

   public aeg(int var1, int var2) {
      super(☃);
      this.aG = ☃;
      this.as.A = 10;
      this.as.C = 2;
      if (this.aG == 1) {
         this.as.A = 6;
         this.as.B = 100;
         this.as.C = 1;
      }

      this.a(5159473);
      this.a(0.7F, 0.8F);
      if (this.aG == 2) {
         this.aj = 353825;
         this.ai = 3175492;
         this.a(0.6F, 0.6F);
      }

      if (this.aG == 0) {
         this.au.add(new ady.c(ua.class, 5, 4, 4));
      }

      if (this.aG == 3) {
         this.as.A = -999;
      }
   }

   @Override
   protected ady a(int var1, boolean var2) {
      if (this.aG == 2) {
         this.aj = 353825;
         this.ai = ☃;
         if (☃) {
            this.aj = (this.aj & 16711422) >> 1;
         }

         return this;
      } else {
         return super.a(☃, ☃);
      }
   }

   @Override
   public aoh a(Random var1) {
      if (this.aG == 3 && ☃.nextInt(3) > 0) {
         return aF;
      } else {
         return (aoh)(this.aG != 2 && ☃.nextInt(5) != 0 ? this.aA : aE);
      }
   }

   @Override
   public agw.a a(Random var1, cj var2) {
      if (this.aG == 1) {
         double ☃ = ns.a((1.0 + af.a(☃.n() / 48.0, ☃.p() / 48.0)) / 2.0, 0.0, 0.9999);
         agw.a ☃x = agw.a.values()[(int)(☃ * agw.a.values().length)];
         return ☃x == agw.a.c ? agw.a.b : ☃x;
      } else {
         return super.a(☃, ☃);
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      if (this.aG == 3) {
         for (int ☃ = 0; ☃ < 4; ☃++) {
            for (int ☃x = 0; ☃x < 4; ☃x++) {
               int ☃xx = ☃ * 4 + 1 + 8 + ☃.nextInt(3);
               int ☃xxx = ☃x * 4 + 1 + 8 + ☃.nextInt(3);
               cj ☃xxxx = ☃.m(☃.a(☃xx, 0, ☃xxx));
               if (☃.nextInt(20) == 0) {
                  aoz ☃xxxxx = new aoz();
                  ☃xxxxx.b(☃, ☃, ☃xxxx);
               } else {
                  aoh ☃xxxxx = this.a(☃);
                  ☃xxxxx.e();
                  if (☃xxxxx.b(☃, ☃, ☃xxxx)) {
                     ☃xxxxx.a(☃, ☃, ☃xxxx);
                  }
               }
            }
         }
      }

      int ☃ = ☃.nextInt(5) - 3;
      if (this.aG == 1) {
         ☃ += 2;
      }

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         int ☃xxx = ☃.nextInt(3);
         if (☃xxx == 0) {
            ag.a(agi.b.b);
         } else if (☃xxx == 1) {
            ag.a(agi.b.e);
         } else if (☃xxx == 2) {
            ag.a(agi.b.f);
         }

         for (int ☃xxxx = 0; ☃xxxx < 5; ☃xxxx++) {
            int ☃xxxxx = ☃.nextInt(16) + 8;
            int ☃xxxxxx = ☃.nextInt(16) + 8;
            int ☃xxxxxxx = ☃.nextInt(☃.m(☃.a(☃xxxxx, 0, ☃xxxxxx)).o() + 32);
            if (ag.b(☃, ☃, new cj(☃.n() + ☃xxxxx, ☃xxxxxxx, ☃.p() + ☃xxxxxx))) {
               break;
            }
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   public int b(cj var1) {
      int ☃ = super.b(☃);
      return this.aG == 3 ? (☃ & 16711422) + 2634762 >> 1 : ☃;
   }

   @Override
   protected ady d(int var1) {
      if (this.az == ady.t.az) {
         aeg ☃ = new aeg(☃, 1);
         ☃.a(new ady.a(this.an, this.ao + 0.2F));
         ☃.a("Flower Forest");
         ☃.a(6976549, true);
         ☃.a(8233509);
         return ☃;
      } else {
         return this.az != ady.Q.az && this.az != ady.R.az ? new aem(☃, this) {
            @Override
            public void a(adm var1, Random var2, cj var3) {
               this.aE.a(☃, ☃, ☃);
            }
         } : new aem(☃, this) {
            @Override
            public aoh a(Random var1) {
               return ☃.nextBoolean() ? aeg.aD : aeg.aE;
            }
         };
      }
   }
}
