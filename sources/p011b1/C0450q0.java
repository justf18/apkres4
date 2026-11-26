package p011b1;

import java.util.Comparator;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.q0 */
/* loaded from: classes.dex */
public final class C0450q0 implements Comparator {

    /* renamed from: b */
    public static final C0450q0 f2464b = new C0450q0(0);

    /* renamed from: a */
    public final /* synthetic */ int f2465a;

    public /* synthetic */ C0450q0(int i7) {
        this.f2465a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2465a) {
            case 0:
                C0453s c0453s = (C0453s) obj;
                C0453s c0453s2 = (C0453s) obj2;
                int iM5100f = AbstractC2326h.m5100f(c0453s2.f2486l, c0453s.f2486l);
                return iM5100f != 0 ? iM5100f : AbstractC2326h.m5100f(c0453s.hashCode(), c0453s2.hashCode());
            default:
                C0453s c0453s3 = (C0453s) obj;
                C0453s c0453s4 = (C0453s) obj2;
                int iM5100f2 = AbstractC2326h.m5100f(c0453s3.f2486l, c0453s4.f2486l);
                return iM5100f2 != 0 ? iM5100f2 : AbstractC2326h.m5100f(c0453s3.hashCode(), c0453s4.hashCode());
        }
    }
}
