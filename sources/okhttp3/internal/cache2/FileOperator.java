package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import p140r6.C1820k;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        AbstractC2326h.m5099e("fileChannel", fileChannel);
        this.fileChannel = fileChannel;
    }

    public final void read(long j7, C1820k c1820k, long j8) throws IOException {
        AbstractC2326h.m5099e("sink", c1820k);
        if (j8 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j9 = j7;
        long j10 = j8;
        while (j10 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j9, j10, c1820k);
            j9 += jTransferTo;
            j10 -= jTransferTo;
        }
    }

    public final void write(long j7, C1820k c1820k, long j8) throws IOException {
        AbstractC2326h.m5099e("source", c1820k);
        if (j8 < 0 || j8 > c1820k.f7723d) {
            throw new IndexOutOfBoundsException();
        }
        long j9 = j7;
        long j10 = j8;
        while (j10 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(c1820k, j9, j10);
            j9 += jTransferFrom;
            j10 -= jTransferFrom;
        }
    }
}
