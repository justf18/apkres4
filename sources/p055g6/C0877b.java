package p055g6;

import java.util.Iterator;
import p010b0.C0410b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.b */
/* loaded from: classes.dex */
public final class C0877b implements InterfaceC0882g, InterfaceC0878c {

    /* renamed from: a */
    public final InterfaceC0882g f5301a;

    /* renamed from: b */
    public final int f5302b;

    public C0877b(InterfaceC0882g interfaceC0882g, int i7) {
        AbstractC2326h.m5099e("sequence", interfaceC0882g);
        this.f5301a = interfaceC0882g;
        this.f5302b = i7;
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i7 + '.').toString());
    }

    @Override // p055g6.InterfaceC0878c
    /* renamed from: a */
    public final InterfaceC0882g mo2558a(int i7) {
        int i8 = this.f5302b + i7;
        return i8 < 0 ? new C0877b(this, i7) : new C0877b(this.f5301a, i8);
    }

    @Override // p055g6.InterfaceC0882g
    public final Iterator iterator() {
        return new C0410b(this);
    }
}
