package p110n6;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import p055g6.AbstractC0884i;
import p055g6.C0876a;
import p055g6.C0880e;
import p079j6.AbstractC1138d;
import p079j6.C1135a;
import p079j6.C1137c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.n */
/* loaded from: classes.dex */
public abstract class AbstractC1520n {

    /* renamed from: a */
    public static final C1137c f6880a;

    static {
        String property;
        int i7 = AbstractC1528v.f6886a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C1135a()).iterator();
            AbstractC2326h.m5099e("<this>", it);
            Iterator it2 = AbstractC0884i.m2564l0(new C0876a(new C0880e(1, it))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C1135a) next).getClass();
                    do {
                        ((C1135a) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C1135a) next) == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                throw new IllegalStateException("The main looper is not available");
            }
            f6880a = new C1137c(AbstractC1138d.m2985a(mainLooper));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
