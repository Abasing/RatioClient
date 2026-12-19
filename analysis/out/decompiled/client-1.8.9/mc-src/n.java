public class n {
   private static final int a = n.a.values().length;
   private static final String[] b = new String[a];
   private String[] c = b;
   private String[] d = b;

   public void a(final m var1, n.a var2, int var3) {
      String ☃ = this.c[☃.a()];
      if (☃ != null) {
         m ☃x = new m() {
            @Override
            public String e_() {
               return ☃.e_();
            }

            @Override
            public eu f_() {
               return ☃.f_();
            }

            @Override
            public void a(eu var1x) {
               ☃.a(☃);
            }

            @Override
            public boolean a(int var1x, String var2x) {
               return true;
            }

            @Override
            public cj c() {
               return ☃.c();
            }

            @Override
            public aui d() {
               return ☃.d();
            }

            @Override
            public adm e() {
               return ☃.e();
            }

            @Override
            public pk f() {
               return ☃.f();
            }

            @Override
            public boolean u_() {
               return ☃.u_();
            }

            @Override
            public void a(n.a var1x, int var2x) {
               ☃.a(☃, var2x);
            }
         };

         String ☃xx;
         try {
            ☃xx = i.e(☃x, ☃);
         } catch (ca var11) {
            return;
         }

         String ☃xxx = this.d[☃.a()];
         if (☃xxx != null) {
            auo ☃xxxx = ☃.e().Z();
            auk ☃xxxxx = ☃xxxx.b(☃xxx);
            if (☃xxxxx != null) {
               if (☃xxxx.b(☃xx, ☃xxxxx)) {
                  aum ☃xxxxxx = ☃xxxx.c(☃xx, ☃xxxxx);
                  ☃xxxxxx.c(☃);
               }
            }
         }
      }
   }

   public void a(dn var1) {
      if (☃.b("CommandStats", 10)) {
         dn ☃ = ☃.m("CommandStats");

         for (n.a ☃x : n.a.values()) {
            String ☃xx = ☃x.b() + "Name";
            String ☃xxx = ☃x.b() + "Objective";
            if (☃.b(☃xx, 8) && ☃.b(☃xxx, 8)) {
               String ☃xxxx = ☃.j(☃xx);
               String ☃xxxxx = ☃.j(☃xxx);
               a(this, ☃x, ☃xxxx, ☃xxxxx);
            }
         }
      }
   }

   public void b(dn var1) {
      dn ☃ = new dn();

      for (n.a ☃x : n.a.values()) {
         String ☃xx = this.c[☃x.a()];
         String ☃xxx = this.d[☃x.a()];
         if (☃xx != null && ☃xxx != null) {
            ☃.a(☃x.b() + "Name", ☃xx);
            ☃.a(☃x.b() + "Objective", ☃xxx);
         }
      }

      if (!☃.c_()) {
         ☃.a("CommandStats", ☃);
      }
   }

   public static void a(n var0, n.a var1, String var2, String var3) {
      if (☃ != null && ☃.length() != 0 && ☃ != null && ☃.length() != 0) {
         if (☃.c == b || ☃.d == b) {
            ☃.c = new String[a];
            ☃.d = new String[a];
         }

         ☃.c[☃.a()] = ☃;
         ☃.d[☃.a()] = ☃;
      } else {
         a(☃, ☃);
      }
   }

   private static void a(n var0, n.a var1) {
      if (☃.c != b && ☃.d != b) {
         ☃.c[☃.a()] = null;
         ☃.d[☃.a()] = null;
         boolean ☃ = true;

         for (n.a ☃x : n.a.values()) {
            if (☃.c[☃x.a()] != null && ☃.d[☃x.a()] != null) {
               ☃ = false;
               break;
            }
         }

         if (☃) {
            ☃.c = b;
            ☃.d = b;
         }
      }
   }

   public void a(n var1) {
      for (n.a ☃ : n.a.values()) {
         a(this, ☃, ☃.c[☃.a()], ☃.d[☃.a()]);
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
         this.f = ☃;
         this.g = ☃;
      }

      public int a() {
         return this.f;
      }

      public String b() {
         return this.g;
      }

      public static String[] c() {
         String[] ☃ = new String[values().length];
         int ☃x = 0;

         for (n.a ☃xx : values()) {
            ☃[☃x++] = ☃xx.b();
         }

         return ☃;
      }

      public static n.a a(String var0) {
         for (n.a ☃ : values()) {
            if (☃.b().equals(☃)) {
               return ☃;
            }
         }

         return null;
      }
   }
}
