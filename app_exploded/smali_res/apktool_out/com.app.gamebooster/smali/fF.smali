.class public final LfF;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo10;

.field public final b:LP30;

.field public final c:LKl1;

.field public d:LBV1;


# direct methods
.method public constructor <init>(Lo10;LP30;)V
    .locals 2

    sget-object v0, LAb;->q:LAb;

    new-instance v1, LBV1;

    invoke-direct {v1, v0}, LBV1;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LfF;->a:Lo10;

    iput-object p2, p0, LfF;->b:LP30;

    new-instance p1, LKl1;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LKl1;-><init>(F)V

    iput-object p1, p0, LfF;->c:LKl1;

    iput-object v1, p0, LfF;->d:LBV1;

    return-void
.end method
