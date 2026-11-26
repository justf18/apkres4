package com.sekolah.cbt;

import android.view.View;
import android.widget.Button;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.v */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0665v implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4285c;

    /* renamed from: d */
    public final /* synthetic */ Button f4286d;

    /* renamed from: e */
    public final /* synthetic */ View f4287e;

    public /* synthetic */ ViewOnClickListenerC0665v(Button button, View view, int i7) {
        this.f4285c = i7;
        this.f4286d = button;
        this.f4287e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4285c) {
            case 0:
                MiniGameActivity.launchSudokuGameEngine$lambda$63(this.f4286d, (SudokuGameEngine) this.f4287e, view);
                break;
            case 1:
                MiniGameActivity.launchPongGameEngine$lambda$26(this.f4286d, (PongGameEngine) this.f4287e, view);
                break;
            case 2:
                MiniGameActivity.launchSnakeGameEngine$lambda$54(this.f4286d, (CyberSnakeEngine) this.f4287e, view);
                break;
            default:
                MiniGameActivity.launchTetrisGameEngine$lambda$36(this.f4286d, (TetrisGameEngine) this.f4287e, view);
                break;
        }
    }
}
