package p137r3;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.i */
/* loaded from: classes.dex */
public final class C1753i extends AbstractC1754j {

    /* renamed from: a */
    public final Matrix f7482a;

    /* renamed from: b */
    public final ArrayList f7483b;

    /* renamed from: c */
    public float f7484c;

    /* renamed from: d */
    public float f7485d;

    /* renamed from: e */
    public float f7486e;

    /* renamed from: f */
    public float f7487f;

    /* renamed from: g */
    public float f7488g;

    /* renamed from: h */
    public float f7489h;

    /* renamed from: i */
    public float f7490i;

    /* renamed from: j */
    public final Matrix f7491j;

    /* renamed from: k */
    public String f7492k;

    public C1753i() {
        this.f7482a = new Matrix();
        this.f7483b = new ArrayList();
        this.f7484c = 0.0f;
        this.f7485d = 0.0f;
        this.f7486e = 0.0f;
        this.f7487f = 1.0f;
        this.f7488g = 1.0f;
        this.f7489h = 0.0f;
        this.f7490i = 0.0f;
        this.f7491j = new Matrix();
        this.f7492k = null;
    }

    @Override // p137r3.AbstractC1754j
    /* renamed from: a */
    public final boolean mo4046a() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f7483b;
            if (i7 >= arrayList.size()) {
                return false;
            }
            if (((AbstractC1754j) arrayList.get(i7)).mo4046a()) {
                return true;
            }
            i7++;
        }
    }

    @Override // p137r3.AbstractC1754j
    /* renamed from: b */
    public final boolean mo4047b(int[] iArr) {
        int i7 = 0;
        boolean zMo4047b = false;
        while (true) {
            ArrayList arrayList = this.f7483b;
            if (i7 >= arrayList.size()) {
                return zMo4047b;
            }
            zMo4047b |= ((AbstractC1754j) arrayList.get(i7)).mo4047b(iArr);
            i7++;
        }
    }

    /* renamed from: c */
    public final void m4048c() {
        Matrix matrix = this.f7491j;
        matrix.reset();
        matrix.postTranslate(-this.f7485d, -this.f7486e);
        matrix.postScale(this.f7487f, this.f7488g);
        matrix.postRotate(this.f7484c, 0.0f, 0.0f);
        matrix.postTranslate(this.f7489h + this.f7485d, this.f7490i + this.f7486e);
    }

    public String getGroupName() {
        return this.f7492k;
    }

    public Matrix getLocalMatrix() {
        return this.f7491j;
    }

    public float getPivotX() {
        return this.f7485d;
    }

    public float getPivotY() {
        return this.f7486e;
    }

    public float getRotation() {
        return this.f7484c;
    }

    public float getScaleX() {
        return this.f7487f;
    }

    public float getScaleY() {
        return this.f7488g;
    }

    public float getTranslateX() {
        return this.f7489h;
    }

    public float getTranslateY() {
        return this.f7490i;
    }

    public void setPivotX(float f7) {
        if (f7 != this.f7485d) {
            this.f7485d = f7;
            m4048c();
        }
    }

    public void setPivotY(float f7) {
        if (f7 != this.f7486e) {
            this.f7486e = f7;
            m4048c();
        }
    }

    public void setRotation(float f7) {
        if (f7 != this.f7484c) {
            this.f7484c = f7;
            m4048c();
        }
    }

    public void setScaleX(float f7) {
        if (f7 != this.f7487f) {
            this.f7487f = f7;
            m4048c();
        }
    }

    public void setScaleY(float f7) {
        if (f7 != this.f7488g) {
            this.f7488g = f7;
            m4048c();
        }
    }

    public void setTranslateX(float f7) {
        if (f7 != this.f7489h) {
            this.f7489h = f7;
            m4048c();
        }
    }

    public void setTranslateY(float f7) {
        if (f7 != this.f7490i) {
            this.f7490i = f7;
            m4048c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1753i(C1753i c1753i, C1659f c1659f) {
        C1751g c1751g;
        this.f7482a = new Matrix();
        this.f7483b = new ArrayList();
        this.f7484c = 0.0f;
        this.f7485d = 0.0f;
        this.f7486e = 0.0f;
        this.f7487f = 1.0f;
        this.f7488g = 1.0f;
        this.f7489h = 0.0f;
        this.f7490i = 0.0f;
        Matrix matrix = new Matrix();
        this.f7491j = matrix;
        this.f7492k = null;
        this.f7484c = c1753i.f7484c;
        this.f7485d = c1753i.f7485d;
        this.f7486e = c1753i.f7486e;
        this.f7487f = c1753i.f7487f;
        this.f7488g = c1753i.f7488g;
        this.f7489h = c1753i.f7489h;
        this.f7490i = c1753i.f7490i;
        String str = c1753i.f7492k;
        this.f7492k = str;
        if (str != null) {
            c1659f.put(str, this);
        }
        matrix.set(c1753i.f7491j);
        ArrayList arrayList = c1753i.f7483b;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            Object obj = arrayList.get(i7);
            if (obj instanceof C1753i) {
                this.f7483b.add(new C1753i((C1753i) obj, c1659f));
            } else {
                if (obj instanceof C1752h) {
                    C1752h c1752h = (C1752h) obj;
                    C1752h c1752h2 = new C1752h(c1752h);
                    c1752h2.f7472e = 0.0f;
                    c1752h2.f7474g = 1.0f;
                    c1752h2.f7475h = 1.0f;
                    c1752h2.f7476i = 0.0f;
                    c1752h2.f7477j = 1.0f;
                    c1752h2.f7478k = 0.0f;
                    c1752h2.f7479l = Paint.Cap.BUTT;
                    c1752h2.f7480m = Paint.Join.MITER;
                    c1752h2.f7481n = 4.0f;
                    c1752h2.f7471d = c1752h.f7471d;
                    c1752h2.f7472e = c1752h.f7472e;
                    c1752h2.f7474g = c1752h.f7474g;
                    c1752h2.f7473f = c1752h.f7473f;
                    c1752h2.f7495c = c1752h.f7495c;
                    c1752h2.f7475h = c1752h.f7475h;
                    c1752h2.f7476i = c1752h.f7476i;
                    c1752h2.f7477j = c1752h.f7477j;
                    c1752h2.f7478k = c1752h.f7478k;
                    c1752h2.f7479l = c1752h.f7479l;
                    c1752h2.f7480m = c1752h.f7480m;
                    c1752h2.f7481n = c1752h.f7481n;
                    c1751g = c1752h2;
                } else if (obj instanceof C1751g) {
                    c1751g = new C1751g((C1751g) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f7483b.add(c1751g);
                Object obj2 = c1751g.f7494b;
                if (obj2 != null) {
                    c1659f.put(obj2, c1751g);
                }
            }
        }
    }
}
