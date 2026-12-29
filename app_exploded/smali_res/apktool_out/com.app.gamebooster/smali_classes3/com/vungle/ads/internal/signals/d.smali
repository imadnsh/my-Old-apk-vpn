.class public final Lcom/vungle/ads/internal/signals/d;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/signals/j;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/signals/j;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/signals/d;->a:Lcom/vungle/ads/internal/signals/j;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    const-string v0, "unclosedad: "

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/signals/d;->a:Lcom/vungle/ads/internal/signals/j;

    invoke-static {v1}, Lcom/vungle/ads/internal/signals/j;->a(Lcom/vungle/ads/internal/signals/j;)LtB0;

    move-result-object v1

    iget-object v2, p0, Lcom/vungle/ads/internal/signals/d;->a:Lcom/vungle/ads/internal/signals/j;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/signals/j;->b()Lcom/vungle/ads/internal/signals/c;

    move-result-object v2

    invoke-virtual {v2}, Lcom/vungle/ads/internal/signals/c;->c()Ljava/util/List;

    move-result-object v2

    iget-object v3, v1, LtB0;->b:Lyj1;

    sget-object v4, LGF0;->c:LGF0;

    const-class v4, Lcom/vungle/ads/internal/model/f4;

    invoke-static {v4}, LIF1;->d(Ljava/lang/Class;)LzF0;

    move-result-object v4

    invoke-static {v4}, Lgw2;->I(LzF0;)LGF0;

    move-result-object v4

    sget-object v5, LIF1;->a:LJF1;

    const-class v6, Ljava/util/List;

    invoke-virtual {v5, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/4 v7, 0x0

    invoke-virtual {v5, v6, v4, v7}, LJF1;->l(LXD0;Ljava/util/List;Z)LzF0;

    move-result-object v4

    invoke-static {v3, v4}, LpY0;->F(Lyj1;LzF0;)LyF0;

    move-result-object v3

    invoke-virtual {v1, v3, v2}, LtB0;->c(LyF0;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
