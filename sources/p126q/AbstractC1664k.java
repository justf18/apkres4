package p126q;

import java.util.ConcurrentModificationException;
import p134r.AbstractC1731a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.k */
/* loaded from: classes.dex */
public abstract class AbstractC1664k {

    /* renamed from: a */
    public static final Object f7199a = new Object();

    /* renamed from: b */
    public static final Object f7200b = new Object();

    /* renamed from: a */
    public static final void m3893a(C1660g c1660g, int i7) {
        c1660g.f7190c = new int[i7];
        c1660g.f7191d = new Object[i7];
    }

    /* renamed from: b */
    public static final int m3894b(C1660g c1660g, Object obj, int i7) {
        int i8 = c1660g.f7192e;
        if (i8 == 0) {
            return -1;
        }
        try {
            int iM4022a = AbstractC1731a.m4022a(i8, i7, c1660g.f7190c);
            if (iM4022a < 0 || AbstractC2326h.m5095a(obj, c1660g.f7191d[iM4022a])) {
                return iM4022a;
            }
            int i9 = iM4022a + 1;
            while (i9 < i8 && c1660g.f7190c[i9] == i7) {
                if (AbstractC2326h.m5095a(obj, c1660g.f7191d[i9])) {
                    return i9;
                }
                i9++;
            }
            for (int i10 = iM4022a - 1; i10 >= 0 && c1660g.f7190c[i10] == i7; i10--) {
                if (AbstractC2326h.m5095a(obj, c1660g.f7191d[i10])) {
                    return i10;
                }
            }
            return ~i9;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
