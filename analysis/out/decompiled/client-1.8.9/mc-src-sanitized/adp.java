public final class adp {
   private final long a;
   private final adp.a b;
   private final boolean c;
   private final boolean d;
   private final adr e;
   private boolean f;
   private boolean g;
   private String h = "";

   public adp(long var1, adp.a var3, boolean var4, boolean var5, adr var6) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   public adp(ato var1) {
      this(snowman.b(), snowman.r(), snowman.s(), snowman.t(), snowman.u());
   }

   public adp a() {
      this.g = true;
      return this;
   }

   public adp b() {
      this.f = true;
      return this;
   }

   public adp a(String var1) {
      this.h = snowman;
      return this;
   }

   public boolean c() {
      return this.g;
   }

   public long d() {
      return this.a;
   }

   public adp.a e() {
      return this.b;
   }

   public boolean f() {
      return this.d;
   }

   public boolean g() {
      return this.c;
   }

   public adr h() {
      return this.e;
   }

   public boolean i() {
      return this.f;
   }

   public static adp.a a(int var0) {
      return adp.a.a(snowman);
   }

   public String j() {
      return this.h;
   }

   public static enum a {
      a(-1, ""),
      b(0, "survival"),
      c(1, "creative"),
      d(2, "adventure"),
      e(3, "spectator");

      int f;
      String g;

      private a(int var3, String var4) {
         this.f = snowman;
         this.g = snowman;
      }

      public int a() {
         return this.f;
      }

      public String b() {
         return this.g;
      }

      public void a(wl var1) {
         if (this == c) {
            snowman.c = true;
            snowman.d = true;
            snowman.a = true;
         } else if (this == e) {
            snowman.c = true;
            snowman.d = false;
            snowman.a = true;
            snowman.b = true;
         } else {
            snowman.c = false;
            snowman.d = false;
            snowman.a = false;
            snowman.b = false;
         }

         snowman.e = !this.c();
      }

      public boolean c() {
         return this == d || this == e;
      }

      public boolean d() {
         return this == c;
      }

      public boolean e() {
         return this == b || this == d;
      }

      public static adp.a a(int var0) {
         for (adp.a snowman : values()) {
            if (snowman.f == snowman) {
               return snowman;
            }
         }

         return b;
      }

      public static adp.a a(String var0) {
         for (adp.a snowman : values()) {
            if (snowman.g.equals(snowman)) {
               return snowman;
            }
         }

         return b;
      }
   }
}
