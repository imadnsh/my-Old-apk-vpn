.class public final enum Lrd2;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Lrd2;

.field public static final enum c:Lrd2;

.field public static final enum d:Lrd2;

.field public static final synthetic e:[Lrd2;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lrd2;

    const-string v1, "TRANSACTION_ORIGIN_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lrd2;-><init>(Ljava/lang/String;II)V

    new-instance v1, Lrd2;

    const-string v2, "TRANSACTION_ORIGIN_LIVE_UPDATE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lrd2;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lrd2;->b:Lrd2;

    new-instance v2, Lrd2;

    const-string v3, "TRANSACTION_ORIGIN_HISTORICAL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lrd2;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lrd2;->c:Lrd2;

    new-instance v3, Lrd2;

    const-string v4, "TRANSACTION_ORIGIN_IAP_PLUGIN"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Lrd2;-><init>(Ljava/lang/String;II)V

    new-instance v4, Lrd2;

    const/4 v5, 0x4

    const/4 v6, -0x1

    const-string v7, "UNRECOGNIZED"

    invoke-direct {v4, v7, v5, v6}, Lrd2;-><init>(Ljava/lang/String;II)V

    sput-object v4, Lrd2;->d:Lrd2;

    filled-new-array {v0, v1, v2, v3, v4}, [Lrd2;

    move-result-object v0

    sput-object v0, Lrd2;->e:[Lrd2;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lrd2;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lrd2;
    .locals 1

    const-class v0, Lrd2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lrd2;

    return-object p0
.end method

.method public static values()[Lrd2;
    .locals 1

    sget-object v0, Lrd2;->e:[Lrd2;

    invoke-virtual {v0}, [Lrd2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lrd2;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Lrd2;->d:Lrd2;

    if-eq p0, v0, :cond_0

    iget v0, p0, Lrd2;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
