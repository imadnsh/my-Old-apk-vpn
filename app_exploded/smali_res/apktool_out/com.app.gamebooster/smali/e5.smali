.class public final enum Le5;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Le5;

.field public static final enum c:Le5;

.field public static final enum d:Le5;

.field public static final enum e:Le5;

.field public static final enum f:Le5;

.field public static final enum g:Le5;

.field public static final enum h:Le5;

.field public static final synthetic i:[Le5;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Le5;

    const-string v1, "AD_FORMAT_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v0, Le5;->b:Le5;

    new-instance v1, Le5;

    const-string v2, "AD_FORMAT_INTERSTITIAL"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le5;->c:Le5;

    new-instance v2, Le5;

    const-string v3, "AD_FORMAT_REWARDED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v2, Le5;->d:Le5;

    new-instance v3, Le5;

    const-string v4, "AD_FORMAT_BANNER"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v3, Le5;->e:Le5;

    new-instance v4, Le5;

    const-string v5, "AD_FORMAT_MREC"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v4, Le5;->f:Le5;

    new-instance v5, Le5;

    const-string v6, "AD_FORMAT_NATIVE"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v5, Le5;->g:Le5;

    new-instance v6, Le5;

    const/4 v7, 0x6

    const/4 v8, -0x1

    const-string v9, "UNRECOGNIZED"

    invoke-direct {v6, v9, v7, v8}, Le5;-><init>(Ljava/lang/String;II)V

    sput-object v6, Le5;->h:Le5;

    filled-new-array/range {v0 .. v6}, [Le5;

    move-result-object v0

    sput-object v0, Le5;->i:[Le5;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Le5;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Le5;
    .locals 1

    const-class v0, Le5;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Le5;

    return-object p0
.end method

.method public static values()[Le5;
    .locals 1

    sget-object v0, Le5;->i:[Le5;

    invoke-virtual {v0}, [Le5;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Le5;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Le5;->h:Le5;

    if-eq p0, v0, :cond_0

    iget v0, p0, Le5;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
