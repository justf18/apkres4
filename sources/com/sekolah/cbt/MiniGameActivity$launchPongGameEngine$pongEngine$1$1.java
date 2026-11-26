package com.sekolah.cbt;

import android.widget.TextView;
import p093l5.C1386i;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MiniGameActivity$launchPongGameEngine$pongEngine$1$1 extends AbstractC2327i implements InterfaceC2212e {
    final /* synthetic */ TextView $tvScore;
    final /* synthetic */ MiniGameActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameActivity$launchPongGameEngine$pongEngine$1$1(MiniGameActivity miniGameActivity, TextView textView) {
        super(2);
        this.this$0 = miniGameActivity;
        this.$tvScore = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(TextView textView, int i7, int i8) {
        AbstractC2326h.m5099e("$tvScore", textView);
        textView.setText("LVL " + i7 + " | SKOR: " + i8);
    }

    @Override // p186y5.InterfaceC2212e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        return C1386i.f6605a;
    }

    public final void invoke(final int i7, final int i8) {
        MiniGameActivity miniGameActivity = this.this$0;
        final TextView textView = this.$tvScore;
        miniGameActivity.runOnUiThread(new Runnable() { // from class: com.sekolah.cbt.a0
            @Override // java.lang.Runnable
            public final void run() {
                MiniGameActivity$launchPongGameEngine$pongEngine$1$1.invoke$lambda$0(textView, i7, i8);
            }
        });
    }
}
