package p080k;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p075j2.AbstractC1119b;
import p098m2.AbstractC1428b;
import p106n2.InterfaceMenuItemC1497a;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.a */
/* loaded from: classes.dex */
public final class C1139a implements InterfaceMenuItemC1497a {

    /* renamed from: a */
    public CharSequence f5909a;

    /* renamed from: b */
    public CharSequence f5910b;

    /* renamed from: c */
    public Intent f5911c;

    /* renamed from: d */
    public char f5912d;

    /* renamed from: e */
    public int f5913e;

    /* renamed from: f */
    public char f5914f;

    /* renamed from: g */
    public int f5915g;

    /* renamed from: h */
    public Drawable f5916h;

    /* renamed from: i */
    public Context f5917i;

    /* renamed from: j */
    public CharSequence f5918j;

    /* renamed from: k */
    public CharSequence f5919k;

    /* renamed from: l */
    public ColorStateList f5920l;

    /* renamed from: m */
    public PorterDuff.Mode f5921m;

    /* renamed from: n */
    public boolean f5922n;

    /* renamed from: o */
    public boolean f5923o;

    /* renamed from: p */
    public int f5924p;

    @Override // p106n2.InterfaceMenuItemC1497a
    /* renamed from: a */
    public final InterfaceMenuItemC1497a mo2986a(AbstractC1872d abstractC1872d) {
        throw new UnsupportedOperationException();
    }

    @Override // p106n2.InterfaceMenuItemC1497a
    /* renamed from: b */
    public final AbstractC1872d mo2987b() {
        return null;
    }

    /* renamed from: c */
    public final void m2988c() {
        Drawable drawable = this.f5916h;
        if (drawable != null) {
            if (this.f5922n || this.f5923o) {
                this.f5916h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f5916h = drawableMutate;
                if (this.f5922n) {
                    AbstractC1428b.m3424h(drawableMutate, this.f5920l);
                }
                if (this.f5923o) {
                    AbstractC1428b.m3425i(this.f5916h, this.f5921m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5915g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5914f;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5918j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f5916h;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5920l;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5921m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5911c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5913e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5912d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5909a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5910b;
        return charSequence != null ? charSequence : this.f5909a;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5919k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5924p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5924p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5924p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f5924p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c7) {
        this.f5914f = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z6) {
        this.f5924p = (z6 ? 1 : 0) | (this.f5924p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z6) {
        this.f5924p = (z6 ? 2 : 0) | (this.f5924p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f5918j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z6) {
        this.f5924p = (z6 ? 16 : 0) | (this.f5924p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5916h = drawable;
        m2988c();
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5920l = colorStateList;
        this.f5922n = true;
        m2988c();
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5921m = mode;
        this.f5923o = true;
        m2988c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5911c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c7) {
        this.f5912d = c7;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c7, char c8) {
        this.f5912d = c7;
        this.f5914f = Character.toLowerCase(c8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5909a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5910b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f5919k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z6) {
        this.f5924p = (this.f5924p & 8) | (z6 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c7, int i7) {
        this.f5914f = Character.toLowerCase(c7);
        this.f5915g = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final InterfaceMenuItemC1497a setContentDescription(CharSequence charSequence) {
        this.f5918j = charSequence;
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c7, int i7) {
        this.f5912d = c7;
        this.f5913e = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i7) {
        this.f5909a = this.f5917i.getResources().getString(i7);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final InterfaceMenuItemC1497a setTooltipText(CharSequence charSequence) {
        this.f5919k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i7) {
        this.f5916h = AbstractC1119b.m2974b(this.f5917i, i7);
        m2988c();
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setShortcut(char c7, char c8, int i7, int i8) {
        this.f5912d = c7;
        this.f5913e = KeyEvent.normalizeMetaState(i7);
        this.f5914f = Character.toLowerCase(c8);
        this.f5915g = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i7) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i7) {
        return this;
    }
}
