package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.FragmentC0307g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC0303e0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m1023a(Activity activity, EnumC0318m enumC0318m) {
        AbstractC2326h.m5099e("event", enumC0318m);
        if (activity instanceof InterfaceC0332t) {
            AbstractC0322o lifecycle = ((InterfaceC0332t) activity).getLifecycle();
            if (lifecycle instanceof C0335v) {
                ((C0335v) lifecycle).m1045e(enumC0318m);
            }
        }
    }

    /* renamed from: b */
    public static void m1024b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC0307g0.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC0307g0.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0307g0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
