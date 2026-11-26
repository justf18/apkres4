package androidx.compose.p008ui.viewinterop;

import android.view.View;
import androidx.compose.p008ui.platform.AbstractComposeView;
import p057h0.InterfaceC0889a;
import p143s1.C1839a;
import p163v0.AbstractC2023a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder {

    /* renamed from: p */
    public static final /* synthetic */ int f1003p = 0;

    /* renamed from: m */
    public InterfaceC2210c f1004m;

    /* renamed from: n */
    public InterfaceC2210c f1005n;

    /* renamed from: o */
    public InterfaceC2210c f1006o;

    /* renamed from: e */
    public static final void m673e(ViewFactoryHolder viewFactoryHolder) {
        viewFactoryHolder.setSavableRegistryEntry(null);
    }

    public final AbstractC2023a getDispatcher() {
        return null;
    }

    public final InterfaceC2210c getReleaseBlock() {
        return this.f1006o;
    }

    public final InterfaceC2210c getResetBlock() {
        return this.f1005n;
    }

    public /* bridge */ /* synthetic */ AbstractComposeView getSubCompositionView() {
        return null;
    }

    public final InterfaceC2210c getUpdateBlock() {
        return this.f1004m;
    }

    public final void setReleaseBlock(InterfaceC2210c interfaceC2210c) {
        this.f1006o = interfaceC2210c;
        setRelease(new C1839a(this, 0));
    }

    public final void setResetBlock(InterfaceC2210c interfaceC2210c) {
        this.f1005n = interfaceC2210c;
        setReset(new C1839a(this, 1));
    }

    public final void setUpdateBlock(InterfaceC2210c interfaceC2210c) {
        this.f1004m = interfaceC2210c;
        setUpdate(new C1839a(this, 2));
    }

    public View getViewRoot() {
        return this;
    }

    private final void setSavableRegistryEntry(InterfaceC0889a interfaceC0889a) {
    }
}
