package p025d0;

import java.util.Iterator;
import p101m5.AbstractC1435a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.l */
/* loaded from: classes.dex */
public final class C0682l extends AbstractC1435a {

    /* renamed from: c */
    public final C0673c f4315c;

    public C0682l(C0673c c0673c) {
        this.f4315c = c0673c;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        C0673c c0673c = this.f4315c;
        c0673c.getClass();
        return c0673c.f4301d;
    }

    @Override // p101m5.AbstractC1435a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f4315c.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C0684n c0684n = this.f4315c.f4300c;
        AbstractC0685o[] abstractC0685oArr = new AbstractC0685o[8];
        for (int i7 = 0; i7 < 8; i7++) {
            abstractC0685oArr[i7] = new C0686p(2);
        }
        return new C0681k(c0684n, abstractC0685oArr);
    }
}
