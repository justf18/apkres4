package p052g3;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.C0232l;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.g */
/* loaded from: classes.dex */
public final class C0852g extends AbstractC0836a {

    /* renamed from: a */
    public final C0851f f5233a;

    public C0852g(TextView textView) {
        this.f5233a = new C0851f(textView);
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: I */
    public final InputFilter[] mo2510I(InputFilter[] inputFilterArr) {
        return !(C0232l.f1421k != null) ? inputFilterArr : this.f5233a.mo2510I(inputFilterArr);
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: O */
    public final boolean mo2511O() {
        return this.f5233a.f5232c;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: X */
    public final void mo2512X(boolean z6) {
        if (C0232l.f1421k != null) {
            this.f5233a.mo2512X(z6);
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: Y */
    public final void mo2513Y(boolean z6) {
        C0851f c0851f = this.f5233a;
        if (C0232l.f1421k != null) {
            c0851f.mo2513Y(z6);
        } else {
            c0851f.f5232c = z6;
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: j0 */
    public final TransformationMethod mo2514j0(TransformationMethod transformationMethod) {
        return !(C0232l.f1421k != null) ? transformationMethod : this.f5233a.mo2514j0(transformationMethod);
    }
}
