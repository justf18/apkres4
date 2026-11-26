package p101m5;

import androidx.activity.AbstractC0068h;
import java.util.RandomAccess;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.c */
/* loaded from: classes.dex */
public final class C1437c extends AbstractC1438d implements RandomAccess {

    /* renamed from: c */
    public final AbstractC1438d f6709c;

    /* renamed from: d */
    public final int f6710d;

    /* renamed from: e */
    public final int f6711e;

    public C1437c(AbstractC1438d abstractC1438d, int i7, int i8) {
        this.f6709c = abstractC1438d;
        this.f6710d = i7;
        AbstractC0836a.m2497k(i7, i8, abstractC1438d.mo2190a());
        this.f6711e = i8 - i7;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        return this.f6711e;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        int i8 = this.f6711e;
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        return this.f6709c.get(this.f6710d + i7);
    }
}
