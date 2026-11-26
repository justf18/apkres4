package p080k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.activity.AbstractC0068h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.f0 */
/* loaded from: classes.dex */
public class SubMenuC1150f0 extends MenuC1157m implements SubMenu {

    /* renamed from: A */
    public final C1159o f5956A;

    /* renamed from: z */
    public final MenuC1157m f5957z;

    public SubMenuC1150f0(Context context, MenuC1157m menuC1157m, C1159o c1159o) {
        super(context);
        this.f5957z = menuC1157m;
        this.f5956A = c1159o;
    }

    @Override // p080k.MenuC1157m
    /* renamed from: d */
    public final boolean mo3010d(C1159o c1159o) {
        return this.f5957z.mo3010d(c1159o);
    }

    @Override // p080k.MenuC1157m
    /* renamed from: e */
    public final boolean mo3011e(MenuC1157m menuC1157m, MenuItem menuItem) {
        return super.mo3011e(menuC1157m, menuItem) || this.f5957z.mo3011e(menuC1157m, menuItem);
    }

    @Override // p080k.MenuC1157m
    /* renamed from: f */
    public final boolean mo3012f(C1159o c1159o) {
        return this.f5957z.mo3012f(c1159o);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f5956A;
    }

    @Override // p080k.MenuC1157m
    /* renamed from: j */
    public final String mo3013j() {
        C1159o c1159o = this.f5956A;
        int i7 = c1159o != null ? c1159o.f6028a : 0;
        if (i7 == 0) {
            return null;
        }
        return AbstractC0068h.m148h(i7, "android:menu:actionviewstates:");
    }

    @Override // p080k.MenuC1157m
    /* renamed from: k */
    public final MenuC1157m mo3014k() {
        return this.f5957z.mo3014k();
    }

    @Override // p080k.MenuC1157m
    /* renamed from: m */
    public final boolean mo3015m() {
        return this.f5957z.mo3015m();
    }

    @Override // p080k.MenuC1157m
    /* renamed from: n */
    public final boolean mo3016n() {
        return this.f5957z.mo3016n();
    }

    @Override // p080k.MenuC1157m
    /* renamed from: o */
    public final boolean mo3017o() {
        return this.f5957z.mo3017o();
    }

    @Override // p080k.MenuC1157m, android.view.Menu
    public final void setGroupDividerEnabled(boolean z6) {
        this.f5957z.setGroupDividerEnabled(z6);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m3040w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m3040w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m3040w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f5956A.setIcon(drawable);
        return this;
    }

    @Override // p080k.MenuC1157m, android.view.Menu
    public final void setQwertyMode(boolean z6) {
        this.f5957z.setQwertyMode(z6);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i7) {
        m3040w(0, null, i7, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i7) {
        m3040w(i7, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i7) {
        this.f5956A.setIcon(i7);
        return this;
    }
}
