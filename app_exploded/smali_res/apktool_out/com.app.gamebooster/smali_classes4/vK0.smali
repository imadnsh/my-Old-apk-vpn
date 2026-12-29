.class public final synthetic LvK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LV31;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LV31;Ljava/util/ArrayList;Ljava/util/List;ZI)V
    .locals 0

    iput p5, p0, LvK0;->a:I

    iput-object p1, p0, LvK0;->b:LV31;

    iput-object p2, p0, LvK0;->c:Ljava/util/ArrayList;

    iput-object p3, p0, LvK0;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LvK0;->a:I

    check-cast p1, Ldo1;

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Ldo1;->a:Z

    iget-object v0, p0, LvK0;->c:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LpM0;

    invoke-virtual {v4, p1}, LpM0;->a(Ldo1;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LvK0;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_1
    if-ge v3, v1, :cond_1

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LpM0;

    invoke-virtual {v4, p1}, LpM0;->a(Ldo1;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    iput-boolean v2, p1, Ldo1;->a:Z

    iget-object p1, p0, LvK0;->b:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/4 v0, 0x1

    iput-boolean v0, p1, Ldo1;->a:Z

    iget-object v0, p0, LvK0;->c:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_3
    if-ge v3, v1, :cond_2

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxK0;

    invoke-virtual {v4, p1}, LxK0;->a(Ldo1;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_2
    iget-object v0, p0, LvK0;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_4
    if-ge v3, v1, :cond_3

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxK0;

    invoke-virtual {v4, p1}, LxK0;->a(Ldo1;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_3
    iput-boolean v2, p1, Ldo1;->a:Z

    iget-object p1, p0, LvK0;->b:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    goto :goto_2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
