import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class qh implements qc {
   private final qf a;
   private final qb b;
   private final Map<Integer, Set<qd>> c = Maps.newHashMap();
   private final Map<String, Set<qd>> d = Maps.newHashMap();
   private final Map<UUID, qd> e = Maps.newHashMap();
   private double f;
   private boolean g = true;
   private double h;

   public qh(qf var1, qb var2) {
      this.a = ☃;
      this.b = ☃;
      this.f = ☃.b();

      for (int ☃ = 0; ☃ < 3; ☃++) {
         this.c.put(☃, Sets.newHashSet());
      }
   }

   @Override
   public qb a() {
      return this.b;
   }

   @Override
   public double b() {
      return this.f;
   }

   @Override
   public void a(double var1) {
      if (☃ != this.b()) {
         this.f = ☃;
         this.f();
      }
   }

   @Override
   public Collection<qd> a(int var1) {
      return this.c.get(☃);
   }

   @Override
   public Collection<qd> c() {
      Set<qd> ☃ = Sets.newHashSet();

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         ☃.addAll(this.a(☃x));
      }

      return ☃;
   }

   @Override
   public qd a(UUID var1) {
      return this.e.get(☃);
   }

   @Override
   public boolean a(qd var1) {
      return this.e.get(☃.a()) != null;
   }

   @Override
   public void b(qd var1) {
      if (this.a(☃.a()) != null) {
         throw new IllegalArgumentException("Modifier is already applied on this attribute!");
      } else {
         Set<qd> ☃ = this.d.get(☃.b());
         if (☃ == null) {
            ☃ = Sets.newHashSet();
            this.d.put(☃.b(), ☃);
         }

         this.c.get(☃.c()).add(☃);
         ☃.add(☃);
         this.e.put(☃.a(), ☃);
         this.f();
      }
   }

   protected void f() {
      this.g = true;
      this.a.a(this);
   }

   @Override
   public void c(qd var1) {
      for (int ☃ = 0; ☃ < 3; ☃++) {
         Set<qd> ☃x = this.c.get(☃);
         ☃x.remove(☃);
      }

      Set<qd> ☃ = this.d.get(☃.b());
      if (☃ != null) {
         ☃.remove(☃);
         if (☃.isEmpty()) {
            this.d.remove(☃.b());
         }
      }

      this.e.remove(☃.a());
      this.f();
   }

   @Override
   public void d() {
      Collection<qd> ☃ = this.c();
      if (☃ != null) {
         for (qd ☃x : Lists.newArrayList(☃)) {
            this.c(☃x);
         }
      }
   }

   @Override
   public double e() {
      if (this.g) {
         this.h = this.g();
         this.g = false;
      }

      return this.h;
   }

   private double g() {
      double ☃ = this.b();

      for (qd ☃x : this.b(0)) {
         ☃ += ☃x.d();
      }

      double ☃x = ☃;

      for (qd ☃xx : this.b(1)) {
         ☃x += ☃ * ☃xx.d();
      }

      for (qd ☃xx : this.b(2)) {
         ☃x *= 1.0 + ☃xx.d();
      }

      return this.b.a(☃x);
   }

   private Collection<qd> b(int var1) {
      Set<qd> ☃ = Sets.newHashSet(this.a(☃));

      for (qb ☃x = this.b.d(); ☃x != null; ☃x = ☃x.d()) {
         qc ☃xx = this.a.a(☃x);
         if (☃xx != null) {
            ☃.addAll(☃xx.a(☃));
         }
      }

      return ☃;
   }
}
