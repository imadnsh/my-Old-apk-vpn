.class public Lfo;
.super Landroidx/fragment/app/o;
.source "SourceFile"


# instance fields
.field public final a:Landroid/os/Handler;

.field public b:Lpo;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lfo;->a:Landroid/os/Handler;

    return-void
.end method

.method public static safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(Landroidx/fragment/app/o;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroidx/fragment/app/o;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public final dismiss()V
    .locals 6

    iget-object v0, p0, Lfo;->b:Lpo;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lpo;->j:Z

    invoke-virtual {p0}, Lfo;->i()V

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v0, v0, Lpo;->l:Z

    const/4 v2, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Landroidx/fragment/app/a;

    invoke-direct {v3, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    invoke-virtual {v3, p0}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    invoke-virtual {v3, v2, v2}, Landroidx/fragment/app/a;->h(ZZ)I

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1d

    if-eq v4, v5, :cond_1

    goto :goto_1

    :cond_1
    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v4, 0x7f030004

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v0

    array-length v4, v0

    :goto_0
    if-ge v1, v4, :cond_4

    aget-object v5, v0, v1

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    iget-object v0, p0, Lfo;->b:Lpo;

    iput-boolean v2, v0, Lpo;->m:Z

    new-instance v1, Leo;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Leo;-><init>(Lpo;I)V

    const-wide/16 v2, 0x258

    iget-object v0, p0, Lfo;->a:Landroid/os/Handler;

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    return-void
.end method

.method public final h(I)V
    .locals 4

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v0, v0, Lpo;->n:Z

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {p0}, Lfo;->k()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lfo;->b:Lpo;

    iput p1, v0, Lpo;->i:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object p1

    const/16 v0, 0xa

    invoke-static {v0, p1}, LYI;->m(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lfo;->n(ILjava/lang/CharSequence;)V

    :cond_1
    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->f:Lgz2;

    if-nez v0, :cond_2

    new-instance v0, Lgz2;

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lgz2;-><init>(IC)V

    iput-object v0, p1, Lpo;->f:Lgz2;

    :cond_2
    iget-object p1, p1, Lpo;->f:Lgz2;

    iget-object v0, p1, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    const/4 v1, 0x0

    const-string v2, "CancelSignalProvider"

    if-eqz v0, :cond_3

    :try_start_0
    invoke-static {v0}, Lqu;->a(Landroid/os/CancellationSignal;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v3, "Got NPE while canceling biometric authentication."

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    iput-object v1, p1, Lgz2;->b:Ljava/lang/Object;

    :cond_3
    iget-object v0, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-eqz v0, :cond_4

    :try_start_1
    invoke-virtual {v0}, Lpu;->a()V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    const-string v3, "Got NPE while canceling fingerprint authentication."

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    iput-object v1, p1, Lgz2;->c:Ljava/lang/Object;

    :cond_4
    :goto_2
    return-void
.end method

.method public final i()V
    .locals 3

    iget-object v0, p0, Lfo;->b:Lpo;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lpo;->j:Z

    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    const-string v1, "androidx.biometric.FingerprintDialogFragment"

    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v1

    check-cast v1, Lc80;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void

    :cond_0
    new-instance v2, Landroidx/fragment/app/a;

    invoke-direct {v2, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    invoke-virtual {v2, v1}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    const/4 v0, 0x1

    invoke-virtual {v2, v0, v0}, Landroidx/fragment/app/a;->h(ZZ)I

    :cond_1
    return-void
.end method

.method public final j()Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-gt v0, v1, :cond_0

    iget-object v0, p0, Lfo;->b:Lpo;

    invoke-virtual {v0}, Lpo;->a()I

    move-result v0

    invoke-static {v0}, LFB1;->m0(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final k()Z
    .locals 9

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x1

    const/16 v2, 0x1c

    if-lt v0, v2, :cond_9

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_6

    iget-object v5, p0, Lfo;->b:Lpo;

    iget-object v5, v5, Lpo;->d:LTs;

    if-eqz v5, :cond_6

    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    sget-object v6, Landroid/os/Build;->MODEL:Ljava/lang/String;

    if-eq v0, v2, :cond_0

    goto :goto_3

    :cond_0
    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v6, 0x7f030003

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v0

    array-length v6, v0

    move v7, v4

    :goto_0
    if-ge v7, v6, :cond_3

    aget-object v8, v0, v7

    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    goto :goto_4

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f030002

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    array-length v5, v3

    move v6, v4

    :goto_2
    if-ge v6, v5, :cond_6

    aget-object v7, v3, v6

    invoke-virtual {v0, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_6
    :goto_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ne v0, v2, :cond_8

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    if-eqz v2, :cond_7

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-static {v0}, Lbk1;->a(Landroid/content/pm/PackageManager;)Z

    move-result v0

    if-eqz v0, :cond_7

    return v4

    :cond_7
    return v1

    :cond_8
    return v4

    :cond_9
    :goto_4
    return v1
.end method

.method public final l()V
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "BiometricFragment"

    const-string v1, "Failed to check device credential. Client FragmentActivity not found."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {v0}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object v0

    if-nez v0, :cond_1

    const v0, 0x7f13010e

    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xc

    invoke-virtual {p0, v1, v0}, Lfo;->m(ILjava/lang/CharSequence;)V

    return-void

    :cond_1
    iget-object v1, p0, Lfo;->b:Lpo;

    iget-object v1, v1, Lpo;->c:Llo;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget-object v3, v1, Llo;->a:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_2
    move-object v3, v2

    :goto_0
    if-eqz v1, :cond_3

    iget-object v4, v1, Llo;->b:Ljava/lang/CharSequence;

    goto :goto_1

    :cond_3
    move-object v4, v2

    :goto_1
    if-eqz v1, :cond_4

    iget-object v2, v1, Llo;->c:Ljava/lang/CharSequence;

    :cond_4
    if-eqz v4, :cond_5

    goto :goto_2

    :cond_5
    move-object v4, v2

    :goto_2
    invoke-static {v0, v3, v4}, LYn;->a(Landroid/app/KeyguardManager;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_6

    const v0, 0x7f13010d

    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xe

    invoke-virtual {p0, v1, v0}, Lfo;->m(ILjava/lang/CharSequence;)V

    return-void

    :cond_6
    iget-object v1, p0, Lfo;->b:Lpo;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lpo;->l:Z

    invoke-virtual {p0}, Lfo;->k()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {p0}, Lfo;->i()V

    :cond_7
    const/high16 v1, 0x8080000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-static {p0, v0, v2}, Lfo;->safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(Landroidx/fragment/app/o;Landroid/content/Intent;I)V

    return-void
.end method

.method public final m(ILjava/lang/CharSequence;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lfo;->n(ILjava/lang/CharSequence;)V

    invoke-virtual {p0}, Lfo;->dismiss()V

    return-void
.end method

.method public final n(ILjava/lang/CharSequence;)V
    .locals 3

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v1, v0, Lpo;->l:Z

    const-string v2, "BiometricFragment"

    if-eqz v1, :cond_0

    const-string p1, "Error not sent to client. User is confirming their device credential."

    invoke-static {v2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-boolean v1, v0, Lpo;->k:Z

    if-nez v1, :cond_1

    const-string p1, "Error not sent to client. Client is not awaiting a result."

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    const/4 v1, 0x0

    iput-boolean v1, v0, Lpo;->k:Z

    iget-object v0, v0, Lpo;->a:Ljava/util/concurrent/Executor;

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance v0, Lco;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lco;-><init>(I)V

    :goto_0
    new-instance v1, LVn;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, LVn;-><init>(Lfo;ILjava/lang/CharSequence;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final o(Ljo;)V
    .locals 4

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v1, v0, Lpo;->k:Z

    if-nez v1, :cond_0

    const-string p1, "BiometricFragment"

    const-string v0, "Success not sent to client. Client is not awaiting a result."

    invoke-static {p1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, v0, Lpo;->k:Z

    iget-object v0, v0, Lpo;->a:Ljava/util/concurrent/Executor;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Lco;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lco;-><init>(I)V

    :goto_0
    new-instance v1, Lpf0;

    const/16 v2, 0x1a

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, p1, v2}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :goto_1
    invoke-virtual {p0}, Lfo;->dismiss()V

    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    const/4 p3, 0x1

    if-ne p1, p3, :cond_1

    iget-object p1, p0, Lfo;->b:Lpo;

    const/4 v0, 0x0

    iput-boolean v0, p1, Lpo;->l:Z

    const/4 p1, -0x1

    if-ne p2, p1, :cond_0

    new-instance p1, Ljo;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p3}, Ljo;-><init>(LTs;I)V

    invoke-virtual {p0, p1}, Lfo;->o(Ljo;)V

    return-void

    :cond_0
    const p1, 0x7f13010f

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0xa

    invoke-virtual {p0, p2, p1}, Lfo;->m(ILjava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Luo2;->getViewModelStore()Lto2;

    move-result-object v0

    invoke-interface {p1}, Lxj0;->getDefaultViewModelProviderFactory()Lro2;

    move-result-object v1

    invoke-interface {p1}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object p1

    const-string v2, "store"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "factory"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "defaultCreationExtras"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LRQ1;

    invoke-direct {v2, v0, v1, p1}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    const-class p1, Lpo;

    invoke-static {p1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-interface {p1}, LXD0;->h()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0, p1}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object p1

    check-cast p1, Lpo;

    iput-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->o:Lu31;

    if-nez v0, :cond_1

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->o:Lu31;

    :cond_1
    iget-object p1, p1, Lpo;->o:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->p:Lu31;

    if-nez v0, :cond_2

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->p:Lu31;

    :cond_2
    iget-object p1, p1, Lpo;->p:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->q:Lu31;

    if-nez v0, :cond_3

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->q:Lu31;

    :cond_3
    iget-object p1, p1, Lpo;->q:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->r:Lu31;

    if-nez v0, :cond_4

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->r:Lu31;

    :cond_4
    iget-object p1, p1, Lpo;->r:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->s:Lu31;

    if-nez v0, :cond_5

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->s:Lu31;

    :cond_5
    iget-object p1, p1, Lpo;->s:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->u:Lu31;

    if-nez v0, :cond_6

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->u:Lu31;

    :cond_6
    iget-object p1, p1, Lpo;->u:Lu31;

    new-instance v0, LXn;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LXn;-><init>(Lfo;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    return-void

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onStart()V
    .locals 4

    invoke-super {p0}, Landroidx/fragment/app/o;->onStart()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lfo;->b:Lpo;

    invoke-virtual {v0}, Lpo;->a()I

    move-result v0

    invoke-static {v0}, LFB1;->m0(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lfo;->b:Lpo;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lpo;->n:Z

    new-instance v1, Leo;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Leo;-><init>(Lpo;I)V

    const-wide/16 v2, 0xfa

    iget-object v0, p0, Lfo;->a:Landroid/os/Handler;

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public final onStop()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/o;->onStop()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-ge v0, v1, :cond_1

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v0, v0, Lpo;->l:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lfo;->h(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 2

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const p1, 0x7f1300ba

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    iget-object v0, p0, Lfo;->b:Lpo;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lpo;->d(I)V

    iget-object v0, p0, Lfo;->b:Lpo;

    invoke-virtual {v0, p1}, Lpo;->c(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final q()V
    .locals 13

    iget-object v0, p0, Lfo;->b:Lpo;

    iget-boolean v0, v0, Lpo;->j:Z

    if-nez v0, :cond_2e

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "BiometricFragment"

    if-nez v0, :cond_0

    const-string v0, "Not showing biometric prompt. Context is null."

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object v0, p0, Lfo;->b:Lpo;

    const/4 v2, 0x1

    iput-boolean v2, v0, Lpo;->j:Z

    iput-boolean v2, v0, Lpo;->k:Z

    invoke-virtual {p0}, Lfo;->k()Z

    move-result v0

    const/4 v3, 0x0

    const/16 v4, 0x1e

    const/4 v5, 0x0

    if-eqz v0, :cond_16

    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LB9;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/hardware/fingerprint/FingerprintManager;->isHardwareDetected()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {v6}, LB9;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/hardware/fingerprint/FingerprintManager;->hasEnrolledFingerprints()Z

    move-result v0

    if-eqz v0, :cond_1

    move v0, v5

    goto :goto_0

    :cond_1
    const/16 v0, 0xb

    goto :goto_0

    :cond_2
    const/16 v0, 0xc

    :goto_0
    if-eqz v0, :cond_3

    invoke-static {v0, v6}, LYI;->m(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lfo;->m(ILjava/lang/CharSequence;)V

    goto/16 :goto_11

    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_2e

    iget-object v0, p0, Lfo;->b:Lpo;

    iput-boolean v2, v0, Lpo;->t:Z

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1c

    if-eq v7, v8, :cond_4

    goto :goto_2

    :cond_4
    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f030006

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v7

    array-length v8, v7

    move v9, v5

    :goto_1
    if-ge v9, v8, :cond_7

    aget-object v10, v7, v9

    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_6

    goto :goto_3

    :cond_6
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_7
    :goto_2
    new-instance v0, LWn;

    const/4 v7, 0x1

    invoke-direct {v0, p0, v7}, LWn;-><init>(Lfo;I)V

    const-wide/16 v7, 0x1f4

    iget-object v9, p0, Lfo;->a:Landroid/os/Handler;

    invoke-virtual {v9, v0, v7, v8}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    new-instance v0, Lc80;

    invoke-direct {v0}, Lc80;-><init>()V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v7

    const-string v8, "androidx.biometric.FingerprintDialogFragment"

    invoke-virtual {v0, v7, v8}, Landroidx/fragment/app/i;->show(Landroidx/fragment/app/x;Ljava/lang/String;)V

    :goto_3
    iget-object v0, p0, Lfo;->b:Lpo;

    iput v5, v0, Lpo;->i:I

    iget-object v0, v0, Lpo;->d:LTs;

    if-nez v0, :cond_9

    :cond_8
    :goto_4
    move-object v0, v3

    goto :goto_5

    :cond_9
    iget-object v5, v0, LTs;->c:Ljava/lang/Object;

    check-cast v5, Ljavax/crypto/Cipher;

    if-eqz v5, :cond_a

    new-instance v0, LjU;

    invoke-direct {v0, v5}, LjU;-><init>(Ljavax/crypto/Cipher;)V

    goto :goto_5

    :cond_a
    iget-object v5, v0, LTs;->b:Ljava/lang/Object;

    check-cast v5, Ljava/security/Signature;

    if-eqz v5, :cond_b

    new-instance v0, LjU;

    invoke-direct {v0, v5}, LjU;-><init>(Ljava/security/Signature;)V

    goto :goto_5

    :cond_b
    iget-object v5, v0, LTs;->d:Ljava/lang/Object;

    check-cast v5, Ljavax/crypto/Mac;

    if-eqz v5, :cond_c

    new-instance v0, LjU;

    invoke-direct {v0, v5}, LjU;-><init>(Ljavax/crypto/Mac;)V

    goto :goto_5

    :cond_c
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v5, v4, :cond_8

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Landroid/security/identity/IdentityCredential;

    if-eqz v0, :cond_8

    const-string v0, "CryptoObjectUtils"

    const-string v4, "Identity credential is not supported by FingerprintManager."

    invoke-static {v0, v4}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :goto_5
    iget-object v4, p0, Lfo;->b:Lpo;

    iget-object v5, v4, Lpo;->f:Lgz2;

    if-nez v5, :cond_d

    new-instance v5, Lgz2;

    const/4 v7, 0x7

    const/4 v8, 0x0

    invoke-direct {v5, v7, v8}, Lgz2;-><init>(IC)V

    iput-object v5, v4, Lpo;->f:Lgz2;

    :cond_d
    iget-object v4, v4, Lpo;->f:Lgz2;

    iget-object v5, v4, Lgz2;->c:Ljava/lang/Object;

    check-cast v5, Lpu;

    if-nez v5, :cond_e

    new-instance v5, Lpu;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v5, v4, Lgz2;->c:Ljava/lang/Object;

    :cond_e
    iget-object v4, v4, Lgz2;->c:Ljava/lang/Object;

    check-cast v4, Lpu;

    iget-object v5, p0, Lfo;->b:Lpo;

    iget-object v7, v5, Lpo;->e:LHS;

    if-nez v7, :cond_f

    new-instance v7, LHS;

    new-instance v8, Lno;

    invoke-direct {v8, v5}, Lno;-><init>(Lpo;)V

    invoke-direct {v7, v8}, LHS;-><init>(Lno;)V

    iput-object v7, v5, Lpo;->e:LHS;

    :cond_f
    iget-object v5, v5, Lpo;->e:LHS;

    iget-object v7, v5, LHS;->b:Ljava/lang/Object;

    check-cast v7, Lsr2;

    if-nez v7, :cond_10

    new-instance v7, Lsr2;

    const/4 v8, 0x7

    invoke-direct {v7, v5, v8}, Lsr2;-><init>(Ljava/lang/Object;I)V

    iput-object v7, v5, LHS;->b:Ljava/lang/Object;

    :cond_10
    iget-object v5, v5, LHS;->b:Ljava/lang/Object;

    check-cast v5, Lsr2;

    if-eqz v4, :cond_11

    :try_start_0
    invoke-virtual {v4}, Lpu;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/os/CancellationSignal;

    move-object v9, v4

    goto :goto_6

    :catch_0
    move-exception v0

    goto :goto_9

    :cond_11
    move-object v9, v3

    :goto_6
    invoke-static {v6}, LB9;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    move-result-object v7

    if-eqz v7, :cond_2e

    if-nez v0, :cond_12

    goto :goto_7

    :cond_12
    iget-object v4, v0, LjU;->d:Ljava/lang/Object;

    check-cast v4, Ljavax/crypto/Mac;

    iget-object v8, v0, LjU;->b:Ljava/lang/Object;

    check-cast v8, Ljava/security/Signature;

    iget-object v0, v0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljavax/crypto/Cipher;

    if-eqz v0, :cond_14

    new-instance v3, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    invoke-direct {v3, v0}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;-><init>(Ljavax/crypto/Cipher;)V

    :cond_13
    :goto_7
    move-object v8, v3

    goto :goto_8

    :cond_14
    if-eqz v8, :cond_15

    new-instance v3, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    invoke-direct {v3, v8}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;-><init>(Ljava/security/Signature;)V

    goto :goto_7

    :cond_15
    if-eqz v4, :cond_13

    new-instance v3, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    invoke-direct {v3, v4}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;-><init>(Ljavax/crypto/Mac;)V

    goto :goto_7

    :goto_8
    new-instance v11, Ld80;

    invoke-direct {v11, v5}, Ld80;-><init>(Lsr2;)V

    const/4 v10, 0x0

    const/4 v12, 0x0

    invoke-virtual/range {v7 .. v12}, Landroid/hardware/fingerprint/FingerprintManager;->authenticate(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;Landroid/os/CancellationSignal;ILandroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;Landroid/os/Handler;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_11

    :goto_9
    const-string v3, "Got NPE while authenticating with fingerprint."

    invoke-static {v1, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-static {v2, v6}, LYI;->m(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v2, v0}, Lfo;->m(ILjava/lang/CharSequence;)V

    goto/16 :goto_11

    :cond_16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LZn;->d(Landroid/content/Context;)Landroid/hardware/biometrics/BiometricPrompt$Builder;

    move-result-object v0

    iget-object v6, p0, Lfo;->b:Lpo;

    iget-object v6, v6, Lpo;->c:Llo;

    if-eqz v6, :cond_17

    iget-object v7, v6, Llo;->a:Ljava/lang/CharSequence;

    goto :goto_a

    :cond_17
    move-object v7, v3

    :goto_a
    if-eqz v6, :cond_18

    iget-object v8, v6, Llo;->b:Ljava/lang/CharSequence;

    goto :goto_b

    :cond_18
    move-object v8, v3

    :goto_b
    if-eqz v6, :cond_19

    iget-object v6, v6, Llo;->c:Ljava/lang/CharSequence;

    goto :goto_c

    :cond_19
    move-object v6, v3

    :goto_c
    if-eqz v7, :cond_1a

    invoke-static {v0, v7}, LZn;->h(Landroid/hardware/biometrics/BiometricPrompt$Builder;Ljava/lang/CharSequence;)V

    :cond_1a
    if-eqz v8, :cond_1b

    invoke-static {v0, v8}, LZn;->g(Landroid/hardware/biometrics/BiometricPrompt$Builder;Ljava/lang/CharSequence;)V

    :cond_1b
    if-eqz v6, :cond_1c

    invoke-static {v0, v6}, LZn;->e(Landroid/hardware/biometrics/BiometricPrompt$Builder;Ljava/lang/CharSequence;)V

    :cond_1c
    iget-object v6, p0, Lfo;->b:Lpo;

    iget-object v7, v6, Lpo;->h:Ljava/lang/String;

    const-string v8, ""

    if-eqz v7, :cond_1d

    move-object v3, v7

    goto :goto_d

    :cond_1d
    iget-object v6, v6, Lpo;->c:Llo;

    if-eqz v6, :cond_1f

    iget-object v3, v6, Llo;->d:Ljava/lang/CharSequence;

    if-eqz v3, :cond_1e

    goto :goto_d

    :cond_1e
    move-object v3, v8

    :cond_1f
    :goto_d
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_22

    iget-object v6, p0, Lfo;->b:Lpo;

    iget-object v6, v6, Lpo;->a:Ljava/util/concurrent/Executor;

    if-eqz v6, :cond_20

    goto :goto_e

    :cond_20
    new-instance v6, Lco;

    const/4 v7, 0x1

    invoke-direct {v6, v7}, Lco;-><init>(I)V

    :goto_e
    iget-object v7, p0, Lfo;->b:Lpo;

    iget-object v9, v7, Lpo;->g:Loo;

    if-nez v9, :cond_21

    new-instance v9, Loo;

    invoke-direct {v9, v7}, Loo;-><init>(Lpo;)V

    iput-object v9, v7, Lpo;->g:Loo;

    :cond_21
    iget-object v7, v7, Lpo;->g:Loo;

    invoke-static {v0, v3, v6, v7}, LZn;->f(Landroid/hardware/biometrics/BiometricPrompt$Builder;Ljava/lang/CharSequence;Ljava/util/concurrent/Executor;Landroid/content/DialogInterface$OnClickListener;)V

    :cond_22
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1d

    if-lt v3, v6, :cond_25

    iget-object v7, p0, Lfo;->b:Lpo;

    iget-object v7, v7, Lpo;->c:Llo;

    if-eqz v7, :cond_23

    iget-boolean v7, v7, Llo;->e:Z

    if-eqz v7, :cond_24

    :cond_23
    move v5, v2

    :cond_24
    invoke-static {v0, v5}, Lao;->a(Landroid/hardware/biometrics/BiometricPrompt$Builder;Z)V

    :cond_25
    iget-object v5, p0, Lfo;->b:Lpo;

    invoke-virtual {v5}, Lpo;->a()I

    move-result v5

    if-lt v3, v4, :cond_26

    invoke-static {v0, v5}, Lbo;->a(Landroid/hardware/biometrics/BiometricPrompt$Builder;I)V

    goto :goto_f

    :cond_26
    if-lt v3, v6, :cond_27

    invoke-static {v5}, LFB1;->m0(I)Z

    move-result v3

    invoke-static {v0, v3}, Lao;->b(Landroid/hardware/biometrics/BiometricPrompt$Builder;Z)V

    :cond_27
    :goto_f
    invoke-static {v0}, LZn;->c(Landroid/hardware/biometrics/BiometricPrompt$Builder;)Landroid/hardware/biometrics/BiometricPrompt;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    iget-object v4, p0, Lfo;->b:Lpo;

    iget-object v4, v4, Lpo;->d:LTs;

    invoke-static {v4}, Lpe0;->k0(LTs;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object v4

    iget-object v5, p0, Lfo;->b:Lpo;

    iget-object v6, v5, Lpo;->f:Lgz2;

    if-nez v6, :cond_28

    new-instance v6, Lgz2;

    const/4 v7, 0x7

    const/4 v9, 0x0

    invoke-direct {v6, v7, v9}, Lgz2;-><init>(IC)V

    iput-object v6, v5, Lpo;->f:Lgz2;

    :cond_28
    iget-object v5, v5, Lpo;->f:Lgz2;

    iget-object v6, v5, Lgz2;->b:Ljava/lang/Object;

    check-cast v6, Landroid/os/CancellationSignal;

    if-nez v6, :cond_29

    invoke-static {}, Lqu;->b()Landroid/os/CancellationSignal;

    move-result-object v6

    iput-object v6, v5, Lgz2;->b:Ljava/lang/Object;

    :cond_29
    iget-object v5, v5, Lgz2;->b:Ljava/lang/Object;

    check-cast v5, Landroid/os/CancellationSignal;

    new-instance v6, Lco;

    const/4 v7, 0x0

    invoke-direct {v6, v7}, Lco;-><init>(I)V

    iget-object v7, p0, Lfo;->b:Lpo;

    iget-object v9, v7, Lpo;->e:LHS;

    if-nez v9, :cond_2a

    new-instance v9, LHS;

    new-instance v10, Lno;

    invoke-direct {v10, v7}, Lno;-><init>(Lpo;)V

    invoke-direct {v9, v10}, LHS;-><init>(Lno;)V

    iput-object v9, v7, Lpo;->e:LHS;

    :cond_2a
    iget-object v7, v7, Lpo;->e:LHS;

    iget-object v9, v7, LHS;->a:Ljava/lang/Object;

    check-cast v9, Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;

    if-nez v9, :cond_2b

    iget-object v9, v7, LHS;->c:Ljava/lang/Object;

    check-cast v9, Lno;

    invoke-static {v9}, Lfk;->a(Lhk;)Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;

    move-result-object v9

    iput-object v9, v7, LHS;->a:Ljava/lang/Object;

    :cond_2b
    iget-object v7, v7, LHS;->a:Ljava/lang/Object;

    check-cast v7, Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;

    if-nez v4, :cond_2c

    :try_start_1
    invoke-static {v0, v5, v6, v7}, LZn;->b(Landroid/hardware/biometrics/BiometricPrompt;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;)V

    goto :goto_11

    :catch_1
    move-exception v0

    goto :goto_10

    :cond_2c
    invoke-static {v0, v4, v5, v6, v7}, LZn;->a(Landroid/hardware/biometrics/BiometricPrompt;Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_11

    :goto_10
    const-string v4, "Got NPE while authenticating with biometric prompt."

    invoke-static {v1, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    if-eqz v3, :cond_2d

    const v0, 0x7f1300ba

    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    :cond_2d
    invoke-virtual {p0, v2, v8}, Lfo;->m(ILjava/lang/CharSequence;)V

    :cond_2e
    :goto_11
    return-void
.end method
