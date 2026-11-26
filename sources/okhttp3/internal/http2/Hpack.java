package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p140r6.AbstractC1804b;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Hpack {
    public static final Hpack INSTANCE;
    private static final Map<C1823n, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    private static final Header[] STATIC_HEADER_TABLE;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Reader {
        public Header[] dynamicTable;
        public int dynamicTableByteCount;
        public int headerCount;
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        private final InterfaceC1822m source;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Reader(InterfaceC1811e0 interfaceC1811e0, int i7) {
            this(interfaceC1811e0, i7, 0, 4, null);
            AbstractC2326h.m5099e("source", interfaceC1811e0);
        }

        private final void adjustDynamicTableByteCount() {
            int i7 = this.maxDynamicTableByteCount;
            int i8 = this.dynamicTableByteCount;
            if (i7 < i8) {
                if (i7 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i8 - i7);
                }
            }
        }

        private final void clearDynamicTable() {
            Header[] headerArr = this.dynamicTable;
            AbstractC1444j.m3476b0(headerArr, 0, headerArr.length);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int dynamicTableIndex(int i7) {
            return this.nextHeaderIndex + 1 + i7;
        }

        private final int evictToRecoverBytes(int i7) {
            int i8;
            int i9 = 0;
            if (i7 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i8 = this.nextHeaderIndex;
                    if (length < i8 || i7 <= 0) {
                        break;
                    }
                    Header header = this.dynamicTable[length];
                    AbstractC2326h.m5096b(header);
                    int i10 = header.hpackSize;
                    i7 -= i10;
                    this.dynamicTableByteCount -= i10;
                    this.headerCount--;
                    i9++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i8 + 1, headerArr, i8 + 1 + i9, this.headerCount);
                this.nextHeaderIndex += i9;
            }
            return i9;
        }

        private final C1823n getName(int i7) throws IOException {
            if (isStaticHeader(i7)) {
                return Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i7].name;
            }
            int iDynamicTableIndex = dynamicTableIndex(i7 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex < headerArr.length) {
                    Header header = headerArr[iDynamicTableIndex];
                    AbstractC2326h.m5096b(header);
                    return header.name;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private final void insertIntoDynamicTable(int i7, Header header) {
            this.headerList.add(header);
            int i8 = header.hpackSize;
            if (i7 != -1) {
                Header header2 = this.dynamicTable[dynamicTableIndex(i7)];
                AbstractC2326h.m5096b(header2);
                i8 -= header2.hpackSize;
            }
            int i9 = this.maxDynamicTableByteCount;
            if (i8 > i9) {
                clearDynamicTable();
                return;
            }
            int iEvictToRecoverBytes = evictToRecoverBytes((this.dynamicTableByteCount + i8) - i9);
            if (i7 == -1) {
                int i10 = this.headerCount + 1;
                Header[] headerArr = this.dynamicTable;
                if (i10 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = headerArr2;
                }
                int i11 = this.nextHeaderIndex;
                this.nextHeaderIndex = i11 - 1;
                this.dynamicTable[i11] = header;
                this.headerCount++;
            } else {
                this.dynamicTable[dynamicTableIndex(i7) + iEvictToRecoverBytes + i7] = header;
            }
            this.dynamicTableByteCount += i8;
        }

        private final boolean isStaticHeader(int i7) {
            return i7 >= 0 && i7 <= Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1;
        }

        private final int readByte() {
            return Util.and(this.source.readByte(), 255);
        }

        private final void readIndexedHeader(int i7) throws IOException {
            if (isStaticHeader(i7)) {
                this.headerList.add(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i7]);
                return;
            }
            int iDynamicTableIndex = dynamicTableIndex(i7 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex < headerArr.length) {
                    List<Header> list = this.headerList;
                    Header header = headerArr[iDynamicTableIndex];
                    AbstractC2326h.m5096b(header);
                    list.add(header);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i7 + 1));
        }

        private final void readLiteralHeaderWithIncrementalIndexingIndexedName(int i7) {
            insertIntoDynamicTable(-1, new Header(getName(i7), readByteString()));
        }

        private final void readLiteralHeaderWithIncrementalIndexingNewName() {
            insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingIndexedName(int i7) throws IOException {
            this.headerList.add(new Header(getName(i7), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.headerList.add(new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        public final List<Header> getAndResetHeaderList() {
            List<Header> listM3540n0 = AbstractC1446l.m3540n0(this.headerList);
            this.headerList.clear();
            return listM3540n0;
        }

        public final int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        public final C1823n readByteString() {
            int i7 = readByte();
            boolean z6 = (i7 & 128) == 128;
            long j7 = readInt(i7, 127);
            if (!z6) {
                return this.source.mo4160h(j7);
            }
            C1820k c1820k = new C1820k();
            Huffman.INSTANCE.decode(this.source, j7, c1820k);
            return c1820k.mo4160h(c1820k.f7723d);
        }

        public final void readHeaders() throws IOException {
            while (!this.source.mo4170r()) {
                int iAnd = Util.and(this.source.readByte(), 255);
                if (iAnd == 128) {
                    throw new IOException("index == 0");
                }
                if ((iAnd & 128) == 128) {
                    readIndexedHeader(readInt(iAnd, 127) - 1);
                } else if (iAnd == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((iAnd & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(iAnd, Hpack.PREFIX_6_BITS) - 1);
                } else if ((iAnd & 32) == 32) {
                    int i7 = readInt(iAnd, Hpack.PREFIX_5_BITS);
                    this.maxDynamicTableByteCount = i7;
                    if (i7 < 0 || i7 > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    adjustDynamicTableByteCount();
                } else if (iAnd == 16 || iAnd == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    readLiteralHeaderWithoutIndexingIndexedName(readInt(iAnd, 15) - 1);
                }
            }
        }

        public final int readInt(int i7, int i8) {
            int i9 = i7 & i8;
            if (i9 < i8) {
                return i9;
            }
            int i10 = 0;
            while (true) {
                int i11 = readByte();
                if ((i11 & 128) == 0) {
                    return i8 + (i11 << i10);
                }
                i8 += (i11 & 127) << i10;
                i10 += 7;
            }
        }

        public Reader(InterfaceC1811e0 interfaceC1811e0, int i7, int i8) {
            AbstractC2326h.m5099e("source", interfaceC1811e0);
            this.headerTableSizeSetting = i7;
            this.maxDynamicTableByteCount = i8;
            this.headerList = new ArrayList();
            this.source = AbstractC1804b.m4111c(interfaceC1811e0);
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = 7;
        }

        public /* synthetic */ Reader(InterfaceC1811e0 interfaceC1811e0, int i7, int i8, int i9, AbstractC2323e abstractC2323e) {
            this(interfaceC1811e0, i7, (i9 & 4) != 0 ? i7 : i8);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Writer {
        public Header[] dynamicTable;
        public int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        public int headerCount;
        public int headerTableSizeSetting;
        public int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        private final C1820k out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Writer(int i7, C1820k c1820k) {
            this(i7, false, c1820k, 2, null);
            AbstractC2326h.m5099e("out", c1820k);
        }

        private final void adjustDynamicTableByteCount() {
            int i7 = this.maxDynamicTableByteCount;
            int i8 = this.dynamicTableByteCount;
            if (i7 < i8) {
                if (i7 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i8 - i7);
                }
            }
        }

        private final void clearDynamicTable() {
            Header[] headerArr = this.dynamicTable;
            AbstractC1444j.m3476b0(headerArr, 0, headerArr.length);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int evictToRecoverBytes(int i7) {
            int i8;
            int i9 = 0;
            if (i7 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i8 = this.nextHeaderIndex;
                    if (length < i8 || i7 <= 0) {
                        break;
                    }
                    Header header = this.dynamicTable[length];
                    AbstractC2326h.m5096b(header);
                    i7 -= header.hpackSize;
                    int i10 = this.dynamicTableByteCount;
                    Header header2 = this.dynamicTable[length];
                    AbstractC2326h.m5096b(header2);
                    this.dynamicTableByteCount = i10 - header2.hpackSize;
                    this.headerCount--;
                    i9++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i8 + 1, headerArr, i8 + 1 + i9, this.headerCount);
                Header[] headerArr2 = this.dynamicTable;
                int i11 = this.nextHeaderIndex;
                Arrays.fill(headerArr2, i11 + 1, i11 + 1 + i9, (Object) null);
                this.nextHeaderIndex += i9;
            }
            return i9;
        }

        private final void insertIntoDynamicTable(Header header) {
            int i7 = header.hpackSize;
            int i8 = this.maxDynamicTableByteCount;
            if (i7 > i8) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i7) - i8);
            int i9 = this.headerCount + 1;
            Header[] headerArr = this.dynamicTable;
            if (i9 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr2;
            }
            int i10 = this.nextHeaderIndex;
            this.nextHeaderIndex = i10 - 1;
            this.dynamicTable[i10] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i7;
        }

        public final void resizeHeaderTable(int i7) {
            this.headerTableSizeSetting = i7;
            int iMin = Math.min(i7, 16384);
            int i8 = this.maxDynamicTableByteCount;
            if (i8 == iMin) {
                return;
            }
            if (iMin < i8) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            adjustDynamicTableByteCount();
        }

        public final void writeByteString(C1823n c1823n) throws EOFException {
            AbstractC2326h.m5099e("data", c1823n);
            if (this.useCompression) {
                Huffman huffman = Huffman.INSTANCE;
                if (huffman.encodedLength(c1823n) < c1823n.mo4120c()) {
                    C1820k c1820k = new C1820k();
                    huffman.encode(c1823n, c1820k);
                    C1823n c1823nMo4160h = c1820k.mo4160h(c1820k.f7723d);
                    writeInt(c1823nMo4160h.mo4120c(), 127, 128);
                    this.out.m4142J(c1823nMo4160h);
                    return;
                }
            }
            writeInt(c1823n.mo4120c(), 127, 0);
            this.out.m4142J(c1823n);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void writeHeaders(java.util.List<okhttp3.internal.http2.Header> r13) throws java.io.EOFException {
            /*
                Method dump skipped, instructions count: 276
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Hpack.Writer.writeHeaders(java.util.List):void");
        }

        public final void writeInt(int i7, int i8, int i9) {
            if (i7 < i8) {
                this.out.m4143K(i7 | i9);
                return;
            }
            this.out.m4143K(i9 | i8);
            int i10 = i7 - i8;
            while (i10 >= 128) {
                this.out.m4143K(128 | (i10 & 127));
                i10 >>>= 7;
            }
            this.out.m4143K(i10);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Writer(C1820k c1820k) {
            this(0, false, c1820k, 3, null);
            AbstractC2326h.m5099e("out", c1820k);
        }

        public Writer(int i7, boolean z6, C1820k c1820k) {
            AbstractC2326h.m5099e("out", c1820k);
            this.headerTableSizeSetting = i7;
            this.useCompression = z6;
            this.out = c1820k;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i7;
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = r2.length - 1;
        }

        public /* synthetic */ Writer(int i7, boolean z6, C1820k c1820k, int i8, AbstractC2323e abstractC2323e) {
            this((i8 & 1) != 0 ? Hpack.SETTINGS_HEADER_TABLE_SIZE : i7, (i8 & 2) != 0 ? true : z6, c1820k);
        }
    }

    static {
        Hpack hpack = new Hpack();
        INSTANCE = hpack;
        Header header = new Header(Header.TARGET_AUTHORITY, HttpUrl.FRAGMENT_ENCODE_SET);
        C1823n c1823n = Header.TARGET_METHOD;
        Header header2 = new Header(c1823n, "GET");
        Header header3 = new Header(c1823n, "POST");
        C1823n c1823n2 = Header.TARGET_PATH;
        Header header4 = new Header(c1823n2, "/");
        Header header5 = new Header(c1823n2, "/index.html");
        C1823n c1823n3 = Header.TARGET_SCHEME;
        Header header6 = new Header(c1823n3, "http");
        Header header7 = new Header(c1823n3, "https");
        C1823n c1823n4 = Header.RESPONSE_STATUS;
        STATIC_HEADER_TABLE = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(c1823n4, "200"), new Header(c1823n4, "204"), new Header(c1823n4, "206"), new Header(c1823n4, "304"), new Header(c1823n4, "400"), new Header(c1823n4, "404"), new Header(c1823n4, "500"), new Header("accept-charset", HttpUrl.FRAGMENT_ENCODE_SET), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", HttpUrl.FRAGMENT_ENCODE_SET), new Header("accept-ranges", HttpUrl.FRAGMENT_ENCODE_SET), new Header("accept", HttpUrl.FRAGMENT_ENCODE_SET), new Header("access-control-allow-origin", HttpUrl.FRAGMENT_ENCODE_SET), new Header("age", HttpUrl.FRAGMENT_ENCODE_SET), new Header("allow", HttpUrl.FRAGMENT_ENCODE_SET), new Header("authorization", HttpUrl.FRAGMENT_ENCODE_SET), new Header("cache-control", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-disposition", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-encoding", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-language", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-length", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-location", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-range", HttpUrl.FRAGMENT_ENCODE_SET), new Header("content-type", HttpUrl.FRAGMENT_ENCODE_SET), new Header("cookie", HttpUrl.FRAGMENT_ENCODE_SET), new Header("date", HttpUrl.FRAGMENT_ENCODE_SET), new Header("etag", HttpUrl.FRAGMENT_ENCODE_SET), new Header("expect", HttpUrl.FRAGMENT_ENCODE_SET), new Header("expires", HttpUrl.FRAGMENT_ENCODE_SET), new Header("from", HttpUrl.FRAGMENT_ENCODE_SET), new Header("host", HttpUrl.FRAGMENT_ENCODE_SET), new Header("if-match", HttpUrl.FRAGMENT_ENCODE_SET), new Header("if-modified-since", HttpUrl.FRAGMENT_ENCODE_SET), new Header("if-none-match", HttpUrl.FRAGMENT_ENCODE_SET), new Header("if-range", HttpUrl.FRAGMENT_ENCODE_SET), new Header("if-unmodified-since", HttpUrl.FRAGMENT_ENCODE_SET), new Header("last-modified", HttpUrl.FRAGMENT_ENCODE_SET), new Header("link", HttpUrl.FRAGMENT_ENCODE_SET), new Header("location", HttpUrl.FRAGMENT_ENCODE_SET), new Header("max-forwards", HttpUrl.FRAGMENT_ENCODE_SET), new Header("proxy-authenticate", HttpUrl.FRAGMENT_ENCODE_SET), new Header("proxy-authorization", HttpUrl.FRAGMENT_ENCODE_SET), new Header("range", HttpUrl.FRAGMENT_ENCODE_SET), new Header("referer", HttpUrl.FRAGMENT_ENCODE_SET), new Header("refresh", HttpUrl.FRAGMENT_ENCODE_SET), new Header("retry-after", HttpUrl.FRAGMENT_ENCODE_SET), new Header("server", HttpUrl.FRAGMENT_ENCODE_SET), new Header("set-cookie", HttpUrl.FRAGMENT_ENCODE_SET), new Header("strict-transport-security", HttpUrl.FRAGMENT_ENCODE_SET), new Header("transfer-encoding", HttpUrl.FRAGMENT_ENCODE_SET), new Header("user-agent", HttpUrl.FRAGMENT_ENCODE_SET), new Header("vary", HttpUrl.FRAGMENT_ENCODE_SET), new Header("via", HttpUrl.FRAGMENT_ENCODE_SET), new Header("www-authenticate", HttpUrl.FRAGMENT_ENCODE_SET)};
        NAME_TO_FIRST_INDEX = hpack.nameToFirstIndex();
    }

    private Hpack() {
    }

    private final Map<C1823n, Integer> nameToFirstIndex() {
        Header[] headerArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            Header[] headerArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(headerArr2[i7].name)) {
                linkedHashMap.put(headerArr2[i7].name, Integer.valueOf(i7));
            }
        }
        Map<C1823n, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC2326h.m5098d("unmodifiableMap(result)", mapUnmodifiableMap);
        return mapUnmodifiableMap;
    }

    public final C1823n checkLowercase(C1823n c1823n) throws IOException {
        AbstractC2326h.m5099e("name", c1823n);
        int iMo4120c = c1823n.mo4120c();
        for (int i7 = 0; i7 < iMo4120c; i7++) {
            byte bMo4123f = c1823n.mo4123f(i7);
            if (65 <= bMo4123f && bMo4123f < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c1823n.m4179j()));
            }
        }
        return c1823n;
    }

    public final Map<C1823n, Integer> getNAME_TO_FIRST_INDEX() {
        return NAME_TO_FIRST_INDEX;
    }

    public final Header[] getSTATIC_HEADER_TABLE() {
        return STATIC_HEADER_TABLE;
    }
}
