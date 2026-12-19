import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class atg extends ate {
   public int b;
   public int c;
   public byte d;
   public byte e;
   public byte[] f = new byte[16384];
   public List<atg.a> g = Lists.newArrayList();
   private Map<wn, atg.a> i = Maps.newHashMap();
   public Map<String, atf> h = Maps.newLinkedHashMap();

   public atg(String var1) {
      super(☃);
   }

   public void a(double var1, double var3, int var5) {
      int ☃ = 128 * (1 << ☃);
      int ☃x = ns.c((☃ + 64.0) / ☃);
      int ☃xx = ns.c((☃ + 64.0) / ☃);
      this.b = ☃x * ☃ + ☃ / 2 - 64;
      this.c = ☃xx * ☃ + ☃ / 2 - 64;
   }

   @Override
   public void a(dn var1) {
      this.d = ☃.d("dimension");
      this.b = ☃.f("xCenter");
      this.c = ☃.f("zCenter");
      this.e = ☃.d("scale");
      this.e = (byte)ns.a(this.e, 0, 4);
      int ☃ = ☃.e("width");
      int ☃x = ☃.e("height");
      if (☃ == 128 && ☃x == 128) {
         this.f = ☃.k("colors");
      } else {
         byte[] ☃xx = ☃.k("colors");
         this.f = new byte[16384];
         int ☃xxx = (128 - ☃) / 2;
         int ☃xxxx = (128 - ☃x) / 2;

         for (int ☃xxxxx = 0; ☃xxxxx < ☃x; ☃xxxxx++) {
            int ☃xxxxxx = ☃xxxxx + ☃xxxx;
            if (☃xxxxxx >= 0 || ☃xxxxxx < 128) {
               for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = ☃xxxxxxx + ☃xxx;
                  if (☃xxxxxxxx >= 0 || ☃xxxxxxxx < 128) {
                     this.f[☃xxxxxxxx + ☃xxxxxx * 128] = ☃xx[☃xxxxxxx + ☃xxxxx * ☃];
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("dimension", this.d);
      ☃.a("xCenter", this.b);
      ☃.a("zCenter", this.c);
      ☃.a("scale", this.e);
      ☃.a("width", (short)128);
      ☃.a("height", (short)128);
      ☃.a("colors", this.f);
   }

   public void a(wn var1, zx var2) {
      if (!this.i.containsKey(☃)) {
         atg.a ☃ = new atg.a(☃);
         this.i.put(☃, ☃);
         this.g.add(☃);
      }

      if (!☃.bi.c(☃)) {
         this.h.remove(☃.e_());
      }

      for (int ☃ = 0; ☃ < this.g.size(); ☃++) {
         atg.a ☃x = this.g.get(☃);
         if (!☃x.a.I && (☃x.a.bi.c(☃) || ☃.y())) {
            if (!☃.y() && ☃x.a.am == this.d) {
               this.a(0, ☃x.a.o, ☃x.a.e_(), ☃x.a.s, ☃x.a.u, ☃x.a.y);
            }
         } else {
            this.i.remove(☃x.a);
            this.g.remove(☃x);
         }
      }

      if (☃.y()) {
         uo ☃x = ☃.z();
         cj ☃xx = ☃x.n();
         this.a(1, ☃.o, "frame-" + ☃x.F(), ☃xx.n(), ☃xx.p(), ☃x.b.b() * 90);
      }

      if (☃.n() && ☃.o().b("Decorations", 9)) {
         du ☃x = ☃.o().c("Decorations", 10);

         for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
            dn ☃xxx = ☃x.b(☃xx);
            if (!this.h.containsKey(☃xxx.j("id"))) {
               this.a(☃xxx.d("type"), ☃.o, ☃xxx.j("id"), ☃xxx.i("x"), ☃xxx.i("z"), ☃xxx.i("rot"));
            }
         }
      }
   }

   private void a(int var1, adm var2, String var3, double var4, double var6, double var8) {
      int ☃ = 1 << this.e;
      float ☃x = (float)(☃ - this.b) / ☃;
      float ☃xx = (float)(☃ - this.c) / ☃;
      byte ☃xxx = (byte)(☃x * 2.0F + 0.5);
      byte ☃xxxx = (byte)(☃xx * 2.0F + 0.5);
      int ☃xxxxx = 63;
      byte ☃xxxxxx;
      if (☃x >= -☃xxxxx && ☃xx >= -☃xxxxx && ☃x <= ☃xxxxx && ☃xx <= ☃xxxxx) {
         ☃ += ☃ < 0.0 ? -8.0 : 8.0;
         ☃xxxxxx = (byte)(☃ * 16.0 / 360.0);
         if (this.d < 0) {
            int ☃xxxxxxx = (int)(☃.P().g() / 10L);
            ☃xxxxxx = (byte)(☃xxxxxxx * ☃xxxxxxx * 34187121 + ☃xxxxxxx * 121 >> 15 & 15);
         }
      } else {
         if (!(Math.abs(☃x) < 320.0F) || !(Math.abs(☃xx) < 320.0F)) {
            this.h.remove(☃);
            return;
         }

         ☃ = 6;
         ☃xxxxxx = 0;
         if (☃x <= -☃xxxxx) {
            ☃xxx = (byte)(☃xxxxx * 2 + 2.5);
         }

         if (☃xx <= -☃xxxxx) {
            ☃xxxx = (byte)(☃xxxxx * 2 + 2.5);
         }

         if (☃x >= ☃xxxxx) {
            ☃xxx = (byte)(☃xxxxx * 2 + 1);
         }

         if (☃xx >= ☃xxxxx) {
            ☃xxxx = (byte)(☃xxxxx * 2 + 1);
         }
      }

      this.h.put(☃, new atf((byte)☃, ☃xxx, ☃xxxx, ☃xxxxxx));
   }

   public ff a(zx var1, adm var2, wn var3) {
      atg.a ☃ = this.i.get(☃);
      return ☃ == null ? null : ☃.a(☃);
   }

   public void a(int var1, int var2) {
      super.c();

      for (atg.a ☃ : this.g) {
         ☃.a(☃, ☃);
      }
   }

   public atg.a a(wn var1) {
      atg.a ☃ = this.i.get(☃);
      if (☃ == null) {
         ☃ = new atg.a(☃);
         this.i.put(☃, ☃);
         this.g.add(☃);
      }

      return ☃;
   }

   public class a {
      public final wn a;
      private boolean d = true;
      private int e = 0;
      private int f = 0;
      private int g = 127;
      private int h = 127;
      private int i;
      public int b;

      public a(wn var2) {
         this.a = ☃;
      }

      public ff a(zx var1) {
         if (this.d) {
            this.d = false;
            return new gu(☃.i(), atg.this.e, atg.this.h.values(), atg.this.f, this.e, this.f, this.g + 1 - this.e, this.h + 1 - this.f);
         } else {
            return this.i++ % 5 == 0 ? new gu(☃.i(), atg.this.e, atg.this.h.values(), atg.this.f, 0, 0, 0, 0) : null;
         }
      }

      public void a(int var1, int var2) {
         if (this.d) {
            this.e = Math.min(this.e, ☃);
            this.f = Math.min(this.f, ☃);
            this.g = Math.max(this.g, ☃);
            this.h = Math.max(this.h, ☃);
         } else {
            this.d = true;
            this.e = ☃;
            this.f = ☃;
            this.g = ☃;
            this.h = ☃;
         }
      }
   }
}
