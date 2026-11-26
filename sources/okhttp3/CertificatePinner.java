package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p091l3.C1372i;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1448n;
import p101m5.C1454t;
import p140r6.C1823n;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class CertificatePinner {
    public static final Companion Companion = new Companion(null);
    public static final CertificatePinner DEFAULT = new Builder().build();
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set<Pin> pins;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        private final List<Pin> pins = new ArrayList();

        public final Builder add(String str, String... strArr) {
            AbstractC2326h.m5099e("pattern", str);
            AbstractC2326h.m5099e("pins", strArr);
            for (String str2 : strArr) {
                this.pins.add(new Pin(str, str2));
            }
            return this;
        }

        public final CertificatePinner build() {
            return new CertificatePinner(AbstractC1446l.m3542p0(this.pins), null, 2, 0 == true ? 1 : 0);
        }

        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final String pin(Certificate certificate) {
            AbstractC2326h.m5099e("certificate", certificate);
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + sha256Hash((X509Certificate) certificate).mo4118a();
        }

        public final C1823n sha1Hash(X509Certificate x509Certificate) {
            AbstractC2326h.m5099e("<this>", x509Certificate);
            C1823n c1823n = C1823n.f7724f;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            AbstractC2326h.m5098d("publicKey.encoded", encoded);
            return C1372i.m3381g(encoded).mo4119b("SHA-1");
        }

        public final C1823n sha256Hash(X509Certificate x509Certificate) {
            AbstractC2326h.m5099e("<this>", x509Certificate);
            C1823n c1823n = C1823n.f7724f;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            AbstractC2326h.m5098d("publicKey.encoded", encoded);
            return C1372i.m3381g(encoded).mo4119b("SHA-256");
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Pin {
        private final C1823n hash;
        private final String hashAlgorithm;
        private final String pattern;

        public Pin(String str, String str2) {
            AbstractC2326h.m5099e("pattern", str);
            AbstractC2326h.m5099e("pin", str2);
            if ((!AbstractC0978l.m2731t0(str, "*.", false) || AbstractC0970d.m2721z0(str, "*", 1, false, 4) != -1) && ((!AbstractC0978l.m2731t0(str, "**.", false) || AbstractC0970d.m2721z0(str, "*", 2, false, 4) != -1) && AbstractC0970d.m2721z0(str, "*", 0, false, 6) != -1)) {
                throw new IllegalArgumentException("Unexpected pattern: ".concat(str).toString());
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost == null) {
                throw new IllegalArgumentException("Invalid pattern: ".concat(str));
            }
            this.pattern = canonicalHost;
            if (AbstractC0978l.m2731t0(str2, "sha1/", false)) {
                this.hashAlgorithm = "sha1";
                C1823n c1823n = C1823n.f7724f;
                String strSubstring = str2.substring(5);
                AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring);
                C1823n c1823nM3377c = C1372i.m3377c(strSubstring);
                if (c1823nM3377c == null) {
                    throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
                }
                this.hash = c1823nM3377c;
                return;
            }
            if (!AbstractC0978l.m2731t0(str2, "sha256/", false)) {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
            }
            this.hashAlgorithm = "sha256";
            C1823n c1823n2 = C1823n.f7724f;
            String strSubstring2 = str2.substring(7);
            AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring2);
            C1823n c1823nM3377c2 = C1372i.m3377c(strSubstring2);
            if (c1823nM3377c2 == null) {
                throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
            }
            this.hash = c1823nM3377c2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return AbstractC2326h.m5095a(this.pattern, pin.pattern) && AbstractC2326h.m5095a(this.hashAlgorithm, pin.hashAlgorithm) && AbstractC2326h.m5095a(this.hash, pin.hash);
        }

        public final C1823n getHash() {
            return this.hash;
        }

        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return this.hash.hashCode() + ((this.hashAlgorithm.hashCode() + (this.pattern.hashCode() * 31)) * 31);
        }

        public final boolean matchesCertificate(X509Certificate x509Certificate) {
            AbstractC2326h.m5099e("certificate", x509Certificate);
            String str = this.hashAlgorithm;
            if (AbstractC2326h.m5095a(str, "sha256")) {
                return AbstractC2326h.m5095a(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
            }
            if (AbstractC2326h.m5095a(str, "sha1")) {
                return AbstractC2326h.m5095a(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x006b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x006c A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean matchesHostname(java.lang.String r11) {
            /*
                r10 = this;
                java.lang.String r0 = "hostname"
                p193z5.AbstractC2326h.m5099e(r0, r11)
                java.lang.String r0 = r10.pattern
                java.lang.String r1 = "**."
                r2 = 0
                boolean r0 = p063h6.AbstractC0978l.m2731t0(r0, r1, r2)
                r1 = 46
                r3 = 1
                if (r0 == 0) goto L3a
                java.lang.String r0 = r10.pattern
                int r0 = r0.length()
                int r6 = r0 + (-3)
                int r0 = r11.length()
                int r0 = r0 - r6
                int r4 = r11.length()
                int r4 = r4 - r6
                java.lang.String r8 = r10.pattern
                r5 = 3
                r9 = 0
                r7 = r11
                boolean r11 = p063h6.AbstractC0978l.m2728q0(r4, r5, r6, r7, r8, r9)
                if (r11 == 0) goto L6c
                if (r0 == 0) goto L6b
                int r0 = r0 - r3
                char r11 = r7.charAt(r0)
                if (r11 != r1) goto L6c
                goto L6b
            L3a:
                r7 = r11
                java.lang.String r11 = r10.pattern
                java.lang.String r0 = "*."
                boolean r11 = p063h6.AbstractC0978l.m2731t0(r11, r0, r2)
                if (r11 == 0) goto L6d
                java.lang.String r11 = r10.pattern
                int r11 = r11.length()
                int r6 = r11 + (-1)
                int r11 = r7.length()
                int r11 = r11 - r6
                int r0 = r7.length()
                int r4 = r0 - r6
                java.lang.String r8 = r10.pattern
                r5 = 1
                r9 = 0
                boolean r0 = p063h6.AbstractC0978l.m2728q0(r4, r5, r6, r7, r8, r9)
                if (r0 == 0) goto L6c
                int r11 = r11 - r3
                r0 = 4
                int r11 = p063h6.AbstractC0970d.m2703B0(r7, r1, r11, r0)
                r0 = -1
                if (r11 != r0) goto L6c
            L6b:
                return r3
            L6c:
                return r2
            L6d:
                java.lang.String r11 = r10.pattern
                boolean r11 = r7.equals(r11)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CertificatePinner.Pin.matchesHostname(java.lang.String):boolean");
        }

        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.mo4118a();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: okhttp3.CertificatePinner$check$1 */
    public static final class C15521 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ String $hostname;
        final /* synthetic */ List<Certificate> $peerCertificates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C15521(List<? extends Certificate> list, String str) {
            super(0);
            this.$peerCertificates = list;
            this.$hostname = str;
        }

        @Override // p186y5.InterfaceC2208a
        public final List<X509Certificate> invoke() {
            List<Certificate> listClean;
            CertificateChainCleaner certificateChainCleaner$okhttp = CertificatePinner.this.getCertificateChainCleaner$okhttp();
            if (certificateChainCleaner$okhttp == null || (listClean = certificateChainCleaner$okhttp.clean(this.$peerCertificates, this.$hostname)) == null) {
                listClean = this.$peerCertificates;
            }
            ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(listClean));
            for (Certificate certificate : listClean) {
                AbstractC2326h.m5097c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public CertificatePinner(Set<Pin> set, CertificateChainCleaner certificateChainCleaner) {
        AbstractC2326h.m5099e("pins", set);
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public static final String pin(Certificate certificate) {
        return Companion.pin(certificate);
    }

    public static final C1823n sha1Hash(X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    public static final C1823n sha256Hash(X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(String str, List<? extends Certificate> list) {
        AbstractC2326h.m5099e("hostname", str);
        AbstractC2326h.m5099e("peerCertificates", list);
        check$okhttp(str, new C15521(list, str));
    }

    public final void check$okhttp(String str, InterfaceC2208a interfaceC2208a) throws SSLPeerUnverifiedException {
        AbstractC2326h.m5099e("hostname", str);
        AbstractC2326h.m5099e("cleanedPeerCertificatesFn", interfaceC2208a);
        List<Pin> listFindMatchingPins = findMatchingPins(str);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) interfaceC2208a.invoke();
        for (X509Certificate x509Certificate : list) {
            C1823n c1823nSha256Hash = null;
            C1823n c1823nSha1Hash = null;
            for (Pin pin : listFindMatchingPins) {
                String hashAlgorithm = pin.getHashAlgorithm();
                if (AbstractC2326h.m5095a(hashAlgorithm, "sha256")) {
                    if (c1823nSha256Hash == null) {
                        c1823nSha256Hash = Companion.sha256Hash(x509Certificate);
                    }
                    if (AbstractC2326h.m5095a(pin.getHash(), c1823nSha256Hash)) {
                        return;
                    }
                } else {
                    if (!AbstractC2326h.m5095a(hashAlgorithm, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + pin.getHashAlgorithm());
                    }
                    if (c1823nSha1Hash == null) {
                        c1823nSha1Hash = Companion.sha1Hash(x509Certificate);
                    }
                    if (AbstractC2326h.m5095a(pin.getHash(), c1823nSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(Companion.pin(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (Pin pin2 : listFindMatchingPins) {
            sb.append("\n    ");
            sb.append(pin2);
        }
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
        throw new SSLPeerUnverifiedException(string);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return AbstractC2326h.m5095a(certificatePinner.pins, this.pins) && AbstractC2326h.m5095a(certificatePinner.certificateChainCleaner, this.certificateChainCleaner);
    }

    public final List<Pin> findMatchingPins(String str) {
        AbstractC2326h.m5099e("hostname", str);
        List arrayList = C1454t.f6719c;
        for (Object obj : this.pins) {
            if (((Pin) obj).matchesHostname(str)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                AbstractC2334p.m5108b(arrayList).add(obj);
            }
        }
        return arrayList;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int iHashCode = (this.pins.hashCode() + 1517) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(CertificateChainCleaner certificateChainCleaner) {
        AbstractC2326h.m5099e("certificateChainCleaner", certificateChainCleaner);
        return AbstractC2326h.m5095a(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public final void check(String str, Certificate... certificateArr) {
        AbstractC2326h.m5099e("hostname", str);
        AbstractC2326h.m5099e("peerCertificates", certificateArr);
        check(str, AbstractC1444j.m3481g0(certificateArr));
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i7, AbstractC2323e abstractC2323e) {
        this(set, (i7 & 2) != 0 ? null : certificateChainCleaner);
    }
}
