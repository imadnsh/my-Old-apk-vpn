package org.apache.commons.net.util;

import com.ironsource.C5126m4;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SubnetUtils {
    private static final int NBITS = 32;
    private static final String PARSE_FAIL = "Could not parse [%s]";
    private final int address;
    private final int broadcast;
    private boolean inclusiveHostCount;
    private final int netmask;
    private final int network;
    private static final String IP_ADDRESS = "(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})";
    private static final Pattern addressPattern = Pattern.compile(IP_ADDRESS);
    private static final String SLASH_FORMAT = "(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})/(\\d{1,2})";
    private static final Pattern cidrPattern = Pattern.compile(SLASH_FORMAT);

    public final class SubnetInfo {
        private static final long UNSIGNED_INT_MASK = 4294967295L;

        private long broadcastLong() {
            return SubnetUtils.this.broadcast & UNSIGNED_INT_MASK;
        }

        private String format(int[] iArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < iArr.length; i++) {
                sb.append(iArr[i]);
                if (i != iArr.length - 1) {
                    sb.append(".");
                }
            }
            return sb.toString();
        }

        private int high() {
            if (SubnetUtils.this.isInclusiveHostCount()) {
                return SubnetUtils.this.broadcast;
            }
            if (broadcastLong() - networkLong() > 1) {
                return SubnetUtils.this.broadcast - 1;
            }
            return 0;
        }

        private int low() {
            if (SubnetUtils.this.isInclusiveHostCount()) {
                return SubnetUtils.this.network;
            }
            if (broadcastLong() - networkLong() > 1) {
                return SubnetUtils.this.network + 1;
            }
            return 0;
        }

        private long networkLong() {
            return SubnetUtils.this.network & UNSIGNED_INT_MASK;
        }

        private int[] toArray(int i) {
            int[] iArr = new int[4];
            for (int i2 = 3; i2 >= 0; i2--) {
                iArr[i2] = iArr[i2] | ((i >>> ((3 - i2) * 8)) & 255);
            }
            return iArr;
        }

        public int asInteger(String str) {
            return SubnetUtils.toInteger(str);
        }

        public String getAddress() {
            return format(toArray(SubnetUtils.this.address));
        }

        @Deprecated
        public int getAddressCount() {
            long addressCountLong = getAddressCountLong();
            if (addressCountLong <= 2147483647L) {
                return (int) addressCountLong;
            }
            throw new RuntimeException(GD0.m2529k("Count is larger than an integer: ", addressCountLong));
        }

        public long getAddressCountLong() {
            long broadcastLong = (broadcastLong() - networkLong()) + (SubnetUtils.this.isInclusiveHostCount() ? 1 : -1);
            if (broadcastLong < 0) {
                return 0L;
            }
            return broadcastLong;
        }

        public String[] getAllAddresses() {
            int addressCount = getAddressCount();
            String[] strArr = new String[addressCount];
            if (addressCount != 0) {
                int low = low();
                int i = 0;
                while (low <= high()) {
                    strArr[i] = format(toArray(low));
                    low++;
                    i++;
                }
            }
            return strArr;
        }

        public String getBroadcastAddress() {
            return format(toArray(SubnetUtils.this.broadcast));
        }

        public String getCidrSignature() {
            StringBuilder sb = new StringBuilder();
            sb.append(format(toArray(SubnetUtils.this.address)));
            sb.append("/");
            SubnetUtils subnetUtils = SubnetUtils.this;
            sb.append(subnetUtils.pop(subnetUtils.netmask));
            return sb.toString();
        }

        public String getHighAddress() {
            return format(toArray(high()));
        }

        public String getLowAddress() {
            return format(toArray(low()));
        }

        public String getNetmask() {
            return format(toArray(SubnetUtils.this.netmask));
        }

        public String getNetworkAddress() {
            return format(toArray(SubnetUtils.this.network));
        }

        public String getNextAddress() {
            return format(toArray(SubnetUtils.this.address + 1));
        }

        public String getPreviousAddress() {
            return format(toArray(SubnetUtils.this.address - 1));
        }

        public boolean isInRange(String str) {
            return isInRange(SubnetUtils.toInteger(str));
        }

        public String toString() {
            return "CIDR Signature:\t[" + getCidrSignature() + "] Netmask: [" + getNetmask() + "]\nNetwork:\t[" + getNetworkAddress() + "]\nBroadcast:\t[" + getBroadcastAddress() + "]\nFirst Address:\t[" + getLowAddress() + "]\nLast Address:\t[" + getHighAddress() + "]\n# Addresses:\t[" + getAddressCount() + "]\n";
        }

        private SubnetInfo() {
        }

        public boolean isInRange(int i) {
            if (i == 0) {
                return false;
            }
            long j = i & UNSIGNED_INT_MASK;
            return j >= (((long) low()) & UNSIGNED_INT_MASK) && j <= (UNSIGNED_INT_MASK & ((long) high()));
        }
    }

    public SubnetUtils(String str) {
        Matcher matcher = cidrPattern.matcher(str);
        if (!matcher.matches()) {
            throw new IllegalArgumentException(AbstractC8323vk.m35203n("Could not parse [", str, C5126m4.j.f36039e));
        }
        int matchAddress = matchAddress(matcher);
        this.address = matchAddress;
        int rangeCheck = (int) (4294967295 << (32 - rangeCheck(Integer.parseInt(matcher.group(5)), 0, 32)));
        this.netmask = rangeCheck;
        int i = matchAddress & rangeCheck;
        this.network = i;
        this.broadcast = i | (~rangeCheck);
    }

    private static int matchAddress(Matcher matcher) {
        int i = 0;
        for (int i2 = 1; i2 <= 4; i2++) {
            i |= (rangeCheck(Integer.parseInt(matcher.group(i2)), 0, 255) & 255) << ((4 - i2) * 8);
        }
        return i;
    }

    private static int rangeCheck(int i, int i2, int i3) {
        if (i < i2 || i > i3) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4590g(i3, C5126m4.j.f36039e, GD0.m2533o(i, "Value [", i2, "] not in range [", ",")));
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInteger(String str) {
        Matcher matcher = addressPattern.matcher(str);
        if (matcher.matches()) {
            return matchAddress(matcher);
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35203n("Could not parse [", str, C5126m4.j.f36039e));
    }

    public final SubnetInfo getInfo() {
        return new SubnetInfo();
    }

    public SubnetUtils getNext() {
        return new SubnetUtils(getInfo().getNextAddress(), getInfo().getNetmask());
    }

    public SubnetUtils getPrevious() {
        return new SubnetUtils(getInfo().getPreviousAddress(), getInfo().getNetmask());
    }

    public boolean isInclusiveHostCount() {
        return this.inclusiveHostCount;
    }

    public int pop(int i) {
        int i2 = i - ((i >>> 1) & 1431655765);
        int i3 = (i2 & 858993459) + ((i2 >>> 2) & 858993459);
        int i4 = 252645135 & (i3 + (i3 >>> 4));
        int i5 = i4 + (i4 >>> 8);
        return (i5 + (i5 >>> 16)) & 63;
    }

    public void setInclusiveHostCount(boolean z) {
        this.inclusiveHostCount = z;
    }

    public SubnetUtils(String str, String str2) {
        int integer = toInteger(str);
        this.address = integer;
        int integer2 = toInteger(str2);
        this.netmask = integer2;
        if (((-integer2) & integer2) - 1 == (~integer2)) {
            int i = integer & integer2;
            this.network = i;
            this.broadcast = i | (~integer2);
            return;
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35203n("Could not parse [", str2, C5126m4.j.f36039e));
    }
}
