package p093l5;

import java.io.Serializable;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l5.j */
/* loaded from: classes.dex */
public final class C1387j implements InterfaceC1379b, Serializable {

    /* renamed from: c */
    public AbstractC2327i f6606c;

    /* renamed from: d */
    public Object f6607d;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, y5.a, z5.i] */
    @Override // p093l5.InterfaceC1379b
    public final Object getValue() {
        if (this.f6607d == C1385h.f6604a) {
            ?? r02 = this.f6606c;
            AbstractC2326h.m5096b(r02);
            this.f6607d = r02.invoke();
            this.f6606c = null;
        }
        return this.f6607d;
    }

    public final String toString() {
        return this.f6607d != C1385h.f6604a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
