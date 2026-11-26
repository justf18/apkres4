package p151t2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.p008ui.platform.C0170o2;
import java.util.Objects;
import java.util.WeakHashMap;
import p027d2.C0703g;
import p085k5.C1200c;
import p090l2.C1353c;
import p129q2.RunnableC1704j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.l1 */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC1904l1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final C0703g f7827a;

    /* renamed from: b */
    public C1879e2 f7828b;

    public ViewOnApplyWindowInsetsListenerC1904l1(View view, C0703g c0703g) {
        C1879e2 c1879e2Mo4420b;
        this.f7827a = c0703g;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        C1879e2 c1879e2M4365a = AbstractC1912o0.m4365a(view);
        if (c1879e2M4365a != null) {
            int i7 = Build.VERSION.SDK_INT;
            c1879e2Mo4420b = (i7 >= 30 ? new C1931u1(c1879e2M4365a) : i7 >= 29 ? new C1928t1(c1879e2M4365a) : new C1925s1(c1879e2M4365a)).mo4420b();
        } else {
            c1879e2Mo4420b = null;
        }
        this.f7828b = c1879e2Mo4420b;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.f7828b = C1879e2.m4254h(view, windowInsets);
            return C1907m1.m4336i(view, windowInsets);
        }
        C1879e2 c1879e2M4254h = C1879e2.m4254h(view, windowInsets);
        C1867b2 c1867b2 = c1879e2M4254h.f7805a;
        if (this.f7828b == null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            this.f7828b = AbstractC1912o0.m4365a(view);
        }
        if (this.f7828b == null) {
            this.f7828b = c1879e2M4254h;
            return C1907m1.m4336i(view, windowInsets);
        }
        C0703g c0703gM4337j = C1907m1.m4337j(view);
        if (c0703gM4337j != null && Objects.equals((WindowInsets) c0703gM4337j.f4429c, windowInsets)) {
            return C1907m1.m4336i(view, windowInsets);
        }
        C1879e2 c1879e2 = this.f7828b;
        int i7 = 0;
        for (int i8 = 1; i8 <= 256; i8 <<= 1) {
            if (!c1867b2.mo4215f(i8).equals(c1879e2.f7805a.mo4215f(i8))) {
                i7 |= i8;
            }
        }
        if (i7 == 0) {
            return C1907m1.m4336i(view, windowInsets);
        }
        C1879e2 c1879e22 = this.f7828b;
        C1919q1 c1919q1 = new C1919q1(i7, (i7 & 8) != 0 ? c1867b2.mo4215f(8).f6532d > c1879e22.f7805a.mo4215f(8).f6532d ? C1907m1.f7832e : C1907m1.f7833f : C1907m1.f7834g, 160L);
        c1919q1.f7851a.mo4372d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1919q1.f7851a.mo4369a());
        C1353c c1353cMo4215f = c1867b2.mo4215f(i7);
        C1353c c1353cMo4215f2 = c1879e22.f7805a.mo4215f(i7);
        int iMin = Math.min(c1353cMo4215f.f6529a, c1353cMo4215f2.f6529a);
        int i9 = c1353cMo4215f.f6530b;
        int i10 = c1353cMo4215f2.f6530b;
        int iMin2 = Math.min(i9, i10);
        int i11 = c1353cMo4215f.f6531c;
        int i12 = c1353cMo4215f2.f6531c;
        int iMin3 = Math.min(i11, i12);
        int i13 = c1353cMo4215f.f6532d;
        int i14 = i7;
        int i15 = c1353cMo4215f2.f6532d;
        C0170o2 c0170o2 = new C0170o2(25, C1353c.m3332b(iMin, iMin2, iMin3, Math.min(i13, i15)), C1353c.m3332b(Math.max(c1353cMo4215f.f6529a, c1353cMo4215f2.f6529a), Math.max(i9, i10), Math.max(i11, i12), Math.max(i13, i15)));
        C1907m1.m4333f(view, windowInsets, false);
        duration.addUpdateListener(new C1901k1(c1919q1, c1879e2M4254h, c1879e22, i14, view));
        duration.addListener(new C1200c(3, c1919q1, view));
        ViewTreeObserverOnPreDrawListenerC1944z.m4458a(view, new RunnableC1704j(view, c1919q1, c0170o2, duration));
        this.f7828b = c1879e2M4254h;
        return C1907m1.m4336i(view, windowInsets);
    }
}
