package com.marsounjan.icmp4a;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.marsounjan.icmp4a.Icmp$Error;
import java.io.FileDescriptor;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import p000.AbstractC10516cq0;

/* renamed from: com.marsounjan.icmp4a.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5469b {
    /* renamed from: a */
    public static final FileDescriptor m24971a(C5469b c5469b, InetAddress inetAddress) {
        FileDescriptor socket;
        try {
            if (inetAddress instanceof Inet4Address) {
                socket = Os.socket(OsConstants.AF_INET, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_ICMP);
            } else {
                if (!(inetAddress instanceof Inet6Address)) {
                    throw new IllegalStateException("Unsupported destination address type " + inetAddress.getClass().getCanonicalName());
                }
                socket = Os.socket(OsConstants.AF_INET6, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_ICMPV6);
            }
            if (socket.valid()) {
                return socket;
            }
            throw new Icmp$Error.SocketException("Created file descriptor is invalid");
        } catch (ErrnoException e) {
            throw new Icmp$Error.SocketException("Socket creation failed", e);
        }
    }

    /* renamed from: b */
    public static final AbstractC10516cq0 m24972b(C5469b c5469b, InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return new C5470c();
        }
        if (inetAddress instanceof Inet6Address) {
            return new C5471d();
        }
        throw new IllegalArgumentException("Unsupported destination address type " + inetAddress.getClass().getCanonicalName());
    }
}
