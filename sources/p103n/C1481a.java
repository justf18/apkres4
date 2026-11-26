package p103n;

import java.util.HashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n.a */
/* loaded from: classes.dex */
public final class C1481a extends C1486f {

    /* renamed from: g */
    public final HashMap f6773g = new HashMap();

    @Override // p103n.C1486f
    /* renamed from: a */
    public final C1483c mo3579a(Object obj) {
        return (C1483c) this.f6773g.get(obj);
    }

    @Override // p103n.C1486f
    /* renamed from: b */
    public final Object mo3580b(Object obj) {
        Object objMo3580b = super.mo3580b(obj);
        this.f6773g.remove(obj);
        return objMo3580b;
    }
}
