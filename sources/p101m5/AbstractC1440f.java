package p101m5;

import java.util.AbstractList;
import java.util.List;
import p007a6.InterfaceC0053c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.f */
/* loaded from: classes.dex */
public abstract class AbstractC1440f extends AbstractList implements List, InterfaceC0053c {
    /* renamed from: a */
    public abstract int mo3463a();

    /* renamed from: b */
    public abstract Object mo3464b(int i7);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i7) {
        return mo3464b(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo3463a();
    }
}
