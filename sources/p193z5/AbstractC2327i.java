package p193z5;

import java.io.Serializable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.i */
/* loaded from: classes.dex */
public abstract class AbstractC2327i implements InterfaceC2324f, Serializable {
    private final int arity;

    public AbstractC2327i(int i7) {
        this.arity = i7;
    }

    @Override // p193z5.InterfaceC2324f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        AbstractC2332n.f9484a.getClass();
        String strM5106a = C2333o.m5106a(this);
        AbstractC2326h.m5098d("renderLambdaToString(...)", strM5106a);
        return strM5106a;
    }
}
