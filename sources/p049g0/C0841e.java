package p049g0;

import p025d0.C0673c;
import p025d0.C0684n;
import p187z.AbstractC2216a1;
import p187z.InterfaceC2282w1;
import p187z.InterfaceC2287y0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.e */
/* loaded from: classes.dex */
public final class C0841e extends C0673c implements InterfaceC2287y0 {

    /* renamed from: f */
    public static final C0841e f5206f = new C0841e(C0684n.f4318e, 0);

    @Override // p025d0.C0673c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC2216a1) {
            return super.containsKey((AbstractC2216a1) obj);
        }
        return false;
    }

    @Override // p101m5.AbstractC1439e, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC2282w1) {
            return super.containsValue((InterfaceC2282w1) obj);
        }
        return false;
    }

    @Override // p025d0.C0673c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC2216a1) {
            return (InterfaceC2282w1) super.get((AbstractC2216a1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC2216a1) ? obj2 : (InterfaceC2282w1) super.getOrDefault((AbstractC2216a1) obj, (InterfaceC2282w1) obj2);
    }
}
