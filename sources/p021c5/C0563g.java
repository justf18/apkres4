package p021c5;

import android.view.View;
import androidx.activity.RunnableC0064d;
import androidx.activity.RunnableC0071k;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p043f2.AbstractC0818b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c5.g */
/* loaded from: classes.dex */
public final class C0563g {

    /* renamed from: a */
    public final /* synthetic */ int f3043a;

    /* renamed from: b */
    public int f3044b;

    /* renamed from: c */
    public boolean f3045c;

    /* renamed from: d */
    public final Runnable f3046d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0818b f3047e;

    public C0563g(SideSheetBehavior sideSheetBehavior) {
        this.f3043a = 0;
        this.f3047e = sideSheetBehavior;
        this.f3046d = new RunnableC0064d(8, this);
    }

    /* renamed from: a */
    public final void m1790a(int i7) {
        int i8 = this.f3043a;
        Runnable runnable = this.f3046d;
        AbstractC0818b abstractC0818b = this.f3047e;
        switch (i8) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0818b;
                WeakReference weakReference = sideSheetBehavior.f3750r;
                if (weakReference != null && weakReference.get() != null) {
                    this.f3044b = i7;
                    if (!this.f3045c) {
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4282m((View) sideSheetBehavior.f3750r.get(), (RunnableC0064d) runnable);
                        this.f3045c = true;
                        break;
                    }
                }
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0818b;
                WeakReference weakReference2 = bottomSheetBehavior.f3210W;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f3044b = i7;
                    if (!this.f3045c) {
                        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4282m((View) bottomSheetBehavior.f3210W.get(), (RunnableC0071k) runnable);
                        this.f3045c = true;
                        break;
                    }
                }
                break;
        }
    }

    public C0563g(BottomSheetBehavior bottomSheetBehavior) {
        this.f3043a = 1;
        this.f3047e = bottomSheetBehavior;
        this.f3046d = new RunnableC0071k(3, this);
    }
}
