.class public final Lsy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

.field public static Z:LjA2;

.field public static final a0:Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;


# instance fields
.field public A:Ljava/util/ArrayList;

.field public B:Landroid/util/SparseIntArray;

.field public C:Ljava/util/HashMap;

.field public D:Ljava/util/HashMap;

.field public E:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

.field public F:LSj1;

.field public G:Ljava/lang/String;

.field public H:Ljava/lang/String;

.field public I:Ljava/util/ArrayList;

.field public J:Ljava/lang/Thread;

.field public final K:[Landroid/os/Looper;

.field public L:Ljava/lang/Thread;

.field public M:Ljava/lang/Thread;

.field public N:Ljava/lang/Thread;

.field public O:Z

.field public P:Z

.field public final Q:[J

.field public R:Ljava/lang/String;

.field public S:Z

.field public T:Z

.field public U:Landroid/telephony/TelephonyManager;

.field public V:Ljava/lang/Integer;

.field public final W:Ljava/util/ArrayList;

.field public final X:Ljava/util/ArrayList;

.field public a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

.field public final b:Ljava/util/TreeMap;

.field public final c:Ljava/util/TreeMap;

.field public volatile d:Z

.field public final e:D

.field public f:Lcom/speedchecker/android/sdk/Public/Server;

.field public g:Ljava/lang/Thread;

.field public h:Landroid/content/Context;

.field public i:LL6;

.field public j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

.field public k:I

.field public l:I

.field public m:I

.field public n:D

.field public o:D

.field public p:D

.field public q:J

.field public r:J

.field public s:D

.field public t:D

.field public u:I

.field public v:I

.field public w:Ljava/util/ArrayList;

.field public x:Ljava/util/ArrayList;

.field public y:Ljava/util/ArrayList;

.field public z:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;-><init>()V

    sput-object v0, Lsy2;->a0:Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Public/Server;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;-><init>()V

    iput-object v0, p0, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    iput-object v0, p0, Lsy2;->b:Ljava/util/TreeMap;

    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    iput-object v0, p0, Lsy2;->c:Ljava/util/TreeMap;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsy2;->d:Z

    const-wide/high16 v1, 0x402e000000000000L    # 15.0

    iput-wide v1, p0, Lsy2;->e:D

    const-string v1, ""

    iput-object v1, p0, Lsy2;->G:Ljava/lang/String;

    iput-object v1, p0, Lsy2;->H:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v2, v2, [Landroid/os/Looper;

    iput-object v2, p0, Lsy2;->K:[Landroid/os/Looper;

    const/4 v2, 0x4

    new-array v2, v2, [J

    iput-object v2, p0, Lsy2;->Q:[J

    iput-object v1, p0, Lsy2;->R:Ljava/lang/String;

    iput-boolean v0, p0, Lsy2;->S:Z

    iput-boolean v0, p0, Lsy2;->T:Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lsy2;->W:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lsy2;->X:Ljava/util/ArrayList;

    iput-object p1, p0, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    const/4 p1, 0x0

    iput-object p1, p0, Lsy2;->g:Ljava/lang/Thread;

    iput v0, p0, Lsy2;->k:I

    return-void
.end method

.method public static e(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 9

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-object v0, v0, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    const-string v1, "probeapilogger.speedcheckerapi.com"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v1

    iget-boolean v1, v1, Lxw2;->k:Z

    if-nez v1, :cond_1

    const-string p0, "SpeedTest::sendToLogS - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_1
    const-string v1, "SpeedTest::sendToLogS: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x0

    :try_start_0
    const-string v2, "application/json; charset=utf-8"

    invoke-static {v2}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    move-result-object v2

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object v2

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "key_auth_token"

    const-string v5, ""

    invoke-virtual {v3, v4, v5}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move v5, v1

    :goto_0
    const-string v6, "/logs"

    if-ge v5, v4, :cond_3

    :try_start_1
    invoke-virtual {v3, v5}, Ljava/lang/String;->codePointAt(I)I

    move-result v7

    invoke-static {v7}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v8

    if-nez v8, :cond_2

    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v4

    iget-object v4, v4, LTw2;->a:LTx2;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0, v2, v3}, LTx2;->b(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;)Lretrofit2/Call;

    move-result-object v0

    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object v0

    invoke-virtual {v0}, Lretrofit2/Response;->code()I

    move-result v0

    :goto_1
    move v1, v0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-static {v7}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr v5, v6

    goto :goto_0

    :cond_3
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v3

    iget-object v3, v3, LTw2;->a:LTx2;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0, v2}, LTx2;->d(Ljava/lang/String;Lokhttp3/RequestBody;)Lretrofit2/Call;

    move-result-object v0

    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object v0

    invoke-virtual {v0}, Lretrofit2/Response;->code()I

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Error send logS : "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_3
    const/16 v0, 0xc8

    const/4 v2, 0x0

    if-ne v1, v0, :cond_5

    const-string v0, "SpeedTest::sendToLogS:Success"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "state"

    const-string v3, "ST_SENT"

    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p0}, LSw2;->S(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v1, "data"

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    sget-object v1, LLz2;->k:LLz2;

    invoke-virtual {p1, p0, v1, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    sget-object v1, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-virtual {p1, p0, v1}, LOz2;->c(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V

    invoke-static {p0, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    goto :goto_4

    :cond_5
    :try_start_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "! SpeedTest::sendToLogs:BACKUP! -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "Backup"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {p1, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    new-instance v0, LGw2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, LGw2;->b:J

    const-string v1, "logS"

    iput-object v1, v0, LGw2;->c:Ljava/lang/String;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, LGw2;->d:Ljava/lang/String;

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    filled-new-array {v0}, [LGw2;

    move-result-object v0

    invoke-virtual {p1, v0}, LXx2;->n([LGw2;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    sget-object v0, LLz2;->p:LLz2;

    invoke-virtual {p1, p0, v0, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    sget-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-virtual {p1, p0, v0}, LOz2;->c(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :catch_1
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    return-void
.end method

.method public static g(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 7

    const-string v0, "SpeedTest:SendBackupToLogS - START"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-object v0, v0, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    const-string v1, "probeapilogger.speedcheckerapi.com"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v1

    iget-boolean v1, v1, Lxw2;->k:Z

    if-nez v1, :cond_1

    const-string p0, "SpeedTest::sendToLogS - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return v2

    :cond_1
    const-string v1, "SpeedTest::sendToLogS: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    const-string v1, "application/json; charset=utf-8"

    invoke-static {v1}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    move-result-object v1

    invoke-static {v1, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object p1

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    const-string v1, "key_auth_token"

    const-string v3, ""

    invoke-virtual {p0, v1, v3}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move v3, v2

    :goto_0
    const-string v4, "/logs"

    if-ge v3, v1, :cond_3

    :try_start_1
    invoke-virtual {p0, v3}, Ljava/lang/String;->codePointAt(I)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v1

    iget-object v1, v1, LTw2;->a:LTx2;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0, p1, p0}, LTx2;->b(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0

    invoke-virtual {p0}, Lretrofit2/Response;->code()I

    move-result p0

    goto :goto_2

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_2
    invoke-static {v5}, Ljava/lang/Character;->charCount(I)I

    move-result v4

    add-int/2addr v3, v4

    goto :goto_0

    :cond_3
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object p0

    iget-object p0, p0, LTw2;->a:LTx2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v0, p1}, LTx2;->d(Ljava/lang/String;Lokhttp3/RequestBody;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0

    invoke-virtual {p0}, Lretrofit2/Response;->code()I

    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Error send logS : "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move p0, v2

    :goto_2
    const/16 p1, 0xc8

    if-ne p0, p1, :cond_4

    const/4 v2, 0x1

    :cond_4
    return v2
.end method


# virtual methods
.method public final a(I)V
    .locals 3

    iget-object v0, p0, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ldm;

    const/16 v1, 0x13

    invoke-direct {v0, p0, p1, v1}, Ldm;-><init>(Ljava/lang/Object;II)V

    sget-object p1, Lsy2;->Z:LjA2;

    iput-object v0, p1, LjA2;->e:LgA2;

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, LK82;

    const/16 v2, 0xc

    invoke-direct {v1, p1, v2}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, LjA2;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "[UPnPIS:2]"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, LjA2;->a:Ljava/lang/String;

    return-void
.end method

.method public final b(ILjava/io/Serializable;)V
    .locals 1

    new-instance v0, Landroid/os/Message;

    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    iput p1, v0, Landroid/os/Message;->what:I

    iput-object p2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    iget-object p1, p0, Lsy2;->i:LL6;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    :cond_0
    return-void
.end method

.method public final c(Landroid/content/Context;)V
    .locals 4

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    iput-object v0, p0, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lsy2;->V:Ljava/lang/Integer;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lsy2;->h:Landroid/content/Context;

    new-instance p1, LL6;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    const/4 v1, 0x7

    invoke-direct {p1, p0, v0, v1}, LL6;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object p1, p0, Lsy2;->i:LL6;

    iget-object p1, p0, Lsy2;->g:Ljava/lang/Thread;

    if-eqz p1, :cond_0

    const-string p1, "startAsync:testThread != null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    const-string p1, ""

    sput-object p1, LRx2;->a:Ljava/lang/String;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lsy2;->d:Z

    const/4 v0, 0x1

    iput v0, p0, Lsy2;->k:I

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Lsy2;->b(ILjava/io/Serializable;)V

    iput p1, p0, Lsy2;->l:I

    iput p1, p0, Lsy2;->m:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsy2;->n:D

    iput-wide v0, p0, Lsy2;->o:D

    iput-wide v0, p0, Lsy2;->p:D

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lsy2;->q:J

    iput-wide v2, p0, Lsy2;->r:J

    iput-wide v0, p0, Lsy2;->s:D

    iput-wide v0, p0, Lsy2;->t:D

    iput p1, p0, Lsy2;->u:I

    iput p1, p0, Lsy2;->v:I

    new-instance p1, Ljava/lang/Thread;

    invoke-direct {p1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, Lsy2;->g:Ljava/lang/Thread;

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final d(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Landroid/util/SparseIntArray;Ljava/util/HashMap;Ljava/util/HashMap;Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v3, "|"

    const-string v0, "subId_"

    const-string v4, "4.2.299|"

    const-string v5, "SpeedTest:prepareDataForLogs - START"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v6, "Version"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->d()I

    move-result v7

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    const-string v6, "LOCATION_HELPER_MAX_VALID_ACCURACY"

    iget-object v4, v4, LDz2;->b:Landroid/content/Context;

    invoke-static {v4}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    const/16 v8, 0x1f4

    invoke-interface {v4, v6, v8}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    const-string v6, "LOCATION_HELPER_TIMEOUT"

    const-wide/16 v9, 0x2710

    invoke-virtual {v4, v6, v9, v10}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v9

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    const-string v6, "LOCATION_HELPER_VALID_TIME_MS"

    const-wide/16 v11, 0x3a98

    invoke-virtual {v4, v6, v11, v12}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v11

    invoke-static {v2}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v6

    invoke-virtual/range {v6 .. v12}, LSx2;->c(IIJJ)Landroid/location/Location;

    move-result-object v4

    if-nez v4, :cond_0

    invoke-static {v2}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v4

    invoke-virtual {v4}, LSx2;->b()Landroid/location/Location;

    move-result-object v4

    goto :goto_1

    :catch_0
    move-exception v0

    :goto_0
    move-object v1, v0

    goto/16 :goto_14

    :cond_0
    :goto_1
    invoke-static {}, LSw2;->y()Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v5}, Ldv2;->b(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    const-string v7, "connectivity"

    invoke-virtual {v2, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/net/ConnectivityManager;

    invoke-virtual {v7}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v7

    if-eqz v7, :cond_1

    const-string v8, "DownstreamBandwidth"

    invoke-virtual {v7}, Landroid/net/NetworkCapabilities;->getLinkDownstreamBandwidthKbps()I

    move-result v9

    invoke-virtual {v5, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v8, "UpstreamBandwidth"

    invoke-virtual {v7}, Landroid/net/NetworkCapabilities;->getLinkUpstreamBandwidthKbps()I

    move-result v7

    invoke-virtual {v5, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_1
    :try_start_2
    invoke-static {v2, v4}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v2, v4}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v10, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v10, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v10

    invoke-static {v2}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v11

    iget-object v12, v1, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v2, v12}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v12

    iget-object v13, v1, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v13}, LSw2;->d(Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v13

    const/4 v14, 0x2

    if-eqz v13, :cond_2

    const-string v15, "WIFI"

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v15

    if-le v15, v14, :cond_2

    const-string v12, "5G"

    :cond_2
    const-string v15, "OverrideNetworkType"

    invoke-virtual {v5, v15, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v13, "isVpnActive"

    invoke-static {}, LSw2;->s()Z

    move-result v15

    invoke-virtual {v5, v13, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v11, :cond_3

    const-string v13, "Charging"

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    invoke-virtual {v5, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    :cond_3
    if-eqz v4, :cond_4

    new-instance v11, Lorg/json/JSONObject;

    invoke-direct {v11}, Lorg/json/JSONObject;-><init>()V

    const-string v13, "Latitude"

    invoke-virtual {v4}, Landroid/location/Location;->getLatitude()D

    move-result-wide v14

    move-object/from16 v17, v6

    const/4 v6, 0x5

    invoke-static {v6, v14, v15}, LSw2;->a(ID)D

    move-result-wide v14

    invoke-virtual {v11, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v13, "Longitude"

    invoke-virtual {v4}, Landroid/location/Location;->getLongitude()D

    move-result-wide v14

    invoke-static {v6, v14, v15}, LSw2;->a(ID)D

    move-result-wide v14

    invoke-virtual {v11, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v13, "Accuracy"

    invoke-virtual {v4}, Landroid/location/Location;->getAccuracy()F

    move-result v14

    float-to-double v14, v14

    const/4 v6, 0x2

    invoke-static {v6, v14, v15}, LSw2;->a(ID)D

    move-result-wide v14

    invoke-virtual {v11, v13, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v6, "Provider"

    invoke-virtual {v4}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v6, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v6, "Altitude"

    invoke-virtual {v4}, Landroid/location/Location;->getAltitude()D

    move-result-wide v13

    const/4 v15, 0x5

    invoke-static {v15, v13, v14}, LSw2;->a(ID)D

    move-result-wide v13

    invoke-virtual {v11, v6, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v6, "Speed"

    invoke-virtual {v4}, Landroid/location/Location;->getSpeed()F

    move-result v13

    float-to-double v13, v13

    const/4 v15, 0x2

    invoke-static {v15, v13, v14}, LSw2;->a(ID)D

    move-result-wide v13

    invoke-virtual {v11, v6, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v6, "Time"

    invoke-virtual {v4}, Landroid/location/Location;->getTime()J

    move-result-wide v13

    invoke-virtual {v11, v6, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v6, "LocationSeconds"

    invoke-static {v4}, LSx2;->a(Landroid/location/Location;)J

    move-result-wide v13

    invoke-virtual {v11, v6, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v6, "Location"

    invoke-virtual {v5, v6, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_2

    :cond_4
    move-object/from16 v17, v6

    :goto_2
    if-eqz v7, :cond_5

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_5

    const-string v6, "CountryCode"

    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_5
    if-eqz v8, :cond_6

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_6

    const-string v6, "CityName"

    invoke-virtual {v5, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_6
    sget-object v6, LRx2;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_7

    const-string v6, "CF"

    sget-object v8, LRx2;->a:Ljava/lang/String;

    invoke-virtual {v5, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_7
    iget-boolean v6, v1, Lsy2;->S:Z

    const/4 v8, 0x1

    if-eqz v6, :cond_8

    const-string v6, "isUnstableWifi"

    invoke-virtual {v5, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_8
    iget-boolean v6, v1, Lsy2;->T:Z

    if-eqz v6, :cond_9

    const-string v6, "isCrossTraffic"

    invoke-virtual {v5, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_9
    invoke-static {v2}, Lbz2;->C(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_d

    invoke-virtual {v6}, Lorg/json/JSONObject;->length()I

    move-result v8

    if-lez v8, :cond_d

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v8

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_c

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    invoke-virtual/range {p4 .. p4}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "ServiceStateMap"

    new-instance v11, Ljava/util/HashMap;

    move-object/from16 v13, p4

    invoke-direct {v11, v13}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v11}, LSw2;->k(Ljava/util/HashMap;)Lorg/json/JSONObject;

    move-result-object v11

    invoke-virtual {v8, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_3

    :catch_2
    move-exception v0

    :try_start_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :cond_a
    :goto_3
    :try_start_5
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    invoke-virtual/range {p5 .. p5}, Ljava/util/HashMap;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_b

    if-eqz v0, :cond_b

    iget-boolean v0, v0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendSignalStrengthDetails:Z

    if-eqz v0, :cond_b

    const-string v0, "SignalStrengthsMap"

    new-instance v11, Ljava/util/HashMap;

    move-object/from16 v13, p5

    invoke-direct {v11, v13}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v11}, LSw2;->k(Ljava/util/HashMap;)Lorg/json/JSONObject;

    move-result-object v11

    invoke-virtual {v8, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_4

    :catch_3
    move-exception v0

    goto :goto_5

    :cond_b
    :goto_4
    const-string v0, "SignalStrengthsSummary"

    invoke-virtual/range {p6 .. p6}, Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;->getJsonValue()Lorg/json/JSONObject;

    move-result-object v11

    invoke-virtual {v8, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_6

    :goto_5
    :try_start_6
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_c
    :goto_6
    const-string v0, "Subscriptions"

    invoke-virtual {v5, v0, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_d
    invoke-static {v2, v7}, LSy2;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    const-string v0, "NONE"

    goto :goto_7

    :cond_e
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    :goto_7
    invoke-static {v2}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v6

    invoke-virtual {v6}, Lxw2;->g()Z

    move-result v6

    if-eqz v6, :cond_f

    invoke-static {v2, v4, v5}, LBz2;->b(Landroid/content/Context;Landroid/location/Location;Lorg/json/JSONObject;)V

    :cond_f
    const-string v4, "DownloadTransferredMb"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadTransferredMb()D

    move-result-wide v6

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v4, "UploadTransferredMb"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadTransferredMb()D

    move-result-wide v6

    invoke-virtual {v5, v4, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v4

    iget-object v4, v4, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    if-eqz v4, :cond_10

    const-string v4, "CustomServerDownloadURL"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_10
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v4

    iget-object v4, v4, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    if-eqz v4, :cond_11

    const-string v4, "CustomServerUploadURL"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_11
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadCrossTrafficSpeed()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_12

    const-string v4, "DownloadCrossTrafficSpeed"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadCrossTrafficSpeed()Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_12
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadCrossTrafficSpeed()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_13

    const-string v4, "UploadCrossTrafficSpeed"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadCrossTrafficSpeed()Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_13
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadCrossTrafficTransferredMb()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_14

    const-string v4, "DownloadCrossTrafficMb"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadCrossTrafficTransferredMb()Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_14
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadCrossTrafficTransferredMb()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_15

    const-string v4, "UploadCrossTrafficMb"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadCrossTrafficTransferredMb()Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_15
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getCrossTrafficStatsErrors()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_16

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getCrossTrafficStatsErrors()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_16

    const-string v4, "CrossTrafficStatsErrors"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getCrossTrafficStatsErrors()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_16
    const-string v4, "DownloadThreadsUsed"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadThreadsUsed()Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "UploadThreadsUsed"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadThreadsUsed()Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual/range {p3 .. p3}, Landroid/util/SparseIntArray;->size()I

    move-result v4

    if-lez v4, :cond_17

    const-string v4, "PoorDominance"

    invoke-static/range {p3 .. p3}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_17
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPreTestPingSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    const-string v6, ""

    move-object v7, v6

    :goto_8
    :try_start_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_18

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Float;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_8

    :cond_18
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object v8, v6

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_19

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Long;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_9

    :cond_19
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object v11, v6

    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_1a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Long;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    goto :goto_a

    :cond_1a
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getLinkSpeedSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object v13, v6

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_1b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Double;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    goto :goto_b

    :cond_1b
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPingToRouterSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object v14, v6

    :goto_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_1c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Double;

    move-object/from16 p3, v4

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    move-object/from16 v4, p3

    goto :goto_c

    :cond_1c
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadUsedThreadSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object v15, v6

    :goto_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_1d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 p3, v4

    move-object/from16 v4, v16

    check-cast v4, Ljava/lang/Integer;

    move-object/from16 p4, v6

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v4, p3

    move-object/from16 v6, p4

    goto :goto_d

    :cond_1d
    move-object/from16 p4, v6

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadUsedThreadSamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object/from16 v6, p4

    :goto_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_1e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 p3, v4

    move-object/from16 v4, v16

    check-cast v4, Ljava/lang/Integer;

    move-object/from16 v16, v10

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    move-object/from16 v4, p3

    move-object/from16 v10, v16

    goto :goto_e

    :cond_1e
    move-object/from16 v16, v10

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getRSSISamples()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object/from16 v10, p4

    move-object/from16 p3, v4

    move-object v4, v10

    :goto_f
    invoke-interface/range {p3 .. p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_1f

    invoke-interface/range {p3 .. p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v19, v9

    move-object/from16 v9, v18

    check-cast v9, Ljava/lang/Integer;

    move-object/from16 v18, v12

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v9, 0xb

    invoke-static {v4, v9}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v4

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v12, v18

    move-object/from16 v9, v19

    goto :goto_f

    :cond_1f
    move-object/from16 v19, v9

    move-object/from16 v18, v12

    iget-object v9, v1, Lsy2;->W:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    move-object/from16 v12, p4

    :goto_10
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v20
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    if-eqz v20, :cond_20

    :try_start_8
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 p3, v9

    move-object/from16 v9, v20

    check-cast v9, Ljava/lang/Long;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    move-object/from16 v2, p1

    move-object/from16 v9, p3

    goto :goto_10

    :catch_4
    move-exception v0

    move-object/from16 v2, p1

    goto/16 :goto_0

    :cond_20
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_21

    const-string v2, "FilteredDownloadSamples"

    invoke-virtual {v5, v2, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_21
    iget-object v2, v1, Lsy2;->X:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object/from16 v9, p4

    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_22

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Long;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v1, p0

    goto :goto_11

    :cond_22
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_23

    const-string v1, "FilteredUploadSamples"

    invoke-virtual {v5, v1, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_23
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_24

    const-string v1, "DownloadUsedThreadSamples"

    invoke-virtual {v5, v1, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_24
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_25

    const-string v1, "UploadUsedThreadSamples"

    invoke-virtual {v5, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_25
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_26

    const-string v1, "PreTestPingSamples"

    invoke-virtual {v5, v1, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_26
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_27

    const-string v1, "DownloadSamples2"

    invoke-virtual {v5, v1, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_27
    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_28

    const-string v1, "UploadSamples2"

    invoke-virtual {v5, v1, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_28
    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_29

    const-string v1, "WifiLinkSpeedSamples"

    invoke-virtual {v5, v1, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_29
    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2a

    const-string v1, "PingToRouterSamples"

    invoke-virtual {v5, v1, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2a
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2b

    const-string v1, "WifiRSSISamples"

    invoke-virtual {v5, v1, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2b
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, "WifiRSSISamplesLevels"

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2c
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getTestOptions()Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    move-result-object v1

    if-eqz v1, :cond_2d

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getTestOptions()Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getJsonObject()Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v1

    if-lez v1, :cond_2d

    const-string v1, "TestOptions"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getTestOptions()Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getJsonObject()Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2d
    invoke-static/range {p1 .. p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1}, LDz2;->t()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2e

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2e

    const-string v2, "CustomerTag"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2e
    invoke-static/range {p1 .. p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1}, LDz2;->w()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2f

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2f

    const-string v2, "CustomerID"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2f
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "DefaultSubId"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "DefaultDataSubId"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p1 .. p1}, Lbz2;->u(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_30

    const-string v2, "PhoneCount"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    :cond_30
    move-object/from16 v2, p1

    :try_start_9
    invoke-static {v2, v5}, LSw2;->p(Landroid/content/Context;Lorg/json/JSONObject;)V

    const-string v1, "MSISDN"

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->u()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "UserID"

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->v()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "BatteryLev"

    invoke-static {v2}, LSw2;->T(Landroid/content/Context;)I

    move-result v4

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "AvailableRAM"

    const-string v4, "activity"

    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/ActivityManager;

    new-instance v6, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v6}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    if-eqz v4, :cond_31

    invoke-virtual {v4, v6}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    :cond_31
    iget-wide v6, v6, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "TestID"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getTestUUID()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Timestamp"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDate()Ljava/util/Date;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v6

    invoke-virtual {v5, v1, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v1, "Brand"

    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Device"

    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Hardware"

    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "BuildId"

    sget-object v4, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "ActiveConnection"

    move-object/from16 v12, v18

    invoke-virtual {v5, v1, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "DeviceInfo"

    move-object/from16 v4, v19

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "PackageName"

    move-object/from16 v4, v16

    invoke-virtual {v5, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "UniqueID"

    invoke-virtual {v5, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "OSVersion"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v17, :cond_32

    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_32

    const-string v0, "OS"

    move-object/from16 v1, v17

    invoke-virtual {v5, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_32
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Time="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDate()Ljava/util/Date;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "|PacketLoss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPacketLoss()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "|PacketLossUL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPacketLossUL()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "|PacketLossDL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPacketLossDL()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "|Ping="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "|Jitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getJitter()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "|DownloadSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSpeed()Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "|UploadSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSpeed()Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "|TestLength="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getLength()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    :try_start_a
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|Domain="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v3

    iget-object v3, v3, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|Server="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v3

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Public/Server;->printInfo()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|ServerID="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v3

    iget-object v3, v3, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "|IP="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    move-object/from16 v3, p2

    :try_start_b
    iget-object v4, v3, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->UserIP:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_12

    :catch_5
    move-object/from16 v3, p2

    :catch_6
    :goto_12
    :try_start_c
    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->isValid()Z

    move-result v1

    if-eqz v1, :cond_33

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "|TestStatus=OK"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_13

    :cond_33
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "|TestStatus=ERROR"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_13
    const-string v1, "TestResult"

    invoke-virtual {v5, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0

    goto :goto_16

    :goto_14
    :try_start_d
    const-string v0, "ERROR"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_d
    .catch Lorg/json/JSONException; {:try_start_d .. :try_end_d} :catch_7

    goto :goto_15

    :catch_7
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_15
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_16
    invoke-static {v2, v5}, Lsy2;->e(Landroid/content/Context;Lorg/json/JSONObject;)V

    return-void
.end method

.method public final f(ILjava/util/ArrayList;)Z
    .locals 34

    move-object/from16 v1, p0

    move/from16 v0, p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "runDownloadTest: %d"

    invoke-static {v3, v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x4

    iput v3, v1, Lsy2;->k:I

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v3, v4}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v4, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v4, v4, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-nez v4, :cond_0

    iget-object v4, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v4, v4, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->Scheme:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "://"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->DownloadFolderPath:Ljava/lang/String;

    const-string v6, "image31.jpg"

    invoke-static {v5, v6, v4}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v4

    :goto_0
    iget-object v5, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getAdditionalThreadsCount()I

    move-result v5

    add-int/2addr v5, v0

    new-array v6, v5, [LKw2;

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v5, :cond_1

    new-instance v9, LKw2;

    const-string v10, "?getId="

    invoke-static {v4, v10}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v11

    invoke-virtual {v11}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v9, v8, v10}, LKw2;-><init>(ILjava/lang/String;)V

    aput-object v9, v6, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_2
    if-ge v4, v0, :cond_2

    aget-object v8, v6, v4

    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-object v4, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getConnectionTimeoutMs()I

    move-result v4

    int-to-long v10, v4

    add-long/2addr v8, v10

    const/4 v4, 0x0

    :goto_3
    const/16 v10, 0x9

    const-wide/16 v11, 0x0

    if-nez v4, :cond_7

    const/4 v14, 0x0

    :goto_4
    if-ge v14, v0, :cond_6

    aget-object v15, v6, v14

    move-wide/from16 v17, v8

    const/16 v16, 0x0

    iget-wide v7, v15, LKw2;->d:J

    cmp-long v7, v7, v11

    if-eqz v7, :cond_3

    const/4 v4, 0x1

    goto :goto_6

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    cmp-long v7, v7, v17

    if-lez v7, :cond_5

    move/from16 v0, v16

    :goto_5
    if-ge v0, v5, :cond_4

    aget-object v2, v6, v0

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v3, v2, LKw2;->e:Ljava/lang/Boolean;

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_4
    iput v10, v1, Lsy2;->k:I

    const-string v0, "Connection timeout. DOWNLOAD stage"

    invoke-virtual {v1, v10, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    return v16

    :cond_5
    add-int/lit8 v14, v14, 0x1

    move-wide/from16 v8, v17

    goto :goto_4

    :cond_6
    move-wide/from16 v17, v8

    const/16 v16, 0x0

    :goto_6
    move-wide/from16 v8, v17

    goto :goto_3

    :cond_7
    const/16 v16, 0x0

    iget-object v4, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v4}, Ljava/util/TreeMap;->clear()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    move v4, v0

    move-wide/from16 v19, v7

    move-wide v14, v11

    move-wide/from16 v17, v14

    :goto_7
    const-wide/16 v21, 0x64

    mul-long v14, v14, v21

    const-wide v23, 0x408f400000000000L    # 1000.0

    const-wide/high16 v25, 0x4090000000000000L    # 1024.0

    :try_start_0
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadTimeMs()I

    move-result v0

    int-to-long v11, v0

    div-long/2addr v14, v11

    long-to-int v0, v14

    rem-int/lit8 v0, v0, 0x13
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_7

    if-nez v0, :cond_9

    :try_start_1
    iget-boolean v0, v1, Lsy2;->d:Z

    if-eqz v0, :cond_9

    move/from16 v0, v16

    :goto_8
    if-ge v0, v5, :cond_8

    aget-object v7, v6, v0

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v8, v7, LKw2;->e:Ljava/lang/Boolean;

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :catch_0
    move-exception v0

    :goto_9
    move-object/from16 v19, v6

    const/16 v27, 0x1

    goto/16 :goto_17

    :cond_8
    iput v10, v1, Lsy2;->k:I

    const-string v0, "No connection or \'stop threads\' action. DOWNLOAD stage"

    invoke-virtual {v1, v10, v0}, Lsy2;->b(ILjava/io/Serializable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return v16

    :cond_9
    :try_start_2
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadSampleTimeMs()I

    move-result v0

    int-to-long v11, v0

    invoke-static {v11, v12}, LSw2;->m(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7

    move/from16 v0, v16

    const/4 v9, 0x1

    const-wide/16 v14, 0x0

    :goto_a
    if-ge v0, v4, :cond_b

    if-eqz v9, :cond_a

    :try_start_3
    aget-object v9, v6, v0

    iget-boolean v9, v9, LKw2;->c:Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-eqz v9, :cond_a

    const/4 v9, 0x1

    goto :goto_b

    :cond_a
    move/from16 v9, v16

    :goto_b
    :try_start_4
    aget-object v10, v6, v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    move-wide/from16 v28, v14

    const/16 v27, 0x1

    :try_start_5
    iget-wide v13, v10, LKw2;->d:J
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    add-long v14, v28, v13

    add-int/lit8 v0, v0, 0x1

    const/16 v10, 0x9

    goto :goto_a

    :catch_1
    move-exception v0

    :goto_c
    move-object/from16 v19, v6

    goto/16 :goto_17

    :catch_2
    move-exception v0

    const/16 v27, 0x1

    goto :goto_c

    :cond_b
    move-wide/from16 v28, v14

    const/16 v27, 0x1

    sub-long v14, v11, v7

    const-wide/16 v30, 0x8

    mul-long v32, v28, v30

    move v13, v4

    :try_start_6
    div-long v3, v32, v14

    sub-long v19, v11, v19

    sub-long v17, v28, v17

    mul-long v30, v30, v17

    div-long v30, v30, v19

    invoke-static/range {v30 .. v31}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    move-object/from16 v10, p2

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow()Z

    move-result v0

    if-eqz v0, :cond_e

    :goto_d
    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v0}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v0}, Ljava/util/TreeMap;->firstKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v19

    sub-long v17, v17, v19

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadValidSlidingWindowTimeMs()I

    move-result v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4

    move-object/from16 v19, v6

    move-wide/from16 v32, v7

    int-to-long v6, v0

    cmp-long v0, v17, v6

    if-lez v0, :cond_d

    :try_start_7
    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v0}, Ljava/util/TreeMap;->firstKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/TreeMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v6, v19

    move-wide/from16 v7, v32

    goto :goto_d

    :catch_3
    move-exception v0

    :goto_e
    move v4, v13

    goto/16 :goto_17

    :catch_4
    move-exception v0

    move-object/from16 v19, v6

    goto :goto_e

    :cond_c
    move-object/from16 v19, v6

    move-wide/from16 v32, v7

    :cond_d
    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-static/range {v30 .. v31}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v0, v6, v7}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    :cond_e
    move-object/from16 v19, v6

    move-wide/from16 v32, v7

    :goto_f
    move/from16 v0, v16

    const-wide/16 v6, 0x0

    :goto_10
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-ge v0, v8, :cond_f

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Long;

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v17

    add-long v6, v6, v17

    add-int/lit8 v0, v0, 0x1

    goto :goto_10

    :cond_f
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    move-wide/from16 v17, v6

    int-to-long v6, v0

    div-long v6, v17, v6

    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    long-to-double v3, v3

    div-double v3, v3, v23

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow()Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v0}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide/16 v3, 0x0

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Long;

    iget-object v7, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v7, v6}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    add-long/2addr v3, v6

    goto :goto_11

    :cond_10
    iget-object v0, v1, Lsy2;->b:Ljava/util/TreeMap;

    invoke-virtual {v0}, Ljava/util/TreeMap;->size()I

    move-result v0

    int-to-long v6, v0

    div-long/2addr v3, v6

    long-to-double v3, v3

    div-double v3, v3, v23

    :cond_11
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getSpeedLimitForAdditionalThreadsMbps()I

    move-result v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    int-to-double v6, v0

    div-double v6, v3, v6

    move-wide/from16 v17, v3

    int-to-double v3, v13

    cmpl-double v0, v6, v3

    if-lez v0, :cond_14

    add-int/lit8 v4, v13, 0x1

    if-ge v4, v5, :cond_12

    goto :goto_12

    :cond_12
    move v4, v13

    :goto_12
    move/from16 v0, v16

    :goto_13
    if-ge v0, v4, :cond_15

    :try_start_8
    aget-object v3, v19, v0

    invoke-virtual {v3}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v3

    sget-object v6, Ljava/lang/Thread$State;->NEW:Ljava/lang/Thread$State;

    if-ne v3, v6, :cond_13

    aget-object v3, v19, v0

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    goto :goto_14

    :catch_5
    move-exception v0

    goto/16 :goto_17

    :cond_13
    :goto_14
    add-int/lit8 v0, v0, 0x1

    goto :goto_13

    :cond_14
    move v4, v13

    :cond_15
    :try_start_9
    iget-object v0, v1, Lsy2;->z:Ljava/util/ArrayList;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    mul-long v21, v21, v14

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadTimeMs()I

    move-result v0

    int-to-long v6, v0

    div-long v6, v21, v6

    long-to-int v0, v6

    iput v0, v1, Lsy2;->l:I

    iget-wide v6, v1, Lsy2;->o:D

    const-wide/16 v20, 0x0

    cmpl-double v3, v6, v20

    if-lez v3, :cond_17

    const-wide v20, 0x3ff199999999999aL    # 1.1

    mul-double v20, v20, v6

    cmpl-double v3, v17, v20

    if-lez v3, :cond_16

    move-wide/from16 v6, v20

    goto :goto_15

    :cond_16
    const-wide v20, 0x3feccccccccccccdL    # 0.9

    mul-double v6, v6, v20

    cmpg-double v3, v17, v6

    if-gez v3, :cond_17

    goto :goto_15

    :cond_17
    move-wide/from16 v6, v17

    :goto_15
    iput-wide v6, v1, Lsy2;->o:D

    int-to-double v6, v0

    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iget-wide v6, v1, Lsy2;->o:D

    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6

    move v13, v4

    move v8, v5

    move-wide/from16 v6, v28

    long-to-double v4, v6

    div-double v4, v4, v25

    div-double v4, v4, v25

    :try_start_a
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    filled-new-array {v0, v3, v4}, [Ljava/lang/Double;

    move-result-object v0

    const/16 v3, 0xa

    invoke-virtual {v1, v3, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadTimeMs()I

    move-result v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_3

    int-to-long v3, v0

    cmp-long v0, v14, v3

    if-gez v0, :cond_19

    if-eqz v9, :cond_18

    goto :goto_16

    :cond_18
    move-wide/from16 v17, v6

    move v5, v8

    move v4, v13

    move-object/from16 v6, v19

    move-wide/from16 v7, v32

    const/4 v3, 0x4

    const/16 v10, 0x9

    move-wide/from16 v19, v11

    const-wide/16 v11, 0x0

    goto/16 :goto_7

    :cond_19
    :goto_16
    move v4, v13

    goto :goto_18

    :catch_6
    move-exception v0

    move v13, v4

    goto :goto_17

    :catch_7
    move-exception v0

    move v13, v4

    goto/16 :goto_9

    :goto_17
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_18
    move/from16 v0, v16

    const-wide/16 v5, 0x0

    :goto_19
    if-ge v0, v4, :cond_1a

    aget-object v3, v19, v0

    iget-wide v7, v3, LKw2;->d:J

    add-long/2addr v5, v7

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v7, v3, LKw2;->e:Ljava/lang/Boolean;

    add-int/lit8 v0, v0, 0x1

    goto :goto_19

    :cond_1a
    sget-object v0, Lsy2;->a0:Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;->downloadSamplesOriginal:Ljava/util/List;

    invoke-static {v2}, LSw2;->G(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v2

    iget-object v3, v1, Lsy2;->W:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iget-object v3, v1, Lsy2;->W:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;->downloadSamplesSliced:Ljava/util/List;

    move/from16 v7, v16

    const-wide/16 v11, 0x0

    :goto_1a
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v7, v0, :cond_1b

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    add-long/2addr v11, v8

    add-int/lit8 v7, v7, 0x1

    goto :goto_1a

    :cond_1b
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    int-to-long v2, v0

    div-long/2addr v11, v2

    long-to-double v2, v11

    div-double v2, v2, v23

    const/16 v0, 0x64

    iput v0, v1, Lsy2;->l:I

    long-to-double v5, v5

    div-double v5, v5, v25

    div-double v5, v5, v25

    const/4 v10, 0x4

    invoke-static {v10, v5, v6}, LSw2;->a(ID)D

    move-result-wide v5

    iput-wide v5, v1, Lsy2;->s:D

    iput-wide v2, v1, Lsy2;->o:D

    const/4 v0, 0x5

    iput v0, v1, Lsy2;->k:I

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lsy2;->b(ILjava/io/Serializable;)V

    iput v4, v1, Lsy2;->u:I

    const-wide/16 v2, 0x1f4

    invoke-static {v2, v3}, LSw2;->m(J)V

    const-string v0, "runDownloadTest:end"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return v27
.end method

.method public final h(Ljava/util/ArrayList;II)Z
    .locals 41

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p2

    move/from16 v3, p3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    const-string v5, "runUploadTest: %d"

    invoke-static {v5, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, 0x6

    iput v5, v1, Lsy2;->k:I

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v5, v6}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    if-eqz v5, :cond_0

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-nez v5, :cond_0

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->Scheme:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "://"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->UploadFolderPath:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "upload."

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Public/Server;->Script:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :goto_0
    iget-object v6, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getAdditionalThreadsCount()I

    move-result v6

    add-int/2addr v6, v0

    new-array v7, v6, [Lqx2;

    const/4 v8, 0x2

    const/4 v10, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v10, :cond_2

    if-eq v3, v8, :cond_1

    goto :goto_4

    :cond_1
    const/4 v5, 0x0

    :goto_1
    if-ge v5, v6, :cond_4

    new-instance v11, Lhz2;

    iget-object v12, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v12, v12, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-direct {v11, v5, v12}, Lhz2;-><init>(ILjava/lang/String;)V

    aput-object v11, v7, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    :goto_2
    if-ge v5, v6, :cond_4

    new-instance v11, LAz2;

    iget-object v12, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v12, v12, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-direct {v11, v5, v12}, LAz2;-><init>(ILjava/lang/String;)V

    aput-object v11, v7, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_3
    const/4 v11, 0x0

    :goto_3
    if-ge v11, v6, :cond_4

    new-instance v12, LRy2;

    const-string v13, "?getId="

    invoke-static {v5, v13}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v14

    invoke-virtual {v14}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-direct {v12, v11, v13}, LRy2;-><init>(ILjava/lang/String;)V

    aput-object v12, v7, v11

    add-int/lit8 v11, v11, 0x1

    goto :goto_3

    :cond_4
    :goto_4
    const/4 v5, 0x0

    :goto_5
    if-ge v5, v0, :cond_5

    aget-object v11, v7, v5

    invoke-interface {v11}, Lqx2;->start()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_5
    const/4 v5, 0x0

    :cond_6
    if-nez v5, :cond_8

    move v5, v10

    const/4 v11, 0x0

    :goto_6
    if-ge v11, v0, :cond_6

    if-eqz v5, :cond_7

    aget-object v5, v7, v11

    invoke-interface {v5}, Lqx2;->d()Z

    move-result v5

    if-eqz v5, :cond_7

    move v5, v10

    goto :goto_7

    :cond_7
    const/4 v5, 0x0

    :goto_7
    add-int/lit8 v11, v11, 0x1

    goto :goto_6

    :cond_8
    const-string v5, "SpeedTest::runUploadTest(): ALL THREADS ARE READY!"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v5, 0x0

    :goto_8
    if-ge v5, v0, :cond_9

    aget-object v11, v7, v5

    invoke-interface {v11}, Lqx2;->a()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_8

    :cond_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iget-object v5, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getConnectionTimeoutMs()I

    move-result v5

    int-to-long v13, v5

    add-long/2addr v11, v13

    const/4 v5, 0x0

    :cond_a
    :goto_9
    const/16 v13, 0x9

    const-wide/16 v14, 0x0

    if-nez v5, :cond_e

    const/4 v9, 0x0

    const/16 v16, 0x0

    :goto_a
    if-ge v9, v0, :cond_a

    aget-object v17, v7, v9

    invoke-interface/range {v17 .. v17}, Lqx2;->a()J

    move-result-wide v17

    cmp-long v17, v17, v14

    if-eqz v17, :cond_b

    move v5, v10

    goto :goto_9

    :cond_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    cmp-long v17, v17, v11

    if-lez v17, :cond_d

    move/from16 v0, v16

    :goto_b
    if-ge v0, v6, :cond_c

    aget-object v2, v7, v0

    invoke-interface {v2}, Lqx2;->b()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_b

    :cond_c
    iput v13, v1, Lsy2;->k:I

    const-string v0, "Connection timeout. UPLOAD stage"

    invoke-virtual {v1, v13, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    return v16

    :cond_d
    add-int/lit8 v9, v9, 0x1

    goto :goto_a

    :cond_e
    const/16 v16, 0x0

    iget-object v5, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v5}, Ljava/util/TreeMap;->clear()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    const-wide/16 v17, 0x0

    move v5, v0

    move-wide/from16 v21, v11

    move-wide/from16 v19, v14

    move-wide/from16 v23, v19

    move-wide/from16 v25, v17

    :goto_c
    const-wide/16 v27, 0x64

    mul-long v19, v19, v27

    const-wide v29, 0x408f400000000000L    # 1000.0

    const-wide/high16 v31, 0x4090000000000000L    # 1024.0

    :try_start_0
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadTimeMs()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_6

    move v9, v10

    move-wide/from16 v33, v11

    int-to-long v10, v0

    :try_start_1
    div-long v10, v19, v10

    long-to-int v0, v10

    rem-int/lit8 v10, v0, 0x13

    if-nez v10, :cond_10

    iget-boolean v10, v1, Lsy2;->d:Z

    if-eqz v10, :cond_10

    move/from16 v0, v16

    :goto_d
    if-ge v0, v6, :cond_f

    aget-object v10, v7, v0

    invoke-interface {v10}, Lqx2;->b()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_d

    :catch_0
    move-exception v0

    move-object v14, v4

    move/from16 p2, v9

    goto/16 :goto_1c

    :cond_f
    iput v13, v1, Lsy2;->k:I

    const-string v0, "No connection or \'stop threads\' action. UPLOAD stage"

    invoke-virtual {v1, v13, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    return v16

    :cond_10
    iget-object v10, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v10}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadSampleTimeMs()I

    move-result v10

    int-to-long v10, v10

    invoke-static {v10, v11}, LSw2;->m(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move/from16 p2, v9

    move-wide/from16 v19, v10

    move/from16 v12, v16

    move/from16 v11, p2

    move-wide v9, v14

    :goto_e
    if-ge v12, v5, :cond_12

    if-eqz v11, :cond_11

    :try_start_2
    aget-object v11, v7, v12

    invoke-interface {v11}, Lqx2;->c()Z

    move-result v11

    if-eqz v11, :cond_11

    move/from16 v11, p2

    goto :goto_f

    :catch_1
    move-exception v0

    move-object v14, v4

    goto/16 :goto_1c

    :cond_11
    move/from16 v11, v16

    :goto_f
    aget-object v35, v7, v12

    invoke-interface/range {v35 .. v35}, Lqx2;->a()J

    move-result-wide v35

    add-long v9, v9, v35

    add-int/lit8 v12, v12, 0x1

    goto :goto_e

    :cond_12
    sub-long v35, v19, v33

    const-wide/16 v37, 0x8

    mul-long v39, v9, v37

    div-long v13, v39, v35

    sub-long v21, v19, v21

    sub-long v23, v9, v23

    mul-long v37, v37, v23

    div-long v37, v37, v21

    invoke-static/range {v37 .. v38}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v15, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow()Z

    move-result v15

    if-eqz v15, :cond_15

    :goto_10
    iget-object v15, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v15}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v15

    if-nez v15, :cond_13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v21

    iget-object v15, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v15}, Ljava/util/TreeMap;->firstKey()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Long;

    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v23

    sub-long v21, v21, v23

    iget-object v15, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadValidSlidingWindowTimeMs()I

    move-result v15

    move-wide/from16 v39, v9

    int-to-long v8, v15

    cmp-long v8, v21, v8

    if-lez v8, :cond_14

    iget-object v8, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v8}, Ljava/util/TreeMap;->firstKey()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/TreeMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-wide/from16 v9, v39

    const/4 v8, 0x2

    goto :goto_10

    :cond_13
    move-wide/from16 v39, v9

    :cond_14
    iget-object v8, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-static/range {v37 .. v38}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    invoke-virtual {v8, v9, v10}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_11

    :cond_15
    move-wide/from16 v39, v9

    :goto_11
    move/from16 v8, v16

    const-wide/16 v9, 0x0

    :goto_12
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v15

    if-ge v8, v15, :cond_16

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Long;

    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v21

    add-long v9, v9, v21

    add-int/lit8 v8, v8, 0x1

    goto :goto_12

    :cond_16
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v8

    move-wide/from16 v21, v13

    int-to-long v12, v8

    div-long/2addr v9, v12

    move-wide/from16 v12, v21

    invoke-static {v12, v13, v9, v10}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8

    long-to-double v8, v8

    div-double v25, v8, v29

    iget-object v8, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v8}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow()Z

    move-result v8

    if-eqz v8, :cond_18

    iget-object v8, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v8}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    const-wide/16 v9, 0x0

    :goto_13
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_17

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Long;

    iget-object v13, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v13, v12}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Long;

    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    add-long/2addr v9, v12

    goto :goto_13

    :cond_17
    iget-object v8, v1, Lsy2;->c:Ljava/util/TreeMap;

    invoke-virtual {v8}, Ljava/util/TreeMap;->size()I

    move-result v8

    int-to-long v12, v8

    div-long/2addr v9, v12
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    long-to-double v8, v9

    div-double v8, v8, v29

    goto :goto_14

    :cond_18
    move-wide/from16 v8, v25

    :goto_14
    const/16 v10, 0x28

    if-lt v0, v10, :cond_1b

    :try_start_3
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getSpeedLimitForAdditionalThreadsMbps()I

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    int-to-double v12, v0

    div-double v12, v8, v12

    move v0, v11

    int-to-double v10, v5

    cmpl-double v10, v12, v10

    if-lez v10, :cond_1c

    add-int/lit8 v10, v5, 0x1

    if-ge v10, v6, :cond_1c

    move/from16 v5, v16

    :goto_15
    if-ge v5, v10, :cond_1a

    :try_start_4
    aget-object v11, v7, v5

    invoke-interface {v11}, Lqx2;->getState()Ljava/lang/Thread$State;

    move-result-object v11

    sget-object v12, Ljava/lang/Thread$State;->NEW:Ljava/lang/Thread$State;

    if-ne v11, v12, :cond_19

    aget-object v11, v7, v5

    invoke-interface {v11}, Lqx2;->start()V

    aget-object v11, v7, v5

    invoke-interface {v11}, Lqx2;->a()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_16

    :catch_2
    move-exception v0

    move-object v14, v4

    move-wide/from16 v25, v8

    move v5, v10

    goto/16 :goto_1c

    :cond_19
    :goto_16
    add-int/lit8 v5, v5, 0x1

    goto :goto_15

    :cond_1a
    move v5, v10

    goto :goto_18

    :catch_3
    move-exception v0

    move-object v14, v4

    :goto_17
    move-wide/from16 v25, v8

    goto/16 :goto_1c

    :cond_1b
    move v0, v11

    :cond_1c
    :goto_18
    double-to-int v10, v8

    mul-int/lit16 v10, v10, 0x4000

    :try_start_5
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v10}, LRy2;->b(Ljava/lang/Integer;)V

    iget-object v10, v1, Lsy2;->A:Ljava/util/ArrayList;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    mul-long v27, v27, v35

    iget-object v10, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v10}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadTimeMs()I

    move-result v10

    int-to-long v10, v10

    div-long v10, v27, v10

    long-to-int v10, v10

    iput v10, v1, Lsy2;->l:I

    iget-wide v11, v1, Lsy2;->p:D

    cmpl-double v13, v11, v17

    if-lez v13, :cond_1e

    const-wide v13, 0x3ff199999999999aL    # 1.1

    mul-double/2addr v13, v11

    cmpl-double v21, v8, v13

    if-lez v21, :cond_1d

    goto :goto_19

    :cond_1d
    const-wide v13, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v13, v11

    cmpg-double v11, v8, v13

    if-gez v11, :cond_1e

    goto :goto_19

    :cond_1e
    move-wide v13, v8

    :goto_19
    iput-wide v13, v1, Lsy2;->p:D
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    const/16 v11, 0x63

    if-le v10, v11, :cond_1f

    :try_start_6
    iput v11, v1, Lsy2;->l:I
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    :cond_1f
    :try_start_7
    iget v10, v1, Lsy2;->l:I

    int-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    iget-wide v11, v1, Lsy2;->p:D

    invoke-static {v11, v12}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v11
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5

    move-object v14, v4

    move/from16 v21, v5

    move-wide/from16 v12, v39

    long-to-double v4, v12

    div-double v4, v4, v31

    div-double v4, v4, v31

    :try_start_8
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    filled-new-array {v10, v11, v15}, [Ljava/lang/Double;

    move-result-object v10

    const/16 v11, 0xb

    invoke-virtual {v1, v11, v10}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v10, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v10}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadTimeMs()I

    move-result v10

    move-wide/from16 v39, v12

    int-to-long v11, v10

    cmp-long v10, v35, v11

    if-ltz v10, :cond_21

    move/from16 v0, v16

    :goto_1a
    if-ge v0, v6, :cond_20

    aget-object v10, v7, v0

    invoke-interface {v10}, Lqx2;->b()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1a

    :catch_4
    move-exception v0

    move-wide/from16 v25, v8

    move/from16 v5, v21

    goto :goto_1c

    :cond_20
    move/from16 v11, p2

    goto :goto_1b

    :cond_21
    move v11, v0

    :goto_1b
    if-eqz v11, :cond_22

    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iget-wide v10, v1, Lsy2;->p:D

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    filled-new-array {v0, v10, v4}, [Ljava/lang/Double;

    move-result-object v0

    const/16 v13, 0xb

    invoke-virtual {v1, v13, v0}, Lsy2;->b(ILjava/io/Serializable;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    move/from16 v5, v21

    goto :goto_1d

    :cond_22
    move/from16 v10, p2

    move-wide/from16 v25, v8

    move-object v4, v14

    move/from16 v5, v21

    move-wide/from16 v11, v33

    move-wide/from16 v23, v39

    const/4 v8, 0x2

    const/16 v13, 0x9

    const-wide/16 v14, 0x0

    move-wide/from16 v21, v19

    move-wide/from16 v19, v35

    goto/16 :goto_c

    :catch_5
    move-exception v0

    move-object v14, v4

    move/from16 v21, v5

    goto/16 :goto_17

    :catch_6
    move-exception v0

    move-object v14, v4

    move/from16 p2, v10

    :goto_1c
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    move-wide/from16 v8, v25

    :goto_1d
    move/from16 v0, v16

    const-wide/16 v10, 0x0

    :goto_1e
    if-ge v0, v6, :cond_23

    aget-object v4, v7, v0

    invoke-interface {v4}, Lqx2;->a()J

    move-result-wide v12

    add-long/2addr v10, v12

    aget-object v4, v7, v0

    invoke-interface {v4}, Lqx2;->b()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1e

    :cond_23
    sget-object v0, Lsy2;->a0:Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;->uploadSamplesOriginal:Ljava/util/List;

    const/4 v2, 0x2

    if-ne v3, v2, :cond_25

    invoke-static {v14}, LSw2;->G(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v0

    move/from16 v9, v16

    const-wide/16 v14, 0x0

    :goto_1f
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v9, v2, :cond_24

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    add-long/2addr v14, v2

    add-int/lit8 v9, v9, 0x1

    goto :goto_1f

    :cond_24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    int-to-long v2, v2

    div-long/2addr v14, v2

    long-to-double v2, v14

    div-double v8, v2, v29

    sget-object v2, Lsy2;->a0:Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;

    iput-object v0, v2, Lcom/speedchecker/android/sdk/Models/SpeedTestSamples;->uploadSamplesSliced:Ljava/util/List;

    :cond_25
    const/16 v0, 0x64

    iput v0, v1, Lsy2;->l:I

    long-to-double v2, v10

    div-double v2, v2, v31

    div-double v2, v2, v31

    const/4 v0, 0x4

    invoke-static {v0, v2, v3}, LSw2;->a(ID)D

    move-result-wide v2

    iput-wide v2, v1, Lsy2;->t:D

    iput-wide v8, v1, Lsy2;->p:D

    const/4 v0, 0x7

    iput v0, v1, Lsy2;->k:I

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lsy2;->b(ILjava/io/Serializable;)V

    iput v5, v1, Lsy2;->v:I

    const-wide/16 v2, 0x1f4

    invoke-static {v2, v3}, LSw2;->m(J)V

    const-string v0, "runUploadTest:end"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return p2
.end method

.method public final i()V
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lsy2;->U:Landroid/telephony/TelephonyManager;

    iget-object v2, p0, Lsy2;->F:LSj1;

    invoke-virtual {v1, v2, v0}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    const/4 v1, 0x0

    iput-object v1, p0, Lsy2;->F:LSj1;

    iget-object v1, p0, Lsy2;->K:[Landroid/os/Looper;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroid/os/Looper;->quit()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_1
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    :goto_0
    :try_start_2
    iget-object v1, p0, Lsy2;->J:Ljava/lang/Thread;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    :try_start_3
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    :goto_1
    iput-boolean v0, p0, Lsy2;->P:Z

    iget-object v1, p0, Lsy2;->M:Ljava/lang/Thread;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    iput-boolean v0, p0, Lsy2;->O:Z

    iget-object v0, p0, Lsy2;->L:Ljava/lang/Thread;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_2
    iget-object v0, p0, Lsy2;->N:Ljava/lang/Thread;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :cond_3
    return-void
.end method

.method public final run()V
    .locals 35

    move-object/from16 v1, p0

    const-string v2, " | Time: "

    const-string v3, " | TS_App: "

    const-string v4, " | Test MB: "

    new-instance v0, Lcl2;

    const/16 v5, 0x9

    invoke-direct {v0, v1, v5}, Lcl2;-><init>(Ljava/lang/Object;I)V

    sget-object v5, Lsy2;->Z:LjA2;

    if-eqz v5, :cond_0

    iget-boolean v6, v5, LjA2;->g:Z

    if-nez v6, :cond_0

    const-string v5, "BaseProbe:UPnPInternetStats::initUPnP: !isInitFinished()"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v5, Lsy2;->Z:LjA2;

    iput-object v0, v5, LjA2;->e:LgA2;

    goto :goto_0

    :cond_0
    if-eqz v5, :cond_1

    invoke-virtual {v5}, LjA2;->a()Z

    move-result v5

    if-nez v5, :cond_2

    :cond_1
    new-instance v5, LjA2;

    iget-object v6, v1, Lsy2;->h:Landroid/content/Context;

    invoke-direct {v5, v6, v0}, LjA2;-><init>(Landroid/content/Context;LgA2;)V

    sput-object v5, Lsy2;->Z:LjA2;

    invoke-virtual {v5}, Ljava/lang/Thread;->start()V

    :cond_2
    :goto_0
    sget v0, Ldr2;->a:I

    const/16 v5, 0x39

    const/4 v6, 0x1

    if-ne v0, v5, :cond_3

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0, v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->setPingProtocol(I)V

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lsy2;->w:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lsy2;->x:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lsy2;->y:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lsy2;->z:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lsy2;->A:Ljava/util/ArrayList;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, v1, Lsy2;->B:Landroid/util/SparseIntArray;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, v1, Lsy2;->C:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, v1, Lsy2;->D:Ljava/util/HashMap;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;-><init>()V

    iput-object v0, v1, Lsy2;->E:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    const/16 v0, 0xd

    iput v0, v1, Lsy2;->k:I

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0, v5}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LNx2;->c(Landroid/content/Context;)Lretrofit2/Response;

    move-result-object v0

    const-string v7, "Server is NULL"

    const/16 v8, 0xc

    if-nez v0, :cond_4

    invoke-virtual {v1, v8, v7}, Lsy2;->b(ILjava/io/Serializable;)V

    return-void

    :cond_4
    invoke-virtual {v0}, Lretrofit2/Response;->isSuccessful()Z

    move-result v9

    if-nez v9, :cond_6

    :try_start_0
    invoke-virtual {v0}, Lretrofit2/Response;->errorBody()Lokhttp3/ResponseBody;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object v0

    const-string v2, "ISP mismatch"

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "Wrong ISP network to perform test"

    const/16 v2, 0x10

    invoke-virtual {v1, v2, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    return-void

    :cond_5
    invoke-virtual {v1, v8, v7}, Lsy2;->b(ILjava/io/Serializable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void

    :cond_6
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_28

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_7

    goto/16 :goto_1b

    :cond_7
    iget-object v9, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    const/4 v10, 0x0

    if-nez v9, :cond_9

    iget-object v9, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v9, v0}, LNx2;->b(Landroid/content/Context;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v0

    if-nez v0, :cond_8

    invoke-virtual {v1, v8, v7}, Lsy2;->b(ILjava/io/Serializable;)V

    return-void

    :cond_8
    iput-object v0, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    goto :goto_1

    :cond_9
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v7, v7, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    iput-object v7, v9, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    iget-object v7, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    iput-object v0, v7, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    :goto_1
    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    iget-object v7, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v7, v7, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const/16 v8, 0xfa

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v9, 0x840

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v0, v7, v8, v9}, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->startTest(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    invoke-virtual {v0}, Lxw2;->g()Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "Outdoor detection: enabled"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LBz2;->a(Landroid/content/Context;)LBz2;

    move-result-object v0

    invoke-virtual {v0}, LBz2;->e()V

    :cond_a
    iget-boolean v0, v1, Lsy2;->d:Z

    const/16 v7, 0x9

    const/4 v8, 0x0

    if-eqz v0, :cond_b

    iput v7, v1, Lsy2;->k:I

    const-string v0, "\'stop threads\' action. before PING stage"

    invoke-virtual {v1, v7, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    iput-object v8, v1, Lsy2;->g:Ljava/lang/Thread;

    return-void

    :cond_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iput-wide v11, v1, Lsy2;->q:J

    const-string v0, "SpeedTest::runPingTest():Jitter: "

    const-string v9, "SpeedTest::runPingTest():Ping: "

    const-string v11, "SpeedTest::runPingTest():Ping array: "

    const/4 v12, -0x1

    const/4 v13, 0x3

    const/4 v14, 0x2

    :try_start_1
    const-string v15, "runPingTest:begin"

    invoke-static {v15}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput v14, v1, Lsy2;->k:I

    invoke-virtual {v1, v14, v5}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v5, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getPingProtocol()I

    move-result v5

    if-ne v5, v6, :cond_c

    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const/16 v15, 0xa

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const-wide/16 v6, 0xc8

    invoke-static {v5, v15, v6, v7}, LRs2;->c(Ljava/lang/String;Ljava/lang/Integer;J)Lcom/speedchecker/android/sdk/Public/PingResult;

    move-result-object v5

    goto :goto_2

    :catch_1
    move-exception v0

    goto/16 :goto_4

    :cond_c
    iget-object v5, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const/16 v21, 0x5

    const-wide v22, 0x3fc999999999999aL    # 0.2

    const/16 v19, 0xa

    const/16 v20, 0x2

    move-object/from16 v18, v5

    invoke-static/range {v18 .. v23}, LRs2;->b(Ljava/lang/String;IIID)Lcom/speedchecker/android/sdk/Public/PingResult;

    move-result-object v5

    :goto_2
    new-instance v6, Ljava/util/ArrayList;

    iget-object v7, v5, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v6, v1, Lsy2;->I:Ljava/util/ArrayList;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v7, v1, Lsy2;->I:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v6, v1, Lsy2;->I:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_d

    iput v12, v1, Lsy2;->m:I

    goto :goto_3

    :cond_d
    iget v5, v5, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    float-to-int v5, v5

    iput v5, v1, Lsy2;->m:I

    :goto_3
    iget-object v5, v1, Lsy2;->I:Ljava/util/ArrayList;

    invoke-static {v5}, LSw2;->c(Ljava/util/List;)I

    move-result v5

    int-to-double v5, v5

    iput-wide v5, v1, Lsy2;->n:D

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v6, v1, Lsy2;->m:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v1, Lsy2;->n:D

    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput v13, v1, Lsy2;->k:I

    iget v0, v1, Lsy2;->m:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-wide v5, v1, Lsy2;->n:D

    double-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v5}, [Ljava/lang/Integer;

    move-result-object v0

    iget v5, v1, Lsy2;->k:I

    invoke-virtual {v1, v5, v0}, Lsy2;->b(ILjava/io/Serializable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_5

    :goto_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_5
    iget-boolean v0, v1, Lsy2;->d:Z

    if-eqz v0, :cond_e

    const/16 v5, 0x9

    iput v5, v1, Lsy2;->k:I

    const-string v0, "\'stop threads\' action. after PING stage"

    invoke-virtual {v1, v5, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    iput-object v8, v1, Lsy2;->g:Ljava/lang/Thread;

    return-void

    :cond_e
    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    const/4 v5, 0x1

    invoke-static {v0, v5}, LSw2;->q(Landroid/content/Context;Z)V

    move v0, v10

    :goto_6
    const/16 v5, 0x19

    if-ge v0, v5, :cond_f

    sget-object v5, Lsy2;->Z:LjA2;

    iget-boolean v5, v5, LjA2;->g:Z

    if-nez v5, :cond_f

    const-wide/16 v5, 0x64

    invoke-static {v5, v6}, LSw2;->m(J)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_f
    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_10

    goto :goto_7

    :cond_10
    new-instance v0, Ljava/lang/Thread;

    new-instance v5, Lky2;

    const/4 v6, 0x3

    invoke-direct {v5, v1, v6}, Lky2;-><init>(Lsy2;I)V

    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, v1, Lsy2;->M:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :goto_7
    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_11

    goto :goto_8

    :cond_11
    new-instance v0, Ljava/lang/Thread;

    new-instance v5, Lky2;

    const/4 v6, 0x0

    invoke-direct {v5, v1, v6}, Lky2;-><init>(Lsy2;I)V

    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, v1, Lsy2;->L:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :goto_8
    new-instance v0, Ljava/lang/Thread;

    new-instance v5, Lky2;

    const/4 v6, 0x2

    invoke-direct {v5, v1, v6}, Lky2;-><init>(Lsy2;I)V

    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, v1, Lsy2;->N:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    new-instance v0, Ljava/lang/Thread;

    new-instance v5, Lky2;

    const/4 v6, 0x1

    invoke-direct {v5, v1, v6}, Lky2;-><init>(Lsy2;I)V

    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, v1, Lsy2;->J:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    const-wide/16 v5, 0x1f4

    invoke-static {v5, v6}, LSw2;->m(J)V

    const-wide/high16 v18, 0x4090000000000000L    # 1024.0

    :try_start_2
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    move-wide/from16 v20, v5

    :try_start_3
    invoke-static {v0}, Landroid/net/TrafficStats;->getUidRxBytes(I)J

    move-result-wide v5
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    long-to-double v5, v5

    div-double v5, v5, v18

    div-double v5, v5, v18

    goto :goto_a

    :catch_2
    move-exception v0

    goto :goto_9

    :catch_3
    move-exception v0

    move-wide/from16 v20, v5

    :goto_9
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-wide/16 v5, 0x0

    :goto_a
    invoke-virtual {v1, v10}, Lsy2;->a(I)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v22

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    iget-object v9, v1, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v0, v9}, LSw2;->u(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Z

    move-result v0

    if-eqz v0, :cond_12

    const/4 v0, 0x1

    goto :goto_b

    :cond_12
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadThreadsCount()I

    move-result v0

    :goto_b
    invoke-virtual {v1, v0, v7}, Lsy2;->f(ILjava/util/ArrayList;)Z

    move-result v0

    if-nez v0, :cond_13

    iput-object v8, v1, Lsy2;->g:Ljava/lang/Thread;

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0, v10}, LSw2;->q(Landroid/content/Context;Z)V

    invoke-virtual {v1}, Lsy2;->i()V

    return-void

    :cond_13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v24

    sub-long v12, v24, v22

    :try_start_4
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    move-wide/from16 v23, v12

    :try_start_5
    invoke-static {v0}, Landroid/net/TrafficStats;->getUidRxBytes(I)J

    move-result-wide v11
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    long-to-double v11, v11

    div-double v11, v11, v18

    div-double v11, v11, v18

    goto :goto_d

    :catch_4
    move-exception v0

    goto :goto_c

    :catch_5
    move-exception v0

    move-wide/from16 v23, v12

    :goto_c
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-wide/16 v11, 0x0

    :goto_d
    sub-double v5, v11, v5

    const/4 v11, 0x1

    invoke-virtual {v1, v11}, Lsy2;->a(I)V

    invoke-static/range {v20 .. v21}, LSw2;->m(J)V

    :try_start_6
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0

    invoke-static {v0}, Landroid/net/TrafficStats;->getUidTxBytes(I)J

    move-result-wide v11
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    long-to-double v11, v11

    div-double v11, v11, v18

    div-double v11, v11, v18

    goto :goto_e

    :catch_6
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-wide/16 v11, 0x0

    :goto_e
    invoke-virtual {v1, v14}, Lsy2;->a(I)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v25

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    iget-object v9, v1, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v0, v9}, LSw2;->u(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 v0, 0x1

    goto :goto_f

    :cond_14
    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadThreadsCount()I

    move-result v0

    :goto_f
    iget-object v9, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getSpeedTestType()I

    move-result v9

    invoke-virtual {v1, v13, v0, v9}, Lsy2;->h(Ljava/util/ArrayList;II)Z

    move-result v0

    if-nez v0, :cond_15

    iput-object v8, v1, Lsy2;->g:Ljava/lang/Thread;

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0, v10}, LSw2;->q(Landroid/content/Context;Z)V

    invoke-virtual {v1}, Lsy2;->i()V

    return-void

    :cond_15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v27

    sub-long v8, v27, v25

    :try_start_7
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0

    invoke-static {v0}, Landroid/net/TrafficStats;->getUidTxBytes(I)J

    move-result-wide v14
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    long-to-double v14, v14

    div-double v14, v14, v18

    div-double v14, v14, v18

    goto :goto_10

    :catch_7
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-wide/16 v14, 0x0

    :goto_10
    sub-double/2addr v14, v11

    const/4 v11, 0x3

    invoke-virtual {v1, v11}, Lsy2;->a(I)V

    iput-boolean v10, v1, Lsy2;->P:Z

    iget-object v0, v1, Lsy2;->M:Ljava/lang/Thread;

    if-eqz v0, :cond_16

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_16
    iput-boolean v10, v1, Lsy2;->O:Z

    iget-object v0, v1, Lsy2;->L:Ljava/lang/Thread;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_17
    iget-object v0, v1, Lsy2;->N:Ljava/lang/Thread;

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_18
    invoke-static/range {v20 .. v21}, LSw2;->m(J)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v12, v1, Lsy2;->y:Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_11
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_19

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Integer;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    move-result v11

    move/from16 v16, v10

    const/16 v10, 0xb

    invoke-static {v11, v10}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v10

    int-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v10, v16

    goto :goto_11

    :cond_19
    move/from16 v16, v10

    iget-object v10, v1, Lsy2;->w:Ljava/util/ArrayList;

    invoke-static {v10}, LSw2;->J(Ljava/util/ArrayList;)D

    move-result-wide v10

    move-object/from16 v20, v13

    invoke-static {v0}, LSw2;->J(Ljava/util/ArrayList;)D

    move-result-wide v12

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v21, v7

    const-string v7, "=== linkSpeedPercentDeviation: "

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-wide/from16 v29, v8

    const/4 v7, 0x2

    invoke-static {v7, v10, v11}, LSw2;->a(ID)D

    move-result-wide v8

    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v8, "% | RSSISignalPercentDeviation: "

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v7, v12, v13}, LSw2;->a(ID)D

    move-result-wide v8

    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v7, "%"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-wide v7, v1, Lsy2;->e:D

    cmpl-double v0, v10, v7

    const/16 v9, 0xf

    if-gtz v0, :cond_1a

    cmpl-double v0, v12, v7

    if-lez v0, :cond_1b

    :cond_1a
    const/4 v11, 0x1

    iput-boolean v11, v1, Lsy2;->S:Z

    const-string v0, "Your wi-fi is unstable at the moment"

    invoke-virtual {v1, v9, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    :cond_1b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iput-wide v7, v1, Lsy2;->r:J

    :try_start_8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "DL -> Router MB: "

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v1, Lsy2;->Q:[J

    const/16 v17, 0x1

    aget-wide v10, v7, v17

    aget-wide v12, v7, v16

    sub-long/2addr v10, v12

    long-to-double v7, v10

    div-double v7, v7, v18

    div-double v7, v7, v18

    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v7, v1, Lsy2;->s:D

    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v7, v23

    long-to-double v7, v7

    const-wide v12, 0x408f400000000000L    # 1000.0

    div-double/2addr v7, v12

    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "UL -> Router MB: "

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v1, Lsy2;->Q:[J

    const/4 v11, 0x3

    aget-wide v22, v10, v11

    const/16 v25, 0x2

    aget-wide v31, v10, v25

    move-wide/from16 v33, v12

    sub-long v11, v22, v31

    long-to-double v11, v11

    div-double v11, v11, v18

    div-double v11, v11, v18

    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v11, v1, Lsy2;->t:D

    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v2, v29

    long-to-double v2, v2

    div-double v2, v2, v33

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v1, Lsy2;->Q:[J

    const/16 v17, 0x1

    aget-wide v11, v0, v17

    aget-wide v18, v0, v16

    sub-long v11, v11, v18

    long-to-float v0, v11

    const/high16 v4, 0x44800000    # 1024.0f

    div-float/2addr v0, v4

    div-float/2addr v0, v4

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_c

    :try_start_9
    iget-object v12, v1, Lsy2;->Q:[J

    const/16 v22, 0x3

    aget-wide v18, v12, v22

    const/16 v25, 0x2

    aget-wide v22, v12, v25

    sub-long v12, v18, v22

    long-to-float v10, v12

    div-float/2addr v10, v4

    div-float/2addr v10, v4

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_b

    :try_start_a
    iget-wide v12, v1, Lsy2;->s:D

    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->max(DD)D

    move-result-wide v5

    iget-wide v12, v1, Lsy2;->t:D

    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->max(DD)D

    move-result-wide v12

    float-to-double v14, v0

    sub-double/2addr v14, v5

    const-wide/high16 v5, 0x4020000000000000L    # 8.0

    mul-double/2addr v14, v5

    div-double/2addr v14, v7

    double-to-float v7, v14

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    float-to-double v14, v10

    sub-double/2addr v14, v12

    mul-double/2addr v14, v5

    div-double/2addr v14, v2

    double-to-float v2, v14

    :try_start_b
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_9

    const/4 v5, 0x2

    :try_start_c
    invoke-static {v7, v5}, LSw2;->b(FI)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static {v2, v5}, LSw2;->b(FI)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const/4 v2, 0x4

    invoke-static {v0, v2}, LSw2;->b(FI)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-static {v10, v2}, LSw2;->b(FI)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_8

    move-object v4, v0

    goto :goto_14

    :catch_8
    move-exception v0

    goto :goto_13

    :catch_9
    move-exception v0

    const/4 v3, 0x0

    goto :goto_13

    :catch_a
    move-exception v0

    const/4 v3, 0x0

    :goto_12
    const/4 v8, 0x0

    goto :goto_13

    :catch_b
    move-exception v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    goto :goto_12

    :catch_c
    move-exception v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v8, 0x0

    const/4 v11, 0x0

    :goto_13
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_14
    const/4 v0, 0x0

    if-eqz v8, :cond_1c

    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    move-result v2

    cmpg-float v2, v2, v0

    if-gez v2, :cond_1c

    const-string v2, "# downloadCrossTrafficMbps -> downloadCrossTrafficMbps < 0"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v8, 0x0

    :cond_1c
    if-eqz v3, :cond_1d

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v2

    cmpg-float v0, v2, v0

    if-gez v0, :cond_1d

    const-string v0, "# uploadCrossTrafficMbps -> uploadCrossTrafficMbps < 0"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_1d
    const-wide v5, 0x3fb999999999999aL    # 0.1

    if-eqz v8, :cond_1e

    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    move-result v0

    float-to-double v12, v0

    iget-wide v14, v1, Lsy2;->o:D

    mul-double/2addr v14, v5

    cmpl-double v0, v12, v14

    if-lez v0, :cond_1e

    const/4 v2, 0x1

    iput-boolean v2, v1, Lsy2;->T:Z

    const-string v0, "Heavy use on your local network (download)"

    invoke-virtual {v1, v9, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    :cond_1e
    if-eqz v3, :cond_1f

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v0

    float-to-double v12, v0

    iget-wide v14, v1, Lsy2;->p:D

    mul-double/2addr v14, v5

    cmpl-double v0, v12, v14

    if-lez v0, :cond_1f

    const/4 v2, 0x1

    iput-boolean v2, v1, Lsy2;->T:Z

    const-string v0, "Heavy use on your local network (upload)"

    invoke-virtual {v1, v9, v0}, Lsy2;->b(ILjava/io/Serializable;)V

    :cond_1f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "downloadCrossTrafficMbps -> "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "uploadCrossTrafficMbps -> "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "UPnP stats errors -> "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v1, Lsy2;->R:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "|"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    move/from16 v6, v16

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    :try_start_d
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget-object v9, v1, Lsy2;->V:Ljava/lang/Integer;

    if-eqz v9, :cond_20

    iget v10, v6, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    if-ne v10, v9, :cond_20

    move-object v7, v6

    :cond_20
    iget-object v9, v1, Lsy2;->h:Landroid/content/Context;

    invoke-virtual {v6, v9}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewState(Landroid/content/Context;)V

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    goto :goto_15

    :catch_d
    :cond_21
    iget-object v0, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    new-instance v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

    invoke-direct {v6}, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;-><init>()V

    :try_start_e
    invoke-virtual {v7}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSignalLevel()Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->signalLevel:Ljava/lang/Integer;

    invoke-virtual {v7}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSignalQuality()Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->signalQuality:Ljava/lang/Integer;

    invoke-virtual {v7}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getLac()Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->lac:Ljava/lang/Integer;

    iget v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->SNR:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->snr:Ljava/lang/Integer;

    iget-object v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getPCI()Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->pci:Ljava/lang/Integer;

    iget-object v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->channelNumber:Ljava/lang/Integer;

    iget-object v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellId()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->cellId:Ljava/lang/Long;

    iget-object v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCC()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->mcc:Ljava/lang/Integer;

    iget-object v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNC()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iput-object v9, v6, Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;->mnc:Ljava/lang/Integer;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_e

    :catch_e
    iget-object v9, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v9}, LSw2;->I(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_22

    move-object v7, v0

    const/4 v12, -0x1

    goto :goto_16

    :cond_22
    iget v12, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iget-object v7, v1, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v7}, LSw2;->d(Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_23

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    const/4 v9, 0x2

    if-le v7, v9, :cond_23

    const-string v0, "5G"

    const/16 v12, 0x14

    :cond_23
    move-object v7, v0

    :goto_16
    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v0

    invoke-virtual {v0}, LSx2;->b()Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_24

    :try_start_f
    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v9
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_11

    :try_start_10
    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v13
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_10

    :try_start_11
    iget-object v15, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v15, v0}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v0
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_f

    move-wide/from16 v27, v13

    goto :goto_19

    :catch_f
    move-exception v0

    move-wide/from16 v27, v13

    goto :goto_18

    :catch_10
    move-exception v0

    :goto_17
    const-wide/16 v27, 0x0

    goto :goto_18

    :catch_11
    move-exception v0

    const-wide/16 v9, 0x0

    goto :goto_17

    :goto_18
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_19
    move-wide/from16 v13, v27

    goto :goto_1a

    :cond_24
    const/4 v0, 0x0

    const-wide/16 v9, 0x0

    const-wide/16 v27, 0x0

    goto :goto_19

    :goto_1a
    new-instance v15, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move/from16 v17, v12

    iget-object v12, v1, Lsy2;->h:Landroid/content/Context;

    invoke-direct {v15, v12}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;-><init>(Landroid/content/Context;)V

    new-instance v12, Ljava/util/Date;

    invoke-direct {v12}, Ljava/util/Date;-><init>()V

    invoke-virtual {v15, v12}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->date(Ljava/util/Date;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v12

    iget-object v15, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-virtual {v12, v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->targetServer(Lcom/speedchecker/android/sdk/Public/Server;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v12

    invoke-static {}, LBz2;->d()Ljava/lang/Integer;

    move-result-object v15

    invoke-virtual {v12, v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->indoorOutdoorStatus(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v12

    iget-object v15, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v15, v15, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    invoke-virtual {v12, v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->setUserIP(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v12

    iget-object v15, v1, Lsy2;->f:Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v15, v15, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    invoke-virtual {v12, v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->setUserISP(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v12

    invoke-virtual {v12, v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cellCoverageInfo(Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v6

    iget v12, v1, Lsy2;->m:I

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v6, v12}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->ping(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v6

    move-object v12, v4

    move-object v15, v5

    iget-wide v4, v1, Lsy2;->o:D

    double-to-float v4, v4

    invoke-virtual {v6, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSpeed(F)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-wide v5, v1, Lsy2;->p:D

    double-to-float v5, v5

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSpeed(F)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-wide v5, v1, Lsy2;->r:J

    move-wide/from16 v18, v5

    iget-wide v5, v1, Lsy2;->q:J

    sub-long v5, v18, v5

    invoke-virtual {v4, v5, v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->length(J)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    invoke-virtual {v4, v9, v10}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->latitude(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    invoke-virtual {v4, v13, v14}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->longitude(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-wide v5, v1, Lsy2;->s:D

    invoke-virtual {v4, v5, v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadTransferredMb(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-wide v5, v1, Lsy2;->t:D

    invoke-virtual {v4, v5, v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadTransferredMb(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    move-object/from16 v5, v21

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    move-object/from16 v5, v20

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-object v5, v1, Lsy2;->x:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->pingToRouterSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-object v5, v1, Lsy2;->w:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->linkSpeedSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    iget-object v5, v1, Lsy2;->y:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->RSSISamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    invoke-virtual {v4, v8}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficSpeed(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v4

    invoke-virtual {v4, v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficSpeed(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    invoke-virtual {v3, v11}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficTransferredMb(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    invoke-virtual {v3, v12}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficTransferredMb(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v1, Lsy2;->R:Ljava/lang/String;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->crossTrafficStatsErrors(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget v4, v1, Lsy2;->u:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadThreadsUsed(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget v4, v1, Lsy2;->v:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadThreadsUsed(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->testOptions(Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-wide v4, v1, Lsy2;->n:D

    double-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->jitter(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v1, Lsy2;->I:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->preTestPingSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v1, Lsy2;->z:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadUsedThreadSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v1, Lsy2;->A:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadUsedThreadSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->deviceInfo(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v2

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionType(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v2

    invoke-virtual {v2, v7}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionTypeHuman(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cityName(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v0

    invoke-virtual {v0, v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cellInfoList(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v0

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->getPacketLoss()Lcom/speedchecker/android/sdk/Models/PacketLossResult;

    move-result-object v2

    if-eqz v2, :cond_25

    iget-object v3, v2, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLoss:Ljava/lang/Double;

    invoke-virtual {v0, v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLoss(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v4, v2, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossUL:Ljava/lang/Double;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossUL(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    move-result-object v3

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossDL:Ljava/lang/Double;

    invoke-virtual {v3, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossDL(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;

    :cond_25
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->build()Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    move-result-object v0

    sput-object v0, Lsy2;->Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->stopTest()V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    invoke-virtual {v0}, Lxw2;->g()Z

    move-result v0

    if-eqz v0, :cond_26

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    invoke-static {v0}, LBz2;->a(Landroid/content/Context;)LBz2;

    move-result-object v0

    invoke-virtual {v0}, LBz2;->f()V

    :cond_26
    const/16 v0, 0x8

    iput v0, v1, Lsy2;->k:I

    sget-object v2, Lsy2;->Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v1, v0, v2}, Lsy2;->b(ILjava/io/Serializable;)V

    iget-object v0, v1, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isSendResultsToSpeedChecker()Z

    move-result v0

    if-eqz v0, :cond_27

    new-instance v0, Ljava/lang/Thread;

    new-instance v2, LZn2;

    const/16 v3, 0xf

    invoke-direct {v2, v1, v3}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_27
    const/4 v2, 0x0

    iput-object v2, v1, Lsy2;->g:Ljava/lang/Thread;

    invoke-virtual {v1}, Lsy2;->i()V

    iget-object v0, v1, Lsy2;->h:Landroid/content/Context;

    const/4 v6, 0x0

    invoke-static {v0, v6}, LSw2;->q(Landroid/content/Context;Z)V

    return-void

    :cond_28
    :goto_1b
    const/16 v0, 0x11

    const-string v2, "No servers"

    invoke-virtual {v1, v0, v2}, Lsy2;->b(ILjava/io/Serializable;)V

    return-void
.end method
