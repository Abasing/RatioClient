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
         return snowman == null ? "<NULL>" : snowman.a();
      }
   };
   private final afh c;
   private final ImmutableList<amo> d;
   private final ImmutableList<alz> e;

   public ama(afh var1, amo... var2) {
      this.c = snowman;
      Arrays.sort(snowman, new Comparator<amo>() {
         public int a(amo var1, amo var2x) {
            return snowman.a().compareTo(var2x.a());
         }
      });
      this.d = ImmutableList.copyOf(snowman);
      Map<Map<amo, Comparable>, ama.a> snowman = Maps.newLinkedHashMap();
      List<ama.a> snowmanx = Lists.newArrayList();

      for (List<Comparable> snowmanxx : cm.a(this.e())) {
         Map<amo, Comparable> snowmanxxx = cw.b(this.d, snowmanxx);
         ama.a snowmanxxxx = new ama.a(snowman, ImmutableMap.copyOf(snowmanxxx));
         snowman.put(snowmanxxx, snowmanxxxx);
         snowmanx.add(snowmanxxxx);
      }

      for (ama.a snowmanxx : snowmanx) {
         snowmanxx.a(snowman);
      }

      this.e = ImmutableList.copyOf(snowmanx);
   }

   public ImmutableList<alz> a() {
      return this.e;
   }

   private List<Iterable<Comparable>> e() {
      List<Iterable<Comparable>> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < this.d.size(); snowmanx++) {
         snowman.add(((amo)this.d.get(snowmanx)).c());
      }

      return snowman;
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
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public Collection<amo> a() {
         return Collections.unmodifiableCollection(this.b.keySet());
      }

      @Override
      public <T extends Comparable<T>> T b(amo<T> var1) {
         if (!this.b.containsKey(snowman)) {
            throw new IllegalArgumentException("Cannot get property " + snowman + " as it does not exist in " + this.a.P());
         } else {
            return snowman.b().cast(this.b.get(snowman));
         }
      }

      @Override
      public <T extends Comparable<T>, V extends T> alz a(amo<T> var1, V var2) {
         if (!this.b.containsKey(snowman)) {
            throw new IllegalArgumentException("Cannot set property " + snowman + " as it does not exist in " + this.a.P());
         } else if (!snowman.c().contains(snowman)) {
            throw new IllegalArgumentException("Cannot set property " + snowman + " to " + snowman + " on block " + afh.c.c(this.a) + ", it is not an allowed value");
         } else {
            return (alz)(this.b.get(snowman) == snowman ? this : (alz)this.c.get(snowman, snowman));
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
         return this == snowman;
      }

      @Override
      public int hashCode() {
         return this.b.hashCode();
      }

      public void a(Map<Map<amo, Comparable>, ama.a> var1) {
         if (this.c != null) {
            throw new IllegalStateException();
         } else {
            Table<amo, Comparable, alz> snowman = HashBasedTable.create();

            for (amo<? extends Comparable> snowmanx : this.b.keySet()) {
               for (Comparable snowmanxx : snowmanx.c()) {
                  if (snowmanxx != this.b.get(snowmanx)) {
                     snowman.put(snowmanx, snowmanxx, snowman.get(this.b(snowmanx, snowmanxx)));
                  }
               }
            }

            this.c = ImmutableTable.copyOf(snowman);
         }
      }

      private Map<amo, Comparable> b(amo var1, Comparable var2) {
         Map<amo, Comparable> snowman = Maps.newHashMap(this.b);
         snowman.put(snowman, snowman);
         return snowman;
      }
   }
}
