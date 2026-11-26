package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC0297b0 {
    /* renamed from: a */
    public static final void m1019a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        AbstractC2326h.m5099e("activity", activity);
        AbstractC2326h.m5099e("callback", activityLifecycleCallbacks);
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
