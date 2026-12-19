import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import tv.twitch.chat.ChatUserInfo;

public abstract class axu extends avp implements awx {
   private static final Logger a = LogManager.getLogger();
   private static final Set<String> f = Sets.newHashSet(new String[]{"http", "https"});
   private static final Splitter g = Splitter.on('\n');
   protected ave j;
   protected bjh k;
   public int l;
   public int m;
   protected List<avs> n = Lists.newArrayList();
   protected List<avy> o = Lists.newArrayList();
   public boolean p;
   protected avn q;
   private avs h;
   private int i;
   private long r;
   private int s;
   private URI t;

   public void a(int var1, int var2, float var3) {
      for (int ☃ = 0; ☃ < this.n.size(); ☃++) {
         this.n.get(☃).a(this.j, ☃, ☃);
      }

      for (int ☃ = 0; ☃ < this.o.size(); ☃++) {
         this.o.get(☃).a(this.j, ☃, ☃);
      }
   }

   protected void a(char var1, int var2) {
      if (☃ == 1) {
         this.j.a(null);
         if (this.j.m == null) {
            this.j.n();
         }
      }
   }

   public static String o() {
      try {
         Transferable ☃ = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
         if (☃ != null && ☃.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return (String)☃.getTransferData(DataFlavor.stringFlavor);
         }
      } catch (Exception var1) {
      }

      return "";
   }

   public static void e(String var0) {
      if (!StringUtils.isEmpty(☃)) {
         try {
            StringSelection ☃ = new StringSelection(☃);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(☃, null);
         } catch (Exception var2) {
         }
      }
   }

   protected void a(zx var1, int var2, int var3) {
      List<String> ☃ = ☃.a(this.j.h, this.j.t.y);

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         if (☃x == 0) {
            ☃.set(☃x, ☃.u().e + ☃.get(☃x));
         } else {
            ☃.set(☃x, a.h + ☃.get(☃x));
         }
      }

      this.a(☃, ☃, ☃);
   }

   protected void a(String var1, int var2, int var3) {
      this.a(Arrays.asList(☃), ☃, ☃);
   }

   protected void a(List<String> var1, int var2, int var3) {
      if (!☃.isEmpty()) {
         bfl.C();
         avc.a();
         bfl.f();
         bfl.i();
         int ☃ = 0;

         for (String ☃x : ☃) {
            int ☃xx = this.q.a(☃x);
            if (☃xx > ☃) {
               ☃ = ☃xx;
            }
         }

         int ☃xx = ☃ + 12;
         int ☃xxx = ☃ - 12;
         int ☃xxxx = 8;
         if (☃.size() > 1) {
            ☃xxxx += 2 + (☃.size() - 1) * 10;
         }

         if (☃xx + ☃ > this.l) {
            ☃xx -= 28 + ☃;
         }

         if (☃xxx + ☃xxxx + 6 > this.m) {
            ☃xxx = this.m - ☃xxxx - 6;
         }

         this.e = 300.0F;
         this.k.a = 300.0F;
         int ☃xxxxx = -267386864;
         this.a(☃xx - 3, ☃xxx - 4, ☃xx + ☃ + 3, ☃xxx - 3, ☃xxxxx, ☃xxxxx);
         this.a(☃xx - 3, ☃xxx + ☃xxxx + 3, ☃xx + ☃ + 3, ☃xxx + ☃xxxx + 4, ☃xxxxx, ☃xxxxx);
         this.a(☃xx - 3, ☃xxx - 3, ☃xx + ☃ + 3, ☃xxx + ☃xxxx + 3, ☃xxxxx, ☃xxxxx);
         this.a(☃xx - 4, ☃xxx - 3, ☃xx - 3, ☃xxx + ☃xxxx + 3, ☃xxxxx, ☃xxxxx);
         this.a(☃xx + ☃ + 3, ☃xxx - 3, ☃xx + ☃ + 4, ☃xxx + ☃xxxx + 3, ☃xxxxx, ☃xxxxx);
         int ☃xxxxxx = 1347420415;
         int ☃xxxxxxx = (☃xxxxxx & 16711422) >> 1 | ☃xxxxxx & 0xFF000000;
         this.a(☃xx - 3, ☃xxx - 3 + 1, ☃xx - 3 + 1, ☃xxx + ☃xxxx + 3 - 1, ☃xxxxxx, ☃xxxxxxx);
         this.a(☃xx + ☃ + 2, ☃xxx - 3 + 1, ☃xx + ☃ + 3, ☃xxx + ☃xxxx + 3 - 1, ☃xxxxxx, ☃xxxxxxx);
         this.a(☃xx - 3, ☃xxx - 3, ☃xx + ☃ + 3, ☃xxx - 3 + 1, ☃xxxxxx, ☃xxxxxx);
         this.a(☃xx - 3, ☃xxx + ☃xxxx + 2, ☃xx + ☃ + 3, ☃xxx + ☃xxxx + 3, ☃xxxxxxx, ☃xxxxxxx);

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃.size(); ☃xxxxxxxx++) {
            String ☃xxxxxxxxx = ☃.get(☃xxxxxxxx);
            this.q.a(☃xxxxxxxxx, (float)☃xx, (float)☃xxx, -1);
            if (☃xxxxxxxx == 0) {
               ☃xxx += 2;
            }

            ☃xxx += 10;
         }

         this.e = 0.0F;
         this.k.a = 0.0F;
         bfl.e();
         bfl.j();
         avc.b();
         bfl.B();
      }
   }

   protected void a(eu var1, int var2, int var3) {
      if (☃ != null && ☃.b().i() != null) {
         ew ☃ = ☃.b().i();
         if (☃.a() == ew.a.c) {
            zx ☃x = null;

            try {
               eb ☃xx = ed.a(☃.b().c());
               if (☃xx instanceof dn) {
                  ☃x = zx.a((dn)☃xx);
               }
            } catch (ec var11) {
            }

            if (☃x != null) {
               this.a(☃x, ☃, ☃);
            } else {
               this.a(a.m + "Invalid Item!", ☃, ☃);
            }
         } else if (☃.a() == ew.a.d) {
            if (this.j.t.y) {
               try {
                  eb ☃x = ed.a(☃.b().c());
                  if (☃x instanceof dn) {
                     List<String> ☃xx = Lists.newArrayList();
                     dn ☃xxx = (dn)☃x;
                     ☃xx.add(☃xxx.j("name"));
                     if (☃xxx.b("type", 8)) {
                        String ☃xxxx = ☃xxx.j("type");
                        ☃xx.add("Type: " + ☃xxxx + " (" + pm.a(☃xxxx) + ")");
                     }

                     ☃xx.add(☃xxx.j("id"));
                     this.a(☃xx, ☃, ☃);
                  } else {
                     this.a(a.m + "Invalid Entity!", ☃, ☃);
                  }
               } catch (ec var10) {
                  this.a(a.m + "Invalid Entity!", ☃, ☃);
               }
            }
         } else if (☃.a() == ew.a.a) {
            this.a(g.splitToList(☃.b().d()), ☃, ☃);
         } else if (☃.a() == ew.a.b) {
            mw ☃x = na.a(☃.b().c());
            if (☃x != null) {
               eu ☃xx = ☃x.e();
               eu ☃xxx = new fb("stats.tooltip.type." + (☃x.d() ? "achievement" : "statistic"));
               ☃xxx.b().b(true);
               String ☃xxxx = ☃x instanceof mq ? ((mq)☃x).f() : null;
               List<String> ☃xxxxx = Lists.newArrayList(new String[]{☃xx.d(), ☃xxx.d()});
               if (☃xxxx != null) {
                  ☃xxxxx.addAll(this.q.c(☃xxxx, 150));
               }

               this.a(☃xxxxx, ☃, ☃);
            } else {
               this.a(a.m + "Invalid statistic/achievement!", ☃, ☃);
            }
         }

         bfl.f();
      }
   }

   protected void a(String var1, boolean var2) {
   }

   protected boolean a(eu var1) {
      if (☃ == null) {
         return false;
      } else {
         et ☃ = ☃.b().h();
         if (r()) {
            if (☃.b().j() != null) {
               this.a(☃.b().j(), false);
            }
         } else if (☃ != null) {
            if (☃.a() == et.a.a) {
               if (!this.j.t.o) {
                  return false;
               }

               try {
                  URI ☃x = new URI(☃.b());
                  String ☃xx = ☃x.getScheme();
                  if (☃xx == null) {
                     throw new URISyntaxException(☃.b(), "Missing protocol");
                  }

                  if (!f.contains(☃xx.toLowerCase())) {
                     throw new URISyntaxException(☃.b(), "Unsupported protocol: " + ☃xx.toLowerCase());
                  }

                  if (this.j.t.p) {
                     this.t = ☃x;
                     this.j.a(new aww(this, ☃.b(), 31102009, false));
                  } else {
                     this.a(☃x);
                  }
               } catch (URISyntaxException var5) {
                  a.error("Can't open url for " + ☃, var5);
               }
            } else if (☃.a() == et.a.b) {
               URI ☃xxx = new File(☃.b()).toURI();
               this.a(☃xxx);
            } else if (☃.a() == et.a.e) {
               this.a(☃.b(), true);
            } else if (☃.a() == et.a.c) {
               this.b(☃.b(), false);
            } else if (☃.a() == et.a.d) {
               ChatUserInfo ☃xxx = this.j.Y().e(☃.b());
               if (☃xxx != null) {
                  this.j.a(new bab(this.j.Y(), ☃xxx));
               } else {
                  a.error("Tried to handle twitch user but couldn't find them!");
               }
            } else {
               a.error("Don't know how to handle " + ☃);
            }

            return true;
         }

         return false;
      }
   }

   public void f(String var1) {
      this.b(☃, true);
   }

   public void b(String var1, boolean var2) {
      if (☃) {
         this.j.q.d().a(☃);
      }

      this.j.h.e(☃);
   }

   protected void a(int var1, int var2, int var3) {
      if (☃ == 0) {
         for (int ☃ = 0; ☃ < this.n.size(); ☃++) {
            avs ☃x = this.n.get(☃);
            if (☃x.c(this.j, ☃, ☃)) {
               this.h = ☃x;
               ☃x.a(this.j.W());
               this.a(☃x);
            }
         }
      }
   }

   protected void b(int var1, int var2, int var3) {
      if (this.h != null && ☃ == 0) {
         this.h.a(☃, ☃);
         this.h = null;
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
   }

   protected void a(avs var1) {
   }

   public void a(ave var1, int var2, int var3) {
      this.j = ☃;
      this.k = ☃.ag();
      this.q = ☃.k;
      this.l = ☃;
      this.m = ☃;
      this.n.clear();
      this.b();
   }

   public void a(int var1, int var2) {
      this.l = ☃;
      this.m = ☃;
   }

   public void b() {
   }

   public void p() {
      if (Mouse.isCreated()) {
         while (Mouse.next()) {
            this.k();
         }
      }

      if (Keyboard.isCreated()) {
         while (Keyboard.next()) {
            this.l();
         }
      }
   }

   public void k() {
      int ☃ = Mouse.getEventX() * this.l / this.j.d;
      int ☃x = this.m - Mouse.getEventY() * this.m / this.j.e - 1;
      int ☃xx = Mouse.getEventButton();
      if (Mouse.getEventButtonState()) {
         if (this.j.t.A && this.s++ > 0) {
            return;
         }

         this.i = ☃xx;
         this.r = ave.J();
         this.a(☃, ☃x, this.i);
      } else if (☃xx != -1) {
         if (this.j.t.A && --this.s > 0) {
            return;
         }

         this.i = -1;
         this.b(☃, ☃x, ☃xx);
      } else if (this.i != -1 && this.r > 0L) {
         long ☃xxx = ave.J() - this.r;
         this.a(☃, ☃x, this.i, ☃xxx);
      }
   }

   public void l() {
      if (Keyboard.getEventKeyState()) {
         this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
      }

      this.j.Z();
   }

   public void e() {
   }

   public void m() {
   }

   public void c() {
      this.b_(0);
   }

   public void b_(int var1) {
      if (this.j.f != null) {
         this.a(0, 0, this.l, this.m, -1072689136, -804253680);
      } else {
         this.c(☃);
      }
   }

   public void c(int var1) {
      bfl.f();
      bfl.n();
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      this.j.P().a(b);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float ☃xx = 32.0F;
      ☃x.a(7, bms.i);
      ☃x.b(0.0, (double)this.m, 0.0).a(0.0, (double)(this.m / 32.0F + ☃)).b(64, 64, 64, 255).d();
      ☃x.b((double)this.l, (double)this.m, 0.0).a((double)(this.l / 32.0F), (double)(this.m / 32.0F + ☃)).b(64, 64, 64, 255).d();
      ☃x.b((double)this.l, 0.0, 0.0).a((double)(this.l / 32.0F), (double)☃).b(64, 64, 64, 255).d();
      ☃x.b(0.0, 0.0, 0.0).a(0.0, (double)☃).b(64, 64, 64, 255).d();
      ☃.b();
   }

   public boolean d() {
      return true;
   }

   @Override
   public void a(boolean var1, int var2) {
      if (☃ == 31102009) {
         if (☃) {
            this.a(this.t);
         }

         this.t = null;
         this.j.a(this);
      }
   }

   private void a(URI var1) {
      try {
         Class<?> ☃ = Class.forName("java.awt.Desktop");
         Object ☃x = ☃.getMethod("getDesktop").invoke(null);
         ☃.getMethod("browse", URI.class).invoke(☃x, ☃);
      } catch (Throwable var4) {
         a.error("Couldn't open link", var4);
      }
   }

   public static boolean q() {
      return ave.a ? Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220) : Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
   }

   public static boolean r() {
      return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
   }

   public static boolean s() {
      return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
   }

   public static boolean d(int var0) {
      return ☃ == 45 && q() && !r() && !s();
   }

   public static boolean e(int var0) {
      return ☃ == 47 && q() && !r() && !s();
   }

   public static boolean f(int var0) {
      return ☃ == 46 && q() && !r() && !s();
   }

   public static boolean g(int var0) {
      return ☃ == 30 && q() && !r() && !s();
   }

   public void b(ave var1, int var2, int var3) {
      this.a(☃, ☃, ☃);
   }
}
