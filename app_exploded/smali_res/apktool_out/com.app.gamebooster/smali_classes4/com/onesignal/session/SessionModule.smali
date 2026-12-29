.class public final Lcom/onesignal/session/SessionModule;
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
        "Lcom/onesignal/session/SessionModule;",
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
    .locals 3

    const-class v0, Lch1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v1, Lbo0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Loh1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v1, Lco0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LSg1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v1, LZn0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Lbh1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v1, Lao0;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, Lep0;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Lnv0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    const-class v2, LMm0;

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LzR1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v2

    iget-object v2, v2, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LHR1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v2, Lbp0;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v2, LYl0;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v2, Lam0;

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LlR1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v0

    iget-object v0, v0, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, LqR1;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object p1

    const-class v0, Lap0;

    iget-object p1, p1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method
