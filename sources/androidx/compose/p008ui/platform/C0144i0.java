package androidx.compose.p008ui.platform;

import java.util.Comparator;
import p011b1.C0453s;
import p042f1.C0810j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.i0 */
/* loaded from: classes.dex */
public final class C0144i0 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f789a;

    /* renamed from: b */
    public final /* synthetic */ Comparator f790b;

    public /* synthetic */ C0144i0(Comparator comparator, int i7) {
        this.f789a = i7;
        this.f790b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f789a) {
            case 0:
                int iCompare = this.f790b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                C0453s c0453s = ((C0810j) obj).f5087c;
                C0453s c0453s2 = ((C0810j) obj2).f5087c;
                return c0453s.m1568o() == c0453s2.m1568o() ? AbstractC2326h.m5100f(c0453s.m1567n(), c0453s2.m1567n()) : Float.compare(c0453s.m1568o(), c0453s2.m1568o());
            default:
                int iCompare2 = ((C0144i0) this.f790b).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                Integer numValueOf = Integer.valueOf(((C0810j) obj).f5091g);
                Integer numValueOf2 = Integer.valueOf(((C0810j) obj2).f5091g);
                if (numValueOf == numValueOf2) {
                    return 0;
                }
                return numValueOf.compareTo(numValueOf2);
        }
    }
}
