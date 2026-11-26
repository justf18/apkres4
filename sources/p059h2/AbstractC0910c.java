package p059h2;

import android.app.Activity;
import android.app.SharedElementCallback;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.c */
/* loaded from: classes.dex */
public abstract class AbstractC0910c {
    /* renamed from: a */
    public static void m2589a(Object obj) {
        ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
    }

    /* renamed from: b */
    public static void m2590b(Activity activity, String[] strArr, int i7) {
        activity.requestPermissions(strArr, i7);
    }

    /* renamed from: c */
    public static boolean m2591c(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
