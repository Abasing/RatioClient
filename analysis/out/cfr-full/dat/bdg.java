/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  com.google.common.base.Charsets
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  el
 *  ep
 *  ff
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelException
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.SimpleChannelInboundHandler
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  io.netty.util.concurrent.GenericFutureListener
 *  jc
 *  jp
 *  jq
 *  jr
 *  js
 *  ju
 *  jv
 *  ns
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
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
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.H;
import net.badlion.a.XP;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bdg {
    private static final Splitter a = Splitter.on((char)'\u0000').limit(6);
    private static final Logger b = LogManager.getLogger();
    private final List<ek> c = Collections.synchronizedList(Lists.newArrayList());

    public void a(final bde bde2) {
        bdd bdd2 = bdd.a(bde2.b);
        InetAddress inetAddress = InetAddress.getByName(bdd2.a());
        final ek ek2 = ek.a(inetAddress, bdd2.b(), false);
        bde2.d = "Pinging...";
        bde2.i = null;
        ek2.a((ep)new jp(){
            private boolean d = false;
            private boolean e = false;
            private long f = 0L;

            public void a(jr jr2) {
                if (this.e) {
                    ek2.a((eu)((Object)new fa("Received unrequested status")));
                } else {
                    CharSequence charSequence;
                    this.e = true;
                    js js2 = jr2.a();
                    bde2.d = js2.a() != null ? js2.a().d() : "";
                    if (js2.c() != null) {
                        bde2.g = js2.c().a();
                        bde2.f = js2.c().b();
                    } else {
                        bde2.g = "Old";
                        bde2.f = 0;
                    }
                    if (js2.b() != null) {
                        bde2.c = js2.b().b() + "/" + js2.b().a();
                        if (ArrayUtils.isNotEmpty((Object[])js2.b().c())) {
                            charSequence = new StringBuilder();
                            for (GameProfile gameProfile : js2.b().c()) {
                                if (((StringBuilder)charSequence).length() > 0) {
                                    ((StringBuilder)charSequence).append("\n");
                                }
                                ((StringBuilder)charSequence).append(gameProfile.getName());
                            }
                            if (js2.b().c().length < js2.b().b()) {
                                if (((StringBuilder)charSequence).length() > 0) {
                                    ((StringBuilder)charSequence).append("\n");
                                }
                                ((StringBuilder)charSequence).append("... and ").append(js2.b().b() - js2.b().c().length).append(" more ...");
                            }
                            bde2.i = ((StringBuilder)charSequence).toString();
                        }
                    } else {
                        bde2.c = a.i + "???";
                    }
                    if (js2.d() != null) {
                        charSequence = js2.d();
                        if (((String)charSequence).startsWith("data:image/png;base64,")) {
                            bde2.a(((String)charSequence).substring("data:image/png;base64,".length()));
                        } else {
                            b.error("Invalid server icon (unknown format)");
                        }
                    } else {
                        bde2.a((String)null);
                    }
                    this.f = ave.J();
                    ek2.a((ff)new ju(this.f));
                    this.d = true;
                }
            }

            public void a(jq jq2) {
                long l2 = this.f;
                long l3 = ave.J();
                bde2.e = l3 - l2;
                ek2.a((eu)((Object)new fa("Finished")));
            }

            public void a(eu eu2) {
                if (!this.d) {
                    b.error("Can't ping " + bde2.b + ": " + eu2.c());
                    bde2.d = a.e + "Can't connect to server.";
                    bde2.c = "";
                    bde2.e = -1L;
                    bdg.this.b(bde2);
                } else if (bde2.e == -2L) {
                    bde2.e = -1L;
                }
            }
        });
        this.c.add(ek2);
        try {
            ek2.a((ff)new jc(47, bdd2.a(), bdd2.b(), el.c));
            ek2.a((ff)new jv());
        }
        catch (Throwable throwable) {
            b.error((Object)throwable);
        }
        XP.a a2 = XP.eQ(bde2.b);
        bde2.bacEnabled = a2.isEnabled();
        bde2.bacName = a2.getServerName();
        H.a(bde2, a2);
    }

    private void b(final bde bde2) {
        final bdd bdd2 = bdd.a(bde2.b);
        Bootstrap bootstrap = (Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)ek.d.c())).handler((ChannelHandler)new ChannelInitializer<Channel>(){

            protected void initChannel(Channel channel) {
                try {
                    channel.config().setOption(ChannelOption.TCP_NODELAY, (Object)true);
                }
                catch (ChannelException channelException) {
                    // empty catch block
                }
                channel.pipeline().addLast(new ChannelHandler[]{new SimpleChannelInboundHandler<ByteBuf>(){

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    public void channelActive(ChannelHandlerContext channelHandlerContext) {
                        super.channelActive(channelHandlerContext);
                        ByteBuf byteBuf = Unpooled.buffer();
                        try {
                            byteBuf.writeByte(254);
                            byteBuf.writeByte(1);
                            byteBuf.writeByte(250);
                            char[] cArray = "MC|PingHost".toCharArray();
                            byteBuf.writeShort(cArray.length);
                            for (char c2 : cArray) {
                                byteBuf.writeChar((int)c2);
                            }
                            byteBuf.writeShort(7 + 2 * bdd2.a().length());
                            byteBuf.writeByte(127);
                            cArray = bdd2.a().toCharArray();
                            byteBuf.writeShort(cArray.length);
                            for (char c2 : cArray) {
                                byteBuf.writeChar((int)c2);
                            }
                            byteBuf.writeInt(bdd2.b());
                            channelHandlerContext.channel().writeAndFlush((Object)byteBuf).addListener((GenericFutureListener)ChannelFutureListener.CLOSE_ON_FAILURE);
                        }
                        finally {
                            byteBuf.release();
                        }
                    }

                    protected void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
                        short s2 = byteBuf.readUnsignedByte();
                        if (s2 == 255) {
                            String string = new String(byteBuf.readBytes(byteBuf.readShort() * 2).array(), Charsets.UTF_16BE);
                            String[] stringArray = (String[])Iterables.toArray((Iterable)a.split((CharSequence)string), String.class);
                            if ("\u00a71".equals(stringArray[0])) {
                                ns.a((String)stringArray[1], (int)0);
                                String string2 = stringArray[2];
                                String string3 = stringArray[3];
                                int n2 = ns.a((String)stringArray[4], (int)-1);
                                int n3 = ns.a((String)stringArray[5], (int)-1);
                                bde2.f = -1;
                                bde2.g = string2;
                                bde2.d = string3;
                                bde2.c = n2 + "/" + n3;
                            }
                        }
                        channelHandlerContext.close();
                    }

                    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) {
                        channelHandlerContext.close();
                    }

                    protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
                        this.a(channelHandlerContext, (ByteBuf)object);
                    }
                }});
            }
        })).channel(NioSocketChannel.class);
        try {
            bootstrap.connect(bdd2.a(), bdd2.b());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a() {
        List<ek> list = this.c;
        synchronized (list) {
            Iterator<ek> iterator = this.c.iterator();
            while (iterator.hasNext()) {
                ek ek2 = iterator.next();
                if (ek2.g()) {
                    ek2.a();
                    continue;
                }
                iterator.remove();
                ek2.l();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b() {
        List<ek> list = this.c;
        synchronized (list) {
            Iterator<ek> iterator = this.c.iterator();
            while (iterator.hasNext()) {
                ek ek2 = iterator.next();
                if (!ek2.g()) continue;
                iterator.remove();
                ek2.a((eu)((Object)new fa("Cancelled")));
            }
        }
    }
}

