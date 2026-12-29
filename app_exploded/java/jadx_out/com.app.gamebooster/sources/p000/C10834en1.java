package p000;

import com.onesignal.core.activities.PermissionsActivity;

/* renamed from: en1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10834en1 extends AbstractC0017AF {

    /* renamed from: f */
    public PermissionsActivity f44402f;

    /* renamed from: g */
    public String f44403g;

    /* renamed from: h */
    public /* synthetic */ Object f44404h;

    /* renamed from: i */
    public final /* synthetic */ PermissionsActivity f44405i;

    /* renamed from: j */
    public int f44406j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10834en1(PermissionsActivity permissionsActivity, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f44405i = permissionsActivity;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f44404h = obj;
        this.f44406j |= Integer.MIN_VALUE;
        return PermissionsActivity.m24989e(this.f44405i, null, this);
    }
}
