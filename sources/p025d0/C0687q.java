package p025d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.q */
/* loaded from: classes.dex */
public final class C0687q extends AbstractC0685o {

    /* renamed from: f */
    public final C0677g f4327f;

    public C0687q(C0677g c0677g) {
        this.f4327f = c0677g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f4325e;
        this.f4325e = i7 + 2;
        Object[] objArr = this.f4323c;
        return new C0672b(this.f4327f, objArr[i7], objArr[i7 + 1]);
    }
}
