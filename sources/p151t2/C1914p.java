package p151t2;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.p */
/* loaded from: classes.dex */
public final class C1914p {

    /* renamed from: a */
    public final Runnable f7844a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f7845b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final HashMap f7846c = new HashMap();

    public C1914p(Runnable runnable) {
        this.f7844a = runnable;
    }

    /* renamed from: a */
    public final void m4373a() {
        this.f7845b.remove((Object) null);
        C1911o c1911o = (C1911o) this.f7846c.remove(null);
        if (c1911o != null) {
            c1911o.f7841a.mo1039b(c1911o.f7842b);
            c1911o.f7842b = null;
        }
        this.f7844a.run();
    }
}
