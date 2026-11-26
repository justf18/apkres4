package p178x3;

import android.animation.TypeEvaluator;
import androidx.activity.AbstractC0068h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.b */
/* loaded from: classes.dex */
public final class C2157b implements TypeEvaluator {

    /* renamed from: a */
    public static final C2157b f8735a = new C2157b();

    /* renamed from: a */
    public static Integer m4806a(float f7, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f8 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f9 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fM144d = AbstractC0068h.m144d(f9, f8, f7, f8);
        float fM144d2 = AbstractC0068h.m144d(fPow4, fPow, f7, fPow);
        float fM144d3 = AbstractC0068h.m144d(fPow5, fPow2, f7, fPow2);
        float fM144d4 = AbstractC0068h.m144d(fPow6, fPow3, f7, fPow3);
        float fPow7 = ((float) Math.pow(fM144d2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fM144d3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fM144d4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fM144d * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }

    @Override // android.animation.TypeEvaluator
    public final /* bridge */ /* synthetic */ Object evaluate(float f7, Object obj, Object obj2) {
        return m4806a(f7, (Integer) obj, (Integer) obj2);
    }
}
