package p012b2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import p027d2.C0697a;
import p027d2.C0699c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.g */
/* loaded from: classes.dex */
public final class C0481g {

    /* renamed from: b */
    public static final HashMap f2671b;

    /* renamed from: a */
    public HashMap f2672a = new HashMap();

    static {
        HashMap map = new HashMap();
        f2671b = map;
        try {
            map.put("KeyAttribute", C0477e.class.getConstructor(null));
            map.put("KeyPosition", C0484i.class.getConstructor(null));
            map.put("KeyCycle", AbstractC0479f.class.getConstructor(null));
            map.put("KeyTimeCycle", AbstractC0485j.class.getConstructor(null));
            map.put("KeyTrigger", AbstractC0486k.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public C0481g(Context context, XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlResourceParser.getEventType();
            AbstractC0473c abstractC0473c = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap map3 = f2671b;
                    if (map3.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) map3.get(name);
                            if (constructor == null) {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                            AbstractC0473c abstractC0473c2 = (AbstractC0473c) constructor.newInstance(null);
                            try {
                                abstractC0473c2.mo1639c(context, Xml.asAttributeSet(xmlResourceParser));
                                m1650b(abstractC0473c2);
                            } catch (Exception unused) {
                            }
                            abstractC0473c = abstractC0473c2;
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC0473c != null && (map2 = abstractC0473c.f2588d) != null) {
                            C0697a.m2237d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC0473c != null && (map = abstractC0473c.f2588d) != null) {
                        C0697a.m2237d(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m1649a(C0489n c0489n) {
        HashMap map = this.f2672a;
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(c0489n.f2717c));
        if (arrayList != null) {
            c0489n.f2737w.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) map.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                AbstractC0473c abstractC0473c = (AbstractC0473c) obj;
                String str = ((C0699c) c0489n.f2716b.getLayoutParams()).f4364Y;
                String str2 = abstractC0473c.f2587c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    c0489n.m1665a(abstractC0473c);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m1650b(AbstractC0473c abstractC0473c) {
        HashMap map = this.f2672a;
        if (!map.containsKey(Integer.valueOf(abstractC0473c.f2586b))) {
            map.put(Integer.valueOf(abstractC0473c.f2586b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(abstractC0473c.f2586b));
        if (arrayList != null) {
            arrayList.add(abstractC0473c);
        }
    }
}
