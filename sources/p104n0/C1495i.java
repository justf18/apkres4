package p104n0;

import java.util.Arrays;
import java.util.Comparator;
import p011b1.AbstractC0459v;
import p011b1.C0453s;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n0.i */
/* loaded from: classes.dex */
public final class C1495i implements Comparator {

    /* renamed from: a */
    public static final C1495i f6815a = new C1495i();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1493g c1493g = (C1493g) obj;
        C1493g c1493g2 = (C1493g) obj2;
        if (c1493g == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        if (c1493g2 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        int i7 = 0;
        if (AbstractC1445k.m3482A(c1493g) && AbstractC1445k.m3482A(c1493g2)) {
            C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g);
            C0453s c0453sM1606o2 = AbstractC0459v.m1606o(c1493g2);
            if (!AbstractC2326h.m5095a(c0453sM1606o, c0453sM1606o2)) {
                Object[] objArrCopyOf = new C0453s[16];
                int i8 = 0;
                while (c0453sM1606o != null) {
                    int i9 = i8 + 1;
                    if (objArrCopyOf.length < i9) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i9, objArrCopyOf.length * 2));
                        AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
                    }
                    if (i8 != 0) {
                        AbstractC1444j.m3473Y(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i8);
                    }
                    objArrCopyOf[0] = c0453sM1606o;
                    i8++;
                    c0453sM1606o = c0453sM1606o.m1566m();
                }
                Object[] objArrCopyOf2 = new C0453s[16];
                int i10 = 0;
                while (c0453sM1606o2 != null) {
                    int i11 = i10 + 1;
                    if (objArrCopyOf2.length < i11) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i11, objArrCopyOf2.length * 2));
                        AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf2);
                    }
                    if (i10 != 0) {
                        AbstractC1444j.m3473Y(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i10);
                    }
                    objArrCopyOf2[0] = c0453sM1606o2;
                    i10++;
                    c0453sM1606o2 = c0453sM1606o2.m1566m();
                }
                int iMin = Math.min(i8 - 1, i10 - 1);
                if (iMin >= 0) {
                    while (AbstractC2326h.m5095a(objArrCopyOf[i7], objArrCopyOf2[i7])) {
                        if (i7 != iMin) {
                            i7++;
                        }
                    }
                    return AbstractC2326h.m5100f(((C0453s) objArrCopyOf[i7]).m1567n(), ((C0453s) objArrCopyOf2[i7]).m1567n());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (AbstractC1445k.m3482A(c1493g)) {
                return -1;
            }
            if (AbstractC1445k.m3482A(c1493g2)) {
                return 1;
            }
        }
        return 0;
    }
}
