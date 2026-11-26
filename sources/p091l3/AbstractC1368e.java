package p091l3;

import android.content.pm.PackageInfo;
import androidx.activity.AbstractC0068h;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p015b5.C0525f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l3.e */
/* loaded from: classes.dex */
public abstract class AbstractC1368e {

    /* renamed from: a */
    public static final C0525f f6571a = new C0525f(28);

    /* renamed from: b */
    public static final byte[] f6572b = {112, 114, 111, 0};

    /* renamed from: c */
    public static final byte[] f6573c = {112, 114, 109, 0};

    /* renamed from: d */
    public static final byte[] f6574d = {48, 49, 53, 0};

    /* renamed from: e */
    public static final byte[] f6575e = {48, 49, 48, 0};

    /* renamed from: f */
    public static final byte[] f6576f = {48, 48, 57, 0};

    /* renamed from: g */
    public static final byte[] f6577g = {48, 48, 53, 0};

    /* renamed from: h */
    public static final byte[] f6578h = {48, 48, 49, 0};

    /* renamed from: i */
    public static final byte[] f6579i = {48, 48, 49, 0};

    /* renamed from: j */
    public static final byte[] f6580j = {48, 48, 50, 0};

    /* renamed from: a */
    public static byte[] m3354a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* renamed from: b */
    public static byte[] m3355b(C1365b[] c1365bArr, byte[] bArr) throws IOException {
        int length = 0;
        for (C1365b c1365b : c1365bArr) {
            length += ((((c1365b.f6568g * 2) + 7) & (-8)) / 8) + (c1365b.f6566e * 2) + m3357d(c1365b.f6562a, c1365b.f6563b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + c1365b.f6567f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f6576f)) {
            for (C1365b c1365b2 : c1365bArr) {
                m3369p(byteArrayOutputStream, c1365b2, m3357d(c1365b2.f6562a, c1365b2.f6563b, bArr));
                m3371r(byteArrayOutputStream, c1365b2);
                int[] iArr = c1365b2.f6569h;
                int length2 = iArr.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length2) {
                    int i9 = iArr[i7];
                    m3374u(byteArrayOutputStream, i9 - i8);
                    i7++;
                    i8 = i9;
                }
                m3370q(byteArrayOutputStream, c1365b2);
            }
        } else {
            for (C1365b c1365b3 : c1365bArr) {
                m3369p(byteArrayOutputStream, c1365b3, m3357d(c1365b3.f6562a, c1365b3.f6563b, bArr));
            }
            for (C1365b c1365b4 : c1365bArr) {
                m3371r(byteArrayOutputStream, c1365b4);
                int[] iArr2 = c1365b4.f6569h;
                int length3 = iArr2.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length3) {
                    int i12 = iArr2[i10];
                    m3374u(byteArrayOutputStream, i12 - i11);
                    i10++;
                    i11 = i12;
                }
                m3370q(byteArrayOutputStream, c1365b4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* renamed from: c */
    public static boolean m3356c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z6 = true;
        for (File file2 : fileArrListFiles) {
            z6 = m3356c(file2) && z6;
        }
        return z6;
    }

    /* renamed from: d */
    public static String m3357d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f6578h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f6577g;
        String str3 = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return AbstractC0068h.m152l(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* renamed from: e */
    public static void m3358e(PackageInfo packageInfo, File file) throws IOException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    public static byte[] m3359f(InputStream inputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        int i8 = 0;
        while (i8 < i7) {
            int i9 = inputStream.read(bArr, i8, i7 - i8);
            if (i9 < 0) {
                throw new IllegalStateException(AbstractC0068h.m148h(i7, "Not enough bytes to read: "));
            }
            i8 += i9;
        }
        return bArr;
    }

    /* renamed from: g */
    public static int[] m3360g(ByteArrayInputStream byteArrayInputStream, int i7) {
        int[] iArr = new int[i7];
        int iM3366m = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            iM3366m += (int) m3366m(byteArrayInputStream, 2);
            iArr[i8] = iM3366m;
        }
        return iArr;
    }

    /* renamed from: h */
    public static byte[] m3361h(FileInputStream fileInputStream, int i7, int i8) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i8];
            byte[] bArr2 = new byte[2048];
            int i9 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i9 < i7) {
                int i10 = fileInputStream.read(bArr2);
                if (i10 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i7 + " bytes");
                }
                inflater.setInput(bArr2, 0, i10);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i8 - iInflate);
                    i9 += i10;
                } catch (DataFormatException e7) {
                    throw new IllegalStateException(e7.getMessage());
                }
            }
            if (i9 == i7) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i7 + " actual=" + i9);
        } finally {
            inflater.end();
        }
    }

    /* renamed from: i */
    public static C1365b[] m3362i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C1365b[] c1365bArr) throws IOException {
        byte[] bArr3 = f6579i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f6580j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM3366m = (int) m3366m(fileInputStream, 2);
            byte[] bArrM3361h = m3361h(fileInputStream, (int) m3366m(fileInputStream, 4), (int) m3366m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM3361h);
            try {
                C1365b[] c1365bArrM3364k = m3364k(byteArrayInputStream, bArr2, iM3366m, c1365bArr);
                byteArrayInputStream.close();
                return c1365bArrM3364k;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f6574d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM3366m2 = (int) m3366m(fileInputStream, 1);
        byte[] bArrM3361h2 = m3361h(fileInputStream, (int) m3366m(fileInputStream, 4), (int) m3366m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM3361h2);
        try {
            C1365b[] c1365bArrM3363j = m3363j(byteArrayInputStream2, iM3366m2, c1365bArr);
            byteArrayInputStream2.close();
            return c1365bArrM3363j;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* renamed from: j */
    public static C1365b[] m3363j(ByteArrayInputStream byteArrayInputStream, int i7, C1365b[] c1365bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C1365b[0];
        }
        if (i7 != c1365bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i7];
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            int iM3366m = (int) m3366m(byteArrayInputStream, 2);
            iArr[i8] = (int) m3366m(byteArrayInputStream, 2);
            strArr[i8] = new String(m3359f(byteArrayInputStream, iM3366m), StandardCharsets.UTF_8);
        }
        for (int i9 = 0; i9 < i7; i9++) {
            C1365b c1365b = c1365bArr[i9];
            if (!c1365b.f6563b.equals(strArr[i9])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i10 = iArr[i9];
            c1365b.f6566e = i10;
            c1365b.f6569h = m3360g(byteArrayInputStream, i10);
        }
        return c1365bArr;
    }

    /* renamed from: k */
    public static C1365b[] m3364k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i7, C1365b[] c1365bArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C1365b[0];
        }
        if (i7 != c1365bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i8 = 0; i8 < i7; i8++) {
            m3366m(byteArrayInputStream, 2);
            String str = new String(m3359f(byteArrayInputStream, (int) m3366m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM3366m = m3366m(byteArrayInputStream, 4);
            int iM3366m = (int) m3366m(byteArrayInputStream, 2);
            C1365b c1365b = null;
            if (c1365bArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                int i9 = 0;
                while (true) {
                    if (i9 >= c1365bArr.length) {
                        break;
                    }
                    if (c1365bArr[i9].f6563b.equals(strSubstring)) {
                        c1365b = c1365bArr[i9];
                        break;
                    }
                    i9++;
                }
            }
            if (c1365b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c1365b.f6565d = jM3366m;
            int[] iArrM3360g = m3360g(byteArrayInputStream, iM3366m);
            if (Arrays.equals(bArr, f6578h)) {
                c1365b.f6566e = iM3366m;
                c1365b.f6569h = iArrM3360g;
            }
        }
        return c1365bArr;
    }

    /* renamed from: l */
    public static C1365b[] m3365l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f6575e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM3366m = (int) m3366m(fileInputStream, 1);
        byte[] bArrM3361h = m3361h(fileInputStream, (int) m3366m(fileInputStream, 4), (int) m3366m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM3361h);
        try {
            C1365b[] c1365bArrM3367n = m3367n(byteArrayInputStream, str, iM3366m);
            byteArrayInputStream.close();
            return c1365bArrM3367n;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: m */
    public static long m3366m(InputStream inputStream, int i7) throws IOException {
        byte[] bArrM3359f = m3359f(inputStream, i7);
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            j7 += (bArrM3359f[i8] & 255) << (i8 * 8);
        }
        return j7;
    }

    /* renamed from: n */
    public static C1365b[] m3367n(ByteArrayInputStream byteArrayInputStream, String str, int i7) throws IOException {
        int i8 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C1365b[0];
        }
        C1365b[] c1365bArr = new C1365b[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            int iM3366m = (int) m3366m(byteArrayInputStream, 2);
            int iM3366m2 = (int) m3366m(byteArrayInputStream, 2);
            c1365bArr[i9] = new C1365b(str, new String(m3359f(byteArrayInputStream, iM3366m), StandardCharsets.UTF_8), m3366m(byteArrayInputStream, 4), iM3366m2, (int) m3366m(byteArrayInputStream, 4), (int) m3366m(byteArrayInputStream, 4), new int[iM3366m2], new TreeMap());
        }
        int i10 = 0;
        while (i10 < i7) {
            C1365b c1365b = c1365bArr[i10];
            int iAvailable = byteArrayInputStream.available();
            int i11 = c1365b.f6567f;
            int i12 = c1365b.f6568g;
            TreeMap treeMap = c1365b.f6570i;
            int i13 = iAvailable - i11;
            int iM3366m3 = i8;
            while (byteArrayInputStream.available() > i13) {
                iM3366m3 += (int) m3366m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM3366m3), 1);
                int iM3366m4 = (int) m3366m(byteArrayInputStream, 2);
                while (iM3366m4 > 0) {
                    m3366m(byteArrayInputStream, 2);
                    int iM3366m5 = (int) m3366m(byteArrayInputStream, 1);
                    if (iM3366m5 != 6 && iM3366m5 != 7) {
                        while (iM3366m5 > 0) {
                            m3366m(byteArrayInputStream, 1);
                            int i14 = i8;
                            int i15 = i10;
                            for (int iM3366m6 = (int) m3366m(byteArrayInputStream, 1); iM3366m6 > 0; iM3366m6--) {
                                m3366m(byteArrayInputStream, 2);
                            }
                            iM3366m5--;
                            i8 = i14;
                            i10 = i15;
                        }
                    }
                    iM3366m4--;
                    i8 = i8;
                    i10 = i10;
                }
            }
            int i16 = i8;
            int i17 = i10;
            if (byteArrayInputStream.available() != i13) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c1365b.f6569h = m3360g(byteArrayInputStream, c1365b.f6566e);
            BitSet bitSetValueOf = BitSet.valueOf(m3359f(byteArrayInputStream, (((i12 * 2) + 7) & (-8)) / 8));
            for (int i18 = i16; i18 < i12; i18++) {
                int i19 = bitSetValueOf.get(i18) ? 2 : i16;
                if (bitSetValueOf.get(i18 + i12)) {
                    i19 |= 4;
                }
                if (i19 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i18));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i16);
                    }
                    treeMap.put(Integer.valueOf(i18), Integer.valueOf(i19 | numValueOf.intValue()));
                }
            }
            i10 = i17 + 1;
            i8 = i16;
        }
        return c1365bArr;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: o */
    public static boolean m3368o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C1365b[] c1365bArr) throws IOException {
        long j7;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f6574d;
        int i7 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f6575e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrM3355b = m3355b(c1365bArr, bArr3);
                m3373t(byteArrayOutputStream, c1365bArr.length, 1);
                m3373t(byteArrayOutputStream, bArrM3355b.length, 4);
                byte[] bArrM3354a = m3354a(bArrM3355b);
                m3373t(byteArrayOutputStream, bArrM3354a.length, 4);
                byteArrayOutputStream.write(bArrM3354a);
                return true;
            }
            byte[] bArr4 = f6577g;
            if (Arrays.equals(bArr, bArr4)) {
                m3373t(byteArrayOutputStream, c1365bArr.length, 1);
                for (C1365b c1365b : c1365bArr) {
                    int size = c1365b.f6570i.size() * 4;
                    String strM3357d = m3357d(c1365b.f6562a, c1365b.f6563b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    m3374u(byteArrayOutputStream, strM3357d.getBytes(charset).length);
                    m3374u(byteArrayOutputStream, c1365b.f6569h.length);
                    m3373t(byteArrayOutputStream, size, 4);
                    m3373t(byteArrayOutputStream, c1365b.f6564c, 4);
                    byteArrayOutputStream.write(strM3357d.getBytes(charset));
                    Iterator it = c1365b.f6570i.keySet().iterator();
                    while (it.hasNext()) {
                        m3374u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m3374u(byteArrayOutputStream, 0);
                    }
                    for (int i8 : c1365b.f6569h) {
                        m3374u(byteArrayOutputStream, i8);
                    }
                }
                return true;
            }
            byte[] bArr5 = f6576f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM3355b2 = m3355b(c1365bArr, bArr5);
                m3373t(byteArrayOutputStream, c1365bArr.length, 1);
                m3373t(byteArrayOutputStream, bArrM3355b2.length, 4);
                byte[] bArrM3354a2 = m3354a(bArrM3355b2);
                m3373t(byteArrayOutputStream, bArrM3354a2.length, 4);
                byteArrayOutputStream.write(bArrM3354a2);
                return true;
            }
            byte[] bArr6 = f6578h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m3374u(byteArrayOutputStream, c1365bArr.length);
            for (C1365b c1365b2 : c1365bArr) {
                String str = c1365b2.f6562a;
                TreeMap treeMap = c1365b2.f6570i;
                String strM3357d2 = m3357d(str, c1365b2.f6563b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                m3374u(byteArrayOutputStream, strM3357d2.getBytes(charset2).length);
                m3374u(byteArrayOutputStream, treeMap.size());
                m3374u(byteArrayOutputStream, c1365b2.f6569h.length);
                m3373t(byteArrayOutputStream, c1365b2.f6564c, 4);
                byteArrayOutputStream.write(strM3357d2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m3374u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i9 : c1365b2.f6569h) {
                    m3374u(byteArrayOutputStream, i9);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m3374u(byteArrayOutputStream2, c1365bArr.length);
            int i10 = 2;
            int i11 = 2;
            for (C1365b c1365b3 : c1365bArr) {
                m3373t(byteArrayOutputStream2, c1365b3.f6564c, 4);
                m3373t(byteArrayOutputStream2, c1365b3.f6565d, 4);
                m3373t(byteArrayOutputStream2, c1365b3.f6568g, 4);
                String strM3357d3 = m3357d(c1365b3.f6562a, c1365b3.f6563b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM3357d3.getBytes(charset3).length;
                m3374u(byteArrayOutputStream2, length2);
                i11 = i11 + 14 + length2;
                byteArrayOutputStream2.write(strM3357d3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i11 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray.length);
            }
            C1376m c1376m = new C1376m(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c1376m);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < c1365bArr.length) {
                try {
                    C1365b c1365b4 = c1365bArr[i12];
                    m3374u(byteArrayOutputStream3, i12);
                    m3374u(byteArrayOutputStream3, c1365b4.f6566e);
                    i13 = i13 + 4 + (c1365b4.f6566e * i10);
                    int[] iArr = c1365b4.f6569h;
                    int length3 = iArr.length;
                    int i14 = i7;
                    int i15 = i10;
                    int i16 = i14;
                    while (i16 < length3) {
                        int i17 = iArr[i16];
                        m3374u(byteArrayOutputStream3, i17 - i14);
                        i16++;
                        i14 = i17;
                    }
                    i12++;
                    i10 = i15;
                    i7 = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray2.length);
            }
            C1376m c1376m2 = new C1376m(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c1376m2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i18 = 0;
            int i19 = 0;
            while (i18 < c1365bArr.length) {
                try {
                    C1365b c1365b5 = c1365bArr[i18];
                    Iterator it3 = c1365b5.f6570i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        m3370q(byteArrayOutputStream4, c1365b5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            m3371r(byteArrayOutputStream4, c1365b5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            m3374u(byteArrayOutputStream3, i18);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i20 = i19 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m3373t(byteArrayOutputStream3, length4, 4);
                            m3374u(byteArrayOutputStream3, iIntValue);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i19 = i20 + length4;
                            i18++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i19 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i19 + ", does not match actual size " + byteArray5.length);
            }
            C1376m c1376m3 = new C1376m(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c1376m3);
            long j8 = 4;
            long size2 = j8 + j8 + 4 + (arrayList2.size() * 16);
            m3373t(byteArrayOutputStream, arrayList2.size(), 4);
            int i21 = 0;
            while (i21 < arrayList2.size()) {
                C1376m c1376m4 = (C1376m) arrayList2.get(i21);
                int i22 = c1376m4.f6590a;
                byte[] bArr7 = c1376m4.f6591b;
                if (i22 == 1) {
                    j7 = 0;
                } else if (i22 == 2) {
                    j7 = 1;
                } else if (i22 == 3) {
                    j7 = 2;
                } else if (i22 == 4) {
                    j7 = 3;
                } else {
                    if (i22 != 5) {
                        throw null;
                    }
                    j7 = 4;
                }
                m3373t(byteArrayOutputStream, j7, 4);
                m3373t(byteArrayOutputStream, size2, 4);
                if (c1376m4.f6592c) {
                    long length5 = bArr7.length;
                    byte[] bArrM3354a3 = m3354a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrM3354a3);
                    m3373t(byteArrayOutputStream, bArrM3354a3.length, 4);
                    m3373t(byteArrayOutputStream, length5, 4);
                    length = bArrM3354a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m3373t(byteArrayOutputStream, bArr7.length, 4);
                    m3373t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i21++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i23));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* renamed from: p */
    public static void m3369p(ByteArrayOutputStream byteArrayOutputStream, C1365b c1365b, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        m3374u(byteArrayOutputStream, str.getBytes(charset).length);
        m3374u(byteArrayOutputStream, c1365b.f6566e);
        m3373t(byteArrayOutputStream, c1365b.f6567f, 4);
        m3373t(byteArrayOutputStream, c1365b.f6564c, 4);
        m3373t(byteArrayOutputStream, c1365b.f6568g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* renamed from: q */
    public static void m3370q(ByteArrayOutputStream byteArrayOutputStream, C1365b c1365b) throws IOException {
        byte[] bArr = new byte[(((c1365b.f6568g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c1365b.f6570i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i7 = iIntValue / 8;
                bArr[i7] = (byte) (bArr[i7] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i8 = iIntValue + c1365b.f6568g;
                int i9 = i8 / 8;
                bArr[i9] = (byte) ((1 << (i8 % 8)) | bArr[i9]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: r */
    public static void m3371r(ByteArrayOutputStream byteArrayOutputStream, C1365b c1365b) throws IOException {
        int i7 = 0;
        for (Map.Entry entry : c1365b.f6570i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m3374u(byteArrayOutputStream, iIntValue - i7);
                m3374u(byteArrayOutputStream, 0);
                i7 = iIntValue;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m3372s(android.content.Context r18, java.util.concurrent.Executor r19, p091l3.InterfaceC1367d r20, boolean r21) throws android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p091l3.AbstractC1368e.m3372s(android.content.Context, java.util.concurrent.Executor, l3.d, boolean):void");
    }

    /* renamed from: t */
    public static void m3373t(ByteArrayOutputStream byteArrayOutputStream, long j7, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            bArr[i8] = (byte) ((j7 >> (i8 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: u */
    public static void m3374u(ByteArrayOutputStream byteArrayOutputStream, int i7) throws IOException {
        m3373t(byteArrayOutputStream, i7, 2);
    }
}
