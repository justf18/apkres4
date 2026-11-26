package androidx.emoji2.text;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import p015b5.C0525f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.c */
/* loaded from: classes.dex */
public final class C0220c extends C0525f {
    @Override // p015b5.C0525f
    /* renamed from: k */
    public final Signature[] mo807k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
