public class fc extends IllegalArgumentException {
   public fc(fb var1, String var2) {
      super(String.format("Error parsing: %s: %s", snowman, snowman));
   }

   public fc(fb var1, int var2) {
      super(String.format("Invalid index %d requested for %s", snowman, snowman));
   }

   public fc(fb var1, Throwable var2) {
      super(String.format("Error while parsing: %s", snowman), snowman);
   }
}
