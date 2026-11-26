package com.sekolah.cbt;

import android.content.pm.PackageManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0637d implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4195c;

    /* renamed from: d */
    public final /* synthetic */ ExamActivity f4196d;

    public /* synthetic */ RunnableC0637d(ExamActivity examActivity, int i7) {
        this.f4195c = i7;
        this.f4196d = examActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        switch (this.f4195c) {
            case 0:
                ExamActivity.playSuccessSoundAndOpenGame$lambda$24(this.f4196d);
                break;
            case 1:
                ExamActivity.handleExamTimeExpired$lambda$12(this.f4196d);
                break;
            default:
                ExamActivity.onWindowFocusChanged$lambda$34(this.f4196d);
                break;
        }
    }
}
