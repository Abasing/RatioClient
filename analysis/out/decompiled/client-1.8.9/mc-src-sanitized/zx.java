import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Random;
import java.util.Map.Entry;

public final class zx {
   public static final DecimalFormat a = new DecimalFormat("#.###");
   public int b;
   public int c;
   private zw d;
   private dn e;
   private int f;
   private uo g;
   private afh h = null;
   private boolean i = false;
   private afh j = null;
   private boolean k = false;

   public zx(afh var1) {
      this(snowman, 1);
   }

   public zx(afh var1, int var2) {
      this(snowman, snowman, 0);
   }

   public zx(afh var1, int var2, int var3) {
      this(zw.a(snowman), snowman, snowman);
   }

   public zx(zw var1) {
      this(snowman, 1);
   }

   public zx(zw var1, int var2) {
      this(snowman, snowman, 0);
   }

   public zx(zw var1, int var2, int var3) {
      this.d = snowman;
      this.b = snowman;
      this.f = snowman;
      if (this.f < 0) {
         this.f = 0;
      }
   }

   public static zx a(dn var0) {
      zx snowman = new zx();
      snowman.c(snowman);
      return snowman.b() != null ? snowman : null;
   }

   private zx() {
   }

   public zx a(int var1) {
      zx snowman = new zx(this.d, snowman, this.f);
      if (this.e != null) {
         snowman.e = (dn)this.e.b();
      }

      this.b -= snowman;
      return snowman;
   }

   public zw b() {
      return this.d;
   }

   public boolean a(wn var1, adm var2, cj var3, cq var4, float var5, float var6, float var7) {
      boolean snowman = this.b().a(this, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman) {
         snowman.b(na.ad[zw.b(this.d)]);
      }

      return snowman;
   }

   public float a(afh var1) {
      return this.b().a(this, snowman);
   }

   public zx a(adm var1, wn var2) {
      return this.b().a(this, snowman, snowman);
   }

   public zx b(adm var1, wn var2) {
      return this.b().b(this, snowman, snowman);
   }

   public dn b(dn var1) {
      jy snowman = zw.e.c(this.d);
      snowman.a("id", snowman == null ? "minecraft:air" : snowman.toString());
      snowman.a("Count", (byte)this.b);
      snowman.a("Damage", (short)this.f);
      if (this.e != null) {
         snowman.a("tag", this.e);
      }

      return snowman;
   }

   public void c(dn var1) {
      if (snowman.b("id", 8)) {
         this.d = zw.d(snowman.j("id"));
      } else {
         this.d = zw.b(snowman.e("id"));
      }

      this.b = snowman.d("Count");
      this.f = snowman.e("Damage");
      if (this.f < 0) {
         this.f = 0;
      }

      if (snowman.b("tag", 10)) {
         this.e = snowman.m("tag");
         if (this.d != null) {
            this.d.a(this.e);
         }
      }
   }

   public int c() {
      return this.b().j();
   }

   public boolean d() {
      return this.c() > 1 && (!this.e() || !this.g());
   }

   public boolean e() {
      if (this.d == null) {
         return false;
      } else {
         return this.d.l() <= 0 ? false : !this.n() || !this.o().n("Unbreakable");
      }
   }

   public boolean f() {
      return this.d.k();
   }

   public boolean g() {
      return this.e() && this.f > 0;
   }

   public int h() {
      return this.f;
   }

   public int i() {
      return this.f;
   }

   public void b(int var1) {
      this.f = snowman;
      if (this.f < 0) {
         this.f = 0;
      }
   }

   public int j() {
      return this.d.l();
   }

   public boolean a(int var1, Random var2) {
      if (!this.e()) {
         return false;
      } else {
         if (snowman > 0) {
            int snowman = ack.a(aci.t.B, this);
            int snowmanx = 0;

            for (int snowmanxx = 0; snowman > 0 && snowmanxx < snowman; snowmanxx++) {
               if (acg.a(this, snowman, snowman)) {
                  snowmanx++;
               }
            }

            snowman -= snowmanx;
            if (snowman <= 0) {
               return false;
            }
         }

         this.f += snowman;
         return this.f > this.j();
      }
   }

   public void a(int var1, pr var2) {
      if (!(snowman instanceof wn) || !((wn)snowman).bA.d) {
         if (this.e()) {
            if (this.a(snowman, snowman.bc())) {
               snowman.b(this);
               this.b--;
               if (snowman instanceof wn) {
                  wn snowman = (wn)snowman;
                  snowman.b(na.ae[zw.b(this.d)]);
                  if (this.b == 0 && this.b() instanceof yt) {
                     snowman.ca();
                  }
               }

               if (this.b < 0) {
                  this.b = 0;
               }

               this.f = 0;
            }
         }
      }
   }

   public void a(pr var1, wn var2) {
      boolean snowman = this.d.a(this, snowman, snowman);
      if (snowman) {
         snowman.b(na.ad[zw.b(this.d)]);
      }
   }

   public void a(adm var1, afh var2, cj var3, wn var4) {
      boolean snowman = this.d.a(this, snowman, snowman, snowman, snowman);
      if (snowman) {
         snowman.b(na.ad[zw.b(this.d)]);
      }
   }

   public boolean b(afh var1) {
      return this.d.b(snowman);
   }

   public boolean a(wn var1, pr var2) {
      return this.d.a(this, snowman, snowman);
   }

   public zx k() {
      zx snowman = new zx(this.d, this.b, this.f);
      if (this.e != null) {
         snowman.e = (dn)this.e.b();
      }

      return snowman;
   }

   public static boolean a(zx var0, zx var1) {
      if (snowman == null && snowman == null) {
         return true;
      } else if (snowman == null || snowman == null) {
         return false;
      } else {
         return snowman.e == null && snowman.e != null ? false : snowman.e == null || snowman.e.equals(snowman.e);
      }
   }

   public static boolean b(zx var0, zx var1) {
      if (snowman == null && snowman == null) {
         return true;
      } else {
         return snowman != null && snowman != null ? snowman.d(snowman) : false;
      }
   }

   private boolean d(zx var1) {
      if (this.b != snowman.b) {
         return false;
      } else if (this.d != snowman.d) {
         return false;
      } else if (this.f != snowman.f) {
         return false;
      } else {
         return this.e == null && snowman.e != null ? false : this.e == null || this.e.equals(snowman.e);
      }
   }

   public static boolean c(zx var0, zx var1) {
      if (snowman == null && snowman == null) {
         return true;
      } else {
         return snowman != null && snowman != null ? snowman.a(snowman) : false;
      }
   }

   public boolean a(zx var1) {
      return snowman != null && this.d == snowman.d && this.f == snowman.f;
   }

   public String a() {
      return this.d.e_(this);
   }

   public static zx b(zx var0) {
      return snowman == null ? null : snowman.k();
   }

   @Override
   public String toString() {
      return this.b + "x" + this.d.a() + "@" + this.f;
   }

   public void a(adm var1, pk var2, int var3, boolean var4) {
      if (this.c > 0) {
         this.c--;
      }

      this.d.a(this, snowman, snowman, snowman, snowman);
   }

   public void a(adm var1, wn var2, int var3) {
      snowman.a(na.ac[zw.b(this.d)], snowman);
      this.d.d(this, snowman, snowman);
   }

   public boolean c(zx var1) {
      return this.d(snowman);
   }

   public int l() {
      return this.b().d(this);
   }

   public aba m() {
      return this.b().e(this);
   }

   public void b(adm var1, wn var2, int var3) {
      this.b().a(this, snowman, snowman, snowman);
   }

   public boolean n() {
      return this.e != null;
   }

   public dn o() {
      return this.e;
   }

   public dn a(String var1, boolean var2) {
      if (this.e != null && this.e.b(snowman, 10)) {
         return this.e.m(snowman);
      } else if (snowman) {
         dn snowman = new dn();
         this.a(snowman, snowman);
         return snowman;
      } else {
         return null;
      }
   }

   public du p() {
      return this.e == null ? null : this.e.c("ench", 10);
   }

   public void d(dn var1) {
      this.e = snowman;
   }

   public String q() {
      String snowman = this.b().a(this);
      if (this.e != null && this.e.b("display", 10)) {
         dn snowmanx = this.e.m("display");
         if (snowmanx.b("Name", 8)) {
            snowman = snowmanx.j("Name");
         }
      }

      return snowman;
   }

   public zx c(String var1) {
      if (this.e == null) {
         this.e = new dn();
      }

      if (!this.e.b("display", 10)) {
         this.e.a("display", new dn());
      }

      this.e.m("display").a("Name", snowman);
      return this;
   }

   public void r() {
      if (this.e != null) {
         if (this.e.b("display", 10)) {
            dn snowman = this.e.m("display");
            snowman.o("Name");
            if (snowman.c_()) {
               this.e.o("display");
               if (this.e.c_()) {
                  this.d(null);
               }
            }
         }
      }
   }

   public boolean s() {
      if (this.e == null) {
         return false;
      } else {
         return !this.e.b("display", 10) ? false : this.e.m("display").b("Name", 8);
      }
   }

   public List<String> a(wn var1, boolean var2) {
      List<String> snowman = Lists.newArrayList();
      String snowmanx = this.q();
      if (this.s()) {
         snowmanx = a.u + snowmanx;
      }

      snowmanx = snowmanx + a.v;
      if (snowman) {
         String snowmanxx = "";
         if (snowmanx.length() > 0) {
            snowmanx = snowmanx + " (";
            snowmanxx = ")";
         }

         int snowmanxxx = zw.b(this.d);
         if (this.f()) {
            snowmanx = snowmanx + String.format("#%04d/%d%s", snowmanxxx, this.f, snowmanxx);
         } else {
            snowmanx = snowmanx + String.format("#%04d%s", snowmanxxx, snowmanxx);
         }
      } else if (!this.s() && this.d == zy.bd) {
         snowmanx = snowmanx + " #" + this.f;
      }

      snowman.add(snowmanx);
      int snowmanxxx = 0;
      if (this.n() && this.e.b("HideFlags", 99)) {
         snowmanxxx = this.e.f("HideFlags");
      }

      if ((snowmanxxx & 32) == 0) {
         this.d.a(this, snowman, snowman, snowman);
      }

      if (this.n()) {
         if ((snowmanxxx & 1) == 0) {
            du snowmanxxxx = this.p();
            if (snowmanxxxx != null) {
               for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.c(); snowmanxxxxx++) {
                  int snowmanxxxxxx = snowmanxxxx.b(snowmanxxxxx).e("id");
                  int snowmanxxxxxxx = snowmanxxxx.b(snowmanxxxxx).e("lvl");
                  if (aci.c(snowmanxxxxxx) != null) {
                     snowman.add(aci.c(snowmanxxxxxx).d(snowmanxxxxxxx));
                  }
               }
            }
         }

         if (this.e.b("display", 10)) {
            dn snowmanxxxx = this.e.m("display");
            if (snowmanxxxx.b("color", 3)) {
               if (snowman) {
                  snowman.add("Color: #" + Integer.toHexString(snowmanxxxx.f("color")).toUpperCase());
               } else {
                  snowman.add(a.u + di.a("item.dyed"));
               }
            }

            if (snowmanxxxx.b("Lore") == 9) {
               du snowmanxxxxxx = snowmanxxxx.c("Lore", 8);
               if (snowmanxxxxxx.c() > 0) {
                  for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxxxx.c(); snowmanxxxxxxx++) {
                     snowman.add(a.f + "" + a.u + snowmanxxxxxx.f(snowmanxxxxxxx));
                  }
               }
            }
         }
      }

      Multimap<String, qd> snowmanxxxxxx = this.B();
      if (!snowmanxxxxxx.isEmpty() && (snowmanxxx & 2) == 0) {
         snowman.add("");

         for (Entry<String, qd> snowmanxxxxxxx : snowmanxxxxxx.entries()) {
            qd snowmanxxxxxxxx = snowmanxxxxxxx.getValue();
            double snowmanxxxxxxxxx = snowmanxxxxxxxx.d();
            if (snowmanxxxxxxxx.a() == zw.f) {
               snowmanxxxxxxxxx += ack.a(this, pw.a);
            }

            double snowmanxxxxxxxxxx;
            if (snowmanxxxxxxxx.c() != 1 && snowmanxxxxxxxx.c() != 2) {
               snowmanxxxxxxxxxx = snowmanxxxxxxxxx;
            } else {
               snowmanxxxxxxxxxx = snowmanxxxxxxxxx * 100.0;
            }

            if (snowmanxxxxxxxxx > 0.0) {
               snowman.add(a.j + di.a("attribute.modifier.plus." + snowmanxxxxxxxx.c(), a.format(snowmanxxxxxxxxxx), di.a("attribute.name." + snowmanxxxxxxx.getKey())));
            } else if (snowmanxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxx *= -1.0;
               snowman.add(a.m + di.a("attribute.modifier.take." + snowmanxxxxxxxx.c(), a.format(snowmanxxxxxxxxxx), di.a("attribute.name." + snowmanxxxxxxx.getKey())));
            }
         }
      }

      if (this.n() && this.o().n("Unbreakable") && (snowmanxxx & 4) == 0) {
         snowman.add(a.j + di.a("item.unbreakable"));
      }

      if (this.n() && this.e.b("CanDestroy", 9) && (snowmanxxx & 8) == 0) {
         du snowmanxxxxxxx = this.e.c("CanDestroy", 8);
         if (snowmanxxxxxxx.c() > 0) {
            snowman.add("");
            snowman.add(a.h + di.a("item.canBreak"));

            for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowmanxxxxxxx.c(); snowmanxxxxxxxxxxx++) {
               afh snowmanxxxxxxxxxxxx = afh.b(snowmanxxxxxxx.f(snowmanxxxxxxxxxxx));
               if (snowmanxxxxxxxxxxxx != null) {
                  snowman.add(a.i + snowmanxxxxxxxxxxxx.f());
               } else {
                  snowman.add(a.i + "missingno");
               }
            }
         }
      }

      if (this.n() && this.e.b("CanPlaceOn", 9) && (snowmanxxx & 16) == 0) {
         du snowmanxxxxxxx = this.e.c("CanPlaceOn", 8);
         if (snowmanxxxxxxx.c() > 0) {
            snowman.add("");
            snowman.add(a.h + di.a("item.canPlace"));

            for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxx.c(); snowmanxxxxxxxxxxxx++) {
               afh snowmanxxxxxxxxxxxxx = afh.b(snowmanxxxxxxx.f(snowmanxxxxxxxxxxxx));
               if (snowmanxxxxxxxxxxxxx != null) {
                  snowman.add(a.i + snowmanxxxxxxxxxxxxx.f());
               } else {
                  snowman.add(a.i + "missingno");
               }
            }
         }
      }

      if (snowman) {
         if (this.g()) {
            snowman.add("Durability: " + (this.j() - this.h()) + " / " + this.j());
         }

         snowman.add(a.i + zw.e.c(this.d).toString());
         if (this.n()) {
            snowman.add(a.i + "NBT: " + this.o().c().size() + " tag(s)");
         }
      }

      return snowman;
   }

   public boolean t() {
      return this.b().f(this);
   }

   public aaj u() {
      return this.b().g(this);
   }

   public boolean v() {
      return !this.b().f_(this) ? false : !this.w();
   }

   public void a(aci var1, int var2) {
      if (this.e == null) {
         this.d(new dn());
      }

      if (!this.e.b("ench", 9)) {
         this.e.a("ench", new du());
      }

      du snowman = this.e.c("ench", 10);
      dn snowmanx = new dn();
      snowmanx.a("id", (short)snowman.B);
      snowmanx.a("lvl", (short)((byte)snowman));
      snowman.a(snowmanx);
   }

   public boolean w() {
      return this.e != null && this.e.b("ench", 9);
   }

   public void a(String var1, eb var2) {
      if (this.e == null) {
         this.d(new dn());
      }

      this.e.a(snowman, snowman);
   }

   public boolean x() {
      return this.b().s();
   }

   public boolean y() {
      return this.g != null;
   }

   public void a(uo var1) {
      this.g = snowman;
   }

   public uo z() {
      return this.g;
   }

   public int A() {
      return this.n() && this.e.b("RepairCost", 3) ? this.e.f("RepairCost") : 0;
   }

   public void c(int var1) {
      if (!this.n()) {
         this.e = new dn();
      }

      this.e.a("RepairCost", snowman);
   }

   public Multimap<String, qd> B() {
      Multimap<String, qd> snowman;
      if (this.n() && this.e.b("AttributeModifiers", 9)) {
         snowman = HashMultimap.create();
         du snowmanx = this.e.c("AttributeModifiers", 10);

         for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
            dn snowmanxxx = snowmanx.b(snowmanxx);
            qd snowmanxxxx = vy.a(snowmanxxx);
            if (snowmanxxxx != null && snowmanxxxx.a().getLeastSignificantBits() != 0L && snowmanxxxx.a().getMostSignificantBits() != 0L) {
               snowman.put(snowmanxxx.j("AttributeName"), snowmanxxxx);
            }
         }
      } else {
         snowman = this.b().i();
      }

      return snowman;
   }

   public void a(zw var1) {
      this.d = snowman;
   }

   public eu C() {
      fa snowman = new fa(this.q());
      if (this.s()) {
         snowman.b().b(true);
      }

      eu snowmanx = new fa("[").a(snowman).a("]");
      if (this.d != null) {
         dn snowmanxx = new dn();
         this.b(snowmanxx);
         snowmanx.b().a(new ew(ew.a.c, new fa(snowmanxx.toString())));
         snowmanx.b().a(this.u().e);
      }

      return snowmanx;
   }

   public boolean c(afh var1) {
      if (snowman == this.h) {
         return this.i;
      } else {
         this.h = snowman;
         if (this.n() && this.e.b("CanDestroy", 9)) {
            du snowman = this.e.c("CanDestroy", 8);

            for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
               afh snowmanxx = afh.b(snowman.f(snowmanx));
               if (snowmanxx == snowman) {
                  this.i = true;
                  return true;
               }
            }
         }

         this.i = false;
         return false;
      }
   }

   public boolean d(afh var1) {
      if (snowman == this.j) {
         return this.k;
      } else {
         this.j = snowman;
         if (this.n() && this.e.b("CanPlaceOn", 9)) {
            du snowman = this.e.c("CanPlaceOn", 8);

            for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
               afh snowmanxx = afh.b(snowman.f(snowmanx));
               if (snowmanxx == snowman) {
                  this.k = true;
                  return true;
               }
            }
         }

         this.k = false;
         return false;
      }
   }
}
