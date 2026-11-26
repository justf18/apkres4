package p087l;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.r3 */
/* loaded from: classes.dex */
public abstract class AbstractC1309r3 {

    /* renamed from: a */
    public static final Method f6407a;

    /* renamed from: b */
    public static final boolean f6408b;

    static {
        f6408b = Build.VERSION.SDK_INT >= 27;
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            f6407a = declaredMethod;
            if (declaredMethod.isAccessible()) {
                return;
            }
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
    }

    /* renamed from: a */
    public static boolean m3219a(View view) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(view) == 1;
    }
}
