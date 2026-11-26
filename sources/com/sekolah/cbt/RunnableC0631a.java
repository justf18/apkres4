package com.sekolah.cbt;

import android.content.ContextWrapper;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0631a implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4182c;

    /* renamed from: d */
    public final /* synthetic */ ContextWrapper f4183d;

    public /* synthetic */ RunnableC0631a(ContextWrapper contextWrapper, int i7) {
        this.f4182c = i7;
        this.f4183d = contextWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4182c) {
            case 0:
                AlarmService.requestAudioFocus$lambda$2$lambda$1((AlarmService) this.f4183d);
                break;
            default:
                SubjectSelectionActivity.fetchExamsFromSupabase$lambda$6$lambda$5((SubjectSelectionActivity) this.f4183d);
                break;
        }
    }
}
