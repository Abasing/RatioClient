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
      super(snowman);
   }

   public void a(double var1, double var3, int var5) {
      int snowman = 128 * (1 << snowman);
      int snowmanx = ns.c((snowman + 64.0) / snowman);
      int snowmanxx = ns.c((snowman + 64.0) / snowman);
      this.b = snowmanx * snowman + snowman / 2 - 64;
      this.c = snowmanxx * snowman + snowman / 2 - 64;
   }

   @Override
   public void a(dn var1) {
      this.d = snowman.d("dimension");
      this.b = snowman.f("xCenter");
      this.c = snowman.f("zCenter");
      this.e = snowman.d("scale");
      this.e = (byte)ns.a(this.e, 0, 4);
      int snowman = snowman.e("width");
      int snowmanx = snowman.e("height");
      if (snowman == 128 && snowmanx == 128) {
         this.f = snowman.k("colors");
      } else {
         byte[] snowmanxx = snowman.k("colors");
         this.f = new byte[16384];
         int snowmanxxx = (128 - snowman) / 2;
         int snowmanxxxx = (128 - snowmanx) / 2;

         for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanx; snowmanxxxxx++) {
            int snowmanxxxxxx = snowmanxxxxx + snowmanxxxx;
            if (snowmanxxxxxx >= 0 || snowmanxxxxxx < 128) {
               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = snowmanxxxxxxx + snowmanxxx;
                  if (snowmanxxxxxxxx >= 0 || snowmanxxxxxxxx < 128) {
                     this.f[snowmanxxxxxxxx + snowmanxxxxxx * 128] = snowmanxx[snowmanxxxxxxx + snowmanxxxxx * snowman];
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("dimension", this.d);
      snowman.a("xCenter", this.b);
      snowman.a("zCenter", this.c);
      snowman.a("scale", this.e);
      snowman.a("width", (short)128);
      snowman.a("height", (short)128);
      snowman.a("colors", this.f);
   }

   public void a(wn var1, zx var2) {
      if (!this.i.containsKey(snowman)) {
         atg.a snowman = new atg.a(snowman);
         this.i.put(snowman, snowman);
         this.g.add(snowman);
      }

      if (!snowman.bi.c(snowman)) {
         this.h.remove(snowman.e_());
      }

      for (int snowman = 0; snowman < this.g.size(); snowman++) {
         atg.a snowmanx = this.g.get(snowman);
         if (!snowmanx.a.I && (snowmanx.a.bi.c(snowman) || snowman.y())) {
            if (!snowman.y() && snowmanx.a.am == this.d) {
               this.a(0, snowmanx.a.o, snowmanx.a.e_(), snowmanx.a.s, snowmanx.a.u, snowmanx.a.y);
            }
         } else {
            this.i.remove(snowmanx.a);
            this.g.remove(snowmanx);
         }
      }

      if (snowman.y()) {
         uo snowmanx = snowman.z();
         cj snowmanxx = snowmanx.n();
         this.a(1, snowman.o, "frame-" + snowmanx.F(), snowmanxx.n(), snowmanxx.p(), snowmanx.b.b() * 90);
      }

      if (snowman.n() && snowman.o().b("Decorations", 9)) {
         du snowmanx = snowman.o().c("Decorations", 10);

         for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
            dn snowmanxxx = snowmanx.b(snowmanxx);
            if (!this.h.containsKey(snowmanxxx.j("id"))) {
               this.a(snowmanxxx.d("type"), snowman.o, snowmanxxx.j("id"), snowmanxxx.i("x"), snowmanxxx.i("z"), snowmanxxx.i("rot"));
            }
         }
      }
   }

   private void a(int var1, adm var2, String var3, double var4, double var6, double var8) {
      int snowman = 1 << this.e;
      float snowmanx = (float)(snowman - this.b) / snowman;
      float snowmanxx = (float)(snowman - this.c) / snowman;
      byte snowmanxxx = (byte)(snowmanx * 2.0F + 0.5);
      byte snowmanxxxx = (byte)(snowmanxx * 2.0F + 0.5);
      int snowmanxxxxx = 63;
      byte snowmanxxxxxx;
      if (snowmanx >= -snowmanxxxxx && snowmanxx >= -snowmanxxxxx && snowmanx <= snowmanxxxxx && snowmanxx <= snowmanxxxxx) {
         snowman += snowman < 0.0 ? -8.0 : 8.0;
         snowmanxxxxxx = (byte)(snowman * 16.0 / 360.0);
         if (this.d < 0) {
            int snowmanxxxxxxx = (int)(snowman.P().g() / 10L);
            snowmanxxxxxx = (byte)(snowmanxxxxxxx * snowmanxxxxxxx * 34187121 + snowmanxxxxxxx * 121 >> 15 & 15);
         }
      } else {
         if (!(Math.abs(snowmanx) < 320.0F) || !(Math.abs(snowmanxx) < 320.0F)) {
            this.h.remove(snowman);
            return;
         }

         snowman = 6;
         snowmanxxxxxx = 0;
         if (snowmanx <= -snowmanxxxxx) {
            snowmanxxx = (byte)(snowmanxxxxx * 2 + 2.5);
         }

         if (snowmanxx <= -snowmanxxxxx) {
            snowmanxxxx = (byte)(snowmanxxxxx * 2 + 2.5);
         }

         if (snowmanx >= snowmanxxxxx) {
            snowmanxxx = (byte)(snowmanxxxxx * 2 + 1);
         }

         if (snowmanxx >= snowmanxxxxx) {
            snowmanxxxx = (byte)(snowmanxxxxx * 2 + 1);
         }
      }

      this.h.put(snowman, new atf((byte)snowman, snowmanxxx, snowmanxxxx, snowmanxxxxxx));
   }

   public ff a(zx var1, adm var2, wn var3) {
      atg.a snowman = this.i.get(snowman);
      return snowman == null ? null : snowman.a(snowman);
   }

   public void a(int var1, int var2) {
      super.c();

      for (atg.a snowman : this.g) {
         snowman.a(snowman, snowman);
      }
   }

   public atg.a a(wn var1) {
      atg.a snowman = this.i.get(snowman);
      if (snowman == null) {
         snowman = new atg.a(snowman);
         this.i.put(snowman, snowman);
         this.g.add(snowman);
      }

      return snowman;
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
         this.a = snowman;
      }

      public ff a(zx var1) {
         if (this.d) {
            this.d = false;
            return new gu(snowman.i(), atg.this.e, atg.this.h.values(), atg.this.f, this.e, this.f, this.g + 1 - this.e, this.h + 1 - this.f);
         } else {
            return this.i++ % 5 == 0 ? new gu(snowman.i(), atg.this.e, atg.this.h.values(), atg.this.f, 0, 0, 0, 0) : null;
         }
      }

      public void a(int var1, int var2) {
         if (this.d) {
            this.e = Math.min(this.e, snowman);
            this.f = Math.min(this.f, snowman);
            this.g = Math.max(this.g, snowman);
            this.h = Math.max(this.h, snowman);
         } else {
            this.d = true;
            this.e = snowman;
            this.f = snowman;
            this.g = snowman;
            this.h = snowman;
         }
      }
   }
}
