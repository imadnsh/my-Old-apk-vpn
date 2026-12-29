.class public final Lcom/ironsource/N9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/d0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/d0<",
        "LJy0;",
        ">;"
    }
.end annotation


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

    iput-object p1, p0, Lcom/ironsource/N9;->a:Lcom/ironsource/z1;

    iput-object p2, p0, Lcom/ironsource/N9;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/ironsource/da;Lcom/ironsource/o2;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lcom/ironsource/N9;->b(Lcom/ironsource/da;Lcom/ironsource/o2;)LJy0;

    move-result-object p1

    return-object p1
.end method

.method public b(Lcom/ironsource/da;Lcom/ironsource/o2;)LJy0;
    .locals 13

    const-string v0, "adInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionDataReporter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/P9;

    new-instance v3, Lcom/ironsource/c0;

    new-instance v0, Lcom/ironsource/Wc;

    invoke-direct {v0}, Lcom/ironsource/Wc;-><init>()V

    invoke-direct {v3, v0}, Lcom/ironsource/c0;-><init>(Lcom/ironsource/Vc;)V

    iget-object v5, p0, Lcom/ironsource/N9;->a:Lcom/ironsource/z1;

    invoke-static {}, Lcom/ironsource/O9;->a()Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v10

    const/16 v11, 0xf0

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, p1

    move-object v4, p2

    invoke-direct/range {v1 .. v12}, Lcom/ironsource/P9;-><init>(Lcom/ironsource/da;Lcom/ironsource/b0;Lcom/ironsource/p2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance p1, LJy0;

    invoke-direct {p1, v1}, LJy0;-><init>(Lcom/ironsource/P9;)V

    return-object p1
.end method
