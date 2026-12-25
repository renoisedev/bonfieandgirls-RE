import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Enumeration;
import java.util.function.Consumer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

public final class BonfiePatcher34 {
    private static final String LICENSE = "ru/bonfiemod/obf/aba";
    private static final String INTEGRITY = "ru/bonfiemod/obf/tN";
    private static final String INTEGRITY_INFO = "ru/bonfiemod/obf/lX";
    private static final String HANDSHAKE = "ru/bonfiemod/obf/RY";

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: java -cp asm.jar:asm-tree.jar:. BonfiePatcher34 <Bonfie-and-GirlsV3.4.jar> [--no-backup]");
            System.exit(2);
        }
        Path jar = Path.of(args[0]).toAbsolutePath();
        boolean backup = args.length < 2 || !args[1].equals("--no-backup");
        if (backup) {
            Path bak = jar.resolveSibling(jar.getFileName() + ".bak");
            if (!Files.exists(bak)) {
                Files.copy(jar, bak, StandardCopyOption.COPY_ATTRIBUTES);
                System.out.println("backup -> " + bak);
            }
        }

        Path tmp = Files.createTempFile(jar.getParent(), ".bonfie34-", ".jar");
        int patched = 0;
        try {
            try (ZipFile zf = new ZipFile(jar.toFile());
                 ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(tmp))) {
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry src = entries.nextElement();
                    ZipEntry dst = new ZipEntry(src.getName());
                    if (src.getTime() != -1) dst.setTime(src.getTime());
                    out.putNextEntry(dst);
                    try (InputStream in = zf.getInputStream(src)) {
                        String name = src.getName();
                        if (name.equals(LICENSE + ".class")) {
                            out.write(patchLicense(in.readAllBytes()));
                            patched++;
                        } else if (name.equals(INTEGRITY + ".class")) {
                            out.write(patchIntegrity(in.readAllBytes()));
                            patched++;
                        } else if (name.equals(HANDSHAKE + ".class")) {
                            out.write(patchHandshake(in.readAllBytes()));
                            patched++;
                        } else {
                            in.transferTo(out);
                        }
                    }
                    out.closeEntry();
                }
            }
            if (patched != 3) throw new IOException("expected 3 class patches, got " + patched);
            Files.move(tmp, jar, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } finally {
            Files.deleteIfExists(tmp);
        }
        System.out.println("patched " + patched + " classes in " + jar);
    }

    private static byte[] patchLicense(byte[] bytes) {
        return patchClass(bytes, LICENSE, cn -> {
            MethodNode m = find(cn, "rzethycczhnpyics", "()Z");
            InsnList il = new InsnList();
            il.add(new InsnNode(Opcodes.ICONST_1));
            il.add(new InsnNode(Opcodes.IRETURN));
            replaceBody(m, il, 0);
        });
    }

    private static byte[] patchIntegrity(byte[] bytes) {
        return patchClass(bytes, INTEGRITY, cn -> {
            MethodNode m = find(cn, "rdpgeoxkbwrhlfts", "()V");
            InsnList il = new InsnList();
            il.add(new TypeInsnNode(Opcodes.NEW, INTEGRITY_INFO));
            il.add(new InsnNode(Opcodes.DUP));
            il.add(new LdcInsnNode("mod:bonfie"));
            il.add(new LdcInsnNode("3.4"));
            il.add(new LdcInsnNode("4298b4cd3193c707"));
            il.add(new IntInsnNode(Opcodes.SIPUSH, 14972));
            il.add(new LdcInsnNode(""));
            il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, INTEGRITY_INFO, "<init>",
                    "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", false));
            il.add(new FieldInsnNode(Opcodes.PUTSTATIC, INTEGRITY, "rqjkgptjctrgfcxn", "L" + INTEGRITY_INFO + ";"));
            il.add(new InsnNode(Opcodes.RETURN));
            replaceBody(m, il, 0);
        });
    }

    private static byte[] patchHandshake(byte[] bytes) {
        return patchClass(bytes, HANDSHAKE, cn -> {
            MethodNode m = find(cn, "rdnwlatrpxjtkiqn", "()V");
            InsnList il = new InsnList();
            il.add(new InsnNode(Opcodes.RETURN));
            replaceBody(m, il, 0);
        });
    }

    private static byte[] patchClass(byte[] bytes, String name, Consumer<ClassNode> fn) {
        ClassReader cr = new ClassReader(bytes);
        ClassNode cn = new ClassNode();
        cr.accept(cn, 0);
        if (!cn.name.equals(name)) throw new IllegalStateException("unexpected class " + cn.name);
        fn.accept(cn);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static MethodNode find(ClassNode cn, String name, String desc) {
        for (MethodNode m : cn.methods) {
            if (m.name.equals(name) && m.desc.equals(desc)) return m;
        }
        throw new IllegalStateException("missing method " + cn.name + "." + name + desc);
    }

    private static void replaceBody(MethodNode m, InsnList insns, int maxLocals) {
        m.instructions.clear();
        m.tryCatchBlocks.clear();
        m.instructions.add(insns);
        m.maxLocals = maxLocals;
    }
}
