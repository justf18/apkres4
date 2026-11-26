package p075j2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1119b {
    /* renamed from: a */
    public static File m2973a(Context context) {
        return context.getCodeCacheDir();
    }

    /* renamed from: b */
    public static Drawable m2974b(Context context, int i7) {
        return context.getDrawable(i7);
    }

    /* renamed from: c */
    public static File m2975c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
