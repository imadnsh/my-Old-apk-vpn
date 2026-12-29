.class public final enum LEN0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LEN0;

.field public static final Companion:LCN0;

.field public static final enum ON_ANY:LEN0;

.field public static final enum ON_CREATE:LEN0;

.field public static final enum ON_DESTROY:LEN0;

.field public static final enum ON_PAUSE:LEN0;

.field public static final enum ON_RESUME:LEN0;

.field public static final enum ON_START:LEN0;

.field public static final enum ON_STOP:LEN0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LEN0;

    const-string v1, "ON_CREATE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LEN0;->ON_CREATE:LEN0;

    new-instance v1, LEN0;

    const-string v2, "ON_START"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LEN0;->ON_START:LEN0;

    new-instance v2, LEN0;

    const-string v3, "ON_RESUME"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LEN0;->ON_RESUME:LEN0;

    new-instance v3, LEN0;

    const-string v4, "ON_PAUSE"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LEN0;->ON_PAUSE:LEN0;

    new-instance v4, LEN0;

    const-string v5, "ON_STOP"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LEN0;->ON_STOP:LEN0;

    new-instance v5, LEN0;

    const-string v6, "ON_DESTROY"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LEN0;->ON_DESTROY:LEN0;

    new-instance v6, LEN0;

    const-string v7, "ON_ANY"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LEN0;->ON_ANY:LEN0;

    filled-new-array/range {v0 .. v6}, [LEN0;

    move-result-object v0

    sput-object v0, LEN0;->$VALUES:[LEN0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LEN0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LCN0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LEN0;->Companion:LCN0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LEN0;
    .locals 1

    const-class v0, LEN0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LEN0;

    return-object p0
.end method

.method public static values()[LEN0;
    .locals 1

    sget-object v0, LEN0;->$VALUES:[LEN0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LEN0;

    return-object v0
.end method


# virtual methods
.method public final a()LFN0;
    .locals 3

    sget-object v0, LDN0;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " has no target state"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_1
    sget-object v0, LFN0;->a:LFN0;

    return-object v0

    :pswitch_2
    sget-object v0, LFN0;->e:LFN0;

    return-object v0

    :pswitch_3
    sget-object v0, LFN0;->d:LFN0;

    return-object v0

    :pswitch_4
    sget-object v0, LFN0;->c:LFN0;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
