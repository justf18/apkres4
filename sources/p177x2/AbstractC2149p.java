package p177x2;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import java.util.Locale;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x2.p */
/* loaded from: classes.dex */
public abstract class AbstractC2149p {
    /* renamed from: a */
    public static Drawable[] m4781a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* renamed from: b */
    public static int m4782b(View view) {
        return view.getLayoutDirection();
    }

    /* renamed from: c */
    public static int m4783c(View view) {
        return view.getTextDirection();
    }

    /* renamed from: d */
    public static Locale m4784d(TextView textView) {
        return textView.getTextLocale();
    }

    /* renamed from: e */
    public static void m4785e(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: f */
    public static void m4786f(TextView textView, int i7, int i8, int i9, int i10) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i8, i9, i10);
    }

    /* renamed from: g */
    public static void m4787g(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: h */
    public static void m4788h(View view, int i7) {
        view.setTextDirection(i7);
    }
}
