package p080k;

import android.view.ActionProvider;
import android.view.View;
import p001a0.C0001a;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.p */
/* loaded from: classes.dex */
public final class ActionProviderVisibilityListenerC1160p extends AbstractC1872d implements ActionProvider.VisibilityListener {

    /* renamed from: b */
    public final ActionProvider f6054b;

    /* renamed from: c */
    public C0001a f6055c;

    public ActionProviderVisibilityListenerC1160p(MenuItemC1164t menuItemC1164t, ActionProvider actionProvider) {
        this.f6054b = actionProvider;
    }

    @Override // p151t2.AbstractC1872d
    /* renamed from: a */
    public final boolean mo3048a() {
        return this.f6054b.isVisible();
    }

    @Override // p151t2.AbstractC1872d
    /* renamed from: b */
    public final View mo3049b(C1159o c1159o) {
        return this.f6054b.onCreateActionView(c1159o);
    }

    @Override // p151t2.AbstractC1872d
    /* renamed from: c */
    public final boolean mo3050c() {
        return this.f6054b.overridesItemVisibility();
    }

    @Override // p151t2.AbstractC1872d
    /* renamed from: d */
    public final void mo3051d(C0001a c0001a) {
        this.f6055c = c0001a;
        this.f6054b.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z6) {
        C0001a c0001a = this.f6055c;
        if (c0001a != null) {
            MenuC1157m menuC1157m = ((C1159o) c0001a.f9d).f6041n;
            menuC1157m.f6005h = true;
            menuC1157m.mo3033p(true);
        }
    }
}
