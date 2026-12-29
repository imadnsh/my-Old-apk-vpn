.class public final enum Lnj1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lnj1;

.field public static final enum b:Lnj1;

.field public static final enum c:Lnj1;

.field public static final enum d:Lnj1;

.field public static final enum e:Lnj1;

.field public static final enum f:Lnj1;

.field public static final enum g:Lnj1;

.field public static final enum h:Lnj1;

.field public static final enum i:Lnj1;

.field public static final synthetic j:[Lnj1;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Lnj1;

    const-string v1, "CONNECTION_HEALTH"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lnj1;->a:Lnj1;

    new-instance v1, Lnj1;

    const-string v2, "CONNECTION_DISTANCE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lnj1;->b:Lnj1;

    new-instance v2, Lnj1;

    const-string v3, "PING"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lnj1;->c:Lnj1;

    new-instance v3, Lnj1;

    const-string v4, "PACKET_LOSS"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lnj1;->d:Lnj1;

    new-instance v4, Lnj1;

    const-string v5, "RAM"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lnj1;->e:Lnj1;

    new-instance v5, Lnj1;

    const-string v6, "TEMPERATURE"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lnj1;->f:Lnj1;

    new-instance v6, Lnj1;

    const-string v7, "CPU"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, Lnj1;->g:Lnj1;

    new-instance v7, Lnj1;

    const-string v8, "GPU"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v8, Lnj1;

    const-string v9, "BATTERY"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v8, Lnj1;->h:Lnj1;

    new-instance v9, Lnj1;

    const-string v10, "WAITING_GAME_CONNECTION"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lnj1;->i:Lnj1;

    new-instance v10, Lnj1;

    const-string v11, "NONE"

    const/16 v12, 0xa

    invoke-direct {v10, v11, v12}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array/range {v0 .. v10}, [Lnj1;

    move-result-object v0

    sput-object v0, Lnj1;->j:[Lnj1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnj1;
    .locals 1

    const-class v0, Lnj1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lnj1;

    return-object p0
.end method

.method public static values()[Lnj1;
    .locals 1

    sget-object v0, Lnj1;->j:[Lnj1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lnj1;

    return-object v0
.end method
