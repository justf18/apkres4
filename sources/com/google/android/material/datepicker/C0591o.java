package com.google.android.material.datepicker;

import android.view.View;
import p151t2.C1879e2;
import p151t2.InterfaceC1935w;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
public final class C0591o implements InterfaceC1935w {

    /* renamed from: c */
    public final /* synthetic */ int f3413c;

    /* renamed from: d */
    public final /* synthetic */ View f3414d;

    /* renamed from: e */
    public final /* synthetic */ int f3415e;

    public C0591o(View view, int i7, int i8) {
        this.f3413c = i7;
        this.f3414d = view;
        this.f3415e = i8;
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public final C1879e2 mo84l(View view, C1879e2 c1879e2) {
        int i7 = c1879e2.f7805a.mo4215f(7).f6530b;
        View view2 = this.f3414d;
        int i8 = this.f3413c;
        if (i8 >= 0) {
            view2.getLayoutParams().height = i8 + i7;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f3415e + i7, view2.getPaddingRight(), view2.getPaddingBottom());
        return c1879e2;
    }
}
