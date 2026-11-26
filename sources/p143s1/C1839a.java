package p143s1;

import androidx.compose.p008ui.viewinterop.ViewFactoryHolder;
import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s1.a */
/* loaded from: classes.dex */
public final class C1839a extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f7764c;

    /* renamed from: d */
    public final /* synthetic */ ViewFactoryHolder f7765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1839a(ViewFactoryHolder viewFactoryHolder, int i7) {
        super(0);
        this.f7764c = i7;
        this.f7765d = viewFactoryHolder;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        int i7 = this.f7764c;
        C1386i c1386i = C1386i.f6605a;
        ViewFactoryHolder viewFactoryHolder = this.f7765d;
        switch (i7) {
            case 0:
                int i8 = ViewFactoryHolder.f1003p;
                viewFactoryHolder.getReleaseBlock().invoke(null);
                ViewFactoryHolder.m673e(viewFactoryHolder);
                break;
            case 1:
                int i9 = ViewFactoryHolder.f1003p;
                viewFactoryHolder.getClass();
                viewFactoryHolder.getResetBlock().invoke(null);
                break;
            default:
                int i10 = ViewFactoryHolder.f1003p;
                viewFactoryHolder.getClass();
                viewFactoryHolder.getUpdateBlock().invoke(null);
                break;
        }
        return c1386i;
    }
}
