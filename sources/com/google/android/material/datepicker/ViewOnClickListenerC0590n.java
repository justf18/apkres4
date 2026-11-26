package com.google.android.material.datepicker;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import p062h5.C0944d;
import p062h5.C0950j;
import p062h5.C0961u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0590n implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f3411c;

    /* renamed from: d */
    public final /* synthetic */ Object f3412d;

    public /* synthetic */ ViewOnClickListenerC0590n(int i7, Object obj) {
        this.f3411c = i7;
        this.f3412d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3411c) {
            case 0:
                ((C0592p) this.f3412d).m1941z();
                throw null;
            case 1:
                C0944d c0944d = (C0944d) this.f3412d;
                EditText editText = c0944d.f5402i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                c0944d.m2679p();
                return;
            case 2:
                ((C0950j) this.f3412d).m2659t();
                return;
            default:
                C0961u c0961u = (C0961u) this.f3412d;
                EditText editText2 = c0961u.f5498f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = c0961u.f5498f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    c0961u.f5498f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    c0961u.f5498f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    c0961u.f5498f.setSelection(selectionEnd);
                }
                c0961u.m2679p();
                return;
        }
    }
}
