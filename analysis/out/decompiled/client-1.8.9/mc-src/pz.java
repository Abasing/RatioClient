import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.commons.lang3.ObjectUtils;

public class pz {
   private final pk a;
   private boolean b = true;
   private static final Map<Class<?>, Integer> c = Maps.newHashMap();
   private final Map<Integer, pz.a> d = Maps.newHashMap();
   private boolean e;
   private ReadWriteLock f = new ReentrantReadWriteLock();

   public pz(pk var1) {
      this.a = ☃;
   }

   public <T> void a(int var1, T var2) {
      Integer ☃ = c.get(☃.getClass());
      if (☃ == null) {
         throw new IllegalArgumentException("Unknown data type: " + ☃.getClass());
      } else if (☃ > 31) {
         throw new IllegalArgumentException("Data value id is too big with " + ☃ + "! (Max is " + 31 + ")");
      } else if (this.d.containsKey(☃)) {
         throw new IllegalArgumentException("Duplicate id value for " + ☃ + "!");
      } else {
         pz.a ☃x = new pz.a(☃, ☃, ☃);
         this.f.writeLock().lock();
         this.d.put(☃, ☃x);
         this.f.writeLock().unlock();
         this.b = false;
      }
   }

   public void a(int var1, int var2) {
      pz.a ☃ = new pz.a(☃, ☃, null);
      this.f.writeLock().lock();
      this.d.put(☃, ☃);
      this.f.writeLock().unlock();
      this.b = false;
   }

   public byte a(int var1) {
      return (Byte)this.j(☃).b();
   }

   public short b(int var1) {
      return (Short)this.j(☃).b();
   }

   public int c(int var1) {
      return (Integer)this.j(☃).b();
   }

   public float d(int var1) {
      return (Float)this.j(☃).b();
   }

   public String e(int var1) {
      return (String)this.j(☃).b();
   }

   public zx f(int var1) {
      return (zx)this.j(☃).b();
   }

   private pz.a j(int var1) {
      this.f.readLock().lock();

      pz.a ☃;
      try {
         ☃ = this.d.get(☃);
      } catch (Throwable var6) {
         b ☃x = b.a(var6, "Getting synched entity data");
         c ☃xx = ☃x.a("Synched entity data");
         ☃xx.a("Data ID", ☃);
         throw new e(☃x);
      }

      this.f.readLock().unlock();
      return ☃;
   }

   public dc h(int var1) {
      return (dc)this.j(☃).b();
   }

   public <T> void b(int var1, T var2) {
      pz.a ☃ = this.j(☃);
      if (ObjectUtils.notEqual(☃, ☃.b())) {
         ☃.a(☃);
         this.a.i(☃);
         ☃.a(true);
         this.e = true;
      }
   }

   public void i(int var1) {
      this.j(☃).d = true;
      this.e = true;
   }

   public boolean a() {
      return this.e;
   }

   public static void a(List<pz.a> var0, em var1) throws IOException {
      if (☃ != null) {
         for (pz.a ☃ : ☃) {
            a(☃, ☃);
         }
      }

      ☃.writeByte(127);
   }

   public List<pz.a> b() {
      List<pz.a> ☃ = null;
      if (this.e) {
         this.f.readLock().lock();

         for (pz.a ☃x : this.d.values()) {
            if (☃x.d()) {
               ☃x.a(false);
               if (☃ == null) {
                  ☃ = Lists.newArrayList();
               }

               ☃.add(☃x);
            }
         }

         this.f.readLock().unlock();
      }

      this.e = false;
      return ☃;
   }

   public void a(em var1) throws IOException {
      this.f.readLock().lock();

      for (pz.a ☃ : this.d.values()) {
         a(☃, ☃);
      }

      this.f.readLock().unlock();
      ☃.writeByte(127);
   }

   public List<pz.a> c() {
      List<pz.a> ☃ = null;
      this.f.readLock().lock();

      for (pz.a ☃x : this.d.values()) {
         if (☃ == null) {
            ☃ = Lists.newArrayList();
         }

         ☃.add(☃x);
      }

      this.f.readLock().unlock();
      return ☃;
   }

   private static void a(em var0, pz.a var1) throws IOException {
      int ☃ = (☃.c() << 5 | ☃.a() & 31) & 0xFF;
      ☃.writeByte(☃);
      switch (☃.c()) {
         case 0:
            ☃.writeByte((Byte)☃.b());
            break;
         case 1:
            ☃.writeShort((Short)☃.b());
            break;
         case 2:
            ☃.writeInt((Integer)☃.b());
            break;
         case 3:
            ☃.writeFloat((Float)☃.b());
            break;
         case 4:
            ☃.a((String)☃.b());
            break;
         case 5:
            zx ☃x = (zx)☃.b();
            ☃.a(☃x);
            break;
         case 6:
            cj ☃xx = (cj)☃.b();
            ☃.writeInt(☃xx.n());
            ☃.writeInt(☃xx.o());
            ☃.writeInt(☃xx.p());
            break;
         case 7:
            dc ☃xxx = (dc)☃.b();
            ☃.writeFloat(☃xxx.b());
            ☃.writeFloat(☃xxx.c());
            ☃.writeFloat(☃xxx.d());
      }
   }

   public static List<pz.a> b(em var0) throws IOException {
      List<pz.a> ☃ = null;

      for (int ☃x = ☃.readByte(); ☃x != 127; ☃x = ☃.readByte()) {
         if (☃ == null) {
            ☃ = Lists.newArrayList();
         }

         int ☃xx = (☃x & 224) >> 5;
         int ☃xxx = ☃x & 31;
         pz.a ☃xxxx = null;
         switch (☃xx) {
            case 0:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.readByte());
               break;
            case 1:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.readShort());
               break;
            case 2:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.readInt());
               break;
            case 3:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.readFloat());
               break;
            case 4:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.c(32767));
               break;
            case 5:
               ☃xxxx = new pz.a(☃xx, ☃xxx, ☃.i());
               break;
            case 6:
               int ☃xxxxx = ☃.readInt();
               int ☃xxxxxx = ☃.readInt();
               int ☃xxxxxxx = ☃.readInt();
               ☃xxxx = new pz.a(☃xx, ☃xxx, new cj(☃xxxxx, ☃xxxxxx, ☃xxxxxxx));
               break;
            case 7:
               float ☃xxxxxxxx = ☃.readFloat();
               float ☃xxxxxxxxx = ☃.readFloat();
               float ☃xxxxxxxxxx = ☃.readFloat();
               ☃xxxx = new pz.a(☃xx, ☃xxx, new dc(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx));
         }

         ☃.add(☃xxxx);
      }

      return ☃;
   }

   public void a(List<pz.a> var1) {
      this.f.writeLock().lock();

      for (pz.a ☃ : ☃) {
         pz.a ☃x = this.d.get(☃.a());
         if (☃x != null) {
            ☃x.a(☃.b());
            this.a.i(☃.a());
         }
      }

      this.f.writeLock().unlock();
      this.e = true;
   }

   public boolean d() {
      return this.b;
   }

   public void e() {
      this.e = false;
   }

   static {
      c.put(Byte.class, 0);
      c.put(Short.class, 1);
      c.put(Integer.class, 2);
      c.put(Float.class, 3);
      c.put(String.class, 4);
      c.put(zx.class, 5);
      c.put(cj.class, 6);
      c.put(dc.class, 7);
   }

   public static class a {
      private final int a;
      private final int b;
      private Object c;
      private boolean d;

      public a(int var1, int var2, Object var3) {
         this.b = ☃;
         this.c = ☃;
         this.a = ☃;
         this.d = true;
      }

      public int a() {
         return this.b;
      }

      public void a(Object var1) {
         this.c = ☃;
      }

      public Object b() {
         return this.c;
      }

      public int c() {
         return this.a;
      }

      public boolean d() {
         return this.d;
      }

      public void a(boolean var1) {
         this.d = ☃;
      }
   }
}
