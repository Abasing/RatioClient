import com.google.common.collect.Maps;
import java.util.Map;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class akw {
   private static final Logger a = LogManager.getLogger();
   private static Map<String, Class<? extends akw>> f = Maps.newHashMap();
   private static Map<Class<? extends akw>, String> g = Maps.newHashMap();
   protected adm b;
   protected cj c = cj.a;
   protected boolean d;
   private int h = -1;
   protected afh e;

   private static void a(Class<? extends akw> var0, String var1) {
      if (f.containsKey(snowman)) {
         throw new IllegalArgumentException("Duplicate id: " + snowman);
      } else {
         f.put(snowman, snowman);
         g.put(snowman, snowman);
      }
   }

   public adm z() {
      return this.b;
   }

   public void a(adm var1) {
      this.b = snowman;
   }

   public boolean t() {
      return this.b != null;
   }

   public void a(dn var1) {
      this.c = new cj(snowman.f("x"), snowman.f("y"), snowman.f("z"));
   }

   public void b(dn var1) {
      String snowman = g.get(this.getClass());
      if (snowman == null) {
         throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
      } else {
         snowman.a("id", snowman);
         snowman.a("x", this.c.n());
         snowman.a("y", this.c.o());
         snowman.a("z", this.c.p());
      }
   }

   public static akw c(dn var0) {
      akw snowman = null;

      try {
         Class<? extends akw> snowmanx = f.get(snowman.j("id"));
         if (snowmanx != null) {
            snowman = snowmanx.newInstance();
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      if (snowman != null) {
         snowman.a(snowman);
      } else {
         a.warn("Skipping BlockEntity with id " + snowman.j("id"));
      }

      return snowman;
   }

   public int u() {
      if (this.h == -1) {
         alz snowman = this.b.p(this.c);
         this.h = snowman.c().c(snowman);
      }

      return this.h;
   }

   public void p_() {
      if (this.b != null) {
         alz snowman = this.b.p(this.c);
         this.h = snowman.c().c(snowman);
         this.b.b(this.c, this);
         if (this.w() != afi.a) {
            this.b.e(this.c, this.w());
         }
      }
   }

   public double a(double var1, double var3, double var5) {
      double snowman = this.c.n() + 0.5 - snowman;
      double snowmanx = this.c.o() + 0.5 - snowman;
      double snowmanxx = this.c.p() + 0.5 - snowman;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public double s() {
      return 4096.0;
   }

   public cj v() {
      return this.c;
   }

   public afh w() {
      if (this.e == null) {
         this.e = this.b.p(this.c).c();
      }

      return this.e;
   }

   public ff y_() {
      return null;
   }

   public boolean x() {
      return this.d;
   }

   public void y() {
      this.d = true;
   }

   public void D() {
      this.d = false;
   }

   public boolean c(int var1, int var2) {
      return false;
   }

   public void E() {
      this.e = null;
      this.h = -1;
   }

   public void a(c var1) {
      snowman.a("Name", new Callable<String>() {
         public String a() throws Exception {
            return akw.g.get(akw.this.getClass()) + " // " + akw.this.getClass().getCanonicalName();
         }
      });
      if (this.b != null) {
         c.a(snowman, this.c, this.w(), this.u());
         snowman.a("Actual block type", new Callable<String>() {
            public String a() throws Exception {
               int snowman = afh.a(akw.this.b.p(akw.this.c).c());

               try {
                  return String.format("ID #%d (%s // %s)", snowman, afh.c(snowman).a(), afh.c(snowman).getClass().getCanonicalName());
               } catch (Throwable var3) {
                  return "ID #" + snowman;
               }
            }
         });
         snowman.a("Actual block data value", new Callable<String>() {
            public String a() throws Exception {
               alz snowman = akw.this.b.p(akw.this.c);
               int snowmanx = snowman.c().c(snowman);
               if (snowmanx < 0) {
                  return "Unknown? (Got " + snowmanx + ")";
               } else {
                  String snowmanxx = String.format("%4s", Integer.toBinaryString(snowmanx)).replace(" ", "0");
                  return String.format("%1$d / 0x%1$X / 0b%2$s", snowmanx, snowmanxx);
               }
            }
         });
      }
   }

   public void a(cj var1) {
      this.c = snowman;
   }

   public boolean F() {
      return false;
   }

   static {
      a(alh.class, "Furnace");
      a(aky.class, "Chest");
      a(alf.class, "EnderChest");
      a(ahq.a.class, "RecordPlayer");
      a(alc.class, "Trap");
      a(ald.class, "Dropper");
      a(aln.class, "Sign");
      a(all.class, "MobSpawner");
      a(alm.class, "Music");
      a(alu.class, "Piston");
      a(akx.class, "Cauldron");
      a(ale.class, "EnchantTable");
      a(alp.class, "Airportal");
      a(akz.class, "Control");
      a(akv.class, "Beacon");
      a(alo.class, "Skull");
      a(alb.class, "DLDetector");
      a(alj.class, "Hopper");
      a(ala.class, "Comparator");
      a(alg.class, "FlowerPot");
      a(aku.class, "Banner");
   }
}
