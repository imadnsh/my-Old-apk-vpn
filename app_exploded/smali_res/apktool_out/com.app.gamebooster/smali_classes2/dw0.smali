.class public final Ldw0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CAPABILITIES_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:Ldw0;

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field private static final capabilities_converter_:Lgy0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lgy0;"
        }
    .end annotation
.end field


# instance fields
.field private capabilitiesMemoizedSerializedSize:I

.field private capabilities_:Lfy0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lbz2;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, Ldw0;->capabilities_converter_:Lgy0;

    new-instance v0, Ldw0;

    invoke-direct {v0}, Ldw0;-><init>()V

    sput-object v0, Ldw0;->DEFAULT_INSTANCE:Ldw0;

    const-class v1, Ldw0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, Ldw0;->capabilities_:Lfy0;

    return-void
.end method

.method public static e(Ldw0;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Ldw0;->capabilities_:Lfy0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lfy0;)Lfy0;

    move-result-object v0

    iput-object v0, p0, Ldw0;->capabilities_:Lfy0;

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcw0;

    iget-object v1, p0, Ldw0;->capabilities_:Lfy0;

    invoke-virtual {v0}, Lcw0;->getNumber()I

    move-result v0

    check-cast v1, Lpx0;

    invoke-virtual {v1, v0}, Lpx0;->b(I)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static g()Lbw0;
    .locals 1

    sget-object v0, Ldw0;->DEFAULT_INSTANCE:Ldw0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lbw0;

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
    sget-object p1, Ldw0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Ldw0;

    monitor-enter p2

    :try_start_0
    sget-object p1, Ldw0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Ldw0;->PARSER:LWl1;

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
    sget-object p1, Ldw0;->DEFAULT_INSTANCE:Ldw0;

    return-object p1

    :pswitch_2
    new-instance p1, Lbw0;

    sget-object p2, Ldw0;->DEFAULT_INSTANCE:Ldw0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Ldw0;

    invoke-direct {p1}, Ldw0;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "capabilities_"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,"

    sget-object p3, Ldw0;->DEFAULT_INSTANCE:Ldw0;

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

.method public final f()Lhy0;
    .locals 3

    new-instance v0, Lhy0;

    iget-object v1, p0, Ldw0;->capabilities_:Lfy0;

    sget-object v2, Ldw0;->capabilities_converter_:Lgy0;

    invoke-direct {v0, v1, v2}, Lhy0;-><init>(Ljava/util/List;Lgy0;)V

    return-object v0
.end method
