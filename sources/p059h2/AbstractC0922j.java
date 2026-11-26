package p059h2;

import android.app.AppOpsManager;
import android.content.Context;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.j */
/* loaded from: classes.dex */
public abstract class AbstractC0922j {
    /* renamed from: a */
    public static <T> T m2598a(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* renamed from: b */
    public static int m2599b(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOp(str, str2);
    }

    /* renamed from: c */
    public static int m2600c(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    /* renamed from: d */
    public static String m2601d(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}
