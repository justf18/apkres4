package p123p4;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.p */
/* loaded from: classes.dex */
public final class C1626p extends AbstractC1627q {

    /* renamed from: e */
    public final /* synthetic */ int f7078e;

    /* renamed from: f */
    public final /* synthetic */ C1630t f7079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1626p(C1630t c1630t, int i7) {
        super(c1630t);
        this.f7078e = i7;
        this.f7079f = c1630t;
    }

    @Override // p123p4.AbstractC1627q
    /* renamed from: a */
    public final float mo3845a() {
        float f7;
        float f8;
        switch (this.f7078e) {
            case 0:
                C1630t c1630t = this.f7079f;
                f7 = c1630t.f7104h;
                f8 = c1630t.f7105i;
                break;
            case 1:
                C1630t c1630t2 = this.f7079f;
                f7 = c1630t2.f7104h;
                f8 = c1630t2.f7106j;
                break;
            default:
                return this.f7079f.f7104h;
        }
        return f7 + f8;
    }
}
