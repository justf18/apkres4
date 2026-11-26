package p012b2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.sekolah.cbt.R;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import p027d2.AbstractC0714r;
import p027d2.C0710n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.z */
/* loaded from: classes.dex */
public final class C0501z {

    /* renamed from: a */
    public final int f2801a;

    /* renamed from: b */
    public final boolean f2802b;

    /* renamed from: c */
    public int f2803c;

    /* renamed from: d */
    public int f2804d;

    /* renamed from: e */
    public int f2805e;

    /* renamed from: f */
    public String f2806f;

    /* renamed from: g */
    public int f2807g;

    /* renamed from: h */
    public int f2808h;

    /* renamed from: i */
    public final float f2809i;

    /* renamed from: j */
    public final C0470a0 f2810j;

    /* renamed from: k */
    public final ArrayList f2811k;

    /* renamed from: l */
    public C0474c0 f2812l;

    /* renamed from: m */
    public final ArrayList f2813m;

    /* renamed from: n */
    public final int f2814n;

    /* renamed from: o */
    public final boolean f2815o;

    /* renamed from: p */
    public int f2816p;

    /* renamed from: q */
    public final int f2817q;

    /* renamed from: r */
    public final int f2818r;

    public C0501z(C0470a0 c0470a0, C0501z c0501z) {
        this.f2801a = -1;
        this.f2802b = false;
        this.f2803c = -1;
        this.f2804d = -1;
        this.f2805e = 0;
        this.f2806f = null;
        this.f2807g = -1;
        this.f2808h = 400;
        this.f2809i = 0.0f;
        this.f2811k = new ArrayList();
        this.f2812l = null;
        this.f2813m = new ArrayList();
        this.f2814n = 0;
        this.f2815o = false;
        this.f2816p = -1;
        this.f2817q = 0;
        this.f2818r = 0;
        this.f2810j = c0470a0;
        this.f2808h = c0470a0.f2574j;
        if (c0501z != null) {
            this.f2816p = c0501z.f2816p;
            this.f2805e = c0501z.f2805e;
            this.f2806f = c0501z.f2806f;
            this.f2807g = c0501z.f2807g;
            this.f2808h = c0501z.f2808h;
            this.f2811k = c0501z.f2811k;
            this.f2809i = c0501z.f2809i;
            this.f2817q = c0501z.f2817q;
        }
    }

    public C0501z(C0470a0 c0470a0, int i7) {
        this.f2801a = -1;
        this.f2802b = false;
        this.f2803c = -1;
        this.f2804d = -1;
        this.f2805e = 0;
        this.f2806f = null;
        this.f2807g = -1;
        this.f2808h = 400;
        this.f2809i = 0.0f;
        this.f2811k = new ArrayList();
        this.f2812l = null;
        this.f2813m = new ArrayList();
        this.f2814n = 0;
        this.f2815o = false;
        this.f2816p = -1;
        this.f2817q = 0;
        this.f2818r = 0;
        this.f2801a = -1;
        this.f2810j = c0470a0;
        this.f2804d = R.id.view_transition;
        this.f2803c = i7;
        this.f2808h = c0470a0.f2574j;
        this.f2817q = c0470a0.f2575k;
    }

    public C0501z(C0470a0 c0470a0, Context context, XmlResourceParser xmlResourceParser) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        this.f2801a = -1;
        this.f2802b = false;
        this.f2803c = -1;
        this.f2804d = -1;
        this.f2805e = 0;
        this.f2806f = null;
        this.f2807g = -1;
        this.f2808h = 400;
        this.f2809i = 0.0f;
        this.f2811k = new ArrayList();
        this.f2812l = null;
        this.f2813m = new ArrayList();
        this.f2814n = 0;
        this.f2815o = false;
        this.f2816p = -1;
        this.f2818r = 0;
        int i7 = c0470a0.f2574j;
        SparseArray sparseArray = c0470a0.f2571g;
        this.f2808h = i7;
        this.f2817q = c0470a0.f2575k;
        this.f2810j = c0470a0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4577A);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i8);
            if (index == 2) {
                this.f2803c = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f2803c);
                if ("layout".equals(resourceTypeName)) {
                    C0710n c0710n = new C0710n();
                    c0710n.m2281j(context, this.f2803c);
                    sparseArray.append(this.f2803c, c0710n);
                } else if ("xml".equals(resourceTypeName)) {
                    this.f2803c = c0470a0.m1630j(context, this.f2803c);
                }
            } else if (index == 3) {
                this.f2804d = typedArrayObtainStyledAttributes.getResourceId(index, this.f2804d);
                String resourceTypeName2 = context.getResources().getResourceTypeName(this.f2804d);
                if ("layout".equals(resourceTypeName2)) {
                    C0710n c0710n2 = new C0710n();
                    c0710n2.m2281j(context, this.f2804d);
                    sparseArray.append(this.f2804d, c0710n2);
                } else if ("xml".equals(resourceTypeName2)) {
                    this.f2804d = c0470a0.m1630j(context, this.f2804d);
                }
            } else if (index == 6) {
                int i9 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i9 == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f2807g = resourceId;
                    if (resourceId != -1) {
                        this.f2805e = -2;
                    }
                } else if (i9 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f2806f = string;
                    if (string != null) {
                        if (string.indexOf("/") > 0) {
                            this.f2807g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f2805e = -2;
                        } else {
                            this.f2805e = -1;
                        }
                    }
                } else {
                    this.f2805e = typedArrayObtainStyledAttributes.getInteger(index, this.f2805e);
                }
            } else if (index == 4) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f2808h);
                this.f2808h = i10;
                if (i10 < 8) {
                    this.f2808h = 8;
                }
            } else if (index == 8) {
                this.f2809i = typedArrayObtainStyledAttributes.getFloat(index, this.f2809i);
            } else if (index == 1) {
                this.f2814n = typedArrayObtainStyledAttributes.getInteger(index, this.f2814n);
            } else if (index == 0) {
                this.f2801a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2801a);
            } else if (index == 9) {
                this.f2815o = typedArrayObtainStyledAttributes.getBoolean(index, this.f2815o);
            } else if (index == 7) {
                this.f2816p = typedArrayObtainStyledAttributes.getInteger(index, -1);
            } else if (index == 5) {
                this.f2817q = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 10) {
                this.f2818r = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.f2804d == -1) {
            this.f2802b = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
