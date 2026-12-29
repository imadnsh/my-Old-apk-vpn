.class public final LUb2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:LUb2;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SESSION_DURATION_IN_FOREGROUND_FIELD_NUMBER:I = 0x3

.field public static final SESSION_TIMESTAMP_FIELD_NUMBER:I = 0x2

.field public static final TIMESTAMP_FIELD_NUMBER:I = 0x1


# instance fields
.field private bitField0_:I

.field private sessionDurationInForeground_:J

.field private sessionTimestamp_:J

.field private timestamp_:Lcom/google/protobuf/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LUb2;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LUb2;->DEFAULT_INSTANCE:LUb2;

    const-class v1, LUb2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(LUb2;Lcom/google/protobuf/j;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LUb2;->timestamp_:Lcom/google/protobuf/j;

    iget p1, p0, LUb2;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, LUb2;->bitField0_:I

    return-void
.end method

.method public static f(LUb2;J)V
    .locals 0

    iput-wide p1, p0, LUb2;->sessionTimestamp_:J

    return-void
.end method

.method public static g(LUb2;J)V
    .locals 0

    iput-wide p1, p0, LUb2;->sessionDurationInForeground_:J

    return-void
.end method

.method public static h()LUb2;
    .locals 1

    sget-object v0, LUb2;->DEFAULT_INSTANCE:LUb2;

    return-object v0
.end method

.method public static j()LTb2;
    .locals 1

    sget-object v0, LUb2;->DEFAULT_INSTANCE:LUb2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LTb2;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LUb2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LUb2;

    monitor-enter p2

    :try_start_0
    sget-object p1, LUb2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LUb2;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception p1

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
    sget-object p1, LUb2;->DEFAULT_INSTANCE:LUb2;

    return-object p1

    :pswitch_2
    new-instance p1, LTb2;

    sget-object p2, LUb2;->DEFAULT_INSTANCE:LUb2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LUb2;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "timestamp_"

    const-string p3, "sessionTimestamp_"

    const-string v0, "sessionDurationInForeground_"

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u0002\u0003\u0002"

    sget-object p3, LUb2;->DEFAULT_INSTANCE:LUb2;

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

    nop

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

.method public final i()Lcom/google/protobuf/j;
    .locals 1

    iget-object v0, p0, LUb2;->timestamp_:Lcom/google/protobuf/j;

    if-nez v0, :cond_0

    invoke-static {}, Lcom/google/protobuf/j;->g()Lcom/google/protobuf/j;

    move-result-object v0

    :cond_0
    return-object v0
.end method
