.class public abstract LJ01;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, LI01;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->h()Ljava/lang/String;

    sget-boolean v0, LaG0;->a:Z

    xor-int/lit8 v0, v0, 0x1

    sput-boolean v0, LJ01;->a:Z

    return-void
.end method
