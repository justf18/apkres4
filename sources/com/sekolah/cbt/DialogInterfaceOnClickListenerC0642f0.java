package com.sekolah.cbt;

import android.content.DialogInterface;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.f0 */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0642f0 implements DialogInterface.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f4206c;

    /* renamed from: d */
    public final /* synthetic */ SecurityCheckActivity f4207d;

    public /* synthetic */ DialogInterfaceOnClickListenerC0642f0(SecurityCheckActivity securityCheckActivity, int i7) {
        this.f4206c = i7;
        this.f4207d = securityCheckActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f4206c) {
            case 0:
                SecurityCheckActivity.promptUsageAccessPermission$lambda$17(this.f4207d, dialogInterface, i7);
                break;
            default:
                SecurityCheckActivity.requestNotificationPermission$lambda$14(this.f4207d, dialogInterface, i7);
                break;
        }
    }
}
