.class public final LvC;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LVm2;

.field public c:LzC;

.field public d:LAC;

.field public e:Landroidx/media3/common/util/Clock;

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LVm2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LvC;->a:Landroid/content/Context;

    iput-object p2, p0, LvC;->b:LVm2;

    sget-object p1, Landroidx/media3/common/util/Clock;->DEFAULT:Landroidx/media3/common/util/Clock;

    iput-object p1, p0, LvC;->e:Landroidx/media3/common/util/Clock;

    return-void
.end method
