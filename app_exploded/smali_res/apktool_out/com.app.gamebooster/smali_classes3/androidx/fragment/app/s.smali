.class public final Landroidx/fragment/app/s;
.super Lcd0;
.source "SourceFile"

# interfaces
.implements LXd1;
.implements Loe1;
.implements Lfe1;
.implements Lge1;
.implements Luo2;
.implements LVd1;
.implements LT4;
.implements LHL1;
.implements Lqd0;
.implements LrZ0;


# instance fields
.field public final synthetic e:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-direct {p0, p1}, Lcd0;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentActivity;->onAttachFragment(Landroidx/fragment/app/o;)V

    return-void
.end method

.method public final addMenuProvider(LJZ0;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addMenuProvider(LJZ0;)V

    return-void
.end method

.method public final addOnConfigurationChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnConfigurationChangedListener(LBE;)V

    return-void
.end method

.method public final addOnMultiWindowModeChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnMultiWindowModeChangedListener(LBE;)V

    return-void
.end method

.method public final addOnPictureInPictureModeChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnPictureInPictureModeChangedListener(LBE;)V

    return-void
.end method

.method public final addOnTrimMemoryListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnTrimMemoryListener(LBE;)V

    return-void
.end method

.method public final b(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getActivityResultRegistry()LS4;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getActivityResultRegistry()LS4;

    move-result-object v0

    return-object v0
.end method

.method public final getLifecycle()LHN0;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    iget-object v0, v0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:LZN0;

    return-object v0
.end method

.method public final getOnBackPressedDispatcher()LUd1;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()LUd1;

    move-result-object v0

    return-object v0
.end method

.method public final getSavedStateRegistry()LEL1;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getSavedStateRegistry()LEL1;

    move-result-object v0

    return-object v0
.end method

.method public final getViewModelStore()Lto2;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getViewModelStore()Lto2;

    move-result-object v0

    return-object v0
.end method

.method public final removeMenuProvider(LJZ0;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeMenuProvider(LJZ0;)V

    return-void
.end method

.method public final removeOnConfigurationChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnConfigurationChangedListener(LBE;)V

    return-void
.end method

.method public final removeOnMultiWindowModeChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnMultiWindowModeChangedListener(LBE;)V

    return-void
.end method

.method public final removeOnPictureInPictureModeChangedListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnPictureInPictureModeChangedListener(LBE;)V

    return-void
.end method

.method public final removeOnTrimMemoryListener(LBE;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s;->e:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnTrimMemoryListener(LBE;)V

    return-void
.end method
