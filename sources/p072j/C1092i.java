package p072j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import p080k.C1159o;
import p080k.MenuItemC1164t;
import p106n2.InterfaceMenuItemC1497a;
import p151t2.AbstractC1872d;
import p151t2.AbstractC1917q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.i */
/* loaded from: classes.dex */
public final class C1092i {

    /* renamed from: A */
    public CharSequence f5800A;

    /* renamed from: B */
    public CharSequence f5801B;

    /* renamed from: E */
    public final /* synthetic */ C1093j f5804E;

    /* renamed from: a */
    public final Menu f5805a;

    /* renamed from: h */
    public boolean f5812h;

    /* renamed from: i */
    public int f5813i;

    /* renamed from: j */
    public int f5814j;

    /* renamed from: k */
    public CharSequence f5815k;

    /* renamed from: l */
    public CharSequence f5816l;

    /* renamed from: m */
    public int f5817m;

    /* renamed from: n */
    public char f5818n;

    /* renamed from: o */
    public int f5819o;

    /* renamed from: p */
    public char f5820p;

    /* renamed from: q */
    public int f5821q;

    /* renamed from: r */
    public int f5822r;

    /* renamed from: s */
    public boolean f5823s;

    /* renamed from: t */
    public boolean f5824t;

    /* renamed from: u */
    public boolean f5825u;

    /* renamed from: v */
    public int f5826v;

    /* renamed from: w */
    public int f5827w;

    /* renamed from: x */
    public String f5828x;

    /* renamed from: y */
    public String f5829y;

    /* renamed from: z */
    public AbstractC1872d f5830z;

    /* renamed from: C */
    public ColorStateList f5802C = null;

    /* renamed from: D */
    public PorterDuff.Mode f5803D = null;

    /* renamed from: b */
    public int f5806b = 0;

    /* renamed from: c */
    public int f5807c = 0;

    /* renamed from: d */
    public int f5808d = 0;

    /* renamed from: e */
    public int f5809e = 0;

    /* renamed from: f */
    public boolean f5810f = true;

    /* renamed from: g */
    public boolean f5811g = true;

    public C1092i(C1093j c1093j, Menu menu) {
        this.f5804E = c1093j;
        this.f5805a = menu;
    }

    /* renamed from: a */
    public final Object m2958a(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f5804E.f5835c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final void m2959b(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C1093j c1093j = this.f5804E;
        Context context = c1093j.f5835c;
        boolean z6 = false;
        menuItem.setChecked(this.f5823s).setVisible(this.f5824t).setEnabled(this.f5825u).setCheckable(this.f5822r >= 1).setTitleCondensed(this.f5816l).setIcon(this.f5817m);
        int i7 = this.f5826v;
        if (i7 >= 0) {
            menuItem.setShowAsAction(i7);
        }
        if (this.f5829y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c1093j.f5836d == null) {
                c1093j.f5836d = C1093j.m2960a(context);
            }
            Object obj = c1093j.f5836d;
            String str = this.f5829y;
            MenuItemOnMenuItemClickListenerC1091h menuItemOnMenuItemClickListenerC1091h = new MenuItemOnMenuItemClickListenerC1091h();
            menuItemOnMenuItemClickListenerC1091h.f5798a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC1091h.f5799b = cls.getMethod(str, MenuItemOnMenuItemClickListenerC1091h.f5797c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC1091h);
            } catch (Exception e7) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e7);
                throw inflateException;
            }
        }
        if (this.f5822r >= 2) {
            if (menuItem instanceof C1159o) {
                ((C1159o) menuItem).m3046f(true);
            } else if (menuItem instanceof MenuItemC1164t) {
                MenuItemC1164t menuItemC1164t = (MenuItemC1164t) menuItem;
                InterfaceMenuItemC1497a interfaceMenuItemC1497a = menuItemC1164t.f6061c;
                try {
                    if (menuItemC1164t.f6062d == null) {
                        menuItemC1164t.f6062d = interfaceMenuItemC1497a.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC1164t.f6062d.invoke(interfaceMenuItemC1497a, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.f5828x;
        if (str2 != null) {
            menuItem.setActionView((View) m2958a(str2, C1093j.f5831e, c1093j.f5833a));
            z6 = true;
        }
        int i8 = this.f5827w;
        if (i8 > 0 && !z6) {
            menuItem.setActionView(i8);
        }
        AbstractC1872d abstractC1872d = this.f5830z;
        if (abstractC1872d != null && (menuItem instanceof InterfaceMenuItemC1497a)) {
            ((InterfaceMenuItemC1497a) menuItem).mo2986a(abstractC1872d);
        }
        CharSequence charSequence = this.f5800A;
        boolean z7 = menuItem instanceof InterfaceMenuItemC1497a;
        if (z7) {
            ((InterfaceMenuItemC1497a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1917q.m4387h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f5801B;
        if (z7) {
            ((InterfaceMenuItemC1497a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1917q.m4392m(menuItem, charSequence2);
        }
        char c7 = this.f5818n;
        int i9 = this.f5819o;
        if (z7) {
            ((InterfaceMenuItemC1497a) menuItem).setAlphabeticShortcut(c7, i9);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1917q.m4386g(menuItem, c7, i9);
        }
        char c8 = this.f5820p;
        int i10 = this.f5821q;
        if (z7) {
            ((InterfaceMenuItemC1497a) menuItem).setNumericShortcut(c8, i10);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1917q.m4390k(menuItem, c8, i10);
        }
        PorterDuff.Mode mode = this.f5803D;
        if (mode != null) {
            if (z7) {
                ((InterfaceMenuItemC1497a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC1917q.m4389j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f5802C;
        if (colorStateList != null) {
            if (z7) {
                ((InterfaceMenuItemC1497a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC1917q.m4388i(menuItem, colorStateList);
            }
        }
    }
}
