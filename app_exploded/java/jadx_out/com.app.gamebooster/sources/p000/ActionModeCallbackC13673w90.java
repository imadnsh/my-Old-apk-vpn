package p000;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* renamed from: w90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ActionModeCallbackC13673w90 extends ActionMode.Callback2 implements ActionMode.Callback {

    /* renamed from: a */
    public final C1428Va f59557a;

    public ActionModeCallbackC13673w90(C1428Va c1428Va) {
        this.f59557a = c1428Va;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        this.f59557a.getClass();
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f59557a.m7672a(menu);
        return menu.size() > 0;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.f59557a.f16335a.close();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C11403iE1 c11403iE1 = (C11403iE1) this.f59557a.f16337c.invoke();
        rect.set(Math.round(c11403iE1.f47005a), Math.round(c11403iE1.f47006b), Math.round(c11403iE1.f47007c), Math.round(c11403iE1.f47008d));
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f59557a.m7672a(menu);
    }
}
