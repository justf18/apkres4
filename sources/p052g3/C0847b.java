package p052g3;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import androidx.emoji2.text.C0226f;
import androidx.emoji2.text.C0232l;
import java.nio.ByteBuffer;
import p015b5.C0525f;
import p044f3.C0826b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.b */
/* loaded from: classes.dex */
public final class C0847b extends InputConnectionWrapper {

    /* renamed from: a */
    public final EditText f5222a;

    /* renamed from: b */
    public final C0525f f5223b;

    public C0847b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        C0525f c0525f = new C0525f(16);
        super(inputConnection, false);
        this.f5222a = editText;
        this.f5223b = c0525f;
        if (C0232l.f1421k != null) {
            C0232l c0232lM828a = C0232l.m828a();
            if (c0232lM828a.m829b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C0226f c0226f = c0232lM828a.f1426e;
            c0226f.getClass();
            Bundle bundle = editorInfo.extras;
            C0826b c0826b = (C0826b) c0226f.f1413c.f1463c;
            int iM2439a = c0826b.m2439a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM2439a != 0 ? ((ByteBuffer) c0826b.f5160d).getInt(iM2439a + c0826b.f5157a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i7, int i8) {
        Editable editableText = this.f5222a.getEditableText();
        this.f5223b.getClass();
        return C0525f.m1743l(this, editableText, i7, i8, false) || super.deleteSurroundingText(i7, i8);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i7, int i8) {
        Editable editableText = this.f5222a.getEditableText();
        this.f5223b.getClass();
        return C0525f.m1743l(this, editableText, i7, i8, true) || super.deleteSurroundingTextInCodePoints(i7, i8);
    }
}
