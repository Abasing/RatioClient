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
      this.a = snowman;
      this.b = snowman;
      this.f = snowman.b();

      for (int snowman = 0; snowman < 3; snowman++) {
         this.c.put(snowman, Sets.newHashSet());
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
      if (snowman != this.b()) {
         this.f = snowman;
         this.f();
      }
   }

   @Override
   public Collection<qd> a(int var1) {
      return this.c.get(snowman);
   }

   @Override
   public Collection<qd> c() {
      Set<qd> snowman = Sets.newHashSet();

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         snowman.addAll(this.a(snowmanx));
      }

      return snowman;
   }

   @Override
   public qd a(UUID var1) {
      return this.e.get(snowman);
   }

   @Override
   public boolean a(qd var1) {
      return this.e.get(snowman.a()) != null;
   }

   @Override
   public void b(qd var1) {
      if (this.a(snowman.a()) != null) {
         throw new IllegalArgumentException("Modifier is already applied on this attribute!");
      } else {
         Set<qd> snowman = this.d.get(snowman.b());
         if (snowman == null) {
            snowman = Sets.newHashSet();
            this.d.put(snowman.b(), snowman);
         }

         this.c.get(snowman.c()).add(snowman);
         snowman.add(snowman);
         this.e.put(snowman.a(), snowman);
         this.f();
      }
   }

   protected void f() {
      this.g = true;
      this.a.a(this);
   }

   @Override
   public void c(qd var1) {
      for (int snowman = 0; snowman < 3; snowman++) {
         Set<qd> snowmanx = this.c.get(snowman);
         snowmanx.remove(snowman);
      }

      Set<qd> snowman = this.d.get(snowman.b());
      if (snowman != null) {
         snowman.remove(snowman);
         if (snowman.isEmpty()) {
            this.d.remove(snowman.b());
         }
      }

      this.e.remove(snowman.a());
      this.f();
   }

   @Override
   public void d() {
      Collection<qd> snowman = this.c();
      if (snowman != null) {
         for (qd snowmanx : Lists.newArrayList(snowman)) {
            this.c(snowmanx);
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
      double snowman = this.b();

      for (qd snowmanx : this.b(0)) {
         snowman += snowmanx.d();
      }

      double snowmanx = snowman;

      for (qd snowmanxx : this.b(1)) {
         snowmanx += snowman * snowmanxx.d();
      }

      for (qd snowmanxx : this.b(2)) {
         snowmanx *= 1.0 + snowmanxx.d();
      }

      return this.b.a(snowmanx);
   }

   private Collection<qd> b(int var1) {
      Set<qd> snowman = Sets.newHashSet(this.a(snowman));

      for (qb snowmanx = this.b.d(); snowmanx != null; snowmanx = snowmanx.d()) {
         qc snowmanxx = this.a.a(snowmanx);
         if (snowmanxx != null) {
            snowman.addAll(snowmanxx.a(snowman));
         }
      }

      return snowman;
   }
}
