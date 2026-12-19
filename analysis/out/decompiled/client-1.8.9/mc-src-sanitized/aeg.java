import java.util.Random;

public class aeg extends ady {
   private int aG;
   protected static final aoj aD = new aoj(false, true);
   protected static final aoj aE = new aoj(false, false);
   protected static final apn aF = new apn(false);

   public aeg(int var1, int var2) {
      super(snowman);
      this.aG = snowman;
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
         this.ai = snowman;
         if (snowman) {
            this.aj = (this.aj & 16711422) >> 1;
         }

         return this;
      } else {
         return super.a(snowman, snowman);
      }
   }

   @Override
   public aoh a(Random var1) {
      if (this.aG == 3 && snowman.nextInt(3) > 0) {
         return aF;
      } else {
         return (aoh)(this.aG != 2 && snowman.nextInt(5) != 0 ? this.aA : aE);
      }
   }

   @Override
   public agw.a a(Random var1, cj var2) {
      if (this.aG == 1) {
         double snowman = ns.a((1.0 + af.a(snowman.n() / 48.0, snowman.p() / 48.0)) / 2.0, 0.0, 0.9999);
         agw.a snowmanx = agw.a.values()[(int)(snowman * agw.a.values().length)];
         return snowmanx == agw.a.c ? agw.a.b : snowmanx;
      } else {
         return super.a(snowman, snowman);
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      if (this.aG == 3) {
         for (int snowman = 0; snowman < 4; snowman++) {
            for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
               int snowmanxx = snowman * 4 + 1 + 8 + snowman.nextInt(3);
               int snowmanxxx = snowmanx * 4 + 1 + 8 + snowman.nextInt(3);
               cj snowmanxxxx = snowman.m(snowman.a(snowmanxx, 0, snowmanxxx));
               if (snowman.nextInt(20) == 0) {
                  aoz snowmanxxxxx = new aoz();
                  snowmanxxxxx.b(snowman, snowman, snowmanxxxx);
               } else {
                  aoh snowmanxxxxx = this.a(snowman);
                  snowmanxxxxx.e();
                  if (snowmanxxxxx.b(snowman, snowman, snowmanxxxx)) {
                     snowmanxxxxx.a(snowman, snowman, snowmanxxxx);
                  }
               }
            }
         }
      }

      int snowman = snowman.nextInt(5) - 3;
      if (this.aG == 1) {
         snowman += 2;
      }

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         int snowmanxxx = snowman.nextInt(3);
         if (snowmanxxx == 0) {
            ag.a(agi.b.b);
         } else if (snowmanxxx == 1) {
            ag.a(agi.b.e);
         } else if (snowmanxxx == 2) {
            ag.a(agi.b.f);
         }

         for (int snowmanxxxx = 0; snowmanxxxx < 5; snowmanxxxx++) {
            int snowmanxxxxx = snowman.nextInt(16) + 8;
            int snowmanxxxxxx = snowman.nextInt(16) + 8;
            int snowmanxxxxxxx = snowman.nextInt(snowman.m(snowman.a(snowmanxxxxx, 0, snowmanxxxxxx)).o() + 32);
            if (ag.b(snowman, snowman, new cj(snowman.n() + snowmanxxxxx, snowmanxxxxxxx, snowman.p() + snowmanxxxxxx))) {
               break;
            }
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   public int b(cj var1) {
      int snowman = super.b(snowman);
      return this.aG == 3 ? (snowman & 16711422) + 2634762 >> 1 : snowman;
   }

   @Override
   protected ady d(int var1) {
      if (this.az == ady.t.az) {
         aeg snowman = new aeg(snowman, 1);
         snowman.a(new ady.a(this.an, this.ao + 0.2F));
         snowman.a("Flower Forest");
         snowman.a(6976549, true);
         snowman.a(8233509);
         return snowman;
      } else {
         return this.az != ady.Q.az && this.az != ady.R.az ? new aem(snowman, this) {
            @Override
            public void a(adm var1, Random var2, cj var3) {
               this.aE.a(snowman, snowman, snowman);
            }
         } : new aem(snowman, this) {
            @Override
            public aoh a(Random var1) {
               return snowman.nextBoolean() ? aeg.aD : aeg.aE;
            }
         };
      }
   }
}
