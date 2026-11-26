package com.sekolah.cbt;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.q */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0657q implements DialogInterface.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4262c;

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f4263d;

    public /* synthetic */ DialogInterfaceOnClickListenerC0657q(AppCompatActivity appCompatActivity, int i7) {
        this.f4262c = i7;
        this.f4263d = appCompatActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f4262c) {
            case 0:
                LoginActivity.showForceUpdateDialog$lambda$5((LoginActivity) this.f4263d, dialogInterface, i7);
                break;
            default:
                MiniGameActivity.showExitPasswordDialog$lambda$72((MiniGameActivity) this.f4263d, dialogInterface, i7);
                break;
        }
    }
}
