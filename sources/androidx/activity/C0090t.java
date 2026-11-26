package androidx.activity;

import java.util.ListIterator;
import p093l5.C1386i;
import p101m5.C1443i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.t */
/* loaded from: classes.dex */
public final class C0090t extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f182c;

    /* renamed from: d */
    public final /* synthetic */ C0061a0 f183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0090t(C0061a0 c0061a0, int i7) {
        super(0);
        this.f182c = i7;
        this.f183d = c0061a0;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        Object objPrevious;
        switch (this.f182c) {
            case 0:
                this.f183d.m136b();
                break;
            case 1:
                C0061a0 c0061a0 = this.f183d;
                C1443i c1443i = c0061a0.f123b;
                ListIterator listIterator = c1443i.listIterator(c1443i.mo3463a());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((AbstractC0078r) objPrevious).isEnabled()) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                AbstractC0078r abstractC0078r = (AbstractC0078r) objPrevious;
                c0061a0.f124c = null;
                if (abstractC0078r != null) {
                    abstractC0078r.handleOnBackCancelled();
                }
                break;
            default:
                this.f183d.m136b();
                break;
        }
        return C1386i.f6605a;
    }
}
