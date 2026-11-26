package p062h5;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import okhttp3.HttpUrl;
import p151t2.C1868c;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.x */
/* loaded from: classes.dex */
public final class C0964x extends C1868c {

    /* renamed from: f */
    public final TextInputLayout f5512f;

    public C0964x(TextInputLayout textInputLayout) {
        this.f5512f = textInputLayout;
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
        this.f7796c.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f5512f;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z6 = textInputLayout.f3927v0;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z7 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : HttpUrl.FRAGMENT_ENCODE_SET;
        C0962v c0962v = textInputLayout.f3890d;
        AppCompatTextView appCompatTextView = c0962v.f5501d;
        if (appCompatTextView.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(appCompatTextView);
            accessibilityNodeInfo.setTraversalAfter(appCompatTextView);
        } else {
            accessibilityNodeInfo.setTraversalAfter(c0962v.f5503f);
        }
        if (!zIsEmpty) {
            c1994n.m4546o(text);
        } else if (!TextUtils.isEmpty(string)) {
            c1994n.m4546o(string);
            if (!z6 && placeholderText != null) {
                c1994n.m4546o(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            c1994n.m4546o(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 26) {
                c1994n.m4544m(string);
            } else {
                if (!zIsEmpty) {
                    string = ((Object) text) + ", " + string;
                }
                c1994n.m4546o(string);
            }
            if (i7 >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                c1994n.m4539h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z7) {
            if (zIsEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        AppCompatTextView appCompatTextView2 = textInputLayout.f3906l.f5490y;
        if (appCompatTextView2 != null) {
            accessibilityNodeInfo.setLabelFor(appCompatTextView2);
        }
        textInputLayout.f3892e.m2664b().mo2656m(c1994n);
    }

    @Override // p151t2.C1868c
    /* renamed from: i */
    public final void mo1282i(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1282i(view, accessibilityEvent);
        this.f5512f.f3892e.m2664b().mo2657n(accessibilityEvent);
    }
}
