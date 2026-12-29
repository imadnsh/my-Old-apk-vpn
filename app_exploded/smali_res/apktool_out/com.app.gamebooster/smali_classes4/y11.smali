.class public final Ly11;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CLASS_NAME_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Ly11;

.field public static final NAME_FIELD_NUMBER:I = 0x1

.field public static final PARAMS_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private className_:Ljava/lang/String;

.field private name_:Ljava/lang/String;

.field private params_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly11;

    invoke-direct {v0}, Ly11;-><init>()V

    sput-object v0, Ly11;->DEFAULT_INSTANCE:Ly11;

    const-class v1, Ly11;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Ly11;->name_:Ljava/lang/String;

    sget-object v1, Lus;->b:Lrs;

    iput-object v1, p0, Ly11;->params_:Lus;

    iput-object v0, p0, Ly11;->className_:Ljava/lang/String;

    return-void
.end method

.method public static e(Ly11;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly11;->name_:Ljava/lang/String;

    return-void
.end method

.method public static f(Ly11;Lrs;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly11;->params_:Lus;

    return-void
.end method

.method public static g(Ly11;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly11;->className_:Ljava/lang/String;

    return-void
.end method

.method public static h()Lx11;
    .locals 1

    sget-object v0, Ly11;->DEFAULT_INSTANCE:Ly11;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lx11;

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
    sget-object p1, Ly11;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Ly11;

    monitor-enter p2

    :try_start_0
    sget-object p1, Ly11;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Ly11;->PARSER:LWl1;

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
    sget-object p1, Ly11;->DEFAULT_INSTANCE:Ly11;

    return-object p1

    :pswitch_2
    new-instance p1, Lx11;

    sget-object p2, Ly11;->DEFAULT_INSTANCE:Ly11;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Ly11;

    invoke-direct {p1}, Ly11;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "name_"

    const-string p2, "params_"

    const-string p3, "className_"

    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\n\u0003\u0208"

    sget-object p3, Ly11;->DEFAULT_INSTANCE:Ly11;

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
