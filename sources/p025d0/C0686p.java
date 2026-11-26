package p025d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.p */
/* loaded from: classes.dex */
public final class C0686p extends AbstractC0685o {

    /* renamed from: f */
    public final /* synthetic */ int f4326f;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4326f) {
            case 0:
                int i7 = this.f4325e;
                this.f4325e = i7 + 2;
                Object[] objArr = this.f4323c;
                return new C0671a(objArr[i7], objArr[i7 + 1]);
            case 1:
                int i8 = this.f4325e;
                this.f4325e = i8 + 2;
                return this.f4323c[i8];
            default:
                int i9 = this.f4325e;
                this.f4325e = i9 + 2;
                return this.f4323c[i9 + 1];
        }
    }
}
