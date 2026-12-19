import java.util.List;

public abstract class yz {
   public static final yz[] a = new yz[12];
   public static final yz b = new yz(0, "buildingBlocks") {
      @Override
      public zw e() {
         return zw.a(afi.V);
      }
   };
   public static final yz c = new yz(1, "decorations") {
      @Override
      public zw e() {
         return zw.a(afi.cF);
      }

      @Override
      public int f() {
         return agi.b.f.a();
      }
   };
   public static final yz d = new yz(2, "redstone") {
      @Override
      public zw e() {
         return zy.aC;
      }
   };
   public static final yz e = new yz(3, "transportation") {
      @Override
      public zw e() {
         return zw.a(afi.D);
      }
   };
   public static final yz f = (new yz(4, "misc") {
      @Override
      public zw e() {
         return zy.ay;
      }
   }).a(new acj[]{acj.a});
   public static final yz g = (new yz(5, "search") {
      @Override
      public zw e() {
         return zy.aQ;
      }
   }).a("item_search.png");
   public static final yz h = new yz(6, "food") {
      @Override
      public zw e() {
         return zy.e;
      }
   };
   public static final yz i = (new yz(7, "tools") {
      @Override
      public zw e() {
         return zy.c;
      }
   }).a(new acj[]{acj.h, acj.i, acj.j});
   public static final yz j = (new yz(8, "combat") {
      @Override
      public zw e() {
         return zy.B;
      }
   }).a(new acj[]{acj.b, acj.c, acj.f, acj.d, acj.e, acj.k, acj.g});
   public static final yz k = new yz(9, "brewing") {
      @Override
      public zw e() {
         return zy.bz;
      }
   };
   public static final yz l = new yz(10, "materials") {
      @Override
      public zw e() {
         return zy.y;
      }
   };
   public static final yz m = (new yz(11, "inventory") {
      @Override
      public zw e() {
         return zw.a(afi.ae);
      }
   }).a("inventory.png").k().i();
   private final int n;
   private final String o;
   private String p = "items.png";
   private boolean q = true;
   private boolean r = true;
   private acj[] s;
   private zx t;

   public yz(int var1, String var2) {
      this.n = snowman;
      this.o = snowman;
      a[snowman] = this;
   }

   public int a() {
      return this.n;
   }

   public String b() {
      return this.o;
   }

   public String c() {
      return "itemGroup." + this.b();
   }

   public zx d() {
      if (this.t == null) {
         this.t = new zx(this.e(), 1, this.f());
      }

      return this.t;
   }

   public abstract zw e();

   public int f() {
      return 0;
   }

   public String g() {
      return this.p;
   }

   public yz a(String var1) {
      this.p = snowman;
      return this;
   }

   public boolean h() {
      return this.r;
   }

   public yz i() {
      this.r = false;
      return this;
   }

   public boolean j() {
      return this.q;
   }

   public yz k() {
      this.q = false;
      return this;
   }

   public int l() {
      return this.n % 6;
   }

   public boolean m() {
      return this.n < 6;
   }

   public acj[] n() {
      return this.s;
   }

   public yz a(acj... var1) {
      this.s = snowman;
      return this;
   }

   public boolean a(acj var1) {
      if (this.s == null) {
         return false;
      } else {
         for (acj snowman : this.s) {
            if (snowman == snowman) {
               return true;
            }
         }

         return false;
      }
   }

   public void a(List<zx> var1) {
      for (zw snowman : zw.e) {
         if (snowman != null && snowman.c() == this) {
            snowman.a(snowman, this, snowman);
         }
      }

      if (this.n() != null) {
         this.a(snowman, this.n());
      }
   }

   public void a(List<zx> var1, acj... var2) {
      for (aci snowman : aci.b) {
         if (snowman != null && snowman.C != null) {
            boolean snowmanx = false;

            for (int snowmanxx = 0; snowmanxx < snowman.length && !snowmanx; snowmanxx++) {
               if (snowman.C == snowman[snowmanxx]) {
                  snowmanx = true;
               }
            }

            if (snowmanx) {
               snowman.add(zy.cd.a(new acl(snowman, snowman.b())));
            }
         }
      }
   }
}
