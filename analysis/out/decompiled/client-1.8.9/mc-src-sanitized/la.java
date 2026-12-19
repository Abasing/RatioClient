import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class la {
   private static final Logger a = LogManager.getLogger();
   private final le b;
   private Set<lh> c = Sets.newHashSet();
   private nm<lh> d = new nm<>();
   private int e;

   public la(le var1) {
      this.b = snowman;
      this.e = snowman.r().ap().d();
   }

   public void a(pk var1) {
      if (snowman instanceof lf) {
         this.a(snowman, 512, 2);
         lf snowman = (lf)snowman;

         for (lh snowmanx : this.c) {
            if (snowmanx.a != snowman) {
               snowmanx.b(snowman);
            }
         }
      } else if (snowman instanceof ur) {
         this.a(snowman, 64, 5, true);
      } else if (snowman instanceof wq) {
         this.a(snowman, 64, 20, false);
      } else if (snowman instanceof ww) {
         this.a(snowman, 64, 10, false);
      } else if (snowman instanceof ws) {
         this.a(snowman, 64, 10, false);
      } else if (snowman instanceof wx) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof xa) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof wr) {
         this.a(snowman, 64, 4, true);
      } else if (snowman instanceof wz) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof xc) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof xb) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof wt) {
         this.a(snowman, 64, 10, true);
      } else if (snowman instanceof uz) {
         this.a(snowman, 64, 20, true);
      } else if (snowman instanceof va) {
         this.a(snowman, 80, 3, true);
      } else if (snowman instanceof ux) {
         this.a(snowman, 80, 3, true);
      } else if (snowman instanceof tx) {
         this.a(snowman, 64, 3, true);
      } else if (snowman instanceof uk) {
         this.a(snowman, 80, 3, false);
      } else if (snowman instanceof tk) {
         this.a(snowman, 80, 3, false);
      } else if (snowman instanceof ug) {
         this.a(snowman, 160, 3, true);
      } else if (snowman instanceof pi) {
         this.a(snowman, 80, 3, true);
      } else if (snowman instanceof vj) {
         this.a(snowman, 160, 10, true);
      } else if (snowman instanceof uy) {
         this.a(snowman, 160, 20, true);
      } else if (snowman instanceof un) {
         this.a(snowman, 160, Integer.MAX_VALUE, false);
      } else if (snowman instanceof um) {
         this.a(snowman, 160, 3, true);
      } else if (snowman instanceof pp) {
         this.a(snowman, 160, 20, true);
      } else if (snowman instanceof uf) {
         this.a(snowman, 256, Integer.MAX_VALUE, false);
      }
   }

   public void a(pk var1, int var2, int var3) {
      this.a(snowman, snowman, snowman, false);
   }

   public void a(pk var1, int var2, final int var3, boolean var4) {
      if (snowman > this.e) {
         snowman = this.e;
      }

      try {
         if (this.d.b(snowman.F())) {
            throw new IllegalStateException("Entity is already tracked!");
         }

         lh snowman = new lh(snowman, snowman, snowman, snowman);
         this.c.add(snowman);
         this.d.a(snowman.F(), snowman);
         snowman.b(this.b.j);
      } catch (Throwable var11) {
         b snowman = b.a(var11, "Adding entity to track");
         c snowmanx = snowman.a("Entity To Track");
         snowmanx.a("Tracking range", snowman + " blocks");
         snowmanx.a("Update interval", new Callable<String>() {
            public String a() throws Exception {
               String snowmanxx = "Once per " + snowman + " ticks";
               if (snowman == Integer.MAX_VALUE) {
                  snowmanxx = "Maximum (" + snowmanxx + ")";
               }

               return snowmanxx;
            }
         });
         snowman.a(snowmanx);
         c snowmanxx = snowman.a("Entity That Is Already Tracked");
         this.d.a(snowman.F()).a.a(snowmanxx);

         try {
            throw new e(snowman);
         } catch (e var10) {
            a.error("\"Silently\" catching entity tracking error.", var10);
         }
      }
   }

   public void b(pk var1) {
      if (snowman instanceof lf) {
         lf snowman = (lf)snowman;

         for (lh snowmanx : this.c) {
            snowmanx.a(snowman);
         }
      }

      lh snowman = this.d.d(snowman.F());
      if (snowman != null) {
         this.c.remove(snowman);
         snowman.a();
      }
   }

   public void a() {
      List<lf> snowman = Lists.newArrayList();

      for (lh snowmanx : this.c) {
         snowmanx.a(this.b.j);
         if (snowmanx.n && snowmanx.a instanceof lf) {
            snowman.add((lf)snowmanx.a);
         }
      }

      for (int snowmanxx = 0; snowmanxx < snowman.size(); snowmanxx++) {
         lf snowmanxxx = snowman.get(snowmanxx);

         for (lh snowmanxxxx : this.c) {
            if (snowmanxxxx.a != snowmanxxx) {
               snowmanxxxx.b(snowmanxxx);
            }
         }
      }
   }

   public void a(lf var1) {
      for (lh snowman : this.c) {
         if (snowman.a == snowman) {
            snowman.b(this.b.j);
         } else {
            snowman.b(snowman);
         }
      }
   }

   public void a(pk var1, ff var2) {
      lh snowman = this.d.a(snowman.F());
      if (snowman != null) {
         snowman.a(snowman);
      }
   }

   public void b(pk var1, ff var2) {
      lh snowman = this.d.a(snowman.F());
      if (snowman != null) {
         snowman.b(snowman);
      }
   }

   public void b(lf var1) {
      for (lh snowman : this.c) {
         snowman.d(snowman);
      }
   }

   public void a(lf var1, amy var2) {
      for (lh snowman : this.c) {
         if (snowman.a != snowman && snowman.a.ae == snowman.a && snowman.a.ag == snowman.b) {
            snowman.b(snowman);
         }
      }
   }
}
