.class public final Lcom/ironsource/L2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/N2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/L2;->a(Lcom/ironsource/D;Lcom/ironsource/ch;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/L2;

.field final synthetic b:Lcom/ironsource/D;

.field final synthetic c:Lcom/ironsource/ch;


# direct methods
.method public constructor <init>(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/L2$b;->a:Lcom/ironsource/L2;

    iput-object p2, p0, Lcom/ironsource/L2$b;->b:Lcom/ironsource/D;

    iput-object p3, p0, Lcom/ironsource/L2$b;->c:Lcom/ironsource/ch;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;Lcom/ironsource/N2;)V

    .line 3
    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-static {p0, v0}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;Lcom/ironsource/N2;)V

    .line 6
    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/L2$b;->a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/L2$b;->a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)V
    .locals 1

    const-string v0, "errorReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/L2$b;->c:Lcom/ironsource/ch;

    invoke-interface {v0, p1, p2}, Lcom/ironsource/ch;->a(ILjava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/K2;)V
    .locals 7

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/L2$b;->a:Lcom/ironsource/L2;

    invoke-static {v0}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/L2$b;->a:Lcom/ironsource/L2;

    iget-object v3, p0, Lcom/ironsource/L2$b;->b:Lcom/ironsource/D;

    iget-object v4, p0, Lcom/ironsource/L2$b;->c:Lcom/ironsource/ch;

    new-instance v1, LV5;

    const/16 v6, 0x9

    move-object v5, p1

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/q2;)V
    .locals 7

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/L2$b;->a:Lcom/ironsource/L2;

    invoke-static {v0}, Lcom/ironsource/L2;->a(Lcom/ironsource/L2;)Lcom/ironsource/b1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/L2$b;->a:Lcom/ironsource/L2;

    iget-object v3, p0, Lcom/ironsource/L2$b;->b:Lcom/ironsource/D;

    iget-object v4, p0, Lcom/ironsource/L2$b;->c:Lcom/ironsource/ch;

    new-instance v1, LV5;

    const/16 v6, 0xa

    move-object v5, p1

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
