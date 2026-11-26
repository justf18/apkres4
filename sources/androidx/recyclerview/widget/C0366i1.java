package androidx.recyclerview.widget;

import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.i1 */
/* loaded from: classes.dex */
public final class C0366i1 {

    /* renamed from: a */
    public int f2014a;

    /* renamed from: b */
    public int f2015b;

    /* renamed from: c */
    public boolean f2016c;

    /* renamed from: d */
    public boolean f2017d;

    /* renamed from: e */
    public boolean f2018e;

    /* renamed from: f */
    public int[] f2019f;

    /* renamed from: g */
    public final /* synthetic */ StaggeredGridLayoutManager f2020g;

    public C0366i1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f2020g = staggeredGridLayoutManager;
        m1300a();
    }

    /* renamed from: a */
    public final void m1300a() {
        this.f2014a = -1;
        this.f2015b = Integer.MIN_VALUE;
        this.f2016c = false;
        this.f2017d = false;
        this.f2018e = false;
        int[] iArr = this.f2019f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
