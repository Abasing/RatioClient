public class abj {
   void a(abt var1) {
      for (zd ☃ : zd.values()) {
         ☃.a(new zx(zy.cE, 1, ☃.b()), "###", "###", " | ", '#', new zx(afi.L, 1, ☃.a()), '|', zy.y);
      }

      ☃.a(new abj.b());
      ☃.a(new abj.a());
   }

   static class a implements abs {
      private a() {
      }

      @Override
      public boolean a(xp var1, adm var2) {
         boolean ☃ = false;

         for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null && ☃xx.b() == zy.cE) {
               if (☃) {
                  return false;
               }

               if (aku.c(☃xx) >= 6) {
                  return false;
               }

               ☃ = true;
            }
         }

         return !☃ ? false : this.c(☃) != null;
      }

      @Override
      public zx a(xp var1) {
         zx ☃ = null;

         for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null && ☃xx.b() == zy.cE) {
               ☃ = ☃xx.k();
               ☃.b = 1;
               break;
            }
         }

         aku.a ☃xx = this.c(☃);
         if (☃xx != null) {
            int ☃xxx = 0;

            for (int ☃xxxx = 0; ☃xxxx < ☃.o_(); ☃xxxx++) {
               zx ☃xxxxx = ☃.a(☃xxxx);
               if (☃xxxxx != null && ☃xxxxx.b() == zy.aW) {
                  ☃xxx = ☃xxxxx.i();
                  break;
               }
            }

            dn ☃xxxxx = ☃.a("BlockEntityTag", true);
            du ☃xxxxxx = null;
            if (☃xxxxx.b("Patterns", 9)) {
               ☃xxxxxx = ☃xxxxx.c("Patterns", 10);
            } else {
               ☃xxxxxx = new du();
               ☃xxxxx.a("Patterns", ☃xxxxxx);
            }

            dn ☃xxxxxxx = new dn();
            ☃xxxxxxx.a("Pattern", ☃xx.b());
            ☃xxxxxxx.a("Color", ☃xxx);
            ☃xxxxxx.a(☃xxxxxxx);
         }

         return ☃;
      }

      @Override
      public int a() {
         return 10;
      }

      @Override
      public zx b() {
         return null;
      }

      @Override
      public zx[] b(xp var1) {
         zx[] ☃ = new zx[☃.o_()];

         for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null && ☃xx.b().r()) {
               ☃[☃x] = new zx(☃xx.b().q());
            }
         }

         return ☃;
      }

      private aku.a c(xp var1) {
         for (aku.a ☃ : aku.a.values()) {
            if (☃.d()) {
               boolean ☃x = true;
               if (☃.e()) {
                  boolean ☃xx = false;
                  boolean ☃xxx = false;

                  for (int ☃xxxx = 0; ☃xxxx < ☃.o_() && ☃x; ☃xxxx++) {
                     zx ☃xxxxx = ☃.a(☃xxxx);
                     if (☃xxxxx != null && ☃xxxxx.b() != zy.cE) {
                        if (☃xxxxx.b() == zy.aW) {
                           if (☃xxx) {
                              ☃x = false;
                              break;
                           }

                           ☃xxx = true;
                        } else {
                           if (☃xx || !☃xxxxx.a(☃.f())) {
                              ☃x = false;
                              break;
                           }

                           ☃xx = true;
                        }
                     }
                  }

                  if (!☃xx) {
                     ☃x = false;
                  }
               } else if (☃.o_() == ☃.c().length * ☃.c()[0].length()) {
                  int ☃xx = -1;

                  for (int ☃xxx = 0; ☃xxx < ☃.o_() && ☃x; ☃xxx++) {
                     int ☃xxxxx = ☃xxx / 3;
                     int ☃xxxxxx = ☃xxx % 3;
                     zx ☃xxxxxxx = ☃.a(☃xxx);
                     if (☃xxxxxxx != null && ☃xxxxxxx.b() != zy.cE) {
                        if (☃xxxxxxx.b() != zy.aW) {
                           ☃x = false;
                           break;
                        }

                        if (☃xx != -1 && ☃xx != ☃xxxxxxx.i()) {
                           ☃x = false;
                           break;
                        }

                        if (☃.c()[☃xxxxx].charAt(☃xxxxxx) == ' ') {
                           ☃x = false;
                           break;
                        }

                        ☃xx = ☃xxxxxxx.i();
                     } else if (☃.c()[☃xxxxx].charAt(☃xxxxxx) != ' ') {
                        ☃x = false;
                        break;
                     }
                  }
               } else {
                  ☃x = false;
               }

               if (☃x) {
                  return ☃;
               }
            }
         }

         return null;
      }
   }

   static class b implements abs {
      private b() {
      }

      @Override
      public boolean a(xp var1, adm var2) {
         zx ☃ = null;
         zx ☃x = null;

         for (int ☃xx = 0; ☃xx < ☃.o_(); ☃xx++) {
            zx ☃xxx = ☃.a(☃xx);
            if (☃xxx != null) {
               if (☃xxx.b() != zy.cE) {
                  return false;
               }

               if (☃ != null && ☃x != null) {
                  return false;
               }

               int ☃xxxx = aku.b(☃xxx);
               boolean ☃xxxxx = aku.c(☃xxx) > 0;
               if (☃ != null) {
                  if (☃xxxxx) {
                     return false;
                  }

                  if (☃xxxx != aku.b(☃)) {
                     return false;
                  }

                  ☃x = ☃xxx;
               } else if (☃x != null) {
                  if (!☃xxxxx) {
                     return false;
                  }

                  if (☃xxxx != aku.b(☃x)) {
                     return false;
                  }

                  ☃ = ☃xxx;
               } else if (☃xxxxx) {
                  ☃ = ☃xxx;
               } else {
                  ☃x = ☃xxx;
               }
            }
         }

         return ☃ != null && ☃x != null;
      }

      @Override
      public zx a(xp var1) {
         for (int ☃ = 0; ☃ < ☃.o_(); ☃++) {
            zx ☃x = ☃.a(☃);
            if (☃x != null && aku.c(☃x) > 0) {
               zx ☃xx = ☃x.k();
               ☃xx.b = 1;
               return ☃xx;
            }
         }

         return null;
      }

      @Override
      public int a() {
         return 2;
      }

      @Override
      public zx b() {
         return null;
      }

      @Override
      public zx[] b(xp var1) {
         zx[] ☃ = new zx[☃.o_()];

         for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null) {
               if (☃xx.b().r()) {
                  ☃[☃x] = new zx(☃xx.b().q());
               } else if (☃xx.n() && aku.c(☃xx) > 0) {
                  ☃[☃x] = ☃xx.k();
                  ☃[☃x].b = 1;
               }
            }
         }

         return ☃;
      }
   }
}
