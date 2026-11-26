package p090l2;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p048g.AbstractC0836a;
import p083k2.C1185f;
import p083k2.C1186g;
import p129q2.C1701g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.j */
/* loaded from: classes.dex */
public class C1360j extends C1358h {

    /* renamed from: f */
    public final Class f6547f;

    /* renamed from: g */
    public final Constructor f6548g;

    /* renamed from: h */
    public final Method f6549h;

    /* renamed from: i */
    public final Method f6550i;

    /* renamed from: j */
    public final Method f6551j;

    /* renamed from: k */
    public final Method f6552k;

    /* renamed from: l */
    public final Method f6553l;

    public C1360j() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method methodMo3348q0;
        Constructor<?> constructor;
        Method methodM3344p0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM3344p0 = m3344p0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo3348q0 = mo3348q0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            methodMo3348q0 = null;
            constructor = null;
            methodM3344p0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f6547f = cls;
        this.f6548g = constructor;
        this.f6549h = methodM3344p0;
        this.f6550i = method;
        this.f6551j = method2;
        this.f6552k = method3;
        this.f6553l = methodMo3348q0;
    }

    /* renamed from: p0 */
    public static Method m3344p0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* renamed from: m0 */
    public final boolean m3345m0(Context context, Object obj, String str, int i7, int i8, int i9, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f6549h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: n0 */
    public Typeface mo3346n0(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f6547f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f6553l.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: o0 */
    public final boolean m3347o0(Object obj) {
        try {
            return ((Boolean) this.f6551j.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: q0 */
    public Method mo3348q0(Class cls) throws NoSuchMethodException, SecurityException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p090l2.C1358h, p048g.AbstractC0836a
    /* renamed from: u */
    public final Typeface mo2515u(Context context, C1185f c1185f, Resources resources, int i7) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if (this.f6549h == null) {
            return super.mo2515u(context, c1185f, resources, i7);
        }
        try {
            objNewInstance = this.f6548g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            C1186g[] c1186gArr = c1185f.f6111a;
            int length = c1186gArr.length;
            int i8 = 0;
            while (true) {
                if (i8 < length) {
                    C1186g c1186g = c1186gArr[i8];
                    Context context2 = context;
                    if (m3345m0(context2, objNewInstance, c1186g.f6112a, c1186g.f6116e, c1186g.f6113b, c1186g.f6114c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c1186g.f6115d))) {
                        i8++;
                        context = context2;
                    } else {
                        try {
                            this.f6552k.invoke(objNewInstance, null);
                            break;
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                } else if (m3347o0(objNewInstance)) {
                    return mo3346n0(objNewInstance);
                }
            }
        }
        return null;
    }

    @Override // p090l2.C1358h, p048g.AbstractC0836a
    /* renamed from: v */
    public final Typeface mo2516v(Context context, C1701g[] c1701gArr, int i7) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        Typeface typefaceMo3346n0;
        boolean zBooleanValue;
        if (c1701gArr.length >= 1) {
            try {
                if (this.f6549h != null) {
                    HashMap map = new HashMap();
                    for (C1701g c1701g : c1701gArr) {
                        if (c1701g.f7324e == 0) {
                            Uri uri = c1701g.f7320a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, AbstractC0836a.m2473T(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f6548g.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = c1701gArr.length;
                        int i8 = 0;
                        boolean z6 = false;
                        while (true) {
                            Method method = this.f6552k;
                            if (i8 < length) {
                                C1701g c1701g2 = c1701gArr[i8];
                                ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c1701g2.f7320a);
                                if (byteBuffer != null) {
                                    try {
                                        zBooleanValue = ((Boolean) this.f6550i.invoke(objNewInstance, byteBuffer, Integer.valueOf(c1701g2.f7321b), null, Integer.valueOf(c1701g2.f7322c), Integer.valueOf(c1701g2.f7323d ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        zBooleanValue = false;
                                    }
                                    if (!zBooleanValue) {
                                        method.invoke(objNewInstance, null);
                                        break;
                                    }
                                    z6 = true;
                                }
                                i8++;
                                z6 = z6;
                            } else if (!z6) {
                                method.invoke(objNewInstance, null);
                            } else if (m3347o0(objNewInstance) && (typefaceMo3346n0 = mo3346n0(objNewInstance)) != null) {
                                return Typeface.create(typefaceMo3346n0, i7);
                            }
                        }
                    }
                } else {
                    C1701g c1701gMo2509C = mo2509C(i7, c1701gArr);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c1701gMo2509C.f7320a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c1701gMo2509C.f7322c).setItalic(c1701gMo2509C.f7323d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } finally {
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: x */
    public final Typeface mo2518x(Context context, Resources resources, int i7, String str, int i8) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if (this.f6549h == null) {
            return super.mo2518x(context, resources, i7, str, i8);
        }
        try {
            objNewInstance = this.f6548g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!m3345m0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f6552k.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (m3347o0(objNewInstance)) {
                return mo3346n0(objNewInstance);
            }
        }
        return null;
    }
}
