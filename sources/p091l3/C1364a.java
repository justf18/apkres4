package p091l3;

import android.content.res.AssetManager;
import android.os.Build;
import com.sekolah.cbt.RunnableC0655o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l3.a */
/* loaded from: classes.dex */
public final class C1364a {

    /* renamed from: a */
    public final Executor f6554a;

    /* renamed from: b */
    public final InterfaceC1367d f6555b;

    /* renamed from: c */
    public final byte[] f6556c;

    /* renamed from: d */
    public final File f6557d;

    /* renamed from: e */
    public final String f6558e;

    /* renamed from: f */
    public boolean f6559f = false;

    /* renamed from: g */
    public C1365b[] f6560g;

    /* renamed from: h */
    public byte[] f6561h;

    public C1364a(AssetManager assetManager, Executor executor, InterfaceC1367d interfaceC1367d, String str, File file) {
        this.f6554a = executor;
        this.f6555b = interfaceC1367d;
        this.f6558e = str;
        this.f6557d = file;
        int i7 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i7 <= 33) {
            switch (i7) {
                case 24:
                case 25:
                    bArr = AbstractC1368e.f6578h;
                    break;
                case 26:
                    bArr = AbstractC1368e.f6577g;
                    break;
                case 27:
                    bArr = AbstractC1368e.f6576f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = AbstractC1368e.f6575e;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = AbstractC1368e.f6574d;
                    break;
            }
        }
        this.f6556c = bArr;
    }

    /* renamed from: a */
    public final FileInputStream m3352a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e7) {
            String message = e7.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    /* renamed from: b */
    public final void m3353b(int i7, Serializable serializable) {
        this.f6554a.execute(new RunnableC0655o(this, i7, serializable));
    }
}
