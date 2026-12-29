.class public final LRc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQc;


# instance fields
.field public final a:LOl1;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LGx0;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LGx0;-><init>(J)V

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, LRc;->a:LOl1;

    return-void
.end method
