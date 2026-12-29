.class public final LF9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqi0;


# static fields
.field public static f:Z = true


# instance fields
.field public final a:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final b:Ljava/lang/Object;

.field public c:LSn2;

.field public d:Z

.field public final e:LD9;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF9;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LF9;->b:Ljava/lang/Object;

    new-instance v0, LD9;

    invoke-direct {v0, p0}, LD9;-><init>(LF9;)V

    iput-object v0, p0, LF9;->e:LD9;

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-boolean v2, p0, LF9;->d:Z

    if-nez v2, :cond_0

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LF9;->d:Z

    :cond_0
    new-instance v0, LE9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LE9;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method


# virtual methods
.method public final a(Lri0;)V
    .locals 2

    iget-object v0, p0, LF9;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p1, Lri0;->s:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p1, Lri0;->s:Z

    invoke-virtual {p1}, Lri0;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b()Lri0;
    .locals 5

    iget-object v0, p0, LF9;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LF9;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_0

    invoke-static {v1}, Lb8;->b(Landroidx/compose/ui/platform/AndroidComposeView;)J

    :cond_0
    if-lt v2, v3, :cond_1

    new-instance v1, Lzi0;

    invoke-direct {v1}, Lzi0;-><init>()V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    sget-boolean v1, LF9;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    :try_start_1
    new-instance v1, Lxi0;

    iget-object v2, p0, LF9;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    new-instance v3, Lwu;

    invoke-direct {v3}, Lwu;-><init>()V

    new-instance v4, Lvu;

    invoke-direct {v4}, Lvu;-><init>()V

    invoke-direct {v1, v2, v3, v4}, Lxi0;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Lwu;Lvu;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    const/4 v1, 0x0

    :try_start_2
    sput-boolean v1, LF9;->f:Z

    new-instance v1, LBi0;

    iget-object v2, p0, LF9;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p0, v2}, LF9;->c(Landroidx/compose/ui/platform/AndroidComposeView;)LGW;

    move-result-object v2

    invoke-direct {v1, v2}, LBi0;-><init>(LGW;)V

    goto :goto_0

    :cond_2
    new-instance v1, LBi0;

    iget-object v2, p0, LF9;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p0, v2}, LF9;->c(Landroidx/compose/ui/platform/AndroidComposeView;)LGW;

    move-result-object v2

    invoke-direct {v1, v2}, LBi0;-><init>(LGW;)V

    :goto_0
    new-instance v2, Lri0;

    invoke-direct {v2, v1}, Lri0;-><init>(Lti0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-object v2

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final c(Landroidx/compose/ui/platform/AndroidComposeView;)LGW;
    .locals 3

    iget-object v0, p0, LF9;->c:LSn2;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LSn2;

    invoke-direct {v1, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    const v0, 0x7f0a01c9

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 v0, -0x1

    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->addView(Landroid/view/View;I)V

    iput-object v1, p0, LF9;->c:LSn2;

    return-object v1

    :cond_0
    return-object v0
.end method
