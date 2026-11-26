package com.sekolah.cbt;

import java.util.Arrays;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SecurityCheckActivity$isApkSignatureValid$currentHash$1 extends AbstractC2327i implements InterfaceC2210c {
    public static final SecurityCheckActivity$isApkSignatureValid$currentHash$1 INSTANCE = new SecurityCheckActivity$isApkSignatureValid$currentHash$1();

    public SecurityCheckActivity$isApkSignatureValid$currentHash$1() {
        super(1);
    }

    public final CharSequence invoke(byte b6) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b6)}, 1));
    }

    @Override // p186y5.InterfaceC2210c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
