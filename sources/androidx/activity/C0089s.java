package androidx.activity;

import java.util.ListIterator;
import p093l5.C1386i;
import p101m5.C1443i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.s */
/* loaded from: classes.dex */
public final class C0089s extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f180c;

    /* renamed from: d */
    public final /* synthetic */ C0061a0 f181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0089s(C0061a0 c0061a0, int i7) {
        super(1);
        this.f180c = i7;
        this.f181d = c0061a0;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        switch (this.f180c) {
            case 0:
                C0062b c0062b = (C0062b) obj;
                AbstractC2326h.m5099e("backEvent", c0062b);
                C0061a0 c0061a0 = this.f181d;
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
                c0061a0.f124c = abstractC0078r;
                if (abstractC0078r != null) {
                    abstractC0078r.handleOnBackStarted(c0062b);
                }
                break;
            default:
                C0062b c0062b2 = (C0062b) obj;
                AbstractC2326h.m5099e("backEvent", c0062b2);
                C1443i c1443i2 = this.f181d.f123b;
                ListIterator listIterator2 = c1443i2.listIterator(c1443i2.mo3463a());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        objPrevious2 = listIterator2.previous();
                        if (((AbstractC0078r) objPrevious2).isEnabled()) {
                        }
                    } else {
                        objPrevious2 = null;
                    }
                }
                AbstractC0078r abstractC0078r2 = (AbstractC0078r) objPrevious2;
                if (abstractC0078r2 != null) {
                    abstractC0078r2.handleOnBackProgressed(c0062b2);
                }
                break;
        }
        return C1386i.f6605a;
    }
}
