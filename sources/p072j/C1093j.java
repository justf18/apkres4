package p072j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.emoji2.text.C0241u;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p032e.AbstractC0735a;
import p080k.ActionProviderVisibilityListenerC1160p;
import p080k.MenuC1157m;
import p087l.AbstractC1257h1;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.j */
/* loaded from: classes.dex */
public final class C1093j extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f5831e;

    /* renamed from: f */
    public static final Class[] f5832f;

    /* renamed from: a */
    public final Object[] f5833a;

    /* renamed from: b */
    public final Object[] f5834b;

    /* renamed from: c */
    public final Context f5835c;

    /* renamed from: d */
    public Object f5836d;

    static {
        Class[] clsArr = {Context.class};
        f5831e = clsArr;
        f5832f = clsArr;
    }

    public C1093j(Context context) {
        super(context);
        this.f5835c = context;
        Object[] objArr = {context};
        this.f5833a = objArr;
        this.f5834b = objArr;
    }

    /* renamed from: a */
    public static Object m2960a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m2960a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* renamed from: b */
    public final void m2961b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i7;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        C1092i c1092i = new C1092i(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i7 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z6 = false;
        boolean z7 = false;
        String str = null;
        while (!z6) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i7) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                    z6 = z6;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z7 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z7 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            c1092i.f5806b = 0;
                            c1092i.f5807c = 0;
                            c1092i.f5808d = 0;
                            c1092i.f5809e = 0;
                            c1092i.f5810f = true;
                            c1092i.f5811g = true;
                        } else if (name2.equals("item")) {
                            if (!c1092i.f5812h) {
                                AbstractC1872d abstractC1872d = c1092i.f5830z;
                                if (abstractC1872d == null || !((ActionProviderVisibilityListenerC1160p) abstractC1872d).f6054b.hasSubMenu()) {
                                    c1092i.f5812h = true;
                                    c1092i.m2959b(c1092i.f5805a.add(c1092i.f5806b, c1092i.f5813i, c1092i.f5814j, c1092i.f5815k));
                                } else {
                                    c1092i.f5812h = true;
                                    c1092i.m2959b(c1092i.f5805a.addSubMenu(c1092i.f5806b, c1092i.f5813i, c1092i.f5814j, c1092i.f5815k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z6 = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                        z6 = z6;
                    }
                }
                eventType = xmlPullParser2.next();
                i7 = 2;
                z6 = z6;
                z7 = z7;
            } else {
                if (!z7) {
                    String name3 = xmlPullParser.getName();
                    boolean zEquals = name3.equals("group");
                    Context context = this.f5835c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4728r);
                        c1092i.f5806b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        c1092i.f5807c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c1092i.f5808d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c1092i.f5809e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c1092i.f5810f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        c1092i.f5811g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            C0241u c0241uM844O = C0241u.m844O(context, attributeSet, AbstractC0735a.f4729s);
                            TypedArray typedArray = (TypedArray) c0241uM844O.f1450e;
                            c1092i.f5813i = typedArray.getResourceId(2, 0);
                            c1092i.f5814j = (typedArray.getInt(5, c1092i.f5807c) & (-65536)) | (typedArray.getInt(6, c1092i.f5808d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                            c1092i.f5815k = typedArray.getText(7);
                            c1092i.f5816l = typedArray.getText(8);
                            c1092i.f5817m = typedArray.getResourceId(0, 0);
                            String string = typedArray.getString(9);
                            c1092i.f5818n = string == null ? (char) 0 : string.charAt(0);
                            c1092i.f5819o = typedArray.getInt(16, 4096);
                            String string2 = typedArray.getString(10);
                            c1092i.f5820p = string2 == null ? (char) 0 : string2.charAt(0);
                            c1092i.f5821q = typedArray.getInt(20, 4096);
                            if (typedArray.hasValue(11)) {
                                c1092i.f5822r = typedArray.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c1092i.f5822r = c1092i.f5809e;
                            }
                            c1092i.f5823s = typedArray.getBoolean(3, false);
                            c1092i.f5824t = typedArray.getBoolean(4, c1092i.f5810f);
                            c1092i.f5825u = typedArray.getBoolean(1, c1092i.f5811g);
                            c1092i.f5826v = typedArray.getInt(21, -1);
                            c1092i.f5829y = typedArray.getString(12);
                            c1092i.f5827w = typedArray.getResourceId(13, 0);
                            c1092i.f5828x = typedArray.getString(15);
                            String string3 = typedArray.getString(14);
                            if (string3 != null && c1092i.f5827w == 0 && c1092i.f5828x == null) {
                                c1092i.f5830z = (AbstractC1872d) c1092i.m2958a(string3, f5832f, this.f5834b);
                            } else {
                                c1092i.f5830z = null;
                            }
                            c1092i.f5800A = typedArray.getText(17);
                            c1092i.f5801B = typedArray.getText(22);
                            if (typedArray.hasValue(19)) {
                                c1092i.f5803D = AbstractC1257h1.m3183c(typedArray.getInt(19, -1), c1092i.f5803D);
                                colorStateList = null;
                            } else {
                                colorStateList = null;
                                c1092i.f5803D = null;
                            }
                            if (typedArray.hasValue(18)) {
                                c1092i.f5802C = c0241uM844O.m888z(18);
                            } else {
                                c1092i.f5802C = colorStateList;
                            }
                            c0241uM844O.m863S();
                            c1092i.f5812h = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            c1092i.f5812h = true;
                            SubMenu subMenuAddSubMenu = c1092i.f5805a.addSubMenu(c1092i.f5806b, c1092i.f5813i, c1092i.f5814j, c1092i.f5815k);
                            c1092i.m2959b(subMenuAddSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            m2961b(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z7 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i7 = 2;
                        z6 = z6;
                        z7 = z7;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z6 = z6;
            }
            eventType = xmlPullParser2.next();
            i7 = 2;
            z6 = z6;
            z7 = z7;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i7, Menu menu) {
        if (!(menu instanceof MenuC1157m)) {
            super.inflate(i7, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f5835c.getResources().getLayout(i7);
                    m2961b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e7) {
                    throw new InflateException("Error inflating menu XML", e7);
                }
            } catch (IOException e8) {
                throw new InflateException("Error inflating menu XML", e8);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
