package p154t5;

import java.lang.reflect.Method;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t5.a */
/* loaded from: classes.dex */
public abstract class AbstractC1967a {

    /* renamed from: a */
    public static final Method f7931a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC2326h.m5096b(methods);
        int length = methods.length;
        int i7 = 0;
        while (true) {
            method = null;
            if (i7 >= length) {
                break;
            }
            Method method2 = methods[i7];
            if (AbstractC2326h.m5095a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC2326h.m5098d("getParameterTypes(...)", parameterTypes);
                if (AbstractC2326h.m5095a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i7++;
        }
        f7931a = method;
        int length2 = methods.length;
        for (int i8 = 0; i8 < length2 && !AbstractC2326h.m5095a(methods[i8].getName(), "getSuppressed"); i8++) {
        }
    }
}
