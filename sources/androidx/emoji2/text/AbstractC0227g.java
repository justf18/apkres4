package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.C0405z;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.g */
/* loaded from: classes.dex */
public abstract class AbstractC0227g {

    /* renamed from: a */
    public int f1414a;

    /* renamed from: b */
    public final Object f1415b;

    /* renamed from: c */
    public final Object f1416c;

    public AbstractC0227g(AbstractC0386p0 abstractC0386p0) {
        this.f1414a = Integer.MIN_VALUE;
        this.f1416c = new Rect();
        this.f1415b = abstractC0386p0;
    }

    /* renamed from: a */
    public static AbstractC0227g m810a(AbstractC0386p0 abstractC0386p0, int i7) {
        if (i7 == 0) {
            return new C0405z(abstractC0386p0, 0);
        }
        if (i7 == 1) {
            return new C0405z(abstractC0386p0, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: b */
    public abstract int mo811b(View view);

    /* renamed from: c */
    public abstract int mo812c(View view);

    /* renamed from: d */
    public abstract int mo813d(View view);

    /* renamed from: e */
    public abstract int mo814e(View view);

    /* renamed from: f */
    public abstract int mo815f();

    /* renamed from: g */
    public abstract int mo816g();

    /* renamed from: h */
    public abstract int mo817h();

    /* renamed from: i */
    public abstract int mo818i();

    /* renamed from: j */
    public abstract int mo819j();

    /* renamed from: k */
    public abstract int mo820k();

    /* renamed from: l */
    public abstract int mo821l();

    /* renamed from: m */
    public abstract int mo822m(View view);

    /* renamed from: n */
    public abstract int mo823n(View view);

    /* renamed from: o */
    public abstract void mo824o(int i7);

    public AbstractC0227g(InterfaceC0231k interfaceC0231k) {
        this.f1414a = 0;
        this.f1416c = new C0222d();
        this.f1415b = interfaceC0231k;
    }
}
