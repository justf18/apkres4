package androidx.compose.p008ui.platform;

import p071i6.InterfaceC1070t;
import p086k6.C1203b;
import p093l5.C1386i;
import p094l6.InterfaceC1398f;
import p102m6.AbstractC1463f;
import p124p5.InterfaceC1634d;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;
import p187z.C2237h1;
import p187z.InterfaceC2254n0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.n1 */
/* loaded from: classes.dex */
public final class C0165n1 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f825g;

    /* renamed from: h */
    public int f826h;

    /* renamed from: i */
    public Object f827i;

    /* renamed from: j */
    public Object f828j;

    /* renamed from: k */
    public final /* synthetic */ Object f829k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0165n1(Object obj, Object obj2, InterfaceC1634d interfaceC1634d, int i7) {
        super(2, interfaceC1634d);
        this.f825g = i7;
        this.f828j = obj;
        this.f829k = obj2;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f825g) {
            case 0:
                return new C0165n1((C1203b) this.f829k, interfaceC1634d);
            case 1:
                C0165n1 c0165n1 = new C0165n1((InterfaceC1398f) this.f828j, (AbstractC1463f) this.f829k, interfaceC1634d, 1);
                c0165n1.f827i = obj;
                return c0165n1;
            default:
                C0165n1 c0165n12 = new C0165n1((C2237h1) this.f828j, (InterfaceC2254n0) this.f829k, interfaceC1634d, 2);
                c0165n12.f827i = obj;
                return c0165n12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:37:0x00ae, B:48:0x00d7, B:50:0x00df, B:51:0x00ed, B:59:0x0104, B:45:0x00ca, B:61:0x0107, B:62:0x010b, B:63:0x010c, B:44:0x00c4, B:52:0x00ee, B:54:0x00fa), top: B:77:0x00a2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Type inference failed for: r4v6, types: [k6.p] */
    /* JADX WARN: Type inference failed for: r5v5, types: [i6.a, k6.n] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d4 -> B:48:0x00d7). Please report as a decompilation issue!!! */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0165n1.mo381h(java.lang.Object):java.lang.Object");
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1070t interfaceC1070t = (InterfaceC1070t) obj;
        InterfaceC1634d interfaceC1634d = (InterfaceC1634d) obj2;
        switch (this.f825g) {
        }
        return ((C0165n1) mo380e(interfaceC1070t, interfaceC1634d)).mo381h(C1386i.f6605a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0165n1(C1203b c1203b, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f825g = 0;
        this.f829k = c1203b;
    }
}
