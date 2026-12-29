.class public final Lio/sentry/android/core/L0;
.super Landroid/app/AlertDialog;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Lio/sentry/protocol/w;

.field public c:Landroid/content/DialogInterface$OnDismissListener;

.field public final d:Lio/sentry/o2;

.field public e:Lio/sentry/android/core/G0;

.field public f:Lio/sentry/android/core/K0;

.field public g:Lio/sentry/android/core/T;

.field public h:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroid/app/AlertDialog;-><init>(Landroid/content/Context;I)V

    iput-boolean v0, p0, Lio/sentry/android/core/L0;->a:Z

    new-instance v1, Lio/sentry/o2;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object v2

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-boolean v0, v1, Lio/sentry/o2;->a:Z

    const/4 v3, 0x1

    iput-boolean v3, v1, Lio/sentry/o2;->b:Z

    iput-boolean v0, v1, Lio/sentry/o2;->c:Z

    iput-boolean v3, v1, Lio/sentry/o2;->d:Z

    iput-boolean v3, v1, Lio/sentry/o2;->e:Z

    iput-boolean v3, v1, Lio/sentry/o2;->f:Z

    iput-boolean v0, v1, Lio/sentry/o2;->g:Z

    iput-boolean v3, v1, Lio/sentry/o2;->h:Z

    iget-boolean v0, v2, Lio/sentry/o2;->a:Z

    iput-boolean v0, v1, Lio/sentry/o2;->a:Z

    iget-boolean v0, v2, Lio/sentry/o2;->b:Z

    iput-boolean v0, v1, Lio/sentry/o2;->b:Z

    iget-boolean v0, v2, Lio/sentry/o2;->c:Z

    iput-boolean v0, v1, Lio/sentry/o2;->c:Z

    iget-boolean v0, v2, Lio/sentry/o2;->d:Z

    iput-boolean v0, v1, Lio/sentry/o2;->d:Z

    iget-boolean v0, v2, Lio/sentry/o2;->e:Z

    iput-boolean v0, v1, Lio/sentry/o2;->e:Z

    iget-boolean v0, v2, Lio/sentry/o2;->f:Z

    iput-boolean v0, v1, Lio/sentry/o2;->f:Z

    iget-boolean v0, v2, Lio/sentry/o2;->g:Z

    iput-boolean v0, v1, Lio/sentry/o2;->g:Z

    iget-boolean v0, v2, Lio/sentry/o2;->h:Z

    iput-boolean v0, v1, Lio/sentry/o2;->h:Z

    iget-object v0, v2, Lio/sentry/o2;->i:Lio/sentry/n2;

    iput-object v0, v1, Lio/sentry/o2;->i:Lio/sentry/n2;

    iget-object v0, v2, Lio/sentry/o2;->j:Lio/sentry/util/h;

    iput-object v0, v1, Lio/sentry/o2;->j:Lio/sentry/util/h;

    iput-object v1, p0, Lio/sentry/android/core/L0;->d:Lio/sentry/o2;

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v0

    const-string v2, "UserFeedbackWidget"

    invoke-virtual {v0, v2}, Lio/sentry/r2;->a(Ljava/lang/String;)V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object v0

    iget-boolean v1, v1, Lio/sentry/o2;->g:Z

    if-eqz v1, :cond_2

    iget-object v0, v0, Lio/sentry/o2;->i:Lio/sentry/n2;

    invoke-interface {v0}, Lio/sentry/n2;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lio/sentry/android/core/L0;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/G0;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-direct {v1, v0}, Lio/sentry/android/core/G0;-><init>(Lio/sentry/ILogger;)V

    iput-object v1, p0, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iget-object v1, p0, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    new-instance v2, Lio/sentry/android/core/g;

    const/4 v3, 0x2

    invoke-direct {v2, v3, p0, v0}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v2}, Lio/sentry/android/core/G0;->c(Landroid/content/Context;Lio/sentry/android/core/E0;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object p1

    new-instance v1, Lio/sentry/android/core/K0;

    invoke-direct {v1, p0, v0}, Lio/sentry/android/core/K0;-><init>(Lio/sentry/android/core/L0;Ljava/lang/ref/WeakReference;)V

    iput-object v1, p0, Lio/sentry/android/core/L0;->f:Lio/sentry/android/core/K0;

    invoke-virtual {p1, v1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public static a(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    :goto_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_1

    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/app/Activity;

    return-object p0

    :cond_0
    check-cast p0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p0

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static b()Lio/sentry/android/core/FeedbackShakeIntegration;
    .locals 2

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/o2;->i:Lio/sentry/n2;

    instance-of v1, v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    if-eqz v1, :cond_0

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    invoke-super {p0, p1}, Landroid/app/AlertDialog;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d052e

    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setContentView(I)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_0

    const/high16 v0, 0x20000

    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    :cond_0
    iget-boolean p1, p0, Lio/sentry/android/core/L0;->a:Z

    invoke-virtual {p0, p1}, Lio/sentry/android/core/L0;->setCancelable(Z)V

    const p1, 0x7f0a02d9

    invoke-virtual {p0, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    const v0, 0x7f0a02d8

    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    const v1, 0x7f0a02dc

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/TextView;

    const v1, 0x7f0a02d6

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Landroid/widget/EditText;

    const v1, 0x7f0a02db

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/TextView;

    const v1, 0x7f0a02d5

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/EditText;

    const v1, 0x7f0a02da

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/TextView;

    const v1, 0x7f0a02d4

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroid/widget/EditText;

    const v1, 0x7f0a02d2

    invoke-virtual {p0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    const v2, 0x7f0a02d1

    invoke-virtual {p0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Landroid/widget/Button;

    const v2, 0x7f0a02d0

    invoke-virtual {p0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    new-instance v7, Lio/sentry/android/core/H0;

    move-object v12, v7

    iget-object v7, p0, Lio/sentry/android/core/L0;->d:Lio/sentry/o2;

    invoke-direct {v12, p0, v2, v7}, Lio/sentry/android/core/H0;-><init>(Lio/sentry/android/core/L0;Landroid/widget/Button;Lio/sentry/o2;)V

    invoke-virtual {v2, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-boolean v2, v7, Lio/sentry/o2;->f:Z

    const/4 v12, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_0
    iget-boolean v0, v7, Lio/sentry/o2;->b:Z

    const-string v2, " (Required)"

    if-nez v0, :cond_2

    iget-boolean v0, v7, Lio/sentry/o2;->a:Z

    if-nez v0, :cond_2

    invoke-virtual {v8, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v4, v12}, Landroid/view/View;->setVisibility(I)V

    const-string v0, "Name"

    invoke-virtual {v8, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "Your Name"

    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    iget-boolean v0, v7, Lio/sentry/o2;->a:Z

    if-eqz v0, :cond_3

    invoke-virtual {v8, v2}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    :cond_3
    :goto_1
    iget-boolean v0, v7, Lio/sentry/o2;->d:Z

    if-nez v0, :cond_4

    iget-boolean v0, v7, Lio/sentry/o2;->c:Z

    if-nez v0, :cond_4

    invoke-virtual {v9, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    :cond_4
    invoke-virtual {v9, v12}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v5, v12}, Landroid/view/View;->setVisibility(I)V

    const-string v0, "Email"

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "your.email@example.org"

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    iget-boolean v0, v7, Lio/sentry/o2;->c:Z

    if-eqz v0, :cond_5

    invoke-virtual {v9, v2}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    :cond_5
    :goto_2
    iget-boolean v0, v7, Lio/sentry/o2;->e:Z

    if-eqz v0, :cond_6

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->getScope()Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v0

    if-eqz v0, :cond_6

    iget-object v3, v0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, v0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    const-string v0, "Description"

    invoke-virtual {v10, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v10, v2}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    const-string v0, "What\'s the bug? What did you expect?"

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    const-string v0, "Report a Bug"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string p1, "Send Bug Report"

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v2, Lio/sentry/android/core/I0;

    move-object v3, p0

    invoke-direct/range {v2 .. v10}, Lio/sentry/android/core/I0;-><init>(Lio/sentry/android/core/L0;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lio/sentry/o2;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string p1, "Cancel"

    invoke-virtual {v11, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance p1, Lpv;

    const/16 v0, 0x16

    invoke-direct {p1, p0, v0}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v11, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, v3, Lio/sentry/android/core/L0;->c:Landroid/content/DialogInterface$OnDismissListener;

    invoke-virtual {p0, p1}, Lio/sentry/android/core/L0;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/app/Dialog;->onDetachedFromWindow()V

    invoke-static {}, Lio/sentry/android/core/L0;->b()Lio/sentry/android/core/FeedbackShakeIntegration;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lio/sentry/android/core/FeedbackShakeIntegration;->g(Lio/sentry/android/core/L0;)V

    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 6

    invoke-super {p0}, Landroid/app/Dialog;->onStart()V

    const v0, 0x7f0a02d4

    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-interface {v1}, Landroid/text/Editable;->clear()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    const v2, 0x7f0a02d0

    invoke-virtual {p0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v1, p0, Lio/sentry/android/core/L0;->h:Landroid/net/Uri;

    iget-object v1, p0, Lio/sentry/android/core/L0;->d:Lio/sentry/o2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "Add a screenshot"

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v3, v1, Lio/sentry/o2;->h:Z

    if-nez v3, :cond_0

    goto :goto_3

    :cond_0
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lio/sentry/android/core/L0;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v1, v1, Lio/sentry/o2;->j:Lio/sentry/util/h;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "androidx.activity.ComponentActivity"

    invoke-static {v0, v1}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia"

    invoke-static {v0, v1}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    :try_start_0
    new-instance v1, Lio/sentry/android/core/d;

    invoke-direct {v1, p0, v0, v2}, Lio/sentry/android/core/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3, v1}, Lio/sentry/android/core/T;->c(Landroid/app/Activity;Lio/sentry/android/core/d;)Lio/sentry/android/core/T;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/android/core/L0;->g:Lio/sentry/android/core/T;
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v1

    goto :goto_0

    :catch_0
    move-exception v1

    goto :goto_1

    :goto_0
    invoke-static {v1}, Lio/sentry/util/b;->u(Ljava/lang/Throwable;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to register the screenshot picker."

    invoke-interface {v3, v4, v5, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v5, "androidx.activity is too old for the screenshot picker."

    invoke-interface {v3, v4, v5, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_2
    iget-object v1, p0, Lio/sentry/android/core/L0;->g:Lio/sentry/android/core/T;

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_3

    :cond_2
    const/16 v1, 0x8

    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Feedback screenshot button won\'t be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v1, v2, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_3
    invoke-virtual {v0}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object v1

    invoke-static {}, Lio/sentry/android/core/L0;->b()Lio/sentry/android/core/FeedbackShakeIntegration;

    move-result-object v2

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lio/sentry/android/core/L0;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v3

    if-eqz v2, :cond_3

    if-eqz v3, :cond_3

    iget-object v4, v2, Lio/sentry/android/core/FeedbackShakeIntegration;->f:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v5, Lio/sentry/android/core/c0;

    invoke-direct {v5, v3, p0}, Lio/sentry/android/core/c0;-><init>(Landroid/app/Activity;Lio/sentry/android/core/L0;)V

    invoke-virtual {v4, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v2, Lio/sentry/android/core/FeedbackShakeIntegration;->b:Lio/sentry/android/core/G0;

    invoke-virtual {v2}, Lio/sentry/android/core/G0;->d()V

    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v1, v2}, Lio/sentry/A1;->C(Ljava/lang/Boolean;)Lio/sentry/protocol/w;

    invoke-virtual {v0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/A1;->p()Lio/sentry/protocol/w;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/L0;->b:Lio/sentry/protocol/w;

    return-void
.end method

.method public final onStop()V
    .locals 1

    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    iget-object v0, p0, Lio/sentry/android/core/L0;->g:Lio/sentry/android/core/T;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast v0, LR4;

    invoke-virtual {v0}, LR4;->b()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/L0;->g:Lio/sentry/android/core/T;

    :cond_0
    invoke-static {}, Lio/sentry/android/core/L0;->b()Lio/sentry/android/core/FeedbackShakeIntegration;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Lio/sentry/android/core/FeedbackShakeIntegration;->g(Lio/sentry/android/core/L0;)V

    :cond_1
    return-void
.end method

.method public final setCancelable(Z)V
    .locals 0

    invoke-super {p0, p1}, Landroid/app/Dialog;->setCancelable(Z)V

    iput-boolean p1, p0, Lio/sentry/android/core/L0;->a:Z

    return-void
.end method

.method public final setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/android/core/L0;->c:Landroid/content/DialogInterface$OnDismissListener;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Lio/sentry/android/core/L0;->c:Landroid/content/DialogInterface$OnDismissListener;

    invoke-super {p0, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    return-void
.end method

.method public final show()V
    .locals 4

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-interface {v0}, Lio/sentry/h0;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Lio/sentry/U2;->isEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0}, Landroid/app/Dialog;->show()V

    return-void

    :cond_1
    :goto_0
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    const-string v3, "Sentry is disabled. Feedback dialog won\'t be shown."

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
