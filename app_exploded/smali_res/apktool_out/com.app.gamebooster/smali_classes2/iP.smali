.class public final LiP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll91;


# instance fields
.field public final synthetic a:I

.field public final b:J


# direct methods
.method public constructor <init>(I)V
    .locals 10

    iput p1, p0, LiP;->a:I

    const-wide v0, 0x10000000000L

    const-wide v2, 0xffffffffffffL

    const/4 v4, 0x0

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p1, "securerandom"

    invoke-static {p1}, LR81;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    :try_start_0
    invoke-static {p1}, Ljava/security/SecureRandom;->getInstance(Ljava/lang/String;)Ljava/security/SecureRandom;

    move-result-object p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    :goto_0
    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    move-result-wide v4

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    iput-wide v0, p0, LiP;->b:J

    return-void

    :pswitch_0
    const-string p1, "securerandom"

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    :try_start_1
    invoke-static {}, Ls81;->Y()Ljava/net/NetworkInterface;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getHardwareAddress()[B

    move-result-object v5

    array-length v6, v5

    invoke-static {v4, v5, v6}, LIK1;->y0(I[BI)J

    move-result-wide v0
    :try_end_1
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_4

    :cond_1
    invoke-static {p1}, LR81;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    :try_start_2
    invoke-static {p1}, Ljava/security/SecureRandom;->getInstance(Ljava/lang/String;)Ljava/security/SecureRandom;

    move-result-object p1
    :try_end_2
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    :goto_1
    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    move-result-wide v4

    :goto_2
    and-long/2addr v2, v4

    or-long/2addr v0, v2

    goto :goto_4

    :catch_2
    invoke-static {p1}, LR81;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    :try_start_3
    invoke-static {p1}, Ljava/security/SecureRandom;->getInstance(Ljava/lang/String;)Ljava/security/SecureRandom;

    move-result-object p1
    :try_end_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    goto :goto_3

    :cond_3
    new-instance p1, Ljava/security/SecureRandom;

    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    :goto_3
    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    move-result-wide v4

    goto :goto_2

    :goto_4
    iput-wide v0, p0, LiP;->b:J

    return-void

    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object p1, LCg2;->e:[B

    if-nez p1, :cond_7

    sget-object p1, LCg2;->f:Ljava/lang/String;

    if-nez p1, :cond_6

    const-class p1, Ls81;

    monitor-enter p1

    :try_start_4
    invoke-static {}, Ls81;->Y()Ljava/net/NetworkInterface;

    move-result-object v5

    invoke-static {}, Ls81;->S()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5}, Ls81;->W(Ljava/net/NetworkInterface;)Ljava/lang/String;

    move-result-object v7

    const-class v8, Ls81;

    monitor-enter v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    sget-object v9, Ls81;->c:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-eqz v9, :cond_4

    :try_start_6
    monitor-exit v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_5

    :cond_4
    if-eqz v5, :cond_5

    :try_start_7
    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v5}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/net/InetAddress;

    invoke-virtual {v5}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v9

    sput-object v9, Ls81;->c:Ljava/lang/String;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :try_start_8
    monitor-exit v8

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_5
    monitor-exit v8

    const/4 v9, 0x0

    :goto_5
    const-string v5, " "

    const/4 v8, 0x3

    new-array v8, v8, [Ljava/lang/CharSequence;

    aput-object v6, v8, v4

    const/4 v6, 0x1

    aput-object v7, v8, v6

    const/4 v6, 0x2

    aput-object v9, v8, v6

    invoke-static {v5, v8}, Ljava/lang/String;->join(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    monitor-exit p1

    sput-object v5, LCg2;->f:Ljava/lang/String;

    goto :goto_8

    :catchall_1
    move-exception v0

    goto :goto_7

    :goto_6
    :try_start_9
    monitor-exit v8
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :try_start_a
    throw v0

    :goto_7
    monitor-exit p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    throw v0

    :cond_6
    :goto_8
    sget-object p1, LCg2;->f:Ljava/lang/String;

    :try_start_b
    const-string v5, "SHA-256"

    invoke-static {v5}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v5

    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object p1
    :try_end_b
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_b .. :try_end_b} :catch_4

    sput-object p1, LCg2;->e:[B

    goto :goto_9

    :catch_4
    move-exception p1

    new-instance v0, Ljava/lang/InternalError;

    const-string v1, "Message digest algorithm not supported."

    invoke-direct {v0, v1, p1}, Ljava/lang/InternalError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_7
    :goto_9
    sget-object p1, LCg2;->e:[B

    array-length v5, p1

    invoke-static {p1, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    const/4 v5, 0x6

    invoke-static {v4, p1, v5}, LIK1;->y0(I[BI)J

    move-result-wide v4

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    iput-wide v0, p0, LiP;->b:J

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final getAsLong()J
    .locals 2

    iget v0, p0, LiP;->a:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, LiP;->b:J

    return-wide v0

    :pswitch_0
    iget-wide v0, p0, LiP;->b:J

    return-wide v0

    :pswitch_1
    iget-wide v0, p0, LiP;->b:J

    return-wide v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
