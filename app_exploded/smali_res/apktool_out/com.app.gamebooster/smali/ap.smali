.class public abstract Lap;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQz0;

.field public static final b:LQz0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "ef"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LQz0;->w([Ljava/lang/String;)LQz0;

    move-result-object v0

    sput-object v0, Lap;->a:LQz0;

    const-string v0, "ty"

    const-string v1, "v"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LQz0;->w([Ljava/lang/String;)LQz0;

    move-result-object v0

    sput-object v0, Lap;->b:LQz0;

    return-void
.end method
