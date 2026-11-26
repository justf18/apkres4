package p110n6;

import p071i6.InterfaceC1070t;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.d */
/* loaded from: classes.dex */
public final class C1510d implements InterfaceC1070t {

    /* renamed from: c */
    public final InterfaceC1639i f6853c;

    public C1510d(InterfaceC1639i interfaceC1639i) {
        this.f6853c = interfaceC1639i;
    }

    @Override // p071i6.InterfaceC1070t
    /* renamed from: f */
    public final InterfaceC1639i mo1014f() {
        return this.f6853c;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f6853c + ')';
    }
}
