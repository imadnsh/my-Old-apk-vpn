.class public abstract LPZ0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQz0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "mm"

    const-string v1, "hd"

    const-string v2, "nm"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LQz0;->w([Ljava/lang/String;)LQz0;

    move-result-object v0

    sput-object v0, LPZ0;->a:LQz0;

    return-void
.end method
