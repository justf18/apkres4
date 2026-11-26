package p090l2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p048g.AbstractC0836a;
import p083k2.C1185f;
import p083k2.C1186g;
import p129q2.C1701g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.h */
/* loaded from: classes.dex */
public class C1358h extends AbstractC0836a {

    /* renamed from: a */
    public static Class f6538a = null;

    /* renamed from: b */
    public static Constructor f6539b = null;

    /* renamed from: c */
    public static Method f6540c = null;

    /* renamed from: d */
    public static Method f6541d = null;

    /* renamed from: e */
    public static boolean f6542e = false;

    /* renamed from: k0 */
    public static boolean m3340k0(Object obj, String str, int i7, boolean z6) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        m3341l0();
        try {
            return ((Boolean) f6540c.invoke(obj, str, Integer.valueOf(i7), Boolean.valueOf(z6))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* renamed from: l0 */
    public static void m3341l0() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f6542e) {
            return;
        }
        f6542e = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f6539b = constructor;
        f6538a = cls;
        f6540c = method2;
        f6541d = method;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: u */
    public Typeface mo2515u(Context context, C1185f c1185f, Resources resources, int i7) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        m3341l0();
        try {
            Object objNewInstance = f6539b.newInstance(null);
            for (C1186g c1186g : c1185f.f6111a) {
                File fileM2467M = AbstractC0836a.m2467M(context);
                if (fileM2467M == null) {
                    return null;
                }
                try {
                    if (!AbstractC0836a.m2503q(fileM2467M, resources, c1186g.f6117f)) {
                        return null;
                    }
                    if (!m3340k0(objNewInstance, fileM2467M.getPath(), c1186g.f6113b, c1186g.f6114c)) {
                        return null;
                    }
                    fileM2467M.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileM2467M.delete();
                }
            }
            m3341l0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f6538a, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f6541d.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: v */
    public Typeface mo2516v(Context context, C1701g[] c1701gArr, int i7) throws IOException {
        String str;
        if (c1701gArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(mo2509C(i7, c1701gArr).f7320a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                        } catch (ErrnoException unused) {
                        }
                        File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        if (file != null && file.canRead()) {
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceCreateFromFile;
                        }
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        try {
                            Typeface typefaceMo2517w = mo2517w(context, fileInputStream);
                            fileInputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceMo2517w;
                        } finally {
                        }
                    } finally {
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
