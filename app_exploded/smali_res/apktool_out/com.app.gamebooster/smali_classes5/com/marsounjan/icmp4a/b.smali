.class public final Lcom/marsounjan/icmp4a/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lcom/marsounjan/icmp4a/b;Ljava/net/InetAddress;)Ljava/io/FileDescriptor;
    .locals 2

    const-string p0, "Unsupported destination address type "

    :try_start_0
    instance-of v0, p1, Ljava/net/Inet4Address;

    if-eqz v0, :cond_0

    sget p0, Landroid/system/OsConstants;->AF_INET:I

    sget p1, Landroid/system/OsConstants;->SOCK_DGRAM:I

    sget v0, Landroid/system/OsConstants;->IPPROTO_ICMP:I

    invoke-static {p0, p1, v0}, Landroid/system/Os;->socket(III)Ljava/io/FileDescriptor;

    move-result-object p0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Ljava/net/Inet6Address;

    if-eqz v0, :cond_2

    sget p0, Landroid/system/OsConstants;->AF_INET6:I

    sget p1, Landroid/system/OsConstants;->SOCK_DGRAM:I

    sget v0, Landroid/system/OsConstants;->IPPROTO_ICMPV6:I

    invoke-static {p0, p1, v0}, Landroid/system/Os;->socket(III)Ljava/io/FileDescriptor;

    move-result-object p0

    :goto_0
    invoke-virtual {p0}, Ljava/io/FileDescriptor;->valid()Z

    move-result p1

    if-eqz p1, :cond_1

    return-object p0

    :cond_1
    new-instance p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;

    const-string p1, "Created file descriptor is invalid"

    invoke-direct {p0, p1}, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catch Landroid/system/ErrnoException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p0

    new-instance p1, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;

    const-string v0, "Socket creation failed"

    invoke-direct {p1, v0, p0}, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;-><init>(Ljava/lang/String;Landroid/system/ErrnoException;)V

    throw p1
.end method

.method public static final b(Lcom/marsounjan/icmp4a/b;Ljava/net/InetAddress;)Lcq0;
    .locals 2

    instance-of p0, p1, Ljava/net/Inet4Address;

    if-eqz p0, :cond_0

    new-instance p0, Lcom/marsounjan/icmp4a/c;

    invoke-direct {p0}, Lcom/marsounjan/icmp4a/c;-><init>()V

    return-object p0

    :cond_0
    instance-of p0, p1, Ljava/net/Inet6Address;

    if-eqz p0, :cond_1

    new-instance p0, Lcom/marsounjan/icmp4a/d;

    invoke-direct {p0}, Lcom/marsounjan/icmp4a/d;-><init>()V

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported destination address type "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
