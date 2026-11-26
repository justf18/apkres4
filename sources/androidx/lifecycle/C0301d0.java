package androidx.lifecycle;

import android.os.Handler;
import androidx.activity.RunnableC0064d;
import p001a0.C0001a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.d0 */
/* loaded from: classes.dex */
public final class C0301d0 implements InterfaceC0332t {

    /* renamed from: k */
    public static final C0301d0 f1737k = new C0301d0();

    /* renamed from: c */
    public int f1738c;

    /* renamed from: d */
    public int f1739d;

    /* renamed from: g */
    public Handler f1742g;

    /* renamed from: e */
    public boolean f1740e = true;

    /* renamed from: f */
    public boolean f1741f = true;

    /* renamed from: h */
    public final C0335v f1743h = new C0335v(this);

    /* renamed from: i */
    public final RunnableC0064d f1744i = new RunnableC0064d(7, this);

    /* renamed from: j */
    public final C0001a f1745j = new C0001a(2, this);

    /* renamed from: a */
    public final void m1022a() {
        int i7 = this.f1739d + 1;
        this.f1739d = i7;
        if (i7 == 1) {
            if (this.f1740e) {
                this.f1743h.m1045e(EnumC0318m.ON_RESUME);
                this.f1740e = false;
            } else {
                Handler handler = this.f1742g;
                AbstractC2326h.m5096b(handler);
                handler.removeCallbacks(this.f1744i);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0332t
    public final AbstractC0322o getLifecycle() {
        return this.f1743h;
    }
}
