.class public abstract Luh0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[F

.field public static final b:[I

.field public static final c:[I

.field public static final d:La91;

.field public static e:Ljava/lang/Boolean;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    const/16 v0, 0x5b

    new-array v0, v0, [F

    sput-object v0, Luh0;->a:[F

    const/high16 v0, 0x1010000

    const v1, 0x7f0405d0

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, Luh0;->b:[I

    const v0, 0x7f0403cc

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Luh0;->c:[I

    new-instance v0, La91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Luh0;->d:La91;

    return-void
.end method

.method public static final A(Lwd;)Z
    .locals 6

    iget-object v0, p0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object p0, p0, Lwd;->a:Ljava/util/List;

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    move-object v2, p0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    iget-object v5, v4, Lvd;->a:Ljava/lang/Object;

    instance-of v5, v5, LLO0;

    if-eqz v5, :cond_0

    iget v5, v4, Lvd;->b:I

    iget v4, v4, Lvd;->c:I

    invoke-static {v1, v0, v5, v4}, Lxd;->b(IIII)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method public static final B(LZA0;ZLdB0;)LRU;
    .locals 9

    instance-of v0, p0, LnB0;

    if-eqz v0, :cond_0

    check-cast p0, LnB0;

    invoke-virtual {p0, p1, p2}, LnB0;->P(ZLdB0;)LRU;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p2}, LdB0;->i()Z

    move-result v0

    new-instance v1, LV;

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v2, 0x1

    const-class v4, LdB0;

    const-string v5, "invoke"

    const-string v6, "invoke(Ljava/lang/Throwable;)V"

    move-object v3, p2

    invoke-direct/range {v1 .. v8}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-interface {p0, v0, p1, v1}, LZA0;->D(ZZLV;)LRU;

    move-result-object p0

    return-object p0
.end method

.method public static final C(LHG;)Z
    .locals 1

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object p0

    check-cast p0, LZA0;

    if-eqz p0, :cond_0

    invoke-interface {p0}, LZA0;->isActive()Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final D(LXB;Lh11;)Lh11;
    .locals 2

    sget-object v0, Li3;->H:Li3;

    invoke-interface {p1, v0}, Lh11;->all(Lkotlin/jvm/functions/Function1;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    check-cast p0, LfC;

    const v0, 0x48ae8da7

    invoke-virtual {p0, v0}, LfC;->Z(I)V

    new-instance v0, Ln0;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Ln0;-><init>(Ljava/lang/Object;I)V

    sget-object v1, Le11;->a:Le11;

    invoke-interface {p1, v1, v0}, Lh11;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh11;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public static final E(LXB;Lh11;)Lh11;
    .locals 1

    check-cast p0, LfC;

    const v0, 0x1a365f2c

    invoke-virtual {p0, v0}, LfC;->Y(I)V

    invoke-static {p0, p1}, Luh0;->D(LXB;Lh11;)Lh11;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public static F(Ljg0;Lkg0;Z)LGw1;
    .locals 3

    const-string v0, "dataBuilder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LGw1;->d:Luq1;

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGw1;

    if-nez v0, :cond_0

    new-instance v0, LGw1;

    invoke-direct {v0}, Ld20;-><init>()V

    :cond_0
    iget-object v1, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v2

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v2, v1}, Ld20;->init(II)V

    iput-object p1, v0, LGw1;->a:Lkg0;

    iput-boolean p2, v0, LGw1;->c:Z

    iget-short p0, p0, Ljg0;->r:S

    iput-short p0, v0, LGw1;->b:S

    return-object v0
.end method

.method public static G(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 5

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v2, "MANUFACTURER"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toLowerCase(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v2, 0x10000000

    :try_start_0
    const-string/jumbo v3, "xiaomi"

    const/4 v4, 0x0

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_0

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.miui.powerkeeper"

    const-string v4, "com.miui.powerkeeper.ui.HiddenAppsConfigActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const-string v1, "package_name"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_0
    const-string v3, "oppo"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_7

    const-string v3, "realme"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_1

    goto/16 :goto_0

    :cond_1
    const-string v3, "vivo"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_2

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.vivo.permissionmanager"

    const-string v4, "com.vivo.permissionmanager.activity.PurviewTabActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const-string v1, "packagename"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    const-string v3, "huawei"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.huawei.systemmanager"

    const-string v4, "com.huawei.systemmanager.optimize.process.ProtectActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    goto :goto_1

    :cond_3
    const-string v3, "samsung"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-static {v0, p0}, Luh0;->H(Landroid/content/Intent;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_1

    :cond_4
    const-string v3, "oneplus"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_5

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.oneplus.security"

    const-string v4, "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    goto :goto_1

    :cond_5
    const-string v3, "asus"

    invoke-static {v1, v3, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.asus.mobilemanager"

    const-string v4, "com.asus.mobilemanager.powersaver.PowerSaverSettings"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    goto :goto_1

    :cond_6
    invoke-static {v0, p0}, Luh0;->H(Landroid/content/Intent;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_1

    :cond_7
    :goto_0
    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.coloros.safecenter"

    const-string v4, "com.coloros.safecenter.permission.startup.StartupAppListActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    :goto_1
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {p0, v0}, Luh0;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    invoke-static {v0, p0}, Luh0;->H(Landroid/content/Intent;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {p0, v0}, Luh0;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method

.method public static H(Landroid/content/Intent;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "package:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    return-void
.end method

.method public static final I(Ljb0;I)LjI;
    .locals 5

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_a

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 p0, 0x2

    if-eq v0, p0, :cond_1

    const/4 p0, 0x3

    if-ne v0, p0, :cond_0

    goto :goto_1

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    sget-object p0, LjI;->b:LjI;

    return-object p0

    :cond_2
    invoke-static {p0}, Laz0;->n(Ljb0;)Ljb0;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-static {v0, p1}, Luh0;->I(Ljb0;I)LjI;

    move-result-object v0

    sget-object v2, LjI;->a:LjI;

    if-ne v0, v2, :cond_3

    const/4 v0, 0x0

    :cond_3
    if-nez v0, :cond_8

    iget-boolean v0, p0, Ljb0;->c:Z

    if-nez v0, :cond_7

    iput-boolean v1, p0, Ljb0;->c:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljb0;->t0()LXa0;

    move-result-object v1

    new-instance v3, Lfu;

    invoke-direct {v3, p1}, Lfu;-><init>(I)V

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p1

    invoke-interface {p1}, LJj1;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object v4

    iget-object v1, v1, LXa0;->k:LEI0;

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object p1

    iget-boolean v1, v3, Lfu;->b:Z

    if-eqz v1, :cond_4

    sget-object p1, LZa0;->b:LZa0;

    sget-object p1, LjI;->b:LjI;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Ljb0;->c:Z

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_4
    if-eq v4, p1, :cond_6

    if-eqz p1, :cond_6

    :try_start_1
    sget-object p1, LZa0;->d:LZa0;

    sget-object v1, LZa0;->c:LZa0;

    if-ne p1, v1, :cond_5

    sget-object p1, LjI;->b:LjI;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v0, p0, Ljb0;->c:Z

    return-object p1

    :cond_5
    :try_start_2
    sget-object p1, LjI;->c:LjI;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iput-boolean v0, p0, Ljb0;->c:Z

    return-object p1

    :cond_6
    iput-boolean v0, p0, Ljb0;->c:Z

    return-object v2

    :goto_0
    iput-boolean v0, p0, Ljb0;->c:Z

    throw p1

    :cond_7
    return-object v2

    :cond_8
    return-object v0

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "ActiveParent with no focused child"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_a
    :goto_1
    sget-object p0, LjI;->a:LjI;

    return-object p0
.end method

.method public static final J(Ljb0;I)LjI;
    .locals 4

    iget-boolean v0, p0, Ljb0;->d:Z

    if-nez v0, :cond_3

    const/4 v0, 0x1

    iput-boolean v0, p0, Ljb0;->d:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljb0;->t0()LXa0;

    move-result-object v1

    new-instance v2, Lfu;

    invoke-direct {v2, p1}, Lfu;-><init>(I)V

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p1

    invoke-interface {p1}, LJj1;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object v3

    iget-object v1, v1, LXa0;->j:LEI0;

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object p1

    iget-boolean v1, v2, Lfu;->b:Z

    if-eqz v1, :cond_0

    sget-object p1, LZa0;->b:LZa0;

    sget-object p1, LjI;->b:LjI;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Ljb0;->d:Z

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    if-eq v3, p1, :cond_2

    if-eqz p1, :cond_2

    :try_start_1
    sget-object p1, LZa0;->d:LZa0;

    sget-object v1, LZa0;->c:LZa0;

    if-ne p1, v1, :cond_1

    sget-object p1, LjI;->b:LjI;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v0, p0, Ljb0;->d:Z

    return-object p1

    :cond_1
    :try_start_2
    sget-object p1, LjI;->c:LjI;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iput-boolean v0, p0, Ljb0;->d:Z

    return-object p1

    :cond_2
    iput-boolean v0, p0, Ljb0;->d:Z

    goto :goto_1

    :goto_0
    iput-boolean v0, p0, Ljb0;->d:Z

    throw p1

    :cond_3
    :goto_1
    sget-object p0, LjI;->a:LjI;

    return-object p0
.end method

.method public static final K(Ljb0;I)LjI;
    .locals 10

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_16

    const/4 v1, 0x1

    if-eq v0, v1, :cond_14

    const/4 v2, 0x2

    if-eq v0, v2, :cond_16

    const/4 v3, 0x3

    if-ne v0, v3, :cond_13

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitAncestors called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    :goto_0
    const/4 v4, 0x0

    if-eqz p0, :cond_b

    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v5, v5, LqN;->g:Ljava/lang/Object;

    check-cast v5, Lg11;

    invoke-virtual {v5}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_9

    :goto_1
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_8

    move-object v5, v0

    move-object v6, v4

    :goto_2
    if-eqz v5, :cond_8

    instance-of v7, v5, Ljb0;

    if-eqz v7, :cond_1

    goto :goto_5

    :cond_1
    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_7

    instance-of v7, v5, LLQ;

    if-eqz v7, :cond_7

    move-object v7, v5

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_3
    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit16 v9, v9, 0x400

    if-eqz v9, :cond_5

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v1, :cond_2

    move-object v5, v7

    goto :goto_4

    :cond_2
    if-nez v6, :cond_3

    new-instance v6, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {v6, v5}, LX31;->b(Ljava/lang/Object;)V

    move-object v5, v4

    :cond_4
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_3

    :cond_6
    if-ne v8, v1, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v5

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_9
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    if-eqz p0, :cond_a

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_a

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto :goto_0

    :cond_a
    move-object v0, v4

    goto :goto_0

    :cond_b
    move-object v5, v4

    :goto_5
    check-cast v5, Ljb0;

    if-nez v5, :cond_c

    sget-object p0, LjI;->a:LjI;

    return-object p0

    :cond_c
    invoke-virtual {v5}, Ljb0;->w0()Leb0;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_12

    if-eq p0, v1, :cond_11

    if-eq p0, v2, :cond_10

    if-ne p0, v3, :cond_f

    invoke-static {v5, p1}, Luh0;->K(Ljb0;I)LjI;

    move-result-object p0

    sget-object v0, LjI;->a:LjI;

    if-ne p0, v0, :cond_d

    goto :goto_6

    :cond_d
    move-object v4, p0

    :goto_6
    if-nez v4, :cond_e

    invoke-static {v5, p1}, Luh0;->J(Ljb0;I)LjI;

    move-result-object p0

    return-object p0

    :cond_e
    return-object v4

    :cond_f
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_10
    sget-object p0, LjI;->b:LjI;

    return-object p0

    :cond_11
    invoke-static {v5, p1}, Luh0;->K(Ljb0;I)LjI;

    move-result-object p0

    return-object p0

    :cond_12
    invoke-static {v5, p1}, Luh0;->J(Ljb0;I)LjI;

    move-result-object p0

    return-object p0

    :cond_13
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_14
    invoke-static {p0}, Laz0;->n(Ljb0;)Ljb0;

    move-result-object p0

    if-eqz p0, :cond_15

    invoke-static {p0, p1}, Luh0;->I(Ljb0;I)LjI;

    move-result-object p0

    return-object p0

    :cond_15
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "ActiveParent with no focused child"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_16
    sget-object p0, LjI;->a:LjI;

    return-object p0
.end method

.method public static final L(Ljb0;)Z
    .locals 18

    move-object/from16 v0, p0

    invoke-static {v0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getFocusOwner()LTa0;

    move-result-object v1

    check-cast v1, LVa0;

    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v2

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v3

    const/4 v4, 0x1

    if-ne v2, v0, :cond_0

    invoke-virtual {v0, v3, v3}, Ljb0;->s0(Leb0;Leb0;)V

    return v4

    :cond_0
    const/4 v5, 0x0

    if-eqz v2, :cond_1

    iget-boolean v6, v2, Ljb0;->a:Z

    if-nez v6, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v6, v0, Ljb0;->a:Z

    if-nez v6, :cond_2

    invoke-static {v0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v6

    invoke-interface {v6}, LJj1;->getFocusOwner()LTa0;

    move-result-object v6

    check-cast v6, LVa0;

    iget-object v6, v6, LVa0;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v6}, Landroidx/compose/ui/platform/AndroidComposeView;->C()Z

    move-result v6

    if-nez v6, :cond_2

    move/from16 v16, v5

    goto/16 :goto_16

    :cond_2
    :goto_0
    const-string v6, "visitAncestors called on an unattached node"

    const/16 v7, 0x10

    if-eqz v2, :cond_e

    new-instance v9, LX31;

    new-array v10, v7, [Ljb0;

    invoke-direct {v9, v10}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v10

    invoke-virtual {v10}, Lg11;->isAttached()Z

    move-result v10

    if-nez v10, :cond_3

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :cond_3
    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v10

    invoke-virtual {v10}, Lg11;->getParent$ui()Lg11;

    move-result-object v10

    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v11

    :goto_1
    if-eqz v11, :cond_f

    iget-object v12, v11, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v12, v12, LqN;->g:Ljava/lang/Object;

    check-cast v12, Lg11;

    invoke-virtual {v12}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v12

    and-int/lit16 v12, v12, 0x400

    if-eqz v12, :cond_c

    :goto_2
    if-eqz v10, :cond_c

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/lit16 v12, v12, 0x400

    if-eqz v12, :cond_b

    move-object v12, v10

    const/4 v13, 0x0

    :goto_3
    if-eqz v12, :cond_b

    instance-of v14, v12, Ljb0;

    if-eqz v14, :cond_4

    check-cast v12, Ljb0;

    invoke-virtual {v9, v12}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_6

    :cond_4
    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/lit16 v14, v14, 0x400

    if-eqz v14, :cond_a

    instance-of v14, v12, LLQ;

    if-eqz v14, :cond_a

    move-object v14, v12

    check-cast v14, LLQ;

    iget-object v14, v14, LLQ;->b:Lg11;

    move v15, v5

    :goto_4
    if-eqz v14, :cond_9

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_8

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v4, :cond_5

    move-object v12, v14

    goto :goto_5

    :cond_5
    if-nez v13, :cond_6

    new-instance v13, LX31;

    new-array v8, v7, [Lg11;

    invoke-direct {v13, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v12, :cond_7

    invoke-virtual {v13, v12}, LX31;->b(Ljava/lang/Object;)V

    const/4 v12, 0x0

    :cond_7
    invoke-virtual {v13, v14}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_5
    invoke-virtual {v14}, Lg11;->getChild$ui()Lg11;

    move-result-object v14

    goto :goto_4

    :cond_9
    if-ne v15, v4, :cond_a

    goto :goto_3

    :cond_a
    :goto_6
    invoke-static {v13}, LIK1;->M(LX31;)Lg11;

    move-result-object v12

    goto :goto_3

    :cond_b
    invoke-virtual {v10}, Lg11;->getParent$ui()Lg11;

    move-result-object v10

    goto :goto_2

    :cond_c
    invoke-virtual {v11}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v11

    if-eqz v11, :cond_d

    iget-object v8, v11, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v8, :cond_d

    iget-object v8, v8, LqN;->f:Ljava/lang/Object;

    check-cast v8, Lw52;

    move-object v10, v8

    goto :goto_1

    :cond_d
    const/4 v10, 0x0

    goto :goto_1

    :cond_e
    const/4 v9, 0x0

    :cond_f
    new-array v8, v7, [Ljb0;

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v10

    invoke-virtual {v10}, Lg11;->isAttached()Z

    move-result v10

    if-nez v10, :cond_10

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :cond_10
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v6

    invoke-virtual {v6}, Lg11;->getParent$ui()Lg11;

    move-result-object v6

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v10

    move v11, v4

    move v12, v5

    :goto_7
    if-eqz v10, :cond_20

    iget-object v13, v10, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v13, v13, LqN;->g:Ljava/lang/Object;

    check-cast v13, Lg11;

    invoke-virtual {v13}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v13

    and-int/lit16 v13, v13, 0x400

    if-eqz v13, :cond_1e

    :goto_8
    if-eqz v6, :cond_1e

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/lit16 v13, v13, 0x400

    if-eqz v13, :cond_1d

    move-object v13, v6

    const/4 v14, 0x0

    :goto_9
    if-eqz v13, :cond_1d

    instance-of v15, v13, Ljb0;

    if-eqz v15, :cond_16

    check-cast v13, Ljb0;

    if-eqz v9, :cond_11

    invoke-virtual {v9, v13}, LX31;->k(Ljava/lang/Object;)Z

    move-result v15

    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    goto :goto_a

    :cond_11
    const/4 v15, 0x0

    :goto_a
    if-eqz v15, :cond_12

    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    if-nez v15, :cond_14

    :cond_12
    add-int/lit8 v15, v12, 0x1

    array-length v7, v8

    if-ge v7, v15, :cond_13

    array-length v7, v8

    mul-int/lit8 v4, v7, 0x2

    invoke-static {v15, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    new-array v4, v4, [Ljava/lang/Object;

    invoke-static {v8, v5, v4, v5, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v8, v4

    :cond_13
    aput-object v13, v8, v12

    move v12, v15

    :cond_14
    if-ne v13, v2, :cond_15

    move v11, v5

    :cond_15
    const/16 v15, 0x10

    goto :goto_f

    :cond_16
    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_15

    instance-of v4, v13, LLQ;

    if-eqz v4, :cond_15

    move-object v4, v13

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    move v7, v5

    :goto_b
    if-eqz v4, :cond_1b

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v15

    and-int/lit16 v15, v15, 0x400

    if-eqz v15, :cond_17

    add-int/lit8 v7, v7, 0x1

    const/4 v15, 0x1

    if-ne v7, v15, :cond_18

    move-object v13, v4

    :cond_17
    const/16 v15, 0x10

    goto :goto_d

    :cond_18
    if-nez v14, :cond_19

    new-instance v14, LX31;

    const/16 v15, 0x10

    new-array v5, v15, [Lg11;

    invoke-direct {v14, v5}, LX31;-><init>([Ljava/lang/Object;)V

    goto :goto_c

    :cond_19
    const/16 v15, 0x10

    :goto_c
    if-eqz v13, :cond_1a

    invoke-virtual {v14, v13}, LX31;->b(Ljava/lang/Object;)V

    const/4 v13, 0x0

    :cond_1a
    invoke-virtual {v14, v4}, LX31;->b(Ljava/lang/Object;)V

    :goto_d
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    const/4 v5, 0x0

    goto :goto_b

    :cond_1b
    const/4 v4, 0x1

    const/16 v15, 0x10

    if-ne v7, v4, :cond_1c

    move v7, v15

    :goto_e
    const/4 v5, 0x0

    goto/16 :goto_9

    :cond_1c
    :goto_f
    invoke-static {v14}, LIK1;->M(LX31;)Lg11;

    move-result-object v13

    move v7, v15

    const/4 v4, 0x1

    goto :goto_e

    :cond_1d
    move v15, v7

    invoke-virtual {v6}, Lg11;->getParent$ui()Lg11;

    move-result-object v6

    move v7, v15

    const/4 v4, 0x1

    const/4 v5, 0x0

    goto/16 :goto_8

    :cond_1e
    move v15, v7

    invoke-virtual {v10}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v10

    if-eqz v10, :cond_1f

    iget-object v4, v10, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v4, :cond_1f

    iget-object v4, v4, LqN;->f:Ljava/lang/Object;

    check-cast v4, Lw52;

    move-object v6, v4

    goto :goto_10

    :cond_1f
    const/4 v6, 0x0

    :goto_10
    move v7, v15

    const/4 v4, 0x1

    const/4 v5, 0x0

    goto/16 :goto_7

    :cond_20
    if-eqz v11, :cond_21

    if-eqz v2, :cond_21

    const/4 v4, 0x0

    invoke-static {v2, v4}, Luh0;->l(Ljb0;Z)Z

    move-result v5

    if-nez v5, :cond_21

    :goto_11
    const/16 v16, 0x0

    goto/16 :goto_16

    :cond_21
    new-instance v4, Lma;

    const/16 v5, 0x9

    invoke-direct {v4, v0, v5}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v4}, Lpe0;->I(Lg11;Lte0;)V

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_24

    const/4 v15, 0x1

    if-eq v4, v15, :cond_23

    const/4 v5, 0x2

    if-eq v4, v5, :cond_24

    const/4 v5, 0x3

    if-ne v4, v5, :cond_22

    goto :goto_12

    :cond_22
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_23
    :goto_12
    invoke-static {v0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v4

    invoke-interface {v4}, LJj1;->getFocusOwner()LTa0;

    move-result-object v4

    check-cast v4, LVa0;

    invoke-virtual {v4, v0}, LVa0;->i(Ljb0;)V

    :cond_24
    if-eqz v11, :cond_25

    if-eqz v2, :cond_25

    sget-object v4, Leb0;->a:Leb0;

    sget-object v5, Leb0;->c:Leb0;

    invoke-virtual {v2, v4, v5}, Ljb0;->s0(Leb0;Leb0;)V

    :cond_25
    if-eqz v9, :cond_27

    iget v4, v9, LX31;->c:I

    const/16 v17, 0x1

    add-int/lit8 v4, v4, -0x1

    iget-object v5, v9, LX31;->a:[Ljava/lang/Object;

    array-length v6, v5

    if-ge v4, v6, :cond_27

    :goto_13
    if-ltz v4, :cond_27

    aget-object v6, v5, v4

    check-cast v6, Ljb0;

    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v7

    if-eq v7, v0, :cond_26

    goto :goto_11

    :cond_26
    sget-object v7, Leb0;->b:Leb0;

    sget-object v9, Leb0;->c:Leb0;

    invoke-virtual {v6, v7, v9}, Ljb0;->s0(Leb0;Leb0;)V

    add-int/lit8 v4, v4, -0x1

    goto :goto_13

    :cond_27
    const/16 v17, 0x1

    add-int/lit8 v12, v12, -0x1

    array-length v4, v8

    if-ge v12, v4, :cond_2a

    :goto_14
    if-ltz v12, :cond_2a

    aget-object v4, v8, v12

    check-cast v4, Ljb0;

    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v5

    if-eq v5, v0, :cond_28

    goto :goto_11

    :cond_28
    if-ne v4, v2, :cond_29

    sget-object v5, Leb0;->a:Leb0;

    goto :goto_15

    :cond_29
    sget-object v5, Leb0;->c:Leb0;

    :goto_15
    sget-object v6, Leb0;->b:Leb0;

    invoke-virtual {v4, v5, v6}, Ljb0;->s0(Leb0;Leb0;)V

    add-int/lit8 v12, v12, -0x1

    goto :goto_14

    :cond_2a
    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eq v2, v0, :cond_2b

    goto/16 :goto_11

    :cond_2b
    sget-object v2, Leb0;->a:Leb0;

    invoke-virtual {v0, v3, v2}, Ljb0;->s0(Leb0;Leb0;)V

    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v1

    if-eq v1, v0, :cond_2c

    goto/16 :goto_11

    :goto_16
    return v16

    :cond_2c
    const/16 v17, 0x1

    return v17
.end method

.method public static M(Ljava/io/InputStream;)Lvr;
    .locals 3

    new-instance v0, Ljava/io/DataInputStream;

    invoke-direct {v0, p0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    new-instance p0, LBx0;

    const/4 v1, 0x1

    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    move-result v2

    invoke-direct {p0, v1, v2, v1}, Lzx0;-><init>(III)V

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Lzx0;->a()LAx0;

    move-result-object p0

    :goto_0
    iget-boolean v2, p0, LAx0;->c:Z

    if-eqz v2, :cond_0

    invoke-virtual {p0}, LAx0;->nextInt()I

    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ltz;->t1(Ljava/util/ArrayList;)[I

    move-result-object p0

    array-length v0, p0

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object p0

    new-instance v0, Lvr;

    invoke-direct {v0, p0}, Lvr;-><init>([I)V

    return-object v0
.end method

.method public static final N(LXB;)LHN1;
    .locals 4

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    move-object v2, p0

    check-cast v2, LfC;

    invoke-virtual {v2, v0}, LfC;->d(I)Z

    move-result v2

    check-cast p0, LfC;

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_0

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_1

    :cond_0
    new-instance v3, LR71;

    const/16 v2, 0x15

    invoke-direct {v3, v2}, LR71;-><init>(I)V

    invoke-virtual {p0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Lte0;

    sget-object v2, LHN1;->j:LPH1;

    invoke-static {v1, v2, v3, p0, v0}, LC90;->W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LHN1;

    return-object p0
.end method

.method public static P(I)I
    .locals 4

    int-to-long v0, p0

    const-wide/32 v2, -0x3361d2af

    mul-long/2addr v0, v2

    long-to-int p0, v0

    const/16 v0, 0xf

    invoke-static {p0, v0}, Ljava/lang/Integer;->rotateLeft(II)I

    move-result p0

    int-to-long v0, p0

    const-wide/32 v2, 0x1b873593

    mul-long/2addr v0, v2

    long-to-int p0, v0

    return p0
.end method

.method public static Q(Ljava/lang/Object;)I
    .locals 0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    :goto_0
    invoke-static {p0}, Luh0;->P(I)I

    move-result p0

    return p0
.end method

.method public static R(Ljava/lang/String;)Z
    .locals 0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final S(Ljava/lang/Object;)V
    .locals 1

    instance-of v0, p0, LiI1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    check-cast p0, LiI1;

    iget-object p0, p0, LiI1;->a:Ljava/lang/Throwable;

    throw p0
.end method

.method public static final T(I)Landroid/graphics/BlendMode;
    .locals 1

    if-nez p0, :cond_0

    invoke-static {}, LE2;->b()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    invoke-static {}, LE2;->s()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    invoke-static {}, LE2;->m()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_2
    const/4 v0, 0x3

    if-ne p0, v0, :cond_3

    invoke-static {}, LE2;->l()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_3
    const/4 v0, 0x4

    if-ne p0, v0, :cond_4

    invoke-static {}, LE2;->n()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_4
    const/4 v0, 0x5

    if-ne p0, v0, :cond_5

    invoke-static {}, LE2;->o()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_5
    const/4 v0, 0x6

    if-ne p0, v0, :cond_6

    invoke-static {}, LE2;->p()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_6
    const/4 v0, 0x7

    if-ne p0, v0, :cond_7

    invoke-static {}, LE2;->q()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_7
    const/16 v0, 0x8

    if-ne p0, v0, :cond_8

    invoke-static {}, LE2;->r()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_8
    const/16 v0, 0x9

    if-ne p0, v0, :cond_9

    invoke-static {}, LE2;->u()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_9
    const/16 v0, 0xa

    if-ne p0, v0, :cond_a

    invoke-static {}, LE2;->j()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_a
    const/16 v0, 0xb

    if-ne p0, v0, :cond_b

    invoke-static {}, LE2;->v()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_b
    const/16 v0, 0xc

    if-ne p0, v0, :cond_c

    invoke-static {}, Lb8;->c()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_c
    const/16 v0, 0xd

    if-ne p0, v0, :cond_d

    invoke-static {}, Lb8;->w()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_d
    const/16 v0, 0xe

    if-ne p0, v0, :cond_e

    invoke-static {}, Lb8;->z()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_e
    const/16 v0, 0xf

    if-ne p0, v0, :cond_f

    invoke-static {}, Lb8;->A()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_f
    const/16 v0, 0x10

    if-ne p0, v0, :cond_10

    invoke-static {}, Lb8;->B()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_10
    const/16 v0, 0x11

    if-ne p0, v0, :cond_11

    invoke-static {}, Lb8;->C()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_11
    const/16 v0, 0x12

    if-ne p0, v0, :cond_12

    invoke-static {}, Lb8;->D()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_12
    const/16 v0, 0x13

    if-ne p0, v0, :cond_13

    invoke-static {}, LE2;->g()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_13
    const/16 v0, 0x14

    if-ne p0, v0, :cond_14

    invoke-static {}, LE2;->w()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_14
    const/16 v0, 0x15

    if-ne p0, v0, :cond_15

    invoke-static {}, LE2;->y()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_15
    const/16 v0, 0x16

    if-ne p0, v0, :cond_16

    invoke-static {}, LE2;->z()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_16
    const/16 v0, 0x17

    if-ne p0, v0, :cond_17

    invoke-static {}, LE2;->A()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_17
    const/16 v0, 0x18

    if-ne p0, v0, :cond_18

    invoke-static {}, LE2;->B()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_18
    const/16 v0, 0x19

    if-ne p0, v0, :cond_19

    invoke-static {}, LE2;->C()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_19
    const/16 v0, 0x1a

    if-ne p0, v0, :cond_1a

    invoke-static {}, LE2;->D()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_1a
    const/16 v0, 0x1b

    if-ne p0, v0, :cond_1b

    invoke-static {}, LE2;->i()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_1b
    const/16 v0, 0x1c

    if-ne p0, v0, :cond_1c

    invoke-static {}, LE2;->k()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0

    :cond_1c
    invoke-static {}, LE2;->l()Landroid/graphics/BlendMode;

    move-result-object p0

    return-object p0
.end method

.method public static final U(I)Landroid/graphics/PorterDuff$Mode;
    .locals 1

    if-nez p0, :cond_0

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_2
    const/4 v0, 0x3

    if-ne p0, v0, :cond_3

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_3
    const/4 v0, 0x4

    if-ne p0, v0, :cond_4

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_OVER:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_4
    const/4 v0, 0x5

    if-ne p0, v0, :cond_5

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_5
    const/4 v0, 0x6

    if-ne p0, v0, :cond_6

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_6
    const/4 v0, 0x7

    if-ne p0, v0, :cond_7

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OUT:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_7
    const/16 v0, 0x8

    if-ne p0, v0, :cond_8

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_8
    const/16 v0, 0x9

    if-ne p0, v0, :cond_9

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_9
    const/16 v0, 0xa

    if-ne p0, v0, :cond_a

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_ATOP:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_a
    const/16 v0, 0xb

    if-ne p0, v0, :cond_b

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->XOR:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_b
    const/16 v0, 0xc

    if-ne p0, v0, :cond_c

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_c
    const/16 v0, 0xe

    if-ne p0, v0, :cond_d

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SCREEN:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_d
    const/16 v0, 0xf

    if-ne p0, v0, :cond_e

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->OVERLAY:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_e
    const/16 v0, 0x10

    if-ne p0, v0, :cond_f

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DARKEN:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_f
    const/16 v0, 0x11

    if-ne p0, v0, :cond_10

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->LIGHTEN:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_10
    const/16 v0, 0xd

    if-ne p0, v0, :cond_11

    sget-object p0, Landroid/graphics/PorterDuff$Mode;->MULTIPLY:Landroid/graphics/PorterDuff$Mode;

    return-object p0

    :cond_11
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    return-object p0
.end method

.method public static V(Lh11;LHN1;I)Lh11;
    .locals 10

    and-int/lit8 p2, p2, 0x8

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    :goto_0
    move v8, p2

    goto :goto_1

    :cond_0
    const/4 p2, 0x1

    goto :goto_0

    :goto_1
    sget-object v5, LFg1;->a:LFg1;

    iget-object v4, p1, LHN1;->d:Lt31;

    sget p2, LZx;->a:F

    sget-object p2, Le11;->a:Le11;

    sget-object v0, Lcl0;->c:Lcl0;

    invoke-static {p2, v0}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object p2

    invoke-interface {p0, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    new-instance v0, LJN1;

    const/4 v9, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x1

    move-object v6, p1

    invoke-direct/range {v0 .. v9}, LJN1;-><init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    new-instance p1, LeO1;

    invoke-direct {p1, v6, v8}, LeO1;-><init>(LHN1;Z)V

    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static W(IILandroid/content/Context;Landroid/util/AttributeSet;[I)Landroid/content/Context;
    .locals 6

    const/4 v0, 0x1

    new-array v1, v0, [I

    sget-object v2, Luh0;->c:[I

    invoke-virtual {p2, p3, v2, p0, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    aput v4, v1, v3

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    aget v1, v1, v3

    instance-of v2, p2, LvF;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, LvF;

    iget v2, v2, LvF;->a:I

    if-ne v2, v1, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    if-eqz v1, :cond_8

    if-eqz v2, :cond_1

    goto :goto_4

    :cond_1
    new-instance v2, LvF;

    invoke-direct {v2, p2, v1}, LvF;-><init>(Landroid/content/Context;I)V

    array-length v1, p4

    new-array v4, v1, [I

    array-length v5, p4

    if-lez v5, :cond_3

    invoke-virtual {p2, p3, p4, p0, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p0

    move p1, v3

    :goto_1
    array-length v5, p4

    if-ge p1, v5, :cond_2

    invoke-virtual {p0, p1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v5

    aput v5, v4, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    :cond_3
    move p0, v3

    :goto_2
    if-ge p0, v1, :cond_5

    aget p1, v4, p0

    if-eqz p1, :cond_4

    invoke-virtual {v2}, LvF;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p4

    invoke-virtual {p4, p1, v0}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_4
    add-int/lit8 p0, p0, 0x1

    goto :goto_2

    :cond_5
    sget-object p0, Luh0;->b:[I

    invoke-virtual {p2, p3, p0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p0

    invoke-virtual {p0, v3, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    invoke-virtual {p0, v0, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p1, :cond_6

    goto :goto_3

    :cond_6
    move p1, p2

    :goto_3
    if-eqz p1, :cond_7

    invoke-virtual {v2}, LvF;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p0

    invoke-virtual {p0, p1, v0}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_7
    return-object v2

    :cond_8
    :goto_4
    return-object p2
.end method

.method public static X(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [I

    invoke-static {p2, p3, p0, p1, v0}, Luh0;->W(IILandroid/content/Context;Landroid/util/AttributeSet;[I)Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method public static a(IILcr;)Ljr;
    .locals 2

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p0, v1

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    sget-object p2, Lcr;->a:Lcr;

    :cond_1
    const/4 p1, -0x2

    const/4 v0, 0x1

    if-eq p0, p1, :cond_8

    const/4 p1, -0x1

    if-eq p0, p1, :cond_6

    if-eqz p0, :cond_4

    const p1, 0x7fffffff

    if-eq p0, p1, :cond_3

    sget-object p1, Lcr;->a:Lcr;

    if-ne p2, p1, :cond_2

    new-instance p1, Ljr;

    invoke-direct {p1, p0}, Ljr;-><init>(I)V

    return-object p1

    :cond_2
    new-instance p1, LuD;

    invoke-direct {p1, p0, p2}, LuD;-><init>(ILcr;)V

    return-object p1

    :cond_3
    new-instance p0, Ljr;

    invoke-direct {p0, p1}, Ljr;-><init>(I)V

    return-object p0

    :cond_4
    sget-object p0, Lcr;->a:Lcr;

    if-ne p2, p0, :cond_5

    new-instance p0, Ljr;

    invoke-direct {p0, v1}, Ljr;-><init>(I)V

    return-object p0

    :cond_5
    new-instance p0, LuD;

    invoke-direct {p0, v0, p2}, LuD;-><init>(ILcr;)V

    return-object p0

    :cond_6
    sget-object p0, Lcr;->a:Lcr;

    if-ne p2, p0, :cond_7

    new-instance p0, LuD;

    sget-object p1, Lcr;->b:Lcr;

    invoke-direct {p0, v0, p1}, LuD;-><init>(ILcr;)V

    return-object p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "CONFLATED capacity cannot be used with non-default onBufferOverflow"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    sget-object p0, Lcr;->a:Lcr;

    if-ne p2, p0, :cond_9

    new-instance p0, Ljr;

    sget-object p1, Ltv;->R8:Lsv;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, Lsv;->b:I

    invoke-direct {p0, p1}, Ljr;-><init>(I)V

    return-object p0

    :cond_9
    new-instance p0, LuD;

    invoke-direct {p0, v0, p2}, LuD;-><init>(ILcr;)V

    return-object p0
.end method

.method public static final b(ILkotlin/jvm/functions/Function1;IILh11;LXB;I)V
    .locals 44

    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v6, p6

    const-string v0, "onValueChange"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, p5

    check-cast v0, LfC;

    const v5, 0x2e08de00    # 3.1119995E-11f

    invoke-virtual {v0, v5}, LfC;->a0(I)LfC;

    and-int/lit8 v5, v6, 0x6

    if-nez v5, :cond_1

    invoke-virtual {v0, v1}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v6

    goto :goto_1

    :cond_1
    move v5, v6

    :goto_1
    and-int/lit8 v7, v6, 0x30

    const/16 v8, 0x20

    if-nez v7, :cond_3

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    move v7, v8

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v5, v7

    :cond_3
    and-int/lit16 v7, v6, 0x180

    const/16 v9, 0x100

    if-nez v7, :cond_5

    invoke-virtual {v0, v3}, LfC;->d(I)Z

    move-result v7

    if-eqz v7, :cond_4

    move v7, v9

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v5, v7

    :cond_5
    and-int/lit16 v7, v6, 0xc00

    if-nez v7, :cond_7

    invoke-virtual {v0, v4}, LfC;->d(I)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_4

    :cond_6
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v5, v7

    :cond_7
    and-int/lit16 v7, v6, 0x6000

    if-nez v7, :cond_9

    move-object/from16 v7, p4

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    const/16 v11, 0x4000

    goto :goto_5

    :cond_8
    const/16 v11, 0x2000

    :goto_5
    or-int/2addr v5, v11

    goto :goto_6

    :cond_9
    move-object/from16 v7, p4

    :goto_6
    and-int/lit16 v11, v5, 0x2493

    const/16 v12, 0x2492

    const/4 v14, 0x1

    if-eq v11, v12, :cond_a

    move v11, v14

    goto :goto_7

    :cond_a
    const/4 v11, 0x0

    :goto_7
    and-int/lit8 v12, v5, 0x1

    invoke-virtual {v0, v12, v11}, LfC;->O(IZ)Z

    move-result v11

    if-eqz v11, :cond_1b

    sub-int v11, v1, v3

    int-to-float v11, v11

    sub-int v12, v4, v3

    if-ge v12, v14, :cond_b

    move v12, v14

    :cond_b
    int-to-float v12, v12

    div-float/2addr v11, v12

    const/4 v12, 0x0

    const/high16 v15, 0x3f800000    # 1.0f

    invoke-static {v11, v12, v15}, Lfk0;->q(FFF)F

    move-result v11

    int-to-float v7, v1

    int-to-float v12, v3

    int-to-float v15, v4

    new-instance v14, Lbz;

    invoke-direct {v14, v12, v15}, Lbz;-><init>(FF)V

    sget v12, LRV1;->a:I

    sget-wide v15, Lzz;->f:J

    sget-wide v17, Lzz;->g:J

    sget-object v12, LMz;->a:LD02;

    invoke-virtual {v0, v12}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LKz;

    invoke-static {v12}, LRV1;->b(LKz;)LPV1;

    move-result-object v12

    const-wide/16 v19, 0x10

    cmp-long v21, v15, v19

    if-eqz v21, :cond_c

    move-object/from16 v22, v14

    move-wide/from16 v24, v15

    goto :goto_8

    :cond_c
    move-object/from16 v22, v14

    iget-wide v13, v12, LPV1;->a:J

    move-wide/from16 v24, v13

    :goto_8
    if-eqz v21, :cond_d

    move-wide/from16 v26, v15

    goto :goto_9

    :cond_d
    iget-wide v13, v12, LPV1;->b:J

    move-wide/from16 v26, v13

    :goto_9
    cmp-long v13, v17, v19

    if-eqz v13, :cond_e

    move/from16 v19, v11

    move-wide/from16 v28, v17

    goto :goto_a

    :cond_e
    move/from16 v19, v11

    iget-wide v10, v12, LPV1;->c:J

    move-wide/from16 v28, v10

    :goto_a
    if-eqz v21, :cond_f

    move-wide/from16 v30, v15

    goto :goto_b

    :cond_f
    iget-wide v10, v12, LPV1;->d:J

    move-wide/from16 v30, v10

    :goto_b
    if-eqz v13, :cond_10

    move-wide/from16 v32, v17

    goto :goto_c

    :cond_10
    iget-wide v10, v12, LPV1;->e:J

    move-wide/from16 v32, v10

    :goto_c
    if-eqz v13, :cond_11

    move-wide/from16 v34, v17

    goto :goto_d

    :cond_11
    iget-wide v10, v12, LPV1;->f:J

    move-wide/from16 v34, v10

    :goto_d
    if-eqz v13, :cond_12

    move-wide/from16 v36, v17

    goto :goto_e

    :cond_12
    iget-wide v10, v12, LPV1;->g:J

    move-wide/from16 v36, v10

    :goto_e
    if-eqz v13, :cond_13

    move-wide/from16 v38, v17

    goto :goto_f

    :cond_13
    iget-wide v10, v12, LPV1;->h:J

    move-wide/from16 v38, v10

    :goto_f
    if-eqz v13, :cond_14

    move-wide/from16 v40, v17

    goto :goto_10

    :cond_14
    iget-wide v10, v12, LPV1;->i:J

    move-wide/from16 v40, v10

    :goto_10
    if-eqz v13, :cond_15

    move-wide/from16 v42, v17

    goto :goto_11

    :cond_15
    iget-wide v10, v12, LPV1;->j:J

    move-wide/from16 v42, v10

    :goto_11
    new-instance v11, LPV1;

    move-object/from16 v23, v11

    invoke-direct/range {v23 .. v43}, LPV1;-><init>(JJJJJJJJJJ)V

    and-int/lit8 v10, v5, 0x70

    if-ne v10, v8, :cond_16

    const/4 v8, 0x1

    goto :goto_12

    :cond_16
    const/4 v8, 0x0

    :goto_12
    and-int/lit16 v10, v5, 0x380

    if-ne v10, v9, :cond_17

    const/4 v9, 0x1

    goto :goto_13

    :cond_17
    const/4 v9, 0x0

    :goto_13
    or-int/2addr v8, v9

    and-int/lit16 v9, v5, 0x1c00

    const/16 v14, 0x800

    if-ne v9, v14, :cond_18

    const/4 v14, 0x1

    goto :goto_14

    :cond_18
    const/4 v14, 0x0

    :goto_14
    or-int/2addr v8, v14

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v8, :cond_19

    sget-object v8, LWB;->a:LZ81;

    if-ne v9, v8, :cond_1a

    :cond_19
    new-instance v9, Ls30;

    const/4 v8, 0x0

    invoke-direct {v9, v3, v4, v8, v2}, Ls30;-><init>(IIILjava/lang/Object;)V

    invoke-virtual {v0, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1a
    move-object v8, v9

    check-cast v8, Lkotlin/jvm/functions/Function1;

    sget-object v14, Lqh2;->a:LwB;

    new-instance v9, Lt30;

    move/from16 v10, v19

    invoke-direct {v9, v10}, Lt30;-><init>(F)V

    const v10, 0x45e57763

    invoke-static {v10, v9, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v15

    shr-int/lit8 v5, v5, 0x6

    and-int/lit16 v5, v5, 0x380

    const/high16 v9, 0x36000000

    or-int v18, v5, v9

    const/16 v19, 0xd8

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v9, p4

    move-object/from16 v17, v0

    move-object/from16 v16, v22

    invoke-static/range {v7 .. v19}, LYV1;->a(FLkotlin/jvm/functions/Function1;Lh11;ZLPV1;Ls31;ILwB;LwB;Lbz;LXB;II)V

    goto :goto_15

    :cond_1b
    move-object/from16 v17, v0

    invoke-virtual/range {v17 .. v17}, LfC;->R()V

    :goto_15
    invoke-virtual/range {v17 .. v17}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_1c

    new-instance v0, Lu30;

    move-object/from16 v5, p4

    invoke-direct/range {v0 .. v6}, Lu30;-><init>(ILkotlin/jvm/functions/Function1;IILh11;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1c
    return-void
.end method

.method public static c()LaB0;
    .locals 2

    new-instance v0, LaB0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LaB0;-><init>(LZA0;)V

    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/node/LayoutNode;Z)LQP1;
    .locals 8

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v0, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    and-int/lit8 v1, v1, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    iget-object v0, v0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    :goto_0
    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_7

    move-object v1, v0

    move-object v3, v2

    :goto_1
    if-eqz v1, :cond_7

    instance-of v4, v1, LOP1;

    if-eqz v4, :cond_0

    move-object v2, v1

    goto :goto_4

    :cond_0
    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit8 v4, v4, 0x8

    if-eqz v4, :cond_6

    instance-of v4, v1, LLQ;

    if-eqz v4, :cond_6

    move-object v4, v1

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    const/4 v5, 0x0

    :goto_2
    const/4 v6, 0x1

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit8 v7, v7, 0x8

    if-eqz v7, :cond_4

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v6, :cond_1

    move-object v1, v4

    goto :goto_3

    :cond_1
    if-nez v3, :cond_2

    new-instance v3, LX31;

    const/16 v6, 0x10

    new-array v6, v6, [Lg11;

    invoke-direct {v3, v6}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v3, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v2

    :cond_3
    invoke-virtual {v3, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_2

    :cond_5
    if-ne v5, v6, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v3}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_1

    :cond_7
    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_8

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_8
    :goto_4
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LOP1;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v1

    if-nez v1, :cond_9

    new-instance v1, LKP1;

    invoke-direct {v1}, LKP1;-><init>()V

    :cond_9
    new-instance v2, LQP1;

    invoke-direct {v2, v0, p1, p0, v1}, LQP1;-><init>(Lg11;ZLandroidx/compose/ui/node/LayoutNode;LKP1;)V

    return-object v2
.end method

.method public static final e(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    sget v0, LGd2;->c:I

    return-wide p0
.end method

.method public static final f(LYT0;LXk0;)I
    .locals 4

    invoke-virtual {p0}, LYT0;->y0()LYT0;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Child of "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " cannot be null when calculating alignment line"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {p0}, LYT0;->C0()LoX0;

    move-result-object v1

    invoke-interface {v1}, LoX0;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/high16 v2, -0x80000000

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LYT0;->C0()LoX0;

    move-result-object p0

    invoke-interface {p0}, LoX0;->a()Ljava/util/Map;

    move-result-object p0

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    :cond_1
    invoke-virtual {v0, p1}, LYT0;->x0(LXk0;)I

    move-result v1

    if-ne v1, v2, :cond_3

    :cond_2
    return v2

    :cond_3
    const/4 v2, 0x1

    iput-boolean v2, v0, LYT0;->j:Z

    iput-boolean v2, p0, LYT0;->k:Z

    invoke-virtual {p0}, LYT0;->I0()V

    const/4 v2, 0x0

    iput-boolean v2, v0, LYT0;->j:Z

    iput-boolean v2, p0, LYT0;->k:Z

    instance-of p0, p1, LXk0;

    if-eqz p0, :cond_4

    invoke-virtual {v0}, LYT0;->E0()J

    move-result-wide p0

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    :goto_1
    long-to-int p0, p0

    add-int/2addr v1, p0

    return v1

    :cond_4
    invoke-virtual {v0}, LYT0;->E0()J

    move-result-wide p0

    const/16 v0, 0x20

    shr-long/2addr p0, v0

    goto :goto_1
.end method

.method public static final h(LnS1;LAF;)Ljava/lang/Object;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, La1;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LZ1;->getUninterruptibly(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :cond_0
    new-instance v0, Lnu;

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lnu;-><init>(ILyF;)V

    new-instance p1, LwP0;

    invoke-direct {p1, p0, v0}, LwP0;-><init>(Lcom/google/common/util/concurrent/ListenableFuture;Lnu;)V

    sget-object v1, LXT;->a:LXT;

    invoke-virtual {p0, p1, v1}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance p1, LvP0;

    const/4 v1, 0x0

    invoke-direct {p1, v1, p0}, LvP0;-><init>(ILcom/google/common/util/concurrent/ListenableFuture;)V

    invoke-virtual {v0, p1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    if-eqz p0, :cond_1

    throw p0

    :cond_1
    new-instance p0, Lkotlin/KotlinNullPointerException;

    invoke-direct {p0}, Lkotlin/KotlinNullPointerException;-><init>()V

    const-class p1, Lbz0;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p0
.end method

.method public static final j(LHG;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object p0

    check-cast p0, LZA0;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public static final k(LZA0;LAF;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {p0, p1}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final l(Ljb0;Z)Z
    .locals 2

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    if-eq v0, v1, :cond_2

    const/4 p0, 0x2

    if-eq v0, p0, :cond_1

    const/4 p0, 0x3

    if-ne v0, p0, :cond_0

    goto :goto_1

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    return p1

    :cond_2
    invoke-static {p0}, Laz0;->n(Ljb0;)Ljb0;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0, p1}, Luh0;->l(Ljb0;Z)Z

    move-result p1

    goto :goto_0

    :cond_3
    move p1, v1

    :goto_0
    if-eqz p1, :cond_4

    sget-object p1, Leb0;->b:Leb0;

    sget-object v0, Leb0;->c:Leb0;

    invoke-virtual {p0, p1, v0}, Ljb0;->s0(Leb0;Leb0;)V

    return v1

    :cond_4
    const/4 p0, 0x0

    return p0

    :cond_5
    :goto_1
    return v1
.end method

.method public static m(Lh11;LHe0;)Lh11;
    .locals 1

    new-instance v0, LVB;

    invoke-direct {v0, p1}, LVB;-><init>(LHe0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static n(Lkg0;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    const-string v0, "dataBuilder"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    return-object v0
.end method

.method public static final o(Ljava/lang/Throwable;)LiI1;
    .locals 1

    const-string v0, "exception"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LiI1;

    invoke-direct {v0, p0}, LiI1;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static final p(I)Ljava/lang/String;
    .locals 1

    const-string v0, "appWidget-"

    invoke-static {p0, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final r(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, LEW;

    invoke-direct {v0, p1}, LEW;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final s(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, LLW;

    invoke-direct {v0, p1}, LLW;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static final t(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, LMW;

    invoke-direct {v0, p1}, LMW;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final v(LHG;)V
    .locals 1

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object p0

    check-cast p0, LZA0;

    if-eqz p0, :cond_1

    invoke-interface {p0}, LZA0;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LZA0;->g()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    throw p0

    :cond_1
    :goto_0
    return-void
.end method

.method public static final w(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 4

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v0

    sget-object v1, Lg92;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2

    cmpg-float v1, v0, v2

    if-gez v1, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    move-result v1

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v1

    sub-float/2addr v1, v0

    const-string/jumbo v2, "\u2026"

    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p2

    add-float/2addr p2, v1

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, -0x1

    goto :goto_0

    :cond_0
    sget-object v1, LCu0;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    :goto_0
    if-ne p1, v3, :cond_1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr p0, p2

    :goto_1
    add-float/2addr p0, p1

    return p0

    :cond_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    goto :goto_1

    :cond_2
    return v2
.end method

.method public static final x(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 3

    sget-object v0, Lg92;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result v2

    cmpg-float v0, v0, v2

    if-gez v0, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    move-result v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result v2

    sub-float/2addr v2, v0

    const-string/jumbo v0, "\u2026"

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p2

    add-float/2addr p2, v2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LCu0;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v1, v1, v0

    :goto_0
    const/4 v0, 0x1

    if-ne v1, v0, :cond_1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result p1

    sub-float/2addr v0, p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    const/high16 p1, 0x40000000    # 2.0f

    div-float/2addr p0, p1

    :goto_1
    sub-float/2addr v0, p0

    return v0

    :cond_1
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result p1

    sub-float/2addr v0, p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    goto :goto_1

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static final y(LHG;)LZA0;
    .locals 3

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LZA0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Current context doesn\'t contain Job in it: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final z(Lno2;)LUy;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Luh0;->d:La91;

    monitor-enter v0

    :try_start_0
    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1}, Lno2;->getCloseable(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    move-result-object v1

    check-cast v1, LUy;

    if-nez v1, :cond_0

    sget-object v1, Lp00;->a:Lp00;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v2, LJU;->a:LAP;

    sget-object v2, LlV0;->a:Lqj0;

    iget-object v1, v2, Lqj0;->e:Lqj0;
    :try_end_1
    .catch LA91; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    :try_start_2
    new-instance v2, LUy;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v3

    invoke-interface {v1, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    invoke-direct {v2, v1}, LUy;-><init>(LHG;)V

    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1, v2}, Lno2;->addCloseable(Ljava/lang/String;Ljava/lang/AutoCloseable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v1, v2

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-object v1

    :goto_1
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public abstract O()Ljava/lang/Object;
.end method

.method public g(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public abstract i(Ljava/lang/Object;)Z
.end method

.method public abstract q(I[BI)Ljava/lang/String;
.end method

.method public abstract u(Ljava/lang/String;[BII)I
.end method
