package p091l3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l3.k */
/* loaded from: classes.dex */
public final class C1374k {

    /* renamed from: a */
    public final int f6583a;

    /* renamed from: b */
    public final int f6584b;

    /* renamed from: c */
    public final long f6585c;

    /* renamed from: d */
    public final long f6586d;

    public C1374k(int i7, int i8, long j7, long j8) {
        this.f6583a = i7;
        this.f6584b = i8;
        this.f6585c = j7;
        this.f6586d = j8;
    }

    /* renamed from: a */
    public static C1374k m3387a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C1374k c1374k = new C1374k(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c1374k;
        } finally {
        }
    }

    /* renamed from: b */
    public final void m3388b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f6583a);
            dataOutputStream.writeInt(this.f6584b);
            dataOutputStream.writeLong(this.f6585c);
            dataOutputStream.writeLong(this.f6586d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C1374k)) {
            C1374k c1374k = (C1374k) obj;
            if (this.f6584b == c1374k.f6584b && this.f6585c == c1374k.f6585c && this.f6583a == c1374k.f6583a && this.f6586d == c1374k.f6586d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6584b), Long.valueOf(this.f6585c), Integer.valueOf(this.f6583a), Long.valueOf(this.f6586d));
    }
}
