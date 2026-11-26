package androidx.compose.p008ui.platform;

import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.r */
/* loaded from: classes.dex */
public final class C0179r extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ boolean f883c;

    /* renamed from: d */
    public final /* synthetic */ AndroidComposeView f884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0179r(boolean z6, AndroidComposeView androidComposeView) {
        super(0);
        this.f883c = z6;
        this.f884d = androidComposeView;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        boolean z6 = this.f883c;
        AndroidComposeView androidComposeView = this.f884d;
        if (z6) {
            androidComposeView.clearFocus();
        } else {
            androidComposeView.requestFocus();
        }
        return C1386i.f6605a;
    }
}
