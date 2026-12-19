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
      return this.a.get(snowman);
   }

   public qc a(String var1) {
      return this.b.get(snowman);
   }

   public qc b(qb var1) {
      if (this.b.containsKey(snowman.a())) {
         throw new IllegalArgumentException("Attribute is already registered!");
      } else {
         qc snowman = this.c(snowman);
         this.b.put(snowman.a(), snowman);
         this.a.put(snowman, snowman);

         for (qb snowmanx = snowman.d(); snowmanx != null; snowmanx = snowmanx.d()) {
            this.c.put(snowmanx, snowman);
         }

         return snowman;
      }
   }

   protected abstract qc c(qb var1);

   public Collection<qc> a() {
      return this.b.values();
   }

   public void a(qc var1) {
   }

   public void a(Multimap<String, qd> var1) {
      for (Entry<String, qd> snowman : snowman.entries()) {
         qc snowmanx = this.a(snowman.getKey());
         if (snowmanx != null) {
            snowmanx.c(snowman.getValue());
         }
      }
   }

   public void b(Multimap<String, qd> var1) {
      for (Entry<String, qd> snowman : snowman.entries()) {
         qc snowmanx = this.a(snowman.getKey());
         if (snowmanx != null) {
            snowmanx.c(snowman.getValue());
            snowmanx.b(snowman.getValue());
         }
      }
   }
}
