package p080k;

import android.view.MenuItem;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.r */
/* loaded from: classes.dex */
public final class MenuItemOnActionExpandListenerC1162r implements MenuItem.OnActionExpandListener {

    /* renamed from: a */
    public final MenuItem.OnActionExpandListener f6057a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC1164t f6058b;

    public MenuItemOnActionExpandListenerC1162r(MenuItemC1164t menuItemC1164t, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6058b = menuItemC1164t;
        this.f6057a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f6057a.onMenuItemActionCollapse(this.f6058b.m368h(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f6057a.onMenuItemActionExpand(this.f6058b.m368h(menuItem));
    }
}
