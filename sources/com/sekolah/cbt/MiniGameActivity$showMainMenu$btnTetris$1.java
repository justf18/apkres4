package com.sekolah.cbt;

import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MiniGameActivity$showMainMenu$btnTetris$1 extends AbstractC2327i implements InterfaceC2208a {
    final /* synthetic */ MiniGameActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameActivity$showMainMenu$btnTetris$1(MiniGameActivity miniGameActivity) {
        super(0);
        this.this$0 = miniGameActivity;
    }

    @Override // p186y5.InterfaceC2208a
    public /* bridge */ /* synthetic */ Object invoke() {
        m5123invoke();
        return C1386i.f6605a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m5123invoke() {
        this.this$0.launchTetrisGameEngine();
    }
}
