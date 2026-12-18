import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import ru.bonfiemod.obf.Df;

public final class BonfieDecryptor {
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("Usage: java -Xmx2G -cp <mod.jar>:build BonfieDecryptor <mod.jar> <key_hex> <out_dir>");
            System.exit(2);
        }
        Path jar = Path.of(args[0]).toAbsolutePath();
        byte[] key = HexFormat.of().parseHex(args[1].trim());
        Path outDir = Path.of(args[2]).toAbsolutePath();
        Files.createDirectories(outDir);

        byte[] m1 = Df.rvlzyzmwfjcesrqw.clone();
        byte[] m2 = Df.rvvxttgqexknqmhs.clone();
        int encrypted = 0;
        int untouched = 0;
        List<String> paths = new ArrayList<>();

        try (ZipFile z = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> entries = z.entries();
            while (entries.hasMoreElements()) {
                ZipEntry ze = entries.nextElement();
                if (ze.isDirectory()) continue;
                byte[] head = new byte[4];
                try (InputStream in = z.getInputStream(ze)) {
                    if (in.readNBytes(head, 0, 4) < 4) {
                        untouched++;
                        continue;
                    }
                }
                boolean isEnc = Arrays.equals(head, m1) || Arrays.equals(head, m2);
                if (!isEnc) {
                    untouched++;
                    continue;
                }
                String name = ze.getName();
                if (!name.startsWith("assets/bonfie/")) {
                    throw new IOException("encrypted unexpected path: " + name);
                }
                String resourcePath = name.substring("assets/bonfie/".length());
                if (!Df.rimbzjfweycvqazp(resourcePath)) {
                    throw new IOException("encrypted uncovered path: " + name);
                }
                byte[] dec;
                try (InputStream in = z.getInputStream(ze);
                     InputStream d = Df.rdbsohkbswbutkbp(in, key, resourcePath)) {
                    dec = d.readAllBytes();
                }
                validate(name, dec);
                Path out = outDir.resolve(name);
                Files.createDirectories(out.getParent());
                Files.write(out, dec);
                paths.add(name);
                encrypted++;
            }
        }
        Path listFile = outDir.resolveSibling(outDir.getFileName() + ".paths.txt");
        Files.write(listFile, paths);
        System.out.println("decrypted: " + encrypted + ", untouched: " + untouched);
        System.out.println("path list: " + listFile);
    }

    private static void validate(String name, byte[] data) throws IOException {
        String ext = name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        if (ext.equals("json") || ext.equals("bbmodel")) {
            int i = 0;
            while (i < data.length && (data[i] == (byte) 0xEF || data[i] == '\r' || data[i] == '\n' || data[i] == ' ')) i++;
            if (data.length == 0 || (data[i] != '{' && data[i] != '[')) {
                throw new IOException("invalid json after decrypt: " + name);
            }
        } else if (ext.equals("png")) {
            byte[] sig = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A};
            if (data.length < 8 || !Arrays.equals(Arrays.copyOf(data, 8), sig)) {
                throw new IOException("invalid png after decrypt: " + name);
            }
        }
    }
}
