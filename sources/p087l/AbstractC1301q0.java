package p087l;

import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.q0 */
/* loaded from: classes.dex */
public abstract class AbstractC1301q0 {
    /* renamed from: a */
    public static int m3212a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    /* renamed from: b */
    public static void m3213b(TextView textView, int i7, int i8, int i9, int i10) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i7, i8, i9, i10);
    }

    /* renamed from: c */
    public static void m3214c(TextView textView, int[] iArr, int i7) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i7);
    }

    /* renamed from: d */
    public static boolean m3215d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
