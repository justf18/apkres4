package p059h2;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.s */
/* loaded from: classes.dex */
public abstract class AbstractC0931s {
    /* renamed from: a */
    public static Intent m2607a(Activity activity) {
        return activity.getParentActivityIntent();
    }

    /* renamed from: b */
    public static boolean m2608b(Activity activity, Intent intent) {
        return activity.navigateUpTo(intent);
    }

    /* renamed from: c */
    public static boolean m2609c(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
