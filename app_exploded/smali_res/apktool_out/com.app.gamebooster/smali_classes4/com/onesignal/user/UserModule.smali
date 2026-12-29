.class public final Lcom/onesignal/user/UserModule;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lon0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/onesignal/user/UserModule;",
        "Lon0;",
        "<init>",
        "()V",
        "com.onesignal.core"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LSQ1;)V
    .locals 4

    const-class v0, LGD;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v1, Lcm0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Lqt1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Lrt1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v1, Lam0;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LLq0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LMq0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LJq0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v2, LAm0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LNq0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LXn0;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v2, Ly22;

    invoke-virtual {p1, v2}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v3

    iget-object v3, v3, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v2, Lz22;

    invoke-virtual {p1, v2}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, Lo22;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lgp0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LD22;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, Lw22;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lip0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LyD1;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, LQo0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LJk2;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lnp0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, Lpk2;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LpT0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LlT0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LYF1;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LOk2;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v3, Lop0;

    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LnI;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lem0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LpI;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LmI;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v1, Ldm0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LPk2;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v1, Lep0;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LdE1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LbE1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LM81;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object p1

    iget-object p1, p1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method
