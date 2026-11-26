package p062h5;

import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.a */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0941a implements View.OnFocusChangeListener {

    /* renamed from: c */
    public final /* synthetic */ int f5392c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC0955o f5393d;

    public /* synthetic */ ViewOnFocusChangeListenerC0941a(AbstractC0955o abstractC0955o, int i7) {
        this.f5392c = i7;
        this.f5393d = abstractC0955o;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z6) {
        switch (this.f5392c) {
            case 0:
                C0944d c0944d = (C0944d) this.f5393d;
                c0944d.m2650s(c0944d.m2651t());
                break;
            default:
                C0950j c0950j = (C0950j) this.f5393d;
                c0950j.f5421l = z6;
                c0950j.m2679p();
                if (!z6) {
                    c0950j.m2658s(false);
                    c0950j.f5422m = false;
                    break;
                }
                break;
        }
    }
}
