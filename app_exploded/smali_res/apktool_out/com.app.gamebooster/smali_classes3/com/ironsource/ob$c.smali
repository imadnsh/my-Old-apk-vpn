.class public final Lcom/ironsource/ob$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/ob;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/ironsource/x0;

.field private final b:Lcom/ironsource/u6;

.field private final c:Lcom/ironsource/Y7;

.field private final d:Lcom/ironsource/E4;

.field private final e:Lcom/ironsource/L7;

.field private final f:Lcom/ironsource/ob$b;

.field private final g:Lcom/ironsource/f1;


# direct methods
.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/u6;Lcom/ironsource/Y7;Lcom/ironsource/E4;Lcom/ironsource/L7;Lcom/ironsource/ob$b;Lcom/ironsource/f1;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adControllerFactory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "provider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "idFactory"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitValidator"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/ob$c;->a:Lcom/ironsource/x0;

    iput-object p2, p0, Lcom/ironsource/ob$c;->b:Lcom/ironsource/u6;

    iput-object p3, p0, Lcom/ironsource/ob$c;->c:Lcom/ironsource/Y7;

    iput-object p4, p0, Lcom/ironsource/ob$c;->d:Lcom/ironsource/E4;

    iput-object p5, p0, Lcom/ironsource/ob$c;->e:Lcom/ironsource/L7;

    iput-object p6, p0, Lcom/ironsource/ob$c;->f:Lcom/ironsource/ob$b;

    iput-object p7, p0, Lcom/ironsource/ob$c;->g:Lcom/ironsource/f1;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/u6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->b:Lcom/ironsource/u6;

    return-object v0
.end method

.method public final b()Lcom/ironsource/x0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->a:Lcom/ironsource/x0;

    return-object v0
.end method

.method public final c()Lcom/ironsource/f1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->g:Lcom/ironsource/f1;

    return-object v0
.end method

.method public final d()Lcom/ironsource/ob$b;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->f:Lcom/ironsource/ob$b;

    return-object v0
.end method

.method public final e()Lcom/ironsource/E4;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->d:Lcom/ironsource/E4;

    return-object v0
.end method

.method public final f()Lcom/ironsource/L7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->e:Lcom/ironsource/L7;

    return-object v0
.end method

.method public final g()Lcom/ironsource/Y7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ob$c;->c:Lcom/ironsource/Y7;

    return-object v0
.end method
