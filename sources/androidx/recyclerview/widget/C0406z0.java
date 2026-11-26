package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.z0 */
/* loaded from: classes.dex */
public final class C0406z0 {

    /* renamed from: a */
    public int f2214a;

    /* renamed from: b */
    public int f2215b;

    /* renamed from: c */
    public int f2216c;

    /* renamed from: d */
    public int f2217d;

    /* renamed from: e */
    public Interpolator f2218e;

    /* renamed from: f */
    public boolean f2219f;

    /* renamed from: a */
    public final void m1397a(RecyclerView recyclerView) {
        int i7 = this.f2217d;
        if (i7 >= 0) {
            this.f2217d = -1;
            recyclerView.m1155N(i7);
            this.f2219f = false;
        } else if (this.f2219f) {
            Interpolator interpolator = this.f2218e;
            if (interpolator != null && this.f2216c < 1) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int i8 = this.f2216c;
            if (i8 < 1) {
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            recyclerView.f1872e0.m1270b(this.f2214a, this.f2215b, i8, interpolator);
            this.f2219f = false;
        }
    }
}
