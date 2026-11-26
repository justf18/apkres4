package androidx.recyclerview.widget;

import android.view.View;
import androidx.emoji2.text.AbstractC0227g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
public final class C0395u {

    /* renamed from: a */
    public AbstractC0227g f2162a;

    /* renamed from: b */
    public int f2163b;

    /* renamed from: c */
    public int f2164c;

    /* renamed from: d */
    public boolean f2165d;

    /* renamed from: e */
    public boolean f2166e;

    public C0395u() {
        m1378d();
    }

    /* renamed from: a */
    public final void m1375a() {
        this.f2164c = this.f2165d ? this.f2162a.mo816g() : this.f2162a.mo820k();
    }

    /* renamed from: b */
    public final void m1376b(int i7, View view) {
        if (this.f2165d) {
            int iMo811b = this.f2162a.mo811b(view);
            AbstractC0227g abstractC0227g = this.f2162a;
            this.f2164c = (Integer.MIN_VALUE == abstractC0227g.f1414a ? 0 : abstractC0227g.mo821l() - abstractC0227g.f1414a) + iMo811b;
        } else {
            this.f2164c = this.f2162a.mo814e(view);
        }
        this.f2163b = i7;
    }

    /* renamed from: c */
    public final void m1377c(int i7, View view) {
        AbstractC0227g abstractC0227g = this.f2162a;
        int iMo821l = Integer.MIN_VALUE == abstractC0227g.f1414a ? 0 : abstractC0227g.mo821l() - abstractC0227g.f1414a;
        if (iMo821l >= 0) {
            m1376b(i7, view);
            return;
        }
        this.f2163b = i7;
        if (!this.f2165d) {
            int iMo814e = this.f2162a.mo814e(view);
            int iMo820k = iMo814e - this.f2162a.mo820k();
            this.f2164c = iMo814e;
            if (iMo820k > 0) {
                int iMo816g = (this.f2162a.mo816g() - Math.min(0, (this.f2162a.mo816g() - iMo821l) - this.f2162a.mo811b(view))) - (this.f2162a.mo812c(view) + iMo814e);
                if (iMo816g < 0) {
                    this.f2164c -= Math.min(iMo820k, -iMo816g);
                    return;
                }
                return;
            }
            return;
        }
        int iMo816g2 = (this.f2162a.mo816g() - iMo821l) - this.f2162a.mo811b(view);
        this.f2164c = this.f2162a.mo816g() - iMo816g2;
        if (iMo816g2 > 0) {
            int iMo812c = this.f2164c - this.f2162a.mo812c(view);
            int iMo820k2 = this.f2162a.mo820k();
            int iMin = iMo812c - (Math.min(this.f2162a.mo814e(view) - iMo820k2, 0) + iMo820k2);
            if (iMin < 0) {
                this.f2164c = Math.min(iMo816g2, -iMin) + this.f2164c;
            }
        }
    }

    /* renamed from: d */
    public final void m1378d() {
        this.f2163b = -1;
        this.f2164c = Integer.MIN_VALUE;
        this.f2165d = false;
        this.f2166e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f2163b + ", mCoordinate=" + this.f2164c + ", mLayoutFromEnd=" + this.f2165d + ", mValid=" + this.f2166e + '}';
    }
}
