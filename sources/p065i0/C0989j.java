package p065i0;

import p055g6.C0883h;
import p093l5.C1386i;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p139r5.AbstractC1795a;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2332n;
import p193z5.C2333o;
import p193z5.InterfaceC2324f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.j */
/* loaded from: classes.dex */
public final class C0989j extends AbstractC1795a implements InterfaceC2212e, InterfaceC2324f {

    /* renamed from: d */
    public final int f5549d;

    /* renamed from: e */
    public int[] f5550e;

    /* renamed from: f */
    public int f5551f;

    /* renamed from: g */
    public int f5552g;

    /* renamed from: h */
    public int f5553h;

    /* renamed from: i */
    public /* synthetic */ Object f5554i;

    /* renamed from: j */
    public final /* synthetic */ C0990k f5555j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0989j(C0990k c0990k, InterfaceC1634d interfaceC1634d) {
        super(interfaceC1634d);
        this.f5555j = c0990k;
        if (interfaceC1634d != null && interfaceC1634d.mo2561d() != C1640j.f7131c) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
        this.f5549d = 2;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return C1640j.f7131c;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        C0989j c0989j = new C0989j(this.f5555j, interfaceC1634d);
        c0989j.f5554i = obj;
        return c0989j;
    }

    @Override // p193z5.InterfaceC2324f
    public final int getArity() {
        return this.f5549d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:26:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00be -> B:37:0x00bf). Please report as a decompilation issue!!! */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p065i0.C0989j.mo381h(java.lang.Object):java.lang.Object");
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0989j) mo380e((C0883h) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }

    @Override // p139r5.AbstractC1795a
    public final String toString() {
        if (this.f7692c != null) {
            return super.toString();
        }
        AbstractC2332n.f9484a.getClass();
        String strM5106a = C2333o.m5106a(this);
        AbstractC2326h.m5098d("renderLambdaToString(...)", strM5106a);
        return strM5106a;
    }
}
