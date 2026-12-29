.class public final LbI0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjU;

.field public final b:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LjU;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LjU;-><init>(I)V

    iput-object v0, p0, LbI0;->a:LjU;

    const/4 v0, 0x1

    iput-boolean v0, p0, LbI0;->b:Z

    return-void
.end method
