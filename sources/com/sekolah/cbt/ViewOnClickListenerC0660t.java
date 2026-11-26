package com.sekolah.cbt;

import android.view.View;
import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.t */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0660t implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4272c;

    /* renamed from: d */
    public final /* synthetic */ Object f4273d;

    public /* synthetic */ ViewOnClickListenerC0660t(int i7, Object obj) {
        this.f4272c = i7;
        this.f4273d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4272c) {
            case 0:
                MainActivity.onCreate$lambda$1((MainActivity) this.f4273d, view);
                break;
            case 1:
                MainActivity.onCreate$lambda$2((MainActivity) this.f4273d, view);
                break;
            case 2:
                MainActivity.onCreate$lambda$3((MainActivity) this.f4273d, view);
                break;
            default:
                MiniGameActivity.createGameCard$lambda$17$lambda$15((InterfaceC2208a) this.f4273d, view);
                break;
        }
    }
}
