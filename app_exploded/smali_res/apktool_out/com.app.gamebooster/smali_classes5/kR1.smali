.class public final LkR1;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ALL_ERRORS_COUNT_FIELD_NUMBER:I = 0xb

.field public static final BANNER_IMPRESSIONS_FIELD_NUMBER:I = 0x5

.field public static final BANNER_LOAD_REQUESTS_FIELD_NUMBER:I = 0x3

.field public static final BANNER_REQUESTS_ADM_FIELD_NUMBER:I = 0x4

.field public static final CACHE_TIMEOUT_ERRORS_COUNT_FIELD_NUMBER:I = 0xc

.field private static final DEFAULT_INSTANCE:LkR1;

.field public static final FOCUS_CHANGE_COUNT_FIELD_NUMBER:I = 0x8

.field public static final GLOBAL_ADS_FOCUS_CHANGE_COUNT_FIELD_NUMBER:I = 0x7

.field public static final GLOBAL_ADS_FOCUS_TIME_FIELD_NUMBER:I = 0x6

.field public static final INITIALIZATION_LATENCY_FIELD_NUMBER:I = 0x9

.field public static final LAST_LOAD_LATENCY_FIELD_NUMBER:I = 0xa

.field public static final LOAD_REQUESTS_ADM_FIELD_NUMBER:I = 0x2

.field public static final LOAD_REQUESTS_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SUCCESS_COUNT_FIELD_NUMBER:I = 0xd


# instance fields
.field private allErrorsCount_:I

.field private bannerImpressions_:I

.field private bannerLoadRequests_:I

.field private bannerRequestsAdm_:I

.field private cacheTimeoutErrorsCount_:I

.field private focusChangeCount_:I

.field private globalAdsFocusChangeCount_:I

.field private globalAdsFocusTime_:I

.field private initializationLatency_:I

.field private lastLoadLatency_:I

.field private loadRequestsAdm_:I

.field private loadRequests_:I

.field private successCount_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LkR1;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LkR1;->DEFAULT_INSTANCE:LkR1;

    const-class v1, LkR1;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static D()LjR1;
    .locals 1

    sget-object v0, LkR1;->DEFAULT_INSTANCE:LkR1;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LjR1;

    return-object v0
.end method

.method public static e(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->loadRequests_:I

    return-void
.end method

.method public static f(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->globalAdsFocusTime_:I

    return-void
.end method

.method public static g(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->globalAdsFocusChangeCount_:I

    return-void
.end method

.method public static h(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->focusChangeCount_:I

    return-void
.end method

.method public static i(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->initializationLatency_:I

    return-void
.end method

.method public static j(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->lastLoadLatency_:I

    return-void
.end method

.method public static k(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->allErrorsCount_:I

    return-void
.end method

.method public static l(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->cacheTimeoutErrorsCount_:I

    return-void
.end method

.method public static m(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->successCount_:I

    return-void
.end method

.method public static n(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->loadRequestsAdm_:I

    return-void
.end method

.method public static o(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->bannerLoadRequests_:I

    return-void
.end method

.method public static p(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->bannerRequestsAdm_:I

    return-void
.end method

.method public static q(LkR1;I)V
    .locals 0

    iput p1, p0, LkR1;->bannerImpressions_:I

    return-void
.end method

.method public static w()LkR1;
    .locals 1

    sget-object v0, LkR1;->DEFAULT_INSTANCE:LkR1;

    return-object v0
.end method


# virtual methods
.method public final A()I
    .locals 1

    iget v0, p0, LkR1;->loadRequests_:I

    return v0
.end method

.method public final B()I
    .locals 1

    iget v0, p0, LkR1;->loadRequestsAdm_:I

    return v0
.end method

.method public final C()I
    .locals 1

    iget v0, p0, LkR1;->successCount_:I

    return v0
.end method

.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LkR1;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class v1, LkR1;

    monitor-enter v1

    :try_start_0
    sget-object p1, LkR1;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LkR1;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object p1

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, LkR1;->DEFAULT_INSTANCE:LkR1;

    return-object p1

    :pswitch_2
    new-instance p1, LjR1;

    sget-object v0, LkR1;->DEFAULT_INSTANCE:LkR1;

    invoke-direct {p1, v0}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LkR1;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "loadRequests_"

    const-string v1, "loadRequestsAdm_"

    const-string v2, "bannerLoadRequests_"

    const-string v3, "bannerRequestsAdm_"

    const-string v4, "bannerImpressions_"

    const-string v5, "globalAdsFocusTime_"

    const-string v6, "globalAdsFocusChangeCount_"

    const-string v7, "focusChangeCount_"

    const-string v8, "initializationLatency_"

    const-string v9, "lastLoadLatency_"

    const-string v10, "allErrorsCount_"

    const-string v11, "cacheTimeoutErrorsCount_"

    const-string v12, "successCount_"

    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\u0008\u0004\t\u0004\n\u0004\u000b\u0004\u000c\u0004\r\u0004"

    sget-object v1, LkR1;->DEFAULT_INSTANCE:LkR1;

    invoke-static {v1, v0, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final r()I
    .locals 1

    iget v0, p0, LkR1;->allErrorsCount_:I

    return v0
.end method

.method public final s()I
    .locals 1

    iget v0, p0, LkR1;->bannerImpressions_:I

    return v0
.end method

.method public final t()I
    .locals 1

    iget v0, p0, LkR1;->bannerLoadRequests_:I

    return v0
.end method

.method public final u()I
    .locals 1

    iget v0, p0, LkR1;->bannerRequestsAdm_:I

    return v0
.end method

.method public final v()I
    .locals 1

    iget v0, p0, LkR1;->cacheTimeoutErrorsCount_:I

    return v0
.end method

.method public final x()I
    .locals 1

    iget v0, p0, LkR1;->focusChangeCount_:I

    return v0
.end method

.method public final y()I
    .locals 1

    iget v0, p0, LkR1;->globalAdsFocusChangeCount_:I

    return v0
.end method

.method public final z()I
    .locals 1

    iget v0, p0, LkR1;->globalAdsFocusTime_:I

    return v0
.end method
