package p110n6;

import p071i6.AbstractC1019a;
import p071i6.AbstractC1074v;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1639i;
import p139r5.AbstractC1797c;
import p139r5.InterfaceC1798d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.s */
/* loaded from: classes.dex */
public class C1525s extends AbstractC1019a implements InterfaceC1798d {

    /* renamed from: f */
    public final AbstractC1797c f6882f;

    public C1525s(InterfaceC1639i interfaceC1639i, AbstractC1797c abstractC1797c) {
        super(interfaceC1639i, true);
        this.f6882f = abstractC1797c;
    }

    @Override // p071i6.C1081y0
    /* renamed from: J */
    public final boolean mo2939J() {
        return true;
    }

    @Override // p139r5.InterfaceC1798d
    /* renamed from: a */
    public final InterfaceC1798d mo2864a() {
        AbstractC1797c abstractC1797c = this.f6882f;
        if (abstractC1797c != null) {
            return abstractC1797c;
        }
        return null;
    }

    @Override // p071i6.C1081y0
    /* renamed from: k */
    public void mo2858k(Object obj) {
        AbstractC1507a.m3618g(AbstractC1074v.m2918k(obj), AbstractC1593j.m3757O(this.f6882f));
    }

    @Override // p071i6.C1081y0
    /* renamed from: m */
    public void mo2900m(Object obj) {
        this.f6882f.mo2562g(AbstractC1074v.m2918k(obj));
    }
}
