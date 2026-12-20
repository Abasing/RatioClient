import os, subprocess, sys, tempfile

JAR = r'reconstructed/java-client/target/wing-client-java-4.5.12.jar'
DAT = r'analysis/out/client/BLClient-1.8.9.decrypted.zip'
BIN = r'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip'
MC = r'analysis/work/mc-relocated/mc-1.8.9-relocated.jar'
LIBS = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries'

# Build classpath: reconstructed jar + key deps (NOT raw zips on classpath)
cp = ';'.join([
    JAR,
    os.path.join(LIBS, 'com/google/code/gson/gson/2.2.4/gson-2.2.4.jar'),
    os.path.join(LIBS, 'com/google/guava/guava/17.0/guava-17.0.jar'),
    os.path.join(LIBS, 'org/apache/commons/commons-lang3/3.3.2/commons-lang3-3.3.2.jar'),
    os.path.join(LIBS, 'org/apache/logging/log4j/log4j-api/2.17.1/log4j-api-2.17.1.jar'),
    os.path.join(LIBS, 'org/apache/logging/log4j/log4j-core/2.17.1/log4j-core-2.17.1.jar'),
])

java_code = '''
import java.lang.reflect.*;
public class JarLoadTest {
    public static void main(String[] args) throws Exception {
        String[] classes = {
            "net.badlion.a.ek",
            "net.badlion.a.db",
            "net.badlion.client.Wrapper",
            "net.badlion.clientcommon.main.Launch",
            "net.badlion.a.afQ",
            "com.mlomb.freetypejni.FreeType",
            "org.apache.commons.lang3.ArrayUtils",
        };
        int loaded = 0;
        for (String c : classes) {
            try {
                Class<?> cls = Class.forName(c);
                System.out.println("OK   " + c + " -> " + cls.getName());
                loaded++;
            } catch (Throwable t) {
                System.out.println("FAIL " + c + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        }
        System.out.println("Loaded " + loaded + "/" + classes.length + " classes");
        if (loaded < classes.length) System.exit(1);
    }
}
'''

tmp = tempfile.mkdtemp()
src = os.path.join(tmp, 'JarLoadTest.java')
with open(src, 'w') as f:
    f.write(java_code)

print('Compiling test harness...')
r = subprocess.run(['javac', '-cp', cp, '-d', tmp, src], capture_output=True, text=True)
if r.returncode != 0:
    print('COMPILE FAILED'); print(r.stdout); print(r.stderr); sys.exit(1)
print('Compile OK')

print()
print('Running class-load test...')
r = subprocess.run(['java', '-cp', cp + ';' + tmp, 'JarLoadTest'], capture_output=True, text=True, timeout=60)
print(r.stdout)
if r.stderr:
    print('STDERR:', r.stderr)
print('exit code:', r.returncode)
