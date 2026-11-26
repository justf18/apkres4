package p087l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.emoji2.text.C0241u;
import p032e.AbstractC0735a;
import p090l2.AbstractC1351a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.y2 */
/* loaded from: classes.dex */
public abstract class AbstractC1337y2 {

    /* renamed from: a */
    public static final ThreadLocal f6480a = new ThreadLocal();

    /* renamed from: b */
    public static final int[] f6481b = {-16842910};

    /* renamed from: c */
    public static final int[] f6482c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f6483d = {R.attr.state_pressed};

    /* renamed from: e */
    public static final int[] f6484e = {R.attr.state_checked};

    /* renamed from: f */
    public static final int[] f6485f = new int[0];

    /* renamed from: g */
    public static final int[] f6486g = new int[1];

    /* renamed from: a */
    public static void m3270a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC0735a.f4721k);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                view.getClass().toString();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m3271b(Context context, int i7) {
        ColorStateList colorStateListM3273d = m3273d(context, i7);
        if (colorStateListM3273d != null && colorStateListM3273d.isStateful()) {
            return colorStateListM3273d.getColorForState(f6481b, colorStateListM3273d.getDefaultColor());
        }
        ThreadLocal threadLocal = f6480a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f7 = typedValue.getFloat();
        return AbstractC1351a.m3329e(m3272c(context, i7), Math.round(Color.alpha(r4) * f7));
    }

    /* renamed from: c */
    public static int m3272c(Context context, int i7) {
        int[] iArr = f6486g;
        iArr[0] = i7;
        C0241u c0241uM844O = C0241u.m844O(context, null, iArr);
        try {
            return ((TypedArray) c0241uM844O.f1450e).getColor(0, 0);
        } finally {
            c0241uM844O.m863S();
        }
    }

    /* renamed from: d */
    public static ColorStateList m3273d(Context context, int i7) {
        int[] iArr = f6486g;
        iArr[0] = i7;
        C0241u c0241uM844O = C0241u.m844O(context, null, iArr);
        try {
            return c0241uM844O.m888z(0);
        } finally {
            c0241uM844O.m863S();
        }
    }
}
