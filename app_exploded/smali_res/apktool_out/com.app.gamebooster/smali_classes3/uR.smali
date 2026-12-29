.class public final LuR;
.super LwR;
.source "SourceFile"


# static fields
.field public static final a:LuR;

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LuR;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LuR;->a:LuR;

    sget-object v0, LyR;->c:Lbz2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v1, LyR;->k:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v2, LyR;->i:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, LyR;->j:I

    or-int/2addr v0, v2

    not-int v0, v0

    and-int/2addr v0, v1

    sput v0, LuR;->b:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    sget v0, LuR;->b:I

    return v0
.end method
