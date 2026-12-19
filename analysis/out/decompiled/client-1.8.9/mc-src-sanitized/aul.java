import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;

public class aul extends auq {
   private final auo a;
   private final String b;
   private final Set<String> c = Sets.newHashSet();
   private String d;
   private String e = "";
   private String f = "";
   private boolean g = true;
   private boolean h = true;
   private auq.a i = auq.a.a;
   private auq.a j = auq.a.a;
   private a k = a.v;

   public aul(auo var1, String var2) {
      this.a = snowman;
      this.b = snowman;
      this.d = snowman;
   }

   @Override
   public String b() {
      return this.b;
   }

   public String c() {
      return this.d;
   }

   public void a(String var1) {
      if (snowman == null) {
         throw new IllegalArgumentException("Name cannot be null");
      } else {
         this.d = snowman;
         this.a.b(this);
      }
   }

   @Override
   public Collection<String> d() {
      return this.c;
   }

   public String e() {
      return this.e;
   }

   public void b(String var1) {
      if (snowman == null) {
         throw new IllegalArgumentException("Prefix cannot be null");
      } else {
         this.e = snowman;
         this.a.b(this);
      }
   }

   public String f() {
      return this.f;
   }

   public void c(String var1) {
      this.f = snowman;
      this.a.b(this);
   }

   @Override
   public String d(String var1) {
      return this.e() + snowman + this.f();
   }

   public static String a(auq var0, String var1) {
      return snowman == null ? snowman : snowman.d(snowman);
   }

   @Override
   public boolean g() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = snowman;
      this.a.b(this);
   }

   @Override
   public boolean h() {
      return this.h;
   }

   public void b(boolean var1) {
      this.h = snowman;
      this.a.b(this);
   }

   @Override
   public auq.a i() {
      return this.i;
   }

   @Override
   public auq.a j() {
      return this.j;
   }

   public void a(auq.a var1) {
      this.i = snowman;
      this.a.b(this);
   }

   public void b(auq.a var1) {
      this.j = snowman;
      this.a.b(this);
   }

   public int k() {
      int snowman = 0;
      if (this.g()) {
         snowman |= 1;
      }

      if (this.h()) {
         snowman |= 2;
      }

      return snowman;
   }

   public void a(int var1) {
      this.a((snowman & 1) > 0);
      this.b((snowman & 2) > 0);
   }

   public void a(a var1) {
      this.k = snowman;
   }

   public a l() {
      return this.k;
   }
}
