package p087l;

import androidx.appcompat.widget.AppCompatSpinner;
import p080k.InterfaceC1146d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.c0 */
/* loaded from: classes.dex */
public final class C1231c0 extends AbstractViewOnTouchListenerC1302q1 {

    /* renamed from: l */
    public final /* synthetic */ C1266j0 f6230l;

    /* renamed from: m */
    public final /* synthetic */ AppCompatSpinner f6231m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231c0(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, C1266j0 c1266j0) {
        super(appCompatSpinner2);
        this.f6231m = appCompatSpinner;
        this.f6230l = c1266j0;
    }

    @Override // p087l.AbstractViewOnTouchListenerC1302q1
    /* renamed from: b */
    public final InterfaceC1146d0 mo2989b() {
        return this.f6230l;
    }

    @Override // p087l.AbstractViewOnTouchListenerC1302q1
    /* renamed from: c */
    public final boolean mo2990c() {
        AppCompatSpinner appCompatSpinner = this.f6231m;
        if (appCompatSpinner.getInternalPopup().mo3162b()) {
            return true;
        }
        appCompatSpinner.f353h.mo3169m(AbstractC1241e0.m3152b(appCompatSpinner), AbstractC1241e0.m3151a(appCompatSpinner));
        return true;
    }
}
