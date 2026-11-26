package p088l0;

import android.view.autofill.AutofillManager;
import androidx.compose.p008ui.platform.AbstractC0129f;
import androidx.compose.p008ui.platform.AndroidComposeView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l0.a */
/* loaded from: classes.dex */
public final class C1342a implements InterfaceC1344c {

    /* renamed from: a */
    public final AndroidComposeView f6520a;

    /* renamed from: b */
    public final C1348g f6521b;

    /* renamed from: c */
    public final AutofillManager f6522c;

    public C1342a(AndroidComposeView androidComposeView, C1348g c1348g) {
        this.f6520a = androidComposeView;
        this.f6521b = c1348g;
        AutofillManager autofillManagerM405m = AbstractC0129f.m405m(androidComposeView.getContext().getSystemService(AbstractC0129f.m406n()));
        if (autofillManagerM405m == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f6522c = autofillManagerM405m;
        androidComposeView.setImportantForAutofill(1);
    }
}
