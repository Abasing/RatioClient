import java.util.Random;

public class ayx {
   private static final ayx a = new ayx();
   private Random b = new Random();
   private String[] c = "the elder scrolls klaatu berata niktu xyzzy bless curse light darkness fire air earth water hot dry cold wet ignite snuff embiggen twist shorten stretch fiddle destroy imbue galvanize enchant free limited range of towards inside sphere cube self other ball mental physical grow shrink demon elemental spirit animal creature beast humanoid undead fresh stale "
      .split(" ");

   private ayx() {
   }

   public static ayx a() {
      return a;
   }

   public String b() {
      int snowman = this.b.nextInt(2) + 3;
      String snowmanx = "";

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         if (snowmanxx > 0) {
            snowmanx = snowmanx + " ";
         }

         snowmanx = snowmanx + this.c[this.b.nextInt(this.c.length)];
      }

      return snowmanx;
   }

   public void a(long var1) {
      this.b.setSeed(snowman);
   }
}
