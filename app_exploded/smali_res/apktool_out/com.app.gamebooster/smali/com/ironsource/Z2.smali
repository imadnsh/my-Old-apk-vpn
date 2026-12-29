.class public final Lcom/ironsource/Z2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Y2;


# instance fields
.field private final a:Lcom/ironsource/z1;

.field private final b:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lcom/ironsource/z1;Ljava/util/concurrent/Executor;)V
    .locals 1

    const-string v0, "analytics"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callbackExecutor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Z2;->a:Lcom/ironsource/z1;

    iput-object p2, p0, Lcom/ironsource/Z2;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;)Lcom/unity3d/ironsourceads/banner/BannerAdView;
    .locals 13

    const-string v0, "adInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adContainer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionDataReporter"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/g3;

    iget-object v5, p0, Lcom/ironsource/Z2;->a:Lcom/ironsource/z1;

    const/16 v11, 0x1f0

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v12}, Lcom/ironsource/g3;-><init>(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Lcom/ironsource/P7;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance p1, Lcom/unity3d/ironsourceads/banner/BannerAdView;

    invoke-virtual {v1}, Lcom/ironsource/g3;->d()Lcom/ironsource/w8;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "getContext(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v1, p1, Lcom/unity3d/ironsourceads/banner/BannerAdView;->a:Lcom/ironsource/g3;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, p2}, Lcom/ironsource/g3;->a(Ljava/lang/ref/WeakReference;)V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, p2}, Lcom/ironsource/g3;->b(Ljava/lang/ref/WeakReference;)V

    return-object p1
.end method
