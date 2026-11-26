package p138r4;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.z */
/* loaded from: classes.dex */
public final class C1794z {

    /* renamed from: a */
    public CharSequence f7680a;

    /* renamed from: b */
    public final TextPaint f7681b;

    /* renamed from: c */
    public final int f7682c;

    /* renamed from: d */
    public int f7683d;

    /* renamed from: k */
    public boolean f7690k;

    /* renamed from: e */
    public Layout.Alignment f7684e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f */
    public int f7685f = Integer.MAX_VALUE;

    /* renamed from: g */
    public float f7686g = 0.0f;

    /* renamed from: h */
    public float f7687h = 1.0f;

    /* renamed from: i */
    public int f7688i = 1;

    /* renamed from: j */
    public boolean f7689j = true;

    /* renamed from: l */
    public TextUtils.TruncateAt f7691l = null;

    public C1794z(CharSequence charSequence, TextPaint textPaint, int i7) {
        this.f7680a = charSequence;
        this.f7681b = textPaint;
        this.f7682c = i7;
        this.f7683d = charSequence.length();
    }

    /* renamed from: a */
    public final StaticLayout m4100a() {
        if (this.f7680a == null) {
            this.f7680a = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        int iMax = Math.max(0, this.f7682c);
        CharSequence charSequenceEllipsize = this.f7680a;
        int i7 = this.f7685f;
        TextPaint textPaint = this.f7681b;
        if (i7 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f7691l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f7683d);
        this.f7683d = iMin;
        if (this.f7690k && this.f7685f == 1) {
            this.f7684e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f7684e);
        builderObtain.setIncludePad(this.f7689j);
        builderObtain.setTextDirection(this.f7690k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f7691l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f7685f);
        float f7 = this.f7686g;
        if (f7 != 0.0f || this.f7687h != 1.0f) {
            builderObtain.setLineSpacing(f7, this.f7687h);
        }
        if (this.f7685f > 1) {
            builderObtain.setHyphenationFrequency(this.f7688i);
        }
        return builderObtain.build();
    }
}
