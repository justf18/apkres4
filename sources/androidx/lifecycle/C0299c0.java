package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.c0 */
/* loaded from: classes.dex */
public final class C0299c0 extends AbstractC0306g {
    final /* synthetic */ C0301d0 this$0;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: androidx.lifecycle.c0$a */
    public static final class a extends AbstractC0306g {
        final /* synthetic */ C0301d0 this$0;

        public a(C0301d0 c0301d0) {
            this.this$0 = c0301d0;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            this.this$0.m1022a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            C0301d0 c0301d0 = this.this$0;
            int i7 = c0301d0.f1738c + 1;
            c0301d0.f1738c = i7;
            if (i7 == 1 && c0301d0.f1741f) {
                c0301d0.f1743h.m1045e(EnumC0318m.ON_START);
                c0301d0.f1741f = false;
            }
        }
    }

    public C0299c0(C0301d0 c0301d0) {
        this.this$0 = c0301d0;
    }

    @Override // androidx.lifecycle.AbstractC0306g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC2326h.m5099e("activity", activity);
        if (Build.VERSION.SDK_INT < 29) {
            int i7 = FragmentC0307g0.f1747d;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.lifecycle.ReportFragment", fragmentFindFragmentByTag);
            ((FragmentC0307g0) fragmentFindFragmentByTag).f1748c = this.this$0.f1745j;
        }
    }

    @Override // androidx.lifecycle.AbstractC0306g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC2326h.m5099e("activity", activity);
        C0301d0 c0301d0 = this.this$0;
        int i7 = c0301d0.f1739d - 1;
        c0301d0.f1739d = i7;
        if (i7 == 0) {
            Handler handler = c0301d0.f1742g;
            AbstractC2326h.m5096b(handler);
            handler.postDelayed(c0301d0.f1744i, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC2326h.m5099e("activity", activity);
        AbstractC0297b0.m1019a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0306g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC2326h.m5099e("activity", activity);
        C0301d0 c0301d0 = this.this$0;
        int i7 = c0301d0.f1738c - 1;
        c0301d0.f1738c = i7;
        if (i7 == 0 && c0301d0.f1740e) {
            c0301d0.f1743h.m1045e(EnumC0318m.ON_STOP);
            c0301d0.f1741f = true;
        }
    }
}
