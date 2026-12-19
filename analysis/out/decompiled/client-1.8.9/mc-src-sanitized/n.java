public class n {
   private static final int a = n.a.values().length;
   private static final String[] b = new String[a];
   private String[] c = b;
   private String[] d = b;

   public void a(final m var1, n.a var2, int var3) {
      String snowman = this.c[snowman.a()];
      if (snowman != null) {
         m snowmanx = new m() {
            @Override
            public String e_() {
               return snowman.e_();
            }

            @Override
            public eu f_() {
               return snowman.f_();
            }

            @Override
            public void a(eu var1x) {
               snowman.a(snowman);
            }

            @Override
            public boolean a(int var1x, String var2x) {
               return true;
            }

            @Override
            public cj c() {
               return snowman.c();
            }

            @Override
            public aui d() {
               return snowman.d();
            }

            @Override
            public adm e() {
               return snowman.e();
            }

            @Override
            public pk f() {
               return snowman.f();
            }

            @Override
            public boolean u_() {
               return snowman.u_();
            }

            @Override
            public void a(n.a var1x, int var2x) {
               snowman.a(snowman, var2x);
            }
         };

         String snowmanxx;
         try {
            snowmanxx = i.e(snowmanx, snowman);
         } catch (ca var11) {
            return;
         }

         String snowmanxxx = this.d[snowman.a()];
         if (snowmanxxx != null) {
            auo snowmanxxxx = snowman.e().Z();
            auk snowmanxxxxx = snowmanxxxx.b(snowmanxxx);
            if (snowmanxxxxx != null) {
               if (snowmanxxxx.b(snowmanxx, snowmanxxxxx)) {
                  aum snowmanxxxxxx = snowmanxxxx.c(snowmanxx, snowmanxxxxx);
                  snowmanxxxxxx.c(snowman);
               }
            }
         }
      }
   }

   public void a(dn var1) {
      if (snowman.b("CommandStats", 10)) {
         dn snowman = snowman.m("CommandStats");

         for (n.a snowmanx : n.a.values()) {
            String snowmanxx = snowmanx.b() + "Name";
            String snowmanxxx = snowmanx.b() + "Objective";
            if (snowman.b(snowmanxx, 8) && snowman.b(snowmanxxx, 8)) {
               String snowmanxxxx = snowman.j(snowmanxx);
               String snowmanxxxxx = snowman.j(snowmanxxx);
               a(this, snowmanx, snowmanxxxx, snowmanxxxxx);
            }
         }
      }
   }

   public void b(dn var1) {
      dn snowman = new dn();

      for (n.a snowmanx : n.a.values()) {
         String snowmanxx = this.c[snowmanx.a()];
         String snowmanxxx = this.d[snowmanx.a()];
         if (snowmanxx != null && snowmanxxx != null) {
            snowman.a(snowmanx.b() + "Name", snowmanxx);
            snowman.a(snowmanx.b() + "Objective", snowmanxxx);
         }
      }

      if (!snowman.c_()) {
         snowman.a("CommandStats", snowman);
      }
   }

   public static void a(n var0, n.a var1, String var2, String var3) {
      if (snowman != null && snowman.length() != 0 && snowman != null && snowman.length() != 0) {
         if (snowman.c == b || snowman.d == b) {
            snowman.c = new String[a];
            snowman.d = new String[a];
         }

         snowman.c[snowman.a()] = snowman;
         snowman.d[snowman.a()] = snowman;
      } else {
         a(snowman, snowman);
      }
   }

   private static void a(n var0, n.a var1) {
      if (snowman.c != b && snowman.d != b) {
         snowman.c[snowman.a()] = null;
         snowman.d[snowman.a()] = null;
         boolean snowman = true;

         for (n.a snowmanx : n.a.values()) {
            if (snowman.c[snowmanx.a()] != null && snowman.d[snowmanx.a()] != null) {
               snowman = false;
               break;
            }
         }

         if (snowman) {
            snowman.c = b;
            snowman.d = b;
         }
      }
   }

   public void a(n var1) {
      for (n.a snowman : n.a.values()) {
         a(this, snowman, snowman.c[snowman.a()], snowman.d[snowman.a()]);
      }
   }

   public static enum a {
      a(0, "SuccessCount"),
      b(1, "AffectedBlocks"),
      c(2, "AffectedEntities"),
      d(3, "AffectedItems"),
      e(4, "QueryResult");

      final int f;
      final String g;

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

      public static String[] c() {
         String[] snowman = new String[values().length];
         int snowmanx = 0;

         for (n.a snowmanxx : values()) {
            snowman[snowmanx++] = snowmanxx.b();
         }

         return snowman;
      }

      public static n.a a(String var0) {
         for (n.a snowman : values()) {
            if (snowman.b().equals(snowman)) {
               return snowman;
            }
         }

         return null;
      }
   }
}
