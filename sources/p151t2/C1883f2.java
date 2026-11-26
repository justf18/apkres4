package p151t2;

import android.view.View;
import android.view.Window;
import p121p1.AbstractC1593j;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.f2 */
/* loaded from: classes.dex */
public class C1883f2 extends AbstractC1593j {

    /* renamed from: k */
    public final Window f7813k;

    /* renamed from: l */
    public final C1732b f7814l;

    public C1883f2(Window window, C1732b c1732b) {
        this.f7813k = window;
        this.f7814l = c1732b;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: M */
    public final void mo3804M(int i7) {
        for (int i8 = 1; i8 <= 256; i8 <<= 1) {
            if ((i7 & i8) != 0) {
                if (i8 == 1) {
                    m4262s0(4);
                } else if (i8 == 2) {
                    m4262s0(2);
                } else if (i8 == 8) {
                    ((C1732b) this.f7814l.f7427d).mo4034t();
                }
            }
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: i0 */
    public final void mo3811i0(boolean z6) {
        if (!z6) {
            m4263t0(8192);
            return;
        }
        Window window = this.f7813k;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        m4262s0(8192);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: l0 */
    public final void mo3812l0() {
        m4263t0(2048);
        m4262s0(4096);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: o0 */
    public final void mo3815o0() {
        for (int i7 = 1; i7 <= 256; i7 <<= 1) {
            if ((8 & i7) != 0) {
                if (i7 == 1) {
                    m4263t0(4);
                    this.f7813k.clearFlags(1024);
                } else if (i7 == 2) {
                    m4263t0(2);
                } else if (i7 == 8) {
                    ((C1732b) this.f7814l.f7427d).mo4037z();
                }
            }
        }
    }

    /* renamed from: s0 */
    public final void m4262s0(int i7) {
        View decorView = this.f7813k.getDecorView();
        decorView.setSystemUiVisibility(i7 | decorView.getSystemUiVisibility());
    }

    /* renamed from: t0 */
    public final void m4263t0(int i7) {
        View decorView = this.f7813k.getDecorView();
        decorView.setSystemUiVisibility((~i7) & decorView.getSystemUiVisibility());
    }
}
