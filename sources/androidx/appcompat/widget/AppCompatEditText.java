package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.C0343b;
import com.sekolah.cbt.R;
import p087l.AbstractC1221a0;
import p087l.AbstractC1281m0;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1311s0;
import p087l.C1326w;
import p087l.C1338z;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p151t2.AbstractC1945z0;
import p151t2.C1880f;
import p151t2.C1888h;
import p151t2.InterfaceC1876e;
import p151t2.InterfaceC1941y;
import p177x2.C2154u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements InterfaceC1941y {

    /* renamed from: c */
    public final C0343b f325c;

    /* renamed from: d */
    public final C1311s0 f326d;

    /* renamed from: e */
    public final C1338z f327e;

    /* renamed from: f */
    public final C2154u f328f;

    /* renamed from: g */
    public final C1338z f329g;

    /* renamed from: h */
    public C1326w f330h;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    private C1326w getSuperCaller() {
        if (this.f330h == null) {
            this.f330h = new C1326w(this);
        }
        return this.f330h;
    }

    @Override // p151t2.InterfaceC1941y
    /* renamed from: a */
    public final C1888h mo219a(C1888h c1888h) {
        return this.f328f.m4802a(this, c1888h);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f326d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f326d.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f326d.m3224e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1338z c1338z;
        if (Build.VERSION.SDK_INT >= 28 || (c1338z = this.f327e) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1338z.f6490c;
        return textClassifier == null ? AbstractC1281m0.m3201a((TextView) c1338z.f6489b) : textClassifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0118 A[PHI: r3
  0x0118: PHI (r3v10 java.lang.String[]) = (r3v5 java.lang.String[]), (r3v11 java.lang.String[]) binds: [B:76:0x012b, B:68:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0132  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r18) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatEditText.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zM3129a = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && AbstractC1945z0.m4465g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zM3129a = AbstractC1221a0.m3129a(dragEvent, this, activity);
            }
        }
        if (zM3129a) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i7) {
        InterfaceC1876e c1732b;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31 || AbstractC1945z0.m4465g(this) == null || !(i7 == 16908322 || i7 == 16908337)) {
            return super.onTextContextMenuItem(i7);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i8 >= 31) {
                c1732b = new C1732b(primaryClip, 1);
            } else {
                C1880f c1880f = new C1880f();
                c1880f.f7807d = primaryClip;
                c1880f.f7808e = 1;
                c1732b = c1880f;
            }
            c1732b.mo4031j(i7 == 16908322 ? 0 : 1);
            AbstractC1945z0.m4469k(this, c1732b.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f326d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f326d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1593j.m3788r0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        this.f329g.m3276d(z6);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f329g.m3274a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f325c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f326d;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f326d;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        super.setTextAppearance(context, i7);
        C1311s0 c1311s0 = this.f326d;
        if (c1311s0 != null) {
            c1311s0.m3226g(context, i7);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1338z c1338z;
        if (Build.VERSION.SDK_INT >= 28 || (c1338z = this.f327e) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1338z.f6490c = textClassifier;
        }
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        AbstractC1337y2.m3270a(this, getContext());
        C0343b c0343b = new C0343b(this);
        this.f325c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f326d = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        c1311s0.m3222b();
        C1338z c1338z = new C1338z();
        c1338z.f6489b = this;
        this.f327e = c1338z;
        this.f328f = new C2154u();
        C1338z c1338z2 = new C1338z(this);
        this.f329g = c1338z2;
        c1338z2.mo3133b(attributeSet, i7);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerM3274a = c1338z2.m3274a(keyListener);
        if (keyListenerM3274a == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM3274a);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }
}
