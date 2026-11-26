package p079j6;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p048g.AbstractC0836a;
import p093l5.C1382e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j6.d */
/* loaded from: classes.dex */
public abstract class AbstractC1138d {

    /* renamed from: a */
    public static final /* synthetic */ int f5908a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objM2506t;
        try {
            objM2506t = new C1137c(m2985a(Looper.getMainLooper()));
        } catch (Throwable th) {
            objM2506t = AbstractC0836a.m2506t(th);
        }
        if (objM2506t instanceof C1382e) {
            objM2506t = null;
        }
    }

    /* renamed from: a */
    public static final Handler m2985a(Looper looper) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.os.Handler", objInvoke);
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
