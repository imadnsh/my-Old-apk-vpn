.class public abstract LEb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQz0;

.field public static final b:LQz0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const-string v4, "fFamily"

    const-string v5, "data"

    const-string v0, "ch"

    const-string v1, "size"

    const-string v2, "w"

    const-string v3, "style"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LQz0;->w([Ljava/lang/String;)LQz0;

    move-result-object v0

    sput-object v0, LEb0;->a:LQz0;

    const-string v0, "shapes"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LQz0;->w([Ljava/lang/String;)LQz0;

    move-result-object v0

    sput-object v0, LEb0;->b:LQz0;

    return-void
.end method
