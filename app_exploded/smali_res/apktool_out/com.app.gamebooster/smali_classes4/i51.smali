.class public final enum Li51;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Li51;

.field public static final enum c:Li51;

.field public static final enum d:Li51;

.field public static final enum e:Li51;

.field public static final enum f:Li51;

.field public static final enum g:Li51;

.field public static final synthetic h:[Li51;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Li51;

    const-string v1, "NATIVE_START_MODE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v0, Li51;->b:Li51;

    new-instance v1, Li51;

    const-string v2, "NATIVE_START_MODE_DRY_RUN_ON_SHOW"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v1, Li51;->c:Li51;

    new-instance v2, Li51;

    const-string v3, "NATIVE_START_MODE_DRY_RUN_ON_DISPLAY"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v2, Li51;->d:Li51;

    new-instance v3, Li51;

    const-string v4, "NATIVE_START_MODE_ON_SHOW"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v3, Li51;->e:Li51;

    new-instance v4, Li51;

    const-string v5, "NATIVE_START_MODE_ON_DISPLAY"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v4, Li51;->f:Li51;

    new-instance v5, Li51;

    const/4 v6, 0x5

    const/4 v7, -0x1

    const-string v8, "UNRECOGNIZED"

    invoke-direct {v5, v8, v6, v7}, Li51;-><init>(Ljava/lang/String;II)V

    sput-object v5, Li51;->g:Li51;

    filled-new-array/range {v0 .. v5}, [Li51;

    move-result-object v0

    sput-object v0, Li51;->h:[Li51;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Li51;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li51;
    .locals 1

    const-class v0, Li51;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Li51;

    return-object p0
.end method

.method public static values()[Li51;
    .locals 1

    sget-object v0, Li51;->h:[Li51;

    invoke-virtual {v0}, [Li51;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Li51;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Li51;->g:Li51;

    if-eq p0, v0, :cond_0

    iget v0, p0, Li51;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
