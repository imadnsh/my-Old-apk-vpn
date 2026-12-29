.class public final LHw2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:I

.field public final d:J

.field public final e:J

.field public final f:I

.field public final g:J

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public k:I

.field public l:I

.field public final m:Lcom/speedchecker/android/sdk/Public/PayloadType;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LHw2;->k:I

    iput v0, p0, LHw2;->l:I

    const-string v0, "server_address"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "159.223.21.76"

    :goto_0
    iput-object v0, p0, LHw2;->a:Ljava/lang/String;

    const-string v0, "port_sip"

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    goto :goto_1

    :cond_1
    const v0, 0xc352

    :goto_1
    iput v0, p0, LHw2;->b:I

    const-string v2, "port_rtp"

    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    goto :goto_2

    :cond_2
    const v2, 0xc351

    :goto_2
    iput v2, p0, LHw2;->c:I

    const-string v2, "sip_timeout_ms"

    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-wide/16 v3, 0x2710

    if-eqz v2, :cond_3

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    goto :goto_3

    :cond_3
    move-wide v5, v3

    :goto_3
    iput-wide v5, p0, LHw2;->d:J

    const-string v2, "rtp_timeout_ms"

    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    :cond_4
    iput-wide v3, p0, LHw2;->e:J

    const-string v1, "count"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    goto :goto_4

    :cond_5
    const/4 v1, 0x3

    :goto_4
    iput v1, p0, LHw2;->f:I

    const-string v1, "call_duration_ms"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v1

    goto :goto_5

    :cond_6
    const-wide/16 v1, 0x7d0

    :goto_5
    iput-wide v1, p0, LHw2;->g:J

    const-string v1, "param_payload_type_value"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    goto :goto_6

    :cond_7
    sget v1, Lpy2;->a:I

    :goto_6
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getByCodecValue(I)Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-result-object v1

    iput-object v1, p0, LHw2;->m:Lcom/speedchecker/android/sdk/Public/PayloadType;

    const-string v1, "to"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "@home>"

    const-string v3, " <sip:"

    if-nez v1, :cond_8

    invoke-static {}, Lpy2;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3, v1, v2}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_8
    iput-object v1, p0, LHw2;->h:Ljava/lang/String;

    const-string v1, "from"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_9

    invoke-static {}, Lpy2;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3, v1, v2}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_9
    iput-object v1, p0, LHw2;->i:Ljava/lang/String;

    const-string v1, "via"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_a

    invoke-static {}, Lpy2;->a()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "SIP/2.0/UDP random."

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".domain:"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_a
    iput-object p1, p0, LHw2;->j:Ljava/lang/String;

    return-void
.end method

.method public static b(Ljava/net/DatagramSocket;)Ljava/lang/String;
    .locals 3

    const/16 v0, 0x400

    :try_start_0
    new-array v1, v0, [B

    new-instance v2, Ljava/net/DatagramPacket;

    invoke-direct {v2, v1, v0}, Ljava/net/DatagramPacket;-><init>([BI)V

    invoke-virtual {p0, v2}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    new-instance p0, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getData()[B

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static c(LHw2;JLcom/speedchecker/android/sdk/Public/PayloadType;Ljava/lang/String;)Ljava/util/HashMap;
    .locals 11

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    :try_start_0
    new-instance v2, Lne0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, v2, Lne0;->a:Z

    new-instance v0, LUi0;

    invoke-direct {v0}, LUi0;-><init>()V

    sget-object v3, Lzc0;->e:Lzc0;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v3, v0, LUi0;->j:Lzc0;

    invoke-virtual {v0}, LUi0;->a()LTi0;

    move-result-object v0

    iput-object v0, v2, Lne0;->b:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, v2, Lne0;->c:Ljava/lang/Object;

    invoke-static {p4}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v3

    iget v4, p0, LHw2;->c:I

    new-instance p4, Ljava/util/Random;

    invoke-direct {p4}, Ljava/util/Random;-><init>()V

    const v5, 0x7fffffff

    invoke-virtual {p4, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v6

    iget-wide v9, p0, LHw2;->e:J

    move-wide v7, p1

    move-object v5, p3

    invoke-virtual/range {v2 .. v10}, Lne0;->a(Ljava/net/InetAddress;ILcom/speedchecker/android/sdk/Public/PayloadType;IJJ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    move-object p0, v0

    const-string p1, "ERROR"

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v1
.end method

.method public static d(Ljava/net/DatagramSocket;Ljava/net/InetAddress;ILjava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "VoIPCallTask::sendMessage -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p3}, Ljava/lang/String;->getBytes()[B

    move-result-object p3

    new-instance v0, Ljava/net/DatagramPacket;

    array-length v1, p3

    invoke-direct {v0, p3, v1, p1, p2}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    invoke-virtual {p0, v0}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final a(LAw2;)Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;
    .locals 11

    iget-wide v0, p0, LHw2;->d:J

    iget v2, p0, LHw2;->f:I

    new-instance v3, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;

    invoke-direct {v3}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;-><init>()V

    :try_start_0
    invoke-virtual {v3, v2}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setTaskCallAttemptCount(I)V

    iget-wide v4, p0, LHw2;->g:J

    invoke-virtual {v3, v4, v5}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setTaskCallDuration(J)V

    iget-wide v4, p0, LHw2;->e:J

    invoke-virtual {v3, v4, v5}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setTaskRtpTimeout(J)V

    invoke-virtual {v3, v0, v1}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setTaskSipTimeout(J)V

    iget-object v4, p0, LHw2;->m:Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setTaskPayloadType(Lcom/speedchecker/android/sdk/Public/PayloadType;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, 0x0

    invoke-interface {p1, v5}, LAw2;->a(I)V

    :goto_0
    const/16 v6, 0x64

    if-ge v5, v2, :cond_2

    new-instance v7, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;

    invoke-direct {v7}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;-><init>()V

    invoke-virtual {v7, v5}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setId(I)V

    new-instance v8, Ljava/util/concurrent/CountDownLatch;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    new-instance v9, Ljava/lang/Thread;

    new-instance v10, Low2;

    invoke-direct {v10, p0, v7, v8}, Low2;-><init>(LHw2;Lcom/speedchecker/android/sdk/Public/VoIPCallResult;Ljava/util/concurrent/CountDownLatch;)V

    invoke-direct {v9, v10}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v8, v0, v1, v9}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    move-result v8

    if-nez v8, :cond_0

    sget-object v8, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->TIMEOUT:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-virtual {v7, v8}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setResultState(Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;)V

    :cond_0
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    int-to-float v7, v5

    const/high16 v8, 0x3f800000    # 1.0f

    add-float/2addr v7, v8

    int-to-float v8, v2

    div-float/2addr v7, v8

    const/high16 v8, 0x42c80000    # 100.0f

    mul-float/2addr v7, v8

    float-to-int v7, v7

    if-ge v7, v6, :cond_1

    invoke-interface {p1, v7}, LAw2;->a(I)V

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    iget v0, p0, LHw2;->l:I

    invoke-virtual {v3, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setCallCompletionSuccessCount(I)V

    iget v0, p0, LHw2;->k:I

    invoke-virtual {v3, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setCallSetupSuccessCount(I)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v3, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->setCallResultList(Ljava/util/List;)V

    invoke-interface {p1, v6}, LAw2;->a(I)V

    invoke-interface {p1, v3}, LAw2;->a(Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :goto_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v3
.end method
