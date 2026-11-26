package p144s2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s2.d */
/* loaded from: classes.dex */
public final class C1843d extends C1842c {

    /* renamed from: c */
    public final Object f7768c;

    public C1843d(int i7) {
        super(i7);
        this.f7768c = new Object();
    }

    @Override // p144s2.C1842c
    /* renamed from: a */
    public final Object mo4192a() {
        Object objMo4192a;
        synchronized (this.f7768c) {
            objMo4192a = super.mo4192a();
        }
        return objMo4192a;
    }

    @Override // p144s2.C1842c
    /* renamed from: c */
    public final boolean mo4194c(Object obj) {
        boolean zMo4194c;
        synchronized (this.f7768c) {
            zMo4194c = super.mo4194c(obj);
        }
        return zMo4194c;
    }
}
