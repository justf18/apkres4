package androidx.compose.p008ui.platform;

import p086k6.C1202a;
import p126q.C1660g;
import p139r5.AbstractC1797c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.f0 */
/* loaded from: classes.dex */
public final class C0130f0 extends AbstractC1797c {

    /* renamed from: f */
    public AndroidComposeViewAccessibilityDelegateCompat f764f;

    /* renamed from: g */
    public C1660g f765g;

    /* renamed from: h */
    public C1202a f766h;

    /* renamed from: i */
    public /* synthetic */ Object f767i;

    /* renamed from: j */
    public final /* synthetic */ AndroidComposeViewAccessibilityDelegateCompat f768j;

    /* renamed from: k */
    public int f769k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0130f0(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, AbstractC1797c abstractC1797c) {
        super(abstractC1797c);
        this.f768j = androidComposeViewAccessibilityDelegateCompat;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        this.f767i = obj;
        this.f769k |= Integer.MIN_VALUE;
        return this.f768j.m335o(this);
    }
}
