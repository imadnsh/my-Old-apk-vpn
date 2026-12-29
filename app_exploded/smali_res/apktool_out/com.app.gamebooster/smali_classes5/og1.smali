.class public final enum Log1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Log1;

.field public static final enum c:Log1;

.field public static final enum d:Log1;

.field public static final enum e:Log1;

.field public static final enum f:Log1;

.field public static final enum g:Log1;

.field public static final enum h:Log1;

.field public static final enum i:Log1;

.field public static final enum j:Log1;

.field public static final synthetic k:[Log1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    new-instance v0, Log1;

    const-string v1, "OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v0, Log1;->b:Log1;

    new-instance v1, Log1;

    const-string v2, "OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v1, Log1;->c:Log1;

    new-instance v2, Log1;

    const-string v3, "OPERATIVE_EVENT_ERROR_TYPE_GATEWAY"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v2, Log1;->d:Log1;

    new-instance v3, Log1;

    const-string v4, "OPERATIVE_EVENT_ERROR_TYPE_EXPIRED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v3, Log1;->e:Log1;

    new-instance v4, Log1;

    const-string v5, "OPERATIVE_EVENT_ERROR_TYPE_ALREADY_SHOWING"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v4, Log1;->f:Log1;

    new-instance v5, Log1;

    const-string v6, "OPERATIVE_EVENT_ERROR_TYPE_INVALID_AD_MARKUP"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v5, Log1;->g:Log1;

    new-instance v6, Log1;

    const-string v7, "OPERATIVE_EVENT_ERROR_TYPE_DOWNLOAD_FAILED"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v6, Log1;->h:Log1;

    new-instance v7, Log1;

    const-string v8, "OPERATIVE_EVENT_ERROR_TYPE_AD_VIEWER"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9, v9}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v7, Log1;->i:Log1;

    new-instance v8, Log1;

    const/16 v9, 0x8

    const/4 v10, -0x1

    const-string v11, "UNRECOGNIZED"

    invoke-direct {v8, v11, v9, v10}, Log1;-><init>(Ljava/lang/String;II)V

    sput-object v8, Log1;->j:Log1;

    filled-new-array/range {v0 .. v8}, [Log1;

    move-result-object v0

    sput-object v0, Log1;->k:[Log1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Log1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Log1;
    .locals 1

    const-class v0, Log1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Log1;

    return-object p0
.end method

.method public static values()[Log1;
    .locals 1

    sget-object v0, Log1;->k:[Log1;

    invoke-virtual {v0}, [Log1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Log1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Log1;->j:Log1;

    if-eq p0, v0, :cond_0

    iget v0, p0, Log1;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
