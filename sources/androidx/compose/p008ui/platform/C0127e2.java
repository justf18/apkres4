package androidx.compose.p008ui.platform;

import com.google.android.material.carousel.MaskableFrameLayout;
import p015b5.C0515a;
import p015b5.C0519c;
import p015b5.InterfaceC0521d;
import p015b5.InterfaceC0534o;
import p062h5.InterfaceC0965y;
import p127q0.InterfaceC1682h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.e2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C0127e2 implements InterfaceC0534o, InterfaceC0965y, InterfaceC1682h {

    /* renamed from: a */
    public final /* synthetic */ int f760a;

    public /* synthetic */ C0127e2(int i7) {
        this.f760a = i7;
    }

    @Override // p015b5.InterfaceC0534o
    /* renamed from: a */
    public InterfaceC0521d mo387a(InterfaceC0521d interfaceC0521d) {
        int i7 = MaskableFrameLayout.f3304h;
        return interfaceC0521d instanceof C0515a ? new C0519c(((C0515a) interfaceC0521d).f2885a) : interfaceC0521d;
    }

    @Override // p127q0.InterfaceC1682h
    /* renamed from: b */
    public double mo388b(double d7) {
        double d8;
        switch (this.f760a) {
            case 3:
                double dPow = d7 < 0.0d ? -d7 : d7;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d8 = 0.9478672985781991d;
                } else {
                    d8 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d8, d7);
            case 4:
                double d9 = d7 < 0.0d ? -d7 : d7;
                return Math.copySign(d9 >= 0.04045d ? Math.pow((0.9478672985781991d * d9) + 0.05213270142180095d, 2.4d) : d9 * 0.07739938080495357d, d7);
            default:
                return d7;
        }
    }
}
