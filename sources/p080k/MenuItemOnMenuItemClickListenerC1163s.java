package p080k;

import android.view.MenuItem;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.s */
/* loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC1163s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a */
    public final MenuItem.OnMenuItemClickListener f6059a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC1164t f6060b;

    public MenuItemOnMenuItemClickListenerC1163s(MenuItemC1164t menuItemC1164t, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6060b = menuItemC1164t;
        this.f6059a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f6059a.onMenuItemClick(this.f6060b.m368h(menuItem));
    }
}
