.class public final LQa0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LVa0;

.field public final b:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final c:LP31;

.field public final d:LP31;

.field public e:Z


# direct methods
.method public constructor <init>(LVa0;Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQa0;->a:LVa0;

    iput-object p2, p0, LQa0;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    sget-object p1, LYL1;->a:LP31;

    new-instance p1, LP31;

    invoke-direct {p1}, LP31;-><init>()V

    iput-object p1, p0, LQa0;->c:LP31;

    new-instance p1, LP31;

    invoke-direct {p1}, LP31;-><init>()V

    iput-object p1, p0, LQa0;->d:LP31;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    iget-boolean v0, p0, LQa0;->e:Z

    if-nez v0, :cond_1

    new-instance v1, Lp8;

    const/4 v7, 0x0

    const/4 v8, 0x5

    const/4 v2, 0x0

    const-class v4, LQa0;

    const-string v5, "invalidateNodes"

    const-string v6, "invalidateNodes()V"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iget-object v0, v3, LQa0;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v0, v0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v0, v1}, LE31;->g(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LE31;->a(Ljava/lang/Object;)V

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, v3, LQa0;->e:Z

    return-void

    :cond_1
    move-object v3, p0

    return-void
.end method
