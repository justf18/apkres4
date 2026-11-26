package com.sekolah.cbt;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.e */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0639e implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4199c;

    /* renamed from: d */
    public final /* synthetic */ int f4200d;

    /* renamed from: e */
    public final /* synthetic */ KeyEvent.Callback f4201e;

    public /* synthetic */ ViewOnClickListenerC0639e(KeyEvent.Callback callback, int i7, int i8) {
        this.f4199c = i8;
        this.f4201e = callback;
        this.f4200d = i7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4199c) {
            case 0:
                ExamActivity.addZoomButtons$makeBtn$lambda$36$lambda$35((ExamActivity) this.f4201e, this.f4200d, view);
                break;
            default:
                MiniGameActivity.launchSudokuGameEngine$lambda$67$lambda$66((SudokuGameEngine) this.f4201e, this.f4200d, view);
                break;
        }
    }
}
