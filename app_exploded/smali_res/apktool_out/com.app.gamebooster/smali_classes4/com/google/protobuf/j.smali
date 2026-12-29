.class public final Lcom/google/protobuf/j;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/google/protobuf/j;

.field public static final NANOS_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SECONDS_FIELD_NUMBER:I = 0x1


# instance fields
.field private nanos_:I

.field private seconds_:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/google/protobuf/j;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    const-class v1, Lcom/google/protobuf/j;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(Lcom/google/protobuf/j;J)V
    .locals 0

    iput-wide p1, p0, Lcom/google/protobuf/j;->seconds_:J

    return-void
.end method

.method public static f(Lcom/google/protobuf/j;I)V
    .locals 0

    iput p1, p0, Lcom/google/protobuf/j;->nanos_:I

    return-void
.end method

.method public static g()Lcom/google/protobuf/j;
    .locals 1

    sget-object v0, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    return-object v0
.end method

.method public static i()LSb2;
    .locals 1

    sget-object v0, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LSb2;

    return-object v0
.end method

.method public static j(Lus;)Lcom/google/protobuf/j;
    .locals 1

    sget-object v0, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/j;

    return-object p0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lcom/google/protobuf/j;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lcom/google/protobuf/j;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lcom/google/protobuf/j;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lcom/google/protobuf/j;->PARSER:LWl1;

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
    sget-object p1, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    return-object p1

    :pswitch_2
    new-instance p1, LSb2;

    sget-object p2, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lcom/google/protobuf/j;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "seconds_"

    const-string p2, "nanos_"

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004"

    sget-object p3, Lcom/google/protobuf/j;->DEFAULT_INSTANCE:Lcom/google/protobuf/j;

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

.method public final h()J
    .locals 2

    iget-wide v0, p0, Lcom/google/protobuf/j;->seconds_:J

    return-wide v0
.end method
