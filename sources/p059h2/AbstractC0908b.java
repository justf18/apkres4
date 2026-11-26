package p059h2;

import android.app.Activity;
import android.app.SharedElementCallback;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.b */
/* loaded from: classes.dex */
public abstract class AbstractC0908b {
    /* renamed from: a */
    public static void m2580a(Activity activity) {
        activity.finishAfterTransition();
    }

    /* renamed from: b */
    public static void m2581b(Activity activity) {
        activity.postponeEnterTransition();
    }

    /* renamed from: c */
    public static void m2582c(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setEnterSharedElementCallback(sharedElementCallback);
    }

    /* renamed from: d */
    public static void m2583d(Activity activity, SharedElementCallback sharedElementCallback) {
        activity.setExitSharedElementCallback(sharedElementCallback);
    }

    /* renamed from: e */
    public static void m2584e(Activity activity) {
        activity.startPostponedEnterTransition();
    }
}
