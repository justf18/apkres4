package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p015b5.C0525f;
import p121p1.AbstractC1593j;
import p126q.C1660g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.l */
/* loaded from: classes.dex */
public final class C0232l {

    /* renamed from: j */
    public static final Object f1420j = new Object();

    /* renamed from: k */
    public static volatile C0232l f1421k;

    /* renamed from: a */
    public final ReentrantReadWriteLock f1422a;

    /* renamed from: b */
    public final C1660g f1423b;

    /* renamed from: c */
    public volatile int f1424c;

    /* renamed from: d */
    public final Handler f1425d;

    /* renamed from: e */
    public final C0226f f1426e;

    /* renamed from: f */
    public final InterfaceC0231k f1427f;

    /* renamed from: g */
    public final C0525f f1428g;

    /* renamed from: h */
    public final int f1429h;

    /* renamed from: i */
    public final C0222d f1430i;

    public C0232l(C0243w c0243w) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1422a = reentrantReadWriteLock;
        this.f1424c = 3;
        InterfaceC0231k interfaceC0231k = (InterfaceC0231k) c0243w.f1415b;
        this.f1427f = interfaceC0231k;
        int i7 = c0243w.f1414a;
        this.f1429h = i7;
        this.f1430i = (C0222d) c0243w.f1416c;
        this.f1425d = new Handler(Looper.getMainLooper());
        this.f1423b = new C1660g(0);
        this.f1428g = new C0525f(2);
        C0226f c0226f = new C0226f(this);
        this.f1426e = c0226f;
        reentrantReadWriteLock.writeLock().lock();
        if (i7 == 0) {
            try {
                this.f1424c = 0;
            } catch (Throwable th) {
                this.f1422a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m829b() == 0) {
            try {
                interfaceC0231k.mo827a(new C0224e(c0226f));
            } catch (Throwable th2) {
                m831d(th2);
            }
        }
    }

    /* renamed from: a */
    public static C0232l m828a() {
        C0232l c0232l;
        synchronized (f1420j) {
            try {
                c0232l = f1421k;
                if (!(c0232l != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c0232l;
    }

    /* renamed from: b */
    public final int m829b() {
        this.f1422a.readLock().lock();
        try {
            return this.f1424c;
        } finally {
            this.f1422a.readLock().unlock();
        }
    }

    /* renamed from: c */
    public final void m830c() {
        if (!(this.f1429h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m829b() == 1) {
            return;
        }
        this.f1422a.writeLock().lock();
        try {
            if (this.f1424c == 0) {
                return;
            }
            this.f1424c = 0;
            this.f1422a.writeLock().unlock();
            C0226f c0226f = this.f1426e;
            C0232l c0232l = c0226f.f1411a;
            try {
                c0232l.f1427f.mo827a(new C0224e(c0226f));
            } catch (Throwable th) {
                c0232l.m831d(th);
            }
        } finally {
            this.f1422a.writeLock().unlock();
        }
    }

    /* renamed from: d */
    public final void m831d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1422a.writeLock().lock();
        try {
            this.f1424c = 2;
            arrayList.addAll(this.f1423b);
            this.f1423b.clear();
            this.f1422a.writeLock().unlock();
            this.f1425d.post(new RunnableC0230j(arrayList, this.f1424c, th));
        } catch (Throwable th2) {
            this.f1422a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f A[Catch: all -> 0x0082, TRY_ENTER, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1 A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #1 {all -> 0x00f7, blocks: (B:59:0x00c1, B:62:0x00c9, B:65:0x00d0, B:44:0x0085), top: B:96:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence m832e(java.lang.CharSequence r11, int r12, int r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C0232l.m832e(java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    /* renamed from: f */
    public final void m833f(AbstractC0229i abstractC0229i) {
        AbstractC1593j.m3777k("initCallback cannot be null", abstractC0229i);
        this.f1422a.writeLock().lock();
        try {
            if (this.f1424c == 1 || this.f1424c == 2) {
                this.f1425d.post(new RunnableC0230j(Arrays.asList(abstractC0229i), this.f1424c, (Throwable) null));
            } else {
                this.f1423b.add(abstractC0229i);
            }
            this.f1422a.writeLock().unlock();
        } catch (Throwable th) {
            this.f1422a.writeLock().unlock();
            throw th;
        }
    }
}
