package p095m;

import java.util.concurrent.Executors;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m.a */
/* loaded from: classes.dex */
public final class C1419a extends AbstractC0836a {

    /* renamed from: b */
    public static volatile C1419a f6697b;

    /* renamed from: a */
    public final Object f6698a;

    public C1419a(int i7) {
        switch (i7) {
            case 1:
                this.f6698a = new Object();
                Executors.newFixedThreadPool(4, new ThreadFactoryC1420b());
                break;
            default:
                this.f6698a = new C1419a(1);
                break;
        }
    }

    /* renamed from: k0 */
    public static C1419a m3404k0() {
        if (f6697b != null) {
            return f6697b;
        }
        synchronized (C1419a.class) {
            try {
                if (f6697b == null) {
                    f6697b = new C1419a(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6697b;
    }
}
