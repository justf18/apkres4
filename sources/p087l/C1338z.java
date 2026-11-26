package p087l;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0232l;
import androidx.emoji2.text.C0241u;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p001a0.C0001a;
import p032e.AbstractC0735a;
import p052g3.C0847b;
import p052g3.C0850e;
import p052g3.C0853h;
import p052g3.C0854i;
import p098m2.AbstractC1432f;
import p098m2.InterfaceC1431e;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.z */
/* loaded from: classes.dex */
public class C1338z {

    /* renamed from: d */
    public static final int[] f6487d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final /* synthetic */ int f6488a = 2;

    /* renamed from: b */
    public View f6489b;

    /* renamed from: c */
    public Object f6490c;

    public /* synthetic */ C1338z() {
    }

    /* renamed from: a */
    public KeyListener m3274a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0170o2) ((C0001a) this.f6490c).f9d).getClass();
        if (keyListener instanceof C0850e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C0850e(keyListener);
    }

    /* renamed from: b */
    public void mo3133b(AttributeSet attributeSet, int i7) {
        switch (this.f6488a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f6489b;
                C0241u c0241uM845P = C0241u.m845P(absSeekBar.getContext(), attributeSet, f6487d, i7);
                Drawable drawableM848B = c0241uM845P.m848B(0);
                if (drawableM848B != null) {
                    if (drawableM848B instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableM848B;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i8 = 0; i8 < numberOfFrames; i8++) {
                            Drawable drawableM3277e = m3277e(animationDrawable.getFrame(i8), true);
                            drawableM3277e.setLevel(10000);
                            animationDrawable2.addFrame(drawableM3277e, animationDrawable.getDuration(i8));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableM848B = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableM848B);
                }
                Drawable drawableM848B2 = c0241uM845P.m848B(1);
                if (drawableM848B2 != null) {
                    absSeekBar.setProgressDrawable(m3277e(drawableM848B2, false));
                }
                c0241uM845P.m863S();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f6489b).getContext().obtainStyledAttributes(attributeSet, AbstractC0735a.f4720j, i7, 0);
                try {
                    boolean z6 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
                    typedArrayObtainStyledAttributes.recycle();
                    m3276d(z6);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    /* renamed from: c */
    public C0847b m3275c(InputConnection inputConnection, EditorInfo editorInfo) {
        C0001a c0001a = (C0001a) this.f6490c;
        if (inputConnection == null) {
            c0001a.getClass();
            inputConnection = null;
        } else {
            C0170o2 c0170o2 = (C0170o2) c0001a.f9d;
            c0170o2.getClass();
            if (!(inputConnection instanceof C0847b)) {
                inputConnection = new C0847b((EditText) c0170o2.f862d, inputConnection, editorInfo);
            }
        }
        return (C0847b) inputConnection;
    }

    /* renamed from: d */
    public void m3276d(boolean z6) {
        C0854i c0854i = (C0854i) ((C0170o2) ((C0001a) this.f6490c).f9d).f863e;
        if (c0854i.f5238e != z6) {
            if (c0854i.f5237d != null) {
                C0232l c0232lM828a = C0232l.m828a();
                C0853h c0853h = c0854i.f5237d;
                c0232lM828a.getClass();
                AbstractC1593j.m3777k("initCallback cannot be null", c0853h);
                ReentrantReadWriteLock reentrantReadWriteLock = c0232lM828a.f1422a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c0232lM828a.f1423b.remove(c0853h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c0854i.f5238e = z6;
            if (z6) {
                C0854i.m2532a(c0854i.f5236c, C0232l.m828a().m829b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Drawable m3277e(Drawable drawable, boolean z6) {
        if (drawable instanceof InterfaceC1431e) {
            ((AbstractC1432f) ((InterfaceC1431e) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i7 = 0; i7 < numberOfLayers; i7++) {
                    int id = layerDrawable.getId(i7);
                    drawableArr[i7] = m3277e(layerDrawable.getDrawable(i7), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i8 = 0; i8 < numberOfLayers; i8++) {
                    layerDrawable2.setId(i8, layerDrawable.getId(i8));
                    layerDrawable2.setLayerGravity(i8, layerDrawable.getLayerGravity(i8));
                    layerDrawable2.setLayerWidth(i8, layerDrawable.getLayerWidth(i8));
                    layerDrawable2.setLayerHeight(i8, layerDrawable.getLayerHeight(i8));
                    layerDrawable2.setLayerInsetLeft(i8, layerDrawable.getLayerInsetLeft(i8));
                    layerDrawable2.setLayerInsetRight(i8, layerDrawable.getLayerInsetRight(i8));
                    layerDrawable2.setLayerInsetTop(i8, layerDrawable.getLayerInsetTop(i8));
                    layerDrawable2.setLayerInsetBottom(i8, layerDrawable.getLayerInsetBottom(i8));
                    layerDrawable2.setLayerInsetStart(i8, layerDrawable.getLayerInsetStart(i8));
                    layerDrawable2.setLayerInsetEnd(i8, layerDrawable.getLayerInsetEnd(i8));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f6490c) == null) {
                    this.f6490c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z6 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C1338z(AbsSeekBar absSeekBar) {
        this.f6489b = absSeekBar;
    }

    public C1338z(EditText editText) {
        this.f6489b = editText;
        this.f6490c = new C0001a(editText);
    }
}
