package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p008ui.platform.ViewOnAttachStateChangeListenerC0198v2;
import androidx.emoji2.text.C0241u;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.HttpUrl;
import p060h3.AbstractC0939a;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.w */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C0289w implements LayoutInflater.Factory2 {

    /* renamed from: c */
    public final AbstractC0258f0 f1713c;

    public LayoutInflaterFactory2C0289w(AbstractC0258f0 abstractC0258f0) {
        this.f1713c = abstractC0258f0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q;
        int i7;
        C0272m0 c0272m0M931f;
        View view2;
        AbstractC0258f0 abstractC0258f0 = this.f1713c;
        C0241u c0241u = abstractC0258f0.f1538c;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = null;
        if (FragmentContainerView.class.getName().equals(str)) {
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.f1473f = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0939a.f5390b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
            }
            String string = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
            int id = fragmentContainerView.getId();
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM947v = abstractC0258f0.m947v(id);
            if (classAttribute != null && abstractComponentCallbacksC0279qM947v == null) {
                if (id <= 0) {
                    throw new IllegalStateException(AbstractC2233g0.m4895b("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : HttpUrl.FRAGMENT_ENCODE_SET));
                }
                C0292z c0292zM949x = abstractC0258f0.m949x();
                context.getClassLoader();
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM1013a = c0292zM949x.m1013a(classAttribute);
                abstractComponentCallbacksC0279qM1013a.f1650E = true;
                C0285t c0285t = abstractComponentCallbacksC0279qM1013a.f1682u;
                if ((c0285t == null ? null : c0285t.f1702k) != null) {
                    abstractComponentCallbacksC0279qM1013a.f1650E = true;
                }
                C0247a c0247a = new C0247a(abstractC0258f0);
                c0247a.f1493o = true;
                abstractComponentCallbacksC0279qM1013a.f1651F = fragmentContainerView;
                int id2 = fragmentContainerView.getId();
                Class<?> cls = abstractComponentCallbacksC0279qM1013a.getClass();
                int modifiers = cls.getModifiers();
                if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
                    throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
                }
                if (string != null) {
                    String str2 = abstractComponentCallbacksC0279qM1013a.f1687z;
                    if (str2 != null && !string.equals(str2)) {
                        throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC0279qM1013a + ": was " + abstractComponentCallbacksC0279qM1013a.f1687z + " now " + string);
                    }
                    abstractComponentCallbacksC0279qM1013a.f1687z = string;
                }
                if (id2 != 0) {
                    if (id2 == -1) {
                        throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC0279qM1013a + " with tag " + string + " to container view with no id");
                    }
                    int i8 = abstractComponentCallbacksC0279qM1013a.f1685x;
                    if (i8 != 0 && i8 != id2) {
                        throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC0279qM1013a + ": was " + abstractComponentCallbacksC0279qM1013a.f1685x + " now " + id2);
                    }
                    abstractComponentCallbacksC0279qM1013a.f1685x = id2;
                    abstractComponentCallbacksC0279qM1013a.f1686y = id2;
                }
                c0247a.m900b(new C0276o0(1, abstractComponentCallbacksC0279qM1013a));
                AbstractC0258f0 abstractC0258f02 = c0247a.f1494p;
                abstractComponentCallbacksC0279qM1013a.f1681t = abstractC0258f02;
                if (c0247a.f1485g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                if (abstractC0258f02.f1549n != null && !abstractC0258f02.f1529A) {
                    abstractC0258f02.m944s(true);
                    c0247a.mo899a(abstractC0258f02.f1531C, abstractC0258f02.f1532D);
                    abstractC0258f02.f1537b = true;
                    try {
                        abstractC0258f02.m916I(abstractC0258f02.f1531C, abstractC0258f02.f1532D);
                        abstractC0258f02.m929d();
                        abstractC0258f02.m925R();
                        if (abstractC0258f02.f1530B) {
                            abstractC0258f02.f1530B = false;
                            abstractC0258f02.m924Q();
                        }
                        ((HashMap) abstractC0258f02.f1538c.f1450e).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        abstractC0258f02.m929d();
                        throw th;
                    }
                }
            }
            ArrayList arrayListM885w = c0241u.m885w();
            int size = arrayListM885w.size();
            while (id < size) {
                Object obj = arrayListM885w.get(id);
                id++;
                C0272m0 c0272m0 = (C0272m0) obj;
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = c0272m0.f1618c;
                if (abstractComponentCallbacksC0279q3.f1686y == fragmentContainerView.getId() && (view2 = abstractComponentCallbacksC0279q3.f1652G) != null && view2.getParent() == null) {
                    abstractComponentCallbacksC0279q3.f1651F = fragmentContainerView;
                    c0272m0.m974b();
                }
            }
            return fragmentContainerView;
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0939a.f5389a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes2.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(1, -1);
            int i9 = 2;
            String string2 = typedArrayObtainStyledAttributes2.getString(2);
            typedArrayObtainStyledAttributes2.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = AbstractComponentCallbacksC0279q.class.isAssignableFrom(C0292z.m1011b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string2 == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM947v2 = resourceId != -1 ? abstractC0258f0.m947v(resourceId) : null;
                    if (abstractComponentCallbacksC0279qM947v2 == null && string2 != null) {
                        ArrayList arrayList = (ArrayList) c0241u.f1449d;
                        int size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                abstractComponentCallbacksC0279q = abstractComponentCallbacksC0279q2;
                                i7 = i9;
                                Iterator it = ((HashMap) c0241u.f1450e).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        abstractComponentCallbacksC0279qM947v2 = abstractComponentCallbacksC0279q;
                                        break;
                                    }
                                    C0272m0 c0272m02 = (C0272m0) it.next();
                                    if (c0272m02 != null) {
                                        abstractComponentCallbacksC0279qM947v2 = c0272m02.f1618c;
                                        if (string2.equals(abstractComponentCallbacksC0279qM947v2.f1687z)) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                abstractComponentCallbacksC0279q = abstractComponentCallbacksC0279q2;
                                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q4 = (AbstractComponentCallbacksC0279q) arrayList.get(size2);
                                i7 = i9;
                                if (abstractComponentCallbacksC0279q4 != null && string2.equals(abstractComponentCallbacksC0279q4.f1687z)) {
                                    abstractComponentCallbacksC0279qM947v2 = abstractComponentCallbacksC0279q4;
                                    break;
                                }
                                size2--;
                                i9 = i7;
                                abstractComponentCallbacksC0279q2 = abstractComponentCallbacksC0279q;
                            }
                        }
                    } else {
                        abstractComponentCallbacksC0279q = null;
                        i7 = 2;
                    }
                    if (abstractComponentCallbacksC0279qM947v2 == null && id != -1) {
                        abstractComponentCallbacksC0279qM947v2 = abstractC0258f0.m947v(id);
                    }
                    if (abstractComponentCallbacksC0279qM947v2 == null) {
                        C0292z c0292zM949x2 = abstractC0258f0.m949x();
                        context.getClassLoader();
                        abstractComponentCallbacksC0279qM947v2 = c0292zM949x2.m1013a(attributeValue);
                        abstractComponentCallbacksC0279qM947v2.f1676o = true;
                        abstractComponentCallbacksC0279qM947v2.f1685x = resourceId != 0 ? resourceId : id;
                        abstractComponentCallbacksC0279qM947v2.f1686y = id;
                        abstractComponentCallbacksC0279qM947v2.f1687z = string2;
                        abstractComponentCallbacksC0279qM947v2.f1677p = true;
                        abstractComponentCallbacksC0279qM947v2.f1681t = abstractC0258f0;
                        C0285t c0285t2 = abstractC0258f0.f1549n;
                        abstractComponentCallbacksC0279qM947v2.f1682u = c0285t2;
                        FragmentActivity fragmentActivity = c0285t2.f1703l;
                        abstractComponentCallbacksC0279qM947v2.f1650E = true;
                        if ((c0285t2 == null ? abstractComponentCallbacksC0279q : c0285t2.f1702k) != null) {
                            abstractComponentCallbacksC0279qM947v2.f1650E = true;
                        }
                        c0272m0M931f = abstractC0258f0.m926a(abstractComponentCallbacksC0279qM947v2);
                        if (AbstractC0258f0.m910z(i7)) {
                            abstractComponentCallbacksC0279qM947v2.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (abstractComponentCallbacksC0279qM947v2.f1677p) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        abstractComponentCallbacksC0279qM947v2.f1677p = true;
                        abstractComponentCallbacksC0279qM947v2.f1681t = abstractC0258f0;
                        C0285t c0285t3 = abstractC0258f0.f1549n;
                        abstractComponentCallbacksC0279qM947v2.f1682u = c0285t3;
                        FragmentActivity fragmentActivity2 = c0285t3.f1703l;
                        abstractComponentCallbacksC0279qM947v2.f1650E = true;
                        if ((c0285t3 == null ? abstractComponentCallbacksC0279q : c0285t3.f1702k) != null) {
                            abstractComponentCallbacksC0279qM947v2.f1650E = true;
                        }
                        c0272m0M931f = abstractC0258f0.m931f(abstractComponentCallbacksC0279qM947v2);
                        if (AbstractC0258f0.m910z(i7)) {
                            abstractComponentCallbacksC0279qM947v2.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    abstractComponentCallbacksC0279qM947v2.f1651F = (ViewGroup) view;
                    c0272m0M931f.m983k();
                    c0272m0M931f.m982j();
                    View view3 = abstractComponentCallbacksC0279qM947v2.f1652G;
                    if (view3 == null) {
                        throw new IllegalStateException(AbstractC2233g0.m4895b("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view3.setId(resourceId);
                    }
                    if (abstractComponentCallbacksC0279qM947v2.f1652G.getTag() == null) {
                        abstractComponentCallbacksC0279qM947v2.f1652G.setTag(string2);
                    }
                    abstractComponentCallbacksC0279qM947v2.f1652G.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0198v2(this, c0272m0M931f));
                    return abstractComponentCallbacksC0279qM947v2.f1652G;
                }
            }
        }
        return null;
    }
}
