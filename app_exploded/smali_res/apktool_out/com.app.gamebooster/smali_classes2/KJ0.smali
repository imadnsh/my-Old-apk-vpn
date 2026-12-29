.class public final enum LKJ0;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lby0;


# static fields
.field public static final enum b:LKJ0;

.field public static final enum c:LKJ0;

.field public static final enum d:LKJ0;

.field public static final enum e:LKJ0;

.field public static final enum f:LKJ0;

.field public static final synthetic g:[LKJ0;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LKJ0;

    const-string v1, "UNKNOWN_DIMENSION_TYPE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LKJ0;-><init>(Ljava/lang/String;II)V

    new-instance v1, LKJ0;

    const-string v2, "EXACT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LKJ0;-><init>(Ljava/lang/String;II)V

    sput-object v1, LKJ0;->b:LKJ0;

    new-instance v2, LKJ0;

    const-string v3, "WRAP"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LKJ0;-><init>(Ljava/lang/String;II)V

    sput-object v2, LKJ0;->c:LKJ0;

    new-instance v3, LKJ0;

    const-string v4, "FILL"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LKJ0;-><init>(Ljava/lang/String;II)V

    sput-object v3, LKJ0;->d:LKJ0;

    new-instance v4, LKJ0;

    const-string v5, "EXPAND"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LKJ0;-><init>(Ljava/lang/String;II)V

    sput-object v4, LKJ0;->e:LKJ0;

    new-instance v5, LKJ0;

    const/4 v6, 0x5

    const/4 v7, -0x1

    const-string v8, "UNRECOGNIZED"

    invoke-direct {v5, v8, v6, v7}, LKJ0;-><init>(Ljava/lang/String;II)V

    sput-object v5, LKJ0;->f:LKJ0;

    filled-new-array/range {v0 .. v5}, [LKJ0;

    move-result-object v0

    sput-object v0, LKJ0;->g:[LKJ0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LKJ0;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LKJ0;
    .locals 1

    const-class v0, LKJ0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LKJ0;

    return-object p0
.end method

.method public static values()[LKJ0;
    .locals 1

    sget-object v0, LKJ0;->g:[LKJ0;

    invoke-virtual {v0}, [LKJ0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LKJ0;

    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 2

    sget-object v0, LKJ0;->f:LKJ0;

    if-eq p0, v0, :cond_0

    iget v0, p0, LKJ0;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
