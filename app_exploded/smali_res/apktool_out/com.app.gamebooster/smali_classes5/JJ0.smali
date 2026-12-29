.class public final enum LJJ0;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lby0;


# static fields
.field public static final enum b:LJJ0;

.field public static final enum c:LJJ0;

.field public static final enum d:LJJ0;

.field public static final enum e:LJJ0;

.field public static final synthetic f:[LJJ0;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LJJ0;

    const-string v1, "UNSPECIFIED_CONTENT_SCALE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LJJ0;-><init>(Ljava/lang/String;II)V

    new-instance v1, LJJ0;

    const-string v2, "FIT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LJJ0;-><init>(Ljava/lang/String;II)V

    sput-object v1, LJJ0;->b:LJJ0;

    new-instance v2, LJJ0;

    const-string v3, "CROP"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LJJ0;-><init>(Ljava/lang/String;II)V

    sput-object v2, LJJ0;->c:LJJ0;

    new-instance v3, LJJ0;

    const-string v4, "FILL_BOUNDS"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LJJ0;-><init>(Ljava/lang/String;II)V

    sput-object v3, LJJ0;->d:LJJ0;

    new-instance v4, LJJ0;

    const/4 v5, 0x4

    const/4 v6, -0x1

    const-string v7, "UNRECOGNIZED"

    invoke-direct {v4, v7, v5, v6}, LJJ0;-><init>(Ljava/lang/String;II)V

    sput-object v4, LJJ0;->e:LJJ0;

    filled-new-array {v0, v1, v2, v3, v4}, [LJJ0;

    move-result-object v0

    sput-object v0, LJJ0;->f:[LJJ0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LJJ0;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LJJ0;
    .locals 1

    const-class v0, LJJ0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LJJ0;

    return-object p0
.end method

.method public static values()[LJJ0;
    .locals 1

    sget-object v0, LJJ0;->f:[LJJ0;

    invoke-virtual {v0}, [LJJ0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LJJ0;

    return-object v0
.end method
