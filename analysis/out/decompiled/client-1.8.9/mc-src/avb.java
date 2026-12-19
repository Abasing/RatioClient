import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;

public class avb implements Comparable<avb> {
   private static final List<avb> a = Lists.newArrayList();
   private static final nm<avb> b = new nm<>();
   private static final Set<String> c = Sets.newHashSet();
   private final String d;
   private final int e;
   private final String f;
   private int g;
   private boolean h;
   private int i;

   public static void a(int var0) {
      if (☃ != 0) {
         avb ☃ = b.a(☃);
         if (☃ != null) {
            ☃.i++;
         }
      }
   }

   public static void a(int var0, boolean var1) {
      if (☃ != 0) {
         avb ☃ = b.a(☃);
         if (☃ != null) {
            ☃.h = ☃;
         }
      }
   }

   public static void a() {
      for (avb ☃ : a) {
         ☃.j();
      }
   }

   public static void b() {
      b.c();

      for (avb ☃ : a) {
         b.a(☃.g, ☃);
      }
   }

   public static Set<String> c() {
      return c;
   }

   public avb(String var1, int var2, String var3) {
      this.d = ☃;
      this.g = ☃;
      this.e = ☃;
      this.f = ☃;
      a.add(this);
      b.a(☃, this);
      c.add(☃);
   }

   public boolean d() {
      return this.h;
   }

   public String e() {
      return this.f;
   }

   public boolean f() {
      if (this.i == 0) {
         return false;
      } else {
         this.i--;
         return true;
      }
   }

   private void j() {
      this.i = 0;
      this.h = false;
   }

   public String g() {
      return this.d;
   }

   public int h() {
      return this.e;
   }

   public int i() {
      return this.g;
   }

   public void b(int var1) {
      this.g = ☃;
   }

   public int a(avb var1) {
      int ☃ = bnq.a(this.f).compareTo(bnq.a(☃.f));
      if (☃ == 0) {
         ☃ = bnq.a(this.d).compareTo(bnq.a(☃.d));
      }

      return ☃;
   }
}
