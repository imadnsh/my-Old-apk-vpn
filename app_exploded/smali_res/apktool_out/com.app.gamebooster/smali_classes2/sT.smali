.class public final LsT;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CUSTOM_TAG_TYPE_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:LsT;

.field public static final INT_VALUE_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final STRING_VALUE_FIELD_NUMBER:I = 0x3

.field public static final TAG_TYPE_FIELD_NUMBER:I = 0x1

.field public static final TYPE_FIELD_NUMBER:I = 0x5

.field private static final tagType_converter_:Lgy0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lgy0;"
        }
    .end annotation
.end field


# instance fields
.field private bitField0_:I

.field private customTagType_:Ljava/lang/String;

.field private tagTypeMemoizedSerializedSize:I

.field private tagType_:Lfy0;

.field private type_:I

.field private valueCase_:I

.field private value_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTA1;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LsT;->tagType_converter_:Lgy0;

    new-instance v0, LsT;

    invoke-direct {v0}, LsT;-><init>()V

    sput-object v0, LsT;->DEFAULT_INSTANCE:LsT;

    const-class v1, LsT;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LsT;->valueCase_:I

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, LsT;->tagType_:Lfy0;

    const-string v0, ""

    iput-object v0, p0, LsT;->customTagType_:Ljava/lang/String;

    return-void
.end method

.method public static e(LsT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x3

    iput v0, p0, LsT;->valueCase_:I

    iput-object p1, p0, LsT;->value_:Ljava/lang/Object;

    return-void
.end method

.method public static f(LsT;I)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LsT;->valueCase_:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, LsT;->value_:Ljava/lang/Object;

    return-void
.end method

.method public static g(LsT;LtT;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LtT;->getNumber()I

    move-result p1

    iput p1, p0, LsT;->type_:I

    return-void
.end method

.method public static h(LsT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LsT;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LsT;->bitField0_:I

    iput-object p1, p0, LsT;->customTagType_:Ljava/lang/String;

    return-void
.end method

.method public static i()LrT;
    .locals 1

    sget-object v0, LsT;->DEFAULT_INSTANCE:LsT;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LrT;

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
    sget-object p1, LsT;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LsT;

    monitor-enter p2

    :try_start_0
    sget-object p1, LsT;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LsT;->PARSER:LWl1;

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
    sget-object p1, LsT;->DEFAULT_INSTANCE:LsT;

    return-object p1

    :pswitch_2
    new-instance p1, LrT;

    sget-object p2, LsT;->DEFAULT_INSTANCE:LsT;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LsT;

    invoke-direct {p1}, LsT;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "value_"

    const-string v1, "valueCase_"

    const-string v2, "bitField0_"

    const-string v3, "tagType_"

    const-string v4, "customTagType_"

    const-string v5, "type_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001,\u0002\u1208\u0000\u0003\u023b\u0000\u00047\u0000\u0005\u000c"

    sget-object p3, LsT;->DEFAULT_INSTANCE:LsT;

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
