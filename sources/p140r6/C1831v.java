package p140r6;

import java.util.RandomAccess;
import p101m5.AbstractC1438d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.v */
/* loaded from: classes.dex */
public final class C1831v extends AbstractC1438d implements RandomAccess {

    /* renamed from: c */
    public final C1823n[] f7742c;

    /* renamed from: d */
    public final int[] f7743d;

    public C1831v(C1823n[] c1823nArr, int[] iArr) {
        this.f7742c = c1823nArr;
        this.f7743d = iArr;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        return this.f7742c.length;
    }

    @Override // p101m5.AbstractC1435a, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1823n) {
            return super.contains((C1823n) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return this.f7742c[i7];
    }

    @Override // p101m5.AbstractC1438d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1823n) {
            return super.indexOf((C1823n) obj);
        }
        return -1;
    }

    @Override // p101m5.AbstractC1438d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1823n) {
            return super.lastIndexOf((C1823n) obj);
        }
        return -1;
    }
}
