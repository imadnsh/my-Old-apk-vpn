.class public abstract LgG0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, LeG0;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->h()Ljava/lang/String;

    sget-boolean v0, LaG0;->a:Z

    sput-boolean v0, LgG0;->a:Z

    return-void
.end method
