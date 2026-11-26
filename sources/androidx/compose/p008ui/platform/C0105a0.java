package androidx.compose.p008ui.platform;

import java.util.Comparator;
import p042f1.C0810j;
import p093l5.C1381d;
import p112o0.C1536d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.a0 */
/* loaded from: classes.dex */
public final class C0105a0 implements Comparator {

    /* renamed from: b */
    public static final C0105a0 f717b = new C0105a0(0);

    /* renamed from: c */
    public static final C0105a0 f718c = new C0105a0(1);

    /* renamed from: d */
    public static final C0105a0 f719d = new C0105a0(2);

    /* renamed from: a */
    public final /* synthetic */ int f720a;

    public /* synthetic */ C0105a0(int i7) {
        this.f720a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f720a) {
            case 0:
                C1536d c1536dM2427f = ((C0810j) obj).m2427f();
                C1536d c1536dM2427f2 = ((C0810j) obj2).m2427f();
                int iCompare = Float.compare(c1536dM2427f.f6908a, c1536dM2427f2.f6908a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c1536dM2427f.f6909b, c1536dM2427f2.f6909b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c1536dM2427f.f6911d, c1536dM2427f2.f6911d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c1536dM2427f.f6910c, c1536dM2427f2.f6910c);
            case 1:
                C1536d c1536dM2427f3 = ((C0810j) obj).m2427f();
                C1536d c1536dM2427f4 = ((C0810j) obj2).m2427f();
                int iCompare4 = Float.compare(c1536dM2427f4.f6910c, c1536dM2427f3.f6910c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c1536dM2427f3.f6909b, c1536dM2427f4.f6909b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c1536dM2427f3.f6911d, c1536dM2427f4.f6911d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c1536dM2427f4.f6908a, c1536dM2427f3.f6908a);
            default:
                C1381d c1381d = (C1381d) obj;
                C1381d c1381d2 = (C1381d) obj2;
                int iCompare7 = Float.compare(((C1536d) c1381d.f6598c).f6909b, ((C1536d) c1381d2.f6598c).f6909b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((C1536d) c1381d.f6598c).f6911d, ((C1536d) c1381d2.f6598c).f6911d);
        }
    }
}
