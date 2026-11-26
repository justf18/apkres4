package p088l0;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l0.e */
/* loaded from: classes.dex */
public final class C1346e {

    /* renamed from: a */
    public static final C1346e f6524a = new C1346e();

    /* renamed from: a */
    public final AutofillId m3314a(ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    /* renamed from: b */
    public final boolean m3315b(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    /* renamed from: c */
    public final boolean m3316c(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    /* renamed from: d */
    public final boolean m3317d(AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    /* renamed from: e */
    public final boolean m3318e(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    /* renamed from: f */
    public final void m3319f(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    /* renamed from: g */
    public final void m3320g(ViewStructure viewStructure, AutofillId autofillId, int i7) {
        viewStructure.setAutofillId(autofillId, i7);
    }

    /* renamed from: h */
    public final void m3321h(ViewStructure viewStructure, int i7) {
        viewStructure.setAutofillType(i7);
    }

    /* renamed from: i */
    public final CharSequence m3322i(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }
}
