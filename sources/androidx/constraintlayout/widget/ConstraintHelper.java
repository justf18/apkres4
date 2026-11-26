package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p027d2.C0705i;
import p027d2.C0706j;
import p027d2.C0711o;
import p176x1.C2125e;
import p176x1.C2130j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: c */
    public int[] f1234c;

    /* renamed from: d */
    public int f1235d;

    /* renamed from: e */
    public final Context f1236e;

    /* renamed from: f */
    public C2130j f1237f;

    /* renamed from: g */
    public String f1238g;

    /* renamed from: h */
    public String f1239h;

    /* renamed from: i */
    public View[] f1240i;

    /* renamed from: j */
    public final HashMap f1241j;

    public ConstraintHelper(Context context) {
        super(context);
        this.f1234c = new int[32];
        this.f1240i = null;
        this.f1241j = new HashMap();
        this.f1236e = context;
        mo676k(null);
    }

    /* renamed from: b */
    public final void m722b(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (str == null || str.length() == 0 || this.f1236e == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM728i = m728i(strTrim);
        if (iM728i != 0) {
            this.f1241j.put(Integer.valueOf(iM728i), strTrim);
            m723c(iM728i);
        }
    }

    /* renamed from: c */
    public final void m723c(int i7) {
        if (i7 == getId()) {
            return;
        }
        int i8 = this.f1235d + 1;
        int[] iArr = this.f1234c;
        if (i8 > iArr.length) {
            this.f1234c = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1234c;
        int i9 = this.f1235d;
        iArr2[i9] = i7;
        this.f1235d = i9 + 1;
    }

    /* renamed from: d */
    public final void m724d(String str) {
        if (str == null || str.length() == 0 || this.f1236e == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = constraintLayout.getChildAt(i7);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof C0699c) && strTrim.equals(((C0699c) layoutParams).f4364Y) && childAt.getId() != -1) {
                m723c(childAt.getId());
            }
        }
    }

    /* renamed from: e */
    public final void m725e() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m726f((ConstraintLayout) parent);
    }

    /* renamed from: f */
    public final void m726f(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i7 = 0; i7 < this.f1235d; i7++) {
            View viewM732d = constraintLayout.m732d(this.f1234c[i7]);
            if (viewM732d != null) {
                viewM732d.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM732d.setTranslationZ(viewM732d.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1234c, this.f1235d);
    }

    /* renamed from: h */
    public final int m727h(ConstraintLayout constraintLayout, String str) throws Resources.NotFoundException {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f1236e.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = constraintLayout.getChildAt(i7);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m728i(java.lang.String r5) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r1 = 0
            if (r0 == 0) goto L10
            android.view.ViewParent r0 = r4.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r2 = r4.isInEditMode()
            if (r2 == 0) goto L38
            if (r0 == 0) goto L38
            if (r5 == 0) goto L2c
            java.util.HashMap r2 = r0.f1255o
            if (r2 == 0) goto L2c
            boolean r2 = r2.containsKey(r5)
            if (r2 == 0) goto L2c
            java.util.HashMap r2 = r0.f1255o
            java.lang.Object r2 = r2.get(r5)
            goto L2d
        L2c:
            r2 = r1
        L2d:
            boolean r3 = r2 instanceof java.lang.Integer
            if (r3 == 0) goto L38
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            goto L39
        L38:
            r2 = 0
        L39:
            if (r2 != 0) goto L41
            if (r0 == 0) goto L41
            int r2 = r4.m727h(r0, r5)
        L41:
            if (r2 != 0) goto L4d
            java.lang.Class<d2.q> r0 = p027d2.AbstractC0713q.class
            java.lang.reflect.Field r0 = r0.getField(r5)     // Catch: java.lang.Exception -> L4d
            int r2 = r0.getInt(r1)     // Catch: java.lang.Exception -> L4d
        L4d:
            if (r2 != 0) goto L5f
            android.content.Context r0 = r4.f1236e
            android.content.res.Resources r1 = r0.getResources()
            java.lang.String r2 = "id"
            java.lang.String r0 = r0.getPackageName()
            int r2 = r1.getIdentifier(r5, r2, r0)
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.m728i(java.lang.String):int");
    }

    /* renamed from: j */
    public final View[] m729j(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1240i;
        if (viewArr == null || viewArr.length != this.f1235d) {
            this.f1240i = new View[this.f1235d];
        }
        for (int i7 = 0; i7 < this.f1235d; i7++) {
            this.f1240i[i7] = constraintLayout.m732d(this.f1234c[i7]);
        }
        return this.f1240i;
    }

    /* renamed from: k */
    public void mo676k(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1238g = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f1239h = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: l */
    public void mo679l(C0705i c0705i, C2130j c2130j, C0711o c0711o, SparseArray sparseArray) {
        C0706j c0706j = c0705i.f4448e;
        int[] iArr = c0706j.f4498j0;
        int i7 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = c0706j.f4500k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] strArrSplit = c0706j.f4500k0.split(",");
                    getContext();
                    int[] iArrCopyOf = new int[strArrSplit.length];
                    int i8 = 0;
                    for (String str2 : strArrSplit) {
                        int iM728i = m728i(str2.trim());
                        if (iM728i != 0) {
                            iArrCopyOf[i8] = iM728i;
                            i8++;
                        }
                    }
                    if (i8 != strArrSplit.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8);
                    }
                    c0706j.f4498j0 = iArrCopyOf;
                } else {
                    c0706j.f4498j0 = null;
                }
            }
        }
        c2130j.f8681v0 = 0;
        Arrays.fill(c2130j.f8680u0, (Object) null);
        if (c0706j.f4498j0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = c0706j.f4498j0;
            if (i7 >= iArr2.length) {
                return;
            }
            C2125e c2125e = (C2125e) sparseArray.get(iArr2[i7]);
            if (c2125e != null) {
                c2130j.m4744S(c2125e);
            }
            i7++;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        String str = this.f1238g;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f1239h;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }

    /* renamed from: p */
    public void mo690p(C2130j c2130j, SparseArray sparseArray) {
        c2130j.f8681v0 = 0;
        Arrays.fill(c2130j.f8680u0, (Object) null);
        for (int i7 = 0; i7 < this.f1235d; i7++) {
            c2130j.m4744S((C2125e) sparseArray.get(this.f1234c[i7]));
        }
    }

    /* renamed from: q */
    public final void m730q() {
        if (this.f1237f == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof C0699c) {
            ((C0699c) layoutParams).f4399q0 = this.f1237f;
        }
    }

    public void setIds(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        this.f1238g = str;
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1235d = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                m722b(str.substring(i7));
                return;
            } else {
                m722b(str.substring(i7, iIndexOf));
                i7 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f1239h = str;
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1235d = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                m724d(str.substring(i7));
                return;
            } else {
                m724d(str.substring(i7, iIndexOf));
                i7 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1238g = null;
        this.f1235d = 0;
        for (int i7 : iArr) {
            m723c(i7);
        }
    }

    @Override // android.view.View
    public void setTag(int i7, Object obj) {
        super.setTag(i7, obj);
        if (obj == null && this.f1238g == null) {
            m723c(i7);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1234c = new int[32];
        this.f1240i = null;
        this.f1241j = new HashMap();
        this.f1236e = context;
        mo676k(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1234c = new int[32];
        this.f1240i = null;
        this.f1241j = new HashMap();
        this.f1236e = context;
        mo676k(attributeSet);
    }

    /* renamed from: n */
    public void mo683n() {
    }

    /* renamed from: g */
    public void mo682g(ConstraintLayout constraintLayout) {
    }

    /* renamed from: o */
    public void mo684o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    /* renamed from: m */
    public void mo680m(C2125e c2125e, boolean z6) {
    }
}
