.class public abstract LGf0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public final a:Landroidx/glance/appwidget/protobuf/e;

.field public b:Landroidx/glance/appwidget/protobuf/e;


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/protobuf/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGf0;->a:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/e;->f()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/e;->h()Landroidx/glance/appwidget/protobuf/e;

    move-result-object p1

    iput-object p1, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Default instance must be immutable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static d(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    sget-object v0, LXu1;->c:LXu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LXu1;->a(Ljava/lang/Class;)LnM1;

    move-result-object v0

    invoke-interface {v0, p0, p1}, LnM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/glance/appwidget/protobuf/e;
    .locals 2

    invoke-virtual {p0}, LGf0;->b()Landroidx/glance/appwidget/protobuf/e;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/e;->e(Landroidx/glance/appwidget/protobuf/e;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Landroidx/glance/appwidget/protobuf/UninitializedMessageException;

    invoke-direct {v0}, Landroidx/glance/appwidget/protobuf/UninitializedMessageException;-><init>()V

    throw v0
.end method

.method public final b()Landroidx/glance/appwidget/protobuf/e;
    .locals 3

    iget-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/e;->f()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    return-object v0

    :cond_0
    iget-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LXu1;->c:LXu1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, LXu1;->a(Ljava/lang/Class;)LnM1;

    move-result-object v1

    invoke-interface {v1, v0}, LnM1;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/e;->g()V

    iget-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    return-object v0
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/e;->f()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LGf0;->a:Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/e;->h()Landroidx/glance/appwidget/protobuf/e;

    move-result-object v0

    iget-object v1, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    invoke-static {v0, v1}, LGf0;->d(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    :cond_0
    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LGf0;->a:Landroidx/glance/appwidget/protobuf/e;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/e;->b(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGf0;

    invoke-virtual {p0}, LGf0;->b()Landroidx/glance/appwidget/protobuf/e;

    move-result-object v1

    iput-object v1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    return-object v0
.end method
