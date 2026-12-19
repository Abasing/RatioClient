public class bde {
   public String a;
   public String b;
   public String c;
   public String d;
   public long e;
   public int f = 47;
   public String g = "1.8.9";
   public boolean h;
   public String i;
   private bde.a j = bde.a.c;
   private String k;
   private boolean l;

   public bde(String var1, String var2, boolean var3) {
      this.a = ☃;
      this.b = ☃;
      this.l = ☃;
   }

   public dn a() {
      dn ☃ = new dn();
      ☃.a("name", this.a);
      ☃.a("ip", this.b);
      if (this.k != null) {
         ☃.a("icon", this.k);
      }

      if (this.j == bde.a.a) {
         ☃.a("acceptTextures", true);
      } else if (this.j == bde.a.b) {
         ☃.a("acceptTextures", false);
      }

      return ☃;
   }

   public bde.a b() {
      return this.j;
   }

   public void a(bde.a var1) {
      this.j = ☃;
   }

   public static bde a(dn var0) {
      bde ☃ = new bde(☃.j("name"), ☃.j("ip"), false);
      if (☃.b("icon", 8)) {
         ☃.a(☃.j("icon"));
      }

      if (☃.b("acceptTextures", 1)) {
         if (☃.n("acceptTextures")) {
            ☃.a(bde.a.a);
         } else {
            ☃.a(bde.a.b);
         }
      } else {
         ☃.a(bde.a.c);
      }

      return ☃;
   }

   public String c() {
      return this.k;
   }

   public void a(String var1) {
      this.k = ☃;
   }

   public boolean d() {
      return this.l;
   }

   public void a(bde var1) {
      this.b = ☃.b;
      this.a = ☃.a;
      this.a(☃.b());
      this.k = ☃.k;
      this.l = ☃.l;
   }

   public static enum a {
      a("enabled"),
      b("disabled"),
      c("prompt");

      private final eu d;

      private a(String var3) {
         this.d = new fb("addServer.resourcePack." + ☃);
      }

      public eu a() {
         return this.d;
      }
   }
}
