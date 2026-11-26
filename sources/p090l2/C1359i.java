package p090l2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import p048g.AbstractC0836a;
import p083k2.C1185f;
import p083k2.C1186g;
import p126q.C1673t;
import p129q2.C1701g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.i */
/* loaded from: classes.dex */
public final class C1359i extends AbstractC0836a {

    /* renamed from: a */
    public static final Class f6543a;

    /* renamed from: b */
    public static final Constructor f6544b;

    /* renamed from: c */
    public static final Method f6545c;

    /* renamed from: d */
    public static final Method f6546d;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            method2 = null;
        }
        f6544b = constructor;
        f6543a = cls;
        f6545c = method2;
        f6546d = method;
    }

    /* renamed from: k0 */
    public static boolean m3342k0(Object obj, ByteBuffer byteBuffer, int i7, int i8, boolean z6) {
        try {
            return ((Boolean) f6545c.invoke(obj, byteBuffer, Integer.valueOf(i7), null, Integer.valueOf(i8), Boolean.valueOf(z6))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: l0 */
    public static Typeface m3343l0(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f6543a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f6546d.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: u */
    public final Typeface mo2515u(Context context, C1185f c1185f, Resources resources, int i7) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f6544b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (C1186g c1186g : c1185f.f6111a) {
                int i8 = c1186g.f6117f;
                File fileM2467M = AbstractC0836a.m2467M(context);
                if (fileM2467M != null) {
                    try {
                        if (AbstractC0836a.m2503q(fileM2467M, resources, i8)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileM2467M);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                } finally {
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                            if (map != null && m3342k0(objNewInstance, map, c1186g.f6116e, c1186g.f6113b, c1186g.f6114c)) {
                            }
                        }
                    } finally {
                        fileM2467M.delete();
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return m3343l0(objNewInstance);
        }
        return null;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: v */
    public final Typeface mo2516v(Context context, C1701g[] c1701gArr, int i7) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        try {
            objNewInstance = f6544b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int i8 = 0;
            C1673t c1673t = new C1673t(0);
            int length = c1701gArr.length;
            while (true) {
                if (i8 < length) {
                    C1701g c1701g = c1701gArr[i8];
                    Uri uri = c1701g.f7320a;
                    ByteBuffer byteBufferM2473T = (ByteBuffer) c1673t.get(uri);
                    if (byteBufferM2473T == null) {
                        byteBufferM2473T = AbstractC0836a.m2473T(context, uri);
                        c1673t.put(uri, byteBufferM2473T);
                    }
                    if (byteBufferM2473T == null || !m3342k0(objNewInstance, byteBufferM2473T, c1701g.f7321b, c1701g.f7322c, c1701g.f7323d)) {
                        break;
                    }
                    i8++;
                } else {
                    Typeface typefaceM3343l0 = m3343l0(objNewInstance);
                    if (typefaceM3343l0 != null) {
                        return Typeface.create(typefaceM3343l0, i7);
                    }
                }
            }
        }
        return null;
    }
}
