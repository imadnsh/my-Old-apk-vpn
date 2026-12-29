.class public final synthetic Lio/sentry/android/core/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/L0;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Landroid/widget/EditText;

.field public final synthetic e:Lio/sentry/o2;

.field public final synthetic f:Landroid/widget/TextView;

.field public final synthetic g:Landroid/widget/TextView;

.field public final synthetic h:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/L0;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lio/sentry/o2;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/I0;->a:Lio/sentry/android/core/L0;

    iput-object p2, p0, Lio/sentry/android/core/I0;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lio/sentry/android/core/I0;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lio/sentry/android/core/I0;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lio/sentry/android/core/I0;->e:Lio/sentry/o2;

    iput-object p6, p0, Lio/sentry/android/core/I0;->f:Landroid/widget/TextView;

    iput-object p7, p0, Lio/sentry/android/core/I0;->g:Landroid/widget/TextView;

    iput-object p8, p0, Lio/sentry/android/core/I0;->h:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    iget-object p1, p0, Lio/sentry/android/core/I0;->b:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/android/core/I0;->c:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lio/sentry/android/core/I0;->d:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    iget-object v6, p0, Lio/sentry/android/core/I0;->e:Lio/sentry/o2;

    if-eqz v5, :cond_0

    iget-boolean v5, v6, Lio/sentry/o2;->a:Z

    if-eqz v5, :cond_0

    iget-object v0, p0, Lio/sentry/android/core/I0;->f:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    return-void

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, v6, Lio/sentry/o2;->c:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lio/sentry/android/core/I0;->g:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    return-void

    :cond_1
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lio/sentry/android/core/I0;->h:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    return-void

    :cond_2
    new-instance p1, Lio/sentry/protocol/k;

    invoke-direct {p1, v4}, Lio/sentry/protocol/k;-><init>(Ljava/lang/String;)V

    iput-object v0, p1, Lio/sentry/protocol/k;->c:Ljava/lang/String;

    iput-object v2, p1, Lio/sentry/protocol/k;->b:Ljava/lang/String;

    iget-object v0, p0, Lio/sentry/android/core/I0;->a:Lio/sentry/android/core/L0;

    iget-object v1, v0, Lio/sentry/android/core/L0;->b:Lio/sentry/protocol/w;

    if-eqz v1, :cond_3

    iput-object v1, p1, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    :cond_3
    new-instance v1, Lio/sentry/L;

    invoke-direct {v1}, Lio/sentry/L;-><init>()V

    const-string v2, "screenshot."

    iget-object v3, v0, Lio/sentry/android/core/L0;->h:Landroid/net/Uri;

    if-nez v3, :cond_4

    goto :goto_2

    :cond_4
    :try_start_0
    invoke-virtual {v0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    invoke-virtual {v4, v3}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5

    goto :goto_0

    :cond_5
    const-string v5, "image/png"

    :goto_0
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v7

    invoke-virtual {v7, v5}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_6

    goto :goto_1

    :cond_6
    const-string v7, "png"

    :goto_1
    new-instance v8, Lio/sentry/a;

    new-instance v9, Ld9;

    const/16 v10, 0x15

    invoke-direct {v9, v10, v4, v3}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v8, v9, v2, v5}, Lio/sentry/a;-><init>(Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v1, Lio/sentry/L;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v2

    invoke-static {v2}, Lio/sentry/util/b;->u(Ljava/lang/Throwable;)V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v3

    invoke-interface {v3}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v3

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to attach image to feedback."

    invoke-interface {v3, v4, v5, v2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/h0;->A()Lio/sentry/Y;

    move-result-object v2

    invoke-interface {v2, p1, v1}, Lio/sentry/Y;->j(Lio/sentry/protocol/k;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {p1, v1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    invoke-virtual {v0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "Thank you for your report!"

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_3

    :cond_7
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_3
    invoke-virtual {v0}, Landroid/app/Dialog;->cancel()V

    return-void
.end method
