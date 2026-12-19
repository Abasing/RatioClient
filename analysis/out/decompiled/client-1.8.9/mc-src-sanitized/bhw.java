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
      this.d.set(c(snowman), true);
      this.f--;
   }

   private static int c(cj var0) {
      return a(snowman.n() & 15, snowman.o() & 15, snowman.p() & 15);
   }

   private static int a(int var0, int var1, int var2) {
      return snowman << 0 | snowman << 8 | snowman << 4;
   }

   public bhx a() {
      bhx snowman = new bhx();
      if (4096 - this.f < 256) {
         snowman.a(true);
      } else if (this.f == 0) {
         snowman.a(false);
      } else {
         for (int snowmanx : e) {
            if (!this.d.get(snowmanx)) {
               snowman.a(this.a(snowmanx));
            }
         }
      }

      return snowman;
   }

   public Set<cq> b(cj var1) {
      return this.a(c(snowman));
   }

   private Set<cq> a(int var1) {
      Set<cq> snowman = EnumSet.noneOf(cq.class);
      Queue<Integer> snowmanx = Lists.newLinkedList();
      snowmanx.add(nl.a(snowman));
      this.d.set(snowman, true);

      while (!snowmanx.isEmpty()) {
         int snowmanxx = snowmanx.poll();
         this.a(snowmanxx, snowman);

         for (cq snowmanxxx : cq.values()) {
            int snowmanxxxx = this.a(snowmanxx, snowmanxxx);
            if (snowmanxxxx >= 0 && !this.d.get(snowmanxxxx)) {
               this.d.set(snowmanxxxx, true);
               snowmanx.add(nl.a(snowmanxxxx));
            }
         }
      }

      return snowman;
   }

   private void a(int var1, Set<cq> var2) {
      int snowman = snowman >> 0 & 15;
      if (snowman == 0) {
         snowman.add(cq.e);
      } else if (snowman == 15) {
         snowman.add(cq.f);
      }

      int snowmanx = snowman >> 8 & 15;
      if (snowmanx == 0) {
         snowman.add(cq.a);
      } else if (snowmanx == 15) {
         snowman.add(cq.b);
      }

      int snowmanxx = snowman >> 4 & 15;
      if (snowmanxx == 0) {
         snowman.add(cq.c);
      } else if (snowmanxx == 15) {
         snowman.add(cq.d);
      }
   }

   private int a(int var1, cq var2) {
      switch (snowman) {
         case a:
            if ((snowman >> 8 & 15) == 0) {
               return -1;
            }

            return snowman - c;
         case b:
            if ((snowman >> 8 & 15) == 15) {
               return -1;
            }

            return snowman + c;
         case c:
            if ((snowman >> 4 & 15) == 0) {
               return -1;
            }

            return snowman - b;
         case d:
            if ((snowman >> 4 & 15) == 15) {
               return -1;
            }

            return snowman + b;
         case e:
            if ((snowman >> 0 & 15) == 0) {
               return -1;
            }

            return snowman - a;
         case f:
            if ((snowman >> 0 & 15) == 15) {
               return -1;
            }

            return snowman + a;
         default:
            return -1;
      }
   }

   static {
      int snowman = 0;
      int snowmanx = 15;
      int snowmanxx = 0;

      for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
         for (int snowmanxxxx = 0; snowmanxxxx < 16; snowmanxxxx++) {
            for (int snowmanxxxxx = 0; snowmanxxxxx < 16; snowmanxxxxx++) {
               if (snowmanxxx == 0 || snowmanxxx == 15 || snowmanxxxx == 0 || snowmanxxxx == 15 || snowmanxxxxx == 0 || snowmanxxxxx == 15) {
                  e[snowmanxx++] = a(snowmanxxx, snowmanxxxx, snowmanxxxxx);
               }
            }
         }
      }
   }
}
