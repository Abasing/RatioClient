/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.input.BoundedInputStream
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.conn.ssl.SSLConnectionSocketFactory
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.imageio.ImageIO;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import net.badlion.clientcommon.util.aY;
import net.badlion.clientcommon.util.y;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class x {
    private static final Logger LOGGER = LogManager.getLogger(x.class);
    private static final aY<CloseableHttpClient> cDr = new y();
    private static final int BUFFER_SIZE = 8192;
    private static final ClassLoader cDs = x.class.getClassLoader();
    private static final String[] cDt = new String[]{"blc/certs/ISRGRootX2.crt"};

    public static BufferedWriter a(Writer writer, int n2) {
        if (writer instanceof BufferedWriter) {
            return (BufferedWriter)writer;
        }
        return new BufferedWriter(writer, n2);
    }

    public static BufferedWriter a(Writer writer) {
        return x.a(writer, 8192);
    }

    public static BufferedWriter b(OutputStream outputStream, int n2) {
        return new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8), n2);
    }

    public static BufferedWriter a(OutputStream outputStream) {
        return x.b(outputStream, 8192);
    }

    public static BufferedWriter a(File file, int n2) {
        return x.b(new FileOutputStream(file), n2);
    }

    public static BufferedWriter v(File file) {
        return x.a(file, 8192);
    }

    public static BufferedReader a(Reader reader, int n2) {
        if (reader instanceof BufferedReader) {
            return (BufferedReader)reader;
        }
        return new BufferedReader(reader, n2);
    }

    public static BufferedReader e(Reader reader) {
        return x.a(reader, 8192);
    }

    public static BufferedReader a(InputStream inputStream, int n2) {
        return new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8), n2);
    }

    public static BufferedReader j(InputStream inputStream) {
        return x.a(inputStream, 8192);
    }

    public static BufferedReader b(File file, int n2) {
        return x.a((InputStream)new FileInputStream(file), n2);
    }

    public static BufferedReader w(File file) {
        return x.b(file, 8192);
    }

    public static BufferedReader a(File file, long l2) {
        return x.a((InputStream)new FileInputStream(file), l2);
    }

    public static BufferedReader a(InputStream inputStream, long l2) {
        return x.a(inputStream, 8192, l2);
    }

    public static BufferedReader a(InputStream inputStream, int n2, long l2) {
        return new BufferedReader(new InputStreamReader((InputStream)new BoundedInputStream(inputStream, l2), StandardCharsets.UTF_8), n2);
    }

    public static long b(InputStream inputStream, OutputStream outputStream) {
        int n2;
        byte[] byArray = new byte[8192];
        long l2 = 0L;
        while ((n2 = inputStream.read(byArray)) != -1) {
            outputStream.write(byArray, 0, n2);
            l2 += (long)n2;
        }
        return l2;
    }

    public static long a(InputStream inputStream, Path path) {
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            long l2 = x.b(inputStream, outputStream);
            return l2;
        }
    }

    public static long a(InputStream inputStream, File file) {
        return x.a(inputStream, file.toPath());
    }

    public static void M(Object object) {
        if (object instanceof Closeable) {
            try {
                ((Closeable)object).close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
    }

    public static CloseableHttpClient bAs() {
        return cDr.get();
    }

    public static long x(File file) {
        Path path = file.exists() ? file.toPath() : new File(".").toPath();
        return Files.getFileStore(path).getUsableSpace() / 1024L;
    }

    public static URL getResource(String string) {
        if (string.isEmpty()) {
            return null;
        }
        string = x.ml(string);
        return cDs.getResource(string);
    }

    public static InputStream getResourceAsStream(String string) {
        if (string.isEmpty()) {
            return null;
        }
        URL uRL = cDs.getResource(string = x.ml(string));
        if (uRL != null) {
            return x.a(uRL);
        }
        return null;
    }

    public static InputStream a(URL uRL) {
        try {
            return uRL.openStream();
        }
        catch (IOException iOException) {
            LOGGER.error("Could not open resource {}", (Object)uRL, (Object)iOException);
            return null;
        }
    }

    public static boolean mk(String string) {
        return x.getResource(string) != null;
    }

    public static InputStream ae(String string, String string2) {
        return x.getResourceAsStream("assets/" + string + "/" + string2);
    }

    private static String ml(String string) {
        if (string.charAt(0) == '/') {
            return string.substring(1);
        }
        return string;
    }

    private static SSLConnectionSocketFactory bAt() {
        try {
            String string;
            String string2;
            String string3;
            String string4 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStoreType"));
            if (string4 == null) {
                string4 = KeyStore.getDefaultType();
            }
            if ((string3 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStore"))) == null) {
                string2 = System.getProperty("java.home");
                string3 = string2 + File.separator + "lib" + File.separator + "security" + File.separator + "cacerts";
            }
            if ((string2 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStorePassword"))) == null) {
                string2 = "changeit";
            }
            KeyStore keyStore = (string = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStoreProvider"))) != null ? KeyStore.getInstance(string4, string) : KeyStore.getInstance(string4);
            Object object = new FileInputStream(string3);
            Object object2 = null;
            try {
                keyStore.load((InputStream)object, string2.toCharArray());
            }
            catch (Throwable object3) {
                object2 = object3;
                throw object3;
            }
            finally {
                if (object != null) {
                    if (object2 != null) {
                        try {
                            ((FileInputStream)object).close();
                        }
                        catch (Throwable throwable) {
                            ((Throwable)object2).addSuppressed(throwable);
                        }
                    } else {
                        ((FileInputStream)object).close();
                    }
                }
            }
            object = CertificateFactory.getInstance("X.509");
            for (String string5 : cDt) {
                try (InputStream inputStream = x.getResourceAsStream(string5);){
                    X509Certificate x509Certificate = (X509Certificate)((CertificateFactory)object).generateCertificate(inputStream);
                    keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName(), x509Certificate);
                }
            }
            object2 = TrustManagerFactory.getInstance("X.509");
            ((TrustManagerFactory)object2).init(keyStore);
            TrustManager[] trustManagerArray = ((TrustManagerFactory)object2).getTrustManagers();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArray, null);
            return new SSLConnectionSocketFactory(sSLContext);
        }
        catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException exception) {
            LOGGER.error("Failed to create custom certificate factory", (Throwable)exception);
            return null;
        }
    }

    public static BufferedImage b(URL uRL) {
        try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)new HttpGet(uRL.toExternalForm()));){
            BufferedImage bufferedImage = ImageIO.read(closeableHttpResponse.getEntity().getContent());
            return bufferedImage;
        }
    }

    static /* synthetic */ SSLConnectionSocketFactory bAy() {
        return x.bAt();
    }
}

