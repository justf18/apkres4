package com.sekolah.cbt;

import android.widget.Button;
import com.sekolah.cbt.MiniGameActivity;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.z */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0669z implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4293c;

    /* renamed from: d */
    public final /* synthetic */ Button f4294d;

    public /* synthetic */ RunnableC0669z(Button button, int i7) {
        this.f4293c = i7;
        this.f4294d = button;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4293c) {
            case 0:
                MiniGameActivity.C06221.invoke$lambda$0(this.f4294d);
                break;
            case 1:
                MiniGameActivity.C06231.invoke$lambda$0(this.f4294d);
                break;
            case 2:
                MiniGameActivity.C06251.invoke$lambda$0(this.f4294d);
                break;
            default:
                MiniGameActivity.C06261.invoke$lambda$0(this.f4294d);
                break;
        }
    }
}
