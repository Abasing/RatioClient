import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class eo extends MessageToByteEncoder<ff> {
   private static final Logger a = LogManager.getLogger();
   private static final Marker b = MarkerManager.getMarker("PACKET_SENT", ek.b);
   private final fg c;

   public eo(fg var1) {
      this.c = ☃;
   }

   protected void a(ChannelHandlerContext var1, ff var2, ByteBuf var3) throws Exception {
      Integer ☃ = ((el)☃.channel().attr(ek.c).get()).a(this.c, ☃);
      if (a.isDebugEnabled()) {
         a.debug(b, "OUT: [{}:{}] {}", new Object[]{☃.channel().attr(ek.c).get(), ☃, ☃.getClass().getName()});
      }

      if (☃ == null) {
         throw new IOException("Can't serialize unregistered packet");
      } else {
         em ☃x = new em(☃);
         ☃x.b(☃);

         try {
            if (☃ instanceof fp) {
               ☃ = ☃;
            }

            ☃.b(☃x);
         } catch (Throwable var7) {
            a.error(var7);
         }
      }
   }
}
