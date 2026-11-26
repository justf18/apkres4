package androidx.compose.p008ui.platform;

import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.p */
/* loaded from: classes.dex */
public final class C0171p extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: d */
    public static final C0171p f864d;

    /* renamed from: e */
    public static final C0171p f865e;

    /* renamed from: c */
    public final /* synthetic */ int f866c;

    static {
        int i7 = 1;
        f864d = new C0171p(i7, 0);
        f865e = new C0171p(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0171p(int i7, int i8) {
        super(i7);
        this.f866c = i8;
    }

    @Override // p186y5.InterfaceC2210c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f866c) {
            case 0:
                return C1386i.f6605a;
            default:
                return Boolean.FALSE;
        }
    }
}
