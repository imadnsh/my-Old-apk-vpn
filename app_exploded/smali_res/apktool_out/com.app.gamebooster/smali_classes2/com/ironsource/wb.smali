.class public final Lcom/ironsource/wb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/wb$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/yb;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/ironsource/yb;

    sget-object v1, Lcom/ironsource/L7;->a:Lcom/ironsource/L7;

    invoke-virtual {v1}, Lcom/ironsource/L7;->a()Ljava/util/UUID;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Lcom/ironsource/yb;-><init>(Ljava/util/UUID;Lcom/ironsource/wb;)V

    iput-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/wb;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/wb;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/wb;->a(Ljava/lang/String;)V

    return-void
.end method

.method private final a(Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0, p1}, Lcom/ironsource/Oa;->a(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic b(Lcom/ironsource/wb;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/wb;->b(Ljava/lang/String;)V

    return-void
.end method

.method private final b(Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0, p1}, Lcom/ironsource/yb;->b(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->f()V

    return-void
.end method

.method public final a(Lcom/ironsource/Ab;)V
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0, p1}, Lcom/ironsource/yb;->a(Lcom/ironsource/Ab;)V

    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->h()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->i()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->j()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lcom/ironsource/xb$a;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->k()Lcom/ironsource/xb$a;

    move-result-object v0

    return-object v0
.end method

.method public final f()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->l()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->m()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/wb;->a:Lcom/ironsource/yb;

    invoke-virtual {v0}, Lcom/ironsource/yb;->n()V

    return-void
.end method
