package p136r2;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.p008ui.platform.AbstractC0158l2;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r2.d */
/* loaded from: classes.dex */
public final class C1739d {

    /* renamed from: a */
    public final TextPaint f7443a;

    /* renamed from: b */
    public final TextDirectionHeuristic f7444b;

    /* renamed from: c */
    public final int f7445c;

    /* renamed from: d */
    public final int f7446d;

    public C1739d(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0158l2.m544i(textPaint).setBreakStrategy(i7).setHyphenationFrequency(i8).setTextDirection(textDirectionHeuristic).build();
        }
        this.f7443a = textPaint;
        this.f7444b = textDirectionHeuristic;
        this.f7445c = i7;
        this.f7446d = i8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1739d)) {
            return false;
        }
        C1739d c1739d = (C1739d) obj;
        if (this.f7445c != c1739d.f7445c || this.f7446d != c1739d.f7446d) {
            return false;
        }
        TextPaint textPaint = this.f7443a;
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = c1739d.f7443a;
        if (textSize != textPaint2.getTextSize() || textPaint.getTextScaleX() != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
            return false;
        }
        if (textPaint.getTypeface() == null) {
            if (textPaint2.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint.getTypeface().equals(textPaint2.getTypeface())) {
            return false;
        }
        return this.f7444b == c1739d.f7444b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f7443a;
        return AbstractC1841b.m4191b(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f7444b, Integer.valueOf(this.f7445c), Integer.valueOf(this.f7446d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f7443a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        int i7 = Build.VERSION.SDK_INT;
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        if (i7 >= 26) {
            sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb.append(", textDir=" + this.f7444b);
        sb.append(", breakStrategy=" + this.f7445c);
        sb.append(", hyphenationFrequency=" + this.f7446d);
        sb.append("}");
        return sb.toString();
    }

    public C1739d(PrecomputedText.Params params) {
        this.f7443a = params.getTextPaint();
        this.f7444b = params.getTextDirection();
        this.f7445c = params.getBreakStrategy();
        this.f7446d = params.getHyphenationFrequency();
    }
}
