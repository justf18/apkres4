package p151t2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.q */
/* loaded from: classes.dex */
public abstract class AbstractC1917q {
    /* renamed from: a */
    public static int m4380a(MenuItem menuItem) {
        return menuItem.getAlphabeticModifiers();
    }

    /* renamed from: b */
    public static CharSequence m4381b(MenuItem menuItem) {
        return menuItem.getContentDescription();
    }

    /* renamed from: c */
    public static ColorStateList m4382c(MenuItem menuItem) {
        return menuItem.getIconTintList();
    }

    /* renamed from: d */
    public static PorterDuff.Mode m4383d(MenuItem menuItem) {
        return menuItem.getIconTintMode();
    }

    /* renamed from: e */
    public static int m4384e(MenuItem menuItem) {
        return menuItem.getNumericModifiers();
    }

    /* renamed from: f */
    public static CharSequence m4385f(MenuItem menuItem) {
        return menuItem.getTooltipText();
    }

    /* renamed from: g */
    public static MenuItem m4386g(MenuItem menuItem, char c7, int i7) {
        return menuItem.setAlphabeticShortcut(c7, i7);
    }

    /* renamed from: h */
    public static MenuItem m4387h(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setContentDescription(charSequence);
    }

    /* renamed from: i */
    public static MenuItem m4388i(MenuItem menuItem, ColorStateList colorStateList) {
        return menuItem.setIconTintList(colorStateList);
    }

    /* renamed from: j */
    public static MenuItem m4389j(MenuItem menuItem, PorterDuff.Mode mode) {
        return menuItem.setIconTintMode(mode);
    }

    /* renamed from: k */
    public static MenuItem m4390k(MenuItem menuItem, char c7, int i7) {
        return menuItem.setNumericShortcut(c7, i7);
    }

    /* renamed from: l */
    public static MenuItem m4391l(MenuItem menuItem, char c7, char c8, int i7, int i8) {
        return menuItem.setShortcut(c7, c8, i7, i8);
    }

    /* renamed from: m */
    public static MenuItem m4392m(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setTooltipText(charSequence);
    }
}
