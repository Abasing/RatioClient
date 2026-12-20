# Phase 10 - Standalone Java Classloader

## Objective

Enable class loading for the reconstructed Badlion Client 4.5.12 Java client without
depending on the original `badlion_js.dll` JVMTI agent.

## Implementation

### Component: `reconstructed/java-client-loader/`

A standalone Java 8 classloader that reads class bytes from the decrypted
`BLClient.dat` and `BLClient.bin` archives and loads them into the JVM.

### Key Design Decisions

1. **Case-sensitive class identity**: Class files are read directly from the zip
   archives, whose entry names are case-sensitive. This preserves the 1,659
   case-colliding class groups that cannot be represented as flat file names on
   Windows.

2. **Trailing byte stripping**: All decrypted class files contain trailing padding
   bytes (1-16 bytes) after the valid class file boundary. The standard JVM
   rejects these with `ClassFormatError: Extra bytes at the end of class file`.
   The classloader parses each class file per the JVM Specification to find the
   exact boundary, then strips trailing bytes before calling `defineClass`.

3. **Archive precedence**: The `.dat` archive wins all name collisions, matching
   the original client's insert-if-absent map.

4. **Bytecode preservation**: Original `.class` bytes are used verbatim. No source
   reconstruction or bytecode modification is performed.

### ClassLoader API

```java
public class BadlionClassLoader extends ClassLoader implements AutoCloseable {
    public BadlionClassLoader(List<String> archivePaths, ClassLoader parent)
        throws IOException;
    
    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException;
    
    @Override
    protected URL findResource(String name);
    
    @Override
    public Enumeration<URL> findResources(String name) throws IOException;
    
    @Override
    public void close() throws IOException;
}
```

### Verification Results

| Metric | Result |
| --- | --- |
| Classes tested | 500 (sample from 7,227 total) |
| Classes loaded | 489 |
| Classes failed | 11 |
| Failure cause | All 11 are `NoClassDefFoundError: com/google/common/base/Function` or `Predicate` - missing Guava dependency classes on the classpath, NOT classloader failures |
| Case-identity | Preserved (different case names load different classes) |
| Trailing bytes stripped | 1-16 bytes per class (varies by class) |

### Test Artifacts

- `reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java` - Main classloader implementation
- `reconstructed/java-client-loader/src/test/java/net/badlion/java/loader/ClassLoaderTest.java` - Basic load test
- `reconstructed/java-client-loader/src/test/java/net/badlion/java/loader/ClassLoaderStressTest.java` - 500-class stress test

## Limitations

- The classloader loads class bytes but does not initialize them. Static initializers run when the class is first used, which may fail if dependencies are missing.
- Classes that reference Guava's `Function` or `Predicate` interfaces will fail unless those classes are on the parent classloader's classpath.
- Native libraries (LWJGL, etc.) are not loaded by this classloader - they must be available through the system classloader or `System.loadLibrary`.

## Next Steps (Phase 11)

- Use this classloader to load and initialize key Badlion client classes
- Attempt Minecraft client initialization
- Document what works and what's blocked by missing native libraries