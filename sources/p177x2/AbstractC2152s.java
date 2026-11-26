package p177x2;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x2.s */
/* loaded from: classes.dex */
public abstract class AbstractC2152s {
    /* renamed from: a */
    public static CharSequence m4798a(PrecomputedText precomputedText) {
        return precomputedText;
    }

    /* renamed from: b */
    public static String[] m4799b(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* renamed from: c */
    public static PrecomputedText.Params m4800c(TextView textView) {
        return textView.getTextMetricsParams();
    }

    /* renamed from: d */
    public static void m4801d(TextView textView, int i7) {
        textView.setFirstBaselineToTopHeight(i7);
    }
}
