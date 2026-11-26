package p087l;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.emoji2.text.C0235o;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import p001a0.C0001a;
import p080k.AbstractC1165u;
import p080k.C1159o;
import p080k.InterfaceC1140a0;
import p080k.InterfaceC1142b0;
import p080k.InterfaceC1169y;
import p080k.InterfaceC1170z;
import p080k.MenuC1157m;
import p080k.SubMenuC1150f0;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.k */
/* loaded from: classes.dex */
public final class C1270k implements InterfaceC1170z {

    /* renamed from: A */
    public int f6297A;

    /* renamed from: c */
    public final Context f6298c;

    /* renamed from: d */
    public Context f6299d;

    /* renamed from: e */
    public MenuC1157m f6300e;

    /* renamed from: f */
    public final LayoutInflater f6301f;

    /* renamed from: g */
    public InterfaceC1169y f6302g;

    /* renamed from: j */
    public InterfaceC1142b0 f6305j;

    /* renamed from: k */
    public int f6306k;

    /* renamed from: l */
    public C1260i f6307l;

    /* renamed from: m */
    public Drawable f6308m;

    /* renamed from: n */
    public boolean f6309n;

    /* renamed from: o */
    public boolean f6310o;

    /* renamed from: p */
    public boolean f6311p;

    /* renamed from: q */
    public int f6312q;

    /* renamed from: r */
    public int f6313r;

    /* renamed from: s */
    public int f6314s;

    /* renamed from: t */
    public boolean f6315t;

    /* renamed from: v */
    public C1245f f6317v;

    /* renamed from: w */
    public C1245f f6318w;

    /* renamed from: x */
    public RunnableC1255h f6319x;

    /* renamed from: y */
    public C1250g f6320y;

    /* renamed from: h */
    public final int f6303h = R.layout.abc_action_menu_layout;

    /* renamed from: i */
    public final int f6304i = R.layout.abc_action_menu_item_layout;

    /* renamed from: u */
    public final SparseBooleanArray f6316u = new SparseBooleanArray();

    /* renamed from: z */
    public final C0001a f6321z = new C0001a(18, this);

    public C1270k(Context context) {
        this.f6298c = context;
        this.f6301f = LayoutInflater.from(context);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
        m3188e();
        C1245f c1245f = this.f6318w;
        if (c1245f != null && c1245f.m3055b()) {
            c1245f.f6073i.dismiss();
        }
        InterfaceC1169y interfaceC1169y = this.f6302g;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo75a(menuC1157m, z6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [k.a0] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: b */
    public final View m3187b(C1159o c1159o, View view, ViewGroup viewGroup) {
        View actionView = c1159o.getActionView();
        if (actionView == null || c1159o.m3045e()) {
            ActionMenuItemView actionMenuItemView = view instanceof InterfaceC1140a0 ? (InterfaceC1140a0) view : (InterfaceC1140a0) this.f6301f.inflate(this.f6304i, viewGroup, false);
            actionMenuItemView.mo183b(c1159o);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f6305j);
            if (this.f6320y == null) {
                this.f6320y = new C1250g(this);
            }
            actionMenuItemView2.setPopupCallback(this.f6320y);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(c1159o.f6027C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1280m)) {
            actionView.setLayoutParams(ActionMenuView.m211k(layoutParams));
        }
        return actionView;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: c */
    public final boolean mo3021c(C1159o c1159o) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) {
        boolean z6;
        if (subMenuC1150f0.hasVisibleItems()) {
            SubMenuC1150f0 subMenuC1150f02 = subMenuC1150f0;
            while (true) {
                MenuC1157m menuC1157m = subMenuC1150f02.f5957z;
                if (menuC1157m == this.f6300e) {
                    break;
                }
                subMenuC1150f02 = (SubMenuC1150f0) menuC1157m;
            }
            C1159o c1159o = subMenuC1150f02.f5956A;
            ViewGroup viewGroup = (ViewGroup) this.f6305j;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i7);
                    if ((childAt instanceof InterfaceC1140a0) && ((InterfaceC1140a0) childAt).getItemData() == c1159o) {
                        view = childAt;
                        break;
                    }
                    i7++;
                }
            }
            if (view != null) {
                this.f6297A = subMenuC1150f0.f5956A.f6028a;
                int size = subMenuC1150f0.f6003f.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        z6 = false;
                        break;
                    }
                    MenuItem item = subMenuC1150f0.getItem(i8);
                    if (item.isVisible() && item.getIcon() != null) {
                        z6 = true;
                        break;
                    }
                    i8++;
                }
                C1245f c1245f = new C1245f(this, this.f6299d, subMenuC1150f0, view);
                this.f6318w = c1245f;
                c1245f.f6071g = z6;
                AbstractC1165u abstractC1165u = c1245f.f6073i;
                if (abstractC1165u != null) {
                    abstractC1165u.mo3004q(z6);
                }
                C1245f c1245f2 = this.f6318w;
                if (!c1245f2.m3055b()) {
                    if (c1245f2.f6069e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c1245f2.m3057d(0, 0, false, false);
                }
                InterfaceC1169y interfaceC1169y = this.f6302g;
                if (interfaceC1169y != null) {
                    interfaceC1169y.mo82j(subMenuC1150f0);
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m3188e() {
        Object obj;
        RunnableC1255h runnableC1255h = this.f6319x;
        if (runnableC1255h != null && (obj = this.f6305j) != null) {
            ((View) obj).removeCallbacks(runnableC1255h);
            this.f6319x = null;
            return true;
        }
        C1245f c1245f = this.f6317v;
        if (c1245f == null) {
            return false;
        }
        if (c1245f.m3055b()) {
            c1245f.f6073i.dismiss();
        }
        return true;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: f */
    public final boolean mo3022f(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
        int i7;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C1265j) && (i7 = ((C1265j) parcelable).f6284c) > 0 && (menuItemFindItem = this.f6300e.findItem(i7)) != null) {
            mo2996d((SubMenuC1150f0) menuItemFindItem.getSubMenu());
        }
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return this.f6306k;
    }

    /* renamed from: h */
    public final boolean m3189h() {
        C1245f c1245f = this.f6317v;
        return c1245f != null && c1245f.m3055b();
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: i */
    public final void mo2998i(InterfaceC1169y interfaceC1169y) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        int i7;
        ViewGroup viewGroup = (ViewGroup) this.f6305j;
        ArrayList arrayList = null;
        boolean z7 = false;
        if (viewGroup != null) {
            MenuC1157m menuC1157m = this.f6300e;
            if (menuC1157m != null) {
                menuC1157m.m3031i();
                ArrayList arrayListM3032l = this.f6300e.m3032l();
                int size = arrayListM3032l.size();
                i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    C1159o c1159o = (C1159o) arrayListM3032l.get(i8);
                    if ((c1159o.f6051x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i7);
                        C1159o itemData = childAt instanceof InterfaceC1140a0 ? ((InterfaceC1140a0) childAt).getItemData() : null;
                        View viewM3187b = m3187b(c1159o, childAt, viewGroup);
                        if (c1159o != itemData) {
                            viewM3187b.setPressed(false);
                            viewM3187b.jumpDrawablesToCurrentState();
                        }
                        if (viewM3187b != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewM3187b.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewM3187b);
                            }
                            ((ViewGroup) this.f6305j).addView(viewM3187b, i7);
                        }
                        i7++;
                    }
                }
            } else {
                i7 = 0;
            }
            while (i7 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i7) == this.f6307l) {
                    i7++;
                } else {
                    viewGroup.removeViewAt(i7);
                }
            }
        }
        ((View) this.f6305j).requestLayout();
        MenuC1157m menuC1157m2 = this.f6300e;
        if (menuC1157m2 != null) {
            menuC1157m2.m3031i();
            ArrayList arrayList2 = menuC1157m2.f6006i;
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                AbstractC1872d abstractC1872d = ((C1159o) arrayList2.get(i9)).f6025A;
                if (abstractC1872d != null) {
                    abstractC1872d.f7801a = this;
                }
            }
        }
        MenuC1157m menuC1157m3 = this.f6300e;
        if (menuC1157m3 != null) {
            menuC1157m3.m3031i();
            arrayList = menuC1157m3.f6007j;
        }
        if (this.f6310o && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z7 = !((C1159o) arrayList.get(0)).f6027C;
            } else if (size3 > 0) {
                z7 = true;
            }
        }
        if (z7) {
            if (this.f6307l == null) {
                this.f6307l = new C1260i(this, this.f6298c);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f6307l.getParent();
            if (viewGroup3 != this.f6305j) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f6307l);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f6305j;
                C1260i c1260i = this.f6307l;
                actionMenuView.getClass();
                C1280m c1280mM210j = ActionMenuView.m210j();
                c1280mM210j.f6343a = true;
                actionMenuView.addView(c1260i, c1280mM210j);
            }
        } else {
            C1260i c1260i2 = this.f6307l;
            if (c1260i2 != null) {
                Object parent = c1260i2.getParent();
                Object obj = this.f6305j;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f6307l);
                }
            }
        }
        ((ActionMenuView) this.f6305j).setOverflowReserved(this.f6310o);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
        this.f6299d = context;
        LayoutInflater.from(context);
        this.f6300e = menuC1157m;
        Resources resources = context.getResources();
        C0235o c0235oM834b = C0235o.m834b(context);
        if (!this.f6311p) {
            this.f6310o = true;
        }
        this.f6312q = c0235oM834b.f1437a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f6314s = c0235oM834b.m835c();
        int measuredWidth = this.f6312q;
        if (this.f6310o) {
            if (this.f6307l == null) {
                C1260i c1260i = new C1260i(this, this.f6298c);
                this.f6307l = c1260i;
                if (this.f6309n) {
                    c1260i.setImageDrawable(this.f6308m);
                    this.f6308m = null;
                    this.f6309n = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f6307l.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f6307l.getMeasuredWidth();
        } else {
            this.f6307l = null;
        }
        this.f6313r = measuredWidth;
        float f7 = resources.getDisplayMetrics().density;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: l */
    public final boolean mo3000l() {
        int size;
        ArrayList arrayListM3032l;
        int i7;
        boolean z6;
        C1270k c1270k = this;
        MenuC1157m menuC1157m = c1270k.f6300e;
        if (menuC1157m != null) {
            arrayListM3032l = menuC1157m.m3032l();
            size = arrayListM3032l.size();
        } else {
            size = 0;
            arrayListM3032l = null;
        }
        int i8 = c1270k.f6314s;
        int i9 = c1270k.f6313r;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1270k.f6305j;
        int i10 = 0;
        boolean z7 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i7 = 2;
            z6 = true;
            if (i10 >= size) {
                break;
            }
            C1159o c1159o = (C1159o) arrayListM3032l.get(i10);
            int i13 = c1159o.f6052y;
            if ((i13 & 2) == 2) {
                i11++;
            } else if ((i13 & 1) == 1) {
                i12++;
            } else {
                z7 = true;
            }
            if (c1270k.f6315t && c1159o.f6027C) {
                i8 = 0;
            }
            i10++;
        }
        if (c1270k.f6310o && (z7 || i12 + i11 > i8)) {
            i8--;
        }
        int i14 = i8 - i11;
        SparseBooleanArray sparseBooleanArray = c1270k.f6316u;
        sparseBooleanArray.clear();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size) {
            C1159o c1159o2 = (C1159o) arrayListM3032l.get(i15);
            int i17 = c1159o2.f6052y;
            boolean z8 = (i17 & 2) == i7 ? z6 : false;
            int i18 = c1159o2.f6029b;
            if (z8) {
                View viewM3187b = c1270k.m3187b(c1159o2, null, viewGroup);
                viewM3187b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM3187b.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                if (i18 != 0) {
                    sparseBooleanArray.put(i18, z6);
                }
                c1159o2.m3047g(z6);
            } else if ((i17 & 1) == z6) {
                boolean z9 = sparseBooleanArray.get(i18);
                boolean z10 = ((i14 > 0 || z9) && i9 > 0) ? z6 : false;
                if (z10) {
                    View viewM3187b2 = c1270k.m3187b(c1159o2, null, viewGroup);
                    viewM3187b2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewM3187b2.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z10 &= i9 + i16 > 0;
                }
                if (z10 && i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                } else if (z9) {
                    sparseBooleanArray.put(i18, false);
                    for (int i19 = 0; i19 < i15; i19++) {
                        C1159o c1159o3 = (C1159o) arrayListM3032l.get(i19);
                        if (c1159o3.f6029b == i18) {
                            if ((c1159o3.f6051x & 32) == 32) {
                                i14++;
                            }
                            c1159o3.m3047g(false);
                        }
                    }
                }
                if (z10) {
                    i14--;
                }
                c1159o2.m3047g(z10);
            } else {
                c1159o2.m3047g(false);
                i15++;
                i7 = 2;
                c1270k = this;
                z6 = true;
            }
            i15++;
            i7 = 2;
            c1270k = this;
            z6 = true;
        }
        return z6;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: m */
    public final Parcelable mo3001m() {
        C1265j c1265j = new C1265j();
        c1265j.f6284c = this.f6297A;
        return c1265j;
    }

    /* renamed from: n */
    public final boolean m3190n() {
        MenuC1157m menuC1157m;
        if (!this.f6310o || m3189h() || (menuC1157m = this.f6300e) == null || this.f6305j == null || this.f6319x != null) {
            return false;
        }
        menuC1157m.m3031i();
        if (menuC1157m.f6007j.isEmpty()) {
            return false;
        }
        RunnableC1255h runnableC1255h = new RunnableC1255h(0, this, new C1245f(this, this.f6299d, this.f6300e, this.f6307l));
        this.f6319x = runnableC1255h;
        ((View) this.f6305j).post(runnableC1255h);
        return true;
    }
}
