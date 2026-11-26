package com.sekolah.cbt;

import android.view.View;
import p040f.DialogC0773h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.g */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0643g implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4208c;

    /* renamed from: d */
    public final /* synthetic */ ExamActivity f4209d;

    /* renamed from: e */
    public final /* synthetic */ DialogC0773h f4210e;

    public /* synthetic */ ViewOnClickListenerC0643g(ExamActivity examActivity, DialogC0773h dialogC0773h, int i7) {
        this.f4208c = i7;
        this.f4209d = examActivity;
        this.f4210e = dialogC0773h;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4208c) {
            case 0:
                ExamActivity.showExitPasswordDialog$lambda$44(this.f4209d, this.f4210e, view);
                break;
            default:
                ExamActivity.showEnterPasswordDialog$lambda$41(this.f4209d, this.f4210e, view);
                break;
        }
    }
}
