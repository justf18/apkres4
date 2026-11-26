package p062h5;

import android.text.Editable;
import p138r4.AbstractC1767d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.k */
/* loaded from: classes.dex */
public final class C0951k extends AbstractC1767d0 {

    /* renamed from: c */
    public final /* synthetic */ C0954n f5428c;

    public C0951k(C0954n c0954n) {
        this.f5428c = c0954n;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f5428c.m2664b().mo2640a();
    }

    @Override // p138r4.AbstractC1767d0, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        this.f5428c.m2664b().mo2677b();
    }
}
