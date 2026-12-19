import com.sun.source.util.JavacTask;

import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Parse-only syntax check for a directory tree of .java files.
 * Uses javac's parser without entering or attributing symbols, so unresolved
 * imports and types do not produce errors.
 */
public final class ParseCheck {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("usage: ParseCheck <dir-or-file>...");
            System.exit(2);
        }
        List<File> files = new ArrayList<>();
        for (String arg : args) {
            Path path = Paths.get(arg);
            if (Files.isDirectory(path)) {
                try (Stream<Path> walk = Files.walk(path)) {
                    walk.filter(p -> p.toString().endsWith(".java"))
                        .map(Path::toFile)
                        .forEach(files::add);
                }
            } else {
                files.add(path.toFile());
            }
        }

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            System.err.println("no system java compiler");
            System.exit(2);
        }
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        StandardJavaFileManager fileManager =
            compiler.getStandardFileManager(diagnostics, null, StandardCharsets.UTF_8);

        Iterable<? extends JavaFileObject> units = fileManager.getJavaFileObjectsFromFiles(files);
        List<String> options = List.of("-proc:none", "-encoding", "UTF-8", "-Xmaxerrs", "100000");
        JavacTask task = (JavacTask) compiler.getTask(null, fileManager, diagnostics, options, null, units);
        task.parse();

        int errors = 0;
        int other = 0;
        java.util.Map<String, Integer> byFile = new java.util.TreeMap<>();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                errors++;
                if (d.getSource() != null) {
                    byFile.merge(d.getSource().getName(), 1, Integer::sum);
                }
                if (errors <= 100000) {
                    System.out.println(d.getSource().getName() + ":" + d.getLineNumber() + ": " + d.getMessage(null));
                }
            } else {
                other++;
            }
        }
        for (java.util.Map.Entry<String, Integer> e : byFile.entrySet()) {
            System.out.println("ERROR_FILE " + e.getValue() + " " + e.getKey());
        }
        System.out.println("files=" + files.size() + " syntax_errors=" + errors + " error_files=" + byFile.size() + " other_diagnostics=" + other);
        fileManager.close();
        System.exit(errors == 0 ? 0 : 1);
    }
}
