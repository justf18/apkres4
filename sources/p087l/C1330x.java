package p087l;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import p001a0.C0001a;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.x */
/* loaded from: classes.dex */
public final class C1330x {

    /* renamed from: a */
    public final TextView f6476a;

    /* renamed from: b */
    public final C0001a f6477b;

    public C1330x(TextView textView) {
        this.f6476a = textView;
        this.f6477b = new C0001a(textView);
    }

    /* renamed from: a */
    public final InputFilter[] m3264a(InputFilter[] inputFilterArr) {
        return ((AbstractC0836a) this.f6477b.f9d).mo2510I(inputFilterArr);
    }

    /* renamed from: b */
    public final void m3265b(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = this.f6476a.getContext().obtainStyledAttributes(attributeSet, AbstractC0735a.f4720j, i7, 0);
        try {
            boolean z6 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m3267d(z6);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    public final void m3266c(boolean z6) {
        ((AbstractC0836a) this.f6477b.f9d).mo2512X(z6);
    }

    /* renamed from: d */
    public final void m3267d(boolean z6) {
        ((AbstractC0836a) this.f6477b.f9d).mo2513Y(z6);
    }
}
