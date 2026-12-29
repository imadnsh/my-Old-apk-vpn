package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: em2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10832em2 extends Drawable.ConstantState {

    /* renamed from: a */
    public int f44389a;

    /* renamed from: b */
    public C10669dm2 f44390b;

    /* renamed from: c */
    public ColorStateList f44391c;

    /* renamed from: d */
    public PorterDuff.Mode f44392d;

    /* renamed from: e */
    public boolean f44393e;

    /* renamed from: f */
    public Bitmap f44394f;

    /* renamed from: g */
    public ColorStateList f44395g;

    /* renamed from: h */
    public PorterDuff.Mode f44396h;

    /* renamed from: i */
    public int f44397i;

    /* renamed from: j */
    public boolean f44398j;

    /* renamed from: k */
    public boolean f44399k;

    /* renamed from: l */
    public Paint f44400l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f44389a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C11158gm2(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C11158gm2(this);
    }
}
