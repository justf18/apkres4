package p116o5;

import java.util.Comparator;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o5.a */
/* loaded from: classes.dex */
public final class C1548a implements Comparator {

    /* renamed from: b */
    public static final C1548a f6935b = new C1548a(0);

    /* renamed from: c */
    public static final C1548a f6936c = new C1548a(1);

    /* renamed from: a */
    public final /* synthetic */ int f6937a;

    public /* synthetic */ C1548a(int i7) {
        this.f6937a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6937a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                AbstractC2326h.m5099e("a", comparable);
                AbstractC2326h.m5099e("b", comparable2);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                AbstractC2326h.m5099e("a", comparable3);
                AbstractC2326h.m5099e("b", comparable4);
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f6937a) {
            case 0:
                return f6936c;
            default:
                return f6935b;
        }
    }
}
