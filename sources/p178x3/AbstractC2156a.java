package p178x3;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.activity.AbstractC0068h;
import p068i3.C1006a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.a */
/* loaded from: classes.dex */
public abstract class AbstractC2156a {

    /* renamed from: a */
    public static final LinearInterpolator f8730a = new LinearInterpolator();

    /* renamed from: b */
    public static final C1006a f8731b = new C1006a(1);

    /* renamed from: c */
    public static final C1006a f8732c = new C1006a(0);

    /* renamed from: d */
    public static final C1006a f8733d = new C1006a(C1006a.f5617e);

    /* renamed from: e */
    public static final DecelerateInterpolator f8734e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m4803a(float f7, float f8, float f9) {
        return AbstractC0068h.m144d(f8, f7, f9, f7);
    }

    /* renamed from: b */
    public static float m4804b(float f7, float f8, float f9, float f10, float f11) {
        return f11 <= f9 ? f7 : f11 >= f10 ? f8 : m4803a(f7, f8, (f11 - f9) / (f10 - f9));
    }

    /* renamed from: c */
    public static int m4805c(int i7, float f7, int i8) {
        return Math.round(f7 * (i8 - i7)) + i7;
    }
}
