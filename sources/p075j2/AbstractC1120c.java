package p075j2;

import android.content.Context;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j2.c */
/* loaded from: classes.dex */
public abstract class AbstractC1120c {
    /* renamed from: a */
    public static int m2976a(Context context, int i7) {
        return context.getColor(i7);
    }

    /* renamed from: b */
    public static <T> T m2977b(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* renamed from: c */
    public static String m2978c(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}
