package p015b5;

import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC0518b0 {

    /* renamed from: c */
    public C0535p f2890c;

    /* renamed from: a */
    public boolean f2888a = false;

    /* renamed from: b */
    public boolean f2889b = false;

    /* renamed from: d */
    public RectF f2891d = new RectF();

    /* renamed from: e */
    public final Path f2892e = new Path();

    /* renamed from: a */
    public abstract void mo1735a(FrameLayout frameLayout);

    /* renamed from: b */
    public abstract boolean mo1736b();

    /* renamed from: c */
    public final void m1737c() {
        C0535p c0535p;
        RectF rectF = this.f2891d;
        if (rectF.left > rectF.right || rectF.top > rectF.bottom || (c0535p = this.f2890c) == null) {
            return;
        }
        AbstractC0536q.f2972a.m1778a(c0535p, 1.0f, rectF, null, this.f2892e);
    }
}
