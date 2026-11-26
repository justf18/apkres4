package p172w2;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import p029d4.C0727d;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w2.d */
/* loaded from: classes.dex */
public final class C2081d extends InputConnectionWrapper {

    /* renamed from: a */
    public final /* synthetic */ C0727d f8228a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2081d(InputConnection inputConnection, C0727d c0727d) {
        super(inputConnection, false);
        this.f8228a = c0727d;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i7, Bundle bundle) {
        C1732b c1732b = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            c1732b = new C1732b(16, new C2083f(inputContentInfo));
        }
        if (this.f8228a.m2288b(c1732b, i7, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i7, bundle);
    }
}
