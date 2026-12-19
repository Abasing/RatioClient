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
      this.a = snowman;
   }

   public <T> void a(int var1, T var2) {
      Integer snowman = c.get(snowman.getClass());
      if (snowman == null) {
         throw new IllegalArgumentException("Unknown data type: " + snowman.getClass());
      } else if (snowman > 31) {
         throw new IllegalArgumentException("Data value id is too big with " + snowman + "! (Max is " + 31 + ")");
      } else if (this.d.containsKey(snowman)) {
         throw new IllegalArgumentException("Duplicate id value for " + snowman + "!");
      } else {
         pz.a snowmanx = new pz.a(snowman, snowman, snowman);
         this.f.writeLock().lock();
         this.d.put(snowman, snowmanx);
         this.f.writeLock().unlock();
         this.b = false;
      }
   }

   public void a(int var1, int var2) {
      pz.a snowman = new pz.a(snowman, snowman, null);
      this.f.writeLock().lock();
      this.d.put(snowman, snowman);
      this.f.writeLock().unlock();
      this.b = false;
   }

   public byte a(int var1) {
      return (Byte)this.j(snowman).b();
   }

   public short b(int var1) {
      return (Short)this.j(snowman).b();
   }

   public int c(int var1) {
      return (Integer)this.j(snowman).b();
   }

   public float d(int var1) {
      return (Float)this.j(snowman).b();
   }

   public String e(int var1) {
      return (String)this.j(snowman).b();
   }

   public zx f(int var1) {
      return (zx)this.j(snowman).b();
   }

   private pz.a j(int var1) {
      this.f.readLock().lock();

      pz.a snowman;
      try {
         snowman = this.d.get(snowman);
      } catch (Throwable var6) {
         b snowmanx = b.a(var6, "Getting synched entity data");
         c snowmanxx = snowmanx.a("Synched entity data");
         snowmanxx.a("Data ID", snowman);
         throw new e(snowmanx);
      }

      this.f.readLock().unlock();
      return snowman;
   }

   public dc h(int var1) {
      return (dc)this.j(snowman).b();
   }

   public <T> void b(int var1, T var2) {
      pz.a snowman = this.j(snowman);
      if (ObjectUtils.notEqual(snowman, snowman.b())) {
         snowman.a(snowman);
         this.a.i(snowman);
         snowman.a(true);
         this.e = true;
      }
   }

   public void i(int var1) {
      this.j(snowman).d = true;
      this.e = true;
   }

   public boolean a() {
      return this.e;
   }

   public static void a(List<pz.a> var0, em var1) throws IOException {
      if (snowman != null) {
         for (pz.a snowman : snowman) {
            a(snowman, snowman);
         }
      }

      snowman.writeByte(127);
   }

   public List<pz.a> b() {
      List<pz.a> snowman = null;
      if (this.e) {
         this.f.readLock().lock();

         for (pz.a snowmanx : this.d.values()) {
            if (snowmanx.d()) {
               snowmanx.a(false);
               if (snowman == null) {
                  snowman = Lists.newArrayList();
               }

               snowman.add(snowmanx);
            }
         }

         this.f.readLock().unlock();
      }

      this.e = false;
      return snowman;
   }

   public void a(em var1) throws IOException {
      this.f.readLock().lock();

      for (pz.a snowman : this.d.values()) {
         a(snowman, snowman);
      }

      this.f.readLock().unlock();
      snowman.writeByte(127);
   }

   public List<pz.a> c() {
      List<pz.a> snowman = null;
      this.f.readLock().lock();

      for (pz.a snowmanx : this.d.values()) {
         if (snowman == null) {
            snowman = Lists.newArrayList();
         }

         snowman.add(snowmanx);
      }

      this.f.readLock().unlock();
      return snowman;
   }

   private static void a(em var0, pz.a var1) throws IOException {
      int snowman = (snowman.c() << 5 | snowman.a() & 31) & 0xFF;
      snowman.writeByte(snowman);
      switch (snowman.c()) {
         case 0:
            snowman.writeByte((Byte)snowman.b());
            break;
         case 1:
            snowman.writeShort((Short)snowman.b());
            break;
         case 2:
            snowman.writeInt((Integer)snowman.b());
            break;
         case 3:
            snowman.writeFloat((Float)snowman.b());
            break;
         case 4:
            snowman.a((String)snowman.b());
            break;
         case 5:
            zx snowmanx = (zx)snowman.b();
            snowman.a(snowmanx);
            break;
         case 6:
            cj snowmanxx = (cj)snowman.b();
            snowman.writeInt(snowmanxx.n());
            snowman.writeInt(snowmanxx.o());
            snowman.writeInt(snowmanxx.p());
            break;
         case 7:
            dc snowmanxxx = (dc)snowman.b();
            snowman.writeFloat(snowmanxxx.b());
            snowman.writeFloat(snowmanxxx.c());
            snowman.writeFloat(snowmanxxx.d());
      }
   }

   public static List<pz.a> b(em var0) throws IOException {
      List<pz.a> snowman = null;

      for (int snowmanx = snowman.readByte(); snowmanx != 127; snowmanx = snowman.readByte()) {
         if (snowman == null) {
            snowman = Lists.newArrayList();
         }

         int snowmanxx = (snowmanx & 224) >> 5;
         int snowmanxxx = snowmanx & 31;
         pz.a snowmanxxxx = null;
         switch (snowmanxx) {
            case 0:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.readByte());
               break;
            case 1:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.readShort());
               break;
            case 2:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.readInt());
               break;
            case 3:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.readFloat());
               break;
            case 4:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.c(32767));
               break;
            case 5:
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, snowman.i());
               break;
            case 6:
               int snowmanxxxxx = snowman.readInt();
               int snowmanxxxxxx = snowman.readInt();
               int snowmanxxxxxxx = snowman.readInt();
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, new cj(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx));
               break;
            case 7:
               float snowmanxxxxxxxx = snowman.readFloat();
               float snowmanxxxxxxxxx = snowman.readFloat();
               float snowmanxxxxxxxxxx = snowman.readFloat();
               snowmanxxxx = new pz.a(snowmanxx, snowmanxxx, new dc(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx));
         }

         snowman.add(snowmanxxxx);
      }

      return snowman;
   }

   public void a(List<pz.a> var1) {
      this.f.writeLock().lock();

      for (pz.a snowman : snowman) {
         pz.a snowmanx = this.d.get(snowman.a());
         if (snowmanx != null) {
            snowmanx.a(snowman.b());
            this.a.i(snowman.a());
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
         this.b = snowman;
         this.c = snowman;
         this.a = snowman;
         this.d = true;
      }

      public int a() {
         return this.b;
      }

      public void a(Object var1) {
         this.c = snowman;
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
         this.d = snowman;
      }
   }
}
