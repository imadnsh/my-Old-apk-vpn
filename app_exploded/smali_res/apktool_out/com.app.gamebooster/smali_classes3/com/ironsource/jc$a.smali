.class public final Lcom/ironsource/jc$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/N2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/jc;->a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/jc;

.field final synthetic b:Lcom/ironsource/N2;


# direct methods
.method public constructor <init>(Lcom/ironsource/jc;Lcom/ironsource/N2;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/jc$a;->a:Lcom/ironsource/jc;

    iput-object p2, p0, Lcom/ironsource/jc$a;->b:Lcom/ironsource/N2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/N2;ILjava/lang/String;)V
    .locals 0

    .line 6
    invoke-interface {p0, p1, p2}, Lcom/ironsource/N2;->a(ILjava/lang/String;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/N2;Lcom/ironsource/q2;)V
    .locals 0

    .line 4
    invoke-interface {p0, p1}, Lcom/ironsource/N2;->a(Lcom/ironsource/q2;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V
    .locals 0

    .line 2
    invoke-static {p0, p1, p2}, Lcom/ironsource/jc;->a(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/jc$a;->a(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/N2;ILjava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/jc$a;->a(Lcom/ironsource/N2;ILjava/lang/String;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/N2;Lcom/ironsource/q2;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/jc$a;->a(Lcom/ironsource/N2;Lcom/ironsource/q2;)V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)V
    .locals 4

    const-string v0, "errorReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/ironsource/jc$a;->a:Lcom/ironsource/jc;

    invoke-static {v0}, Lcom/ironsource/jc;->a(Lcom/ironsource/jc;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/jc$a;->b:Lcom/ironsource/N2;

    new-instance v2, LhB;

    const/16 v3, 0xc

    invoke-direct {v2, v1, p1, p2, v3}, LhB;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    invoke-virtual {v0, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/K2;)V
    .locals 5

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/jc$a;->a:Lcom/ironsource/jc;

    invoke-static {v0}, Lcom/ironsource/jc;->a(Lcom/ironsource/jc;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/jc$a;->a:Lcom/ironsource/jc;

    iget-object v2, p0, Lcom/ironsource/jc$a;->b:Lcom/ironsource/N2;

    new-instance v3, Lqs1;

    const/16 v4, 0x1a

    invoke-direct {v3, v1, v2, p1, v4}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v3}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/q2;)V
    .locals 4

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/jc$a;->a:Lcom/ironsource/jc;

    invoke-static {v0}, Lcom/ironsource/jc;->a(Lcom/ironsource/jc;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/jc$a;->b:Lcom/ironsource/N2;

    new-instance v2, Lio/sentry/android/core/J0;

    const/16 v3, 0xc

    invoke-direct {v2, v3, v1, p1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
