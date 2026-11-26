package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.n0 */
/* loaded from: classes.dex */
public final class C0380n0 {

    /* renamed from: a */
    public final /* synthetic */ int f2071a;

    /* renamed from: b */
    public final Object f2072b;

    public /* synthetic */ C0380n0(int i7, Object obj) {
        this.f2071a = i7;
        this.f2072b = obj;
    }

    /* renamed from: a */
    public int m1326a(View view) {
        int right;
        int i7;
        switch (this.f2071a) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                right = view.getRight() + ((C0388q0) view.getLayoutParams()).f2138b.right;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                right = view.getBottom() + ((C0388q0) view.getLayoutParams()).f2138b.bottom;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).bottomMargin;
                break;
        }
        return right + i7;
    }

    /* renamed from: b */
    public int m1327b(View view) {
        int left;
        int i7;
        switch (this.f2071a) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                left = view.getLeft() - ((C0388q0) view.getLayoutParams()).f2138b.left;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                left = view.getTop() - ((C0388q0) view.getLayoutParams()).f2138b.top;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).topMargin;
                break;
        }
        return left - i7;
    }

    /* renamed from: c */
    public int m1328c() {
        int i7;
        int iM1346D;
        switch (this.f2071a) {
            case 0:
                AbstractC0386p0 abstractC0386p0 = (AbstractC0386p0) this.f2072b;
                i7 = abstractC0386p0.f2130n;
                iM1346D = abstractC0386p0.m1346D();
                break;
            default:
                AbstractC0386p0 abstractC0386p02 = (AbstractC0386p0) this.f2072b;
                i7 = abstractC0386p02.f2131o;
                iM1346D = abstractC0386p02.m1344B();
                break;
        }
        return i7 - iM1346D;
    }

    /* renamed from: d */
    public int m1329d() {
        switch (this.f2071a) {
            case 0:
                return ((AbstractC0386p0) this.f2072b).m1345C();
            default:
                return ((AbstractC0386p0) this.f2072b).m1347E();
        }
    }
}
