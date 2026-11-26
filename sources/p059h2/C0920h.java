package p059h2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import p005a4.RunnableC0049c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.h */
/* loaded from: classes.dex */
public final class C0920h implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Object f5364a;

    /* renamed from: b */
    public Activity f5365b;

    /* renamed from: c */
    public final int f5366c;

    /* renamed from: d */
    public boolean f5367d = false;

    /* renamed from: e */
    public boolean f5368e = false;

    /* renamed from: f */
    public boolean f5369f = false;

    public C0920h(Activity activity) {
        this.f5365b = activity;
        this.f5366c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f5365b == activity) {
            this.f5365b = null;
            this.f5368e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f5368e || this.f5369f || this.f5367d) {
            return;
        }
        Object obj = this.f5364a;
        try {
            Object obj2 = AbstractC0921i.f5372c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f5366c) {
                AbstractC0921i.f5376g.postAtFrontOfQueue(new RunnableC0049c(4, AbstractC0921i.f5371b.get(activity), obj2));
                this.f5369f = true;
                this.f5364a = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f5365b == activity) {
            this.f5367d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
