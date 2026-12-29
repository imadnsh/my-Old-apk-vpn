package p000;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* renamed from: q32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12679q32 extends ActionMode {

    /* renamed from: a */
    public final Context f55286a;

    /* renamed from: b */
    public final AbstractC0939O3 f55287b;

    public C12679q32(Context context, AbstractC0939O3 abstractC0939O3) {
        this.f55286a = context;
        this.f55287b = abstractC0939O3;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f55287b.mo5114b();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f55287b.mo5115c();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MZ0(this.f55286a, this.f55287b.mo5116e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f55287b.mo5117f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f55287b.mo5118g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f55287b.f10611c;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f55287b.mo5119j();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f55287b.f10610b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f55287b.mo5120k();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f55287b.mo5121l();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f55287b.mo5123n(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f55287b.mo5125p(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f55287b.f10611c = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f55287b.mo5127r(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f55287b.mo5128s(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f55287b.mo5124o(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f55287b.mo5126q(i);
    }
}
