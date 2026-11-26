package com.sekolah.cbt;

import android.widget.TextView;
import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MiniGameActivity$launchSudokuGameEngine$sudokuEngine$1$1 extends AbstractC2327i implements InterfaceC2210c {
    final /* synthetic */ TextView $tvScore;
    final /* synthetic */ MiniGameActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameActivity$launchSudokuGameEngine$sudokuEngine$1$1(MiniGameActivity miniGameActivity, TextView textView) {
        super(1);
        this.this$0 = miniGameActivity;
        this.$tvScore = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(TextView textView, int i7) {
        AbstractC2326h.m5099e("$tvScore", textView);
        textView.setText("PUZZLE SELESAI! (+" + i7 + ")");
    }

    @Override // p186y5.InterfaceC2210c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return C1386i.f6605a;
    }

    public final void invoke(int i7) {
        this.this$0.runOnUiThread(new RunnableC0634b0(this.$tvScore, i7, 1));
    }
}
