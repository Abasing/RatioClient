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
      this.b = ☃;
      this.e = ☃.r().ap().d();
   }

   public void a(pk var1) {
      if (☃ instanceof lf) {
         this.a(☃, 512, 2);
         lf ☃ = (lf)☃;

         for (lh ☃x : this.c) {
            if (☃x.a != ☃) {
               ☃x.b(☃);
            }
         }
      } else if (☃ instanceof ur) {
         this.a(☃, 64, 5, true);
      } else if (☃ instanceof wq) {
         this.a(☃, 64, 20, false);
      } else if (☃ instanceof ww) {
         this.a(☃, 64, 10, false);
      } else if (☃ instanceof ws) {
         this.a(☃, 64, 10, false);
      } else if (☃ instanceof wx) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof xa) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof wr) {
         this.a(☃, 64, 4, true);
      } else if (☃ instanceof wz) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof xc) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof xb) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof wt) {
         this.a(☃, 64, 10, true);
      } else if (☃ instanceof uz) {
         this.a(☃, 64, 20, true);
      } else if (☃ instanceof va) {
         this.a(☃, 80, 3, true);
      } else if (☃ instanceof ux) {
         this.a(☃, 80, 3, true);
      } else if (☃ instanceof tx) {
         this.a(☃, 64, 3, true);
      } else if (☃ instanceof uk) {
         this.a(☃, 80, 3, false);
      } else if (☃ instanceof tk) {
         this.a(☃, 80, 3, false);
      } else if (☃ instanceof ug) {
         this.a(☃, 160, 3, true);
      } else if (☃ instanceof pi) {
         this.a(☃, 80, 3, true);
      } else if (☃ instanceof vj) {
         this.a(☃, 160, 10, true);
      } else if (☃ instanceof uy) {
         this.a(☃, 160, 20, true);
      } else if (☃ instanceof un) {
         this.a(☃, 160, Integer.MAX_VALUE, false);
      } else if (☃ instanceof um) {
         this.a(☃, 160, 3, true);
      } else if (☃ instanceof pp) {
         this.a(☃, 160, 20, true);
      } else if (☃ instanceof uf) {
         this.a(☃, 256, Integer.MAX_VALUE, false);
      }
   }

   public void a(pk var1, int var2, int var3) {
      this.a(☃, ☃, ☃, false);
   }

   public void a(pk var1, int var2, final int var3, boolean var4) {
      if (☃ > this.e) {
         ☃ = this.e;
      }

      try {
         if (this.d.b(☃.F())) {
            throw new IllegalStateException("Entity is already tracked!");
         }

         lh ☃ = new lh(☃, ☃, ☃, ☃);
         this.c.add(☃);
         this.d.a(☃.F(), ☃);
         ☃.b(this.b.j);
      } catch (Throwable var11) {
         b ☃ = b.a(var11, "Adding entity to track");
         c ☃x = ☃.a("Entity To Track");
         ☃x.a("Tracking range", ☃ + " blocks");
         ☃x.a("Update interval", new Callable<String>() {
            public String a() throws Exception {
               String ☃xx = "Once per " + ☃ + " ticks";
               if (☃ == Integer.MAX_VALUE) {
                  ☃xx = "Maximum (" + ☃xx + ")";
               }

               return ☃xx;
            }
         });
         ☃.a(☃x);
         c ☃xx = ☃.a("Entity That Is Already Tracked");
         this.d.a(☃.F()).a.a(☃xx);

         try {
            throw new e(☃);
         } catch (e var10) {
            a.error("\"Silently\" catching entity tracking error.", var10);
         }
      }
   }

   public void b(pk var1) {
      if (☃ instanceof lf) {
         lf ☃ = (lf)☃;

         for (lh ☃x : this.c) {
            ☃x.a(☃);
         }
      }

      lh ☃ = this.d.d(☃.F());
      if (☃ != null) {
         this.c.remove(☃);
         ☃.a();
      }
   }

   public void a() {
      List<lf> ☃ = Lists.newArrayList();

      for (lh ☃x : this.c) {
         ☃x.a(this.b.j);
         if (☃x.n && ☃x.a instanceof lf) {
            ☃.add((lf)☃x.a);
         }
      }

      for (int ☃xx = 0; ☃xx < ☃.size(); ☃xx++) {
         lf ☃xxx = ☃.get(☃xx);

         for (lh ☃xxxx : this.c) {
            if (☃xxxx.a != ☃xxx) {
               ☃xxxx.b(☃xxx);
            }
         }
      }
   }

   public void a(lf var1) {
      for (lh ☃ : this.c) {
         if (☃.a == ☃) {
            ☃.b(this.b.j);
         } else {
            ☃.b(☃);
         }
      }
   }

   public void a(pk var1, ff var2) {
      lh ☃ = this.d.a(☃.F());
      if (☃ != null) {
         ☃.a(☃);
      }
   }

   public void b(pk var1, ff var2) {
      lh ☃ = this.d.a(☃.F());
      if (☃ != null) {
         ☃.b(☃);
      }
   }

   public void b(lf var1) {
      for (lh ☃ : this.c) {
         ☃.d(☃);
      }
   }

   public void a(lf var1, amy var2) {
      for (lh ☃ : this.c) {
         if (☃.a != ☃ && ☃.a.ae == ☃.a && ☃.a.ag == ☃.b) {
            ☃.b(☃);
         }
      }
   }
}
