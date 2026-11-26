package androidx.compose.p008ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2253n;
import p187z.C2225d1;
import p187z.C2250m;
import p187z.C2278v0;
import p187z.InterfaceC2247l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ComposeView extends AbstractComposeView {

    /* renamed from: k */
    public final C2278v0 f681k;

    /* renamed from: l */
    public boolean f682l;

    public ComposeView(Context context) {
        this(context, null, 6, 0);
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    /* renamed from: a */
    public final void mo278a(InterfaceC2247l interfaceC2247l, int i7) {
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(420213850);
        InterfaceC2212e interfaceC2212e = (InterfaceC2212e) this.f681k.getValue();
        if (interfaceC2212e != null) {
            interfaceC2212e.invoke(c2250m, 0);
        }
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C0104a(this, i7, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f682l;
    }

    public final void setContent(InterfaceC2212e interfaceC2212e) {
        this.f682l = true;
        this.f681k.setValue(interfaceC2212e);
        if (isAttachedToWindow()) {
            if (this.f561f == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            m280c();
        }
    }

    public ComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ ComposeView(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    public ComposeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f681k = AbstractC2253n.m4979u(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
