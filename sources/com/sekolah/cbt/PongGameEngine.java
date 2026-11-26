package com.sekolah.cbt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.activity.AbstractC0068h;
import androidx.fragment.app.C0277p;
import java.util.ArrayList;
import p000a.AbstractC0000a;
import p022c6.AbstractC0567d;
import p022c6.C0566c;
import p093l5.C1381d;
import p121p1.AbstractC1593j;
import p146s5.InterfaceC1847a;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;
import p193z5.C2330l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class PongGameEngine extends View {

    /* renamed from: A */
    public int f4046A;

    /* renamed from: B */
    public int f4047B;

    /* renamed from: C */
    public int f4048C;

    /* renamed from: D */
    public int f4049D;

    /* renamed from: E */
    public int f4050E;

    /* renamed from: F */
    public int f4051F;

    /* renamed from: G */
    public int f4052G;

    /* renamed from: H */
    public final ArrayList f4053H;

    /* renamed from: I */
    public final ArrayList f4054I;

    /* renamed from: J */
    public final ArrayList f4055J;

    /* renamed from: K */
    public final ArrayList f4056K;

    /* renamed from: L */
    public final int f4057L;

    /* renamed from: M */
    public final int[] f4058M;

    /* renamed from: N */
    public final Path f4059N;

    /* renamed from: O */
    public final Paint f4060O;

    /* renamed from: P */
    public final Paint f4061P;

    /* renamed from: Q */
    public final Paint f4062Q;

    /* renamed from: R */
    public final Paint f4063R;

    /* renamed from: S */
    public final Paint f4064S;

    /* renamed from: T */
    public final Paint f4065T;

    /* renamed from: U */
    public final Paint f4066U;

    /* renamed from: V */
    public final Paint f4067V;

    /* renamed from: W */
    public final Paint f4068W;

    /* renamed from: a0 */
    public final Paint f4069a0;

    /* renamed from: b0 */
    public final Paint f4070b0;

    /* renamed from: c */
    public InterfaceC2212e f4071c;

    /* renamed from: c0 */
    public final Paint f4072c0;

    /* renamed from: d */
    public InterfaceC2208a f4073d;

    /* renamed from: d0 */
    public Bitmap f4074d0;

    /* renamed from: e */
    public final Handler f4075e;

    /* renamed from: e0 */
    public final float f4076e0;

    /* renamed from: f */
    public boolean f4077f;

    /* renamed from: f0 */
    public final float f4078f0;

    /* renamed from: g */
    public final long f4079g;

    /* renamed from: g0 */
    public final float f4080g0;

    /* renamed from: h */
    public float f4081h;

    /* renamed from: h0 */
    public final float f4082h0;

    /* renamed from: i */
    public float f4083i;

    /* renamed from: i0 */
    public final PongGameEngine$gameLoop$1 f4084i0;

    /* renamed from: j */
    public float f4085j;

    /* renamed from: k */
    public float f4086k;

    /* renamed from: l */
    public float f4087l;

    /* renamed from: m */
    public final float f4088m;

    /* renamed from: n */
    public final ArrayList f4089n;

    /* renamed from: o */
    public final float f4090o;

    /* renamed from: p */
    public final float f4091p;

    /* renamed from: q */
    public final float f4092q;

    /* renamed from: r */
    public final float f4093r;

    /* renamed from: s */
    public final float f4094s;

    /* renamed from: t */
    public float f4095t;

    /* renamed from: u */
    public int f4096u;

    /* renamed from: v */
    public boolean f4097v;

    /* renamed from: w */
    public boolean f4098w;

    /* renamed from: x */
    public int f4099x;

    /* renamed from: y */
    public int f4100y;

    /* renamed from: z */
    public int f4101z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Ball {
        private boolean stuck;

        /* renamed from: vx */
        private float f4102vx;

        /* renamed from: vy */
        private float f4103vy;

        /* renamed from: x */
        private float f4104x;

        /* renamed from: y */
        private float f4105y;

        public Ball(float f7, float f8, float f9, float f10, boolean z6) {
            this.f4104x = f7;
            this.f4105y = f8;
            this.f4102vx = f9;
            this.f4103vy = f10;
            this.stuck = z6;
        }

        public static /* synthetic */ Ball copy$default(Ball ball, float f7, float f8, float f9, float f10, boolean z6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                f7 = ball.f4104x;
            }
            if ((i7 & 2) != 0) {
                f8 = ball.f4105y;
            }
            if ((i7 & 4) != 0) {
                f9 = ball.f4102vx;
            }
            if ((i7 & 8) != 0) {
                f10 = ball.f4103vy;
            }
            if ((i7 & 16) != 0) {
                z6 = ball.stuck;
            }
            boolean z7 = z6;
            float f11 = f9;
            return ball.copy(f7, f8, f11, f10, z7);
        }

        public final float component1() {
            return this.f4104x;
        }

        public final float component2() {
            return this.f4105y;
        }

        public final float component3() {
            return this.f4102vx;
        }

        public final float component4() {
            return this.f4103vy;
        }

        public final boolean component5() {
            return this.stuck;
        }

        public final Ball copy(float f7, float f8, float f9, float f10, boolean z6) {
            return new Ball(f7, f8, f9, f10, z6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ball)) {
                return false;
            }
            Ball ball = (Ball) obj;
            return Float.compare(this.f4104x, ball.f4104x) == 0 && Float.compare(this.f4105y, ball.f4105y) == 0 && Float.compare(this.f4102vx, ball.f4102vx) == 0 && Float.compare(this.f4103vy, ball.f4103vy) == 0 && this.stuck == ball.stuck;
        }

        public final boolean getStuck() {
            return this.stuck;
        }

        public final float getVx() {
            return this.f4102vx;
        }

        public final float getVy() {
            return this.f4103vy;
        }

        public final float getX() {
            return this.f4104x;
        }

        public final float getY() {
            return this.f4105y;
        }

        public int hashCode() {
            return Boolean.hashCode(this.stuck) + AbstractC0068h.m145e(AbstractC0068h.m145e(AbstractC0068h.m145e(Float.hashCode(this.f4104x) * 31, this.f4105y, 31), this.f4102vx, 31), this.f4103vy, 31);
        }

        public final void setStuck(boolean z6) {
            this.stuck = z6;
        }

        public final void setVx(float f7) {
            this.f4102vx = f7;
        }

        public final void setVy(float f7) {
            this.f4103vy = f7;
        }

        public final void setX(float f7) {
            this.f4104x = f7;
        }

        public final void setY(float f7) {
            this.f4105y = f7;
        }

        public String toString() {
            return "Ball(x=" + this.f4104x + ", y=" + this.f4105y + ", vx=" + this.f4102vx + ", vy=" + this.f4103vy + ", stuck=" + this.stuck + ")";
        }

        public /* synthetic */ Ball(float f7, float f8, float f9, float f10, boolean z6, int i7, AbstractC2323e abstractC2323e) {
            this(f7, f8, f9, f10, (i7 & 16) != 0 ? false : z6);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Brick {
        public static final int $stable = 8;
        private final int color;
        private final float height;

        /* renamed from: hp */
        private int f4106hp;
        private final int maxHp;
        private final BrickShape shape;
        private final float width;

        /* renamed from: x */
        private float f4107x;

        /* renamed from: y */
        private float f4108y;

        public Brick(float f7, float f8, float f9, float f10, int i7, int i8, int i9, BrickShape brickShape) {
            AbstractC2326h.m5099e("shape", brickShape);
            this.f4107x = f7;
            this.f4108y = f8;
            this.width = f9;
            this.height = f10;
            this.f4106hp = i7;
            this.maxHp = i8;
            this.color = i9;
            this.shape = brickShape;
        }

        public static /* synthetic */ Brick copy$default(Brick brick, float f7, float f8, float f9, float f10, int i7, int i8, int i9, BrickShape brickShape, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f7 = brick.f4107x;
            }
            if ((i10 & 2) != 0) {
                f8 = brick.f4108y;
            }
            if ((i10 & 4) != 0) {
                f9 = brick.width;
            }
            if ((i10 & 8) != 0) {
                f10 = brick.height;
            }
            if ((i10 & 16) != 0) {
                i7 = brick.f4106hp;
            }
            if ((i10 & 32) != 0) {
                i8 = brick.maxHp;
            }
            if ((i10 & 64) != 0) {
                i9 = brick.color;
            }
            if ((i10 & 128) != 0) {
                brickShape = brick.shape;
            }
            int i11 = i9;
            BrickShape brickShape2 = brickShape;
            int i12 = i7;
            int i13 = i8;
            return brick.copy(f7, f8, f9, f10, i12, i13, i11, brickShape2);
        }

        public final float component1() {
            return this.f4107x;
        }

        public final float component2() {
            return this.f4108y;
        }

        public final float component3() {
            return this.width;
        }

        public final float component4() {
            return this.height;
        }

        public final int component5() {
            return this.f4106hp;
        }

        public final int component6() {
            return this.maxHp;
        }

        public final int component7() {
            return this.color;
        }

        public final BrickShape component8() {
            return this.shape;
        }

        public final Brick copy(float f7, float f8, float f9, float f10, int i7, int i8, int i9, BrickShape brickShape) {
            AbstractC2326h.m5099e("shape", brickShape);
            return new Brick(f7, f8, f9, f10, i7, i8, i9, brickShape);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Brick)) {
                return false;
            }
            Brick brick = (Brick) obj;
            return Float.compare(this.f4107x, brick.f4107x) == 0 && Float.compare(this.f4108y, brick.f4108y) == 0 && Float.compare(this.width, brick.width) == 0 && Float.compare(this.height, brick.height) == 0 && this.f4106hp == brick.f4106hp && this.maxHp == brick.maxHp && this.color == brick.color && this.shape == brick.shape;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getHeight() {
            return this.height;
        }

        public final int getHp() {
            return this.f4106hp;
        }

        public final int getMaxHp() {
            return this.maxHp;
        }

        public final BrickShape getShape() {
            return this.shape;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.f4107x;
        }

        public final float getY() {
            return this.f4108y;
        }

        public int hashCode() {
            return this.shape.hashCode() + AbstractC0068h.m146f(this.color, AbstractC0068h.m146f(this.maxHp, AbstractC0068h.m146f(this.f4106hp, AbstractC0068h.m145e(AbstractC0068h.m145e(AbstractC0068h.m145e(Float.hashCode(this.f4107x) * 31, this.f4108y, 31), this.width, 31), this.height, 31), 31), 31), 31);
        }

        public final void setHp(int i7) {
            this.f4106hp = i7;
        }

        public final void setX(float f7) {
            this.f4107x = f7;
        }

        public final void setY(float f7) {
            this.f4108y = f7;
        }

        public String toString() {
            return "Brick(x=" + this.f4107x + ", y=" + this.f4108y + ", width=" + this.width + ", height=" + this.height + ", hp=" + this.f4106hp + ", maxHp=" + this.maxHp + ", color=" + this.color + ", shape=" + this.shape + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class BrickShape {
        private static final /* synthetic */ InterfaceC1847a $ENTRIES;
        private static final /* synthetic */ BrickShape[] $VALUES;
        public static final BrickShape SQUARE = new BrickShape("SQUARE", 0);
        public static final BrickShape TRIANGLE_LEFT = new BrickShape("TRIANGLE_LEFT", 1);
        public static final BrickShape TRIANGLE_RIGHT = new BrickShape("TRIANGLE_RIGHT", 2);
        public static final BrickShape CIRCLE = new BrickShape("CIRCLE", 3);
        public static final BrickShape DIAMOND = new BrickShape("DIAMOND", 4);
        public static final BrickShape HEXAGON = new BrickShape("HEXAGON", 5);

        private static final /* synthetic */ BrickShape[] $values() {
            return new BrickShape[]{SQUARE, TRIANGLE_LEFT, TRIANGLE_RIGHT, CIRCLE, DIAMOND, HEXAGON};
        }

        static {
            BrickShape[] brickShapeArr$values = $values();
            $VALUES = brickShapeArr$values;
            $ENTRIES = AbstractC1593j.m3787r(brickShapeArr$values);
        }

        private BrickShape(String str, int i7) {
        }

        public static InterfaceC1847a getEntries() {
            return $ENTRIES;
        }

        public static BrickShape valueOf(String str) {
            return (BrickShape) Enum.valueOf(BrickShape.class, str);
        }

        public static BrickShape[] values() {
            return (BrickShape[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Floater {
        public static final int $stable = 8;
        private int alpha;
        private final int color;
        private final String text;

        /* renamed from: x */
        private float f4109x;

        /* renamed from: y */
        private float f4110y;

        public Floater(float f7, float f8, int i7, String str, int i8) {
            AbstractC2326h.m5099e("text", str);
            this.f4109x = f7;
            this.f4110y = f8;
            this.alpha = i7;
            this.text = str;
            this.color = i8;
        }

        public static /* synthetic */ Floater copy$default(Floater floater, float f7, float f8, int i7, String str, int i8, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                f7 = floater.f4109x;
            }
            if ((i9 & 2) != 0) {
                f8 = floater.f4110y;
            }
            if ((i9 & 4) != 0) {
                i7 = floater.alpha;
            }
            if ((i9 & 8) != 0) {
                str = floater.text;
            }
            if ((i9 & 16) != 0) {
                i8 = floater.color;
            }
            int i10 = i8;
            int i11 = i7;
            return floater.copy(f7, f8, i11, str, i10);
        }

        public final float component1() {
            return this.f4109x;
        }

        public final float component2() {
            return this.f4110y;
        }

        public final int component3() {
            return this.alpha;
        }

        public final String component4() {
            return this.text;
        }

        public final int component5() {
            return this.color;
        }

        public final Floater copy(float f7, float f8, int i7, String str, int i8) {
            AbstractC2326h.m5099e("text", str);
            return new Floater(f7, f8, i7, str, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Floater)) {
                return false;
            }
            Floater floater = (Floater) obj;
            return Float.compare(this.f4109x, floater.f4109x) == 0 && Float.compare(this.f4110y, floater.f4110y) == 0 && this.alpha == floater.alpha && AbstractC2326h.m5095a(this.text, floater.text) && this.color == floater.color;
        }

        public final int getAlpha() {
            return this.alpha;
        }

        public final int getColor() {
            return this.color;
        }

        public final String getText() {
            return this.text;
        }

        public final float getX() {
            return this.f4109x;
        }

        public final float getY() {
            return this.f4110y;
        }

        public int hashCode() {
            return Integer.hashCode(this.color) + ((this.text.hashCode() + AbstractC0068h.m146f(this.alpha, AbstractC0068h.m145e(Float.hashCode(this.f4109x) * 31, this.f4110y, 31), 31)) * 31);
        }

        public final void setAlpha(int i7) {
            this.alpha = i7;
        }

        public final void setX(float f7) {
            this.f4109x = f7;
        }

        public final void setY(float f7) {
            this.f4110y = f7;
        }

        public String toString() {
            float f7 = this.f4109x;
            float f8 = this.f4110y;
            int i7 = this.alpha;
            String str = this.text;
            int i8 = this.color;
            StringBuilder sb = new StringBuilder("Floater(x=");
            sb.append(f7);
            sb.append(", y=");
            sb.append(f8);
            sb.append(", alpha=");
            AbstractC2233g0.m4898e(sb, i7, ", text=", str, ", color=");
            sb.append(i8);
            sb.append(")");
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Particle {
        public static final int $stable = 8;
        private int alpha;
        private final int color;
        private final int decay;
        private final float gravity;
        private final float size;
        private final boolean square;

        /* renamed from: vx */
        private float f4111vx;

        /* renamed from: vy */
        private float f4112vy;

        /* renamed from: x */
        private float f4113x;

        /* renamed from: y */
        private float f4114y;

        public Particle(float f7, float f8, float f9, float f10, int i7, int i8, float f11, int i9, float f12, boolean z6) {
            this.f4113x = f7;
            this.f4114y = f8;
            this.f4111vx = f9;
            this.f4112vy = f10;
            this.alpha = i7;
            this.color = i8;
            this.size = f11;
            this.decay = i9;
            this.gravity = f12;
            this.square = z6;
        }

        public static /* synthetic */ Particle copy$default(Particle particle, float f7, float f8, float f9, float f10, int i7, int i8, float f11, int i9, float f12, boolean z6, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f7 = particle.f4113x;
            }
            if ((i10 & 2) != 0) {
                f8 = particle.f4114y;
            }
            if ((i10 & 4) != 0) {
                f9 = particle.f4111vx;
            }
            if ((i10 & 8) != 0) {
                f10 = particle.f4112vy;
            }
            if ((i10 & 16) != 0) {
                i7 = particle.alpha;
            }
            if ((i10 & 32) != 0) {
                i8 = particle.color;
            }
            if ((i10 & 64) != 0) {
                f11 = particle.size;
            }
            if ((i10 & 128) != 0) {
                i9 = particle.decay;
            }
            if ((i10 & 256) != 0) {
                f12 = particle.gravity;
            }
            if ((i10 & 512) != 0) {
                z6 = particle.square;
            }
            float f13 = f12;
            boolean z7 = z6;
            float f14 = f11;
            int i11 = i9;
            int i12 = i7;
            int i13 = i8;
            return particle.copy(f7, f8, f9, f10, i12, i13, f14, i11, f13, z7);
        }

        public final float component1() {
            return this.f4113x;
        }

        public final boolean component10() {
            return this.square;
        }

        public final float component2() {
            return this.f4114y;
        }

        public final float component3() {
            return this.f4111vx;
        }

        public final float component4() {
            return this.f4112vy;
        }

        public final int component5() {
            return this.alpha;
        }

        public final int component6() {
            return this.color;
        }

        public final float component7() {
            return this.size;
        }

        public final int component8() {
            return this.decay;
        }

        public final float component9() {
            return this.gravity;
        }

        public final Particle copy(float f7, float f8, float f9, float f10, int i7, int i8, float f11, int i9, float f12, boolean z6) {
            return new Particle(f7, f8, f9, f10, i7, i8, f11, i9, f12, z6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Particle)) {
                return false;
            }
            Particle particle = (Particle) obj;
            return Float.compare(this.f4113x, particle.f4113x) == 0 && Float.compare(this.f4114y, particle.f4114y) == 0 && Float.compare(this.f4111vx, particle.f4111vx) == 0 && Float.compare(this.f4112vy, particle.f4112vy) == 0 && this.alpha == particle.alpha && this.color == particle.color && Float.compare(this.size, particle.size) == 0 && this.decay == particle.decay && Float.compare(this.gravity, particle.gravity) == 0 && this.square == particle.square;
        }

        public final int getAlpha() {
            return this.alpha;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getDecay() {
            return this.decay;
        }

        public final float getGravity() {
            return this.gravity;
        }

        public final float getSize() {
            return this.size;
        }

        public final boolean getSquare() {
            return this.square;
        }

        public final float getVx() {
            return this.f4111vx;
        }

        public final float getVy() {
            return this.f4112vy;
        }

        public final float getX() {
            return this.f4113x;
        }

        public final float getY() {
            return this.f4114y;
        }

        public int hashCode() {
            return Boolean.hashCode(this.square) + AbstractC0068h.m145e(AbstractC0068h.m146f(this.decay, AbstractC0068h.m145e(AbstractC0068h.m146f(this.color, AbstractC0068h.m146f(this.alpha, AbstractC0068h.m145e(AbstractC0068h.m145e(AbstractC0068h.m145e(Float.hashCode(this.f4113x) * 31, this.f4114y, 31), this.f4111vx, 31), this.f4112vy, 31), 31), 31), this.size, 31), 31), this.gravity, 31);
        }

        public final void setAlpha(int i7) {
            this.alpha = i7;
        }

        public final void setVx(float f7) {
            this.f4111vx = f7;
        }

        public final void setVy(float f7) {
            this.f4112vy = f7;
        }

        public final void setX(float f7) {
            this.f4113x = f7;
        }

        public final void setY(float f7) {
            this.f4114y = f7;
        }

        public String toString() {
            return "Particle(x=" + this.f4113x + ", y=" + this.f4114y + ", vx=" + this.f4111vx + ", vy=" + this.f4112vy + ", alpha=" + this.alpha + ", color=" + this.color + ", size=" + this.size + ", decay=" + this.decay + ", gravity=" + this.gravity + ", square=" + this.square + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class PowerType {
        private static final /* synthetic */ InterfaceC1847a $ENTRIES;
        private static final /* synthetic */ PowerType[] $VALUES;
        public static final PowerType WIDE_PADDLE = new PowerType("WIDE_PADDLE", 0);
        public static final PowerType SLOW_BALL = new PowerType("SLOW_BALL", 1);
        public static final PowerType BOMB = new PowerType("BOMB", 2);
        public static final PowerType SHIELD = new PowerType("SHIELD", 3);
        public static final PowerType FIRE_BALL = new PowerType("FIRE_BALL", 4);
        public static final PowerType MULTI_BALL = new PowerType("MULTI_BALL", 5);
        public static final PowerType MAGNET = new PowerType("MAGNET", 6);
        public static final PowerType EXTRA_SHIELD = new PowerType("EXTRA_SHIELD", 7);

        private static final /* synthetic */ PowerType[] $values() {
            return new PowerType[]{WIDE_PADDLE, SLOW_BALL, BOMB, SHIELD, FIRE_BALL, MULTI_BALL, MAGNET, EXTRA_SHIELD};
        }

        static {
            PowerType[] powerTypeArr$values = $values();
            $VALUES = powerTypeArr$values;
            $ENTRIES = AbstractC1593j.m3787r(powerTypeArr$values);
        }

        private PowerType(String str, int i7) {
        }

        public static InterfaceC1847a getEntries() {
            return $ENTRIES;
        }

        public static PowerType valueOf(String str) {
            return (PowerType) Enum.valueOf(PowerType.class, str);
        }

        public static PowerType[] values() {
            return (PowerType[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PowerType.values().length];
            try {
                iArr[PowerType.WIDE_PADDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PowerType.SLOW_BALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PowerType.BOMB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PowerType.SHIELD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PowerType.EXTRA_SHIELD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PowerType.FIRE_BALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PowerType.MULTI_BALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PowerType.MAGNET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BrickShape.values().length];
            try {
                iArr2[BrickShape.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[BrickShape.TRIANGLE_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[BrickShape.TRIANGLE_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[BrickShape.CIRCLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[BrickShape.DIAMOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[BrickShape.HEXAGON.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PongGameEngine(Context context) {
        this(context, null, 6, 0);
        AbstractC2326h.m5099e("context", context);
    }

    /* renamed from: e */
    public static final void m2144e(Bitmap bitmap, PongGameEngine pongGameEngine, C2330l c2330l, Canvas canvas, int i7, int i8, int i9, int i10) {
        Canvas canvas2;
        float f7 = pongGameEngine.f4076e0;
        float f8 = pongGameEngine.f4082h0;
        if (bitmap != null) {
            Rect rect = new Rect(0, (int) (i7 * f8), 80, (int) ((i7 + 1) * f8));
            int i11 = (int) f7;
            int i12 = (int) (c2330l.f9482c - 26);
            Rect rect2 = new Rect(i11, i12, i11 + 80, ((int) f8) + i12);
            canvas2 = canvas;
            canvas2.drawBitmap(bitmap, rect, rect2, (Paint) null);
        } else {
            canvas2 = canvas;
        }
        Paint paint = pongGameEngine.f4072c0;
        float f9 = pongGameEngine.f4080g0;
        float f10 = pongGameEngine.f4078f0;
        float f11 = f7 + 70.0f;
        float f12 = c2330l.f9482c - 16.0f;
        canvas2.drawRect(f11, f12, f11 + f10, f12 + f9, pongGameEngine.f4070b0);
        paint.setColor(i10);
        float fM31q = AbstractC0000a.m31q(i8 / i9, 0.0f, 1.0f);
        float f13 = f7 + 70.0f;
        float f14 = c2330l.f9482c - 16.0f;
        canvas.drawRect(f13, f14, (f10 * fM31q) + f13, f14 + f9, paint);
        c2330l.f9482c += f8;
    }

    /* renamed from: a */
    public final void m2145a(int i7, float f7, float f8, int i8, BrickShape[] brickShapeArr) {
        C0566c c0566c = AbstractC0567d.f3049c;
        int iMo1794c = AbstractC0567d.f3050d.mo1794c(1, i8 + 1);
        float f9 = this.f4093r;
        float f10 = ((f7 + f9) * i7) + f9;
        int[] iArr = this.f4058M;
        this.f4053H.add(new Brick(f10, f8, f7, this.f4092q, iMo1794c, iMo1794c, iArr[c0566c.m1796e(iArr.length)], brickShapeArr[c0566c.m1796e(brickShapeArr.length)]));
    }

    /* renamed from: b */
    public final void m2146b(float f7, float f8, int i7, boolean z6) {
        Particle particle;
        Particle particle2;
        ArrayList arrayList = this.f4055J;
        if (arrayList.size() > 160) {
            return;
        }
        int i8 = z6 ? 24 : 10;
        for (int i9 = 0; i9 < i8; i9++) {
            C0566c c0566c = AbstractC0567d.f3049c;
            float fM1795d = c0566c.m1795d() * 6.2832f;
            int iM1796e = c0566c.m1796e(10);
            double d7 = fM1795d;
            float fCos = (float) Math.cos(d7);
            float fSin = (float) Math.sin(d7);
            if (iM1796e < 5) {
                float fM1795d2 = (c0566c.m1795d() * 10.0f) + 6.0f;
                particle2 = new Particle(f7, f8, fCos * fM1795d2, fSin * fM1795d2, 255, AbstractC0567d.f3050d.mo1793d().nextBoolean() ? -1 : Color.rgb(Math.min(255, Color.red(i7) + 100), Math.min(255, Color.green(i7) + 100), Math.min(255, Color.blue(i7) + 100)), (c0566c.m1795d() * 1.5f) + 1.5f, c0566c.m1796e(9) + 10, 0.0f, false);
            } else {
                if (iM1796e < 8) {
                    float fM1795d3 = (c0566c.m1795d() * 6.0f) + 3.0f;
                    particle = new Particle(f7, f8, fCos * fM1795d3, fSin * fM1795d3, 255, i7, (c0566c.m1795d() * 3.0f) + 3.0f, c0566c.m1796e(6) + 7, 0.25f, false);
                } else {
                    float fM1795d4 = (c0566c.m1795d() * 4.0f) + 2.0f;
                    particle = new Particle(f7, f8, fCos * fM1795d4, (fSin * fM1795d4) - 2.0f, 255, i7, (c0566c.m1795d() * 5.0f) + 6.0f, c0566c.m1796e(4) + 5, 0.5f, true);
                }
                particle2 = particle;
            }
            arrayList.add(particle2);
        }
    }

    /* renamed from: c */
    public final float m2147c() {
        float f7 = 200.0f - ((this.f4052G - 1) * 5.0f);
        if (f7 < 130.0f) {
            return 130.0f;
        }
        return f7;
    }

    /* renamed from: d */
    public final float m2148d() {
        float f7 = ((this.f4052G - 1) * 0.55f) + this.f4091p;
        if (f7 > 21.0f) {
            return 21.0f;
        }
        return f7;
    }

    /* renamed from: f */
    public final void m2149f(float f7, float f8, int i7) {
        int i8 = this.f4049D + 1;
        this.f4049D = i8;
        this.f4050E = 60;
        int i9 = (int) (i7 * (i8 >= 4 ? 2.0f : i8 >= 2 ? 1.5f : 1.0f));
        this.f4051F += i9;
        this.f4056K.add(new Floater(f7, f8, 255, AbstractC0068h.m148h(i9, "+"), -1));
        InterfaceC2212e interfaceC2212e = this.f4071c;
        if (interfaceC2212e != null) {
            interfaceC2212e.invoke(Integer.valueOf(this.f4052G), Integer.valueOf(this.f4051F));
        }
    }

    /* renamed from: g */
    public final void m2150g() {
        ArrayList arrayList = this.f4089n;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            Ball ball = (Ball) obj;
            if (ball.getStuck()) {
                ball.setStuck(false);
                float fM2148d = m2148d();
                ball.setVx((AbstractC0567d.f3049c.m1795d() - 0.5f) * fM2148d);
                float f7 = fM2148d * fM2148d;
                float vx = f7 - (ball.getVx() * ball.getVx());
                float f8 = f7 * 0.25f;
                if (vx < f8) {
                    vx = f8;
                }
                ball.setVy(-((float) Math.sqrt(vx)));
            }
        }
    }

    public final InterfaceC2208a getOnGameOver() {
        return this.f4073d;
    }

    public final InterfaceC2212e getOnScoreUpdated() {
        return this.f4071c;
    }

    /* renamed from: h */
    public final void m2151h() {
        float fM2148d = m2148d();
        ArrayList arrayList = this.f4089n;
        arrayList.clear();
        float f7 = this.f4081h / 2.0f;
        float f8 = this.f4086k - 40.0f;
        C0566c c0566c = AbstractC0567d.f3049c;
        arrayList.add(new Ball(f7, f8, AbstractC0567d.f3050d.mo1793d().nextBoolean() ? 0.7f * fM2148d : 0.7f * (-fM2148d), -fM2148d, false, 16, null));
    }

    /* renamed from: i */
    public final void m2152i(float f7) {
        float f8;
        float f9 = (this.f4081h - (this.f4093r * 7)) / 6;
        BrickShape[] brickShapeArrValues = BrickShape.values();
        int i7 = this.f4052G;
        int i8 = i7 > 5 ? 5 : i7;
        int i9 = 0;
        int i10 = 0;
        while (i10 < 6) {
            if (AbstractC0567d.f3049c.m1795d() > 0.15f) {
                f8 = f7;
                m2145a(i10, f9, f8, i8, brickShapeArrValues);
                i9++;
            } else {
                f8 = f7;
            }
            i10++;
            f7 = f8;
        }
        float f10 = f7;
        while (i9 < 2) {
            m2145a(AbstractC0567d.f3049c.m1796e(6), f9, f10, i8, brickShapeArrValues);
            i9++;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f4077f = false;
        this.f4075e.removeCallbacks(this.f4084i0);
        Bitmap bitmap = this.f4074d0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f4074d0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C2330l c2330l;
        Canvas canvas2;
        String str;
        C1381d c1381d;
        AbstractC2326h.m5099e("canvas", canvas);
        super.onDraw(canvas);
        canvas.drawColor(this.f4057L);
        float f7 = this.f4086k;
        canvas.drawLine(0.0f, f7, this.f4081h, f7, this.f4067V);
        if (this.f4098w || this.f4048C > 0) {
            int iSin = ((int) (Math.sin(System.currentTimeMillis() / 200.0d) * 55)) + 200;
            Paint paint = this.f4064S;
            paint.setAlpha(iSin);
            float f8 = this.f4083i;
            canvas.drawRect(0.0f, f8 - 20.0f, this.f4081h, f8, paint);
            paint.setAlpha(255);
        }
        float f9 = this.f4085j;
        float f10 = this.f4086k;
        canvas.drawRoundRect(f9, f10, f9 + this.f4087l, f10 + this.f4088m, 16.0f, 16.0f, this.f4060O);
        ArrayList arrayList = this.f4089n;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            Ball ball = (Ball) obj;
            canvas.drawCircle(ball.getX(), ball.getY(), this.f4090o, ball.getStuck() ? this.f4063R : this.f4097v ? this.f4062Q : this.f4061P);
        }
        ArrayList arrayList2 = this.f4053H;
        int size2 = arrayList2.size();
        int i9 = 0;
        while (true) {
            Paint paint2 = this.f4065T;
            Paint paint3 = this.f4068W;
            if (i9 < size2) {
                int i10 = i9 + 1;
                Brick brick = (Brick) arrayList2.get(i9);
                if (brick.getHeight() + brick.getY() >= 0.0f) {
                    paint2.setColor(brick.getColor());
                    Path path = this.f4059N;
                    path.reset();
                    switch (WhenMappings.$EnumSwitchMapping$1[brick.getShape().ordinal()]) {
                        case 1:
                            canvas.drawRoundRect(brick.getX(), brick.getY(), brick.getX() + brick.getWidth(), brick.getY() + brick.getHeight(), 10.0f, 10.0f, paint2);
                            break;
                        case 2:
                            path.moveTo(brick.getX(), brick.getHeight() + brick.getY());
                            path.lineTo(brick.getWidth() + brick.getX(), brick.getHeight() + brick.getY());
                            path.lineTo(brick.getWidth() + brick.getX(), brick.getY());
                            path.close();
                            canvas.drawPath(path, paint2);
                            break;
                        case 3:
                            path.moveTo(brick.getX(), brick.getY());
                            path.lineTo(brick.getWidth() + brick.getX(), brick.getHeight() + brick.getY());
                            path.lineTo(brick.getX(), brick.getHeight() + brick.getY());
                            path.close();
                            canvas.drawPath(path, paint2);
                            break;
                        case 4:
                            canvas.drawCircle((brick.getWidth() / 2.0f) + brick.getX(), (brick.getHeight() / 2.0f) + brick.getY(), Math.min(brick.getWidth(), brick.getHeight()) / 2.0f, paint2);
                            break;
                        case 5:
                            path.moveTo((brick.getWidth() / 2.0f) + brick.getX(), brick.getY());
                            path.lineTo(brick.getWidth() + brick.getX(), (brick.getHeight() / 2.0f) + brick.getY());
                            path.lineTo((brick.getWidth() / 2.0f) + brick.getX(), brick.getHeight() + brick.getY());
                            path.lineTo(brick.getX(), (brick.getHeight() / 2.0f) + brick.getY());
                            path.close();
                            canvas.drawPath(path, paint2);
                            break;
                        case 6:
                            float width = (brick.getWidth() / 2.0f) + brick.getX();
                            float height = (brick.getHeight() / 2.0f) + brick.getY();
                            float width2 = (brick.getWidth() / 2.0f) * 0.5f;
                            float f11 = width - width2;
                            path.moveTo(f11, brick.getY());
                            float f12 = width + width2;
                            path.lineTo(f12, brick.getY());
                            path.lineTo(brick.getWidth() + brick.getX(), height);
                            path.lineTo(f12, brick.getHeight() + brick.getY());
                            path.lineTo(f11, brick.getHeight() + brick.getY());
                            path.lineTo(brick.getX(), height);
                            path.close();
                            canvas.drawPath(path, paint2);
                            break;
                    }
                    if (brick.getHp() > 1) {
                        paint3.setColor(-1);
                        paint3.setTextSize(brick.getHeight() * 0.45f);
                        canvas.drawText(String.valueOf(brick.getHp()), (brick.getWidth() / 2.0f) + brick.getX(), (brick.getHeight() * 0.7f) + brick.getY(), paint3);
                    }
                }
                i9 = i10;
            } else {
                ArrayList arrayList3 = this.f4054I;
                int size3 = arrayList3.size();
                int i11 = 0;
                while (true) {
                    String str2 = "+";
                    if (i11 >= size3) {
                        ArrayList arrayList4 = this.f4055J;
                        int size4 = arrayList4.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            int i13 = i12 + 1;
                            Particle particle = (Particle) arrayList4.get(i12);
                            int color = particle.getColor();
                            Paint paint4 = this.f4066U;
                            paint4.setColor(color);
                            paint4.setAlpha(AbstractC0000a.m33r(particle.getAlpha(), 0, 255));
                            if (particle.getSquare()) {
                                str = str2;
                                canvas.drawRect(particle.getX() - particle.getSize(), particle.getY() - particle.getSize(), particle.getSize() + particle.getX(), particle.getSize() + particle.getY(), paint4);
                            } else {
                                str = str2;
                                canvas.drawCircle(particle.getX(), particle.getY(), particle.getSize(), paint4);
                            }
                            i12 = i13;
                            str2 = str;
                        }
                        String str3 = str2;
                        ArrayList arrayList5 = this.f4056K;
                        int size5 = arrayList5.size();
                        while (i7 < size5) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            Floater floater = (Floater) obj2;
                            paint3.setColor(floater.getColor());
                            paint3.setAlpha(floater.getAlpha());
                            canvas.save();
                            canvas.scale(1.0f, 1.0f, floater.getX(), floater.getY());
                            canvas.drawText(floater.getText(), floater.getX(), floater.getY(), paint3);
                            canvas.restore();
                        }
                        C2330l c2330l2 = new C2330l();
                        c2330l2.f9482c = 40.0f;
                        Bitmap bitmap = this.f4074d0;
                        int i14 = this.f4099x;
                        int i15 = 0;
                        if (i14 > 0) {
                            m2144e(bitmap, this, c2330l2, canvas, 0, i14, 400, Color.parseColor("#3B82F6"));
                            i15 = 1;
                        }
                        int i16 = this.f4101z;
                        if (i16 > 0) {
                            m2144e(bitmap, this, c2330l2, canvas, i15, i16, 360, Color.parseColor("#06B6D4"));
                            i15++;
                        }
                        int i17 = this.f4100y;
                        if (i17 > 0) {
                            m2144e(bitmap, this, c2330l2, canvas, i15, i17, 350, Color.parseColor("#EF4444"));
                            i15++;
                        }
                        int i18 = this.f4046A;
                        if (i18 > 0) {
                            m2144e(bitmap, this, c2330l2, canvas, i15, i18, 300, Color.parseColor("#F472B6"));
                            i15++;
                        }
                        if (this.f4098w) {
                            m2144e(bitmap, this, c2330l2, canvas, i15, 1, 1, Color.parseColor("#10B981"));
                            c2330l = c2330l2;
                            canvas2 = canvas;
                        } else {
                            c2330l = c2330l2;
                            canvas2 = canvas;
                        }
                        if (this.f4048C > 0) {
                            int color2 = Color.parseColor("#22C55E");
                            Paint paint5 = this.f4069a0;
                            paint5.setColor(color2);
                            paint5.setTextSize(24.0f);
                            canvas2.drawText(AbstractC2233g0.m4894a(str3, this.f4048C, " LIFE"), this.f4076e0, c2330l.f9482c, paint5);
                            return;
                        }
                        return;
                    }
                    Object obj3 = arrayList3.get(i11);
                    i11++;
                    PowerUp powerUp = (PowerUp) obj3;
                    switch (WhenMappings.$EnumSwitchMapping$0[powerUp.getType().ordinal()]) {
                        case 1:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#3B82F6")), "W");
                            break;
                        case 2:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#06B6D4")), "T");
                            break;
                        case 3:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#EF4444")), "B");
                            break;
                        case 4:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#10B981")), "H");
                            break;
                        case 5:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#22C55E")), "+");
                            break;
                        case 6:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#EC4899")), "F");
                            break;
                        case 7:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#A855F7")), "M");
                            break;
                        case 8:
                            c1381d = new C1381d(Integer.valueOf(Color.parseColor("#F472B6")), "G");
                            break;
                        default:
                            throw new C0277p();
                    }
                    int iIntValue = ((Number) c1381d.f6598c).intValue();
                    String str4 = (String) c1381d.f6599d;
                    paint2.setColor(iIntValue);
                    canvas.drawCircle(powerUp.getX(), powerUp.getY(), powerUp.getRadius(), paint2);
                    paint3.setColor(-1);
                    paint3.setTextSize(24.0f);
                    canvas.drawText(str4, powerUp.getX(), powerUp.getY() + 8.0f, paint3);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        float f7 = i7;
        this.f4081h = f7;
        float f8 = i8;
        this.f4083i = f8;
        this.f4085j = (f7 - this.f4087l) / 2.0f;
        this.f4086k = f8 - 120.0f;
        m2151h();
        Bitmap bitmap = this.f4074d0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(200, 220, Bitmap.Config.ARGB_8888);
        AbstractC2326h.m5098d("createBitmap(...)", bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setTextSize(24.0f);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        C1381d[] c1381dArr = {new C1381d("WIDE", "#3B82F6"), new C1381d("SLOW", "#06B6D4"), new C1381d("FIRE", "#EF4444"), new C1381d("MAGN", "#F472B6"), new C1381d("SHLD", "#10B981")};
        int i11 = 0;
        int i12 = 0;
        while (i11 < 5) {
            C1381d c1381d = c1381dArr[i11];
            String str = (String) c1381d.f6598c;
            paint.setColor(Color.parseColor((String) c1381d.f6599d));
            canvas.drawText(str, 0.0f, (i12 * this.f4082h0) + 24.0f, paint);
            i11++;
            i12++;
        }
        this.f4074d0 = bitmapCreateBitmap;
    }

    public final void setOnGameOver(InterfaceC2208a interfaceC2208a) {
        this.f4073d = interfaceC2208a;
    }

    public final void setOnScoreUpdated(InterfaceC2212e interfaceC2212e) {
        this.f4071c = interfaceC2212e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PongGameEngine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        AbstractC2326h.m5099e("context", context);
    }

    public /* synthetic */ PongGameEngine(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v18, types: [com.sekolah.cbt.PongGameEngine$gameLoop$1] */
    public PongGameEngine(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        AbstractC2326h.m5099e("context", context);
        this.f4075e = new Handler(Looper.getMainLooper());
        this.f4079g = 16L;
        this.f4087l = 200.0f;
        this.f4088m = 35.0f;
        this.f4089n = new ArrayList();
        this.f4090o = 18.0f;
        this.f4091p = 14.0f;
        this.f4092q = 50.0f;
        this.f4093r = 12.0f;
        this.f4094s = 62.0f;
        this.f4052G = 1;
        this.f4053H = new ArrayList();
        this.f4054I = new ArrayList();
        this.f4055J = new ArrayList();
        this.f4056K = new ArrayList();
        this.f4057L = Color.parseColor("#0F172A");
        int color = Color.parseColor("#EF4444");
        this.f4058M = new int[]{Color.parseColor("#EF4444"), Color.parseColor("#F97316"), Color.parseColor("#10B981"), Color.parseColor("#06B6D4"), Color.parseColor("#8B5CF6")};
        this.f4059N = new Path();
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#38BDF8"));
        this.f4060O = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#FACC15"));
        this.f4061P = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#EF4444"));
        this.f4062Q = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Color.parseColor("#F472B6"));
        this.f4063R = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(Color.parseColor("#10B981"));
        this.f4064S = paint5;
        this.f4065T = new Paint(1);
        this.f4066U = new Paint(1);
        Paint paint6 = new Paint(1);
        paint6.setColor(color);
        paint6.setAlpha(90);
        paint6.setStrokeWidth(3.0f);
        this.f4067V = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(-1);
        paint7.setTextSize(40.0f);
        paint7.setTextAlign(Paint.Align.CENTER);
        this.f4068W = paint7;
        Paint paint8 = new Paint(1);
        paint8.setColor(-1);
        paint8.setTextSize(26.0f);
        paint8.setTextAlign(Paint.Align.LEFT);
        this.f4069a0 = paint8;
        Paint paint9 = new Paint(1);
        paint9.setColor(Color.parseColor("#334155"));
        this.f4070b0 = paint9;
        Paint paint10 = new Paint(1);
        paint10.setColor(Color.parseColor("#22D3EE"));
        this.f4072c0 = paint10;
        this.f4076e0 = 24.0f;
        this.f4078f0 = 100.0f;
        this.f4080g0 = 8.0f;
        this.f4082h0 = 34.0f;
        this.f4084i0 = new Runnable() { // from class: com.sekolah.cbt.PongGameEngine$gameLoop$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0395  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0273  */
            /* JADX WARN: Type inference failed for: r12v32, types: [com.sekolah.cbt.PongGameEngine$Brick] */
            /* JADX WARN: Type inference failed for: r13v32, types: [int] */
            /* JADX WARN: Type inference failed for: r13v37 */
            /* JADX WARN: Type inference failed for: r13v47 */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2, types: [int] */
            /* JADX WARN: Type inference failed for: r4v32, types: [int] */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 1714
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sekolah.cbt.PongGameEngine$gameLoop$1.run():void");
            }
        };
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class PowerUp {
        public static final int $stable = 8;
        private final float radius;
        private final float speedY;
        private final PowerType type;

        /* renamed from: x */
        private float f4115x;

        /* renamed from: y */
        private float f4116y;

        public PowerUp(float f7, float f8, PowerType powerType, float f9, float f10) {
            AbstractC2326h.m5099e("type", powerType);
            this.f4115x = f7;
            this.f4116y = f8;
            this.type = powerType;
            this.radius = f9;
            this.speedY = f10;
        }

        public static /* synthetic */ PowerUp copy$default(PowerUp powerUp, float f7, float f8, PowerType powerType, float f9, float f10, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                f7 = powerUp.f4115x;
            }
            if ((i7 & 2) != 0) {
                f8 = powerUp.f4116y;
            }
            if ((i7 & 4) != 0) {
                powerType = powerUp.type;
            }
            if ((i7 & 8) != 0) {
                f9 = powerUp.radius;
            }
            if ((i7 & 16) != 0) {
                f10 = powerUp.speedY;
            }
            float f11 = f10;
            PowerType powerType2 = powerType;
            return powerUp.copy(f7, f8, powerType2, f9, f11);
        }

        public final float component1() {
            return this.f4115x;
        }

        public final float component2() {
            return this.f4116y;
        }

        public final PowerType component3() {
            return this.type;
        }

        public final float component4() {
            return this.radius;
        }

        public final float component5() {
            return this.speedY;
        }

        public final PowerUp copy(float f7, float f8, PowerType powerType, float f9, float f10) {
            AbstractC2326h.m5099e("type", powerType);
            return new PowerUp(f7, f8, powerType, f9, f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PowerUp)) {
                return false;
            }
            PowerUp powerUp = (PowerUp) obj;
            return Float.compare(this.f4115x, powerUp.f4115x) == 0 && Float.compare(this.f4116y, powerUp.f4116y) == 0 && this.type == powerUp.type && Float.compare(this.radius, powerUp.radius) == 0 && Float.compare(this.speedY, powerUp.speedY) == 0;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final float getSpeedY() {
            return this.speedY;
        }

        public final PowerType getType() {
            return this.type;
        }

        public final float getX() {
            return this.f4115x;
        }

        public final float getY() {
            return this.f4116y;
        }

        public int hashCode() {
            return Float.hashCode(this.speedY) + AbstractC0068h.m145e((this.type.hashCode() + AbstractC0068h.m145e(Float.hashCode(this.f4115x) * 31, this.f4116y, 31)) * 31, this.radius, 31);
        }

        public final void setX(float f7) {
            this.f4115x = f7;
        }

        public final void setY(float f7) {
            this.f4116y = f7;
        }

        public String toString() {
            return "PowerUp(x=" + this.f4115x + ", y=" + this.f4116y + ", type=" + this.type + ", radius=" + this.radius + ", speedY=" + this.speedY + ")";
        }

        public /* synthetic */ PowerUp(float f7, float f8, PowerType powerType, float f9, float f10, int i7, AbstractC2323e abstractC2323e) {
            this(f7, f8, powerType, (i7 & 8) != 0 ? 22.0f : f9, (i7 & 16) != 0 ? 5.0f : f10);
        }
    }
}
