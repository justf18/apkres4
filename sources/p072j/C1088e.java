package p072j;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.sekolah.cbt.R;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.e */
/* loaded from: classes.dex */
public final class C1088e extends ContextWrapper {

    /* renamed from: f */
    public static Configuration f5783f;

    /* renamed from: a */
    public int f5784a;

    /* renamed from: b */
    public Resources.Theme f5785b;

    /* renamed from: c */
    public LayoutInflater f5786c;

    /* renamed from: d */
    public Configuration f5787d;

    /* renamed from: e */
    public Resources f5788e;

    public C1088e(Context context, int i7) {
        super(context);
        this.f5784a = i7;
    }

    /* renamed from: a */
    public final void m2956a(Configuration configuration) {
        if (this.f5788e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f5787d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f5787d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final void m2957b() {
        if (this.f5785b == null) {
            this.f5785b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f5785b.setTo(theme);
            }
        }
        this.f5785b.applyStyle(this.f5784a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.res.Resources getResources() {
        /*
            r3 = this;
            android.content.res.Resources r0 = r3.f5788e
            if (r0 != 0) goto L38
            android.content.res.Configuration r0 = r3.f5787d
            if (r0 == 0) goto L32
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L25
            android.content.res.Configuration r1 = p072j.C1088e.f5783f
            if (r1 != 0) goto L1c
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            p072j.C1088e.f5783f = r1
        L1c:
            android.content.res.Configuration r1 = p072j.C1088e.f5783f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L25
            goto L32
        L25:
            android.content.res.Configuration r0 = r3.f5787d
            android.content.Context r0 = p072j.AbstractC1087d.m2955a(r3, r0)
            android.content.res.Resources r0 = r0.getResources()
            r3.f5788e = r0
            goto L38
        L32:
            android.content.res.Resources r0 = super.getResources()
            r3.f5788e = r0
        L38:
            android.content.res.Resources r0 = r3.f5788e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p072j.C1088e.getResources():android.content.res.Resources");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f5786c == null) {
            this.f5786c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f5786c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f5785b;
        if (theme != null) {
            return theme;
        }
        if (this.f5784a == 0) {
            this.f5784a = R.style.Theme_AppCompat_Light;
        }
        m2957b();
        return this.f5785b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i7) {
        if (this.f5784a != i7) {
            this.f5784a = i7;
            m2957b();
        }
    }
}
