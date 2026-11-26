package p006a5;

import android.graphics.Paint;
import android.graphics.Path;
import p090l2.AbstractC1351a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a5.a */
/* loaded from: classes.dex */
public final class C0050a {

    /* renamed from: i */
    public static final int[] f99i = new int[3];

    /* renamed from: j */
    public static final float[] f100j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f101k = new int[4];

    /* renamed from: l */
    public static final float[] f102l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a */
    public final Paint f103a;

    /* renamed from: b */
    public final Paint f104b;

    /* renamed from: c */
    public final Paint f105c;

    /* renamed from: d */
    public int f106d;

    /* renamed from: e */
    public int f107e;

    /* renamed from: f */
    public int f108f;

    /* renamed from: g */
    public final Path f109g = new Path();

    /* renamed from: h */
    public final Paint f110h;

    public C0050a() {
        Paint paint = new Paint();
        this.f110h = paint;
        this.f103a = new Paint();
        m126a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f104b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f105c = new Paint(paint2);
    }

    /* renamed from: a */
    public final void m126a(int i7) {
        this.f106d = AbstractC1351a.m3329e(i7, 68);
        this.f107e = AbstractC1351a.m3329e(i7, 20);
        this.f108f = AbstractC1351a.m3329e(i7, 0);
        this.f103a.setColor(this.f106d);
    }
}
