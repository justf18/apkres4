package p138r4;

import android.view.View;
import java.util.WeakHashMap;
import p014b4.C0508c;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.f0 */
/* loaded from: classes.dex */
public final class C1771f0 implements InterfaceC1775h0 {

    /* renamed from: c */
    public final /* synthetic */ boolean f7628c;

    /* renamed from: d */
    public final /* synthetic */ boolean f7629d;

    /* renamed from: e */
    public final /* synthetic */ boolean f7630e;

    /* renamed from: f */
    public final /* synthetic */ C0508c f7631f;

    public C1771f0(boolean z6, boolean z7, boolean z8, C0508c c0508c) {
        this.f7628c = z6;
        this.f7629d = z7;
        this.f7630e = z8;
        this.f7631f = c0508c;
    }

    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    public final C1879e2 mo1729c(View view, C1879e2 c1879e2, C1777i0 c1777i0) {
        if (this.f7628c) {
            c1777i0.f7637d = c1879e2.m4255a() + c1777i0.f7637d;
        }
        boolean zM4091l = AbstractC1769e0.m4091l(view);
        if (this.f7629d) {
            if (zM4091l) {
                c1777i0.f7636c = c1879e2.m4256b() + c1777i0.f7636c;
            } else {
                c1777i0.f7634a = c1879e2.m4256b() + c1777i0.f7634a;
            }
        }
        if (this.f7630e) {
            if (zM4091l) {
                c1777i0.f7634a = c1879e2.m4257c() + c1777i0.f7634a;
            } else {
                c1777i0.f7636c = c1879e2.m4257c() + c1777i0.f7636c;
            }
        }
        int i7 = c1777i0.f7634a;
        int i8 = c1777i0.f7635b;
        int i9 = c1777i0.f7636c;
        int i10 = c1777i0.f7637d;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(view, i7, i8, i9, i10);
        this.f7631f.mo1729c(view, c1879e2, c1777i0);
        return c1879e2;
    }
}
