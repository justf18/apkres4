package com.sekolah.cbt;

import android.content.pm.PackageManager;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.e0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0640e0 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4202c;

    /* renamed from: d */
    public final /* synthetic */ SecurityCheckActivity f4203d;

    public /* synthetic */ RunnableC0640e0(SecurityCheckActivity securityCheckActivity, int i7) {
        this.f4202c = i7;
        this.f4203d = securityCheckActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        switch (this.f4202c) {
            case 0:
                SecurityCheckActivity.onCreate$lambda$12$lambda$11(this.f4203d);
                break;
            default:
                SecurityCheckActivity.onCreate$lambda$8$lambda$7(this.f4203d);
                break;
        }
    }
}
