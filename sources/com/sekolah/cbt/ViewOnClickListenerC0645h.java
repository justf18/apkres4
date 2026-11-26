package com.sekolah.cbt;

import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import p040f.DialogC0773h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.h */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0645h implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4213c;

    /* renamed from: d */
    public final /* synthetic */ EditText f4214d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f4215e;

    /* renamed from: f */
    public final /* synthetic */ DialogC0773h f4216f;

    public /* synthetic */ ViewOnClickListenerC0645h(EditText editText, AppCompatActivity appCompatActivity, DialogC0773h dialogC0773h, int i7) {
        this.f4213c = i7;
        this.f4214d = editText;
        this.f4215e = appCompatActivity;
        this.f4216f = dialogC0773h;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4213c) {
            case 0:
                ExamActivity.showExitPasswordDialog$lambda$45(this.f4214d, (ExamActivity) this.f4215e, this.f4216f, view);
                break;
            case 1:
                ExamActivity.showFreezeDialogInternal$lambda$33(this.f4214d, (ExamActivity) this.f4215e, this.f4216f, view);
                break;
            default:
                MiniGameActivity.showFreezeDialogInternal$lambda$5(this.f4214d, (MiniGameActivity) this.f4215e, this.f4216f, view);
                break;
        }
    }
}
