package p026d1;

import android.graphics.Matrix;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p008ui.platform.AbstractC0129f;
import androidx.compose.p008ui.platform.AbstractC0193u1;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0140h0;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p016c.C0546a;
import p048g.AbstractC0836a;
import p058h1.AbstractC0902j;
import p058h1.C0894b;
import p082k1.C1177b;
import p093l5.EnumC1380c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d1.d */
/* loaded from: classes.dex */
public final class C0691d {

    /* renamed from: a */
    public final View f4328a;

    /* renamed from: b */
    public final Object f4329b;

    public C0691d(View view) {
        this.f4328a = view;
        EnumC1380c[] enumC1380cArr = EnumC1380c.f6597c;
        this.f4329b = AbstractC0836a.m2471R(new C0140h0(9, this));
    }

    /* renamed from: a */
    public AutofillId m2228a(long j7) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionM641k = AbstractC0193u1.m641k(this.f4329b);
        C0546a c0546aM42x = AbstractC0000a.m42x(this.f4328a);
        Objects.requireNonNull(c0546aM42x);
        return AbstractC0689b.m2221a(contentCaptureSessionM641k, AbstractC0129f.m404l(c0546aM42x.f3012a), j7);
    }

    public C0691d(ContentCaptureSession contentCaptureSession, View view) {
        this.f4329b = contentCaptureSession;
        this.f4328a = view;
    }

    public C0691d(View view, AndroidComposeView androidComposeView) {
        new C0691d(view);
        Choreographer.getInstance();
        this.f4328a = view;
        new C1177b(new C0894b(HttpUrl.FRAGMENT_ENCODE_SET, null, null, null), AbstractC0902j.f5355a);
        new ArrayList();
        EnumC1380c[] enumC1380cArr = EnumC1380c.f6597c;
        this.f4329b = AbstractC0836a.m2471R(new C0140h0(10, this));
        new CursorAnchorInfo.Builder();
        new Matrix();
    }
}
