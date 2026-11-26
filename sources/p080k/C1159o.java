package p080k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p001a0.C0001a;
import p048g.AbstractC0836a;
import p098m2.AbstractC1428b;
import p106n2.InterfaceMenuItemC1497a;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.o */
/* loaded from: classes.dex */
public final class C1159o implements InterfaceMenuItemC1497a {

    /* renamed from: A */
    public AbstractC1872d f6025A;

    /* renamed from: B */
    public MenuItem.OnActionExpandListener f6026B;

    /* renamed from: a */
    public final int f6028a;

    /* renamed from: b */
    public final int f6029b;

    /* renamed from: c */
    public final int f6030c;

    /* renamed from: d */
    public final int f6031d;

    /* renamed from: e */
    public CharSequence f6032e;

    /* renamed from: f */
    public CharSequence f6033f;

    /* renamed from: g */
    public Intent f6034g;

    /* renamed from: h */
    public char f6035h;

    /* renamed from: j */
    public char f6037j;

    /* renamed from: l */
    public Drawable f6039l;

    /* renamed from: n */
    public final MenuC1157m f6041n;

    /* renamed from: o */
    public SubMenuC1150f0 f6042o;

    /* renamed from: p */
    public MenuItem.OnMenuItemClickListener f6043p;

    /* renamed from: q */
    public CharSequence f6044q;

    /* renamed from: r */
    public CharSequence f6045r;

    /* renamed from: y */
    public int f6052y;

    /* renamed from: z */
    public View f6053z;

    /* renamed from: i */
    public int f6036i = 4096;

    /* renamed from: k */
    public int f6038k = 4096;

    /* renamed from: m */
    public int f6040m = 0;

    /* renamed from: s */
    public ColorStateList f6046s = null;

    /* renamed from: t */
    public PorterDuff.Mode f6047t = null;

    /* renamed from: u */
    public boolean f6048u = false;

    /* renamed from: v */
    public boolean f6049v = false;

    /* renamed from: w */
    public boolean f6050w = false;

    /* renamed from: x */
    public int f6051x = 16;

    /* renamed from: C */
    public boolean f6027C = false;

    public C1159o(MenuC1157m menuC1157m, int i7, int i8, int i9, int i10, CharSequence charSequence, int i11) {
        this.f6041n = menuC1157m;
        this.f6028a = i8;
        this.f6029b = i7;
        this.f6030c = i9;
        this.f6031d = i10;
        this.f6032e = charSequence;
        this.f6052y = i11;
    }

    /* renamed from: c */
    public static void m3043c(int i7, int i8, String str, StringBuilder sb) {
        if ((i7 & i8) == i8) {
            sb.append(str);
        }
    }

    @Override // p106n2.InterfaceMenuItemC1497a
    /* renamed from: a */
    public final InterfaceMenuItemC1497a mo2986a(AbstractC1872d abstractC1872d) {
        AbstractC1872d abstractC1872d2 = this.f6025A;
        if (abstractC1872d2 != null) {
            abstractC1872d2.f7801a = null;
        }
        this.f6053z = null;
        this.f6025A = abstractC1872d;
        this.f6041n.mo3033p(true);
        AbstractC1872d abstractC1872d3 = this.f6025A;
        if (abstractC1872d3 != null) {
            abstractC1872d3.mo3051d(new C0001a(17, this));
        }
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a
    /* renamed from: b */
    public final AbstractC1872d mo2987b() {
        return this.f6025A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f6052y & 8) == 0) {
            return false;
        }
        if (this.f6053z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6026B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f6041n.mo3010d(this);
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m3044d(Drawable drawable) {
        if (drawable != null && this.f6050w && (this.f6048u || this.f6049v)) {
            drawable = drawable.mutate();
            if (this.f6048u) {
                AbstractC1428b.m3424h(drawable, this.f6046s);
            }
            if (this.f6049v) {
                AbstractC1428b.m3425i(drawable, this.f6047t);
            }
            this.f6050w = false;
        }
        return drawable;
    }

    /* renamed from: e */
    public final boolean m3045e() {
        AbstractC1872d abstractC1872d;
        if ((this.f6052y & 8) == 0) {
            return false;
        }
        if (this.f6053z == null && (abstractC1872d = this.f6025A) != null) {
            this.f6053z = abstractC1872d.mo3049b(this);
        }
        return this.f6053z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m3045e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6026B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f6041n.mo3012f(this);
        }
        return false;
    }

    /* renamed from: f */
    public final void m3046f(boolean z6) {
        this.f6051x = (z6 ? 4 : 0) | (this.f6051x & (-5));
    }

    /* renamed from: g */
    public final void m3047g(boolean z6) {
        if (z6) {
            this.f6051x |= 32;
        } else {
            this.f6051x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f6053z;
        if (view != null) {
            return view;
        }
        AbstractC1872d abstractC1872d = this.f6025A;
        if (abstractC1872d == null) {
            return null;
        }
        View viewMo3049b = abstractC1872d.mo3049b(this);
        this.f6053z = viewMo3049b;
        return viewMo3049b;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f6038k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f6037j;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f6044q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f6029b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f6039l;
        if (drawable != null) {
            return m3044d(drawable);
        }
        int i7 = this.f6040m;
        if (i7 == 0) {
            return null;
        }
        Drawable drawableM2463H = AbstractC0836a.m2463H(this.f6041n.f5998a, i7);
        this.f6040m = 0;
        this.f6039l = drawableM2463H;
        return m3044d(drawableM2463H);
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f6046s;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f6047t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f6034g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f6028a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f6036i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f6035h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f6030c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f6042o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f6032e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f6033f;
        return charSequence != null ? charSequence : this.f6032e;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f6045r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f6042o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f6027C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f6051x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f6051x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f6051x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        AbstractC1872d abstractC1872d = this.f6025A;
        return (abstractC1872d == null || !abstractC1872d.mo3050c()) ? (this.f6051x & 8) == 0 : (this.f6051x & 8) == 0 && this.f6025A.mo3048a();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i7;
        this.f6053z = view;
        this.f6025A = null;
        if (view != null && view.getId() == -1 && (i7 = this.f6028a) > 0) {
            view.setId(i7);
        }
        MenuC1157m menuC1157m = this.f6041n;
        menuC1157m.f6008k = true;
        menuC1157m.mo3033p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c7) {
        if (this.f6037j == c7) {
            return this;
        }
        this.f6037j = Character.toLowerCase(c7);
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z6) {
        int i7 = this.f6051x;
        int i8 = (z6 ? 1 : 0) | (i7 & (-2));
        this.f6051x = i8;
        if (i7 != i8) {
            this.f6041n.mo3033p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z6) {
        int i7 = this.f6051x;
        int i8 = i7 & 4;
        MenuC1157m menuC1157m = this.f6041n;
        if (i8 == 0) {
            int i9 = (i7 & (-3)) | (z6 ? 2 : 0);
            this.f6051x = i9;
            if (i7 != i9) {
                menuC1157m.mo3033p(false);
            }
            return this;
        }
        ArrayList arrayList = menuC1157m.f6003f;
        int size = arrayList.size();
        menuC1157m.m3042y();
        for (int i10 = 0; i10 < size; i10++) {
            C1159o c1159o = (C1159o) arrayList.get(i10);
            if (c1159o.f6029b == this.f6029b && (c1159o.f6051x & 4) != 0 && c1159o.isCheckable()) {
                boolean z7 = c1159o == this;
                int i11 = c1159o.f6051x;
                int i12 = (z7 ? 2 : 0) | (i11 & (-3));
                c1159o.f6051x = i12;
                if (i11 != i12) {
                    c1159o.f6041n.mo3033p(false);
                }
            }
        }
        menuC1157m.m3041x();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z6) {
        if (z6) {
            this.f6051x |= 16;
        } else {
            this.f6051x &= -17;
        }
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f6040m = 0;
        this.f6039l = drawable;
        this.f6050w = true;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f6046s = colorStateList;
        this.f6048u = true;
        this.f6050w = true;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f6047t = mode;
        this.f6049v = true;
        this.f6050w = true;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f6034g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c7) {
        if (this.f6035h == c7) {
            return this;
        }
        this.f6035h = c7;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6026B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6043p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c7, char c8) {
        this.f6035h = c7;
        this.f6037j = Character.toLowerCase(c8);
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i7) {
        int i8 = i7 & 3;
        if (i8 != 0 && i8 != 1 && i8 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f6052y = i7;
        MenuC1157m menuC1157m = this.f6041n;
        menuC1157m.f6008k = true;
        menuC1157m.mo3033p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i7) {
        setShowAsAction(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f6032e = charSequence;
        this.f6041n.mo3033p(false);
        SubMenuC1150f0 subMenuC1150f0 = this.f6042o;
        if (subMenuC1150f0 != null) {
            subMenuC1150f0.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f6033f = charSequence;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z6) {
        int i7 = this.f6051x;
        int i8 = (z6 ? 0 : 8) | (i7 & (-9));
        this.f6051x = i8;
        if (i7 != i8) {
            MenuC1157m menuC1157m = this.f6041n;
            menuC1157m.f6005h = true;
            menuC1157m.mo3033p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f6032e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final InterfaceMenuItemC1497a setContentDescription(CharSequence charSequence) {
        this.f6044q = charSequence;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final InterfaceMenuItemC1497a setTooltipText(CharSequence charSequence) {
        this.f6045r = charSequence;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c7, int i7) {
        if (this.f6037j == c7 && this.f6038k == i7) {
            return this;
        }
        this.f6037j = Character.toLowerCase(c7);
        this.f6038k = KeyEvent.normalizeMetaState(i7);
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c7, int i7) {
        if (this.f6035h == c7 && this.f6036i == i7) {
            return this;
        }
        this.f6035h = c7;
        this.f6036i = KeyEvent.normalizeMetaState(i7);
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // p106n2.InterfaceMenuItemC1497a, android.view.MenuItem
    public final MenuItem setShortcut(char c7, char c8, int i7, int i8) {
        this.f6035h = c7;
        this.f6036i = KeyEvent.normalizeMetaState(i7);
        this.f6037j = Character.toLowerCase(c8);
        this.f6038k = KeyEvent.normalizeMetaState(i8);
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i7) {
        this.f6039l = null;
        this.f6040m = i7;
        this.f6050w = true;
        this.f6041n.mo3033p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i7) {
        setTitle(this.f6041n.f5998a.getString(i7));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i7) {
        int i8;
        MenuC1157m menuC1157m = this.f6041n;
        Context context = menuC1157m.f5998a;
        View viewInflate = LayoutInflater.from(context).inflate(i7, (ViewGroup) new LinearLayout(context), false);
        this.f6053z = viewInflate;
        this.f6025A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i8 = this.f6028a) > 0) {
            viewInflate.setId(i8);
        }
        menuC1157m.f6008k = true;
        menuC1157m.mo3033p(true);
        return this;
    }
}
