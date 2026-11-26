package com.google.android.material.datepicker;

import androidx.recyclerview.widget.C0345b1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.h */
/* loaded from: classes.dex */
public final class C0584h extends LinearLayoutManager {

    /* renamed from: E */
    public final /* synthetic */ int f3391E;

    /* renamed from: F */
    public final /* synthetic */ C0589m f3392F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0584h(C0589m c0589m, int i7, int i8) {
        super(i7);
        this.f3392F = c0589m;
        this.f3391E = i8;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: A0 */
    public final void mo1094A0(C0345b1 c0345b1, int[] iArr) {
        int i7 = this.f3391E;
        C0589m c0589m = this.f3392F;
        if (i7 == 0) {
            iArr[0] = c0589m.f3406a0.getWidth();
            iArr[1] = c0589m.f3406a0.getWidth();
        } else {
            iArr[0] = c0589m.f3406a0.getHeight();
            iArr[1] = c0589m.f3406a0.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x0 */
    public final void mo1136x0(RecyclerView recyclerView, int i7) {
        C0600x c0600x = new C0600x(recyclerView.getContext());
        c0600x.f2197a = i7;
        m1370y0(c0600x);
    }
}
