package p025d0;

import java.util.Map;
import p007a6.InterfaceC0051a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.a */
/* loaded from: classes.dex */
public class C0671a implements Map.Entry, InterfaceC0051a {

    /* renamed from: c */
    public final Object f4295c;

    /* renamed from: d */
    public final Object f4296d;

    public C0671a(Object obj, Object obj2) {
        this.f4295c = obj;
        this.f4296d = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && AbstractC2326h.m5095a(entry.getKey(), this.f4295c) && AbstractC2326h.m5095a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4295c;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f4296d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f4295c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4295c);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
