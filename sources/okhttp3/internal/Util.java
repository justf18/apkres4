package okhttp3.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Header;
import okhttp3.internal.p117io.FileSystem;
import p000a.AbstractC0000a;
import p029d4.C0727d;
import p039e6.C0757c;
import p039e6.C0758d;
import p048g.AbstractC0836a;
import p063h6.AbstractC0967a;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p063h6.C0969c;
import p091l3.C1372i;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.AbstractC1448n;
import p101m5.C1454t;
import p101m5.C1455u;
import p121p1.AbstractC1593j;
import p140r6.AbstractC1804b;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.C1831v;
import p140r6.InterfaceC1807c0;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1821l;
import p140r6.InterfaceC1822m;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Util {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final Headers EMPTY_HEADERS = Headers.Companion.m3679of(new String[0]);
    public static final RequestBody EMPTY_REQUEST;
    public static final ResponseBody EMPTY_RESPONSE;
    private static final C1831v UNICODE_BOMS;
    public static final TimeZone UTC;
    private static final C0969c VERIFY_AS_IP_ADDRESS;
    public static final boolean assertionsEnabled;
    public static final String okHttpName;
    public static final String userAgent = "okhttp/4.12.0";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, bArr, (MediaType) null, 1, (Object) null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        C1823n c1823n = C1823n.f7724f;
        UNICODE_BOMS = AbstractC1804b.m4115g(C1372i.m3378d("efbbbf"), C1372i.m3378d("feff"), C1372i.m3378d("fffe"), C1372i.m3378d("0000ffff"), C1372i.m3378d("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        AbstractC2326h.m5096b(timeZone);
        UTC = timeZone;
        VERIFY_AS_IP_ADDRESS = new C0969c("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = false;
        String strM2707F0 = AbstractC0970d.m2707F0(OkHttpClient.class.getName(), "okhttp3.");
        if (AbstractC0978l.m2725n0(strM2707F0, "Client")) {
            strM2707F0 = strM2707F0.substring(0, strM2707F0.length() - 6);
            AbstractC2326h.m5098d("substring(...)", strM2707F0);
        }
        okHttpName = strM2707F0;
    }

    public static final <E> void addIfAbsent(List<E> list, E e7) {
        AbstractC2326h.m5099e("<this>", list);
        if (list.contains(e7)) {
            return;
        }
        list.add(e7);
    }

    public static final int and(byte b6, int i7) {
        return b6 & i7;
    }

    public static final EventListener.Factory asFactory(EventListener eventListener) {
        AbstractC2326h.m5099e("<this>", eventListener);
        return new C0727d(3, eventListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener asFactory$lambda$8(EventListener eventListener, Call call) {
        AbstractC2326h.m5099e("$this_asFactory", eventListener);
        AbstractC2326h.m5099e("it", call);
        return eventListener;
    }

    public static final void assertThreadDoesntHoldLock(Object obj) {
        AbstractC2326h.m5099e("<this>", obj);
        if (assertionsEnabled && Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + obj);
        }
    }

    public static final void assertThreadHoldsLock(Object obj) {
        AbstractC2326h.m5099e("<this>", obj);
        if (!assertionsEnabled || Thread.holdsLock(obj)) {
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + obj);
    }

    public static final boolean canParseAsIpAddress(String str) {
        AbstractC2326h.m5099e("<this>", str);
        C0969c c0969c = VERIFY_AS_IP_ADDRESS;
        c0969c.getClass();
        return c0969c.f5523c.matcher(str).matches();
    }

    public static final boolean canReuseConnectionFor(HttpUrl httpUrl, HttpUrl httpUrl2) {
        AbstractC2326h.m5099e("<this>", httpUrl);
        AbstractC2326h.m5099e("other", httpUrl2);
        return AbstractC2326h.m5095a(httpUrl.host(), httpUrl2.host()) && httpUrl.port() == httpUrl2.port() && AbstractC2326h.m5095a(httpUrl.scheme(), httpUrl2.scheme());
    }

    public static final int checkDuration(String str, long j7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("name", str);
        if (j7 < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j7);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j7 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void checkOffsetAndCount(long j7, long j8, long j9) {
        if ((j8 | j9) < 0 || j8 > j7 || j7 - j8 < j9) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void closeQuietly(Closeable closeable) throws IOException {
        AbstractC2326h.m5099e("<this>", closeable);
        try {
            closeable.close();
        } catch (RuntimeException e7) {
            throw e7;
        } catch (Exception unused) {
        }
    }

    public static final String[] concat(String[] strArr, String str) {
        AbstractC2326h.m5099e("<this>", strArr);
        AbstractC2326h.m5099e("value", str);
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    public static final int delimiterOffset(String str, String str2, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", str);
        AbstractC2326h.m5099e("delimiters", str2);
        while (i7 < i8) {
            if (AbstractC0970d.m2717v0(str2, str.charAt(i7))) {
                return i7;
            }
            i7++;
        }
        return i8;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = str.length();
        }
        return delimiterOffset(str, str2, i7, i8);
    }

    public static final boolean discard(InterfaceC1811e0 interfaceC1811e0, int i7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("<this>", interfaceC1811e0);
        AbstractC2326h.m5099e("timeUnit", timeUnit);
        try {
            return skipAll(interfaceC1811e0, i7, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final <T> List<T> filterList(Iterable<? extends T> iterable, InterfaceC2210c interfaceC2210c) {
        AbstractC2326h.m5099e("<this>", iterable);
        AbstractC2326h.m5099e("predicate", interfaceC2210c);
        ArrayList arrayList = C1454t.f6719c;
        for (T t6 : iterable) {
            if (((Boolean) interfaceC2210c.invoke(t6)).booleanValue()) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                AbstractC2334p.m5108b(arrayList).add(t6);
            }
        }
        return arrayList;
    }

    public static final String format(String str, Object... objArr) {
        AbstractC2326h.m5099e("format", str);
        AbstractC2326h.m5099e("args", objArr);
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean hasIntersection(java.lang.String[] r7, java.lang.String[] r8, java.util.Comparator<? super java.lang.String> r9) {
        /*
            java.lang.String r0 = "<this>"
            p193z5.AbstractC2326h.m5099e(r0, r7)
            java.lang.String r0 = "comparator"
            p193z5.AbstractC2326h.m5099e(r0, r9)
            int r0 = r7.length
            r1 = 0
            if (r0 != 0) goto Lf
            goto L40
        Lf:
            if (r8 == 0) goto L40
            int r0 = r8.length
            if (r0 != 0) goto L15
            goto L40
        L15:
            int r0 = r7.length
            r2 = r1
        L17:
            if (r2 >= r0) goto L40
            r3 = r7[r2]
            r4 = r1
        L1c:
            int r5 = r8.length
            r6 = 1
            if (r4 >= r5) goto L22
            r5 = r6
            goto L23
        L22:
            r5 = r1
        L23:
            if (r5 == 0) goto L3d
            int r5 = r4 + 1
            r4 = r8[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L32
            int r4 = r9.compare(r3, r4)
            if (r4 != 0) goto L30
            return r6
        L30:
            r4 = r5
            goto L1c
        L32:
            r7 = move-exception
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r7)
            throw r8
        L3d:
            int r2 = r2 + 1
            goto L17
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.hasIntersection(java.lang.String[], java.lang.String[], java.util.Comparator):boolean");
    }

    public static final long headersContentLength(Response response) {
        AbstractC2326h.m5099e("<this>", response);
        String str = response.headers().get("Content-Length");
        if (str != null) {
            return toLongOrDefault(str, -1L);
        }
        return -1L;
    }

    public static final void ignoreIoExceptions(InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("block", interfaceC2208a);
        try {
            interfaceC2208a.invoke();
        } catch (IOException unused) {
        }
    }

    @SafeVarargs
    public static final <T> List<T> immutableListOf(T... tArr) {
        AbstractC2326h.m5099e("elements", tArr);
        Object[] objArr = (Object[]) tArr.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(AbstractC1447m.m3544V(Arrays.copyOf(objArr, objArr.length)));
        AbstractC2326h.m5098d("unmodifiableList(listOf(*elements.clone()))", listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static final int indexOf(String[] strArr, String str, Comparator<String> comparator) {
        AbstractC2326h.m5099e("<this>", strArr);
        AbstractC2326h.m5099e("value", str);
        AbstractC2326h.m5099e("comparator", comparator);
        int length = strArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (comparator.compare(strArr[i7], str) == 0) {
                return i7;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(String str) {
        AbstractC2326h.m5099e("<this>", str);
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (AbstractC2326h.m5100f(cCharAt, 31) <= 0 || AbstractC2326h.m5100f(cCharAt, 127) >= 0) {
                return i7;
            }
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(String str, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", str);
        while (i7 < i8) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i7;
            }
            i7++;
        }
        return i8;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i7, i8);
    }

    public static final int indexOfLastNonAsciiWhitespace(String str, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", str);
        int i9 = i8 - 1;
        if (i7 <= i9) {
            while (true) {
                char cCharAt = str.charAt(i9);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i9 + 1;
                }
                if (i9 == i7) {
                    break;
                }
                i9--;
            }
        }
        return i7;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i7, i8);
    }

    public static final int indexOfNonWhitespace(String str, int i7) {
        AbstractC2326h.m5099e("<this>", str);
        int length = str.length();
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i7;
            }
            i7++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        return indexOfNonWhitespace(str, i7);
    }

    public static final String[] intersect(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        AbstractC2326h.m5099e("<this>", strArr);
        AbstractC2326h.m5099e("other", strArr2);
        AbstractC2326h.m5099e("comparator", comparator);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i7]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i7++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean isCivilized(FileSystem fileSystem, File file) throws IOException {
        AbstractC2326h.m5099e("<this>", fileSystem);
        AbstractC2326h.m5099e("file", file);
        InterfaceC1807c0 interfaceC1807c0Sink = fileSystem.sink(file);
        try {
            fileSystem.delete(file);
            AbstractC1593j.m3779l(interfaceC1807c0Sink, null);
            return true;
        } catch (IOException unused) {
            AbstractC1593j.m3779l(interfaceC1807c0Sink, null);
            fileSystem.delete(file);
            return false;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC1593j.m3779l(interfaceC1807c0Sink, th);
                throw th2;
            }
        }
    }

    public static final boolean isHealthy(Socket socket, InterfaceC1822m interfaceC1822m) throws SocketException {
        AbstractC2326h.m5099e("<this>", socket);
        AbstractC2326h.m5099e("source", interfaceC1822m);
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !interfaceC1822m.mo4170r();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean isSensitiveHeader(String str) {
        AbstractC2326h.m5099e("name", str);
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final void notify(Object obj) {
        AbstractC2326h.m5099e("<this>", obj);
        obj.notify();
    }

    public static final void notifyAll(Object obj) {
        AbstractC2326h.m5099e("<this>", obj);
        obj.notifyAll();
    }

    public static final int parseHexDigit(char c7) {
        if ('0' <= c7 && c7 < ':') {
            return c7 - '0';
        }
        if ('a' <= c7 && c7 < 'g') {
            return c7 - 'W';
        }
        if ('A' > c7 || c7 >= 'G') {
            return -1;
        }
        return c7 - '7';
    }

    public static final String peerName(Socket socket) {
        AbstractC2326h.m5099e("<this>", socket);
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        AbstractC2326h.m5098d("address.hostName", hostName);
        return hostName;
    }

    public static final Charset readBomAsCharset(InterfaceC1822m interfaceC1822m, Charset charset) {
        AbstractC2326h.m5099e("<this>", interfaceC1822m);
        AbstractC2326h.m5099e("default", charset);
        int iMo4134B = interfaceC1822m.mo4134B(UNICODE_BOMS);
        if (iMo4134B == -1) {
            return charset;
        }
        if (iMo4134B == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            AbstractC2326h.m5098d("UTF_8", charset2);
            return charset2;
        }
        if (iMo4134B == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            AbstractC2326h.m5098d("UTF_16BE", charset3);
            return charset3;
        }
        if (iMo4134B == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            AbstractC2326h.m5098d("UTF_16LE", charset4);
            return charset4;
        }
        if (iMo4134B == 3) {
            Charset charset5 = AbstractC0967a.f5515a;
            Charset charset6 = AbstractC0967a.f5517c;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            AbstractC2326h.m5098d("forName(...)", charsetForName);
            AbstractC0967a.f5517c = charsetForName;
            return charsetForName;
        }
        if (iMo4134B != 4) {
            throw new AssertionError();
        }
        Charset charset7 = AbstractC0967a.f5515a;
        Charset charset8 = AbstractC0967a.f5516b;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        AbstractC2326h.m5098d("forName(...)", charsetForName2);
        AbstractC0967a.f5516b = charsetForName2;
        return charsetForName2;
    }

    public static final <T> T readFieldOrNull(Object obj, Class<T> cls, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        T tCast;
        Object fieldOrNull;
        AbstractC2326h.m5099e("instance", obj);
        AbstractC2326h.m5099e("fieldType", cls);
        AbstractC2326h.m5099e("fieldName", str);
        Class<?> superclass = obj.getClass();
        while (true) {
            tCast = null;
            if (superclass.equals(Object.class)) {
                if (str.equals("delegate") || (fieldOrNull = readFieldOrNull(obj, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) readFieldOrNull(fieldOrNull, cls, str);
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (!cls.isInstance(obj2)) {
                    break;
                }
                tCast = cls.cast(obj2);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                AbstractC2326h.m5098d("c.superclass", superclass);
            }
        }
        return tCast;
    }

    public static final int readMedium(InterfaceC1822m interfaceC1822m) {
        AbstractC2326h.m5099e("<this>", interfaceC1822m);
        return and(interfaceC1822m.readByte(), 255) | (and(interfaceC1822m.readByte(), 255) << 16) | (and(interfaceC1822m.readByte(), 255) << 8);
    }

    public static final boolean skipAll(InterfaceC1811e0 interfaceC1811e0, int i7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("<this>", interfaceC1811e0);
        AbstractC2326h.m5099e("timeUnit", timeUnit);
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = interfaceC1811e0.timeout().hasDeadline() ? interfaceC1811e0.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        interfaceC1811e0.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i7)) + jNanoTime);
        try {
            C1820k c1820k = new C1820k();
            while (interfaceC1811e0.read(c1820k, 8192L) != -1) {
                c1820k.m4154b();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC1811e0.timeout().clearDeadline();
                return true;
            }
            interfaceC1811e0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC1811e0.timeout().clearDeadline();
                return false;
            }
            interfaceC1811e0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return false;
        } catch (Throwable th) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC1811e0.timeout().clearDeadline();
            } else {
                interfaceC1811e0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th;
        }
    }

    public static final ThreadFactory threadFactory(final String str, final boolean z6) {
        AbstractC2326h.m5099e("name", str);
        return new ThreadFactory() { // from class: q6.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.threadFactory$lambda$1(str, z6, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread threadFactory$lambda$1(String str, boolean z6, Runnable runnable) {
        AbstractC2326h.m5099e("$name", str);
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z6);
        return thread;
    }

    public static final void threadName(String str, InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("name", str);
        AbstractC2326h.m5099e("block", interfaceC2208a);
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            interfaceC2208a.invoke();
        } finally {
            threadCurrentThread.setName(name);
        }
    }

    public static final List<Header> toHeaderList(Headers headers) {
        AbstractC2326h.m5099e("<this>", headers);
        C0758d c0758dM40v0 = AbstractC0000a.m40v0(0, headers.size());
        ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(c0758dM40v0));
        Iterator it = c0758dM40v0.iterator();
        while (true) {
            C0757c c0757c = (C0757c) it;
            if (!c0757c.f4822e) {
                return arrayList;
            }
            int iNextInt = c0757c.nextInt();
            arrayList.add(new Header(headers.name(iNextInt), headers.value(iNextInt)));
        }
    }

    public static final Headers toHeaders(List<Header> list) {
        AbstractC2326h.m5099e("<this>", list);
        Headers.Builder builder = new Headers.Builder();
        for (Header header : list) {
            builder.addLenient$okhttp(header.component1().m4179j(), header.component2().m4179j());
        }
        return builder.build();
    }

    public static final String toHexString(long j7) {
        String hexString = Long.toHexString(j7);
        AbstractC2326h.m5098d("toHexString(this)", hexString);
        return hexString;
    }

    public static final String toHostHeader(HttpUrl httpUrl, boolean z6) {
        String strHost;
        AbstractC2326h.m5099e("<this>", httpUrl);
        if (AbstractC0970d.m2716u0(httpUrl.host(), ":", false)) {
            strHost = "[" + httpUrl.host() + ']';
        } else {
            strHost = httpUrl.host();
        }
        if (!z6 && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return strHost;
        }
        return strHost + ':' + httpUrl.port();
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return toHostHeader(httpUrl, z6);
    }

    public static final <T> List<T> toImmutableList(List<? extends T> list) {
        AbstractC2326h.m5099e("<this>", list);
        List<T> listUnmodifiableList = Collections.unmodifiableList(AbstractC1446l.m3541o0(list));
        AbstractC2326h.m5098d("unmodifiableList(toMutableList())", listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static final <K, V> Map<K, V> toImmutableMap(Map<K, ? extends V> map) {
        AbstractC2326h.m5099e("<this>", map);
        if (map.isEmpty()) {
            return C1455u.f6720c;
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        AbstractC2326h.m5098d("{\n    Collections.unmodi…(LinkedHashMap(this))\n  }", mapUnmodifiableMap);
        return mapUnmodifiableMap;
    }

    public static final long toLongOrDefault(String str, long j7) {
        AbstractC2326h.m5099e("<this>", str);
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j7;
        }
    }

    public static final int toNonNegativeInt(String str, int i7) throws NumberFormatException {
        if (str != null) {
            try {
                long j7 = Long.parseLong(str);
                if (j7 > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j7 < 0) {
                    return 0;
                }
                return (int) j7;
            } catch (NumberFormatException unused) {
            }
        }
        return i7;
    }

    public static final String trimSubstring(String str, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", str);
        int iIndexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i7, i8);
        String strSubstring = str.substring(iIndexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, iIndexOfFirstNonAsciiWhitespace, i8));
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = str.length();
        }
        return trimSubstring(str, i7, i8);
    }

    public static final void wait(Object obj) throws InterruptedException {
        AbstractC2326h.m5099e("<this>", obj);
        obj.wait();
    }

    public static final Throwable withSuppressed(Exception exc, List<? extends Exception> list) {
        AbstractC2326h.m5099e("<this>", exc);
        AbstractC2326h.m5099e("suppressed", list);
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            AbstractC0836a.m2488f(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(InterfaceC1821l interfaceC1821l, int i7) {
        AbstractC2326h.m5099e("<this>", interfaceC1821l);
        interfaceC1821l.writeByte((i7 >>> 16) & 255);
        interfaceC1821l.writeByte((i7 >>> 8) & 255);
        interfaceC1821l.writeByte(i7 & 255);
    }

    public static final int and(short s4, int i7) {
        return s4 & i7;
    }

    public static final int delimiterOffset(String str, char c7, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", str);
        while (i7 < i8) {
            if (str.charAt(i7) == c7) {
                return i7;
            }
            i7++;
        }
        return i8;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c7, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = str.length();
        }
        return delimiterOffset(str, c7, i7, i8);
    }

    public static final String toHexString(int i7) {
        String hexString = Integer.toHexString(i7);
        AbstractC2326h.m5098d("toHexString(this)", hexString);
        return hexString;
    }

    public static final long and(int i7, long j7) {
        return i7 & j7;
    }

    public static final void closeQuietly(Socket socket) throws IOException {
        AbstractC2326h.m5099e("<this>", socket);
        try {
            socket.close();
        } catch (AssertionError e7) {
            throw e7;
        } catch (RuntimeException e8) {
            if (!AbstractC2326h.m5095a(e8.getMessage(), "bio == null")) {
                throw e8;
            }
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(ServerSocket serverSocket) throws IOException {
        AbstractC2326h.m5099e("<this>", serverSocket);
        try {
            serverSocket.close();
        } catch (RuntimeException e7) {
            throw e7;
        } catch (Exception unused) {
        }
    }

    public static final int skipAll(C1820k c1820k, byte b6) throws EOFException {
        AbstractC2326h.m5099e("<this>", c1820k);
        int i7 = 0;
        while (!c1820k.mo4170r() && c1820k.m4161i(0L) == b6) {
            i7++;
            c1820k.readByte();
        }
        return i7;
    }
}
