.class public final enum Lso0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lso0;

.field public static final synthetic b:[Lso0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lso0;

    const-string v1, "LONG"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, Lso0;

    const-string v2, "LONGOFFSET"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v2, Lso0;

    const-string v3, "LONGGENERIC"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v3, Lso0;

    const-string v4, "SHORT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v4, Lso0;

    const-string v5, "SHORTOFFSET"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v5, Lso0;

    const-string v6, "SHORTGENERIC"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v6, Lso0;

    const-string v7, "UNDEFINED"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, Lso0;->a:Lso0;

    filled-new-array/range {v0 .. v6}, [Lso0;

    move-result-object v0

    sput-object v0, Lso0;->b:[Lso0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lso0;
    .locals 1

    const-class v0, Lso0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lso0;

    return-object p0
.end method

.method public static values()[Lso0;
    .locals 1

    sget-object v0, Lso0;->b:[Lso0;

    invoke-virtual {v0}, [Lso0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lso0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_0
    const-string v0, ""

    return-object v0

    :pswitch_1
    const-string v0, "shortGeneric"

    return-object v0

    :pswitch_2
    const-string v0, "shortOffset"

    return-object v0

    :pswitch_3
    const-string v0, "short"

    return-object v0

    :pswitch_4
    const-string v0, "longGeneric"

    return-object v0

    :pswitch_5
    const-string v0, "longOffset"

    return-object v0

    :pswitch_6
    const-string v0, "long"

    return-object v0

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
