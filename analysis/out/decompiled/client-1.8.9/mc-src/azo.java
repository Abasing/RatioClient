import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class azo extends axu {
   private static final Logger a = LogManager.getLogger();
   private final axu f;
   private List<azp> g;
   private List<azp> h;
   private azt i;
   private azv r;
   private boolean s = false;

   public azo(axu var1) {
      this.f = ☃;
   }

   @Override
   public void b() {
      this.n.add(new awe(2, this.l / 2 - 154, this.m - 48, bnq.a("resourcePack.openFolder")));
      this.n.add(new awe(1, this.l / 2 + 4, this.m - 48, bnq.a("gui.done")));
      if (!this.s) {
         this.g = Lists.newArrayList();
         this.h = Lists.newArrayList();
         bnm ☃ = this.j.R();
         ☃.a();
         List<bnm.a> ☃x = Lists.newArrayList(☃.b());
         ☃x.removeAll(☃.c());

         for (bnm.a ☃xx : ☃x) {
            this.g.add(new azr(this, ☃xx));
         }

         for (bnm.a ☃xx : Lists.reverse(☃.c())) {
            this.h.add(new azr(this, ☃xx));
         }

         this.h.add(new azq(this));
      }

      this.i = new azt(this.j, 200, this.m, this.g);
      this.i.i(this.l / 2 - 4 - 200);
      this.i.d(7, 8);
      this.r = new azv(this.j, 200, this.m, this.h);
      this.r.i(this.l / 2 + 4);
      this.r.d(7, 8);
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
      this.i.p();
   }

   public boolean a(azp var1) {
      return this.h.contains(☃);
   }

   public List<azp> b(azp var1) {
      return this.a(☃) ? this.h : this.g;
   }

   public List<azp> a() {
      return this.g;
   }

   public List<azp> f() {
      return this.h;
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 2) {
            File ☃ = this.j.R().d();
            String ☃x = ☃.getAbsolutePath();
            if (g.a() == g.a.d) {
               try {
                  a.info(☃x);
                  Runtime.getRuntime().exec(new String[]{"/usr/bin/open", ☃x});
                  return;
               } catch (IOException var9) {
                  a.error("Couldn't open file", var9);
               }
            } else if (g.a() == g.a.c) {
               String ☃xx = String.format("cmd.exe /C start \"Open file\" \"%s\"", ☃x);

               try {
                  Runtime.getRuntime().exec(☃xx);
                  return;
               } catch (IOException var8) {
                  a.error("Couldn't open file", var8);
               }
            }

            boolean ☃xx = false;

            try {
               Class<?> ☃xxx = Class.forName("java.awt.Desktop");
               Object ☃xxxx = ☃xxx.getMethod("getDesktop").invoke(null);
               ☃xxx.getMethod("browse", URI.class).invoke(☃xxxx, ☃.toURI());
            } catch (Throwable var7) {
               a.error("Couldn't open link", var7);
               ☃xx = true;
            }

            if (☃xx) {
               a.info("Opening via system class!");
               Sys.openURL("file://" + ☃x);
            }
         } else if (☃.k == 1) {
            if (this.s) {
               List<bnm.a> ☃xx = Lists.newArrayList();

               for (azp ☃xxx : this.h) {
                  if (☃xxx instanceof azr) {
                     ☃xx.add(((azr)☃xxx).j());
                  }
               }

               Collections.reverse(☃xx);
               this.j.R().a(☃xx);
               this.j.t.k.clear();
               this.j.t.l.clear();

               for (bnm.a ☃xxxx : ☃xx) {
                  this.j.t.k.add(☃xxxx.d());
                  if (☃xxxx.f() != 1) {
                     this.j.t.l.add(☃xxxx.d());
                  }
               }

               this.j.t.b();
               this.j.e();
            }

            this.j.a(this.f);
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      this.i.b(☃, ☃, ☃);
      this.r.b(☃, ☃, ☃);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(☃, ☃, ☃);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c(0);
      this.i.a(☃, ☃, ☃);
      this.r.a(☃, ☃, ☃);
      this.a(this.q, bnq.a("resourcePack.title"), this.l / 2, 16, 16777215);
      this.a(this.q, bnq.a("resourcePack.folderInfo"), this.l / 2 - 77, this.m - 26, 8421504);
      super.a(☃, ☃, ☃);
   }

   public void g() {
      this.s = true;
   }
}
