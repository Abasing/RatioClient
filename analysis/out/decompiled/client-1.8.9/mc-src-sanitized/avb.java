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
      if (snowman != 0) {
         avb snowman = b.a(snowman);
         if (snowman != null) {
            snowman.i++;
         }
      }
   }

   public static void a(int var0, boolean var1) {
      if (snowman != 0) {
         avb snowman = b.a(snowman);
         if (snowman != null) {
            snowman.h = snowman;
         }
      }
   }

   public static void a() {
      for (avb snowman : a) {
         snowman.j();
      }
   }

   public static void b() {
      b.c();

      for (avb snowman : a) {
         b.a(snowman.g, snowman);
      }
   }

   public static Set<String> c() {
      return c;
   }

   public avb(String var1, int var2, String var3) {
      this.d = snowman;
      this.g = snowman;
      this.e = snowman;
      this.f = snowman;
      a.add(this);
      b.a(snowman, this);
      c.add(snowman);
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
      this.g = snowman;
   }

   public int a(avb var1) {
      int snowman = bnq.a(this.f).compareTo(bnq.a(snowman.f));
      if (snowman == 0) {
         snowman = bnq.a(this.d).compareTo(bnq.a(snowman.d));
      }

      return snowman;
   }
}
