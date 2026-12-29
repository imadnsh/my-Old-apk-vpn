.class public final LW41;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:LW41;

.field public static final GET_TOKEN_TIMEOUT_MS_FIELD_NUMBER:I = 0x3

.field public static final LOAD_TIMEOUT_MS_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SHOW_TIMEOUT_MS_FIELD_NUMBER:I = 0x2


# instance fields
.field private getTokenTimeoutMs_:I

.field private loadTimeoutMs_:I

.field private showTimeoutMs_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LW41;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LW41;->DEFAULT_INSTANCE:LW41;

    const-class v1, LW41;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(LW41;)V
    .locals 1

    const/16 v0, 0x7530

    iput v0, p0, LW41;->loadTimeoutMs_:I

    return-void
.end method

.method public static f(LW41;)V
    .locals 1

    const/16 v0, 0x2710

    iput v0, p0, LW41;->showTimeoutMs_:I

    return-void
.end method

.method public static g(LW41;)V
    .locals 1

    const/16 v0, 0x2ee

    iput v0, p0, LW41;->getTokenTimeoutMs_:I

    return-void
.end method

.method public static h()LW41;
    .locals 1

    sget-object v0, LW41;->DEFAULT_INSTANCE:LW41;

    return-object v0
.end method

.method public static l()LV41;
    .locals 1

    sget-object v0, LW41;->DEFAULT_INSTANCE:LW41;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LV41;

    return-object v0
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
    sget-object p1, LW41;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LW41;

    monitor-enter p2

    :try_start_0
    sget-object p1, LW41;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LW41;->PARSER:LWl1;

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
    sget-object p1, LW41;->DEFAULT_INSTANCE:LW41;

    return-object p1

    :pswitch_2
    new-instance p1, LV41;

    sget-object p2, LW41;->DEFAULT_INSTANCE:LW41;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LW41;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "loadTimeoutMs_"

    const-string p2, "showTimeoutMs_"

    const-string p3, "getTokenTimeoutMs_"

    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004"

    sget-object p3, LW41;->DEFAULT_INSTANCE:LW41;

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

.method public final i()I
    .locals 1

    iget v0, p0, LW41;->getTokenTimeoutMs_:I

    return v0
.end method

.method public final j()I
    .locals 1

    iget v0, p0, LW41;->loadTimeoutMs_:I

    return v0
.end method

.method public final k()I
    .locals 1

    iget v0, p0, LW41;->showTimeoutMs_:I

    return v0
.end method
