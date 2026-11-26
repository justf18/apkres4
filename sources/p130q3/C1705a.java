package p130q3;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0245y;
import java.util.ArrayList;
import p091l3.C1372i;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.a */
/* loaded from: classes.dex */
public final class C1705a extends AbstractC1714j {

    /* renamed from: A */
    public int f7330A;

    /* renamed from: y */
    public ArrayList f7333y = new ArrayList();

    /* renamed from: z */
    public boolean f7334z = true;

    /* renamed from: B */
    public boolean f7331B = false;

    /* renamed from: C */
    public int f7332C = 0;

    public C1705a() {
        m3978I(1);
        m3975F(new C1711g(2));
        m3975F(new C1709e());
        m3975F(new C1711g(1));
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: A */
    public final void mo3971A(C1372i c1372i) {
        super.mo3971A(c1372i);
        this.f7332C |= 4;
        if (this.f7333y != null) {
            for (int i7 = 0; i7 < this.f7333y.size(); i7++) {
                ((AbstractC1714j) this.f7333y.get(i7)).mo3971A(c1372i);
            }
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: B */
    public final void mo3972B() {
        this.f7332C |= 2;
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3972B();
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: C */
    public final void mo3973C(long j7) {
        this.f7363d = j7;
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: E */
    public final String mo3974E(String str) {
        String strMo3974E = super.mo3974E(str);
        for (int i7 = 0; i7 < this.f7333y.size(); i7++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMo3974E);
            sb.append("\n");
            sb.append(((AbstractC1714j) this.f7333y.get(i7)).mo3974E(str + "  "));
            strMo3974E = sb.toString();
        }
        return strMo3974E;
    }

    /* renamed from: F */
    public final void m3975F(AbstractC1714j abstractC1714j) {
        this.f7333y.add(abstractC1714j);
        abstractC1714j.f7370k = this;
        long j7 = this.f7364e;
        if (j7 >= 0) {
            abstractC1714j.mo3987x(j7);
        }
        if ((this.f7332C & 1) != 0) {
            abstractC1714j.mo3989z(this.f7365f);
        }
        if ((this.f7332C & 2) != 0) {
            abstractC1714j.mo3972B();
        }
        if ((this.f7332C & 4) != 0) {
            abstractC1714j.mo3971A(this.f7380u);
        }
        if ((this.f7332C & 8) != 0) {
            abstractC1714j.mo3988y(null);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void mo3987x(long j7) {
        ArrayList arrayList;
        this.f7364e = j7;
        if (j7 < 0 || (arrayList = this.f7333y) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3987x(j7);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void mo3989z(TimeInterpolator timeInterpolator) {
        this.f7332C |= 1;
        ArrayList arrayList = this.f7333y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((AbstractC1714j) this.f7333y.get(i7)).mo3989z(timeInterpolator);
            }
        }
        this.f7365f = timeInterpolator;
    }

    /* renamed from: I */
    public final void m3978I(int i7) {
        if (i7 == 0) {
            this.f7334z = true;
        } else {
            if (i7 != 1) {
                throw new AndroidRuntimeException(AbstractC0068h.m148h(i7, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f7334z = false;
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: c */
    public final void mo3979c(C1720p c1720p) {
        View view = c1720p.f7392b;
        if (m4013r(view)) {
            ArrayList arrayList = this.f7333y;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                AbstractC1714j abstractC1714j = (AbstractC1714j) obj;
                if (abstractC1714j.m4013r(view)) {
                    abstractC1714j.mo3979c(c1720p);
                    c1720p.f7393c.add(abstractC1714j);
                }
            }
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: e */
    public final void mo3980e(C1720p c1720p) {
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3980e(c1720p);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: f */
    public final void mo3981f(C1720p c1720p) {
        View view = c1720p.f7392b;
        if (m4013r(view)) {
            ArrayList arrayList = this.f7333y;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                AbstractC1714j abstractC1714j = (AbstractC1714j) obj;
                if (abstractC1714j.m4013r(view)) {
                    abstractC1714j.mo3981f(c1720p);
                    c1720p.f7393c.add(abstractC1714j);
                }
            }
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: i */
    public final AbstractC1714j clone() {
        C1705a c1705a = (C1705a) super.clone();
        c1705a.f7333y = new ArrayList();
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC1714j abstractC1714jClone = ((AbstractC1714j) this.f7333y.get(i7)).clone();
            c1705a.f7333y.add(abstractC1714jClone);
            abstractC1714jClone.f7370k = c1705a;
        }
        return c1705a;
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: k */
    public final void mo3983k(ViewGroup viewGroup, C0245y c0245y, C0245y c0245y2, ArrayList arrayList, ArrayList arrayList2) {
        long j7 = this.f7363d;
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC1714j abstractC1714j = (AbstractC1714j) this.f7333y.get(i7);
            if (j7 > 0 && (this.f7334z || i7 == 0)) {
                long j8 = abstractC1714j.f7363d;
                if (j8 > 0) {
                    abstractC1714j.mo3973C(j8 + j7);
                } else {
                    abstractC1714j.mo3973C(j7);
                }
            }
            abstractC1714j.mo3983k(viewGroup, c0245y, c0245y2, arrayList, arrayList2);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: t */
    public final void mo3984t(View view) {
        super.mo3984t(view);
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3984t(view);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: v */
    public final void mo3985v(View view) {
        super.mo3985v(view);
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3985v(view);
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: w */
    public final void mo3986w() {
        if (this.f7333y.isEmpty()) {
            m4005D();
            m4010l();
            return;
        }
        C1710f c1710f = new C1710f();
        c1710f.f7351b = this;
        ArrayList arrayList = this.f7333y;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC1714j) obj).m4006a(c1710f);
        }
        this.f7330A = this.f7333y.size();
        if (this.f7334z) {
            ArrayList arrayList2 = this.f7333y;
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ((AbstractC1714j) obj2).mo3986w();
            }
            return;
        }
        for (int i9 = 1; i9 < this.f7333y.size(); i9++) {
            ((AbstractC1714j) this.f7333y.get(i9 - 1)).m4006a(new C1710f(1, (AbstractC1714j) this.f7333y.get(i9)));
        }
        AbstractC1714j abstractC1714j = (AbstractC1714j) this.f7333y.get(0);
        if (abstractC1714j != null) {
            abstractC1714j.mo3986w();
        }
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: y */
    public final void mo3988y(AbstractC1593j abstractC1593j) {
        this.f7332C |= 8;
        int size = this.f7333y.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC1714j) this.f7333y.get(i7)).mo3988y(abstractC1593j);
        }
    }
}
