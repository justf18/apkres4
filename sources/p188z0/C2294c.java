package p188z0;

import androidx.compose.p008ui.platform.AndroidComposeView;
import p011b1.AbstractC0422c0;
import p121p1.EnumC1594k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z0.c */
/* loaded from: classes.dex */
public final class C2294c extends AbstractC2297f {

    /* renamed from: a */
    public final /* synthetic */ int f9359a;

    /* renamed from: b */
    public final Object f9360b;

    public /* synthetic */ C2294c(int i7, Object obj) {
        this.f9359a = i7;
        this.f9360b = obj;
    }

    @Override // p188z0.AbstractC2297f
    /* renamed from: a */
    public final EnumC1594k mo5064a() {
        switch (this.f9359a) {
            case 0:
                return ((AbstractC0422c0) this.f9360b).mo1458C();
            default:
                return ((AndroidComposeView) this.f9360b).getLayoutDirection();
        }
    }

    @Override // p188z0.AbstractC2297f
    /* renamed from: b */
    public final int mo5065b() {
        switch (this.f9359a) {
            case 0:
                return ((AbstractC0422c0) this.f9360b).m5069t();
            default:
                return ((AndroidComposeView) this.f9360b).getRoot().f2498x.f2345n.f9362c;
        }
    }
}
