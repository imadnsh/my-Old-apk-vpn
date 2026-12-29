.class public final enum Lp5;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Lp5;

.field public static final enum c:Lp5;

.field public static final enum d:Lp5;

.field public static final enum e:Lp5;

.field public static final synthetic f:[Lp5;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lp5;

    const-string v1, "AD_REQUEST_TYPE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lp5;-><init>(Ljava/lang/String;II)V

    new-instance v1, Lp5;

    const-string v2, "AD_REQUEST_TYPE_FULLSCREEN"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lp5;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lp5;->b:Lp5;

    new-instance v2, Lp5;

    const-string v3, "AD_REQUEST_TYPE_BANNER"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lp5;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lp5;->c:Lp5;

    new-instance v3, Lp5;

    const-string v4, "AD_REQUEST_TYPE_REWARDED_OFFERS"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Lp5;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lp5;->d:Lp5;

    new-instance v4, Lp5;

    const/4 v5, 0x4

    const/4 v6, -0x1

    const-string v7, "UNRECOGNIZED"

    invoke-direct {v4, v7, v5, v6}, Lp5;-><init>(Ljava/lang/String;II)V

    sput-object v4, Lp5;->e:Lp5;

    filled-new-array {v0, v1, v2, v3, v4}, [Lp5;

    move-result-object v0

    sput-object v0, Lp5;->f:[Lp5;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lp5;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lp5;
    .locals 1

    const-class v0, Lp5;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lp5;

    return-object p0
.end method

.method public static values()[Lp5;
    .locals 1

    sget-object v0, Lp5;->f:[Lp5;

    invoke-virtual {v0}, [Lp5;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lp5;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Lp5;->e:Lp5;

    if-eq p0, v0, :cond_0

    iget v0, p0, Lp5;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
