package p059h2;

import android.app.AppOpsManager;
import android.content.Context;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.k */
/* loaded from: classes.dex */
public abstract class AbstractC0923k {
    /* renamed from: a */
    public static int m2602a(AppOpsManager appOpsManager, String str, int i7, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i7, str2);
    }

    /* renamed from: b */
    public static String m2603b(Context context) {
        return context.getOpPackageName();
    }

    /* renamed from: c */
    public static AppOpsManager m2604c(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }
}
