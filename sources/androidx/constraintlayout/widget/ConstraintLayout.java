package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import okhttp3.internal.http2.Http2Connection;
import org.xmlpull.v1.XmlPullParserException;
import p027d2.AbstractC0712p;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p027d2.C0700d;
import p027d2.C0701e;
import p027d2.C0702f;
import p027d2.C0703g;
import p027d2.C0710n;
import p027d2.C0716t;
import p164v1.C2026c;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.C2129i;
import p176x1.C2130j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: t */
    public static C0716t f1242t;

    /* renamed from: c */
    public final SparseArray f1243c;

    /* renamed from: d */
    public final ArrayList f1244d;

    /* renamed from: e */
    public final C2126f f1245e;

    /* renamed from: f */
    public int f1246f;

    /* renamed from: g */
    public int f1247g;

    /* renamed from: h */
    public int f1248h;

    /* renamed from: i */
    public int f1249i;

    /* renamed from: j */
    public boolean f1250j;

    /* renamed from: k */
    public int f1251k;

    /* renamed from: l */
    public C0710n f1252l;

    /* renamed from: m */
    public C0703g f1253m;

    /* renamed from: n */
    public int f1254n;

    /* renamed from: o */
    public HashMap f1255o;

    /* renamed from: p */
    public final SparseArray f1256p;

    /* renamed from: q */
    public final C0700d f1257q;

    /* renamed from: r */
    public int f1258r;

    /* renamed from: s */
    public int f1259s;

    public ConstraintLayout(Context context) throws XmlPullParserException, IOException, NumberFormatException {
        super(context);
        this.f1243c = new SparseArray();
        this.f1244d = new ArrayList(4);
        this.f1245e = new C2126f();
        this.f1246f = 0;
        this.f1247g = 0;
        this.f1248h = Integer.MAX_VALUE;
        this.f1249i = Integer.MAX_VALUE;
        this.f1250j = true;
        this.f1251k = 257;
        this.f1252l = null;
        this.f1253m = null;
        this.f1254n = -1;
        this.f1255o = new HashMap();
        this.f1256p = new SparseArray();
        this.f1257q = new C0700d(this, this);
        this.f1258r = 0;
        this.f1259s = 0;
        m734f(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C0716t getSharedValues() {
        if (f1242t == null) {
            C0716t c0716t = new C0716t();
            new SparseIntArray();
            c0716t.f4607a = new HashMap();
            f1242t = c0716t;
        }
        return f1242t;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x02cf -> B:164:0x02d0). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m731c(boolean r21, android.view.View r22, p176x1.C2125e r23, p027d2.C0699c r24, android.util.SparseArray r25) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m731c(boolean, android.view.View, x1.e, d2.c, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0699c;
    }

    /* renamed from: d */
    public final View m732d(int i7) {
        return (View) this.f1243c.get(i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f1244d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                ((ConstraintHelper) arrayList.get(i7)).mo684o(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i9 = Integer.parseInt(strArrSplit[0]);
                        int i10 = Integer.parseInt(strArrSplit[1]);
                        int i11 = Integer.parseInt(strArrSplit[2]);
                        int i12 = (int) ((i9 / 1080.0f) * width);
                        int i13 = (int) ((i10 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f7 = i12;
                        float f8 = i13;
                        float f9 = i12 + ((int) ((i11 / 1080.0f) * width));
                        canvas.drawLine(f7, f8, f9, f8, paint);
                        float f10 = i13 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f9, f8, f9, f10, paint);
                        canvas.drawLine(f9, f10, f7, f10, paint);
                        canvas.drawLine(f7, f10, f7, f8, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f7, f8, f9, f10, paint);
                        canvas.drawLine(f7, f10, f9, f8, paint);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public final C2125e m733e(View view) {
        if (view == this) {
            return this.f1245e;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C0699c) {
            return ((C0699c) view.getLayoutParams()).f4399q0;
        }
        view.setLayoutParams(new C0699c(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C0699c) {
            return ((C0699c) view.getLayoutParams()).f4399q0;
        }
        return null;
    }

    /* renamed from: f */
    public final void m734f(AttributeSet attributeSet, int i7) throws XmlPullParserException, IOException, NumberFormatException {
        C2126f c2126f = this.f1245e;
        c2126f.f8578h0 = this;
        C0700d c0700d = this.f1257q;
        c2126f.f8629y0 = c0700d;
        c2126f.f8627w0.f9002f = c0700d;
        this.f1243c.put(getId(), this);
        this.f1252l = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c, i7, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == 16) {
                    this.f1246f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1246f);
                } else if (index == 17) {
                    this.f1247g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1247g);
                } else if (index == 14) {
                    this.f1248h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1248h);
                } else if (index == 15) {
                    this.f1249i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1249i);
                } else if (index == 113) {
                    this.f1251k = typedArrayObtainStyledAttributes.getInt(index, this.f1251k);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo697l(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1253m = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0710n c0710n = new C0710n();
                        this.f1252l = c0710n;
                        c0710n.m2281j(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1252l = null;
                    }
                    this.f1254n = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c2126f.f8616H0 = this.f1251k;
        C2026c.f8033p = c2126f.m4732X(512);
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f1250j = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0699c();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0699c(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f1249i;
    }

    public int getMaxWidth() {
        return this.f1248h;
    }

    public int getMinHeight() {
        return this.f1247g;
    }

    public int getMinWidth() {
        return this.f1246f;
    }

    public int getOptimizationLevel() {
        return this.f1245e.f8616H0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C2126f c2126f = this.f1245e;
        if (c2126f.f8581j == null) {
            int id2 = getId();
            if (id2 != -1) {
                c2126f.f8581j = getContext().getResources().getResourceEntryName(id2);
            } else {
                c2126f.f8581j = "parent";
            }
        }
        if (c2126f.f8584k0 == null) {
            c2126f.f8584k0 = c2126f.f8581j;
        }
        ArrayList arrayList = c2126f.f8625u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C2125e c2125e = (C2125e) obj;
            View view = c2125e.f8578h0;
            if (view != null) {
                if (c2125e.f8581j == null && (id = view.getId()) != -1) {
                    c2125e.f8581j = getContext().getResources().getResourceEntryName(id);
                }
                if (c2125e.f8584k0 == null) {
                    c2125e.f8584k0 = c2125e.f8581j;
                }
            }
        }
        c2126f.mo4717o(sb);
        return sb.toString();
    }

    /* renamed from: k */
    public final boolean m735k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    /* renamed from: l */
    public void mo697l(int i7) throws XmlPullParserException, Resources.NotFoundException, IOException {
        String str;
        Context context = getContext();
        C0703g c0703g = new C0703g();
        c0703g.f4427a = -1;
        c0703g.f4428b = -1;
        c0703g.f4430d = new SparseArray();
        c0703g.f4431e = new SparseArray();
        c0703g.f4429c = this;
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            C0701e c0701e = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c0703g.m2249c(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                c0701e = new C0701e(context, xml);
                                ((SparseArray) c0703g.f4430d).put(c0701e.f4417a, c0701e);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C0702f c0702f = new C0702f(context, xml);
                                if (c0701e != null) {
                                    c0701e.f4418b.add(c0702f);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
        this.f1253m = c0703g;
    }

    /* renamed from: m */
    public final void m736m(int i7, int i8, int i9, int i10, boolean z6, boolean z7) {
        C0700d c0700d = this.f1257q;
        int i11 = c0700d.f4413e;
        int iResolveSizeAndState = View.resolveSizeAndState(i9 + c0700d.f4412d, i7, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i10 + i11, i8, 0) & 16777215;
        int iMin = Math.min(this.f1248h, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f1249i, iResolveSizeAndState2);
        if (z6) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z7) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01db  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m737n(p176x1.C2126f r29, int r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 1916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m737n(x1.f, int, int, int):void");
    }

    /* renamed from: o */
    public final void m738o(C2125e c2125e, C0699c c0699c, SparseArray sparseArray, int i7, int i8) {
        View view = (View) this.f1243c.get(i7);
        C2125e c2125e2 = (C2125e) sparseArray.get(i7);
        if (c2125e2 == null || view == null || !(view.getLayoutParams() instanceof C0699c)) {
            return;
        }
        c0699c.f4371c0 = true;
        if (i8 == 6) {
            C0699c c0699c2 = (C0699c) view.getLayoutParams();
            c0699c2.f4371c0 = true;
            c0699c2.f4399q0.f8541E = true;
        }
        c2125e.mo4712j(6).m4677b(c2125e2.mo4712j(i8), c0699c.f4343D, c0699c.f4342C, true);
        c2125e.f8541E = true;
        c2125e.mo4712j(3).m4685j();
        c2125e.mo4712j(5).m4685j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C0699c c0699c = (C0699c) childAt.getLayoutParams();
            C2125e c2125e = c0699c.f4399q0;
            if ((childAt.getVisibility() != 8 || c0699c.f4373d0 || c0699c.f4375e0 || zIsInEditMode) && !c0699c.f4377f0) {
                int iM4719s = c2125e.m4719s();
                int iM4720t = c2125e.m4720t();
                int iM4718r = c2125e.m4718r() + iM4719s;
                int iM4714l = c2125e.m4714l() + iM4720t;
                childAt.layout(iM4719s, iM4720t, iM4718r, iM4714l);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM4719s, iM4720t, iM4718r, iM4714l);
                }
            }
        }
        ArrayList arrayList = this.f1244d;
        int size = arrayList.size();
        if (size > 0) {
            for (int i12 = 0; i12 < size; i12++) {
                ((ConstraintHelper) arrayList.get(i12)).mo683n();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i8) {
        boolean z6;
        String str;
        int iM727h;
        C2125e c2125e;
        if (this.f1258r == i7) {
            int i9 = this.f1259s;
        }
        int i10 = 0;
        if (!this.f1250j) {
            int childCount = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    break;
                }
                if (getChildAt(i11).isLayoutRequested()) {
                    this.f1250j = true;
                    break;
                }
                i11++;
            }
        }
        this.f1258r = i7;
        this.f1259s = i8;
        boolean zM735k = m735k();
        C2126f c2126f = this.f1245e;
        c2126f.f8630z0 = zM735k;
        if (this.f1250j) {
            this.f1250j = false;
            int childCount2 = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount2) {
                    z6 = false;
                    break;
                } else {
                    if (getChildAt(i12).isLayoutRequested()) {
                        z6 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (z6) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i13 = 0; i13 < childCount3; i13++) {
                    C2125e c2125eM733e = m733e(getChildAt(i13));
                    if (c2125eM733e != null) {
                        c2125eM733e.mo4693D();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i14 = 0; i14 < childCount3; i14++) {
                        View childAt = getChildAt(i14);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) this.f1243c.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                if (viewFindViewById == this) {
                                    c2125e = c2126f;
                                    c2125e.f8584k0 = resourceName;
                                } else {
                                    c2125e = viewFindViewById == null ? null : ((C0699c) viewFindViewById.getLayoutParams()).f4399q0;
                                    c2125e.f8584k0 = resourceName;
                                }
                            } else {
                                c2125e = c2126f;
                                c2125e.f8584k0 = resourceName;
                            }
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f1254n != -1) {
                    for (int i15 = 0; i15 < childCount3; i15++) {
                        View childAt2 = getChildAt(i15);
                        if (childAt2.getId() == this.f1254n && (childAt2 instanceof Constraints)) {
                            this.f1252l = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                C0710n c0710n = this.f1252l;
                if (c0710n != null) {
                    c0710n.m2277c(this);
                }
                c2126f.f8625u0.clear();
                ArrayList arrayList = this.f1244d;
                int size = arrayList.size();
                if (size > 0) {
                    int i16 = 0;
                    while (i16 < size) {
                        ConstraintHelper constraintHelper = (ConstraintHelper) arrayList.get(i16);
                        HashMap map = constraintHelper.f1241j;
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f1238g);
                        }
                        C2130j c2130j = constraintHelper.f1237f;
                        if (c2130j != null) {
                            c2130j.f8681v0 = i10;
                            Arrays.fill(c2130j.f8680u0, obj);
                            for (int i17 = i10; i17 < constraintHelper.f1235d; i17++) {
                                int i18 = constraintHelper.f1234c[i17];
                                View viewM732d = m732d(i18);
                                if (viewM732d == null && (iM727h = constraintHelper.m727h(this, (str = (String) map.get(Integer.valueOf(i18))))) != 0) {
                                    constraintHelper.f1234c[i17] = iM727h;
                                    map.put(Integer.valueOf(iM727h), str);
                                    viewM732d = m732d(iM727h);
                                }
                                View view = viewM732d;
                                if (view != null) {
                                    constraintHelper.f1237f.m4744S(m733e(view));
                                }
                            }
                            constraintHelper.f1237f.mo4746U();
                        }
                        i16++;
                        i10 = 0;
                        obj = null;
                    }
                }
                for (int i19 = 0; i19 < childCount3; i19++) {
                    View childAt3 = getChildAt(i19);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f1262c == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f1264e);
                        }
                        View viewFindViewById2 = findViewById(placeholder.f1262c);
                        placeholder.f1263d = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((C0699c) viewFindViewById2.getLayoutParams()).f4377f0 = true;
                            placeholder.f1263d.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                SparseArray sparseArray = this.f1256p;
                sparseArray.clear();
                sparseArray.put(0, c2126f);
                sparseArray.put(getId(), c2126f);
                for (int i20 = 0; i20 < childCount3; i20++) {
                    View childAt4 = getChildAt(i20);
                    sparseArray.put(childAt4.getId(), m733e(childAt4));
                }
                for (int i21 = 0; i21 < childCount3; i21++) {
                    View childAt5 = getChildAt(i21);
                    C2125e c2125eM733e2 = m733e(childAt5);
                    if (c2125eM733e2 != null) {
                        C0699c c0699c = (C0699c) childAt5.getLayoutParams();
                        c2126f.f8625u0.add(c2125eM733e2);
                        C2125e c2125e2 = c2125eM733e2.f8558V;
                        if (c2125e2 != null) {
                            ((C2126f) c2125e2).f8625u0.remove(c2125eM733e2);
                            c2125eM733e2.mo4693D();
                        }
                        c2125eM733e2.f8558V = c2126f;
                        m731c(zIsInEditMode, childAt5, c2125eM733e2, c0699c, sparseArray);
                    }
                }
            }
            if (z6) {
                c2126f.f8626v0.m868X(c2126f);
            }
        }
        m737n(c2126f, this.f1251k, i7, i8);
        m736m(i7, i8, c2126f.m4718r(), c2126f.m4714l(), c2126f.f8617I0, c2126f.f8618J0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C2125e c2125eM733e = m733e(view);
        if ((view instanceof Guideline) && !(c2125eM733e instanceof C2129i)) {
            C0699c c0699c = (C0699c) view.getLayoutParams();
            C2129i c2129i = new C2129i();
            c0699c.f4399q0 = c2129i;
            c0699c.f4373d0 = true;
            c2129i.m4743T(c0699c.f4361V);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m730q();
            ((C0699c) view.getLayoutParams()).f4375e0 = true;
            ArrayList arrayList = this.f1244d;
            if (!arrayList.contains(constraintHelper)) {
                arrayList.add(constraintHelper);
            }
        }
        this.f1243c.put(view.getId(), view);
        this.f1250j = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1243c.remove(view.getId());
        C2125e c2125eM733e = m733e(view);
        this.f1245e.f8625u0.remove(c2125eM733e);
        c2125eM733e.mo4693D();
        this.f1244d.remove(view);
        this.f1250j = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1250j = true;
        super.requestLayout();
    }

    public void setConstraintSet(C0710n c0710n) {
        this.f1252l = c0710n;
    }

    public void setDesignInformation(int i7, Object obj, Object obj2) {
        if (i7 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1255o == null) {
                this.f1255o = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f1255o.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i7) {
        int id = getId();
        SparseArray sparseArray = this.f1243c;
        sparseArray.remove(id);
        super.setId(i7);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i7) {
        if (i7 == this.f1249i) {
            return;
        }
        this.f1249i = i7;
        requestLayout();
    }

    public void setMaxWidth(int i7) {
        if (i7 == this.f1248h) {
            return;
        }
        this.f1248h = i7;
        requestLayout();
    }

    public void setMinHeight(int i7) {
        if (i7 == this.f1247g) {
            return;
        }
        this.f1247g = i7;
        requestLayout();
    }

    public void setMinWidth(int i7) {
        if (i7 == this.f1246f) {
            return;
        }
        this.f1246f = i7;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0712p abstractC0712p) {
        C0703g c0703g = this.f1253m;
        if (c0703g != null) {
            c0703g.getClass();
        }
    }

    public void setOptimizationLevel(int i7) {
        this.f1251k = i7;
        C2126f c2126f = this.f1245e;
        c2126f.f8616H0 = i7;
        C2026c.f8033p = c2126f.m4732X(512);
    }

    public void setState(int i7, int i8, int i9) {
        C0703g c0703g = this.f1253m;
        if (c0703g != null) {
            c0703g.m2251e(i8, i9, i7);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0699c(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet);
        this.f1243c = new SparseArray();
        this.f1244d = new ArrayList(4);
        this.f1245e = new C2126f();
        this.f1246f = 0;
        this.f1247g = 0;
        this.f1248h = Integer.MAX_VALUE;
        this.f1249i = Integer.MAX_VALUE;
        this.f1250j = true;
        this.f1251k = 257;
        this.f1252l = null;
        this.f1253m = null;
        this.f1254n = -1;
        this.f1255o = new HashMap();
        this.f1256p = new SparseArray();
        this.f1257q = new C0700d(this, this);
        this.f1258r = 0;
        this.f1259s = 0;
        m734f(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i7) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet, i7);
        this.f1243c = new SparseArray();
        this.f1244d = new ArrayList(4);
        this.f1245e = new C2126f();
        this.f1246f = 0;
        this.f1247g = 0;
        this.f1248h = Integer.MAX_VALUE;
        this.f1249i = Integer.MAX_VALUE;
        this.f1250j = true;
        this.f1251k = 257;
        this.f1252l = null;
        this.f1253m = null;
        this.f1254n = -1;
        this.f1255o = new HashMap();
        this.f1256p = new SparseArray();
        this.f1257q = new C0700d(this, this);
        this.f1258r = 0;
        this.f1259s = 0;
        m734f(attributeSet, i7);
    }
}
