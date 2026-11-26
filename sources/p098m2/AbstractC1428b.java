package p098m2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1428b {
    /* renamed from: a */
    public static void m3417a(Drawable drawable, Resources.Theme theme) {
        drawable.applyTheme(theme);
    }

    /* renamed from: b */
    public static boolean m3418b(Drawable drawable) {
        return drawable.canApplyTheme();
    }

    /* renamed from: c */
    public static ColorFilter m3419c(Drawable drawable) {
        return drawable.getColorFilter();
    }

    /* renamed from: d */
    public static void m3420d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        drawable.inflate(resources, xmlPullParser, attributeSet, theme);
    }

    /* renamed from: e */
    public static void m3421e(Drawable drawable, float f7, float f8) {
        drawable.setHotspot(f7, f8);
    }

    /* renamed from: f */
    public static void m3422f(Drawable drawable, int i7, int i8, int i9, int i10) {
        drawable.setHotspotBounds(i7, i8, i9, i10);
    }

    /* renamed from: g */
    public static void m3423g(Drawable drawable, int i7) {
        drawable.setTint(i7);
    }

    /* renamed from: h */
    public static void m3424h(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    /* renamed from: i */
    public static void m3425i(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }
}
