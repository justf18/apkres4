package com.sekolah.cbt;

import android.widget.Button;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.m */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0653m implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4242c;

    /* renamed from: d */
    public final /* synthetic */ Button f4243d;

    /* renamed from: e */
    public final /* synthetic */ LoginActivity f4244e;

    public /* synthetic */ RunnableC0653m(Button button, LoginActivity loginActivity, int i7) {
        this.f4242c = i7;
        this.f4243d = button;
        this.f4244e = loginActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4242c) {
            case 0:
                LoginActivity.checkAppVersionAndAuthenticate$lambda$4$lambda$3(this.f4243d, this.f4244e);
                break;
            default:
                LoginActivity.authenticateStudentFromSupabase$lambda$10(this.f4243d, this.f4244e);
                break;
        }
    }
}
