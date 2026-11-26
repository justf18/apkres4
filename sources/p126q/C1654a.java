package p126q;

import java.util.AbstractSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.a */
/* loaded from: classes.dex */
public final class C1654a extends AbstractSet {

    /* renamed from: c */
    public final /* synthetic */ C1659f f7175c;

    public C1654a(C1659f c1659f) {
        this.f7175c = c1659f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1657d(this.f7175c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7175c.f7234e;
    }
}
