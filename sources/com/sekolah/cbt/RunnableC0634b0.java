package com.sekolah.cbt;

import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0634b0 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4188c;

    /* renamed from: d */
    public final /* synthetic */ TextView f4189d;

    /* renamed from: e */
    public final /* synthetic */ int f4190e;

    public /* synthetic */ RunnableC0634b0(TextView textView, int i7, int i8) {
        this.f4188c = i8;
        this.f4189d = textView;
        this.f4190e = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4188c) {
            case 0:
                MiniGameActivity$launchSnakeGameEngine$snakeEngine$1$1.invoke$lambda$0(this.f4189d, this.f4190e);
                break;
            case 1:
                MiniGameActivity$launchSudokuGameEngine$sudokuEngine$1$1.invoke$lambda$0(this.f4189d, this.f4190e);
                break;
            default:
                MiniGameActivity$launchTetrisGameEngine$tetrisEngine$1$1.invoke$lambda$0(this.f4189d, this.f4190e);
                break;
        }
    }
}
