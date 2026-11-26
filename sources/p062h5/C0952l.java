package p062h5;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.l */
/* loaded from: classes.dex */
public final class C0952l {

    /* renamed from: a */
    public final /* synthetic */ C0954n f5429a;

    public C0952l(C0954n c0954n) {
        this.f5429a = c0954n;
    }

    /* renamed from: a */
    public final void m2660a(TextInputLayout textInputLayout) {
        C0954n c0954n = this.f5429a;
        C0951k c0951k = c0954n.f5453x;
        if (c0954n.f5450u == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = c0954n.f5450u;
        if (editText != null) {
            editText.removeTextChangedListener(c0951k);
            if (c0954n.f5450u.getOnFocusChangeListener() == c0954n.m2664b().mo2643e()) {
                c0954n.f5450u.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        c0954n.f5450u = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(c0951k);
        }
        c0954n.m2664b().mo2646l(c0954n.f5450u);
        c0954n.m2672j(c0954n.m2664b());
    }
}
