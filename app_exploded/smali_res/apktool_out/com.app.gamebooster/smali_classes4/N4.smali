.class public final synthetic LN4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:LS4;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LE4;

.field public final synthetic d:LG4;


# direct methods
.method public synthetic constructor <init>(LS4;Ljava/lang/String;LE4;LG4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN4;->a:LS4;

    iput-object p2, p0, LN4;->b:Ljava/lang/String;

    iput-object p3, p0, LN4;->c:LE4;

    iput-object p4, p0, LN4;->d:LG4;

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 7

    iget-object p1, p0, LN4;->a:LS4;

    iget-object v0, p1, LS4;->g:Landroid/os/Bundle;

    iget-object v1, p1, LS4;->e:Ljava/util/LinkedHashMap;

    iget-object v2, p1, LS4;->f:Ljava/util/LinkedHashMap;

    const-string v3, "$key"

    iget-object v4, p0, LN4;->b:Ljava/lang/String;

    invoke-static {v4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "$callback"

    iget-object v5, p0, LN4;->c:LE4;

    invoke-static {v5, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "$contract"

    iget-object v6, p0, LN4;->d:LG4;

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LEN0;->ON_START:LEN0;

    if-ne v3, p2, :cond_1

    new-instance p1, LO4;

    invoke-direct {p1, v6, v5}, LO4;-><init>(LG4;LE4;)V

    invoke-interface {v1, v4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v2, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v2, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v5, p1}, LE4;->onActivityResult(Ljava/lang/Object;)V

    :cond_0
    const-class p1, LD4;

    invoke-static {v0, v4, p1}, LQF0;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD4;

    if-eqz p1, :cond_3

    invoke-virtual {v0, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    iget p2, p1, LD4;->a:I

    iget-object p1, p1, LD4;->b:Landroid/content/Intent;

    invoke-virtual {v6, p2, p1}, LG4;->c(ILandroid/content/Intent;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v5, p1}, LE4;->onActivityResult(Ljava/lang/Object;)V

    return-void

    :cond_1
    sget-object v0, LEN0;->ON_STOP:LEN0;

    if-ne v0, p2, :cond_2

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    sget-object v0, LEN0;->ON_DESTROY:LEN0;

    if-ne v0, p2, :cond_3

    invoke-virtual {p1, v4}, LS4;->f(Ljava/lang/String;)V

    :cond_3
    return-void
.end method
