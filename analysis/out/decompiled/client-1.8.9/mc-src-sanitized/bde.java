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
      this.a = snowman;
      this.b = snowman;
      this.l = snowman;
   }

   public dn a() {
      dn snowman = new dn();
      snowman.a("name", this.a);
      snowman.a("ip", this.b);
      if (this.k != null) {
         snowman.a("icon", this.k);
      }

      if (this.j == bde.a.a) {
         snowman.a("acceptTextures", true);
      } else if (this.j == bde.a.b) {
         snowman.a("acceptTextures", false);
      }

      return snowman;
   }

   public bde.a b() {
      return this.j;
   }

   public void a(bde.a var1) {
      this.j = snowman;
   }

   public static bde a(dn var0) {
      bde snowman = new bde(snowman.j("name"), snowman.j("ip"), false);
      if (snowman.b("icon", 8)) {
         snowman.a(snowman.j("icon"));
      }

      if (snowman.b("acceptTextures", 1)) {
         if (snowman.n("acceptTextures")) {
            snowman.a(bde.a.a);
         } else {
            snowman.a(bde.a.b);
         }
      } else {
         snowman.a(bde.a.c);
      }

      return snowman;
   }

   public String c() {
      return this.k;
   }

   public void a(String var1) {
      this.k = snowman;
   }

   public boolean d() {
      return this.l;
   }

   public void a(bde var1) {
      this.b = snowman.b;
      this.a = snowman.a;
      this.a(snowman.b());
      this.k = snowman.k;
      this.l = snowman.l;
   }

   public static enum a {
      a("enabled"),
      b("disabled"),
      c("prompt");

      private final eu d;

      private a(String var3) {
         this.d = new fb("addServer.resourcePack." + snowman);
      }

      public eu a() {
         return this.d;
      }
   }
}
