package androidx.recyclerview.widget;

import android.view.View;
import java.util.Comparator;
import java.util.WeakHashMap;
import p058h1.C0893a;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p152t3.C1952f;
import p152t3.C1953g;
import p164v1.C2028e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
public final class C0385p implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f2116a;

    public /* synthetic */ C0385p(int i7) {
        this.f2116a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int top;
        int top2;
        switch (this.f2116a) {
            case 0:
                C0387q c0387q = (C0387q) obj;
                C0387q c0387q2 = (C0387q) obj2;
                RecyclerView recyclerView = c0387q.f2135d;
                if ((recyclerView == null) == (c0387q2.f2135d == null)) {
                    boolean z6 = c0387q.f2132a;
                    if (z6 == c0387q2.f2132a) {
                        int i7 = c0387q2.f2133b - c0387q.f2133b;
                        if (i7 != 0) {
                            return i7;
                        }
                        int i8 = c0387q.f2134c - c0387q2.f2134c;
                        if (i8 != 0) {
                            return i8;
                        }
                        return 0;
                    }
                    if (z6) {
                        return -1;
                    }
                } else if (recyclerView != null) {
                    return -1;
                }
                return 1;
            case 1:
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                float fM4350m = AbstractC1909n0.m4350m((View) obj);
                float fM4350m2 = AbstractC1909n0.m4350m((View) obj2);
                if (fM4350m > fM4350m2) {
                    return -1;
                }
                return fM4350m < fM4350m2 ? 1 : 0;
            case 2:
                Integer numValueOf = Integer.valueOf(((C0893a) obj).f5331b);
                Integer numValueOf2 = Integer.valueOf(((C0893a) obj2).f5331b);
                if (numValueOf == numValueOf2) {
                    return 0;
                }
                return numValueOf.compareTo(numValueOf2);
            case 3:
                top = ((View) obj).getTop();
                top2 = ((View) obj2).getTop();
                break;
            case 4:
                top = ((C1952f) obj).f7902a;
                top2 = ((C1952f) obj2).f7902a;
                break;
            case 5:
                C1953g c1953g = (C1953g) ((View) obj).getLayoutParams();
                C1953g c1953g2 = (C1953g) ((View) obj2).getLayoutParams();
                boolean z7 = c1953g.f7904a;
                if (z7 != c1953g2.f7904a) {
                    return z7 ? 1 : -1;
                }
                return 0;
            case 6:
                top = ((C2028e) obj).f8055d;
                top2 = ((C2028e) obj2).f8055d;
                break;
            case 7:
                top = ((int[]) obj)[0];
                top2 = ((int[]) obj2)[0];
                break;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                obj2.getClass();
                throw new ClassCastException();
        }
        return top - top2;
    }
}
