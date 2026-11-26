package p138r4;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p069i4.C1009b;
import p179x4.C2166d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.b0 */
/* loaded from: classes.dex */
public final class C1763b0 {

    /* renamed from: c */
    public float f7542c;

    /* renamed from: d */
    public float f7543d;

    /* renamed from: f */
    public final WeakReference f7545f;

    /* renamed from: g */
    public C2166d f7546g;

    /* renamed from: a */
    public final TextPaint f7540a = new TextPaint(1);

    /* renamed from: b */
    public final C1009b f7541b = new C1009b(1, this);

    /* renamed from: e */
    public boolean f7544e = true;

    public C1763b0(InterfaceC1761a0 interfaceC1761a0) {
        this.f7545f = new WeakReference(null);
        this.f7545f = new WeakReference(interfaceC1761a0);
    }

    /* renamed from: a */
    public final float m4056a(String str) {
        if (!this.f7544e) {
            return this.f7542c;
        }
        m4057b(str);
        return this.f7542c;
    }

    /* renamed from: b */
    public final void m4057b(String str) {
        TextPaint textPaint = this.f7540a;
        this.f7542c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f7543d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f7544e = false;
    }

    /* renamed from: c */
    public final void m4058c(C2166d c2166d, Context context) {
        if (this.f7546g != c2166d) {
            this.f7546g = c2166d;
            if (c2166d != null) {
                TextPaint textPaint = this.f7540a;
                C1009b c1009b = this.f7541b;
                c2166d.m4822f(context, textPaint, c1009b);
                InterfaceC1761a0 interfaceC1761a0 = (InterfaceC1761a0) this.f7545f.get();
                if (interfaceC1761a0 != null) {
                    textPaint.drawableState = interfaceC1761a0.getState();
                }
                c2166d.m4821e(context, textPaint, c1009b);
                this.f7544e = true;
            }
            InterfaceC1761a0 interfaceC1761a02 = (InterfaceC1761a0) this.f7545f.get();
            if (interfaceC1761a02 != null) {
                interfaceC1761a02.mo1746a();
                interfaceC1761a02.onStateChange(interfaceC1761a02.getState());
            }
        }
    }
}
