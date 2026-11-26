package androidx.compose.p008ui.platform;

import java.lang.reflect.Method;
import p074j1.InterfaceC1104d;
import p170w0.InterfaceC2058h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.s2 */
/* loaded from: classes.dex */
public final class C0186s2 implements InterfaceC2058h, InterfaceC1104d, InterfaceC0122d2, InterfaceC0146i2, InterfaceC0117c2 {

    /* renamed from: a */
    public static final C0182r2 f910a = new C0182r2();

    /* renamed from: a */
    public static final boolean m624a() throws ClassNotFoundException {
        Class cls = AndroidComposeView.f566A0;
        try {
            if (AndroidComposeView.f566A0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                AndroidComposeView.f566A0 = cls2;
                AndroidComposeView.f567B0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = AndroidComposeView.f567B0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
