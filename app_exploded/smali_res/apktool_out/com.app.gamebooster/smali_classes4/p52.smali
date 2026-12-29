.class public final Lp52;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Lsd0;


# static fields
.field public static final synthetic p:[LqF0;


# instance fields
.field public final a:LS92;

.field public b:Ljava/lang/ref/WeakReference;

.field public c:Ls52;

.field public d:Ljava/lang/String;

.field public final e:Lo52;

.field public final f:Lo52;

.field public final g:Lo52;

.field public final h:Lo52;

.field public final i:Lo52;

.field public final j:Lo52;

.field public final k:Lo52;

.field public final l:Lo52;

.field public m:Z

.field public n:Z

.field public o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 12

    new-instance v0, LL31;

    const-class v1, Lp52;

    const-string v2, "tabTitle"

    const-string v3, "getTabTitle()Ljava/lang/String;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const-string v3, "badgeValue"

    const-string v5, "getBadgeValue()Ljava/lang/String;"

    invoke-static {v1, v3, v5, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v3

    const-string v5, "tabBarItemBadgeTextColor"

    const-string v6, "getTabBarItemBadgeTextColor()Ljava/lang/Integer;"

    invoke-static {v1, v5, v6, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v5

    const-string v6, "tabBarItemBadgeBackgroundColor"

    const-string v7, "getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;"

    invoke-static {v1, v6, v7, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v6

    const-string v7, "tabBarItemTestID"

    const-string v8, "getTabBarItemTestID()Ljava/lang/String;"

    invoke-static {v1, v7, v8, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v7

    const-string v8, "tabBarItemAccessibilityLabel"

    const-string v9, "getTabBarItemAccessibilityLabel()Ljava/lang/String;"

    invoke-static {v1, v8, v9, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v8

    const-string v9, "drawableIconResourceName"

    const-string v10, "getDrawableIconResourceName()Ljava/lang/String;"

    invoke-static {v1, v9, v10, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v9

    const-string v10, "icon"

    const-string v11, "getIcon()Landroid/graphics/drawable/Drawable;"

    invoke-static {v1, v10, v11, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v1

    const/16 v2, 0x8

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v3, v2, v0

    const/4 v0, 0x2

    aput-object v5, v2, v0

    const/4 v0, 0x3

    aput-object v6, v2, v0

    const/4 v0, 0x4

    aput-object v7, v2, v0

    const/4 v0, 0x5

    aput-object v8, v2, v0

    const/4 v0, 0x6

    aput-object v9, v2, v0

    const/4 v0, 0x7

    aput-object v1, v2, v0

    sput-object v2, Lp52;->p:[LqF0;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lp52;->a:LS92;

    new-instance p1, Ljava/lang/ref/WeakReference;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lp52;->b:Ljava/lang/ref/WeakReference;

    new-instance p1, Lo52;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->e:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->f:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->g:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x3

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->h:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x4

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->i:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x5

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->j:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x6

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->k:Lo52;

    new-instance p1, Lo52;

    const/4 v0, 0x7

    invoke-direct {p1, p0, v0}, Lo52;-><init>(Lp52;I)V

    iput-object p1, p0, Lp52;->l:Lo52;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lp52;->m:Z

    iput-boolean p1, p0, Lp52;->n:Z

    return-void
.end method

.method public static final a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    invoke-static {p2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, Lp52;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lq52;

    if-eqz p1, :cond_4

    check-cast p1, Lj52;

    iget-object p2, p1, Lj52;->i:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, -0x1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lt52;

    iget-object v1, v1, Lt52;->a:Lp52;

    if-ne v1, p0, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v1, 0x0

    if-eq v0, v2, :cond_2

    goto :goto_2

    :cond_2
    move-object p2, v1

    :goto_2
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    iget-object v0, p1, Lj52;->e:LMp;

    invoke-virtual {v0}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v0

    invoke-interface {v0, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v1

    :cond_3
    if-eqz v1, :cond_4

    iget-object p2, p1, Lj52;->m:LpI1;

    invoke-virtual {p2, v1, p0}, LpI1;->s(Landroid/view/MenuItem;Lp52;)V

    iget-object p1, p1, Lj52;->n:LPH1;

    invoke-virtual {p1, v1, p0}, LPH1;->l(Landroid/view/MenuItem;Lp52;)V

    :cond_4
    return-void
.end method


# virtual methods
.method public getAssociatedFragment()Landroidx/fragment/app/o;
    .locals 4

    iget-object v0, p0, Lp52;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq52;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast v0, Lj52;

    iget-object v0, v0, Lj52;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lt52;

    iget-object v3, v3, Lt52;->a:Lp52;

    if-ne v3, p0, :cond_0

    move-object v1, v2

    :cond_1
    check-cast v1, Lt52;

    :cond_2
    return-object v1
.end method

.method public final getBadgeValue()Ljava/lang/String;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->f:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getDrawableIconResourceName()Ljava/lang/String;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x6

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->k:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getEventEmitter$react_native_screens_release()Ls52;
    .locals 1

    iget-object v0, p0, Lp52;->c:Ls52;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "eventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getIcon()Landroid/graphics/drawable/Drawable;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x7

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->l:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, Lp52;->a:LS92;

    return-object v0
.end method

.method public final getShouldUseRepeatedTabSelectionPopToRootSpecialEffect()Z
    .locals 1

    iget-boolean v0, p0, Lp52;->n:Z

    return v0
.end method

.method public final getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect()Z
    .locals 1

    iget-boolean v0, p0, Lp52;->m:Z

    return v0
.end method

.method public final getTabBarItemAccessibilityLabel()Ljava/lang/String;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x5

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->j:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->h:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemBadgeTextColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x2

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->g:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemTestID()Ljava/lang/String;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->i:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getTabKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lp52;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final getTabTitle()Ljava/lang/String;
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->e:Lo52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "TabsScreen ["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "] attached to window"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setBadgeValue(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->f:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setDrawableIconResourceName(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x6

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->k:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setEventEmitter$react_native_screens_release(Ls52;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lp52;->c:Ls52;

    return-void
.end method

.method public final setFocusedTab(Z)V
    .locals 1

    iget-boolean v0, p0, Lp52;->o:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lp52;->o:Z

    iget-object p1, p0, Lp52;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lq52;

    if-eqz p1, :cond_0

    check-cast p1, Lj52;

    iget-object p1, p1, Lj52;->b:LsV0;

    invoke-virtual {p1}, LsV0;->a()V

    invoke-virtual {p1}, LsV0;->b()V

    :cond_0
    return-void
.end method

.method public final setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x7

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->l:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(Z)V
    .locals 0

    iput-boolean p1, p0, Lp52;->n:Z

    return-void
.end method

.method public final setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(Z)V
    .locals 0

    iput-boolean p1, p0, Lp52;->m:Z

    return-void
.end method

.method public final setTabBarItemAccessibilityLabel(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x5

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->j:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemBadgeBackgroundColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->h:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemBadgeTextColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x2

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->g:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTestID(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->i:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabKey(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    invoke-static {p1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    :cond_0
    iput-object p1, p0, Lp52;->d:Ljava/lang/String;

    return-void
.end method

.method public final setTabTitle(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lp52;->p:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lp52;->e:Lo52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabsScreenDelegate$react_native_screens_release(Lq52;)V
    .locals 1

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lp52;->b:Ljava/lang/ref/WeakReference;

    return-void
.end method
