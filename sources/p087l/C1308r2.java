package p087l;

import android.os.Build;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.r2 */
/* loaded from: classes.dex */
public final class C1308r2 {

    /* renamed from: a */
    public Method f6404a;

    /* renamed from: b */
    public Method f6405b;

    /* renamed from: c */
    public Method f6406c;

    public C1308r2(Method method, Method method2, Method method3) {
        this.f6404a = method;
        this.f6405b = method2;
        this.f6406c = method3;
    }

    /* renamed from: a */
    public static void m3218a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
