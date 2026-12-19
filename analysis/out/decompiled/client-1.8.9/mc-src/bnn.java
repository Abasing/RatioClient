import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnn implements bng {
   private static final Logger a = LogManager.getLogger();
   private static final Joiner b = Joiner.on(", ");
   private final Map<String, bnb> c = Maps.newHashMap();
   private final List<bnj> d = Lists.newArrayList();
   private final Set<String> e = Sets.newLinkedHashSet();
   private final bny f;

   public bnn(bny var1) {
      this.f = ☃;
   }

   public void a(bnk var1) {
      for (String ☃ : ☃.c()) {
         this.e.add(☃);
         bnb ☃x = this.c.get(☃);
         if (☃x == null) {
            ☃x = new bnb(this.f);
            this.c.put(☃, ☃x);
         }

         ☃x.a(☃);
      }
   }

   @Override
   public Set<String> a() {
      return this.e;
   }

   @Override
   public bnh a(jy var1) throws IOException {
      bni ☃ = this.c.get(☃.b());
      if (☃ != null) {
         return ☃.a(☃);
      } else {
         throw new FileNotFoundException(☃.toString());
      }
   }

   @Override
   public List<bnh> b(jy var1) throws IOException {
      bni ☃ = this.c.get(☃.b());
      if (☃ != null) {
         return ☃.b(☃);
      } else {
         throw new FileNotFoundException(☃.toString());
      }
   }

   private void b() {
      this.c.clear();
      this.e.clear();
   }

   @Override
   public void a(List<bnk> var1) {
      this.b();
      a.info("Reloading ResourceManager: " + b.join(Iterables.transform(☃, new Function<bnk, String>() {
         public String a(bnk var1) {
            return ☃.b();
         }
      })));

      for (bnk ☃ : ☃) {
         this.a(☃);
      }

      this.c();
   }

   @Override
   public void a(bnj var1) {
      this.d.add(☃);
      ☃.a(this);
   }

   private void c() {
      for (bnj ☃ : this.d) {
         ☃.a(this);
      }
   }
}
