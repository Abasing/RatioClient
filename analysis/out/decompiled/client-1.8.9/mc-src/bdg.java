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
      bdd ☃ = bdd.a(☃.b);
      final ek ☃x = ek.a(InetAddress.getByName(☃.a()), ☃.b(), false);
      this.c.add(☃x);
      ☃.d = "Pinging...";
      ☃.e = -1L;
      ☃.i = null;
      ☃x.a(new jp() {
         private boolean d = false;
         private boolean e = false;
         private long f = 0L;

         @Override
         public void a(jr var1x) {
            if (this.e) {
               ☃.a(new fa("Received unrequested status"));
            } else {
               this.e = true;
               js ☃xx = ☃.a();
               if (☃xx.a() != null) {
                  ☃.d = ☃xx.a().d();
               } else {
                  ☃.d = "";
               }

               if (☃xx.c() != null) {
                  ☃.g = ☃xx.c().a();
                  ☃.f = ☃xx.c().b();
               } else {
                  ☃.g = "Old";
                  ☃.f = 0;
               }

               if (☃xx.b() != null) {
                  ☃.c = a.h + "" + ☃xx.b().b() + "" + a.i + "/" + a.h + ☃xx.b().a();
                  if (ArrayUtils.isNotEmpty(☃xx.b().c())) {
                     StringBuilder ☃x = new StringBuilder();

                     for (GameProfile ☃xx : ☃xx.b().c()) {
                        if (☃x.length() > 0) {
                           ☃x.append("\n");
                        }

                        ☃x.append(☃xx.getName());
                     }

                     if (☃xx.b().c().length < ☃xx.b().b()) {
                        if (☃x.length() > 0) {
                           ☃x.append("\n");
                        }

                        ☃x.append("... and ").append(☃xx.b().b() - ☃xx.b().c().length).append(" more ...");
                     }

                     ☃.i = ☃x.toString();
                  }
               } else {
                  ☃.c = a.i + "???";
               }

               if (☃xx.d() != null) {
                  String ☃x = ☃xx.d();
                  if (☃x.startsWith("data:image/png;base64,")) {
                     ☃.a(☃x.substring("data:image/png;base64,".length()));
                  } else {
                     bdg.b.error("Invalid server icon (unknown format)");
                  }
               } else {
                  ☃.a(null);
               }

               this.f = ave.J();
               ☃.a(new ju(this.f));
               this.d = true;
            }
         }

         @Override
         public void a(jq var1x) {
            long ☃xx = this.f;
            long ☃x = ave.J();
            ☃.e = ☃x - ☃xx;
            ☃.a(new fa("Finished"));
         }

         @Override
         public void a(eu var1x) {
            if (!this.d) {
               bdg.b.error("Can't ping " + ☃.b + ": " + ☃.c());
               ☃.d = a.e + "Can't connect to server.";
               ☃.c = "";
               bdg.this.b(☃);
            }
         }
      });

      try {
         ☃x.a(new jc(47, ☃.a(), ☃.b(), el.c));
         ☃x.a(new jv());
      } catch (Throwable var5) {
         b.error(var5);
      }
   }

   private void b(final bde var1) {
      final bdd ☃ = bdd.a(☃.b);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)ek.d.c())).handler(new ChannelInitializer<Channel>() {
         protected void initChannel(Channel var1x) throws Exception {
            try {
               ☃.config().setOption(ChannelOption.TCP_NODELAY, true);
            } catch (ChannelException var3) {
            }

            ☃.pipeline().addLast(new ChannelHandler[]{new SimpleChannelInboundHandler<ByteBuf>() {
               public void channelActive(ChannelHandlerContext var1x) throws Exception {
                  super.channelActive(☃);
                  ByteBuf ☃x = Unpooled.buffer();

                  try {
                     ☃x.writeByte(254);
                     ☃x.writeByte(1);
                     ☃x.writeByte(250);
                     char[] ☃x = "MC|PingHost".toCharArray();
                     ☃x.writeShort(☃x.length);

                     for (char ☃xx : ☃x) {
                        ☃x.writeChar(☃xx);
                     }

                     ☃x.writeShort(7 + 2 * ☃.a().length());
                     ☃x.writeByte(127);
                     ☃x = ☃.a().toCharArray();
                     ☃x.writeShort(☃x.length);

                     for (char ☃xx : ☃x) {
                        ☃x.writeChar(☃xx);
                     }

                     ☃x.writeInt(☃.b());
                     ☃.channel().writeAndFlush(☃x).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
                  } finally {
                     ☃x.release();
                  }
               }

               protected void a(ChannelHandlerContext var1x, ByteBuf var2x) throws Exception {
                  short ☃x = ☃.readUnsignedByte();
                  if (☃x == 255) {
                     String ☃x = new String(☃.readBytes(☃.readShort() * 2).array(), Charsets.UTF_16BE);
                     String[] ☃xx = (String[])Iterables.toArray(bdg.a.split(☃x), String.class);
                     if ("§1".equals(☃xx[0])) {
                        int ☃xxx = ns.a(☃xx[1], 0);
                        String ☃xxxx = ☃xx[2];
                        String ☃xxxxx = ☃xx[3];
                        int ☃xxxxxx = ns.a(☃xx[4], -1);
                        int ☃xxxxxxx = ns.a(☃xx[5], -1);
                        ☃.f = -1;
                        ☃.g = ☃xxxx;
                        ☃.d = ☃xxxxx;
                        ☃.c = a.h + "" + ☃xxxxxx + "" + a.i + "/" + a.h + ☃xxxxxxx;
                     }
                  }

                  ☃.close();
               }

               public void exceptionCaught(ChannelHandlerContext var1x, Throwable var2x) throws Exception {
                  ☃.close();
               }
            }});
         }
      })).channel(NioSocketChannel.class)).connect(☃.a(), ☃.b());
   }

   public void a() {
      synchronized (this.c) {
         Iterator<ek> ☃ = this.c.iterator();

         while (☃.hasNext()) {
            ek ☃x = ☃.next();
            if (☃x.g()) {
               ☃x.a();
            } else {
               ☃.remove();
               ☃x.l();
            }
         }
      }
   }

   public void b() {
      synchronized (this.c) {
         Iterator<ek> ☃ = this.c.iterator();

         while (☃.hasNext()) {
            ek ☃x = ☃.next();
            if (☃x.g()) {
               ☃.remove();
               ☃x.a(new fa("Cancelled"));
            }
         }
      }
   }
}
