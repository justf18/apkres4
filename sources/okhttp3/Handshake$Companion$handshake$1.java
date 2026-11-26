package okhttp3;

import java.security.cert.Certificate;
import java.util.List;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Handshake$Companion$handshake$1 extends AbstractC2327i implements InterfaceC2208a {
    final /* synthetic */ List<Certificate> $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$Companion$handshake$1(List<? extends Certificate> list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // p186y5.InterfaceC2208a
    public final List<Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
