.class public LOw2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adjust/sdk/OnPurchaseVerificationFinishedListener;
.implements LHx2;
.implements Lcr0;
.implements LVf;
.implements LPc1;
.implements LBh;
.implements LnS;
.implements LC50;
.implements LdJ;
.implements LnZ0;
.implements Lcom/facebook/react/uimanager/ComponentNameResolver;
.implements Lokhttp3/Callback;
.implements LW01;


# static fields
.field public static b:LOw2;

.field public static final c:Ljava/lang/Object;

.field public static d:LOw2;

.field public static e:I


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LOw2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, LOw2;->a:Ljava/lang/Object;

    return-void

    .line 4
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    const/16 v0, 0x20

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, LOw2;->a:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, LOw2;->a:Ljava/lang/Object;

    return-void

    .line 7
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LOw2;->a:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x8 -> :sswitch_2
        0x13 -> :sswitch_1
        0x18 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LOw2;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static u()LOw2;
    .locals 3

    sget-object v0, LOw2;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LOw2;->d:LOw2;

    if-eqz v1, :cond_0

    iget-object v2, v1, LOw2;->a:Ljava/lang/Object;

    check-cast v2, LOw2;

    sput-object v2, LOw2;->d:LOw2;

    const/4 v2, 0x0

    iput-object v2, v1, LOw2;->a:Ljava/lang/Object;

    sget v2, LOw2;->e:I

    add-int/lit8 v2, v2, -0x1

    sput v2, LOw2;->e:I

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v0, LOw2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static v(IIIIZ)LOw2;
    .locals 7

    new-instance v0, LOw2;

    const/4 v5, 0x0

    move v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v6, p4

    invoke-static/range {v1 .. v6}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;->obtain(IIIIZZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;

    move-result-object p0

    invoke-direct {v0, p0}, LOw2;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 4

    new-instance v0, Lzi;

    iget-object v1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Resources;

    const-class v2, Landroid/net/Uri;

    const-class v3, Ljava/io/InputStream;

    invoke-virtual {p1, v2, v3}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lzi;-><init>(Landroid/content/res/Resources;LV01;)V

    return-object v0
.end method

.method public a(I)V
    .locals 0

    .line 5
    return-void
.end method

.method public a(Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AkamaiWorker::Exit callback fired | isError = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;

    .line 3
    iput-boolean p1, v0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->a:Z

    xor-int/lit8 p1, p1, 0x1

    .line 4
    iput-boolean p1, v0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->b:Z

    return-void
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Lqq;

    invoke-virtual {v0}, LJS;->D()V

    return-void
.end method

.method public c(LFN1;Ljava/lang/Float;Ljava/lang/Float;Lkotlin/jvm/functions/Function1;LFW1;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p2

    const/4 p3, 0x0

    const/16 v0, 0x1c

    invoke-static {p3, p2, v0}, LLV1;->a(FFI)Ljd;

    move-result-object v2

    iget-object p2, p0, LOw2;->a:Ljava/lang/Object;

    move-object v3, p2

    check-cast v3, LkM;

    move-object v0, p1

    move-object v4, p4

    move-object v5, p5

    invoke-static/range {v0 .. v5}, LKW1;->a(LFN1;FLjd;LkM;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    check-cast p1, Lfd;

    return-object p1
.end method

.method public d(LF00;ILMv1;Lar0;)LVy;
    .locals 3

    iget-object p2, p0, LOw2;->a:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    iget-object p3, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    if-nez p3, :cond_0

    new-instance p3, LO5;

    const/4 v0, 0x5

    invoke-direct {p3, p2, v0}, LO5;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LBc;

    iget-object v1, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->a:Lmo1;

    iget-boolean v2, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->k:Z

    invoke-direct {v0, p3, v1, v2}, LBc;-><init>(LO5;Lmo1;Z)V

    iput-object v0, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    :cond_0
    iget-object p2, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    iget-object p3, p4, Lar0;->b:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LBc;->a:Lcom/facebook/animated/gif/GifImage;

    if-eqz p2, :cond_2

    iget-object p2, p1, LF00;->a:LAN;

    invoke-static {p2}, LAN;->g(LAN;)LAN;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LjZ0;

    invoke-virtual {p3}, LjZ0;->e()Ljava/nio/ByteBuffer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p3}, LjZ0;->e()Ljava/nio/ByteBuffer;

    move-result-object p3

    invoke-static {p3, p4}, Lcom/facebook/animated/gif/GifImage;->a(Ljava/nio/ByteBuffer;Lar0;)Lcom/facebook/animated/gif/GifImage;

    move-result-object p3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    invoke-virtual {p3}, LjZ0;->g()J

    move-result-wide v0

    invoke-virtual {p3}, LjZ0;->p()I

    move-result p3

    invoke-static {v0, v1, p3, p4}, Lcom/facebook/animated/gif/GifImage;->b(JILar0;)Lcom/facebook/animated/gif/GifImage;

    move-result-object p3

    :goto_0
    iget-object p1, p1, LF00;->k:Ljava/lang/String;

    invoke-static {p1, p4, p3}, LBc;->a(Ljava/lang/String;Lar0;Lcom/facebook/animated/gif/GifImage;)LTy;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p2}, LAN;->close()V

    return-object p1

    :goto_1
    invoke-virtual {p2}, LAN;->close()V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "To encode animated gif please add the dependency to the animated-gif module"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e(IF)V
    .locals 0

    return-void
.end method

.method public f(I)V
    .locals 0

    return-void
.end method

.method public g()V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    sget-object v1, Lsm1;->c:Lsm1;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public getComponentNames()[Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactInstance;->d:LTs;

    invoke-virtual {v0}, LTs;->x()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    sget-object v0, Lcom/facebook/react/runtime/ReactInstance;->h:LgA1;

    const-string v0, "ReactInstance"

    const-string v1, "No ViewManager names found"

    invoke-static {v0, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-array v0, v2, [Ljava/lang/String;

    return-object v0

    :cond_0
    new-array v1, v2, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0
.end method

.method public h(LpZ0;)V
    .locals 0

    return-void
.end method

.method public i(LpZ0;Landroid/view/MenuItem;)Z
    .locals 0

    iget-object p1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast p1, LMp;

    iget-object p1, p1, Lo71;->e:Lm71;

    if-eqz p1, :cond_0

    check-cast p1, LWX0;

    iget-object p1, p1, LWX0;->b:Ljava/lang/Object;

    check-cast p1, Lj52;

    invoke-static {p1, p2}, Lj52;->a(Lj52;Landroid/view/MenuItem;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public j()V
    .locals 1

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, LFC;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public k(FFFFFF)V
    .locals 8

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LBm1;

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    move v7, p6

    invoke-direct/range {v1 .. v7}, LBm1;-><init>(FFFFFF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public l(FZZ)V
    .locals 10

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, LDM1;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {p1, v1, v2}, Lfk0;->q(FFF)F

    move-result v6

    cmpg-float p1, v6, v1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    cmpg-float p1, v6, v2

    if-nez p1, :cond_1

    const/4 p1, 0x2

    goto :goto_0

    :cond_1
    const/4 p1, 0x3

    :goto_0
    int-to-short v9, p1

    invoke-virtual {v0}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    if-eqz p1, :cond_2

    new-instance v3, LkN1;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v5

    move v7, p2

    move v8, p3

    invoke-direct/range {v3 .. v9}, LkN1;-><init>(IIFZZS)V

    invoke-interface {p1, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 1

    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "BridgelessReact"

    invoke-static {v0, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public n()Ljava/util/ArrayList;
    .locals 4

    new-instance v0, LOI;

    invoke-direct {v0}, LOI;-><init>()V

    invoke-virtual {v0}, LOI;->a()Landroidx/browser/customtabs/CustomTabsIntent;

    move-result-object v0

    iget-object v1, v0, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const-string v2, "https://expo.dev"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object v1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v1, Lhg;

    invoke-virtual {v1}, Lhg;->c()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v0, v0, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v0

    const-string v1, "queryIntentActivities(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/ResolveInfo;

    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    const-string v3, "packageName"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0

    :cond_1
    new-instance v0, Lexpo/modules/webbrowser/PackageManagerNotFoundException;

    invoke-direct {v0}, Lexpo/modules/webbrowser/PackageManagerNotFoundException;-><init>()V

    throw v0
.end method

.method public o(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 5

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, LTC0;

    check-cast p1, Ldx;

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->b()Ljava/util/Collection;

    move-result-object p1

    const-string v1, "getSupertypes(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v2

    invoke-interface {v2}, Lig2;->c()Lzx;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lzx;->a()Lzx;

    move-result-object v2

    goto :goto_1

    :cond_1
    move-object v2, v3

    :goto_1
    instance-of v4, v2, Ldx;

    if-eqz v4, :cond_2

    check-cast v2, Ldx;

    goto :goto_2

    :cond_2
    move-object v2, v3

    :goto_2
    if-nez v2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LTC0;->b(Ldx;)LUK0;

    move-result-object v3

    if-eqz v3, :cond_4

    goto :goto_3

    :cond_4
    move-object v3, v2

    :goto_3
    if-eqz v3, :cond_0

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    return-object v1
.end method

.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 0

    iget-object p1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast p1, LvD1;

    invoke-static {p1}, LvD1;->a(LvD1;)V

    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 4

    iget-object p1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast p1, LvD1;

    invoke-virtual {p2}, Lokhttp3/Response;->isSuccessful()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, LO02;

    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v1

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, LO02;->e:Ljava/lang/Object;

    const-string v2, "^[\\d]+$"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    iput-object v2, v0, LO02;->a:Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v2, v0, LO02;->c:Ljava/lang/Object;

    const-string v2, "message"

    iput-object v2, v0, LO02;->d:Ljava/lang/Object;

    iput-object v1, v0, LO02;->b:Ljava/lang/Object;

    iput-object v0, p1, LvD1;->e:LO02;

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v0, v0, LO02;->b:Ljava/lang/Object;

    check-cast v0, Lokio/BufferedSource;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    move-result-object v0

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3, v1}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    :cond_0
    iget-object v0, p1, LvD1;->a:LDh2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SSE: onOpen(): "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lokhttp3/Response;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_0
    iget-object p2, p1, LvD1;->d:Lokhttp3/Call;

    if-eqz p2, :cond_1

    invoke-interface {p2}, Lokhttp3/Call;->isCanceled()Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p1, LvD1;->e:LO02;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v0, p2, LO02;->b:Ljava/lang/Object;

    check-cast v0, Lokio/BufferedSource;

    invoke-interface {v0}, Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, LO02;->i(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-object p1, p2, LO02;->e:Ljava/lang/Object;

    check-cast p1, LvD1;

    invoke-static {p1}, LvD1;->a(LvD1;)V

    :cond_1
    return-void

    :cond_2
    new-instance v0, Ljava/io/IOException;

    invoke-virtual {p2}, Lokhttp3/Response;->message()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, LvD1;->a(LvD1;)V

    return-void
.end method

.method public onVerificationFinished(Lcom/adjust/sdk/AdjustPurchaseVerificationResult;)V
    .locals 5

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    if-nez p1, :cond_0

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getVerificationStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getVerificationStatus()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    const-string v4, "verificationStatus"

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getCode()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const-string v4, "code"

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getMessage()Ljava/lang/String;

    move-result-object v3

    :cond_2
    const-string p1, "message"

    invoke-interface {v1, p1, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public p()Ld02;
    .locals 3

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v0

    invoke-virtual {v0}, LOZ;->c()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    new-instance v0, Lds0;

    invoke-direct {v0, v2}, Lds0;-><init>(Z)V

    return-object v0

    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    new-instance v2, LGO;

    invoke-direct {v2, v1, p0}, LGO;-><init>(LOl1;LOw2;)V

    invoke-virtual {v0, v2}, LOZ;->h(LMZ;)V

    return-object v1
.end method

.method public q(F)V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LCm1;

    invoke-direct {v1, p1}, LCm1;-><init>(F)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public r(FF)V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, Lvm1;

    invoke-direct {v1, p1, p2}, Lvm1;-><init>(FF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public s(FF)V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LDm1;

    invoke-direct {v1, p1, p2}, LDm1;-><init>(FF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public t(FF)V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, Lwm1;

    invoke-direct {v1, p1, p2}, Lwm1;-><init>(FF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public w()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lcom/google/gson/JsonIOException;

    iget-object v1, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public x()V
    .locals 3

    sget-object v0, LOw2;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v1, LOw2;->e:I

    const/4 v2, 0x5

    if-ge v1, v2, :cond_1

    add-int/lit8 v1, v1, 0x1

    sput v1, LOw2;->e:I

    sget-object v1, LOw2;->d:LOw2;

    if-eqz v1, :cond_0

    iput-object v1, p0, LOw2;->a:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    sput-object p0, LOw2;->d:LOw2;

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public y(F)V
    .locals 2

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LIm1;

    invoke-direct {v1, p1}, LIm1;-><init>(F)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
