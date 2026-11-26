package p027d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.a */
/* loaded from: classes.dex */
public final class C0697a {

    /* renamed from: a */
    public boolean f4331a = false;

    /* renamed from: b */
    public String f4332b;

    /* renamed from: c */
    public int f4333c;

    /* renamed from: d */
    public int f4334d;

    /* renamed from: e */
    public float f4335e;

    /* renamed from: f */
    public String f4336f;

    /* renamed from: g */
    public boolean f4337g;

    /* renamed from: h */
    public int f4338h;

    public C0697a(C0697a c0697a, Object obj) {
        this.f4332b = c0697a.f4332b;
        this.f4333c = c0697a.f4333c;
        m2242f(obj);
    }

    /* renamed from: d */
    public static void m2237d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4588h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i7 = 0;
        boolean z6 = false;
        Object objValueOf = null;
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i8);
            int i9 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z6 = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i7 = 6;
            } else {
                int i10 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i10 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i10 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i7 = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i9 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i7 = i9;
                            }
                        }
                        i7 = 7;
                    }
                }
                i7 = i10;
            }
        }
        if (string != null && objValueOf != null) {
            C0697a c0697a = new C0697a();
            c0697a.f4332b = string;
            c0697a.f4333c = i7;
            c0697a.f4331a = z6;
            c0697a.m2242f(objValueOf);
            map.put(string, c0697a);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    public static void m2238e(View view, HashMap map) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0697a c0697a = (C0697a) map.get(str);
            if (!c0697a.f4331a) {
                str = "set" + str;
            }
            try {
                int iM4899f = AbstractC2233g0.m4899f(c0697a.f4333c);
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iM4899f) {
                    case 0:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(c0697a.f4334d));
                        break;
                    case 1:
                        cls.getMethod(str, cls2).invoke(view, Float.valueOf(c0697a.f4335e));
                        break;
                    case 2:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(c0697a.f4338h));
                        break;
                    case 3:
                        Method method = cls.getMethod(str, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c0697a.f4338h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(str, CharSequence.class).invoke(view, c0697a.f4336f);
                        break;
                    case 5:
                        cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(c0697a.f4337g));
                        break;
                    case 6:
                        cls.getMethod(str, cls2).invoke(view, Float.valueOf(c0697a.f4335e));
                        break;
                    case 7:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(c0697a.f4334d));
                        break;
                }
            } catch (IllegalAccessException e7) {
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                e8.getMessage();
            } catch (InvocationTargetException e9) {
                e9.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final float m2239a() {
        switch (AbstractC2233g0.m4899f(this.f4333c)) {
            case 0:
                return this.f4334d;
            case 1:
                return this.f4335e;
            case 2:
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
                throw new RuntimeException("Cannot interpolate String");
            case 5:
                return this.f4337g ? 1.0f : 0.0f;
            case 6:
                return this.f4335e;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: b */
    public final void m2240b(float[] fArr) {
        switch (AbstractC2233g0.m4899f(this.f4333c)) {
            case 0:
                fArr[0] = this.f4334d;
                return;
            case 1:
                fArr[0] = this.f4335e;
                return;
            case 2:
            case 3:
                int i7 = (this.f4338h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i7 / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                fArr[0] = this.f4337g ? 1.0f : 0.0f;
                return;
            case 6:
                fArr[0] = this.f4335e;
                return;
            default:
                return;
        }
    }

    /* renamed from: c */
    public final int m2241c() {
        int iM4899f = AbstractC2233g0.m4899f(this.f4333c);
        return (iM4899f == 2 || iM4899f == 3) ? 4 : 1;
    }

    /* renamed from: f */
    public final void m2242f(Object obj) {
        switch (AbstractC2233g0.m4899f(this.f4333c)) {
            case 0:
            case 7:
                this.f4334d = ((Integer) obj).intValue();
                break;
            case 1:
                this.f4335e = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f4338h = ((Integer) obj).intValue();
                break;
            case 4:
                this.f4336f = (String) obj;
                break;
            case 5:
                this.f4337g = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f4335e = ((Float) obj).floatValue();
                break;
        }
    }
}
