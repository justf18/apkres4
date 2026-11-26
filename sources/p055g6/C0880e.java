package p055g6;

import java.util.Iterator;
import java.util.List;
import p033e0.C0738c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.e */
/* loaded from: classes.dex */
public final class C0880e implements InterfaceC0882g {

    /* renamed from: a */
    public final /* synthetic */ int f5304a;

    /* renamed from: b */
    public final Object f5305b;

    public /* synthetic */ C0880e(int i7, Object obj) {
        this.f5304a = i7;
        this.f5305b = obj;
    }

    @Override // p055g6.InterfaceC0882g
    public final Iterator iterator() {
        switch (this.f5304a) {
            case 0:
                return new C0738c(this);
            case 1:
                return (Iterator) this.f5305b;
            default:
                return ((List) this.f5305b).iterator();
        }
    }
}
