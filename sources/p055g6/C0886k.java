package p055g6;

import java.util.Iterator;
import p007a6.InterfaceC0051a;
import p063h6.C0968b;
import p187z.AbstractC2227e0;
import p187z.C2258o1;
import p187z.C2264q1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.k */
/* loaded from: classes.dex */
public final class C0886k implements Iterable, InterfaceC0051a {

    /* renamed from: c */
    public final /* synthetic */ int f5312c = 0;

    /* renamed from: d */
    public final Object f5313d;

    public C0886k(C0881f c0881f) {
        this.f5313d = c0881f;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f5312c) {
            case 0:
                return new C0968b((C0881f) this.f5313d);
            default:
                return new C2264q1((C2258o1) this.f5313d, null);
        }
    }

    public C0886k(C2258o1 c2258o1, AbstractC2227e0 abstractC2227e0) {
        this.f5313d = c2258o1;
    }
}
