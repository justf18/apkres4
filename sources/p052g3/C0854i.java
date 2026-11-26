package p052g3;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C0232l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.i */
/* loaded from: classes.dex */
public final class C0854i implements TextWatcher {

    /* renamed from: c */
    public final EditText f5236c;

    /* renamed from: d */
    public C0853h f5237d;

    /* renamed from: e */
    public boolean f5238e = true;

    public C0854i(EditText editText) {
        this.f5236c = editText;
    }

    /* renamed from: a */
    public static void m2532a(EditText editText, int i7) {
        int length;
        if (i7 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0232l c0232lM828a = C0232l.m828a();
            if (editableText == null) {
                length = 0;
            } else {
                c0232lM828a.getClass();
                length = editableText.length();
            }
            c0232lM828a.m832e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) throws Throwable {
        EditText editText = this.f5236c;
        if (editText.isInEditMode() || !this.f5238e || C0232l.f1421k == null || i8 > i9 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM829b = C0232l.m828a().m829b();
        if (iM829b != 0) {
            if (iM829b == 1) {
                C0232l.m828a().m832e((Spannable) charSequence, i7, i9 + i7);
                return;
            } else if (iM829b != 3) {
                return;
            }
        }
        C0232l c0232lM828a = C0232l.m828a();
        if (this.f5237d == null) {
            this.f5237d = new C0853h(editText);
        }
        c0232lM828a.m833f(this.f5237d);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
    }
}
