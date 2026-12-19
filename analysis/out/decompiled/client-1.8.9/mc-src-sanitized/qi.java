import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class qi extends qf {
   private final Set<qc> e = Sets.newHashSet();
   protected final Map<String, qc> d = new nk<>();

   public qh e(qb var1) {
      return (qh)super.a(snowman);
   }

   public qh b(String var1) {
      qc snowman = super.a(snowman);
      if (snowman == null) {
         snowman = this.d.get(snowman);
      }

      return (qh)snowman;
   }

   @Override
   public qc b(qb var1) {
      qc snowman = super.b(snowman);
      if (snowman instanceof qj && ((qj)snowman).g() != null) {
         this.d.put(((qj)snowman).g(), snowman);
      }

      return snowman;
   }

   @Override
   protected qc c(qb var1) {
      return new qh(this, snowman);
   }

   @Override
   public void a(qc var1) {
      if (snowman.a().c()) {
         this.e.add(snowman);
      }

      for (qb snowman : this.c.get(snowman.a())) {
         qh snowmanx = this.e(snowman);
         if (snowmanx != null) {
            snowmanx.f();
         }
      }
   }

   public Set<qc> b() {
      return this.e;
   }

   public Collection<qc> c() {
      Set<qc> snowman = Sets.newHashSet();

      for (qc snowmanx : this.a()) {
         if (snowmanx.a().c()) {
            snowman.add(snowmanx);
         }
      }

      return snowman;
   }
}
