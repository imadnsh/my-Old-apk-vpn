package androidx.webkit;

import java.util.List;
import p000.C8907Es1;
import p000.InterfaceC8799Cs1;
import p000.Rr2;
import p000.Tr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface ProfileStore {
    static ProfileStore getInstance() {
        if (!Rr2.f13408k.mo2325b()) {
            throw Rr2.m6480a();
        }
        if (C8907Es1.f3778b == null) {
            C8907Es1.f3778b = new C8907Es1(Tr2.f15032a.getProfileStore());
        }
        return C8907Es1.f3778b;
    }

    boolean deleteProfile(String str);

    List<String> getAllProfileNames();

    InterfaceC8799Cs1 getOrCreateProfile(String str);

    InterfaceC8799Cs1 getProfile(String str);
}
