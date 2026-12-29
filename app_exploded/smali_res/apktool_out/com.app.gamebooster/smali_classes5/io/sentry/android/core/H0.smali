.class public final synthetic Lio/sentry/android/core/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/L0;

.field public final synthetic b:Landroid/widget/Button;

.field public final synthetic c:Lio/sentry/o2;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/L0;Landroid/widget/Button;Lio/sentry/o2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/H0;->a:Lio/sentry/android/core/L0;

    iput-object p2, p0, Lio/sentry/android/core/H0;->b:Landroid/widget/Button;

    iput-object p3, p0, Lio/sentry/android/core/H0;->c:Lio/sentry/o2;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    const-string p1, "Failed to launch the screenshot picker."

    iget-object v0, p0, Lio/sentry/android/core/H0;->a:Lio/sentry/android/core/L0;

    iget-object v1, v0, Lio/sentry/android/core/L0;->h:Landroid/net/Uri;

    if-nez v1, :cond_1

    iget-object v0, v0, Lio/sentry/android/core/L0;->g:Lio/sentry/android/core/T;

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, v0, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast v0, LR4;

    sget-object v1, LI4;->a:LI4;

    new-instance v2, LJn1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v1, v2, LJn1;->a:LJ4;

    invoke-virtual {v0, v2}, LR4;->a(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :goto_0
    invoke-static {v0}, Lio/sentry/util/b;->u(Ljava/lang/Throwable;)V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v1, v2, p1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_1
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v1, v2, p1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_2
    return-void

    :cond_1
    const/4 p1, 0x0

    iput-object p1, v0, Lio/sentry/android/core/L0;->h:Landroid/net/Uri;

    iget-object p1, p0, Lio/sentry/android/core/H0;->c:Lio/sentry/o2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "Add a screenshot"

    iget-object v0, p0, Lio/sentry/android/core/H0;->b:Landroid/widget/Button;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
