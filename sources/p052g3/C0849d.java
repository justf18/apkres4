package p052g3;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C0232l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.d */
/* loaded from: classes.dex */
public final class C0849d implements InputFilter {

    /* renamed from: a */
    public final TextView f5226a;

    /* renamed from: b */
    public C0848c f5227b;

    public C0849d(TextView textView) {
        this.f5226a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i7, int i8, Spanned spanned, int i9, int i10) {
        TextView textView = this.f5226a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iM829b = C0232l.m828a().m829b();
        if (iM829b != 0) {
            if (iM829b == 1) {
                if ((i10 == 0 && i9 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i7 != 0 || i8 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i7, i8);
                }
                return C0232l.m828a().m832e(charSequence, 0, charSequence.length());
            }
            if (iM829b != 3) {
                return charSequence;
            }
        }
        C0232l c0232lM828a = C0232l.m828a();
        if (this.f5227b == null) {
            this.f5227b = new C0848c(textView, this);
        }
        c0232lM828a.m833f(this.f5227b);
        return charSequence;
    }
}
