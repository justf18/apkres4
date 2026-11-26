package com.sekolah.cbt;

import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0635c implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ int f4191a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f4192b;

    public /* synthetic */ C0635c(AppCompatActivity appCompatActivity, int i7) {
        this.f4191a = i7;
        this.f4192b = appCompatActivity;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.f4191a) {
            case 0:
                ExamActivity.playSuccessSoundAndOpenGame$lambda$23$lambda$22((ExamActivity) this.f4192b, mediaPlayer);
                break;
            default:
                SubjectSelectionActivity.playBlockedSound$lambda$11$lambda$10((SubjectSelectionActivity) this.f4192b, mediaPlayer);
                break;
        }
    }
}
