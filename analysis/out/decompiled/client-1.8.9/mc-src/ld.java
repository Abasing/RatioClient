import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ld implements amv {
   private static final Logger b = LogManager.getLogger();
   private Set<Long> c = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private amy d;
   private amv e;
   private and f;
   public boolean a = true;
   private nq<amy> g = new nq<>();
   private List<amy> h = Lists.newArrayList();
   private le i;

   public ld(le var1, and var2, amv var3) {
      this.d = new amx(☃, 0, 0);
      this.i = ☃;
      this.f = ☃;
      this.e = ☃;
   }

   @Override
   public boolean a(int var1, int var2) {
      return this.g.b(adg.a(☃, ☃));
   }

   public List<amy> a() {
      return this.h;
   }

   public void b(int var1, int var2) {
      if (this.i.t.e()) {
         if (!this.i.c(☃, ☃)) {
            this.c.add(adg.a(☃, ☃));
         }
      } else {
         this.c.add(adg.a(☃, ☃));
      }
   }

   public void b() {
      for (amy ☃ : this.h) {
         this.b(☃.a, ☃.b);
      }
   }

   public amy c(int var1, int var2) {
      long ☃ = adg.a(☃, ☃);
      this.c.remove(☃);
      amy ☃x = this.g.a(☃);
      if (☃x == null) {
         ☃x = this.e(☃, ☃);
         if (☃x == null) {
            if (this.e == null) {
               ☃x = this.d;
            } else {
               try {
                  ☃x = this.e.d(☃, ☃);
               } catch (Throwable var9) {
                  b ☃xx = b.a(var9, "Exception generating new chunk");
                  c ☃xxx = ☃xx.a("Chunk to be generated");
                  ☃xxx.a("Location", String.format("%d,%d", ☃, ☃));
                  ☃xxx.a("Position hash", ☃);
                  ☃xxx.a("Generator", this.e.f());
                  throw new e(☃xx);
               }
            }
         }

         this.g.a(☃, ☃x);
         this.h.add(☃x);
         ☃x.c();
         ☃x.a(this, this, ☃, ☃);
      }

      return ☃x;
   }

   @Override
   public amy d(int var1, int var2) {
      amy ☃ = this.g.a(adg.a(☃, ☃));
      if (☃ == null) {
         return !this.i.ad() && !this.a ? this.d : this.c(☃, ☃);
      } else {
         return ☃;
      }
   }

   private amy e(int var1, int var2) {
      if (this.f == null) {
         return null;
      } else {
         try {
            amy ☃ = this.f.a(this.i, ☃, ☃);
            if (☃ != null) {
               ☃.b(this.i.K());
               if (this.e != null) {
                  this.e.a(☃, ☃, ☃);
               }
            }

            return ☃;
         } catch (Exception var4) {
            b.error("Couldn't load chunk", var4);
            return null;
         }
      }
   }

   private void a(amy var1) {
      if (this.f != null) {
         try {
            this.f.b(this.i, ☃);
         } catch (Exception var3) {
            b.error("Couldn't save entities", var3);
         }
      }
   }

   private void b(amy var1) {
      if (this.f != null) {
         try {
            ☃.b(this.i.K());
            this.f.a(this.i, ☃);
         } catch (IOException var3) {
            b.error("Couldn't save chunk", var3);
         } catch (adn var4) {
            b.error("Couldn't save chunk; already in use by another instance of Minecraft?", var4);
         }
      }
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      amy ☃ = this.d(☃, ☃);
      if (!☃.t()) {
         ☃.n();
         if (this.e != null) {
            this.e.a(☃, ☃, ☃);
            ☃.e();
         }
      }
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      if (this.e != null && this.e.a(☃, ☃, ☃, ☃)) {
         amy ☃ = this.d(☃, ☃);
         ☃.e();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      int ☃ = 0;
      List<amy> ☃x = Lists.newArrayList(this.h);

      for (int ☃xx = 0; ☃xx < ☃x.size(); ☃xx++) {
         amy ☃xxx = ☃x.get(☃xx);
         if (☃) {
            this.a(☃xxx);
         }

         if (☃xxx.a(☃)) {
            this.b(☃xxx);
            ☃xxx.f(false);
            if (++☃ == 24 && !☃) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public void c() {
      if (this.f != null) {
         this.f.b();
      }
   }

   @Override
   public boolean d() {
      if (!this.i.c) {
         for (int ☃ = 0; ☃ < 100; ☃++) {
            if (!this.c.isEmpty()) {
               Long ☃x = this.c.iterator().next();
               amy ☃xx = this.g.a(☃x);
               if (☃xx != null) {
                  ☃xx.d();
                  this.b(☃xx);
                  this.a(☃xx);
                  this.g.d(☃x);
                  this.h.remove(☃xx);
               }

               this.c.remove(☃x);
            }
         }

         if (this.f != null) {
            this.f.a();
         }
      }

      return this.e.d();
   }

   @Override
   public boolean e() {
      return !this.i.c;
   }

   @Override
   public String f() {
      return "ServerChunkCache: " + this.g.a() + " Drop: " + this.c.size();
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      return this.e.a(☃, ☃);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return this.e.a(☃, ☃, ☃);
   }

   @Override
   public int g() {
      return this.g.a();
   }

   @Override
   public void a(amy var1, int var2, int var3) {
   }

   @Override
   public amy a(cj var1) {
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }
}
