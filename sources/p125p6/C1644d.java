package p125p6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.d */
/* loaded from: classes.dex */
public final class C1644d extends AbstractC1647g {

    /* renamed from: f */
    public static final C1644d f7154f;

    static {
        int i7 = AbstractC1651k.f7163c;
        int i8 = AbstractC1651k.f7164d;
        long j7 = AbstractC1651k.f7165e;
        String str = AbstractC1651k.f7161a;
        C1644d c1644d = new C1644d();
        c1644d.f7156e = new ExecutorC1642b(i7, i8, j7, str);
        f7154f = c1644d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p071i6.AbstractC1064q
    public final String toString() {
        return "Dispatchers.Default";
    }
}
