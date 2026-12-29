package p000;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: xf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13909xf0 {

    /* renamed from: c */
    public static final Pattern f60503c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public int f60504a = -1;

    /* renamed from: b */
    public int f60505b = -1;

    /* renamed from: a */
    public final boolean m35818a(String str) {
        Matcher matcher = f60503c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt((String) Util.castNonNull(matcher.group(1)), 16);
            int parseInt2 = Integer.parseInt((String) Util.castNonNull(matcher.group(2)), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f60504a = parseInt;
            this.f60505b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final void m35819b(Metadata metadata) {
        for (int i = 0; i < metadata.length(); i++) {
            Metadata.Entry entry = metadata.get(i);
            if (entry instanceof C0012AA) {
                C0012AA c0012aa = (C0012AA) entry;
                if ("iTunSMPB".equals(c0012aa.f91c) && m35818a(c0012aa.f92d)) {
                    return;
                }
            } else if (entry instanceof C12988ry0) {
                C12988ry0 c12988ry0 = (C12988ry0) entry;
                if ("com.apple.iTunes".equals(c12988ry0.f56598b) && "iTunSMPB".equals(c12988ry0.f56599c) && m35818a(c12988ry0.f56600d)) {
                    return;
                }
            } else {
                continue;
            }
        }
    }
}
