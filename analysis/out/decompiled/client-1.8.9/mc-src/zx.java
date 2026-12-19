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
      this(☃, 1);
   }

   public zx(afh var1, int var2) {
      this(☃, ☃, 0);
   }

   public zx(afh var1, int var2, int var3) {
      this(zw.a(☃), ☃, ☃);
   }

   public zx(zw var1) {
      this(☃, 1);
   }

   public zx(zw var1, int var2) {
      this(☃, ☃, 0);
   }

   public zx(zw var1, int var2, int var3) {
      this.d = ☃;
      this.b = ☃;
      this.f = ☃;
      if (this.f < 0) {
         this.f = 0;
      }
   }

   public static zx a(dn var0) {
      zx ☃ = new zx();
      ☃.c(☃);
      return ☃.b() != null ? ☃ : null;
   }

   private zx() {
   }

   public zx a(int var1) {
      zx ☃ = new zx(this.d, ☃, this.f);
      if (this.e != null) {
         ☃.e = (dn)this.e.b();
      }

      this.b -= ☃;
      return ☃;
   }

   public zw b() {
      return this.d;
   }

   public boolean a(wn var1, adm var2, cj var3, cq var4, float var5, float var6, float var7) {
      boolean ☃ = this.b().a(this, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      if (☃) {
         ☃.b(na.ad[zw.b(this.d)]);
      }

      return ☃;
   }

   public float a(afh var1) {
      return this.b().a(this, ☃);
   }

   public zx a(adm var1, wn var2) {
      return this.b().a(this, ☃, ☃);
   }

   public zx b(adm var1, wn var2) {
      return this.b().b(this, ☃, ☃);
   }

   public dn b(dn var1) {
      jy ☃ = zw.e.c(this.d);
      ☃.a("id", ☃ == null ? "minecraft:air" : ☃.toString());
      ☃.a("Count", (byte)this.b);
      ☃.a("Damage", (short)this.f);
      if (this.e != null) {
         ☃.a("tag", this.e);
      }

      return ☃;
   }

   public void c(dn var1) {
      if (☃.b("id", 8)) {
         this.d = zw.d(☃.j("id"));
      } else {
         this.d = zw.b(☃.e("id"));
      }

      this.b = ☃.d("Count");
      this.f = ☃.e("Damage");
      if (this.f < 0) {
         this.f = 0;
      }

      if (☃.b("tag", 10)) {
         this.e = ☃.m("tag");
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
      this.f = ☃;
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
         if (☃ > 0) {
            int ☃ = ack.a(aci.t.B, this);
            int ☃x = 0;

            for (int ☃xx = 0; ☃ > 0 && ☃xx < ☃; ☃xx++) {
               if (acg.a(this, ☃, ☃)) {
                  ☃x++;
               }
            }

            ☃ -= ☃x;
            if (☃ <= 0) {
               return false;
            }
         }

         this.f += ☃;
         return this.f > this.j();
      }
   }

   public void a(int var1, pr var2) {
      if (!(☃ instanceof wn) || !((wn)☃).bA.d) {
         if (this.e()) {
            if (this.a(☃, ☃.bc())) {
               ☃.b(this);
               this.b--;
               if (☃ instanceof wn) {
                  wn ☃ = (wn)☃;
                  ☃.b(na.ae[zw.b(this.d)]);
                  if (this.b == 0 && this.b() instanceof yt) {
                     ☃.ca();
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
      boolean ☃ = this.d.a(this, ☃, ☃);
      if (☃) {
         ☃.b(na.ad[zw.b(this.d)]);
      }
   }

   public void a(adm var1, afh var2, cj var3, wn var4) {
      boolean ☃ = this.d.a(this, ☃, ☃, ☃, ☃);
      if (☃) {
         ☃.b(na.ad[zw.b(this.d)]);
      }
   }

   public boolean b(afh var1) {
      return this.d.b(☃);
   }

   public boolean a(wn var1, pr var2) {
      return this.d.a(this, ☃, ☃);
   }

   public zx k() {
      zx ☃ = new zx(this.d, this.b, this.f);
      if (this.e != null) {
         ☃.e = (dn)this.e.b();
      }

      return ☃;
   }

   public static boolean a(zx var0, zx var1) {
      if (☃ == null && ☃ == null) {
         return true;
      } else if (☃ == null || ☃ == null) {
         return false;
      } else {
         return ☃.e == null && ☃.e != null ? false : ☃.e == null || ☃.e.equals(☃.e);
      }
   }

   public static boolean b(zx var0, zx var1) {
      if (☃ == null && ☃ == null) {
         return true;
      } else {
         return ☃ != null && ☃ != null ? ☃.d(☃) : false;
      }
   }

   private boolean d(zx var1) {
      if (this.b != ☃.b) {
         return false;
      } else if (this.d != ☃.d) {
         return false;
      } else if (this.f != ☃.f) {
         return false;
      } else {
         return this.e == null && ☃.e != null ? false : this.e == null || this.e.equals(☃.e);
      }
   }

   public static boolean c(zx var0, zx var1) {
      if (☃ == null && ☃ == null) {
         return true;
      } else {
         return ☃ != null && ☃ != null ? ☃.a(☃) : false;
      }
   }

   public boolean a(zx var1) {
      return ☃ != null && this.d == ☃.d && this.f == ☃.f;
   }

   public String a() {
      return this.d.e_(this);
   }

   public static zx b(zx var0) {
      return ☃ == null ? null : ☃.k();
   }

   @Override
   public String toString() {
      return this.b + "x" + this.d.a() + "@" + this.f;
   }

   public void a(adm var1, pk var2, int var3, boolean var4) {
      if (this.c > 0) {
         this.c--;
      }

      this.d.a(this, ☃, ☃, ☃, ☃);
   }

   public void a(adm var1, wn var2, int var3) {
      ☃.a(na.ac[zw.b(this.d)], ☃);
      this.d.d(this, ☃, ☃);
   }

   public boolean c(zx var1) {
      return this.d(☃);
   }

   public int l() {
      return this.b().d(this);
   }

   public aba m() {
      return this.b().e(this);
   }

   public void b(adm var1, wn var2, int var3) {
      this.b().a(this, ☃, ☃, ☃);
   }

   public boolean n() {
      return this.e != null;
   }

   public dn o() {
      return this.e;
   }

   public dn a(String var1, boolean var2) {
      if (this.e != null && this.e.b(☃, 10)) {
         return this.e.m(☃);
      } else if (☃) {
         dn ☃ = new dn();
         this.a(☃, ☃);
         return ☃;
      } else {
         return null;
      }
   }

   public du p() {
      return this.e == null ? null : this.e.c("ench", 10);
   }

   public void d(dn var1) {
      this.e = ☃;
   }

   public String q() {
      String ☃ = this.b().a(this);
      if (this.e != null && this.e.b("display", 10)) {
         dn ☃x = this.e.m("display");
         if (☃x.b("Name", 8)) {
            ☃ = ☃x.j("Name");
         }
      }

      return ☃;
   }

   public zx c(String var1) {
      if (this.e == null) {
         this.e = new dn();
      }

      if (!this.e.b("display", 10)) {
         this.e.a("display", new dn());
      }

      this.e.m("display").a("Name", ☃);
      return this;
   }

   public void r() {
      if (this.e != null) {
         if (this.e.b("display", 10)) {
            dn ☃ = this.e.m("display");
            ☃.o("Name");
            if (☃.c_()) {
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
      List<String> ☃ = Lists.newArrayList();
      String ☃x = this.q();
      if (this.s()) {
         ☃x = a.u + ☃x;
      }

      ☃x = ☃x + a.v;
      if (☃) {
         String ☃xx = "";
         if (☃x.length() > 0) {
            ☃x = ☃x + " (";
            ☃xx = ")";
         }

         int ☃xxx = zw.b(this.d);
         if (this.f()) {
            ☃x = ☃x + String.format("#%04d/%d%s", ☃xxx, this.f, ☃xx);
         } else {
            ☃x = ☃x + String.format("#%04d%s", ☃xxx, ☃xx);
         }
      } else if (!this.s() && this.d == zy.bd) {
         ☃x = ☃x + " #" + this.f;
      }

      ☃.add(☃x);
      int ☃xxx = 0;
      if (this.n() && this.e.b("HideFlags", 99)) {
         ☃xxx = this.e.f("HideFlags");
      }

      if ((☃xxx & 32) == 0) {
         this.d.a(this, ☃, ☃, ☃);
      }

      if (this.n()) {
         if ((☃xxx & 1) == 0) {
            du ☃xxxx = this.p();
            if (☃xxxx != null) {
               for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.c(); ☃xxxxx++) {
                  int ☃xxxxxx = ☃xxxx.b(☃xxxxx).e("id");
                  int ☃xxxxxxx = ☃xxxx.b(☃xxxxx).e("lvl");
                  if (aci.c(☃xxxxxx) != null) {
                     ☃.add(aci.c(☃xxxxxx).d(☃xxxxxxx));
                  }
               }
            }
         }

         if (this.e.b("display", 10)) {
            dn ☃xxxx = this.e.m("display");
            if (☃xxxx.b("color", 3)) {
               if (☃) {
                  ☃.add("Color: #" + Integer.toHexString(☃xxxx.f("color")).toUpperCase());
               } else {
                  ☃.add(a.u + di.a("item.dyed"));
               }
            }

            if (☃xxxx.b("Lore") == 9) {
               du ☃xxxxxx = ☃xxxx.c("Lore", 8);
               if (☃xxxxxx.c() > 0) {
                  for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxxxx.c(); ☃xxxxxxx++) {
                     ☃.add(a.f + "" + a.u + ☃xxxxxx.f(☃xxxxxxx));
                  }
               }
            }
         }
      }

      Multimap<String, qd> ☃xxxxxx = this.B();
      if (!☃xxxxxx.isEmpty() && (☃xxx & 2) == 0) {
         ☃.add("");

         for (Entry<String, qd> ☃xxxxxxx : ☃xxxxxx.entries()) {
            qd ☃xxxxxxxx = ☃xxxxxxx.getValue();
            double ☃xxxxxxxxx = ☃xxxxxxxx.d();
            if (☃xxxxxxxx.a() == zw.f) {
               ☃xxxxxxxxx += ack.a(this, pw.a);
            }

            double ☃xxxxxxxxxx;
            if (☃xxxxxxxx.c() != 1 && ☃xxxxxxxx.c() != 2) {
               ☃xxxxxxxxxx = ☃xxxxxxxxx;
            } else {
               ☃xxxxxxxxxx = ☃xxxxxxxxx * 100.0;
            }

            if (☃xxxxxxxxx > 0.0) {
               ☃.add(a.j + di.a("attribute.modifier.plus." + ☃xxxxxxxx.c(), a.format(☃xxxxxxxxxx), di.a("attribute.name." + ☃xxxxxxx.getKey())));
            } else if (☃xxxxxxxxx < 0.0) {
               ☃xxxxxxxxxx *= -1.0;
               ☃.add(a.m + di.a("attribute.modifier.take." + ☃xxxxxxxx.c(), a.format(☃xxxxxxxxxx), di.a("attribute.name." + ☃xxxxxxx.getKey())));
            }
         }
      }

      if (this.n() && this.o().n("Unbreakable") && (☃xxx & 4) == 0) {
         ☃.add(a.j + di.a("item.unbreakable"));
      }

      if (this.n() && this.e.b("CanDestroy", 9) && (☃xxx & 8) == 0) {
         du ☃xxxxxxx = this.e.c("CanDestroy", 8);
         if (☃xxxxxxx.c() > 0) {
            ☃.add("");
            ☃.add(a.h + di.a("item.canBreak"));

            for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃xxxxxxx.c(); ☃xxxxxxxxxxx++) {
               afh ☃xxxxxxxxxxxx = afh.b(☃xxxxxxx.f(☃xxxxxxxxxxx));
               if (☃xxxxxxxxxxxx != null) {
                  ☃.add(a.i + ☃xxxxxxxxxxxx.f());
               } else {
                  ☃.add(a.i + "missingno");
               }
            }
         }
      }

      if (this.n() && this.e.b("CanPlaceOn", 9) && (☃xxx & 16) == 0) {
         du ☃xxxxxxx = this.e.c("CanPlaceOn", 8);
         if (☃xxxxxxx.c() > 0) {
            ☃.add("");
            ☃.add(a.h + di.a("item.canPlace"));

            for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxx.c(); ☃xxxxxxxxxxxx++) {
               afh ☃xxxxxxxxxxxxx = afh.b(☃xxxxxxx.f(☃xxxxxxxxxxxx));
               if (☃xxxxxxxxxxxxx != null) {
                  ☃.add(a.i + ☃xxxxxxxxxxxxx.f());
               } else {
                  ☃.add(a.i + "missingno");
               }
            }
         }
      }

      if (☃) {
         if (this.g()) {
            ☃.add("Durability: " + (this.j() - this.h()) + " / " + this.j());
         }

         ☃.add(a.i + zw.e.c(this.d).toString());
         if (this.n()) {
            ☃.add(a.i + "NBT: " + this.o().c().size() + " tag(s)");
         }
      }

      return ☃;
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

      du ☃ = this.e.c("ench", 10);
      dn ☃x = new dn();
      ☃x.a("id", (short)☃.B);
      ☃x.a("lvl", (short)((byte)☃));
      ☃.a(☃x);
   }

   public boolean w() {
      return this.e != null && this.e.b("ench", 9);
   }

   public void a(String var1, eb var2) {
      if (this.e == null) {
         this.d(new dn());
      }

      this.e.a(☃, ☃);
   }

   public boolean x() {
      return this.b().s();
   }

   public boolean y() {
      return this.g != null;
   }

   public void a(uo var1) {
      this.g = ☃;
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

      this.e.a("RepairCost", ☃);
   }

   public Multimap<String, qd> B() {
      Multimap<String, qd> ☃;
      if (this.n() && this.e.b("AttributeModifiers", 9)) {
         ☃ = HashMultimap.create();
         du ☃x = this.e.c("AttributeModifiers", 10);

         for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
            dn ☃xxx = ☃x.b(☃xx);
            qd ☃xxxx = vy.a(☃xxx);
            if (☃xxxx != null && ☃xxxx.a().getLeastSignificantBits() != 0L && ☃xxxx.a().getMostSignificantBits() != 0L) {
               ☃.put(☃xxx.j("AttributeName"), ☃xxxx);
            }
         }
      } else {
         ☃ = this.b().i();
      }

      return ☃;
   }

   public void a(zw var1) {
      this.d = ☃;
   }

   public eu C() {
      fa ☃ = new fa(this.q());
      if (this.s()) {
         ☃.b().b(true);
      }

      eu ☃x = new fa("[").a(☃).a("]");
      if (this.d != null) {
         dn ☃xx = new dn();
         this.b(☃xx);
         ☃x.b().a(new ew(ew.a.c, new fa(☃xx.toString())));
         ☃x.b().a(this.u().e);
      }

      return ☃x;
   }

   public boolean c(afh var1) {
      if (☃ == this.h) {
         return this.i;
      } else {
         this.h = ☃;
         if (this.n() && this.e.b("CanDestroy", 9)) {
            du ☃ = this.e.c("CanDestroy", 8);

            for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
               afh ☃xx = afh.b(☃.f(☃x));
               if (☃xx == ☃) {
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
      if (☃ == this.j) {
         return this.k;
      } else {
         this.j = ☃;
         if (this.n() && this.e.b("CanPlaceOn", 9)) {
            du ☃ = this.e.c("CanPlaceOn", 8);

            for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
               afh ☃xx = afh.b(☃.f(☃x));
               if (☃xx == ☃) {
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
