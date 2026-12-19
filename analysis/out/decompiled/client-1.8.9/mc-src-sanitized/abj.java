public class abj {
   void a(abt var1) {
      for (zd snowman : zd.values()) {
         snowman.a(new zx(zy.cE, 1, snowman.b()), "###", "###", " | ", '#', new zx(afi.L, 1, snowman.a()), '|', zy.y);
      }

      snowman.a(new abj.b());
      snowman.a(new abj.a());
   }

   static class a implements abs {
      private a() {
      }

      @Override
      public boolean a(xp var1, adm var2) {
         boolean snowman = false;

         for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null && snowmanxx.b() == zy.cE) {
               if (snowman) {
                  return false;
               }

               if (aku.c(snowmanxx) >= 6) {
                  return false;
               }

               snowman = true;
            }
         }

         return !snowman ? false : this.c(snowman) != null;
      }

      @Override
      public zx a(xp var1) {
         zx snowman = null;

         for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null && snowmanxx.b() == zy.cE) {
               snowman = snowmanxx.k();
               snowman.b = 1;
               break;
            }
         }

         aku.a snowmanxx = this.c(snowman);
         if (snowmanxx != null) {
            int snowmanxxx = 0;

            for (int snowmanxxxx = 0; snowmanxxxx < snowman.o_(); snowmanxxxx++) {
               zx snowmanxxxxx = snowman.a(snowmanxxxx);
               if (snowmanxxxxx != null && snowmanxxxxx.b() == zy.aW) {
                  snowmanxxx = snowmanxxxxx.i();
                  break;
               }
            }

            dn snowmanxxxxx = snowman.a("BlockEntityTag", true);
            du snowmanxxxxxx = null;
            if (snowmanxxxxx.b("Patterns", 9)) {
               snowmanxxxxxx = snowmanxxxxx.c("Patterns", 10);
            } else {
               snowmanxxxxxx = new du();
               snowmanxxxxx.a("Patterns", snowmanxxxxxx);
            }

            dn snowmanxxxxxxx = new dn();
            snowmanxxxxxxx.a("Pattern", snowmanxx.b());
            snowmanxxxxxxx.a("Color", snowmanxxx);
            snowmanxxxxxx.a(snowmanxxxxxxx);
         }

         return snowman;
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
         zx[] snowman = new zx[snowman.o_()];

         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null && snowmanxx.b().r()) {
               snowman[snowmanx] = new zx(snowmanxx.b().q());
            }
         }

         return snowman;
      }

      private aku.a c(xp var1) {
         for (aku.a snowman : aku.a.values()) {
            if (snowman.d()) {
               boolean snowmanx = true;
               if (snowman.e()) {
                  boolean snowmanxx = false;
                  boolean snowmanxxx = false;

                  for (int snowmanxxxx = 0; snowmanxxxx < snowman.o_() && snowmanx; snowmanxxxx++) {
                     zx snowmanxxxxx = snowman.a(snowmanxxxx);
                     if (snowmanxxxxx != null && snowmanxxxxx.b() != zy.cE) {
                        if (snowmanxxxxx.b() == zy.aW) {
                           if (snowmanxxx) {
                              snowmanx = false;
                              break;
                           }

                           snowmanxxx = true;
                        } else {
                           if (snowmanxx || !snowmanxxxxx.a(snowman.f())) {
                              snowmanx = false;
                              break;
                           }

                           snowmanxx = true;
                        }
                     }
                  }

                  if (!snowmanxx) {
                     snowmanx = false;
                  }
               } else if (snowman.o_() == snowman.c().length * snowman.c()[0].length()) {
                  int snowmanxx = -1;

                  for (int snowmanxxx = 0; snowmanxxx < snowman.o_() && snowmanx; snowmanxxx++) {
                     int snowmanxxxxx = snowmanxxx / 3;
                     int snowmanxxxxxx = snowmanxxx % 3;
                     zx snowmanxxxxxxx = snowman.a(snowmanxxx);
                     if (snowmanxxxxxxx != null && snowmanxxxxxxx.b() != zy.cE) {
                        if (snowmanxxxxxxx.b() != zy.aW) {
                           snowmanx = false;
                           break;
                        }

                        if (snowmanxx != -1 && snowmanxx != snowmanxxxxxxx.i()) {
                           snowmanx = false;
                           break;
                        }

                        if (snowman.c()[snowmanxxxxx].charAt(snowmanxxxxxx) == ' ') {
                           snowmanx = false;
                           break;
                        }

                        snowmanxx = snowmanxxxxxxx.i();
                     } else if (snowman.c()[snowmanxxxxx].charAt(snowmanxxxxxx) != ' ') {
                        snowmanx = false;
                        break;
                     }
                  }
               } else {
                  snowmanx = false;
               }

               if (snowmanx) {
                  return snowman;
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
         zx snowman = null;
         zx snowmanx = null;

         for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
            zx snowmanxxx = snowman.a(snowmanxx);
            if (snowmanxxx != null) {
               if (snowmanxxx.b() != zy.cE) {
                  return false;
               }

               if (snowman != null && snowmanx != null) {
                  return false;
               }

               int snowmanxxxx = aku.b(snowmanxxx);
               boolean snowmanxxxxx = aku.c(snowmanxxx) > 0;
               if (snowman != null) {
                  if (snowmanxxxxx) {
                     return false;
                  }

                  if (snowmanxxxx != aku.b(snowman)) {
                     return false;
                  }

                  snowmanx = snowmanxxx;
               } else if (snowmanx != null) {
                  if (!snowmanxxxxx) {
                     return false;
                  }

                  if (snowmanxxxx != aku.b(snowmanx)) {
                     return false;
                  }

                  snowman = snowmanxxx;
               } else if (snowmanxxxxx) {
                  snowman = snowmanxxx;
               } else {
                  snowmanx = snowmanxxx;
               }
            }
         }

         return snowman != null && snowmanx != null;
      }

      @Override
      public zx a(xp var1) {
         for (int snowman = 0; snowman < snowman.o_(); snowman++) {
            zx snowmanx = snowman.a(snowman);
            if (snowmanx != null && aku.c(snowmanx) > 0) {
               zx snowmanxx = snowmanx.k();
               snowmanxx.b = 1;
               return snowmanxx;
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
         zx[] snowman = new zx[snowman.o_()];

         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null) {
               if (snowmanxx.b().r()) {
                  snowman[snowmanx] = new zx(snowmanxx.b().q());
               } else if (snowmanxx.n() && aku.c(snowmanxx) > 0) {
                  snowman[snowmanx] = snowmanxx.k();
                  snowman[snowmanx].b = 1;
               }
            }
         }

         return snowman;
      }
   }
}
