.class public final enum LUx;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:LUx;

.field public static final enum c:LUx;

.field public static final enum d:LUx;

.field public static final enum e:LUx;

.field public static final enum f:LUx;

.field public static final enum g:LUx;

.field public static final synthetic h:[LUx;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LUx;

    const-string v1, "MEDIATION_PROVIDER_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v0, LUx;->b:LUx;

    new-instance v1, LUx;

    const-string v2, "MEDIATION_PROVIDER_CUSTOM"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v1, LUx;->c:LUx;

    new-instance v2, LUx;

    const-string v3, "MEDIATION_PROVIDER_ADMOB"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v2, LUx;->d:LUx;

    new-instance v3, LUx;

    const-string v4, "MEDIATION_PROVIDER_MAX"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v3, LUx;->e:LUx;

    new-instance v4, LUx;

    const-string v5, "MEDIATION_PROVIDER_LEVELPLAY"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v4, LUx;->f:LUx;

    new-instance v5, LUx;

    const/4 v6, 0x5

    const/4 v7, -0x1

    const-string v8, "UNRECOGNIZED"

    invoke-direct {v5, v8, v6, v7}, LUx;-><init>(Ljava/lang/String;II)V

    sput-object v5, LUx;->g:LUx;

    filled-new-array/range {v0 .. v5}, [LUx;

    move-result-object v0

    sput-object v0, LUx;->h:[LUx;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LUx;->a:I

    return-void
.end method

.method public static a(I)LUx;
    .locals 1

    if-eqz p0, :cond_4

    const/4 v0, 0x1

    if-eq p0, v0, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-eq p0, v0, :cond_1

    const/4 v0, 0x4

    if-eq p0, v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object p0, LUx;->f:LUx;

    return-object p0

    :cond_1
    sget-object p0, LUx;->e:LUx;

    return-object p0

    :cond_2
    sget-object p0, LUx;->d:LUx;

    return-object p0

    :cond_3
    sget-object p0, LUx;->c:LUx;

    return-object p0

    :cond_4
    sget-object p0, LUx;->b:LUx;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LUx;
    .locals 1

    const-class v0, LUx;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LUx;

    return-object p0
.end method

.method public static values()[LUx;
    .locals 1

    sget-object v0, LUx;->h:[LUx;

    invoke-virtual {v0}, [LUx;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LUx;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, LUx;->g:LUx;

    if-eq p0, v0, :cond_0

    iget v0, p0, LUx;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
