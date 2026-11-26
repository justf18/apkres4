package androidx.lifecycle;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.c */
/* loaded from: classes.dex */
public final class C0298c {

    /* renamed from: a */
    public final int f1732a;

    /* renamed from: b */
    public final Method f1733b;

    public C0298c(int i7, Method method) throws SecurityException {
        this.f1732a = i7;
        this.f1733b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0298c)) {
            return false;
        }
        C0298c c0298c = (C0298c) obj;
        return this.f1732a == c0298c.f1732a && this.f1733b.getName().equals(c0298c.f1733b.getName());
    }

    public final int hashCode() {
        return this.f1733b.getName().hashCode() + (this.f1732a * 31);
    }
}
