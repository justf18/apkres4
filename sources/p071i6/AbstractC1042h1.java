package p071i6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.h1 */
/* loaded from: classes.dex */
public abstract class AbstractC1042h1 {

    /* renamed from: a */
    public static final ThreadLocal f5715a = new ThreadLocal();

    /* renamed from: a */
    public static AbstractC1047j0 m2885a() {
        ThreadLocal threadLocal = f5715a;
        AbstractC1047j0 abstractC1047j0 = (AbstractC1047j0) threadLocal.get();
        if (abstractC1047j0 != null) {
            return abstractC1047j0;
        }
        C1028d c1028d = new C1028d(Thread.currentThread());
        threadLocal.set(c1028d);
        return c1028d;
    }
}
