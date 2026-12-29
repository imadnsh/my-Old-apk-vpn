.class public Landroidx/fragment/app/FragmentActivity;
.super Landroidx/activity/ComponentActivity;
.source "SourceFile"

# interfaces
.implements LZ3;


# static fields
.field static final LIFECYCLE_TAG:Ljava/lang/String; = "android:support:lifecycle"


# instance fields
.field mCreated:Z

.field final mFragmentLifecycleRegistry:LZN0;

.field final mFragments:Lbd0;

.field mResumed:Z

.field mStopped:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 2
    new-instance v0, Landroidx/fragment/app/s;

    invoke-direct {v0, p0}, Landroidx/fragment/app/s;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    .line 3
    new-instance v1, Lbd0;

    invoke-direct {v1, v0}, Lbd0;-><init>(Landroidx/fragment/app/s;)V

    .line 4
    iput-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    .line 5
    new-instance v0, LZN0;

    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    .line 7
    iput-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    .line 8
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->e()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Landroidx/activity/ComponentActivity;-><init>(I)V

    .line 11
    new-instance p1, Landroidx/fragment/app/s;

    invoke-direct {p1, p0}, Landroidx/fragment/app/s;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    .line 12
    new-instance v0, Lbd0;

    invoke-direct {v0, p1}, Lbd0;-><init>(Landroidx/fragment/app/s;)V

    .line 13
    iput-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    .line 14
    new-instance p1, LZN0;

    const/4 v0, 0x1

    .line 15
    invoke-direct {p1, p0, v0}, LZN0;-><init>(LXN0;Z)V

    .line 16
    iput-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    .line 17
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->e()V

    return-void
.end method

.method public static f(Landroidx/fragment/app/x;)Z
    .locals 7

    sget-object v0, LFN0;->c:LFN0;

    iget-object p0, p0, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {p0}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/o;

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getHost()Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object v3

    invoke-static {v3}, Landroidx/fragment/app/FragmentActivity;->f(Landroidx/fragment/app/x;)Z

    move-result v3

    or-int/2addr v1, v3

    :cond_2
    iget-object v3, v2, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/C;

    const-string v4, "setCurrentState"

    const/4 v5, 0x1

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Landroidx/fragment/app/C;->b()V

    iget-object v3, v3, Landroidx/fragment/app/C;->e:LZN0;

    iget-object v3, v3, LZN0;->d:LFN0;

    sget-object v6, LFN0;->d:LFN0;

    invoke-virtual {v3, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v3

    if-ltz v3, :cond_3

    iget-object v1, v2, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/C;

    iget-object v1, v1, Landroidx/fragment/app/C;->e:LZN0;

    invoke-virtual {v1, v4}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, LZN0;->f(LFN0;)V

    move v1, v5

    :cond_3
    iget-object v3, v2, Landroidx/fragment/app/o;->mLifecycleRegistry:LZN0;

    iget-object v3, v3, LZN0;->d:LFN0;

    sget-object v6, LFN0;->d:LFN0;

    invoke-virtual {v3, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v3

    if-ltz v3, :cond_0

    iget-object v1, v2, Landroidx/fragment/app/o;->mLifecycleRegistry:LZN0;

    invoke-virtual {v1, v4}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, LZN0;->f(LFN0;)V

    move v1, v5

    goto :goto_0

    :cond_4
    return v1
.end method

.method public static safedk_ComponentActivity_startActivityForResult_e42adb0e2f1f6ab5a31f68e8cb5ca256(Landroidx/activity/ComponentActivity;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p0, "p0"    # Landroidx/activity/ComponentActivity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I
    .param p3, "p3"    # Landroid/os/Bundle;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static safedk_FragmentActivity_startActivityFromFragment_dcf4af1d9e5a02f1688849cf4a367b73(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p0, "p0"    # Landroidx/fragment/app/FragmentActivity;
    .param p1, "p1"    # Landroidx/fragment/app/o;
    .param p2, "p2"    # Landroid/content/Intent;
    .param p3, "p3"    # I
    .param p4, "p4"    # Landroid/os/Bundle;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/FragmentActivity;->startActivityFromFragment(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/fragment/app/FragmentActivity;->startActivityFromFragment(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p0, "p0"    # Landroidx/fragment/app/o;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I
    .param p3, "p3"    # Landroid/os/Bundle;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public final dispatchFragmentsOnCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    iget-object v0, v0, Landroidx/fragment/app/x;->f:Landroidx/fragment/app/u;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/u;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2

    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    invoke-virtual {p0, p4}, Landroidx/core/app/ComponentActivity;->shouldDumpInternalState([Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, "Local FragmentActivity "

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, " State:"

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "  "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "mCreated="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Landroidx/fragment/app/FragmentActivity;->mCreated:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mResumed="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Landroidx/fragment/app/FragmentActivity;->mResumed:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mStopped="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {p0}, LkQ0;->a(LXN0;)LoQ0;

    move-result-object v1

    invoke-virtual {v1, v0, p2, p3, p4}, LoQ0;->b(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/x;->v(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public final e()V
    .locals 3

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getSavedStateRegistry()LEL1;

    move-result-object v0

    new-instance v1, Landroidx/fragment/app/p;

    invoke-direct {v1, p0}, Landroidx/fragment/app/p;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    const-string v2, "android:support:lifecycle"

    invoke-virtual {v0, v2, v1}, LEL1;->c(Ljava/lang/String;LDL1;)V

    new-instance v0, Landroidx/fragment/app/q;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/fragment/app/q;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->addOnConfigurationChangedListener(LBE;)V

    new-instance v0, Landroidx/fragment/app/q;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Landroidx/fragment/app/q;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->addOnNewIntentListener(LBE;)V

    new-instance v0, Landroidx/fragment/app/r;

    invoke-direct {v0, p0}, Landroidx/fragment/app/r;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->addOnContextAvailableListener(LZd1;)V

    return-void
.end method

.method public getSupportFragmentManager()Landroidx/fragment/app/x;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    return-object v0
.end method

.method public getSupportLoaderManager()LkQ0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {p0}, LkQ0;->a(LXN0;)LoQ0;

    move-result-object v0

    return-object v0
.end method

.method public markFragmentsCreated()V
    .locals 2

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    sget-object v1, LFN0;->a:LFN0;

    invoke-static {v0}, Landroidx/fragment/app/FragmentActivity;->f(Landroidx/fragment/app/x;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    invoke-virtual {v0}, Lbd0;->a()V

    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public onAttachFragment(Landroidx/fragment/app/o;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v0, LEN0;->ON_CREATE:LEN0;

    invoke-virtual {p1, v0}, LZN0;->e(LEN0;)V

    iget-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object p1, p1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object p1, p1, Lcd0;->d:Lnd0;

    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/fragment/app/x;->H:Z

    iput-boolean v0, p1, Landroidx/fragment/app/x;->I:Z

    iget-object v1, p1, Landroidx/fragment/app/x;->O:Landroidx/fragment/app/y;

    iput-boolean v0, v1, Landroidx/fragment/app/y;->f:Z

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/fragment/app/x;->u(I)V

    return-void
.end method

.method public onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/fragment/app/FragmentActivity;->dispatchFragmentsOnCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->dispatchFragmentsOnCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 4
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    invoke-virtual {v0}, Landroidx/fragment/app/x;->l()V

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v1, LEN0;->ON_DESTROY:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    invoke-super {p0, p1, p2}, Landroidx/activity/ComponentActivity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 v0, 0x6

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object p1, p1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object p1, p1, Lcd0;->d:Lnd0;

    invoke-virtual {p1, p2}, Landroidx/fragment/app/x;->j(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public onPause()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mResumed:Z

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->u(I)V

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v1, LEN0;->ON_PAUSE:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public onPostResume()V
    .locals 0

    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->onResumeFragments()V

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    invoke-virtual {v0}, Lbd0;->a()V

    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void
.end method

.method public onResume()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    invoke-virtual {v0}, Lbd0;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mResumed:Z

    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v1, v1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v1, v1, Lcd0;->d:Lnd0;

    invoke-virtual {v1, v0}, Landroidx/fragment/app/x;->z(Z)Z

    return-void
.end method

.method public onResumeFragments()V
    .locals 3

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v1, LEN0;->ON_RESUME:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v0, v0, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v0, v0, Lcd0;->d:Lnd0;

    const/4 v1, 0x0

    iput-boolean v1, v0, Landroidx/fragment/app/x;->H:Z

    iput-boolean v1, v0, Landroidx/fragment/app/x;->I:Z

    iget-object v2, v0, Landroidx/fragment/app/x;->O:Landroidx/fragment/app/y;

    iput-boolean v1, v2, Landroidx/fragment/app/y;->f:Z

    const/4 v1, 0x7

    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->u(I)V

    return-void
.end method

.method public onStart()V
    .locals 4

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    invoke-virtual {v0}, Lbd0;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    iget-boolean v1, p0, Landroidx/fragment/app/FragmentActivity;->mCreated:Z

    const/4 v2, 0x1

    if-nez v1, :cond_0

    iput-boolean v2, p0, Landroidx/fragment/app/FragmentActivity;->mCreated:Z

    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v1, v1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v1, v1, Lcd0;->d:Lnd0;

    iput-boolean v0, v1, Landroidx/fragment/app/x;->H:Z

    iput-boolean v0, v1, Landroidx/fragment/app/x;->I:Z

    iget-object v3, v1, Landroidx/fragment/app/x;->O:Landroidx/fragment/app/y;

    iput-boolean v0, v3, Landroidx/fragment/app/y;->f:Z

    const/4 v3, 0x4

    invoke-virtual {v1, v3}, Landroidx/fragment/app/x;->u(I)V

    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v1, v1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v1, v1, Lcd0;->d:Lnd0;

    invoke-virtual {v1, v2}, Landroidx/fragment/app/x;->z(Z)Z

    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v2, LEN0;->ON_START:LEN0;

    invoke-virtual {v1, v2}, LZN0;->e(LEN0;)V

    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v1, v1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v1, v1, Lcd0;->d:Lnd0;

    iput-boolean v0, v1, Landroidx/fragment/app/x;->H:Z

    iput-boolean v0, v1, Landroidx/fragment/app/x;->I:Z

    iget-object v2, v1, Landroidx/fragment/app/x;->O:Landroidx/fragment/app/y;

    iput-boolean v0, v2, Landroidx/fragment/app/y;->f:Z

    const/4 v0, 0x5

    invoke-virtual {v1, v0}, Landroidx/fragment/app/x;->u(I)V

    return-void
.end method

.method public onStateNotSaved()V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    invoke-virtual {v0}, Lbd0;->a()V

    return-void
.end method

.method public onStop()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->markFragmentsCreated()V

    iget-object v1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Lbd0;

    iget-object v1, v1, Lbd0;->a:Landroidx/fragment/app/s;

    iget-object v1, v1, Lcd0;->d:Lnd0;

    iput-boolean v0, v1, Landroidx/fragment/app/x;->I:Z

    iget-object v2, v1, Landroidx/fragment/app/x;->O:Landroidx/fragment/app/y;

    iput-boolean v0, v2, Landroidx/fragment/app/y;->f:Z

    const/4 v0, 0x4

    invoke-virtual {v1, v0}, Landroidx/fragment/app/x;->u(I)V

    iget-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    sget-object v1, LEN0;->ON_STOP:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public setEnterSharedElementCallback(LlT1;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/app/Activity;->setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V

    return-void
.end method

.method public setExitSharedElementCallback(LlT1;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/app/Activity;->setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V

    return-void
.end method

.method public startActivityFromFragment(Landroidx/fragment/app/o;Landroid/content/Intent;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/fragment/app/FragmentActivity;->safedk_FragmentActivity_startActivityFromFragment_dcf4af1d9e5a02f1688849cf4a367b73(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startActivityFromFragment(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1

    const/4 v0, -0x1

    if-ne p3, v0, :cond_0

    .line 1
    invoke-static {p0, p2, v0, p4}, Landroidx/fragment/app/FragmentActivity;->safedk_ComponentActivity_startActivityForResult_e42adb0e2f1f6ab5a31f68e8cb5ca256(Landroidx/activity/ComponentActivity;Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void

    .line 2
    :cond_0
    invoke-static {p1, p2, p3, p4}, Landroidx/fragment/app/FragmentActivity;->safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startIntentSenderFromFragment(Landroidx/fragment/app/o;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, -0x1

    if-ne p3, v0, :cond_0

    move-object v1, p0

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    move v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    invoke-virtual/range {v1 .. v8}, Landroidx/activity/ComponentActivity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    return-void

    :cond_0
    invoke-virtual/range {p1 .. p8}, Landroidx/fragment/app/o;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    return-void
.end method

.method public supportFinishAfterTransition()V
    .locals 0

    invoke-virtual {p0}, Landroid/app/Activity;->finishAfterTransition()V

    return-void
.end method

.method public supportInvalidateOptionsMenu()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->invalidateMenu()V

    return-void
.end method

.method public supportPostponeEnterTransition()V
    .locals 0

    invoke-virtual {p0}, Landroid/app/Activity;->postponeEnterTransition()V

    return-void
.end method

.method public supportStartPostponedEnterTransition()V
    .locals 0

    invoke-virtual {p0}, Landroid/app/Activity;->startPostponedEnterTransition()V

    return-void
.end method

.method public final validateRequestPermissionsRequestCode(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method
