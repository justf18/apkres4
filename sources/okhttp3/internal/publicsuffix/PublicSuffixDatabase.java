package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import p048g.AbstractC0836a;
import p055g6.C0877b;
import p055g6.C0880e;
import p055g6.InterfaceC0878c;
import p055g6.InterfaceC0882g;
import p063h6.AbstractC0970d;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.C1454t;
import p140r6.AbstractC1804b;
import p140r6.AbstractC1830u;
import p140r6.C1812f;
import p140r6.C1817h0;
import p140r6.C1828s;
import p140r6.C1834y;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    public static final Companion Companion = new Companion(null);
    private static final byte[] WILDCARD_LABEL = {42};
    private static final List<String> PREVAILING_RULE = AbstractC1445k.m3484C("*");
    private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(byte[] bArr, byte[][] bArr2, int i7) {
            int i8;
            int iAnd;
            boolean z6;
            int iAnd2;
            int length = bArr.length;
            int i9 = 0;
            while (i9 < length) {
                int i10 = (i9 + length) / 2;
                while (i10 > -1 && bArr[i10] != 10) {
                    i10--;
                }
                int i11 = i10 + 1;
                int i12 = 1;
                while (true) {
                    i8 = i11 + i12;
                    if (bArr[i8] == 10) {
                        break;
                    }
                    i12++;
                }
                int i13 = i8 - i11;
                int i14 = i7;
                boolean z7 = false;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    if (z7) {
                        iAnd = 46;
                        z6 = false;
                    } else {
                        boolean z8 = z7;
                        iAnd = Util.and(bArr2[i14][i15], 255);
                        z6 = z8;
                    }
                    iAnd2 = iAnd - Util.and(bArr[i11 + i16], 255);
                    if (iAnd2 != 0) {
                        break;
                    }
                    i16++;
                    i15++;
                    if (i16 == i13) {
                        break;
                    }
                    if (bArr2[i14].length != i15) {
                        z7 = z6;
                    } else {
                        if (i14 == bArr2.length - 1) {
                            break;
                        }
                        i14++;
                        z7 = true;
                        i15 = -1;
                    }
                }
                if (iAnd2 >= 0) {
                    if (iAnd2 <= 0) {
                        int i17 = i13 - i16;
                        int length2 = bArr2[i14].length - i15;
                        int length3 = bArr2.length;
                        for (int i18 = i14 + 1; i18 < length3; i18++) {
                            length2 += bArr2[i18].length;
                        }
                        if (length2 >= i17) {
                            if (length2 <= i17) {
                                Charset charset = StandardCharsets.UTF_8;
                                AbstractC2326h.m5098d("UTF_8", charset);
                                return new String(bArr, i11, i13, charset);
                            }
                        }
                    }
                    i9 = i8 + 1;
                }
                length = i10;
            }
            return null;
        }

        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        private Companion() {
        }
    }

    private final List<String> findMatchingRule(List<String> list) throws InterruptedException {
        String str;
        String strBinarySearch;
        String strBinarySearch2;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            readTheListUninterruptibly();
        }
        if (this.publicSuffixListBytes == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i7 = 0; i7 < size; i7++) {
            String str2 = list.get(i7);
            Charset charset = StandardCharsets.UTF_8;
            AbstractC2326h.m5098d("UTF_8", charset);
            byte[] bytes = str2.getBytes(charset);
            AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
            bArr[i7] = bytes;
        }
        int i8 = 0;
        while (true) {
            str = null;
            if (i8 >= size) {
                strBinarySearch = null;
                break;
            }
            Companion companion = Companion;
            byte[] bArr2 = this.publicSuffixListBytes;
            if (bArr2 == null) {
                AbstractC2326h.m5102h("publicSuffixListBytes");
                throw null;
            }
            strBinarySearch = companion.binarySearch(bArr2, bArr, i8);
            if (strBinarySearch != null) {
                break;
            }
            i8++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i9 = 0; i9 < length; i9++) {
                bArr3[i9] = WILDCARD_LABEL;
                Companion companion2 = Companion;
                byte[] bArr4 = this.publicSuffixListBytes;
                if (bArr4 == null) {
                    AbstractC2326h.m5102h("publicSuffixListBytes");
                    throw null;
                }
                strBinarySearch2 = companion2.binarySearch(bArr4, bArr3, i9);
                if (strBinarySearch2 != null) {
                    break;
                }
            }
            strBinarySearch2 = null;
        } else {
            strBinarySearch2 = null;
        }
        if (strBinarySearch2 != null) {
            int i10 = size - 1;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    break;
                }
                Companion companion3 = Companion;
                byte[] bArr5 = this.publicSuffixExceptionListBytes;
                if (bArr5 == null) {
                    AbstractC2326h.m5102h("publicSuffixExceptionListBytes");
                    throw null;
                }
                String strBinarySearch3 = companion3.binarySearch(bArr5, bArr, i11);
                if (strBinarySearch3 != null) {
                    str = strBinarySearch3;
                    break;
                }
                i11++;
            }
        }
        if (str != null) {
            return AbstractC0970d.m2710I0("!".concat(str), new char[]{'.'});
        }
        if (strBinarySearch == null && strBinarySearch2 == null) {
            return PREVAILING_RULE;
        }
        List<String> listM2710I0 = C1454t.f6719c;
        List<String> listM2710I02 = strBinarySearch != null ? AbstractC0970d.m2710I0(strBinarySearch, new char[]{'.'}) : listM2710I0;
        if (strBinarySearch2 != null) {
            listM2710I0 = AbstractC0970d.m2710I0(strBinarySearch2, new char[]{'.'});
        }
        return listM2710I02.size() > listM2710I0.size() ? listM2710I02 : listM2710I0;
    }

    private final void readTheList() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
            if (resourceAsStream != null) {
                Logger logger = AbstractC1830u.f7741a;
                C1834y c1834yM4111c = AbstractC1804b.m4111c(new C1828s(new C1812f(resourceAsStream, new C1817h0())));
                try {
                    long j7 = c1834yM4111c.readInt();
                    c1834yM4111c.mo4178z(j7);
                    byte[] bArrM4169q = c1834yM4111c.f7754d.m4169q(j7);
                    long j8 = c1834yM4111c.readInt();
                    c1834yM4111c.mo4178z(j8);
                    byte[] bArrM4169q2 = c1834yM4111c.f7754d.m4169q(j8);
                    c1834yM4111c.close();
                    synchronized (this) {
                        this.publicSuffixListBytes = bArrM4169q;
                        this.publicSuffixExceptionListBytes = bArrM4169q2;
                    }
                } finally {
                }
            }
        } finally {
            this.readCompleteLatch.countDown();
        }
    }

    private final void readTheListUninterruptibly() {
        boolean z6 = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z6 = true;
                } catch (IOException e7) {
                    Platform.Companion.get().log("Failed to read public suffix list", 5, e7);
                    if (!z6) {
                        return;
                    }
                }
            } finally {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private final List<String> splitDomain(String str) {
        List<String> listM2710I0 = AbstractC0970d.m2710I0(str, new char[]{'.'});
        if (listM2710I0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (!AbstractC2326h.m5095a(listM2710I0.get(AbstractC1447m.m3543U(listM2710I0)), HttpUrl.FRAGMENT_ENCODE_SET)) {
            return listM2710I0;
        }
        int size = listM2710I0.size() - 1;
        return AbstractC1446l.m3538l0(size >= 0 ? size : 0, listM2710I0);
    }

    public final String getEffectiveTldPlusOne(String str) throws InterruptedException {
        int size;
        int size2;
        AbstractC2326h.m5099e("domain", str);
        String unicode = IDN.toUnicode(str);
        AbstractC2326h.m5098d("unicodeDomain", unicode);
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        int i7 = 0;
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        int i8 = size - size2;
        List<String> listSplitDomain2 = splitDomain(str);
        AbstractC2326h.m5099e("<this>", listSplitDomain2);
        InterfaceC0882g c0880e = new C0880e(2, listSplitDomain2);
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Requested element count ", i8, " is less than zero.").toString());
        }
        if (i8 != 0) {
            c0880e = c0880e instanceof InterfaceC0878c ? ((InterfaceC0878c) c0880e).mo2558a(i8) : new C0877b(c0880e, i8);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        for (Object obj : c0880e) {
            i7++;
            if (i7 > 1) {
                sb.append((CharSequence) ".");
            }
            AbstractC0836a.m2490g(sb, obj, null);
        }
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    public final void setListBytes(byte[] bArr, byte[] bArr2) {
        AbstractC2326h.m5099e("publicSuffixListBytes", bArr);
        AbstractC2326h.m5099e("publicSuffixExceptionListBytes", bArr2);
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
