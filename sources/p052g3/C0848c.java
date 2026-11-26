package p052g3;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.AbstractC0229i;
import androidx.emoji2.text.C0232l;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.c */
/* loaded from: classes.dex */
public final class C0848c extends AbstractC0229i {

    /* renamed from: a */
    public final WeakReference f5224a;

    /* renamed from: b */
    public final WeakReference f5225b;

    public C0848c(TextView textView, C0849d c0849d) {
        this.f5224a = new WeakReference(textView);
        this.f5225b = new WeakReference(c0849d);
    }

    @Override // androidx.emoji2.text.AbstractC0229i
    /* renamed from: b */
    public final void mo826b() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f5224a.get();
        InputFilter inputFilter = (InputFilter) this.f5225b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C0232l c0232lM828a = C0232l.m828a();
                    if (text == null) {
                        length = 0;
                    } else {
                        c0232lM828a.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceM832e = c0232lM828a.m832e(text, 0, length);
                    if (text == charSequenceM832e) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceM832e);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceM832e);
                    textView.setText(charSequenceM832e);
                    if (charSequenceM832e instanceof Spannable) {
                        Spannable spannable = (Spannable) charSequenceM832e;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
