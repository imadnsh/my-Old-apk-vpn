.class public final Lb51;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ALLOWED_EVENTS_FIELD_NUMBER:I = 0x6

.field public static final BLOCKED_EVENTS_FIELD_NUMBER:I = 0x7

.field private static final DEFAULT_INSTANCE:Lb51;

.field public static final ENABLED_FIELD_NUMBER:I = 0x1

.field public static final MAX_BATCH_INTERVAL_MS_FIELD_NUMBER:I = 0x3

.field public static final MAX_BATCH_SIZE_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SEVERITY_FIELD_NUMBER:I = 0x5

.field public static final TTM_ENABLED_FIELD_NUMBER:I = 0x4

.field private static final allowedEvents_converter_:Lgy0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lgy0;"
        }
    .end annotation
.end field

.field private static final blockedEvents_converter_:Lgy0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lgy0;"
        }
    .end annotation
.end field


# instance fields
.field private allowedEventsMemoizedSerializedSize:I

.field private allowedEvents_:Lfy0;

.field private blockedEventsMemoizedSerializedSize:I

.field private blockedEvents_:Lfy0;

.field private enabled_:Z

.field private maxBatchIntervalMs_:I

.field private maxBatchSize_:I

.field private severity_:I

.field private ttmEnabled_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LeZ;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Lb51;->allowedEvents_converter_:Lgy0;

    new-instance v0, LyV0;

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    sput-object v0, Lb51;->blockedEvents_converter_:Lgy0;

    new-instance v0, Lb51;

    invoke-direct {v0}, Lb51;-><init>()V

    sput-object v0, Lb51;->DEFAULT_INSTANCE:Lb51;

    const-class v1, Lb51;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, Lb51;->allowedEvents_:Lfy0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, Lb51;->blockedEvents_:Lfy0;

    return-void
.end method

.method public static e(Lb51;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb51;->enabled_:Z

    return-void
.end method

.method public static f(Lb51;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, Lb51;->maxBatchSize_:I

    return-void
.end method

.method public static g(Lb51;)V
    .locals 1

    const/16 v0, 0x7530

    iput v0, p0, Lb51;->maxBatchIntervalMs_:I

    return-void
.end method

.method public static h(Lb51;)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb51;->ttmEnabled_:Z

    return-void
.end method

.method public static k()Lb51;
    .locals 1

    sget-object v0, Lb51;->DEFAULT_INSTANCE:Lb51;

    return-object v0
.end method

.method public static o()La51;
    .locals 1

    sget-object v0, Lb51;->DEFAULT_INSTANCE:Lb51;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, La51;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lb51;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lb51;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lb51;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lb51;->PARSER:LWl1;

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
    sget-object p1, Lb51;->DEFAULT_INSTANCE:Lb51;

    return-object p1

    :pswitch_2
    new-instance p1, La51;

    sget-object p2, Lb51;->DEFAULT_INSTANCE:Lb51;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lb51;

    invoke-direct {p1}, Lb51;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "enabled_"

    const-string v1, "maxBatchSize_"

    const-string v2, "maxBatchIntervalMs_"

    const-string v3, "ttmEnabled_"

    const-string v4, "severity_"

    const-string v5, "allowedEvents_"

    const-string v6, "blockedEvents_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u0007\u0002\u0004\u0003\u0004\u0004\u0007\u0005\u000c\u0006,\u0007,"

    sget-object p3, Lb51;->DEFAULT_INSTANCE:Lb51;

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

.method public final i()Lhy0;
    .locals 3

    new-instance v0, Lhy0;

    iget-object v1, p0, Lb51;->allowedEvents_:Lfy0;

    sget-object v2, Lb51;->allowedEvents_converter_:Lgy0;

    invoke-direct {v0, v1, v2}, Lhy0;-><init>(Ljava/util/List;Lgy0;)V

    return-object v0
.end method

.method public final j()Lhy0;
    .locals 3

    new-instance v0, Lhy0;

    iget-object v1, p0, Lb51;->blockedEvents_:Lfy0;

    sget-object v2, Lb51;->blockedEvents_converter_:Lgy0;

    invoke-direct {v0, v1, v2}, Lhy0;-><init>(Ljava/util/List;Lgy0;)V

    return-object v0
.end method

.method public final l()Z
    .locals 1

    iget-boolean v0, p0, Lb51;->enabled_:Z

    return v0
.end method

.method public final m()I
    .locals 1

    iget v0, p0, Lb51;->maxBatchIntervalMs_:I

    return v0
.end method

.method public final n()I
    .locals 1

    iget v0, p0, Lb51;->maxBatchSize_:I

    return v0
.end method
