import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;

public abstract class bgu implements bgy {
   protected Map<alz, bov> b = Maps.newIdentityHashMap();

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getPropertyString(Map<amo, Comparable> var1, Collection<amo<?>> var2, amo<?> var3) {
      StringBuilder var4 = new StringBuilder();

      for (Entry var6 : var1.entrySet()) {
         amo var7 = (amo)var6.getKey();
         if (!var2.contains(var7) && !var7.equals(var3)) {
            appendEntry(var7, (Comparable)var6.getValue(), var4);
            break;
         }
      }

      if (var4.length() == 0) {
         return "normal";
      } else {
         <unknown> var5;
         while (var5.hasNext()) {
            Entry var8 = (Entry)var5.next();
            amo var9 = (amo)var8.getKey();
            if (!var2.contains(var9) && !var9.equals(var3)) {
               var4.append(',');
               appendEntry(var9, (Comparable)var8.getValue(), var4);
            }
         }

         return var4.toString();
      }
   }

   public String a(Map<amo, Comparable> var1) {
      return this.getPropertyString(var1, Collections.emptyList(), null);
   }

   public Map<alz, bov> a(afh var1) {
      this.putStateModelLocations(this.b, var1);
      return this.b;
   }

   protected abstract bov a(alz var1);

   private static void appendEntry(amo var0, Comparable var1, StringBuilder var2) {
      String var3 = var0.a(var1);
      var2.append(var0.a()).append('=').append(var3);
   }

   public void putStateModelLocations(Map<alz, bov> var1, afh var2) {
      UnmodifiableIterator var3 = var2.P().a().iterator();

      while (var3.hasNext()) {
         alz var4 = (alz)var3.next();
         bov var5 = this.a(var4);
         if (var4.c().c()) {
            var5.xrayVulnerable = true;
         }

         var1.put(var4, var5);
      }
   }
}
