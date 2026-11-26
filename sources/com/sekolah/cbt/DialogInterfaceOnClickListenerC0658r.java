package com.sekolah.cbt;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.EditText;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.r */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0658r implements DialogInterface.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4264c;

    /* renamed from: d */
    public final /* synthetic */ KeyEvent.Callback f4265d;

    /* renamed from: e */
    public final /* synthetic */ Object f4266e;

    public /* synthetic */ DialogInterfaceOnClickListenerC0658r(KeyEvent.Callback callback, Object obj, int i7) {
        this.f4264c = i7;
        this.f4265d = callback;
        this.f4266e = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f4264c) {
            case 0:
                LoginActivity.showForceUpdateDialog$lambda$6((LoginActivity) this.f4265d, (String) this.f4266e, dialogInterface, i7);
                break;
            default:
                MiniGameActivity.showExitPasswordDialog$lambda$71((EditText) this.f4265d, (MiniGameActivity) this.f4266e, dialogInterface, i7);
                break;
        }
    }
}
