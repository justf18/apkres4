package p062h5;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.datepicker.ViewOnClickListenerC0590n;
import com.sekolah.cbt.R;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.u */
/* loaded from: classes.dex */
public final class C0961u extends AbstractC0955o {

    /* renamed from: e */
    public final int f5497e;

    /* renamed from: f */
    public EditText f5498f;

    /* renamed from: g */
    public final ViewOnClickListenerC0590n f5499g;

    public C0961u(C0954n c0954n, int i7) {
        super(c0954n);
        this.f5497e = R.drawable.design_password_eye;
        this.f5499g = new ViewOnClickListenerC0590n(3, this);
        if (i7 != 0) {
            this.f5497e = i7;
        }
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: b */
    public final void mo2677b() {
        m2679p();
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: c */
    public final int mo2641c() {
        return R.string.password_toggle_content_description;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: d */
    public final int mo2642d() {
        return this.f5497e;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: f */
    public final View.OnClickListener mo2644f() {
        return this.f5499g;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: j */
    public final boolean mo2678j() {
        return true;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: k */
    public final boolean mo2655k() {
        EditText editText = this.f5498f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: l */
    public final void mo2646l(EditText editText) {
        this.f5498f = editText;
        m2679p();
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: q */
    public final void mo2648q() {
        EditText editText = this.f5498f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f5498f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: r */
    public final void mo2649r() {
        EditText editText = this.f5498f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
