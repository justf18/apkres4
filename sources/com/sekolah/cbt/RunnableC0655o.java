package com.sekolah.cbt;

import android.widget.Button;
import p091l3.C1364a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.o */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0655o implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4252c = 0;

    /* renamed from: d */
    public final /* synthetic */ int f4253d;

    /* renamed from: e */
    public final /* synthetic */ Object f4254e;

    /* renamed from: f */
    public final /* synthetic */ Object f4255f;

    public /* synthetic */ RunnableC0655o(Button button, LoginActivity loginActivity, int i7) {
        this.f4254e = button;
        this.f4255f = loginActivity;
        this.f4253d = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4252c) {
            case 0:
                LoginActivity.authenticateStudentFromSupabase$lambda$9((Button) this.f4254e, (LoginActivity) this.f4255f, this.f4253d);
                break;
            default:
                C1364a c1364a = (C1364a) this.f4254e;
                c1364a.f6555b.mo85m(this.f4253d, this.f4255f);
                break;
        }
    }

    public /* synthetic */ RunnableC0655o(C1364a c1364a, int i7, Object obj) {
        this.f4254e = c1364a;
        this.f4253d = i7;
        this.f4255f = obj;
    }
}
