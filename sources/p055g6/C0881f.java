package p055g6;

import androidx.compose.p008ui.platform.C0140h0;
import java.util.Iterator;
import p033e0.C0738c;
import p063h6.C0968b;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.f */
/* loaded from: classes.dex */
public final class C0881f implements InterfaceC0882g {

    /* renamed from: a */
    public final /* synthetic */ int f5306a = 0;

    /* renamed from: b */
    public final Object f5307b;

    /* renamed from: c */
    public final Object f5308c;

    /* JADX WARN: Multi-variable type inference failed */
    public C0881f(InterfaceC0882g interfaceC0882g, InterfaceC2210c interfaceC2210c) {
        this.f5307b = interfaceC0882g;
        this.f5308c = (AbstractC2327i) interfaceC2210c;
    }

    @Override // p055g6.InterfaceC0882g
    public final Iterator iterator() {
        switch (this.f5306a) {
            case 0:
                return new C0738c(this);
            case 1:
                return new C0887l(this);
            default:
                return new C0968b(this);
        }
    }

    public C0881f(C0140h0 c0140h0, InterfaceC2210c interfaceC2210c) {
        this.f5307b = c0140h0;
        this.f5308c = interfaceC2210c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0881f(CharSequence charSequence, InterfaceC2212e interfaceC2212e) {
        AbstractC2326h.m5099e("input", charSequence);
        this.f5307b = charSequence;
        this.f5308c = (AbstractC2327i) interfaceC2212e;
    }
}
