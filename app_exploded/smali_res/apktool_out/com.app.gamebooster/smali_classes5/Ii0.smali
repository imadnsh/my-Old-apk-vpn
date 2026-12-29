.class public final LIi0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lca;

.field public b:J

.field public c:F

.field public d:LAK0;


# direct methods
.method public constructor <init>(Lca;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIi0;->a:Lca;

    const/4 p1, 0x0

    const/16 v0, 0xf

    invoke-static {p1, p1, v0}, LtE;->b(III)J

    move-result-wide v0

    iput-wide v0, p0, LIi0;->b:J

    return-void
.end method
