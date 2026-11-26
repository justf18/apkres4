package com.sekolah.cbt;

import android.content.pm.PackageManager;
import com.sekolah.cbt.MiniGameActivity;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.w */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0666w implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4288c;

    /* renamed from: d */
    public final /* synthetic */ MiniGameActivity f4289d;

    public /* synthetic */ RunnableC0666w(MiniGameActivity miniGameActivity, int i7) {
        this.f4288c = i7;
        this.f4289d = miniGameActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        switch (this.f4288c) {
            case 0:
                MiniGameActivity.onCreate$lambda$2(this.f4289d);
                break;
            case 1:
                MiniGameActivity.showFreezeDialogInternal$lambda$5$lambda$4(this.f4289d);
                break;
            default:
                MiniGameActivity.RunnableC06281.run$lambda$1(this.f4289d);
                break;
        }
    }
}
