import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class kk extends auo {
   private final MinecraftServer a;
   private final Set<auk> b = Sets.newHashSet();
   private aup c;

   public kk(MinecraftServer var1) {
      this.a = ☃;
   }

   @Override
   public void a(aum var1) {
      super.a(☃);
      if (this.b.contains(☃.d())) {
         this.a.ap().a(new hs(☃));
      }

      this.b();
   }

   @Override
   public void a(String var1) {
      super.a(☃);
      this.a.ap().a(new hs(☃));
      this.b();
   }

   @Override
   public void a(String var1, auk var2) {
      super.a(☃, ☃);
      this.a.ap().a(new hs(☃, ☃));
      this.b();
   }

   @Override
   public void a(int var1, auk var2) {
      auk ☃ = this.a(☃);
      super.a(☃, ☃);
      if (☃ != ☃ && ☃ != null) {
         if (this.h(☃) > 0) {
            this.a.ap().a(new hj(☃, ☃));
         } else {
            this.g(☃);
         }
      }

      if (☃ != null) {
         if (this.b.contains(☃)) {
            this.a.ap().a(new hj(☃, ☃));
         } else {
            this.e(☃);
         }
      }

      this.b();
   }

   @Override
   public boolean a(String var1, String var2) {
      if (super.a(☃, ☃)) {
         aul ☃ = this.d(☃);
         this.a.ap().a(new hr(☃, Arrays.asList(☃), 3));
         this.b();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(String var1, aul var2) {
      super.a(☃, ☃);
      this.a.ap().a(new hr(☃, Arrays.asList(☃), 4));
      this.b();
   }

   @Override
   public void a(auk var1) {
      super.a(☃);
      this.b();
   }

   @Override
   public void b(auk var1) {
      super.b(☃);
      if (this.b.contains(☃)) {
         this.a.ap().a(new hq(☃, 2));
      }

      this.b();
   }

   @Override
   public void c(auk var1) {
      super.c(☃);
      if (this.b.contains(☃)) {
         this.g(☃);
      }

      this.b();
   }

   @Override
   public void a(aul var1) {
      super.a(☃);
      this.a.ap().a(new hr(☃, 0));
      this.b();
   }

   @Override
   public void b(aul var1) {
      super.b(☃);
      this.a.ap().a(new hr(☃, 2));
      this.b();
   }

   @Override
   public void c(aul var1) {
      super.c(☃);
      this.a.ap().a(new hr(☃, 1));
      this.b();
   }

   public void a(aup var1) {
      this.c = ☃;
   }

   protected void b() {
      if (this.c != null) {
         this.c.c();
      }
   }

   public List<ff> d(auk var1) {
      List<ff> ☃ = Lists.newArrayList();
      ☃.add(new hq(☃, 0));

      for (int ☃x = 0; ☃x < 19; ☃x++) {
         if (this.a(☃x) == ☃) {
            ☃.add(new hj(☃x, ☃));
         }
      }

      for (aum ☃xx : this.i(☃)) {
         ☃.add(new hs(☃xx));
      }

      return ☃;
   }

   public void e(auk var1) {
      List<ff> ☃ = this.d(☃);

      for (lf ☃x : this.a.ap().v()) {
         for (ff ☃xx : ☃) {
            ☃x.a.a(☃xx);
         }
      }

      this.b.add(☃);
   }

   public List<ff> f(auk var1) {
      List<ff> ☃ = Lists.newArrayList();
      ☃.add(new hq(☃, 1));

      for (int ☃x = 0; ☃x < 19; ☃x++) {
         if (this.a(☃x) == ☃) {
            ☃.add(new hj(☃x, ☃));
         }
      }

      return ☃;
   }

   public void g(auk var1) {
      List<ff> ☃ = this.f(☃);

      for (lf ☃x : this.a.ap().v()) {
         for (ff ☃xx : ☃) {
            ☃x.a.a(☃xx);
         }
      }

      this.b.remove(☃);
   }

   public int h(auk var1) {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < 19; ☃x++) {
         if (this.a(☃x) == ☃) {
            ☃++;
         }
      }

      return ☃;
   }
}
