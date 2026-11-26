package p030d5;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okhttp3.HttpUrl;
import p013b3.AbstractC0503b;
import p101m5.AbstractC1445k;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d5.a */
/* loaded from: classes.dex */
public final class C0729a extends AbstractC0503b {

    /* renamed from: s */
    public final AbstractC0731c f4641s;

    /* renamed from: t */
    public final Rect f4642t;

    public C0729a(AbstractC0731c abstractC0731c) {
        super(abstractC0731c);
        this.f4642t = new Rect();
        this.f4641s = abstractC0731c;
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: r */
    public final int mo1701r(float f7, float f8) {
        int i7 = 0;
        while (true) {
            AbstractC0731c abstractC0731c = this.f4641s;
            if (i7 >= abstractC0731c.getValues().size()) {
                return -1;
            }
            Rect rect = this.f4642t;
            abstractC0731c.m2307t(i7, rect);
            if (rect.contains((int) f7, (int) f8)) {
                return i7;
            }
            i7++;
        }
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: s */
    public final void mo1702s(ArrayList arrayList) {
        for (int i7 = 0; i7 < this.f4641s.getValues().size(); i7++) {
            arrayList.add(Integer.valueOf(i7));
        }
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: w */
    public final boolean mo1706w(int i7, int i8, Bundle bundle) {
        AbstractC0731c abstractC0731c = this.f4641s;
        if (!abstractC0731c.isEnabled()) {
            return false;
        }
        if (i8 != 4096 && i8 != 8192) {
            if (i8 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !abstractC0731c.m2305r(i7, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                return false;
            }
            abstractC0731c.m2308u();
            abstractC0731c.postInvalidate();
            m1703t(i7);
            return true;
        }
        float fRound = abstractC0731c.f4663P;
        if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if ((abstractC0731c.f4659L - abstractC0731c.f4658K) / fRound > 20) {
            fRound *= Math.round(r1 / r4);
        }
        if (i8 == 8192) {
            fRound = -fRound;
        }
        if (abstractC0731c.m2297i()) {
            fRound = -fRound;
        }
        if (!abstractC0731c.m2305r(i7, AbstractC1445k.m3514m(abstractC0731c.getValues().get(i7).floatValue() + fRound, abstractC0731c.getValueFrom(), abstractC0731c.getValueTo()))) {
            return false;
        }
        abstractC0731c.m2308u();
        abstractC0731c.postInvalidate();
        m1703t(i7);
        return true;
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: y */
    public final void mo1708y(int i7, C1994n c1994n) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
        c1994n.m4534b(C1988h.f7988q);
        AbstractC0731c abstractC0731c = this.f4641s;
        List<Float> values = abstractC0731c.getValues();
        Float f7 = values.get(i7);
        float fFloatValue = f7.floatValue();
        float valueFrom = abstractC0731c.getValueFrom();
        float valueTo = abstractC0731c.getValueTo();
        if (abstractC0731c.isEnabled()) {
            if (fFloatValue > valueFrom) {
                c1994n.m4533a(8192);
            }
            if (fFloatValue < valueTo) {
                c1994n.m4533a(4096);
            }
        }
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
        c1994n.m4540i(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (abstractC0731c.getContentDescription() != null) {
            sb.append(abstractC0731c.getContentDescription());
            sb.append(",");
        }
        String str = String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", f7);
        String string = abstractC0731c.getContext().getString(R.string.material_slider_value);
        if (values.size() > 1) {
            string = i7 == abstractC0731c.getValues().size() - 1 ? abstractC0731c.getContext().getString(R.string.material_slider_range_end) : i7 == 0 ? abstractC0731c.getContext().getString(R.string.material_slider_range_start) : HttpUrl.FRAGMENT_ENCODE_SET;
        }
        Locale locale = Locale.US;
        sb.append(string + ", " + str);
        c1994n.m4543l(sb.toString());
        Rect rect = this.f4642t;
        abstractC0731c.m2307t(i7, rect);
        accessibilityNodeInfo.setBoundsInParent(rect);
    }
}
