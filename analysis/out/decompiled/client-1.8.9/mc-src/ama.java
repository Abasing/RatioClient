import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ama {
   private static final Joiner a = Joiner.on(", ");
   private static final Function<amo, String> b = new Function<amo, String>() {
      public String a(amo var1) {
         return ☃ == null ? "<NULL>" : ☃.a();
      }
   };
   private final afh c;
   private final ImmutableList<amo> d;
   private final ImmutableList<alz> e;

   public ama(afh var1, amo... var2) {
      this.c = ☃;
      Arrays.sort(☃, new Comparator<amo>() {
         public int a(amo var1, amo var2x) {
            return ☃.a().compareTo(var2x.a());
         }
      });
      this.d = ImmutableList.copyOf(☃);
      Map<Map<amo, Comparable>, ama.a> ☃ = Maps.newLinkedHashMap();
      List<ama.a> ☃x = Lists.newArrayList();

      for (List<Comparable> ☃xx : cm.a(this.e())) {
         Map<amo, Comparable> ☃xxx = cw.b(this.d, ☃xx);
         ama.a ☃xxxx = new ama.a(☃, ImmutableMap.copyOf(☃xxx));
         ☃.put(☃xxx, ☃xxxx);
         ☃x.add(☃xxxx);
      }

      for (ama.a ☃xx : ☃x) {
         ☃xx.a(☃);
      }

      this.e = ImmutableList.copyOf(☃x);
   }

   public ImmutableList<alz> a() {
      return this.e;
   }

   private List<Iterable<Comparable>> e() {
      List<Iterable<Comparable>> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < this.d.size(); ☃x++) {
         ☃.add(((amo)this.d.get(☃x)).c());
      }

      return ☃;
   }

   public alz b() {
      return (alz)this.e.get(0);
   }

   public afh c() {
      return this.c;
   }

   public Collection<amo> d() {
      return this.d;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("block", afh.c.c(this.c)).add("properties", Iterables.transform(this.d, b)).toString();
   }

   static class a extends aly {
      private final afh a;
      private final ImmutableMap<amo, Comparable> b;
      private ImmutableTable<amo, Comparable, alz> c;

      private a(afh var1, ImmutableMap<amo, Comparable> var2) {
         this.a = ☃;
         this.b = ☃;
      }

      @Override
      public Collection<amo> a() {
         return Collections.unmodifiableCollection(this.b.keySet());
      }

      @Override
      public <T extends Comparable<T>> T b(amo<T> var1) {
         if (!this.b.containsKey(☃)) {
            throw new IllegalArgumentException("Cannot get property " + ☃ + " as it does not exist in " + this.a.P());
         } else {
            return ☃.b().cast(this.b.get(☃));
         }
      }

      @Override
      public <T extends Comparable<T>, V extends T> alz a(amo<T> var1, V var2) {
         if (!this.b.containsKey(☃)) {
            throw new IllegalArgumentException("Cannot set property " + ☃ + " as it does not exist in " + this.a.P());
         } else if (!☃.c().contains(☃)) {
            throw new IllegalArgumentException("Cannot set property " + ☃ + " to " + ☃ + " on block " + afh.c.c(this.a) + ", it is not an allowed value");
         } else {
            return (alz)(this.b.get(☃) == ☃ ? this : (alz)this.c.get(☃, ☃));
         }
      }

      @Override
      public ImmutableMap<amo, Comparable> b() {
         return this.b;
      }

      @Override
      public afh c() {
         return this.a;
      }

      @Override
      public boolean equals(Object var1) {
         return this == ☃;
      }

      @Override
      public int hashCode() {
         return this.b.hashCode();
      }

      public void a(Map<Map<amo, Comparable>, ama.a> var1) {
         if (this.c != null) {
            throw new IllegalStateException();
         } else {
            Table<amo, Comparable, alz> ☃ = HashBasedTable.create();

            for (amo<? extends Comparable> ☃x : this.b.keySet()) {
               for (Comparable ☃xx : ☃x.c()) {
                  if (☃xx != this.b.get(☃x)) {
                     ☃.put(☃x, ☃xx, ☃.get(this.b(☃x, ☃xx)));
                  }
               }
            }

            this.c = ImmutableTable.copyOf(☃);
         }
      }

      private Map<amo, Comparable> b(amo var1, Comparable var2) {
         Map<amo, Comparable> ☃ = Maps.newHashMap(this.b);
         ☃.put(☃, ☃);
         return ☃;
      }
   }
}
