import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class qi extends qf {
   private final Set<qc> e = Sets.newHashSet();
   protected final Map<String, qc> d = new nk<>();

   public qh e(qb var1) {
      return (qh)super.a(☃);
   }

   public qh b(String var1) {
      qc ☃ = super.a(☃);
      if (☃ == null) {
         ☃ = this.d.get(☃);
      }

      return (qh)☃;
   }

   @Override
   public qc b(qb var1) {
      qc ☃ = super.b(☃);
      if (☃ instanceof qj && ((qj)☃).g() != null) {
         this.d.put(((qj)☃).g(), ☃);
      }

      return ☃;
   }

   @Override
   protected qc c(qb var1) {
      return new qh(this, ☃);
   }

   @Override
   public void a(qc var1) {
      if (☃.a().c()) {
         this.e.add(☃);
      }

      for (qb ☃ : this.c.get(☃.a())) {
         qh ☃x = this.e(☃);
         if (☃x != null) {
            ☃x.f();
         }
      }
   }

   public Set<qc> b() {
      return this.e;
   }

   public Collection<qc> c() {
      Set<qc> ☃ = Sets.newHashSet();

      for (qc ☃x : this.a()) {
         if (☃x.a().c()) {
            ☃.add(☃x);
         }
      }

      return ☃;
   }
}
