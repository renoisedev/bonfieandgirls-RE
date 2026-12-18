import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import ru.bonfiemod.obf.CX;
import ru.bonfiemod.obf.CZ;
import ru.bonfiemod.obf.Da;
import ru.bonfiemod.obf.Db;
import ru.bonfiemod.obf.Df;

public final class BonfieDecryptor {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            usage();
            System.exit(2);
        }
        Path jar = Path.of(args[0]).toAbsolutePath();
        Path outDir = Path.of(args[1]).toAbsolutePath();
        String keyHex = null;
        Path configDir = null;
        for (int i = 2; i < args.length; i++) {
            if (args[i].equals("--key") && i + 1 < args.length) {
                keyHex = args[++i];
            } else if (args[i].equals("--config") && i + 1 < args.length) {
                configDir = Path.of(args[++i]).toAbsolutePath();
            } else {
                usage();
                System.exit(2);
            }
        }

        byte[] key;
        if (keyHex != null) {
            key = HexFormat.of().parseHex(keyHex.trim());
        } else {
            if (configDir == null) configDir = detectConfigDir(jar);
            key = deriveKey(jar, configDir);
            System.out.println("derived resource key from " + configDir + " (check OK)");
        }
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

    private static void usage() {
        System.err.println("Usage: BonfieDecryptor <mod.jar> <out_dir> [--config <config_dir>] [--key <hex>]");
        System.err.println("  without --key, the key is derived from bonfie_license.txt + bonfie_device.key");
    }

    private static Path detectConfigDir(Path jar) {
        Path mods = jar.getParent();
        if (mods != null && mods.getFileName() != null && mods.getFileName().toString().equals("mods")) {
            Path parent = mods.getParent();
            if (parent != null) return parent.resolve("config");
        }
        return Path.of("config").toAbsolutePath();
    }

    private static byte[] deriveKey(Path jar, Path configDir) throws Exception {
        String licenseText = Files.readString(configDir.resolve("bonfie_license.txt"), StandardCharsets.UTF_8).trim();
        Da parsed = Db.ryeehdqfjbwsnomn(licenseText);
        CZ license = parsed.license();
        KeyPair device = CX.rirriihywsycbuyr(configDir.resolve("bonfie_device.key"));
        byte[] key = Df.rvlwplmagshvhsku(
                license.versionKey(),
                device.getPrivate(),
                Df.rxbmbmiwdvyqmswf(device.getPublic()),
                readModVersion(jar));
        if (key == null) {
            throw new IllegalStateException("failed to unwrap resource key (license/device key mismatch)");
        }
        String expected = readResourceCheck(jar);
        if (expected != null && !expected.equalsIgnoreCase(Df.rqsksgsrbexrnsxf(key))) {
            throw new IllegalStateException("resource key check mismatch (expected " + expected + ")");
        }
        return key;
    }

    private static String readModVersion(Path jar) throws IOException {
        try (ZipFile z = new ZipFile(jar.toFile())) {
            ZipEntry e = z.getEntry("fabric.mod.json");
            if (e == null) return "3.3";
            String json;
            try (InputStream in = z.getInputStream(e)) {
                json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
            Matcher m = Pattern.compile("\"version\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
            return m.find() ? m.group(1) : "3.3";
        }
    }

    private static String readResourceCheck(Path jar) throws IOException {
        try (ZipFile z = new ZipFile(jar.toFile())) {
            ZipEntry e = z.getEntry("bonfie_resenc.check");
            if (e == null) return null;
            try (InputStream in = z.getInputStream(e)) {
                return new String(in.readAllBytes(), StandardCharsets.US_ASCII).trim();
            }
        }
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
