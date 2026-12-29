.class public final Llr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lor2;


# direct methods
.method public synthetic constructor <init>(Lor2;I)V
    .locals 0

    iput p2, p0, Llr2;->a:I

    iput-object p1, p0, Llr2;->b:Lor2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(Landroidx/browser/customtabs/CustomTabsIntent;Landroid/content/Context;Landroid/net/Uri;)V
    .locals 1
    .param p0, "p0"    # Landroidx/browser/customtabs/CustomTabsIntent;
    .param p1, "p1"    # Landroid/content/Context;
    .param p2, "p2"    # Landroid/net/Uri;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Llr2;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object p1, p1, v1

    check-cast p1, Ljava/lang/String;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Llr2;->b:Lor2;

    invoke-static {v1, p1}, Lor2;->d(Lor2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Lor2;->e()LJI;

    move-result-object v1

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    const-string v2, "parse(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v1, LJI;->e:LQz0;

    new-instance v3, LII;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, LII;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, LQz0;->j(LAE;)V

    invoke-virtual {v1, p1}, LJI;->b(Ljava/lang/String;)V

    iget-object v0, v2, LQz0;->b:Ljava/lang/Object;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v1, LJI;->d:LQz0;

    new-instance v2, LII;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LII;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, LQz0;->j(LAE;)V

    :goto_0
    new-instance v0, Lkotlin/Pair;

    const-string v1, "servicePackage"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Llr2;->b:Lor2;

    invoke-static {v0, p1}, Lor2;->d(Lor2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Lor2;->e()LJI;

    move-result-object v0

    iget-object v1, v0, LJI;->c:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LJI;->a()V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "servicePackage"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    :goto_1
    return-object p1

    :pswitch_1
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Llr2;->b:Lor2;

    invoke-static {v0, p1}, Lor2;->d(Lor2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Lor2;->e()LJI;

    move-result-object v0

    iget-object v1, v0, LJI;->d:LQz0;

    new-instance v2, LHI;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2}, LQz0;->j(LAE;)V

    invoke-virtual {v0, p1}, LJI;->b(Ljava/lang/String;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "servicePackage"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v1, p1, v0

    const/4 v2, 0x1

    aget-object p1, p1, v2

    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    check-cast v1, Ljava/lang/String;

    new-instance v3, LOI;

    invoke-direct {v3}, LOI;-><init>()V

    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getToolbarColor()Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR"

    if-eqz v4, :cond_2

    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v6, v5, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iput-object v6, v3, LOI;->e:Landroid/os/Bundle;

    :cond_2
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getSecondaryToolbarColor()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_3

    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v6, v5, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iput-object v6, v3, LOI;->e:Landroid/os/Bundle;

    :cond_3
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShowTitle()Z

    move-result v4

    iget-object v5, v3, LOI;->a:Landroid/content/Intent;

    const-string v6, "android.support.customtabs.extra.TITLE_VISIBILITY"

    invoke-virtual {v5, v6, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableDefaultShareMenuItem()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v3, v2}, LOI;->b(I)V

    :cond_4
    invoke-virtual {v3}, LOI;->a()Landroidx/browser/customtabs/CustomTabsIntent;

    move-result-object v2

    iget-object v3, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const-string v4, "android.support.customtabs.extra.ENABLE_URLBAR_HIDING"

    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableBarCollapsing()Z

    move-result v5

    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getBrowserPackage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_5

    iget-object v4, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    invoke-virtual {v4, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    :cond_5
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShouldCreateTask()Z

    move-result v3

    if-eqz v3, :cond_6

    iget-object v3, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const/high16 v4, 0x10000000

    invoke-virtual {v3, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShowInRecents()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const/high16 v3, 0x800000

    invoke-virtual {p1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iget-object p1, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const/high16 v3, 0x40000000    # 2.0f

    invoke-virtual {p1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_6
    iget-object p1, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object p1, p0, Llr2;->b:Lor2;

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object v1

    iget-object v1, v1, LOw2;->a:Ljava/lang/Object;

    check-cast v1, Lhg;

    invoke-virtual {v1}, Lhg;->c()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v3, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    invoke-virtual {v1, v3, v0}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v0

    const-string v1, "queryIntentActivities(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object p1

    iget-object v0, v2, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_7

    iget-object p1, p1, LOw2;->a:Ljava/lang/Object;

    check-cast p1, Lhg;

    invoke-virtual {p1}, Lhg;->c()Landroid/app/Activity;

    move-result-object p1

    invoke-static {v2, p1, v0}, Llr2;->safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(Landroidx/browser/customtabs/CustomTabsIntent;Landroid/content/Context;Landroid/net/Uri;)V

    new-instance p1, Lkotlin/Pair;

    const-string v0, "type"

    const-string v1, "opened"

    invoke-direct {p1, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p1}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :cond_7
    new-instance p1, Lexpo/modules/webbrowser/NoUrlProvidedException;

    invoke-direct {p1}, Lexpo/modules/webbrowser/NoUrlProvidedException;-><init>()V

    throw p1

    :cond_8
    new-instance p1, Lexpo/modules/webbrowser/NoMatchingActivityException;

    invoke-direct {p1}, Lexpo/modules/webbrowser/NoMatchingActivityException;-><init>()V

    throw p1

    :cond_9
    new-instance p1, Lexpo/modules/webbrowser/PackageManagerNotFoundException;

    invoke-direct {p1}, Lexpo/modules/webbrowser/PackageManagerNotFoundException;-><init>()V

    throw p1

    :pswitch_3
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Llr2;->b:Lor2;

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object v0

    invoke-virtual {v0}, LOw2;->n()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object v1

    iget-object v1, v1, LOw2;->a:Ljava/lang/Object;

    check-cast v1, Lhg;

    invoke-virtual {v1}, Lhg;->c()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    if-eqz v1, :cond_e

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    const-string v3, "android.support.customtabs.action.CustomTabsService"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v1

    const-string v2, "queryIntentServices(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/Collection;

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/pm/ResolveInfo;

    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v4, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    const-string v5, "packageName"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_a
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object v2

    iget-object v2, v2, LOw2;->a:Ljava/lang/Object;

    check-cast v2, Lhg;

    invoke-virtual {v2}, Lhg;->c()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2, v0, v3}, LGI;->b(Landroid/content/Context;Ljava/util/List;Z)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lor2;->f()LOw2;

    move-result-object p1

    iget-object p1, p1, LOw2;->a:Ljava/lang/Object;

    check-cast p1, Lhg;

    invoke-virtual {p1}, Lhg;->c()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    if-eqz p1, :cond_d

    new-instance v4, LOI;

    invoke-direct {v4}, LOI;-><init>()V

    invoke-virtual {v4}, LOI;->a()Landroidx/browser/customtabs/CustomTabsIntent;

    move-result-object v4

    iget-object v5, v4, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const-string v6, "https://expo.dev"

    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object v4, v4, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    invoke-virtual {p1, v4, v3}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object p1

    const/4 v3, 0x0

    if-eqz p1, :cond_b

    iget-object p1, p1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    if-eqz p1, :cond_b

    iget-object p1, p1, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    goto :goto_3

    :cond_b
    move-object p1, v3

    :goto_3
    invoke-static {v0, p1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_c

    move-object v3, p1

    :cond_c
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const-string v4, "browserPackages"

    invoke-virtual {p1, v4, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    const-string v0, "servicePackages"

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    const-string v0, "preferredBrowserPackage"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "defaultBrowserPackage"

    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    :cond_d
    new-instance p1, Lexpo/modules/webbrowser/PackageManagerNotFoundException;

    invoke-direct {p1}, Lexpo/modules/webbrowser/PackageManagerNotFoundException;-><init>()V

    throw p1

    :cond_e
    new-instance p1, Lexpo/modules/webbrowser/PackageManagerNotFoundException;

    invoke-direct {p1}, Lexpo/modules/webbrowser/PackageManagerNotFoundException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
