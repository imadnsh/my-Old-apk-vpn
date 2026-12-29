.class public final Lcom/onesignal/location/LocationModule;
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
        "Lcom/onesignal/location/LocationModule;",
        "Lon0;",
        "<init>",
        "()V",
        "com.onesignal.location"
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

    const-class v0, LcR0;

    invoke-virtual {p1, v0}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v0, Lep0;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, Lmf0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lum0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    sget-object v1, LbR0;->i:LbR0;

    invoke-virtual {p1, v1}, LSQ1;->a(Lkotlin/jvm/functions/Function1;)LgR1;

    move-result-object v1

    const-class v2, Lan0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LlR0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, Lcn0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LTQ0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, LZm0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LSQ0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object v1

    const-class v2, LYl0;

    iget-object v1, v1, LfR1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-class v1, LZQ0;

    invoke-virtual {p1, v1}, LSQ1;->b(Ljava/lang/Class;)LhR1;

    move-result-object p1

    iget-object p1, p1, LfR1;->a:Ljava/util/LinkedHashSet;

    const-class v1, Lbn0;

    invoke-interface {p1, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method
