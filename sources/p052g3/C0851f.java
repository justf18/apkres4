package p052g3;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.f */
/* loaded from: classes.dex */
public final class C0851f extends AbstractC0836a {

    /* renamed from: a */
    public final TextView f5230a;

    /* renamed from: b */
    public final C0849d f5231b;

    /* renamed from: c */
    public boolean f5232c = true;

    public C0851f(TextView textView) {
        this.f5230a = textView;
        this.f5231b = new C0849d(textView);
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: I */
    public final InputFilter[] mo2510I(InputFilter[] inputFilterArr) {
        if (!this.f5232c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i7 = 0; i7 < inputFilterArr.length; i7++) {
                InputFilter inputFilter = inputFilterArr[i7];
                if (inputFilter instanceof C0849d) {
                    sparseArray.put(i7, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i8 = 0;
            for (int i9 = 0; i9 < length; i9++) {
                if (sparseArray.indexOfKey(i9) < 0) {
                    inputFilterArr2[i8] = inputFilterArr[i9];
                    i8++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i10 = 0;
        while (true) {
            C0849d c0849d = this.f5231b;
            if (i10 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c0849d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i10] == c0849d) {
                return inputFilterArr;
            }
            i10++;
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: O */
    public final boolean mo2511O() {
        return this.f5232c;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: X */
    public final void mo2512X(boolean z6) {
        if (z6) {
            TextView textView = this.f5230a;
            textView.setTransformationMethod(mo2514j0(textView.getTransformationMethod()));
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: Y */
    public final void mo2513Y(boolean z6) {
        this.f5232c = z6;
        TextView textView = this.f5230a;
        textView.setTransformationMethod(mo2514j0(textView.getTransformationMethod()));
        textView.setFilters(mo2510I(textView.getFilters()));
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: j0 */
    public final TransformationMethod mo2514j0(TransformationMethod transformationMethod) {
        return this.f5232c ? ((transformationMethod instanceof C0855j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C0855j(transformationMethod) : transformationMethod instanceof C0855j ? ((C0855j) transformationMethod).f5239c : transformationMethod;
    }
}
