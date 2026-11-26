package com.sekolah.cbt;

import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.u */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0661u implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4274c;

    /* renamed from: d */
    public final /* synthetic */ MiniGameActivity f4275d;

    public /* synthetic */ ViewOnClickListenerC0661u(MiniGameActivity miniGameActivity, int i7) {
        this.f4274c = i7;
        this.f4275d = miniGameActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4274c) {
            case 0:
                MiniGameActivity.launchSudokuGameEngine$lambda$58$lambda$57(this.f4275d, view);
                break;
            case 1:
                MiniGameActivity.launchPongGameEngine$lambda$21$lambda$20(this.f4275d, view);
                break;
            case 2:
                MiniGameActivity.showMainMenu$lambda$13$lambda$12(this.f4275d, view);
                break;
            case 3:
                MiniGameActivity.launchTetrisGameEngine$lambda$31$lambda$30(this.f4275d, view);
                break;
            default:
                MiniGameActivity.launchSnakeGameEngine$lambda$49$lambda$48(this.f4275d, view);
                break;
        }
    }
}
