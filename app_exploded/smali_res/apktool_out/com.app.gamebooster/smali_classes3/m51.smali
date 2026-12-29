.class public final Lm51;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:Lm51;

.field public static final MAX_DURATION_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final RETRY_JITTER_PCT_FIELD_NUMBER:I = 0x4

.field public static final RETRY_MAX_INTERVAL_FIELD_NUMBER:I = 0x3

.field public static final RETRY_SCALING_FACTOR_FIELD_NUMBER:I = 0x5

.field public static final RETRY_WAIT_BASE_FIELD_NUMBER:I = 0x2

.field public static final SHOULD_STORE_LOCALLY_FIELD_NUMBER:I = 0x6


# instance fields
.field private maxDuration_:I

.field private retryJitterPct_:F

.field private retryMaxInterval_:I

.field private retryScalingFactor_:F

.field private retryWaitBase_:I

.field private shouldStoreLocally_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lm51;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, Lm51;->DEFAULT_INSTANCE:Lm51;

    const-class v1, Lm51;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(Lm51;I)V
    .locals 0

    iput p1, p0, Lm51;->maxDuration_:I

    return-void
.end method

.method public static f(Lm51;)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lm51;->shouldStoreLocally_:Z

    return-void
.end method

.method public static g(Lm51;I)V
    .locals 0

    iput p1, p0, Lm51;->retryWaitBase_:I

    return-void
.end method

.method public static h(Lm51;I)V
    .locals 0

    iput p1, p0, Lm51;->retryMaxInterval_:I

    return-void
.end method

.method public static i(Lm51;F)V
    .locals 0

    iput p1, p0, Lm51;->retryJitterPct_:F

    return-void
.end method

.method public static j(Lm51;F)V
    .locals 0

    iput p1, p0, Lm51;->retryScalingFactor_:F

    return-void
.end method

.method public static k()Lm51;
    .locals 1

    sget-object v0, Lm51;->DEFAULT_INSTANCE:Lm51;

    return-object v0
.end method

.method public static r()Ll51;
    .locals 1

    sget-object v0, Lm51;->DEFAULT_INSTANCE:Lm51;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Ll51;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lm51;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lm51;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lm51;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lm51;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lm51;->DEFAULT_INSTANCE:Lm51;

    return-object p1

    :pswitch_2
    new-instance p1, Ll51;

    sget-object p2, Lm51;->DEFAULT_INSTANCE:Lm51;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lm51;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "maxDuration_"

    const-string v1, "retryWaitBase_"

    const-string v2, "retryMaxInterval_"

    const-string v3, "retryJitterPct_"

    const-string v4, "retryScalingFactor_"

    const-string v5, "shouldStoreLocally_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0001\u0005\u0001\u0006\u0007"

    sget-object p3, Lm51;->DEFAULT_INSTANCE:Lm51;

    invoke-static {p3, p2, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final l()I
    .locals 1

    iget v0, p0, Lm51;->maxDuration_:I

    return v0
.end method

.method public final m()F
    .locals 1

    iget v0, p0, Lm51;->retryJitterPct_:F

    return v0
.end method

.method public final n()I
    .locals 1

    iget v0, p0, Lm51;->retryMaxInterval_:I

    return v0
.end method

.method public final o()F
    .locals 1

    iget v0, p0, Lm51;->retryScalingFactor_:F

    return v0
.end method

.method public final p()I
    .locals 1

    iget v0, p0, Lm51;->retryWaitBase_:I

    return v0
.end method

.method public final q()Z
    .locals 1

    iget-boolean v0, p0, Lm51;->shouldStoreLocally_:Z

    return v0
.end method
