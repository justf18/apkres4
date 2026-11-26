package okhttp3.internal.p117io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import p140r6.AbstractC1830u;
import p140r6.C1810e;
import p140r6.C1812f;
import p140r6.C1817h0;
import p140r6.InterfaceC1807c0;
import p140r6.InterfaceC1811e0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public interface FileSystem {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class SystemFileSystem implements FileSystem {
            @Override // okhttp3.internal.p117io.FileSystem
            public InterfaceC1807c0 appendingSink(File file) {
                AbstractC2326h.m5099e("file", file);
                try {
                    Logger logger = AbstractC1830u.f7741a;
                    return new C1810e(1, new FileOutputStream(file, true), new C1817h0());
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = AbstractC1830u.f7741a;
                    return new C1810e(1, new FileOutputStream(file, true), new C1817h0());
                }
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public void delete(File file) throws IOException {
                AbstractC2326h.m5099e("file", file);
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public void deleteContents(File file) throws IOException {
                AbstractC2326h.m5099e("directory", file);
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public boolean exists(File file) {
                AbstractC2326h.m5099e("file", file);
                return file.exists();
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public void rename(File file, File file2) throws IOException {
                AbstractC2326h.m5099e("from", file);
                AbstractC2326h.m5099e("to", file2);
                delete(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public InterfaceC1807c0 sink(File file) {
                AbstractC2326h.m5099e("file", file);
                try {
                    Logger logger = AbstractC1830u.f7741a;
                    return new C1810e(1, new FileOutputStream(file, false), new C1817h0());
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = AbstractC1830u.f7741a;
                    return new C1810e(1, new FileOutputStream(file, false), new C1817h0());
                }
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public long size(File file) {
                AbstractC2326h.m5099e("file", file);
                return file.length();
            }

            @Override // okhttp3.internal.p117io.FileSystem
            public InterfaceC1811e0 source(File file) {
                AbstractC2326h.m5099e("file", file);
                Logger logger = AbstractC1830u.f7741a;
                return new C1812f(new FileInputStream(file), C1817h0.NONE);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private Companion() {
        }
    }

    InterfaceC1807c0 appendingSink(File file);

    void delete(File file);

    void deleteContents(File file);

    boolean exists(File file);

    void rename(File file, File file2);

    InterfaceC1807c0 sink(File file);

    long size(File file);

    InterfaceC1811e0 source(File file);
}
