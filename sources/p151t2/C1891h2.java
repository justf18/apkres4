package p151t2;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p121p1.AbstractC1593j;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.h2 */
/* loaded from: classes.dex */
public final class C1891h2 extends AbstractC1593j {

    /* renamed from: k */
    public final WindowInsetsController f7817k;

    /* renamed from: l */
    public final C1732b f7818l;

    /* renamed from: m */
    public Window f7819m;

    public C1891h2(WindowInsetsController windowInsetsController, C1732b c1732b) {
        this.f7817k = windowInsetsController;
        this.f7818l = c1732b;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: M */
    public final void mo3804M(int i7) {
        if ((i7 & 8) != 0) {
            ((C1732b) this.f7818l.f7427d).mo4034t();
        }
        this.f7817k.hide(i7 & (-9));
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: h0 */
    public final void mo3810h0(boolean z6) {
        Window window = this.f7819m;
        if (z6) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f7817k.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f7817k.setSystemBarsAppearance(0, 16);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: i0 */
    public final void mo3811i0(boolean z6) {
        Window window = this.f7819m;
        if (z6) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f7817k.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f7817k.setSystemBarsAppearance(0, 8);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: l0 */
    public final void mo3812l0() {
        this.f7817k.setSystemBarsBehavior(2);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: o0 */
    public final void mo3815o0() {
        ((C1732b) this.f7818l.f7427d).mo4037z();
        this.f7817k.show(0);
    }
}
