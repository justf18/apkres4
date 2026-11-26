package p039e6;

import java.util.Iterator;
import p007a6.InterfaceC0051a;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e6.b */
/* loaded from: classes.dex */
public class C0756b implements Iterable, InterfaceC0051a {

    /* renamed from: c */
    public final int f4817c;

    /* renamed from: d */
    public final int f4818d;

    /* renamed from: e */
    public final int f4819e;

    public C0756b(int i7, int i8, int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i9 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f4817c = i7;
        this.f4818d = AbstractC1593j.m3752E(i7, i8, i9);
        this.f4819e = i9;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0756b)) {
            return false;
        }
        if (isEmpty() && ((C0756b) obj).isEmpty()) {
            return true;
        }
        C0756b c0756b = (C0756b) obj;
        return this.f4817c == c0756b.f4817c && this.f4818d == c0756b.f4818d && this.f4819e == c0756b.f4819e;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f4817c * 31) + this.f4818d) * 31) + this.f4819e;
    }

    public boolean isEmpty() {
        int i7 = this.f4819e;
        int i8 = this.f4818d;
        int i9 = this.f4817c;
        return i7 > 0 ? i9 > i8 : i9 < i8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0757c(this.f4817c, this.f4818d, this.f4819e);
    }

    public String toString() {
        StringBuilder sb;
        int i7 = this.f4818d;
        int i8 = this.f4817c;
        int i9 = this.f4819e;
        if (i9 > 0) {
            sb = new StringBuilder();
            sb.append(i8);
            sb.append("..");
            sb.append(i7);
            sb.append(" step ");
            sb.append(i9);
        } else {
            sb = new StringBuilder();
            sb.append(i8);
            sb.append(" downTo ");
            sb.append(i7);
            sb.append(" step ");
            sb.append(-i9);
        }
        return sb.toString();
    }
}
