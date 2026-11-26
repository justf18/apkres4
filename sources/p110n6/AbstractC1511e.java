package p110n6;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import p055g6.AbstractC0884i;
import p055g6.C0876a;
import p055g6.C0880e;
import p079j6.C1136b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.e */
/* loaded from: classes.dex */
public abstract class AbstractC1511e {

    /* renamed from: a */
    public static final List f6854a;

    static {
        try {
            Iterator it = Arrays.asList(new C1136b()).iterator();
            AbstractC2326h.m5099e("<this>", it);
            f6854a = AbstractC0884i.m2564l0(new C0876a(new C0880e(1, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
