package p040f;

import android.view.MenuItem;
import android.view.Window;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;
import p087l.InterfaceC1259h3;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.h0 */
/* loaded from: classes.dex */
public final class C0774h0 implements InterfaceC1259h3, InterfaceC1155k {

    /* renamed from: c */
    public final /* synthetic */ C0776i0 f4902c;

    public /* synthetic */ C0774h0(C0776i0 c0776i0) {
        this.f4902c = c0776i0;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        return false;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public void mo88p(MenuC1157m menuC1157m) {
        C0776i0 c0776i0 = this.f4902c;
        Window.Callback callback = c0776i0.f4906b;
        if (c0776i0.f4905a.f6324a.m261p()) {
            callback.onPanelClosed(108, menuC1157m);
        } else if (callback.onPreparePanel(0, null, menuC1157m)) {
            callback.onMenuOpened(108, menuC1157m);
        }
    }
}
