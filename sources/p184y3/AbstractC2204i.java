package p184y3;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p043f2.AbstractC0818b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y3.i */
/* loaded from: classes.dex */
public abstract class AbstractC2204i extends AbstractC0818b {

    /* renamed from: c */
    public C2205j f9072c;

    /* renamed from: d */
    public int f9073d = 0;

    public AbstractC2204i() {
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        mo4876x(coordinatorLayout, view, i7);
        if (this.f9072c == null) {
            this.f9072c = new C2205j(view);
        }
        C2205j c2205j = this.f9072c;
        View view2 = c2205j.f9074a;
        c2205j.f9075b = view2.getTop();
        c2205j.f9076c = view2.getLeft();
        this.f9072c.m4879a();
        int i8 = this.f9073d;
        if (i8 == 0) {
            return true;
        }
        this.f9072c.m4880b(i8);
        this.f9073d = 0;
        return true;
    }

    /* renamed from: w */
    public final int m4878w() {
        C2205j c2205j = this.f9072c;
        if (c2205j != null) {
            return c2205j.f9077d;
        }
        return 0;
    }

    /* renamed from: x */
    public void mo4876x(CoordinatorLayout coordinatorLayout, View view, int i7) {
        coordinatorLayout.m754u(i7, view);
    }

    public AbstractC2204i(int i7) {
    }
}
