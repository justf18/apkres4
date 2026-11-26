package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.emoji2.text.AbstractC0227g;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.b0 */
/* loaded from: classes.dex */
public class C0344b0 extends AbstractC0390r0 {

    /* renamed from: a */
    public RecyclerView f1946a;

    /* renamed from: b */
    public final C0363h1 f1947b = new C0363h1(this);

    /* renamed from: c */
    public C0405z f1948c;

    /* renamed from: d */
    public C0405z f1949d;

    /* renamed from: c */
    public static int m1251c(View view, AbstractC0227g abstractC0227g) {
        return ((abstractC0227g.mo812c(view) / 2) + abstractC0227g.mo814e(view)) - ((abstractC0227g.mo821l() / 2) + abstractC0227g.mo820k());
    }

    /* renamed from: d */
    public static View m1252d(AbstractC0386p0 abstractC0386p0, AbstractC0227g abstractC0227g) {
        int iM1367v = abstractC0386p0.m1367v();
        View view = null;
        if (iM1367v == 0) {
            return null;
        }
        int iMo821l = (abstractC0227g.mo821l() / 2) + abstractC0227g.mo820k();
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < iM1367v; i8++) {
            View viewM1365u = abstractC0386p0.m1365u(i8);
            int iAbs = Math.abs(((abstractC0227g.mo812c(viewM1365u) / 2) + abstractC0227g.mo814e(viewM1365u)) - iMo821l);
            if (iAbs < i7) {
                view = viewM1365u;
                i7 = iAbs;
            }
        }
        return view;
    }

    /* renamed from: a */
    public final void m1253a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1946a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        C0363h1 c0363h1 = this.f1947b;
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f1882j0;
            if (arrayList != null) {
                arrayList.remove(c0363h1);
            }
            this.f1946a.setOnFlingListener(null);
        }
        this.f1946a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f1946a.m1176h(c0363h1);
            this.f1946a.setOnFlingListener(this);
            new Scroller(this.f1946a.getContext(), new DecelerateInterpolator());
            m1258h();
        }
    }

    /* renamed from: b */
    public final int[] m1254b(AbstractC0386p0 abstractC0386p0, View view) {
        int[] iArr = new int[2];
        if (abstractC0386p0.mo1124d()) {
            iArr[0] = m1251c(view, m1256f(abstractC0386p0));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0386p0.mo1127e()) {
            iArr[1] = m1251c(view, m1257g(abstractC0386p0));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    /* renamed from: e */
    public View mo1255e(AbstractC0386p0 abstractC0386p0) {
        if (abstractC0386p0.mo1127e()) {
            return m1252d(abstractC0386p0, m1257g(abstractC0386p0));
        }
        if (abstractC0386p0.mo1124d()) {
            return m1252d(abstractC0386p0, m1256f(abstractC0386p0));
        }
        return null;
    }

    /* renamed from: f */
    public final AbstractC0227g m1256f(AbstractC0386p0 abstractC0386p0) {
        C0405z c0405z = this.f1949d;
        if (c0405z == null || ((AbstractC0386p0) c0405z.f1415b) != abstractC0386p0) {
            this.f1949d = new C0405z(abstractC0386p0, 0);
        }
        return this.f1949d;
    }

    /* renamed from: g */
    public final AbstractC0227g m1257g(AbstractC0386p0 abstractC0386p0) {
        C0405z c0405z = this.f1948c;
        if (c0405z == null || ((AbstractC0386p0) c0405z.f1415b) != abstractC0386p0) {
            this.f1948c = new C0405z(abstractC0386p0, 1);
        }
        return this.f1948c;
    }

    /* renamed from: h */
    public final void m1258h() {
        AbstractC0386p0 layoutManager;
        View viewMo1255e;
        RecyclerView recyclerView = this.f1946a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo1255e = mo1255e(layoutManager)) == null) {
            return;
        }
        int[] iArrM1254b = m1254b(layoutManager, viewMo1255e);
        int i7 = iArrM1254b[0];
        if (i7 == 0 && iArrM1254b[1] == 0) {
            return;
        }
        this.f1946a.m1170c0(i7, iArrM1254b[1], false);
    }
}
