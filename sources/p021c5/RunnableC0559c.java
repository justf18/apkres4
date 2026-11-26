package p021c5;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p083k2.AbstractC1181b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c5.c */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0559c implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f3033c;

    /* renamed from: d */
    public final /* synthetic */ int f3034d;

    /* renamed from: e */
    public final /* synthetic */ Object f3035e;

    public /* synthetic */ RunnableC0559c(int i7, int i8, Object obj) {
        this.f3033c = i8;
        this.f3035e = obj;
        this.f3034d = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3033c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3035e;
                View view = (View) sideSheetBehavior.f3750r.get();
                if (view != null) {
                    sideSheetBehavior.m2014z(view, this.f3034d, false);
                    break;
                }
                break;
            default:
                ((AbstractC1181b) this.f3035e).mo3078g(this.f3034d);
                break;
        }
    }
}
