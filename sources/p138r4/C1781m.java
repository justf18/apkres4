package p138r4;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0356f0;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.google.android.material.internal.NavigationMenuItemView;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p080k.C1159o;
import p080k.SubMenuC1150f0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.m */
/* loaded from: classes.dex */
public final class C1781m extends AbstractC0356f0 {

    /* renamed from: a */
    public final ArrayList f7641a = new ArrayList();

    /* renamed from: b */
    public C1159o f7642b;

    /* renamed from: c */
    public boolean f7643c;

    /* renamed from: d */
    public final /* synthetic */ C1789u f7644d;

    public C1781m(C1789u c1789u) {
        this.f7644d = c1789u;
        m4097a();
    }

    /* renamed from: a */
    public final void m4097a() {
        boolean z6;
        if (this.f7643c) {
            return;
        }
        this.f7643c = true;
        ArrayList arrayList = this.f7641a;
        arrayList.clear();
        arrayList.add(new C1782n());
        C1789u c1789u = this.f7644d;
        int size = c1789u.f7657e.m3032l().size();
        boolean z7 = false;
        int i7 = -1;
        int i8 = 0;
        boolean z8 = false;
        int size2 = 0;
        while (i8 < size) {
            C1159o c1159o = (C1159o) c1789u.f7657e.m3032l().get(i8);
            if (c1159o.isChecked()) {
                m4098b(c1159o);
            }
            if (c1159o.isCheckable()) {
                c1159o.m3046f(z7);
            }
            if (c1159o.hasSubMenu()) {
                SubMenuC1150f0 subMenuC1150f0 = c1159o.f6042o;
                if (subMenuC1150f0.hasVisibleItems()) {
                    if (i8 != 0) {
                        arrayList.add(new C1784p(c1789u.f7652C, z7 ? 1 : 0));
                    }
                    arrayList.add(new C1785q(c1159o));
                    int size3 = subMenuC1150f0.f6003f.size();
                    int i9 = z7 ? 1 : 0;
                    int i10 = i9;
                    while (i9 < size3) {
                        C1159o c1159o2 = (C1159o) subMenuC1150f0.getItem(i9);
                        if (c1159o2.isVisible()) {
                            if (i10 == 0 && c1159o2.getIcon() != null) {
                                i10 = 1;
                            }
                            if (c1159o2.isCheckable()) {
                                c1159o2.m3046f(z7);
                            }
                            if (c1159o.isChecked()) {
                                m4098b(c1159o);
                            }
                            arrayList.add(new C1785q(c1159o2));
                        }
                        i9++;
                        z7 = false;
                    }
                    if (i10 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((C1785q) arrayList.get(size5)).f7648b = true;
                        }
                    }
                }
                z6 = true;
            } else {
                int i11 = c1159o.f6029b;
                if (i11 != i7) {
                    size2 = arrayList.size();
                    z8 = c1159o.getIcon() != null;
                    if (i8 != 0) {
                        size2++;
                        int i12 = c1789u.f7652C;
                        arrayList.add(new C1784p(i12, i12));
                    }
                } else {
                    if (!z8 && c1159o.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i13 = size2; i13 < size6; i13++) {
                            ((C1785q) arrayList.get(i13)).f7648b = true;
                        }
                        z6 = true;
                        z8 = true;
                    }
                    C1785q c1785q = new C1785q(c1159o);
                    c1785q.f7648b = z8;
                    arrayList.add(c1785q);
                    i7 = i11;
                }
                z6 = true;
                C1785q c1785q2 = new C1785q(c1159o);
                c1785q2.f7648b = z8;
                arrayList.add(c1785q2);
                i7 = i11;
            }
            i8++;
            z7 = false;
        }
        this.f7643c = z7 ? 1 : 0;
    }

    /* renamed from: b */
    public final void m4098b(C1159o c1159o) {
        if (this.f7642b == c1159o || !c1159o.isCheckable()) {
            return;
        }
        C1159o c1159o2 = this.f7642b;
        if (c1159o2 != null) {
            c1159o2.setChecked(false);
        }
        this.f7642b = c1159o;
        c1159o.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final int getItemCount() {
        return this.f7641a.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final int getItemViewType(int i7) {
        InterfaceC1783o interfaceC1783o = (InterfaceC1783o) this.f7641a.get(i7);
        if (interfaceC1783o instanceof C1784p) {
            return 2;
        }
        if (interfaceC1783o instanceof C1782n) {
            return 3;
        }
        if (interfaceC1783o instanceof C1785q) {
            return ((C1785q) interfaceC1783o).f7647a.hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final void onBindViewHolder(AbstractC0354e1 abstractC0354e1, int i7) {
        AbstractC1788t abstractC1788t = (AbstractC1788t) abstractC0354e1;
        int itemViewType = getItemViewType(i7);
        ArrayList arrayList = this.f7641a;
        C1789u c1789u = this.f7644d;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return;
                }
                C1784p c1784p = (C1784p) arrayList.get(i7);
                abstractC1788t.itemView.setPadding(c1789u.f7673u, c1784p.f7645a, c1789u.f7674v, c1784p.f7646b);
                return;
            }
            TextView textView = (TextView) abstractC1788t.itemView;
            textView.setText(((C1785q) arrayList.get(i7)).f7647a.f6032e);
            textView.setTextAppearance(c1789u.f7661i);
            textView.setPadding(c1789u.f7675w, textView.getPaddingTop(), c1789u.f7676x, textView.getPaddingBottom());
            ColorStateList colorStateList = c1789u.f7662j;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            AbstractC1945z0.m4474p(textView, new C1780l(this, i7, true));
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC1788t.itemView;
        navigationMenuItemView.setIconTintList(c1789u.f7666n);
        navigationMenuItemView.setTextAppearance(c1789u.f7663k);
        ColorStateList colorStateList2 = c1789u.f7665m;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = c1789u.f7667o;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(navigationMenuItemView, drawableNewDrawable);
        RippleDrawable rippleDrawable = c1789u.f7668p;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        C1785q c1785q = (C1785q) arrayList.get(i7);
        navigationMenuItemView.setNeedsEmptyIcon(c1785q.f7648b);
        int i8 = c1789u.f7669q;
        int i9 = c1789u.f7670r;
        navigationMenuItemView.setPadding(i8, i9, i8, i9);
        navigationMenuItemView.setIconPadding(c1789u.f7671s);
        if (c1789u.f7677y) {
            navigationMenuItemView.setIconSize(c1789u.f7672t);
        }
        navigationMenuItemView.setMaxLines(c1789u.f7650A);
        C1159o c1159o = c1785q.f7647a;
        navigationMenuItemView.f3543A = c1789u.f7664l;
        navigationMenuItemView.mo183b(c1159o);
        AbstractC1945z0.m4474p(navigationMenuItemView, new C1780l(this, i7, false));
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final AbstractC0354e1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        C1789u c1789u = this.f7644d;
        if (i7 == 0) {
            LayoutInflater layoutInflater = c1789u.f7660h;
            ViewOnClickListenerC0588l viewOnClickListenerC0588l = c1789u.f7654E;
            C1787s c1787s = new C1787s(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            c1787s.itemView.setOnClickListener(viewOnClickListenerC0588l);
            return c1787s;
        }
        if (i7 == 1) {
            return new C1779k(c1789u.f7660h.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        if (i7 == 2) {
            return new C1779k(c1789u.f7660h.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
        if (i7 != 3) {
            return null;
        }
        return new C1779k(c1789u.f7656d);
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final void onViewRecycled(AbstractC0354e1 abstractC0354e1) {
        AbstractC1788t abstractC1788t = (AbstractC1788t) abstractC0354e1;
        if (abstractC1788t instanceof C1787s) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC1788t.itemView;
            FrameLayout frameLayout = navigationMenuItemView.f3545C;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.f3544B.setCompoundDrawables(null, null, null, null);
        }
    }
}
