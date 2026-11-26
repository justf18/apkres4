package com.sekolah.cbt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SudokuGameEngine extends View {

    /* renamed from: c */
    public InterfaceC2210c f4140c;

    /* renamed from: d */
    public InterfaceC2208a f4141d;

    /* renamed from: e */
    public final int[][] f4142e;

    /* renamed from: f */
    public final boolean[][] f4143f;

    /* renamed from: g */
    public int f4144g;

    /* renamed from: h */
    public int f4145h;

    /* renamed from: i */
    public final Paint f4146i;

    /* renamed from: j */
    public final int[][] f4147j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SudokuGameEngine(Context context) {
        this(context, null, 6, 0);
        AbstractC2326h.m5099e("context", context);
    }

    public final InterfaceC2208a getOnGameOver() {
        return this.f4141d;
    }

    public final InterfaceC2210c getOnScoreUpdated() {
        return this.f4140c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        AbstractC2326h.m5099e("canvas", canvas);
        super.onDraw(canvas);
        canvas.drawColor(-1);
        float width = getWidth() / 9.0f;
        float height = getHeight() / 9.0f;
        int i7 = this.f4144g;
        Paint paint = this.f4146i;
        if (i7 == -1 || this.f4145h == -1) {
            canvas2 = canvas;
        } else {
            paint.setColor(Color.parseColor("#FEF08A"));
            paint.setStyle(Paint.Style.FILL);
            canvas2 = canvas;
            canvas2.drawRect(this.f4145h * width, this.f4144g * height, (r0 + 1) * width, (r2 + 1) * height, paint);
        }
        paint.setStyle(Paint.Style.STROKE);
        for (int i8 = 0; i8 < 10; i8++) {
            if (i8 % 3 == 0) {
                paint.setColor(Color.parseColor("#0F172A"));
                paint.setStrokeWidth(6.0f);
            } else {
                paint.setColor(Color.parseColor("#94A3B8"));
                paint.setStrokeWidth(2.0f);
            }
            float f7 = i8;
            float f8 = f7 * width;
            canvas2.drawLine(f8, 0.0f, f8, getHeight(), paint);
            float f9 = f7 * height;
            canvas2.drawLine(0.0f, f9, getWidth(), f9, paint);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(0.45f * height);
        paint.setFakeBoldText(true);
        paint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f10 = (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
        for (int i9 = 0; i9 < 9; i9++) {
            for (int i10 = 0; i10 < 9; i10++) {
                int i11 = this.f4142e[i9][i10];
                if (i11 != 0) {
                    paint.setColor(this.f4143f[i9][i10] ? Color.parseColor("#0F172A") : Color.parseColor("#0284C7"));
                    canvas2.drawText(String.valueOf(i11), (width / 2.0f) + (i10 * width), ((height / 2.0f) + (i9 * height)) - f10, paint);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC2326h.m5099e("event", motionEvent);
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        int x5 = (int) (motionEvent.getX() / (getWidth() / 9.0f));
        int y6 = (int) (motionEvent.getY() / (getHeight() / 9.0f));
        if (y6 < 0 || y6 >= 9 || x5 < 0 || x5 >= 9) {
            return true;
        }
        this.f4144g = y6;
        this.f4145h = x5;
        invalidate();
        return true;
    }

    public final void setOnGameOver(InterfaceC2208a interfaceC2208a) {
        this.f4141d = interfaceC2208a;
    }

    public final void setOnScoreUpdated(InterfaceC2210c interfaceC2210c) {
        this.f4140c = interfaceC2210c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SudokuGameEngine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        AbstractC2326h.m5099e("context", context);
    }

    public /* synthetic */ SudokuGameEngine(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SudokuGameEngine(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        AbstractC2326h.m5099e("context", context);
        int[][] iArr = new int[9][];
        for (int i8 = 0; i8 < 9; i8++) {
            int[] iArr2 = new int[9];
            for (int i9 = 0; i9 < 9; i9++) {
                iArr2[i9] = 0;
            }
            iArr[i8] = iArr2;
        }
        this.f4142e = iArr;
        boolean[][] zArr = new boolean[9][];
        for (int i10 = 0; i10 < 9; i10++) {
            boolean[] zArr2 = new boolean[9];
            for (int i11 = 0; i11 < 9; i11++) {
                zArr2[i11] = false;
            }
            zArr[i10] = zArr2;
        }
        this.f4143f = zArr;
        this.f4144g = -1;
        this.f4145h = -1;
        this.f4146i = new Paint(1);
        this.f4147j = new int[][]{new int[]{5, 3, 0, 0, 7, 0, 0, 0, 0}, new int[]{6, 0, 0, 1, 9, 5, 0, 0, 0}, new int[]{0, 9, 8, 0, 0, 0, 0, 6, 0}, new int[]{8, 0, 0, 0, 6, 0, 0, 0, 3}, new int[]{4, 0, 0, 8, 0, 3, 0, 0, 1}, new int[]{7, 0, 0, 0, 2, 0, 0, 0, 6}, new int[]{0, 6, 0, 0, 0, 0, 2, 8, 0}, new int[]{0, 0, 0, 4, 1, 9, 0, 0, 5}, new int[]{0, 0, 0, 0, 8, 0, 0, 7, 9}};
    }
}
