package p158u2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.a */
/* loaded from: classes.dex */
public final class C1981a extends ClickableSpan {

    /* renamed from: c */
    public final int f7972c;

    /* renamed from: d */
    public final C1994n f7973d;

    /* renamed from: e */
    public final int f7974e;

    public C1981a(int i7, C1994n c1994n, int i8) {
        this.f7972c = i7;
        this.f7973d = c1994n;
        this.f7974e = i8;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f7972c);
        this.f7973d.f7995a.performAction(this.f7974e, bundle);
    }
}
