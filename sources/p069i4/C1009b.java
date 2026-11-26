package p069i4;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import p138r4.C1763b0;
import p138r4.InterfaceC1761a0;
import p179x4.AbstractC2167e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i4.b */
/* loaded from: classes.dex */
public final class C1009b extends AbstractC2167e {

    /* renamed from: a */
    public final /* synthetic */ int f5621a;

    /* renamed from: b */
    public final /* synthetic */ Object f5622b;

    public /* synthetic */ C1009b(int i7, Object obj) {
        this.f5621a = i7;
        this.f5622b = obj;
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: g */
    public final void mo2805g(int i7) {
        switch (this.f5621a) {
            case 0:
                break;
            default:
                C1763b0 c1763b0 = (C1763b0) this.f5622b;
                c1763b0.f7544e = true;
                InterfaceC1761a0 interfaceC1761a0 = (InterfaceC1761a0) c1763b0.f7545f.get();
                if (interfaceC1761a0 != null) {
                    interfaceC1761a0.mo1746a();
                    break;
                }
                break;
        }
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: h */
    public final void mo2806h(Typeface typeface, boolean z6) {
        switch (this.f5621a) {
            case 0:
                Chip chip = (Chip) this.f5622b;
                C1012e c1012e = chip.f3337g;
                chip.setText(c1012e.f5637F0 ? c1012e.f5640H : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z6) {
                    C1763b0 c1763b0 = (C1763b0) this.f5622b;
                    c1763b0.f7544e = true;
                    InterfaceC1761a0 interfaceC1761a0 = (InterfaceC1761a0) c1763b0.f7545f.get();
                    if (interfaceC1761a0 != null) {
                        interfaceC1761a0.mo1746a();
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: i */
    private final void m2804i(int i7) {
    }
}
