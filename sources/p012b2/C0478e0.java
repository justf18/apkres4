package p012b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import p000a.AbstractC0000a;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p027d2.C0705i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.e0 */
/* loaded from: classes.dex */
public final class C0478e0 {

    /* renamed from: a */
    public int f2650a;

    /* renamed from: e */
    public int f2654e;

    /* renamed from: f */
    public final C0481g f2655f;

    /* renamed from: g */
    public final C0705i f2656g;

    /* renamed from: j */
    public int f2659j;

    /* renamed from: k */
    public String f2660k;

    /* renamed from: o */
    public final Context f2664o;

    /* renamed from: b */
    public int f2651b = -1;

    /* renamed from: c */
    public boolean f2652c = false;

    /* renamed from: d */
    public int f2653d = 0;

    /* renamed from: h */
    public int f2657h = -1;

    /* renamed from: i */
    public int f2658i = -1;

    /* renamed from: l */
    public int f2661l = 0;

    /* renamed from: m */
    public String f2662m = null;

    /* renamed from: n */
    public int f2663n = -1;

    /* renamed from: p */
    public int f2665p = -1;

    /* renamed from: q */
    public int f2666q = -1;

    /* renamed from: r */
    public int f2667r = -1;

    /* renamed from: s */
    public int f2668s = -1;

    /* renamed from: t */
    public int f2669t = -1;

    /* renamed from: u */
    public int f2670u = -1;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092 A[Catch: IOException -> 0x0040, XmlPullParserException -> 0x0042, TryCatch #2 {IOException -> 0x0040, XmlPullParserException -> 0x0042, blocks: (B:3:0x0024, B:11:0x0034, B:37:0x0098, B:18:0x0044, B:19:0x004c, B:36:0x0092, B:21:0x0050, B:26:0x0061, B:24:0x0059, B:27:0x0069, B:29:0x006f, B:30:0x0073, B:32:0x007b, B:33:0x0083, B:35:0x008b), top: B:42:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0478e0(android.content.Context r4, android.content.res.XmlResourceParser r5) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r3 = this;
            r3.<init>()
            r0 = -1
            r3.f2651b = r0
            r1 = 0
            r3.f2652c = r1
            r3.f2653d = r1
            r3.f2657h = r0
            r3.f2658i = r0
            r3.f2661l = r1
            r1 = 0
            r3.f2662m = r1
            r3.f2663n = r0
            r3.f2665p = r0
            r3.f2666q = r0
            r3.f2667r = r0
            r3.f2668s = r0
            r3.f2669t = r0
            r3.f2670u = r0
            r3.f2664o = r4
            int r0 = r5.getEventType()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
        L28:
            r1 = 1
            if (r0 == r1) goto La4
            r1 = 2
            java.lang.String r2 = "ViewTransition"
            if (r0 == r1) goto L44
            r1 = 3
            if (r0 == r1) goto L34
            goto L98
        L34:
            java.lang.String r0 = r5.getName()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            boolean r0 = r2.equals(r0)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L98
            goto La4
        L40:
            r4 = move-exception
            goto L9d
        L42:
            r4 = move-exception
            goto La1
        L44:
            java.lang.String r0 = r5.getName()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            int r1 = r0.hashCode()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            switch(r1) {
                case -1962203927: goto L83;
                case -1239391468: goto L73;
                case 61998586: goto L69;
                case 366511058: goto L59;
                case 1791837707: goto L50;
                default: goto L4f;
            }     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
        L4f:
            goto L92
        L50:
            java.lang.String r1 = "CustomAttribute"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L92
            goto L61
        L59:
            java.lang.String r1 = "CustomMethod"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L92
        L61:
            d2.i r0 = r3.f2656g     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            java.util.HashMap r0 = r0.f4450g     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            p027d2.C0697a.m2237d(r4, r5, r0)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            goto L98
        L69:
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L92
            r3.m1648b(r4, r5)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            goto L98
        L73:
            java.lang.String r1 = "KeyFrameSet"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L92
            b2.g r0 = new b2.g     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            r0.<init>(r4, r5)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            r3.f2655f = r0     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            goto L98
        L83:
            java.lang.String r1 = "ConstraintOverride"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            if (r0 == 0) goto L92
            d2.i r0 = p027d2.C0710n.m2268d(r4, r5)     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            r3.f2656g = r0     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            goto L98
        L92:
            p000a.AbstractC0000a.m1D()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            r5.getLineNumber()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
        L98:
            int r0 = r5.next()     // Catch: java.io.IOException -> L40 org.xmlpull.v1.XmlPullParserException -> L42
            goto L28
        L9d:
            r4.printStackTrace()
            goto La4
        La1:
            r4.printStackTrace()
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p012b2.C0478e0.<init>(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    /* renamed from: a */
    public final boolean m1647a(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if (this.f2659j == -1 && this.f2660k == null) {
            return false;
        }
        int i7 = this.f2667r;
        boolean z6 = i7 == -1 || view.getTag(i7) != null;
        int i8 = this.f2668s;
        boolean z7 = i8 == -1 || view.getTag(i8) == null;
        if (z6 && z7) {
            if (view.getId() == this.f2659j) {
                return true;
            }
            if (this.f2660k != null && (view.getLayoutParams() instanceof C0699c) && (str = ((C0699c) view.getLayoutParams()).f4364Y) != null && str.matches(this.f2660k)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m1648b(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4579C);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                this.f2650a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2650a);
            } else if (index == 8) {
                if (MotionLayout.f1065J0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2659j);
                    this.f2659j = resourceId;
                    if (resourceId == -1) {
                        this.f2660k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f2660k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f2659j = typedArrayObtainStyledAttributes.getResourceId(index, this.f2659j);
                }
            } else if (index == 9) {
                this.f2651b = typedArrayObtainStyledAttributes.getInt(index, this.f2651b);
            } else if (index == 12) {
                this.f2652c = typedArrayObtainStyledAttributes.getBoolean(index, this.f2652c);
            } else if (index == 10) {
                this.f2653d = typedArrayObtainStyledAttributes.getInt(index, this.f2653d);
            } else if (index == 4) {
                this.f2657h = typedArrayObtainStyledAttributes.getInt(index, this.f2657h);
            } else if (index == 13) {
                this.f2658i = typedArrayObtainStyledAttributes.getInt(index, this.f2658i);
            } else if (index == 14) {
                this.f2654e = typedArrayObtainStyledAttributes.getInt(index, this.f2654e);
            } else if (index == 7) {
                int i8 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i8 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f2663n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f2661l = -2;
                    }
                } else if (i8 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f2662m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f2661l = -1;
                    } else {
                        this.f2663n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f2661l = -2;
                    }
                } else {
                    this.f2661l = typedArrayObtainStyledAttributes.getInteger(index, this.f2661l);
                }
            } else if (index == 11) {
                this.f2665p = typedArrayObtainStyledAttributes.getResourceId(index, this.f2665p);
            } else if (index == 3) {
                this.f2666q = typedArrayObtainStyledAttributes.getResourceId(index, this.f2666q);
            } else if (index == 6) {
                this.f2667r = typedArrayObtainStyledAttributes.getResourceId(index, this.f2667r);
            } else if (index == 5) {
                this.f2668s = typedArrayObtainStyledAttributes.getResourceId(index, this.f2668s);
            } else if (index == 2) {
                this.f2670u = typedArrayObtainStyledAttributes.getResourceId(index, this.f2670u);
            } else if (index == 1) {
                this.f2669t = typedArrayObtainStyledAttributes.getInteger(index, this.f2669t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + AbstractC0000a.m3H(this.f2664o, this.f2650a) + ")";
    }
}
