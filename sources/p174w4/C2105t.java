package p174w4;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.t */
/* loaded from: classes.dex */
public final class C2105t extends AbstractC2089d {

    /* renamed from: g */
    public int f8375g;

    /* renamed from: h */
    public int f8376h;

    /* renamed from: i */
    public boolean f8377i;

    @Override // p174w4.AbstractC2089d
    /* renamed from: a */
    public final void mo4641a() {
        if (this.f8375g == 0) {
            if (this.f8298b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f8299c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
