import com.google.common.base.Charsets;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bdg {
   private static final Splitter a = Splitter.on('\u0000').limit(6);
   private static final Logger b = LogManager.getLogger();
   private final List<ek> c = Collections.synchronizedList(Lists.newArrayList());

   public void a(final bde var1) throws UnknownHostException {
      bdd snowman = bdd.a(snowman.b);
      final ek snowmanx = ek.a(InetAddress.getByName(snowman.a()), snowman.b(), false);
      this.c.add(snowmanx);
      snowman.d = "Pinging...";
      snowman.e = -1L;
      snowman.i = null;
      snowmanx.a(new jp() {
         private boolean d = false;
         private boolean e = false;
         private long f = 0L;

         @Override
         public void a(jr var1x) {
            if (this.e) {
               snowman.a(new fa("Received unrequested status"));
            } else {
               this.e = true;
               js snowmanxx = snowman.a();
               if (snowmanxx.a() != null) {
                  snowman.d = snowmanxx.a().d();
               } else {
                  snowman.d = "";
               }

               if (snowmanxx.c() != null) {
                  snowman.g = snowmanxx.c().a();
                  snowman.f = snowmanxx.c().b();
               } else {
                  snowman.g = "Old";
                  snowman.f = 0;
               }

               if (snowmanxx.b() != null) {
                  snowman.c = a.h + "" + snowmanxx.b().b() + "" + a.i + "/" + a.h + snowmanxx.b().a();
                  if (ArrayUtils.isNotEmpty(snowmanxx.b().c())) {
                     StringBuilder snowmanx = new StringBuilder();

                     for (GameProfile snowmanxx : snowmanxx.b().c()) {
                        if (snowmanx.length() > 0) {
                           snowmanx.append("\n");
                        }

                        snowmanx.append(snowmanxx.getName());
                     }

                     if (snowmanxx.b().c().length < snowmanxx.b().b()) {
                        if (snowmanx.length() > 0) {
                           snowmanx.append("\n");
                        }

                        snowmanx.append("... and ").append(snowmanxx.b().b() - snowmanxx.b().c().length).append(" more ...");
                     }

                     snowman.i = snowmanx.toString();
                  }
               } else {
                  snowman.c = a.i + "???";
               }

               if (snowmanxx.d() != null) {
                  String snowmanx = snowmanxx.d();
                  if (snowmanx.startsWith("data:image/png;base64,")) {
                     snowman.a(snowmanx.substring("data:image/png;base64,".length()));
                  } else {
                     bdg.b.error("Invalid server icon (unknown format)");
                  }
               } else {
                  snowman.a(null);
               }

               this.f = ave.J();
               snowman.a(new ju(this.f));
               this.d = true;
            }
         }

         @Override
         public void a(jq var1x) {
            long snowmanxx = this.f;
            long snowmanx = ave.J();
            snowman.e = snowmanx - snowmanxx;
            snowman.a(new fa("Finished"));
         }

         @Override
         public void a(eu var1x) {
            if (!this.d) {
               bdg.b.error("Can't ping " + snowman.b + ": " + snowman.c());
               snowman.d = a.e + "Can't connect to server.";
               snowman.c = "";
               bdg.this.b(snowman);
            }
         }
      });

      try {
         snowmanx.a(new jc(47, snowman.a(), snowman.b(), el.c));
         snowmanx.a(new jv());
      } catch (Throwable var5) {
         b.error(var5);
      }
   }

   private void b(final bde var1) {
      final bdd snowman = bdd.a(snowman.b);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)ek.d.c())).handler(new ChannelInitializer<Channel>() {
         protected void initChannel(Channel var1x) throws Exception {
            try {
               snowman.config().setOption(ChannelOption.TCP_NODELAY, true);
            } catch (ChannelException var3) {
            }

            snowman.pipeline().addLast(new ChannelHandler[]{new SimpleChannelInboundHandler<ByteBuf>() {
               public void channelActive(ChannelHandlerContext var1x) throws Exception {
                  super.channelActive(snowman);
                  ByteBuf snowmanx = Unpooled.buffer();

                  try {
                     snowmanx.writeByte(254);
                     snowmanx.writeByte(1);
                     snowmanx.writeByte(250);
                     char[] snowmanx = "MC|PingHost".toCharArray();
                     snowmanx.writeShort(snowmanx.length);

                     for (char snowmanxx : snowmanx) {
                        snowmanx.writeChar(snowmanxx);
                     }

                     snowmanx.writeShort(7 + 2 * snowman.a().length());
                     snowmanx.writeByte(127);
                     snowmanx = snowman.a().toCharArray();
                     snowmanx.writeShort(snowmanx.length);

                     for (char snowmanxx : snowmanx) {
                        snowmanx.writeChar(snowmanxx);
                     }

                     snowmanx.writeInt(snowman.b());
                     snowman.channel().writeAndFlush(snowmanx).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
                  } finally {
                     snowmanx.release();
                  }
               }

               protected void a(ChannelHandlerContext var1x, ByteBuf var2x) throws Exception {
                  short snowmanx = snowman.readUnsignedByte();
                  if (snowmanx == 255) {
                     String snowmanx = new String(snowman.readBytes(snowman.readShort() * 2).array(), Charsets.UTF_16BE);
                     String[] snowmanxx = (String[])Iterables.toArray(bdg.a.split(snowmanx), String.class);
                     if ("§1".equals(snowmanxx[0])) {
                        int snowmanxxx = ns.a(snowmanxx[1], 0);
                        String snowmanxxxx = snowmanxx[2];
                        String snowmanxxxxx = snowmanxx[3];
                        int snowmanxxxxxx = ns.a(snowmanxx[4], -1);
                        int snowmanxxxxxxx = ns.a(snowmanxx[5], -1);
                        snowman.f = -1;
                        snowman.g = snowmanxxxx;
                        snowman.d = snowmanxxxxx;
                        snowman.c = a.h + "" + snowmanxxxxxx + "" + a.i + "/" + a.h + snowmanxxxxxxx;
                     }
                  }

                  snowman.close();
               }

               public void exceptionCaught(ChannelHandlerContext var1x, Throwable var2x) throws Exception {
                  snowman.close();
               }
            }});
         }
      })).channel(NioSocketChannel.class)).connect(snowman.a(), snowman.b());
   }

   public void a() {
      synchronized (this.c) {
         Iterator<ek> snowman = this.c.iterator();

         while (snowman.hasNext()) {
            ek snowmanx = snowman.next();
            if (snowmanx.g()) {
               snowmanx.a();
            } else {
               snowman.remove();
               snowmanx.l();
            }
         }
      }
   }

   public void b() {
      synchronized (this.c) {
         Iterator<ek> snowman = this.c.iterator();

         while (snowman.hasNext()) {
            ek snowmanx = snowman.next();
            if (snowmanx.g()) {
               snowman.remove();
               snowmanx.a(new fa("Cancelled"));
            }
         }
      }
   }
}
