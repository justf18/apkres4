package androidx.compose.p008ui.platform;

import android.text.PrecomputedText;
import android.text.TextPaint;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.l2 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0158l2 {
    /* renamed from: i */
    public static /* synthetic */ PrecomputedText.Params.Builder m544i(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* renamed from: w */
    public static /* bridge */ /* synthetic */ boolean m558w(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
