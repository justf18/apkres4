package p151t2;

import android.view.View;
import java.lang.ref.WeakReference;
import p085k5.C1200c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.g1 */
/* loaded from: classes.dex */
public final class C1886g1 {

    /* renamed from: a */
    public final WeakReference f7815a;

    public C1886g1(View view) {
        this.f7815a = new WeakReference(view);
    }

    /* renamed from: a */
    public final void m4265a(float f7) {
        View view = (View) this.f7815a.get();
        if (view != null) {
            view.animate().alpha(f7);
        }
    }

    /* renamed from: b */
    public final void m4266b() {
        View view = (View) this.f7815a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public final void m4267c(long j7) {
        View view = (View) this.f7815a.get();
        if (view != null) {
            view.animate().setDuration(j7);
        }
    }

    /* renamed from: d */
    public final void m4268d(InterfaceC1890h1 interfaceC1890h1) {
        View view = (View) this.f7815a.get();
        if (view != null) {
            if (interfaceC1890h1 != null) {
                view.animate().setListener(new C1200c(2, interfaceC1890h1, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* renamed from: e */
    public final void m4269e(float f7) {
        View view = (View) this.f7815a.get();
        if (view != null) {
            view.animate().translationY(f7);
        }
    }
}
