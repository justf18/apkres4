package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import p001a0.C0001a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.g0 */
/* loaded from: classes.dex */
public class FragmentC0307g0 extends Fragment {

    /* renamed from: d */
    public static final /* synthetic */ int f1747d = 0;

    /* renamed from: c */
    public C0001a f1748c;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: androidx.lifecycle.g0$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C0305f0 Companion = new C0305f0();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC2326h.m5099e("activity", activity);
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC2326h.m5099e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
            int i7 = FragmentC0307g0.f1747d;
            AbstractC0303e0.m1023a(activity, EnumC0318m.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC2326h.m5099e("activity", activity);
            AbstractC2326h.m5099e("bundle", bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC2326h.m5099e("activity", activity);
        }
    }

    /* renamed from: a */
    public final void m1025a(EnumC0318m enumC0318m) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC2326h.m5098d("activity", activity);
            AbstractC0303e0.m1023a(activity, enumC0318m);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m1025a(EnumC0318m.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m1025a(EnumC0318m.ON_DESTROY);
        this.f1748c = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m1025a(EnumC0318m.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0001a c0001a = this.f1748c;
        if (c0001a != null) {
            ((C0301d0) c0001a.f9d).m1022a();
        }
        m1025a(EnumC0318m.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0001a c0001a = this.f1748c;
        if (c0001a != null) {
            C0301d0 c0301d0 = (C0301d0) c0001a.f9d;
            int i7 = c0301d0.f1738c + 1;
            c0301d0.f1738c = i7;
            if (i7 == 1 && c0301d0.f1741f) {
                c0301d0.f1743h.m1045e(EnumC0318m.ON_START);
                c0301d0.f1741f = false;
            }
        }
        m1025a(EnumC0318m.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m1025a(EnumC0318m.ON_STOP);
    }
}
