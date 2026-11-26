package p193z5;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.n */
/* loaded from: classes.dex */
public abstract class AbstractC2332n {

    /* renamed from: a */
    public static final C2333o f9484a;

    static {
        C2333o c2333o = null;
        try {
            c2333o = (C2333o) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c2333o == null) {
            c2333o = new C2333o();
        }
        f9484a = c2333o;
    }

    /* renamed from: a */
    public static C2322d m5105a(Class cls) {
        f9484a.getClass();
        return new C2322d(cls);
    }
}
