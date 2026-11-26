package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.b1 */
/* loaded from: classes.dex */
public final class C0345b1 {

    /* renamed from: a */
    public int f1950a;

    /* renamed from: b */
    public int f1951b;

    /* renamed from: c */
    public int f1952c;

    /* renamed from: d */
    public int f1953d;

    /* renamed from: e */
    public int f1954e;

    /* renamed from: f */
    public boolean f1955f;

    /* renamed from: g */
    public boolean f1956g;

    /* renamed from: h */
    public boolean f1957h;

    /* renamed from: i */
    public boolean f1958i;

    /* renamed from: j */
    public boolean f1959j;

    /* renamed from: k */
    public boolean f1960k;

    /* renamed from: l */
    public int f1961l;

    /* renamed from: m */
    public long f1962m;

    /* renamed from: n */
    public int f1963n;

    /* renamed from: a */
    public final void m1259a(int i7) {
        if ((this.f1953d & i7) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i7) + " but it is " + Integer.toBinaryString(this.f1953d));
    }

    /* renamed from: b */
    public final int m1260b() {
        return this.f1956g ? this.f1951b - this.f1952c : this.f1954e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f1950a + ", mData=null, mItemCount=" + this.f1954e + ", mIsMeasuring=" + this.f1958i + ", mPreviousLayoutItemCount=" + this.f1951b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1952c + ", mStructureChanged=" + this.f1955f + ", mInPreLayout=" + this.f1956g + ", mRunSimpleAnimations=" + this.f1959j + ", mRunPredictiveAnimations=" + this.f1960k + '}';
    }
}
