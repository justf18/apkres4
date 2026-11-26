package p185y4;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;
import p090l2.AbstractC1351a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y4.a */
/* loaded from: classes.dex */
public abstract class AbstractC2207a {

    /* renamed from: a */
    public static final int[] f9079a = {R.attr.state_pressed};

    /* renamed from: b */
    public static final int[] f9080b = {R.attr.state_focused};

    /* renamed from: c */
    public static final int[] f9081c = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: d */
    public static final int[] f9082d = {R.attr.state_selected};

    /* renamed from: e */
    public static final int[] f9083e = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: a */
    public static ColorStateList m4882a(ColorStateList colorStateList) {
        int[] iArr = f9080b;
        return new ColorStateList(new int[][]{f9082d, iArr, StateSet.NOTHING}, new int[]{m4883b(colorStateList, f9081c), m4883b(colorStateList, iArr), m4883b(colorStateList, f9079a)});
    }

    /* renamed from: b */
    public static int m4883b(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return AbstractC1351a.m3329e(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    /* renamed from: c */
    public static ColorStateList m4884c(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(f9083e, 0));
        }
        return colorStateList;
    }
}
