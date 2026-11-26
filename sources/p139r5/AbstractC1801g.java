package p139r5;

import p124p5.InterfaceC1634d;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2332n;
import p193z5.C2333o;
import p193z5.InterfaceC2324f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r5.g */
/* loaded from: classes.dex */
public abstract class AbstractC1801g extends AbstractC1797c implements InterfaceC2324f {

    /* renamed from: f */
    public final int f7698f;

    public AbstractC1801g(int i7, InterfaceC1634d interfaceC1634d) {
        super(interfaceC1634d);
        this.f7698f = i7;
    }

    @Override // p193z5.InterfaceC2324f
    public final int getArity() {
        return this.f7698f;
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
