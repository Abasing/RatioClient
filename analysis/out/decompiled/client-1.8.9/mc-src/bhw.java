import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Queue;
import java.util.Set;

public class bhw {
   private static final int a = (int)Math.pow(16.0, 0.0);
   private static final int b = (int)Math.pow(16.0, 1.0);
   private static final int c = (int)Math.pow(16.0, 2.0);
   private final BitSet d = new BitSet(4096);
   private static final int[] e = new int[1352];
   private int f = 4096;

   public void a(cj var1) {
      this.d.set(c(☃), true);
      this.f--;
   }

   private static int c(cj var0) {
      return a(☃.n() & 15, ☃.o() & 15, ☃.p() & 15);
   }

   private static int a(int var0, int var1, int var2) {
      return ☃ << 0 | ☃ << 8 | ☃ << 4;
   }

   public bhx a() {
      bhx ☃ = new bhx();
      if (4096 - this.f < 256) {
         ☃.a(true);
      } else if (this.f == 0) {
         ☃.a(false);
      } else {
         for (int ☃x : e) {
            if (!this.d.get(☃x)) {
               ☃.a(this.a(☃x));
            }
         }
      }

      return ☃;
   }

   public Set<cq> b(cj var1) {
      return this.a(c(☃));
   }

   private Set<cq> a(int var1) {
      Set<cq> ☃ = EnumSet.noneOf(cq.class);
      Queue<Integer> ☃x = Lists.newLinkedList();
      ☃x.add(nl.a(☃));
      this.d.set(☃, true);

      while (!☃x.isEmpty()) {
         int ☃xx = ☃x.poll();
         this.a(☃xx, ☃);

         for (cq ☃xxx : cq.values()) {
            int ☃xxxx = this.a(☃xx, ☃xxx);
            if (☃xxxx >= 0 && !this.d.get(☃xxxx)) {
               this.d.set(☃xxxx, true);
               ☃x.add(nl.a(☃xxxx));
            }
         }
      }

      return ☃;
   }

   private void a(int var1, Set<cq> var2) {
      int ☃ = ☃ >> 0 & 15;
      if (☃ == 0) {
         ☃.add(cq.e);
      } else if (☃ == 15) {
         ☃.add(cq.f);
      }

      int ☃x = ☃ >> 8 & 15;
      if (☃x == 0) {
         ☃.add(cq.a);
      } else if (☃x == 15) {
         ☃.add(cq.b);
      }

      int ☃xx = ☃ >> 4 & 15;
      if (☃xx == 0) {
         ☃.add(cq.c);
      } else if (☃xx == 15) {
         ☃.add(cq.d);
      }
   }

   private int a(int var1, cq var2) {
      switch (☃) {
         case a:
            if ((☃ >> 8 & 15) == 0) {
               return -1;
            }

            return ☃ - c;
         case b:
            if ((☃ >> 8 & 15) == 15) {
               return -1;
            }

            return ☃ + c;
         case c:
            if ((☃ >> 4 & 15) == 0) {
               return -1;
            }

            return ☃ - b;
         case d:
            if ((☃ >> 4 & 15) == 15) {
               return -1;
            }

            return ☃ + b;
         case e:
            if ((☃ >> 0 & 15) == 0) {
               return -1;
            }

            return ☃ - a;
         case f:
            if ((☃ >> 0 & 15) == 15) {
               return -1;
            }

            return ☃ + a;
         default:
            return -1;
      }
   }

   static {
      int ☃ = 0;
      int ☃x = 15;
      int ☃xx = 0;

      for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
         for (int ☃xxxx = 0; ☃xxxx < 16; ☃xxxx++) {
            for (int ☃xxxxx = 0; ☃xxxxx < 16; ☃xxxxx++) {
               if (☃xxx == 0 || ☃xxx == 15 || ☃xxxx == 0 || ☃xxxx == 15 || ☃xxxxx == 0 || ☃xxxxx == 15) {
                  e[☃xx++] = a(☃xxx, ☃xxxx, ☃xxxxx);
               }
            }
         }
      }
   }
}
