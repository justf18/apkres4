package p138r4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import p029d4.C0724a;
import p130q3.AbstractC1714j;
import p130q3.C1720p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.c0 */
/* loaded from: classes.dex */
public final class C1765c0 extends AbstractC1714j {
    @Override // p130q3.AbstractC1714j
    /* renamed from: c */
    public final void mo3979c(C1720p c1720p) {
        View view = c1720p.f7392b;
        if (view instanceof TextView) {
            c1720p.f7391a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: f */
    public final void mo3981f(C1720p c1720p) {
        View view = c1720p.f7392b;
        if (view instanceof TextView) {
            c1720p.f7391a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: j */
    public final Animator mo3995j(ViewGroup viewGroup, C1720p c1720p, C1720p c1720p2) {
        if (c1720p == null || c1720p2 == null || !(c1720p.f7392b instanceof TextView)) {
            return null;
        }
        View view = c1720p2.f7392b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = c1720p.f7391a;
        HashMap map2 = c1720p2.f7391a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new C0724a(5, textView));
        return valueAnimatorOfFloat;
    }
}
