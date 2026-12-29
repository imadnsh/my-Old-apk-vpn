package com.speedchecker.android.sdk.Public.Model;

import p000.AbstractC12607pf2;
import p000.C12541pC0;
import p000.EnumC13193tC0;
import p000.HC0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class IgnoreMaxLongAdapter extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public Long read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
            return Long.valueOf(c12541pC0.nextLong());
        }
        c12541pC0.nextNull();
        return 0L;
    }

    @Override // p000.AbstractC12607pf2
    public void write(HC0 hc0, Long l) {
        if (l == null || l.equals(2147483647L) || l.equals(Long.MAX_VALUE)) {
            hc0.mo1836i();
        } else {
            hc0.mo1830H(l.longValue());
        }
    }
}
