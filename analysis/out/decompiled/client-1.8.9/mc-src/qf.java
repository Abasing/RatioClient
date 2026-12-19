import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;

public abstract class qf {
   protected final Map<qb, qc> a = Maps.newHashMap();
   protected final Map<String, qc> b = new nk<>();
   protected final Multimap<qb, qb> c = HashMultimap.create();

   public qc a(qb var1) {
      return this.a.get(☃);
   }

   public qc a(String var1) {
      return this.b.get(☃);
   }

   public qc b(qb var1) {
      if (this.b.containsKey(☃.a())) {
         throw new IllegalArgumentException("Attribute is already registered!");
      } else {
         qc ☃ = this.c(☃);
         this.b.put(☃.a(), ☃);
         this.a.put(☃, ☃);

         for (qb ☃x = ☃.d(); ☃x != null; ☃x = ☃x.d()) {
            this.c.put(☃x, ☃);
         }

         return ☃;
      }
   }

   protected abstract qc c(qb var1);

   public Collection<qc> a() {
      return this.b.values();
   }

   public void a(qc var1) {
   }

   public void a(Multimap<String, qd> var1) {
      for (Entry<String, qd> ☃ : ☃.entries()) {
         qc ☃x = this.a(☃.getKey());
         if (☃x != null) {
            ☃x.c(☃.getValue());
         }
      }
   }

   public void b(Multimap<String, qd> var1) {
      for (Entry<String, qd> ☃ : ☃.entries()) {
         qc ☃x = this.a(☃.getKey());
         if (☃x != null) {
            ☃x.c(☃.getValue());
            ☃x.b(☃.getValue());
         }
      }
   }
}
