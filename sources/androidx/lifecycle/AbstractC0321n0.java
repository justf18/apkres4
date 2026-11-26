package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.n0 */
/* loaded from: classes.dex */
public abstract class AbstractC0321n0 {

    /* renamed from: a */
    public final HashMap f1777a = new HashMap();

    /* renamed from: b */
    public final LinkedHashSet f1778b = new LinkedHashSet();

    /* renamed from: c */
    public volatile boolean f1779c = false;

    /* renamed from: a */
    public static void m1037a(Object obj) throws IOException {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e7) {
                throw new RuntimeException(e7);
            }
        }
    }

    /* renamed from: b */
    public void mo959b() {
    }
}
