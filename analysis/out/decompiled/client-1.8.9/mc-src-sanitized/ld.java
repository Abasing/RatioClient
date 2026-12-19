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
      this.d = new amx(snowman, 0, 0);
      this.i = snowman;
      this.f = snowman;
      this.e = snowman;
   }

   @Override
   public boolean a(int var1, int var2) {
      return this.g.b(adg.a(snowman, snowman));
   }

   public List<amy> a() {
      return this.h;
   }

   public void b(int var1, int var2) {
      if (this.i.t.e()) {
         if (!this.i.c(snowman, snowman)) {
            this.c.add(adg.a(snowman, snowman));
         }
      } else {
         this.c.add(adg.a(snowman, snowman));
      }
   }

   public void b() {
      for (amy snowman : this.h) {
         this.b(snowman.a, snowman.b);
      }
   }

   public amy c(int var1, int var2) {
      long snowman = adg.a(snowman, snowman);
      this.c.remove(snowman);
      amy snowmanx = this.g.a(snowman);
      if (snowmanx == null) {
         snowmanx = this.e(snowman, snowman);
         if (snowmanx == null) {
            if (this.e == null) {
               snowmanx = this.d;
            } else {
               try {
                  snowmanx = this.e.d(snowman, snowman);
               } catch (Throwable var9) {
                  b snowmanxx = b.a(var9, "Exception generating new chunk");
                  c snowmanxxx = snowmanxx.a("Chunk to be generated");
                  snowmanxxx.a("Location", String.format("%d,%d", snowman, snowman));
                  snowmanxxx.a("Position hash", snowman);
                  snowmanxxx.a("Generator", this.e.f());
                  throw new e(snowmanxx);
               }
            }
         }

         this.g.a(snowman, snowmanx);
         this.h.add(snowmanx);
         snowmanx.c();
         snowmanx.a(this, this, snowman, snowman);
      }

      return snowmanx;
   }

   @Override
   public amy d(int var1, int var2) {
      amy snowman = this.g.a(adg.a(snowman, snowman));
      if (snowman == null) {
         return !this.i.ad() && !this.a ? this.d : this.c(snowman, snowman);
      } else {
         return snowman;
      }
   }

   private amy e(int var1, int var2) {
      if (this.f == null) {
         return null;
      } else {
         try {
            amy snowman = this.f.a(this.i, snowman, snowman);
            if (snowman != null) {
               snowman.b(this.i.K());
               if (this.e != null) {
                  this.e.a(snowman, snowman, snowman);
               }
            }

            return snowman;
         } catch (Exception var4) {
            b.error("Couldn't load chunk", var4);
            return null;
         }
      }
   }

   private void a(amy var1) {
      if (this.f != null) {
         try {
            this.f.b(this.i, snowman);
         } catch (Exception var3) {
            b.error("Couldn't save entities", var3);
         }
      }
   }

   private void b(amy var1) {
      if (this.f != null) {
         try {
            snowman.b(this.i.K());
            this.f.a(this.i, snowman);
         } catch (IOException var3) {
            b.error("Couldn't save chunk", var3);
         } catch (adn var4) {
            b.error("Couldn't save chunk; already in use by another instance of Minecraft?", var4);
         }
      }
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      amy snowman = this.d(snowman, snowman);
      if (!snowman.t()) {
         snowman.n();
         if (this.e != null) {
            this.e.a(snowman, snowman, snowman);
            snowman.e();
         }
      }
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      if (this.e != null && this.e.a(snowman, snowman, snowman, snowman)) {
         amy snowman = this.d(snowman, snowman);
         snowman.e();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      int snowman = 0;
      List<amy> snowmanx = Lists.newArrayList(this.h);

      for (int snowmanxx = 0; snowmanxx < snowmanx.size(); snowmanxx++) {
         amy snowmanxxx = snowmanx.get(snowmanxx);
         if (snowman) {
            this.a(snowmanxxx);
         }

         if (snowmanxxx.a(snowman)) {
            this.b(snowmanxxx);
            snowmanxxx.f(false);
            if (++snowman == 24 && !snowman) {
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
         for (int snowman = 0; snowman < 100; snowman++) {
            if (!this.c.isEmpty()) {
               Long snowmanx = this.c.iterator().next();
               amy snowmanxx = this.g.a(snowmanx);
               if (snowmanxx != null) {
                  snowmanxx.d();
                  this.b(snowmanxx);
                  this.a(snowmanxx);
                  this.g.d(snowmanx);
                  this.h.remove(snowmanxx);
               }

               this.c.remove(snowmanx);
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
      return this.e.a(snowman, snowman);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return this.e.a(snowman, snowman, snowman);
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
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
